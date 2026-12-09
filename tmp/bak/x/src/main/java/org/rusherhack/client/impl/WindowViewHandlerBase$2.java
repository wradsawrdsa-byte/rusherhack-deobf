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
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.ScrollableView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.WindowHandlerBaseImpl;
import org.rusherhack.client.impl.PanelHandlerBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class WindowViewHandlerBase$2
extends WindowViewHandlerBase {
    public final /* synthetic */ WindowHandlerBaseImpl field401;
    private static final long b = RusherhackImpl47.a(-6757808279707200032L, 1565559090742774825L, MethodHandles.lookup().lookupClass()).a(13920898527949L);
    private static final Object[] e = new Object[109];
    private static final String[] f = new String[109];

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public double field205(ScrollableView object, Scrollbar scrollbar, double d, double d2) {
        long l = b ^ 0x24FBBA5A3BC9L;
        WindowViewHandlerBase$2 c_7EC181 = object2;
        Object object2 = object;
        object = c_7EC181;
        Object object3 = object;
        IRenderer2D iRenderer2D = ((WindowViewHandlerBase)object3).windowHandler.getRenderer();
        Color color = ((WindowViewHandlerBase)object3).windowHandler.getWindowColor(((WindowContent)object2).getWindow());
        int n = PanelHandlerBaseImpl.string109();
        Object object4 = object2;
        double d3 = ((WindowContent)object4).getX() + ((WindowView)object2).getWidth() - 10.0;
        double d4 = ((WindowContent)object4).getY();
        iRenderer2D.drawOutlinedRectangle(d3, d4, 10.0, ((WindowView)object2).getHeight() - 1.0, 1.5f, ColorUtils.transparency(5 >> 3, 0.25f), 5 >> 3);
        if (((ScrollableView)object4).canScroll()) {
            int n2;
            double d5;
            block33: {
                Color color2;
                block34: {
                    block31: {
                        int n3;
                        block32: {
                            int n4;
                            block29: {
                                block30: {
                                    d3 += 1.0;
                                    d4 = d4 + 1.0 + scrollbar.getRenderOffset(((WindowView)object2).getHeight(), ((ScrollableView)object2).getContentHeight(), ((WindowView)object2).getHeight() - 3.0);
                                    Object object5 = object2;
                                    d5 = scrollbar.getRenderHeight(((WindowView)object5).getHeight(), ((ScrollableView)object2).getContentHeight(), ((WindowView)object2).getHeight() - 3.0);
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
                                                                            n4 = ((WindowContent)object5).isHovered(d, d2);
                                                                            if (n != 0) break block29;
                                                                            if (n4 == 0) break block30;
                                                                        }
                                                                        catch (class_151 class_1512) {
                                                                            throw WindowViewHandlerBase$2.b(class_1512);
                                                                        }
                                                                        n4 = d == d3 ? 0 : (d > d3 ? 1 : -1);
                                                                        if (n != 0) break block29;
                                                                    }
                                                                    catch (class_151 class_1513) {
                                                                        throw WindowViewHandlerBase$2.b(class_1513);
                                                                    }
                                                                    if (n4 < 0) break block30;
                                                                }
                                                                catch (class_151 class_1514) {
                                                                    throw WindowViewHandlerBase$2.b(class_1514);
                                                                }
                                                                double d6 = d - (d3 + 8.0);
                                                                n4 = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
                                                                if (n != 0) break block29;
                                                            }
                                                            catch (class_151 class_1515) {
                                                                throw WindowViewHandlerBase$2.b(class_1515);
                                                            }
                                                            if (n4 > 0) break block30;
                                                        }
                                                        catch (class_151 class_1516) {
                                                            throw WindowViewHandlerBase$2.b(class_1516);
                                                        }
                                                        n4 = d2 == d4 ? 0 : (d2 > d4 ? 1 : -1);
                                                        if (n != 0) break block29;
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw WindowViewHandlerBase$2.b(class_1517);
                                                    }
                                                    if (n4 < 0) break block30;
                                                }
                                                catch (class_151 class_1518) {
                                                    throw WindowViewHandlerBase$2.b(class_1518);
                                                }
                                                double d7 = d2 - (d4 + d5);
                                                n4 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                                                if (n != 0) break block29;
                                            }
                                            catch (class_151 class_1519) {
                                                throw WindowViewHandlerBase$2.b(class_1519);
                                            }
                                            if (n4 > 0) break block30;
                                        }
                                        catch (class_151 class_15110) {
                                            throw WindowViewHandlerBase$2.b(class_15110);
                                        }
                                        n4 = 3 & 5;
                                        break block29;
                                    }
                                    catch (class_151 class_15111) {
                                        throw WindowViewHandlerBase$2.b(class_15111);
                                    }
                                }
                                n4 = 0;
                            }
                            n3 = n4;
                            try {
                                try {
                                    n2 = ((ScrollableView)object2).isDraggingScrollbarGrip();
                                    if (n != 0) break block31;
                                    if (n2 == 0) break block32;
                                }
                                catch (class_151 class_15112) {
                                    throw WindowViewHandlerBase$2.b(class_15112);
                                }
                                n2 = color.darker().getRGB();
                                break block33;
                            }
                            catch (class_151 class_15113) {
                                throw WindowViewHandlerBase$2.b(class_15113);
                            }
                        }
                        n2 = n3;
                    }
                    try {
                        try {
                            if (n != 0) break block33;
                            color2 = color;
                            if (n2 == 0) break block34;
                        }
                        catch (class_151 class_15114) {
                            throw WindowViewHandlerBase$2.b(class_15114);
                        }
                        n2 = color2.brighter().getRGB();
                        break block33;
                    }
                    catch (class_151 class_15115) {
                        throw WindowViewHandlerBase$2.b(class_15115);
                    }
                }
                n2 = color2.getRGB();
            }
            int n5 = n2;
            iRenderer2D.drawRectangle(d3, d4, 8.0, d5, n5);
        }
        return 10.0;
    }

    @Override
    public void handleRenderViewContent(WindowView windowView, double d, double d2) {
        WindowViewHandlerBase$2 c_7EC181;
        block144: {
            reference var18_35;
            CallSite callSite;
            Object object;
            CallSite callSite2;
            long l;
            block143: {
                Object object2;
                block142: {
                    WindowView windowView2;
                    CallSite callSite3;
                    block141: {
                        boolean bl;
                        block117: {
                            block118: {
                                reference var27_29;
                                reference var25_27;
                                reference var23_36;
                                reference var21_21;
                                CallSite callSite4;
                                Object object9;
                                block140: {
                                    Object object3;
                                    Object object4;
                                    CallSite callSite5;
                                    block127: {
                                        block139: {
                                            Object object5;
                                            CallSite callSite6;
                                            reference var14_11;
                                            reference var12_10;
                                            block125: {
                                                Object object6;
                                                block126: {
                                                    Object object7;
                                                    block123: {
                                                        block124: {
                                                            Object object8;
                                                            block121: {
                                                                int n;
                                                                block122: {
                                                                    block120: {
                                                                        block119: {
                                                                            block110: {
                                                                                block111: {
                                                                                    Object object10;
                                                                                    block112: {
                                                                                        CallSite callSite7;
                                                                                        l = b ^ 0x4849E7F0C541L;
                                                                                        callSite3 = WindowViewHandlerBase$2.b("\u00dc", (long)6050146932891782452L, (long)l);
                                                                                        c_7EC181 = object9;
                                                                                        WindowView windowView3 = windowView;
                                                                                        callSite2 = WindowViewHandlerBase$2.b("p", (Object)windowView3, (long)6048514608420584403L, (long)l);
                                                                                        object = WindowViewHandlerBase$2.b("p", (Object)windowView3, (long)6048261040072847018L, (long)l);
                                                                                        WindowView windowView4 = windowView;
                                                                                        callSite4 = WindowViewHandlerBase$2.b("p", (Object)WindowViewHandlerBase$2.b("\u00a2", (Object)c_7EC181, (long)6050207413114411635L, (long)l), (Object)WindowViewHandlerBase$2.b("p", (Object)windowView4, (long)6051411659776702839L, (long)l), (long)6049624886312207969L, (long)l);
                                                                                        var12_10 = WindowViewHandlerBase$2.b("p", (Object)windowView4, (long)6046911309825078171L, (long)l);
                                                                                        var14_11 = WindowViewHandlerBase$2.b("p", (Object)windowView3, (long)6047129231527290850L, (long)l);
                                                                                        try {
                                                                                            bl = windowView3 instanceof ListView;
                                                                                            if (callSite3 != false) break block110;
                                                                                            if (!bl) break block111;
                                                                                        }
                                                                                        catch (class_151 class_1512) {
                                                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_1512, (long)6048945517035999185L, (long)l);
                                                                                        }
                                                                                        object9 = (ListView)windowView;
                                                                                        reference v4 = var12_10;
                                                                                        WindowViewHandlerBase$2.b("p", (Object)callSite2, (double)v4, (double)var14_11, (double)WindowViewHandlerBase$2.b("p", (Object)object9, (long)6047286354971437603L, (long)l), (double)WindowViewHandlerBase$2.b("p", (Object)object9, (long)6049339010027231790L, (long)l), (float)1.0f, (int)(2 & 5), (long)6049142991278758516L, (long)l);
                                                                                        reference var17_12 = v4;
                                                                                        CallSite callSite8 = callSite7 = WindowViewHandlerBase$2.b("p", (Object)WindowViewHandlerBase$2.b("p", (Object)object9, (long)6047890153136488523L, (long)l), (long)6046363758475329284L, (long)l);
                                                                                        while (WindowViewHandlerBase$2.b("p", (Object)callSite8, (long)6050025154733023027L, (long)l) != false) {
                                                                                            CallSite callSite9;
                                                                                            CallSite callSite10;
                                                                                            block116: {
                                                                                                CallSite callSite11;
                                                                                                ListView$Column listView$Column;
                                                                                                block115: {
                                                                                                    Object object11;
                                                                                                    block113: {
                                                                                                        block114: {
                                                                                                            listView$Column = (ListView$Column)((Object)WindowViewHandlerBase$2.b("p", (Object)callSite7, (long)6050305979406205086L, (long)l));
                                                                                                            callSite10 = WindowViewHandlerBase$2.b("p", (Object)listView$Column, (long)6049875785704915738L, (long)l);
                                                                                                            Object object10 = object9;
                                                                                                            object10 = object10;
                                                                                                            callSite9 = WindowViewHandlerBase$2.b("p", (Object)object12, (Object)listView$Column, (long)6049500603370473300L, (long)l);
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
                                                                                                                                                    try {
                                                                                                                                                        if (callSite3 != false) break block112;
                                                                                                                                                        object11 = WindowViewHandlerBase$2.b("p", (Object)object10, (double)d, (double)d2, (long)6051603160170177596L, (long)l);
                                                                                                                                                        if (callSite3 != false) break block113;
                                                                                                                                                    }
                                                                                                                                                    catch (class_151 class_1513) {
                                                                                                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_1513, (long)6048945517035999185L, (long)l);
                                                                                                                                                    }
                                                                                                                                                    if (object11 == false) break block114;
                                                                                                                                                }
                                                                                                                                                catch (class_151 class_1514) {
                                                                                                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_1514, (long)6048945517035999185L, (long)l);
                                                                                                                                                }
                                                                                                                                                object11 = d == var17_12 ? 0 : (d > var17_12 ? 1 : -1);
                                                                                                                                                if (callSite3 != false) break block113;
                                                                                                                                            }
                                                                                                                                            catch (class_151 class_1515) {
                                                                                                                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_1515, (long)6048945517035999185L, (long)l);
                                                                                                                                            }
                                                                                                                                            if (object11 < 0) break block114;
                                                                                                                                        }
                                                                                                                                        catch (class_151 class_1516) {
                                                                                                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_1516, (long)6048945517035999185L, (long)l);
                                                                                                                                        }
                                                                                                                                        double d3 = d - (var17_12 + callSite9);
                                                                                                                                        object11 = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                                                                                                                                        if (callSite3 != false) break block113;
                                                                                                                                    }
                                                                                                                                    catch (class_151 class_1517) {
                                                                                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_1517, (long)6048945517035999185L, (long)l);
                                                                                                                                    }
                                                                                                                                    if (object11 > 0) break block114;
                                                                                                                                }
                                                                                                                                catch (class_151 class_1518) {
                                                                                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_1518, (long)6048945517035999185L, (long)l);
                                                                                                                                }
                                                                                                                                object11 = d2 == var14_11 ? 0 : (d2 > var14_11 ? 1 : -1);
                                                                                                                                if (callSite3 != false) break block113;
                                                                                                                            }
                                                                                                                            catch (class_151 class_1519) {
                                                                                                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_1519, (long)6048945517035999185L, (long)l);
                                                                                                                            }
                                                                                                                            if (object11 < 0) break block114;
                                                                                                                        }
                                                                                                                        catch (class_151 class_15110) {
                                                                                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15110, (long)6048945517035999185L, (long)l);
                                                                                                                        }
                                                                                                                        double d4 = d2 - (var14_11 + 12.0);
                                                                                                                        object11 = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                                                                                                                        if (callSite3 != false) break block113;
                                                                                                                    }
                                                                                                                    catch (class_151 class_15111) {
                                                                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15111, (long)6048945517035999185L, (long)l);
                                                                                                                    }
                                                                                                                    if (object11 > 0) break block114;
                                                                                                                }
                                                                                                                catch (class_151 class_15112) {
                                                                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15112, (long)6048945517035999185L, (long)l);
                                                                                                                }
                                                                                                                object11 = 5 >> 2;
                                                                                                                break block113;
                                                                                                            }
                                                                                                            catch (class_151 class_15113) {
                                                                                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15113, (long)6048945517035999185L, (long)l);
                                                                                                            }
                                                                                                        }
                                                                                                        object11 = false;
                                                                                                    }
                                                                                                    Object object13 = object11;
                                                                                                    try {
                                                                                                        if (object13 != false) {
                                                                                                            WindowViewHandlerBase$2.b("c", (Object)WindowViewHandlerBase$2.b("\u00a2", (Object)c_7EC181, (long)6050207413114411635L, (long)l), (ListView$Column)listView$Column, (long)6049537189739496049L, (long)l);
                                                                                                        }
                                                                                                    }
                                                                                                    catch (class_151 class_15114) {
                                                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15114, (long)6048945517035999185L, (long)l);
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            callSite11 = WindowViewHandlerBase$2.b("p", (Object)object9, (long)6048684847608103625L, (long)l);
                                                                                                            if (callSite3 != false) break block115;
                                                                                                            if (callSite11 == null) break block116;
                                                                                                        }
                                                                                                        catch (class_151 class_15115) {
                                                                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15115, (long)6048945517035999185L, (long)l);
                                                                                                        }
                                                                                                        callSite11 = WindowViewHandlerBase$2.b("p", (Object)object9, (long)6048684847608103625L, (long)l);
                                                                                                    }
                                                                                                    catch (class_151 class_15116) {
                                                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15116, (long)6048945517035999185L, (long)l);
                                                                                                    }
                                                                                                }
                                                                                                if (callSite11.equals(listView$Column)) {
                                                                                                    double d5;
                                                                                                    double d6;
                                                                                                    reference v25;
                                                                                                    reference v24;
                                                                                                    double d7 = 6.0;
                                                                                                    reference var27_28 = var17_12 + callSite9 - 3.0 - 2.0;
                                                                                                    reference var29_30 = var14_11 + 6.0;
                                                                                                    CallSite callSite12 = WindowViewHandlerBase$2.b("p", (Object)object9, (long)6050525785386465013L, (long)l);
                                                                                                    try {
                                                                                                        reference v25 = var27_28;
                                                                                                        v25 = var29_30;
                                                                                                        double d5 = 6.0;
                                                                                                        d5 = callSite12 != false ? 0.0 : 180.0;
                                                                                                    }
                                                                                                    catch (class_151 class_15117) {
                                                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15117, (long)6048945517035999185L, (long)l);
                                                                                                    }
                                                                                                    WindowViewHandlerBase$2.b("p", (Object)callSite2, (double)v24, (double)v25, (double)d6, (double)d5, (float)0.5f, (int)WindowViewHandlerBase$2.b("p", (Object)callSite4, (long)6051455589642518461L, (long)l), (int)WindowViewHandlerBase$2.b("p", (Object)WindowViewHandlerBase$2.b("\u00c1", (long)6047439259632926220L, (long)l), (long)6051455589642518461L, (long)l), (long)6051011626582170650L, (long)l);
                                                                                                }
                                                                                            }
                                                                                            WindowViewHandlerBase$2.b("p", (Object)callSite2, (double)var17_12, (double)var14_11, (double)callSite9, (double)12.0, (float)0.7f, (int)WindowViewHandlerBase$2.b("\u00dc", (int)(3 & 4), (float)0.3f, (long)6048336126993963172L, (long)l), (int)WindowViewHandlerBase$2.b("p", (Object)WindowViewHandlerBase$2.b("\u00c1", (long)6047439259632926220L, (long)l), (long)6051455589642518461L, (long)l), (long)6049078863285294949L, (long)l);
                                                                                            callSite8 = callSite7;
                                                                                            WindowViewHandlerBase$2.b("p", (Object)object, (Object)callSite10, (double)(var17_12 + 2.0), (double)(var14_11 + 2.0), (int)-1, (long)6048151419621485508L, (long)l);
                                                                                            var17_12 += callSite9;
                                                                                        }
                                                                                        object10 = object9;
                                                                                    }
                                                                                    WindowViewHandlerBase$2.b("p", (Object)WindowViewHandlerBase$2.b("p", (Object)object10, (long)6051664322514543267L, (long)l), (double)var12_10, (long)6050902190139936514L, (long)l);
                                                                                    WindowViewHandlerBase$2.b("p", (Object)WindowViewHandlerBase$2.b("p", (Object)object9, (long)6051664322514543267L, (long)l), (double)(var14_11 + 12.0), (long)6046555245511093323L, (long)l);
                                                                                    Object object14 = object9;
                                                                                    object14 = object9;
                                                                                    WindowViewHandlerBase$2.b("p", (Object)WindowViewHandlerBase$2.b("p", (Object)object13, (long)6051664322514543267L, (long)l), (double)WindowViewHandlerBase$2.b("p", (Object)object14, (long)6047286354971437603L, (long)l), (long)6047691772130614721L, (long)l);
                                                                                    WindowViewHandlerBase$2.b("p", (Object)WindowViewHandlerBase$2.b("p", (Object)object13, (long)6051664322514543267L, (long)l), (double)(WindowViewHandlerBase$2.b("p", (Object)object9, (long)6049339010027231790L, (long)l) - 12.0), (long)6047946995363227336L, (long)l);
                                                                                    super.handleRenderViewContent((WindowView)object14, d, d2);
                                                                                    return;
                                                                                }
                                                                                bl = windowView instanceof TabbedView;
                                                                            }
                                                                            try {
                                                                                if (callSite3 != false) break block117;
                                                                                if (!bl) break block118;
                                                                            }
                                                                            catch (class_151 class_15118) {
                                                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15118, (long)6048945517035999185L, (long)l);
                                                                            }
                                                                            object9 = (TabbedView)windowView;
                                                                            callSite6 = WindowViewHandlerBase$2.b("p", (Object)object9, (long)6051164390966116636L, (long)l);
                                                                            callSite5 = WindowViewHandlerBase$2.b("p", (Object)object9, (long)6048604550468750239L, (long)l);
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (callSite5 != null) break block119;
                                                                                        object8 = WindowViewHandlerBase$2.b("p", (Object)callSite6, (long)6050512974763746194L, (long)l);
                                                                                        if (callSite3 != false) break block120;
                                                                                    }
                                                                                    catch (class_151 class_15119) {
                                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15119, (long)6048945517035999185L, (long)l);
                                                                                    }
                                                                                    if (object8 == false) {
                                                                                    }
                                                                                    break block119;
                                                                                }
                                                                                catch (class_151 class_15120) {
                                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15120, (long)6048945517035999185L, (long)l);
                                                                                }
                                                                                WindowViewHandlerBase$2.b("p", (Object)object9, (Object)((WindowView)((Object)WindowViewHandlerBase$2.b("p", (Object)callSite6, (int)(2 & 5), (long)6049287203653167222L, (long)l))), (long)6046792230964714272L, (long)l);
                                                                            }
                                                                            catch (class_151 class_15121) {
                                                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15121, (long)6048945517035999185L, (long)l);
                                                                            }
                                                                        }
                                                                        object8 = WindowViewHandlerBase$2.b("p", (Object)callSite6, (long)6046454171746836290L, (long)l);
                                                                    }
                                                                    try {
                                                                        try {
                                                                            n = 2 ^ 3;
                                                                            if (callSite3 != false) break block121;
                                                                            if (object8 != n) break block122;
                                                                        }
                                                                        catch (class_151 class_15122) {
                                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15122, (long)6048945517035999185L, (long)l);
                                                                        }
                                                                        object8 = 2 ^ 3;
                                                                        break block121;
                                                                    }
                                                                    catch (class_151 class_15123) {
                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15123, (long)6048945517035999185L, (long)l);
                                                                    }
                                                                }
                                                                object8 = false;
                                                                n = 1;
                                                            }
                                                            object6 = object8;
                                                            try {
                                                                try {
                                                                    object7 = WindowViewHandlerBase$2.b("p", (Object)WindowViewHandlerBase$2.b("p", (Object)object9, (long)6050990333595031637L, (long)l), (long)6050512974763746194L, (long)l);
                                                                    if (callSite3 != false) break block123;
                                                                    if (object7 != false) break block124;
                                                                }
                                                                catch (class_151 class_15124) {
                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15124, (long)6048945517035999185L, (long)l);
                                                                }
                                                                object7 = 3 & 5;
                                                                break block123;
                                                            }
                                                            catch (class_151 class_15125) {
                                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15125, (long)6048945517035999185L, (long)l);
                                                            }
                                                        }
                                                        object7 = false;
                                                    }
                                                    Object object16 = object7;
                                                    var21_21 = var12_10;
                                                    var23_36 = var14_11;
                                                    Object object15 = object9;
                                                    var25_27 = WindowViewHandlerBase$2.b("p", (Object)object15, (long)6047286354971437603L, (long)l);
                                                    var27_29 = WindowViewHandlerBase$2.b("p", (Object)object15, (long)6046174759312167194L, (long)l);
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        object5 = WindowViewHandlerBase$2.b("p", (Object)object15, (long)6051411659776702839L, (long)l) instanceof ResizeableWindow;
                                                                        if (callSite3 != false) break block125;
                                                                        if (!object5) break block126;
                                                                    }
                                                                    catch (class_151 class_15126) {
                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15126, (long)6048945517035999185L, (long)l);
                                                                    }
                                                                    object5 = WindowViewHandlerBase$2.b("p", (Object)WindowViewHandlerBase$2.b("p", (Object)object9, (long)6051411659776702839L, (long)l), (long)6046629989055757179L, (long)l).equals(object9);
                                                                    if (callSite3 != false) break block125;
                                                                }
                                                                catch (class_151 class_15127) {
                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15127, (long)6048945517035999185L, (long)l);
                                                                }
                                                                if (!object5) break block126;
                                                            }
                                                            catch (class_151 class_15128) {
                                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15128, (long)6048945517035999185L, (long)l);
                                                            }
                                                            object5 = object16;
                                                            if (callSite3 != false) break block125;
                                                        }
                                                        catch (class_151 class_15129) {
                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15129, (long)6048945517035999185L, (long)l);
                                                        }
                                                        if (object5) break block126;
                                                    }
                                                    catch (class_151 class_15130) {
                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15130, (long)6048945517035999185L, (long)l);
                                                    }
                                                    var27_29 -= 4.0;
                                                }
                                                object5 = object6;
                                            }
                                            if (!object5) {
                                                CallSite callSite13;
                                                Object object18 = 2.0;
                                                reference var31_33 = WindowViewHandlerBase$2.b("p", (Object)object, (long)6050622365135403478L, (long)l) + 4.0;
                                                var14_11 += 1.0;
                                                var21_21 += 1.0;
                                                var23_36 += var31_33 + 1.0;
                                                var25_27 -= 2.0;
                                                var27_29 -= var31_33 + 1.0;
                                                var12_10 += 1.0;
                                                CallSite callSite12 = callSite13 = WindowViewHandlerBase$2.b("p", (Object)callSite6, (long)6046363758475329284L, (long)l);
                                                while (WindowViewHandlerBase$2.b("p", (Object)callSite12, (long)6050025154733023027L, (long)l) != false) {
                                                    CallSite callSite14;
                                                    CallSite callSite16;
                                                    block136: {
                                                        Object object16;
                                                        block137: {
                                                            CallSite callSite15;
                                                            block138: {
                                                                block134: {
                                                                    Object object20;
                                                                    block135: {
                                                                        block132: {
                                                                            int n;
                                                                            block133: {
                                                                                int n2;
                                                                                WindowView windowView5;
                                                                                block131: {
                                                                                    block130: {
                                                                                        Object object17;
                                                                                        block128: {
                                                                                            block129: {
                                                                                                windowView5 = (WindowView)((Object)WindowViewHandlerBase$2.b("p", (Object)callSite13, (long)6050305979406205086L, (long)l));
                                                                                                callSite16 = WindowViewHandlerBase$2.b("p", (Object)windowView5, (long)6046650580028857778L, (long)l);
                                                                                                object4 = object9;
                                                                                                object18 = WindowViewHandlerBase$2.b("p", (Object)object, (Object)callSite16, (long)6046402351262168958L, (long)l) + 4.0;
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
                                                                                                                                        try {
                                                                                                                                            object3 = d;
                                                                                                                                            if (callSite3 != false) break block127;
                                                                                                                                            object17 = WindowViewHandlerBase$2.b("p", (Object)object4, (double)object3, (double)d2, (long)6051603160170177596L, (long)l);
                                                                                                                                            if (callSite3 != false) break block128;
                                                                                                                                        }
                                                                                                                                        catch (class_151 class_15131) {
                                                                                                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15131, (long)6048945517035999185L, (long)l);
                                                                                                                                        }
                                                                                                                                        if (object17 == false) break block129;
                                                                                                                                    }
                                                                                                                                    catch (class_151 class_15132) {
                                                                                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15132, (long)6048945517035999185L, (long)l);
                                                                                                                                    }
                                                                                                                                    object17 = d == var12_10 ? 0 : (d > var12_10 ? 1 : -1);
                                                                                                                                    if (callSite3 != false) break block128;
                                                                                                                                }
                                                                                                                                catch (class_151 class_15133) {
                                                                                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15133, (long)6048945517035999185L, (long)l);
                                                                                                                                }
                                                                                                                                if (object17 < 0) break block129;
                                                                                                                            }
                                                                                                                            catch (class_151 class_15134) {
                                                                                                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15134, (long)6048945517035999185L, (long)l);
                                                                                                                            }
                                                                                                                            double d7 = d - (var12_10 + object18);
                                                                                                                            object17 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                                                                                                                            if (callSite3 != false) break block128;
                                                                                                                        }
                                                                                                                        catch (class_151 class_15135) {
                                                                                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15135, (long)6048945517035999185L, (long)l);
                                                                                                                        }
                                                                                                                        if (object17 > 0) break block129;
                                                                                                                    }
                                                                                                                    catch (class_151 class_15136) {
                                                                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15136, (long)6048945517035999185L, (long)l);
                                                                                                                    }
                                                                                                                    double d8 = d2 - (var14_11 - 1.0);
                                                                                                                    object17 = d8 == 0.0 ? 0 : (d8 > 0.0 ? 1 : -1);
                                                                                                                    if (callSite3 != false) break block128;
                                                                                                                }
                                                                                                                catch (class_151 class_15137) {
                                                                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15137, (long)6048945517035999185L, (long)l);
                                                                                                                }
                                                                                                                if (object17 < 0) break block129;
                                                                                                            }
                                                                                                            catch (class_151 class_15138) {
                                                                                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15138, (long)6048945517035999185L, (long)l);
                                                                                                            }
                                                                                                            double d9 = d2 - (var14_11 + var31_33);
                                                                                                            object17 = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                                                                                                            if (callSite3 != false) break block128;
                                                                                                        }
                                                                                                        catch (class_151 class_15139) {
                                                                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15139, (long)6048945517035999185L, (long)l);
                                                                                                        }
                                                                                                        if (object17 >= 0) break block129;
                                                                                                    }
                                                                                                    catch (class_151 class_15140) {
                                                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15140, (long)6048945517035999185L, (long)l);
                                                                                                    }
                                                                                                    object17 = 2 ^ 3;
                                                                                                    break block128;
                                                                                                }
                                                                                                catch (class_151 class_15141) {
                                                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15141, (long)6048945517035999185L, (long)l);
                                                                                                }
                                                                                            }
                                                                                            object17 = false;
                                                                                        }
                                                                                        object20 = object17;
                                                                                        try {
                                                                                            if (windowView5 != callSite5) break block130;
                                                                                            n2 = 3 & 5;
                                                                                            break block131;
                                                                                        }
                                                                                        catch (class_151 class_15142) {
                                                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15142, (long)6048945517035999185L, (long)l);
                                                                                        }
                                                                                    }
                                                                                    n2 = 0;
                                                                                }
                                                                                n = n2;
                                                                                try {
                                                                                    try {
                                                                                        object16 = object20;
                                                                                        if (callSite3 != false) break block132;
                                                                                        if (object16 == false) break block133;
                                                                                    }
                                                                                    catch (class_151 class_15143) {
                                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15143, (long)6048945517035999185L, (long)l);
                                                                                    }
                                                                                    WindowViewHandlerBase$2.b("c", (Object)WindowViewHandlerBase$2.b("\u00a2", (Object)c_7EC181, (long)6050207413114411635L, (long)l), (WindowView)windowView5, (long)6047785572391822759L, (long)l);
                                                                                }
                                                                                catch (class_151 class_15144) {
                                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15144, (long)6048945517035999185L, (long)l);
                                                                                }
                                                                            }
                                                                            object16 = n;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (callSite3 != false) break block134;
                                                                                if (object16 == false) break block135;
                                                                            }
                                                                            catch (class_151 class_15145) {
                                                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15145, (long)6048945517035999185L, (long)l);
                                                                            }
                                                                            callSite14 = WindowViewHandlerBase$2.b("p", (Object)callSite4, (long)6051455589642518461L, (long)l);
                                                                            break block136;
                                                                        }
                                                                        catch (class_151 class_15146) {
                                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15146, (long)6048945517035999185L, (long)l);
                                                                        }
                                                                    }
                                                                    object16 = object20;
                                                                }
                                                                try {
                                                                    try {
                                                                        if (callSite3 != false) break block137;
                                                                        callSite15 = callSite4;
                                                                        if (object16 == false) break block138;
                                                                    }
                                                                    catch (class_151 class_15147) {
                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15147, (long)6048945517035999185L, (long)l);
                                                                    }
                                                                    callSite14 = WindowViewHandlerBase$2.b("\u00dc", (int)WindowViewHandlerBase$2.b("p", (Object)callSite15, (long)6051455589642518461L, (long)l), (float)0.35f, (long)6048336126993963172L, (long)l);
                                                                    break block136;
                                                                }
                                                                catch (class_151 class_15148) {
                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15148, (long)6048945517035999185L, (long)l);
                                                                }
                                                            }
                                                            object16 = WindowViewHandlerBase$2.b("p", (Object)callSite15, (long)6051455589642518461L, (long)l);
                                                        }
                                                        callSite14 = WindowViewHandlerBase$2.b("\u00dc", (int)object16, (float)0.2f, (long)6048336126993963172L, (long)l);
                                                    }
                                                    CallSite callSite18 = callSite14;
                                                    callSite12 = callSite13;
                                                    reference v75 = var12_10;
                                                    WindowViewHandlerBase$2.b("p", (Object)callSite2, (double)v75, (double)var14_11, (double)object18, (double)var31_33, (int)callSite18, (long)6047399256955834831L, (long)l);
                                                    reference var38_43 = v75 + 2.0;
                                                    reference var40_44 = var14_11 + 2.0;
                                                    WindowViewHandlerBase$2.b("p", (Object)object, (Object)callSite16, (double)var38_43, (double)var40_44, (int)-1, (long)6048151419621485508L, (long)l);
                                                    var12_10 += object18 + 2.0;
                                                }
                                            }
                                            try {
                                                object4 = callSite5;
                                                if (callSite3 != false) break block139;
                                                if (object4 == null) break block140;
                                            }
                                            catch (class_151 class_15149) {
                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15149, (long)6048945517035999185L, (long)l);
                                            }
                                            object4 = callSite5;
                                        }
                                        object3 = var21_21;
                                    }
                                    WindowViewHandlerBase$2.b("p", (Object)object4, (double)object3, (long)6050902190139936514L, (long)l);
                                    WindowViewHandlerBase$2.b("p", (Object)callSite5, (double)var23_36, (long)6046555245511093323L, (long)l);
                                    CallSite callSite16 = callSite5;
                                    WindowViewHandlerBase$2.b("p", (Object)callSite16, (double)var25_27, (long)6047691772130614721L, (long)l);
                                    WindowViewHandlerBase$2.b("p", (Object)callSite16, (double)var27_29, (long)6047946995363227336L, (long)l);
                                    CallSite callSite17 = callSite2;
                                    WindowViewHandlerBase$2.b("p", (Object)callSite17, (double)var21_21, (double)var23_36, (double)var25_27, (double)var27_29, (long)6049746822431389256L, (long)l);
                                    WindowViewHandlerBase$2.b("p", (Object)WindowViewHandlerBase$2.b("p", (Object)WindowViewHandlerBase$2.b("\u00a2", (Object)c_7EC181, (long)6051304498206989186L, (long)l), (long)6051503145601576962L, (long)l), (Object)callSite5, (double)d, (double)d2, (Object)object9, (long)6048319446950364775L, (long)l);
                                    WindowViewHandlerBase$2.b("p", (Object)callSite17, (long)6050383885199239973L, (long)l);
                                }
                                Object object18 = object9;
                                WindowViewHandlerBase$2.b("p", (Object)callSite2, (double)var21_21, (double)var23_36, (double)var25_27, (double)var27_29, (float)0.7f, (int)WindowViewHandlerBase$2.b("p", (Object)callSite4, (long)6051455589642518461L, (long)l), (long)6049142991278758516L, (long)l);
                                WindowViewHandlerBase$2.b("p", (Object)callSite2, (double)WindowViewHandlerBase$2.b("p", (Object)object18, (long)6046911309825078171L, (long)l), (double)WindowViewHandlerBase$2.b("p", (Object)object9, (long)6047129231527290850L, (long)l), (double)WindowViewHandlerBase$2.b("p", (Object)object9, (long)6047286354971437603L, (long)l), (double)WindowViewHandlerBase$2.b("p", (Object)object9, (long)6049339010027231790L, (long)l), (long)6049746822431389256L, (long)l);
                                super.handleRenderViewContent((WindowView)object18, d, d2);
                                WindowViewHandlerBase$2.b("p", (Object)callSite2, (long)6050383885199239973L, (long)l);
                                return;
                            }
                            try {
                                windowView2 = windowView;
                                if (callSite3 != false) break block141;
                                bl = windowView2 instanceof ScrollableView;
                            }
                            catch (class_151 class_15150) {
                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15150, (long)6048945517035999185L, (long)l);
                            }
                        }
                        if (!bl) break block144;
                        windowView2 = windowView;
                    }
                    object2 = object = (ScrollableView)windowView2;
                    callSite = WindowViewHandlerBase$2.b("p", (Object)object, (long)6050248985819433403L, (long)l);
                    try {
                        try {
                            if (callSite3 != false) break block142;
                            if (WindowViewHandlerBase$2.b("p", (Object)object2, (long)6046761061946100735L, (long)l) == false) break block143;
                        }
                        catch (class_151 class_15151) {
                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15151, (long)6048945517035999185L, (long)l);
                        }
                        object2 = object;
                    }
                    catch (class_151 class_15152) {
                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15152, (long)6048945517035999185L, (long)l);
                    }
                }
                var18_35 = WindowViewHandlerBase$2.b("p", (Object)object2, (long)6047129231527290850L, (long)l);
                reference var20_19 = var18_35 + 1.0 + WindowViewHandlerBase$2.b("p", (Object)callSite, (double)WindowViewHandlerBase$2.b("p", (Object)object, (long)6049339010027231790L, (long)l), (double)WindowViewHandlerBase$2.b("p", (Object)object, (long)6047754197380026717L, (long)l), (double)(WindowViewHandlerBase$2.b("p", (Object)object, (long)6049339010027231790L, (long)l) - 3.0), (long)6047571273337824514L, (long)l);
                double d11 = (float)(WindowViewHandlerBase$2.b("p", (Object)object2, (long)6047754197380026717L, (long)l) / (WindowViewHandlerBase$2.b("p", (Object)object, (long)6049339010027231790L, (long)l) - 3.0));
                double d12 = (d2 - var20_19 - WindowViewHandlerBase$2.b("\u00a2", (Object)object, (long)6049408712970825199L, (long)l)) * d11;
                CallSite callSite18 = callSite;
                WindowViewHandlerBase$2.b("p", (Object)callSite18, (double)d12, (boolean)(5 >> 3), (long)6048792417869311986L, (long)l);
                WindowViewHandlerBase$2.b("p", (Object)callSite18, (boolean)(3 >> 1), (double)0.0, (double)(WindowViewHandlerBase$2.b("p", (Object)object, (long)6047754197380026717L, (long)l) - WindowViewHandlerBase$2.b("p", (Object)object, (long)6049339010027231790L, (long)l) + 3.0), (long)6051109912753100409L, (long)l);
            }
            WindowViewHandlerBase$2 c_7EC1812 = c_7EC181;
            Object object19 = object;
            var18_35 = WindowViewHandlerBase$2.b("p", (Object)c_7EC1812, (Object)object19, (Object)callSite, (double)d, (double)d2, (long)6048841561500522103L, (long)l) + 0.5;
            Object object20 = object;
            WindowViewHandlerBase$2.b("p", (Object)object20, (double)(-var18_35), (long)6049948969969088077L, (long)l);
            WindowViewHandlerBase$2.b("p", (Object)callSite2, (double)WindowViewHandlerBase$2.b("p", (Object)object20, (long)6046911309825078171L, (long)l), (double)WindowViewHandlerBase$2.b("p", (Object)object, (long)6047129231527290850L, (long)l), (double)(WindowViewHandlerBase$2.b("p", (Object)object, (long)6047286354971437603L, (long)l) - var18_35), (double)WindowViewHandlerBase$2.b("p", (Object)object, (long)6049339010027231790L, (long)l), (long)6049746822431389256L, (long)l);
            super.handleRenderViewContent((WindowView)object19, d, d2);
            WindowViewHandlerBase$2.b("p", (Object)callSite2, (long)6050383885199239973L, (long)l);
            return;
        }
        super.handleRenderViewContent(windowView, d, d2);
    }

    @Override
    public boolean handleViewMouseClicked(WindowView object, double d, double d2, int n) {
        Object object2;
        block106: {
            Object object3;
            block107: {
                CallSite callSite;
                Object object10;
                long l;
                block108: {
                    CallSite callSite2;
                    block100: {
                        Object object4;
                        Object object5;
                        Object object6;
                        block97: {
                            block98: {
                                Object object7;
                                block99: {
                                    Object object8;
                                    block90: {
                                        block91: {
                                            block94: {
                                                Object object9;
                                                block96: {
                                                    block95: {
                                                        block92: {
                                                            block93: {
                                                                ScrollableView scrollableView;
                                                                l = b ^ 0x1B29D25FAF25L;
                                                                callSite2 = WindowViewHandlerBase$2.b("\u00dc", (long)4147978094878229385L, (long)l);
                                                                WindowViewHandlerBase$2 c_7EC181 = object10;
                                                                object10 = object;
                                                                object = c_7EC181;
                                                                try {
                                                                    try {
                                                                        try {
                                                                            object8 = WindowViewHandlerBase$2.b("p", (Object)object10, (double)d, (double)d2, (long)4152264305489497688L, (long)l);
                                                                            if (callSite2 == false) break block90;
                                                                            if (object8 == false) break block91;
                                                                        }
                                                                        catch (class_151 class_1512) {
                                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_1512, (long)4149636624079136181L, (long)l);
                                                                        }
                                                                        object8 = object10 instanceof ScrollableView;
                                                                        if (callSite2 == false) break block92;
                                                                    }
                                                                    catch (class_151 class_1513) {
                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_1513, (long)4149636624079136181L, (long)l);
                                                                    }
                                                                    if (object8 == false) break block93;
                                                                }
                                                                catch (class_151 class_1514) {
                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_1514, (long)4149636624079136181L, (long)l);
                                                                }
                                                                ScrollableView scrollableView2 = scrollableView = (ScrollableView)object10;
                                                                reference var13_9 = WindowViewHandlerBase$2.b("p", (Object)scrollableView, (long)4147431167945415167L, (long)l) + WindowViewHandlerBase$2.b("p", (Object)scrollableView2, (long)4145587123716407367L, (long)l) - 10.0;
                                                                reference var15_10 = WindowViewHandlerBase$2.b("p", (Object)scrollableView2, (long)4147785153546014086L, (long)l);
                                                                CallSite callSite3 = WindowViewHandlerBase$2.b("p", (Object)scrollableView, (long)4149999605623910474L, (long)l);
                                                                CallSite callSite4 = WindowViewHandlerBase$2.b("p", (Object)scrollableView, (long)4146024179648019257L, (long)l);
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    object8 = WindowViewHandlerBase$2.b("p", (Object)scrollableView, (long)4148266805627721624L, (long)l);
                                                                                                    if (callSite2 == false) break block90;
                                                                                                    if (object8 == false) break block91;
                                                                                                }
                                                                                                catch (class_151 class_1515) {
                                                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_1515, (long)4149636624079136181L, (long)l);
                                                                                                }
                                                                                                object8 = d == var13_9 ? 0 : (d > var13_9 ? 1 : -1);
                                                                                                if (callSite2 == false) break block90;
                                                                                            }
                                                                                            catch (class_151 class_1516) {
                                                                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_1516, (long)4149636624079136181L, (long)l);
                                                                                            }
                                                                                            if (object8 < 0) break block91;
                                                                                        }
                                                                                        catch (class_151 class_1517) {
                                                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_1517, (long)4149636624079136181L, (long)l);
                                                                                        }
                                                                                        double d3 = d - (var13_9 + 10.0);
                                                                                        object8 = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                                                                                        if (callSite2 == false) break block90;
                                                                                    }
                                                                                    catch (class_151 class_1518) {
                                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_1518, (long)4149636624079136181L, (long)l);
                                                                                    }
                                                                                    if (object8 > 0) break block91;
                                                                                }
                                                                                catch (class_151 class_1519) {
                                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_1519, (long)4149636624079136181L, (long)l);
                                                                                }
                                                                                object8 = d2 == var15_10 ? 0 : (d2 > var15_10 ? 1 : -1);
                                                                                if (callSite2 == false) break block90;
                                                                            }
                                                                            catch (class_151 class_15110) {
                                                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15110, (long)4149636624079136181L, (long)l);
                                                                            }
                                                                            if (object8 < 0) break block91;
                                                                        }
                                                                        catch (class_151 class_15111) {
                                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15111, (long)4149636624079136181L, (long)l);
                                                                        }
                                                                        double d4 = d2 - (var15_10 + callSite3);
                                                                        object8 = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                                                                        if (callSite2 == false) break block90;
                                                                    }
                                                                    catch (class_151 class_15112) {
                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15112, (long)4149636624079136181L, (long)l);
                                                                    }
                                                                    if (object8 > 0) break block91;
                                                                }
                                                                catch (class_151 class_15113) {
                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15113, (long)4149636624079136181L, (long)l);
                                                                }
                                                                CallSite callSite5 = WindowViewHandlerBase$2.b("p", (Object)scrollableView, (long)4148551953619624927L, (long)l);
                                                                var13_9 += 1.0;
                                                                CallSite callSite6 = callSite3;
                                                                var15_10 = var15_10 + 1.0 + WindowViewHandlerBase$2.b("p", (Object)callSite5, (double)callSite6, (double)callSite4, (double)(callSite6 - 2.0), (long)4145872867118485350L, (long)l);
                                                                CallSite callSite7 = callSite3;
                                                                callSite3 = WindowViewHandlerBase$2.b("p", (Object)callSite5, (double)callSite7, (double)callSite4, (double)(callSite7 - 2.0), (long)4146274515950587740L, (long)l);
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                object8 = d == var13_9 ? 0 : (d > var13_9 ? 1 : -1);
                                                                                                if (callSite2 == false) break block90;
                                                                                                if (object8 < 0) break block91;
                                                                                            }
                                                                                            catch (class_151 class_15114) {
                                                                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15114, (long)4149636624079136181L, (long)l);
                                                                                            }
                                                                                            double d5 = d - (var13_9 + 8.0);
                                                                                            object8 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                                                                                            if (callSite2 == false) break block90;
                                                                                        }
                                                                                        catch (class_151 class_15115) {
                                                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15115, (long)4149636624079136181L, (long)l);
                                                                                        }
                                                                                        if (object8 > 0) break block91;
                                                                                    }
                                                                                    catch (class_151 class_15116) {
                                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15116, (long)4149636624079136181L, (long)l);
                                                                                    }
                                                                                    object8 = d2 == var15_10 ? 0 : (d2 > var15_10 ? 1 : -1);
                                                                                    if (callSite2 == false) break block90;
                                                                                }
                                                                                catch (class_151 class_15117) {
                                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15117, (long)4149636624079136181L, (long)l);
                                                                                }
                                                                                if (object8 < 0) break block91;
                                                                            }
                                                                            catch (class_151 class_15118) {
                                                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15118, (long)4149636624079136181L, (long)l);
                                                                            }
                                                                            double d6 = d2 - (var15_10 + callSite3);
                                                                            object8 = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
                                                                            if (callSite2 == false) break block90;
                                                                        }
                                                                        catch (class_151 class_15119) {
                                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15119, (long)4149636624079136181L, (long)l);
                                                                        }
                                                                        if (object8 > 0) break block91;
                                                                    }
                                                                    catch (class_151 class_15120) {
                                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15120, (long)4149636624079136181L, (long)l);
                                                                    }
                                                                    boolean bl = 3 >> 1;
                                                                    WindowViewHandlerBase$2.b("p", (Object)scrollableView, (boolean)bl, (double)(d2 - var15_10), (long)4148960464957812554L, (long)l);
                                                                    return bl;
                                                                }
                                                                catch (class_151 class_15121) {
                                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15121, (long)4149636624079136181L, (long)l);
                                                                }
                                                            }
                                                            object8 = object10 instanceof TabbedView;
                                                        }
                                                        try {
                                                            if (callSite2 == false) break block94;
                                                            if (object8 == false) break block95;
                                                        }
                                                        catch (class_151 class_15122) {
                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15122, (long)4149636624079136181L, (long)l);
                                                        }
                                                        object6 = (TabbedView)object10;
                                                        try {
                                                            try {
                                                                object9 = WindowViewHandlerBase$2.b("\u00a2", (Object)WindowViewHandlerBase$2.b("\u00a2", (Object)object, (long)4148647544323436567L, (long)l), (long)4146231477778698179L, (long)l);
                                                                if (callSite2 == false) break block96;
                                                                if (object9 == null) break block95;
                                                            }
                                                            catch (class_151 class_15123) {
                                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15123, (long)4149636624079136181L, (long)l);
                                                            }
                                                            WindowViewHandlerBase$2.b("p", (Object)object6, (Object)WindowViewHandlerBase$2.b("\u00a2", (Object)WindowViewHandlerBase$2.b("\u00a2", (Object)object, (long)4148647544323436567L, (long)l), (long)4146231477778698179L, (long)l), (long)4147487735899304260L, (long)l);
                                                            return (2 ^ 3) != 0;
                                                        }
                                                        catch (class_151 class_15124) {
                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15124, (long)4149636624079136181L, (long)l);
                                                        }
                                                    }
                                                    object9 = object10;
                                                }
                                                object8 = object9 instanceof ListView;
                                            }
                                            try {
                                                if (callSite2 == false) break block90;
                                                if (object8 == false) break block91;
                                            }
                                            catch (class_151 class_15125) {
                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15125, (long)4149636624079136181L, (long)l);
                                            }
                                            object5 = (ListView)object10;
                                            try {
                                                if (WindowViewHandlerBase$2.b("\u00a2", (Object)WindowViewHandlerBase$2.b("\u00a2", (Object)object, (long)4148647544323436567L, (long)l), (long)4147838782564952085L, (long)l) != null) {
                                                    WindowViewHandlerBase$2.b("p", (Object)object5, (Object)WindowViewHandlerBase$2.b("\u00a2", (Object)WindowViewHandlerBase$2.b("\u00a2", (Object)object, (long)4148647544323436567L, (long)l), (long)4147838782564952085L, (long)l), (long)4145635799742705249L, (long)l);
                                                    return (2 ^ 3) != 0;
                                                }
                                            }
                                            catch (class_151 class_15126) {
                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15126, (long)4149636624079136181L, (long)l);
                                            }
                                        }
                                        object8 = false;
                                    }
                                    object3 = object8;
                                    try {
                                        object4 = object10;
                                        if (callSite2 == false) break block97;
                                        if (!(object4 instanceof TabbedView)) break block98;
                                    }
                                    catch (class_151 class_15127) {
                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15127, (long)4149636624079136181L, (long)l);
                                    }
                                    object6 = (TabbedView)object10;
                                    object4 = object5 = WindowViewHandlerBase$2.b("p", (Object)object6, (long)4149124408007401979L, (long)l);
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (callSite2 == false) break block97;
                                                            if (object4 == null) break block98;
                                                        }
                                                        catch (class_151 class_15128) {
                                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15128, (long)4149636624079136181L, (long)l);
                                                        }
                                                        object4 = object5;
                                                        if (callSite2 == false) break block97;
                                                    }
                                                    catch (class_151 class_15129) {
                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15129, (long)4149636624079136181L, (long)l);
                                                    }
                                                    if (WindowViewHandlerBase$2.b("p", (Object)object4, (double)d, (double)d2, (long)4152264305489497688L, (long)l) == false) break block98;
                                                }
                                                catch (class_151 class_15130) {
                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15130, (long)4149636624079136181L, (long)l);
                                                }
                                                object7 = WindowViewHandlerBase$2.b("p", (Object)object, (Object)object5, (double)d, (double)d2, (int)n, (long)4146782119958741730L, (long)l);
                                                if (callSite2 == false) break block99;
                                            }
                                            catch (class_151 class_15131) {
                                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15131, (long)4149636624079136181L, (long)l);
                                            }
                                            if (object7 == false) break block98;
                                        }
                                        catch (class_151 class_15132) {
                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15132, (long)4149636624079136181L, (long)l);
                                        }
                                        object7 = 4 ^ 5;
                                    }
                                    catch (class_151 class_15133) {
                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15133, (long)4149636624079136181L, (long)l);
                                    }
                                }
                                object3 = object7;
                            }
                            object4 = object10;
                        }
                        object6 = WindowViewHandlerBase$2.b("p", (Object)WindowViewHandlerBase$2.b("p", (Object)object4, (long)4149555030794714179L, (long)l), (long)4146879218398582112L, (long)l);
                        while (WindowViewHandlerBase$2.b("p", (Object)object6, (long)4148469134770140503L, (long)l) != false) {
                            CallSite callSite8;
                            block105: {
                                Object object11;
                                block104: {
                                    Object object12;
                                    block103: {
                                        block101: {
                                            block102: {
                                                object5 = (WindowContent)((Object)WindowViewHandlerBase$2.b("p", (Object)object6, (long)4148750233762966266L, (long)l));
                                                try {
                                                    try {
                                                        object2 = WindowViewHandlerBase$2.b("p", (Object)WindowViewHandlerBase$2.b("p", (Object)WindowViewHandlerBase$2.b("\u00a2", (Object)object, (long)4152000004354388454L, (long)l), (long)4152056538138335846L, (long)l), (Object)object5, (double)d, (double)d2, (int)n, (Object)object10, (long)4151798317598985571L, (long)l);
                                                        if (callSite2 == false) break block100;
                                                        if (callSite2 == false) break block101;
                                                    }
                                                    catch (class_151 class_15134) {
                                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15134, (long)4149636624079136181L, (long)l);
                                                    }
                                                    if (object2 != false) {
                                                    }
                                                    break block102;
                                                }
                                                catch (class_151 class_15135) {
                                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15135, (long)4149636624079136181L, (long)l);
                                                }
                                                object3 = 4 ^ 5;
                                                if (callSite2 != false) continue;
                                            }
                                            object12 = n;
                                        }
                                        try {
                                            if (callSite2 == false) break block103;
                                            if (object12 != 3 >> 1) continue;
                                        }
                                        catch (class_151 class_15136) {
                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15136, (long)4149636624079136181L, (long)l);
                                        }
                                        try {
                                            object11 = object5;
                                            if (callSite2 == false) break block104;
                                            object12 = WindowViewHandlerBase$2.b("p", (Object)object11, (double)d, (double)d2, (long)4152264305489497688L, (long)l);
                                        }
                                        catch (class_151 class_15137) {
                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15137, (long)4149636624079136181L, (long)l);
                                        }
                                    }
                                    if (object12 == 0) continue;
                                    object11 = object5;
                                }
                                try {
                                    callSite8 = WindowViewHandlerBase$2.b("p", (Object)object11, (long)4149269383000480349L, (long)l);
                                    if (callSite2 == false) break block105;
                                    if (callSite8 == null) continue;
                                }
                                catch (class_151 class_15138) {
                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15138, (long)4149636624079136181L, (long)l);
                                }
                                callSite8 = WindowViewHandlerBase$2.b("\u00a2", (Object)WindowViewHandlerBase$2.b("\u00a2", (Object)object, (long)4148647544323436567L, (long)l), (long)4149871774079418403L, (long)l);
                            }
                            WindowViewHandlerBase$2.b("p", (Object)callSite8, (Object)WindowViewHandlerBase$2.b("p", (Object)object5, (long)4149269383000480349L, (long)l), (long)4146537626308403241L, (long)l);
                            if (callSite2 != false) continue;
                        }
                        object2 = WindowViewHandlerBase$2.b("p", (Object)object10, (double)d, (double)d2, (long)4152264305489497688L, (long)l);
                    }
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            if (callSite2 == false) break block106;
                                            if (object2 == false) break block107;
                                        }
                                        catch (class_151 class_15139) {
                                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15139, (long)4149636624079136181L, (long)l);
                                        }
                                        object2 = n;
                                        if (callSite2 != false) {
                                        }
                                        break block106;
                                    }
                                    catch (class_151 class_15140) {
                                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15140, (long)4149636624079136181L, (long)l);
                                    }
                                    if (object2 != (4 ^ 5)) break block107;
                                }
                                catch (class_151 class_15141) {
                                    throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15141, (long)4149636624079136181L, (long)l);
                                }
                                callSite = WindowViewHandlerBase$2.b("p", (Object)object10, (long)4149269383000480349L, (long)l);
                                if (callSite2 == false) break block108;
                            }
                            catch (class_151 class_15142) {
                                throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15142, (long)4149636624079136181L, (long)l);
                            }
                            if (callSite == null) break block107;
                        }
                        catch (class_151 class_15143) {
                            throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15143, (long)4149636624079136181L, (long)l);
                        }
                        callSite = WindowViewHandlerBase$2.b("\u00a2", (Object)WindowViewHandlerBase$2.b("\u00a2", (Object)object, (long)4148647544323436567L, (long)l), (long)4149871774079418403L, (long)l);
                    }
                    catch (class_151 class_15144) {
                        throw WindowViewHandlerBase$2.b("\u00dc", (Object)class_15144, (long)4149636624079136181L, (long)l);
                    }
                }
                WindowViewHandlerBase$2.b("p", (Object)callSite, (Object)WindowViewHandlerBase$2.b("p", (Object)object10, (long)4149269383000480349L, (long)l), (long)4146537626308403241L, (long)l);
            }
            object2 = object3;
        }
        return (boolean)object2;
    }

    public WindowViewHandlerBase$2(WindowHandlerBaseImpl c_8137F7, WindowHandlerBaseImpl object) {
        WindowViewHandlerBase$2 c_7EC181 = object2;
        Object object2 = object;
        object = c_7EC181;
        ((WindowViewHandlerBase$2)object).field401 = c_8137F7;
    }

    static {
        WindowViewHandlerBase$2.b();
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 43;
            case 1 -> 34;
            case 2 -> 58;
            case 3 -> 35;
            case 4 -> 63;
            case 5 -> 14;
            case 6 -> 40;
            case 7 -> 50;
            case 8 -> 59;
            case 9 -> 24;
            case 10 -> 32;
            case 11 -> 51;
            case 12 -> 12;
            case 13 -> 20;
            case 14 -> 62;
            case 15 -> 23;
            case 16 -> 21;
            case 17 -> 10;
            case 18 -> 52;
            case 19 -> 53;
            case 20 -> 2;
            case 21 -> 39;
            case 22 -> 5;
            case 23 -> 8;
            case 24 -> 27;
            case 25 -> 31;
            case 26 -> 57;
            case 27 -> 44;
            case 28 -> 18;
            case 29 -> 46;
            case 30 -> 15;
            case 31 -> 29;
            case 32 -> 28;
            case 33 -> 48;
            case 34 -> 6;
            case 35 -> 0;
            case 36 -> 60;
            case 37 -> 13;
            case 38 -> 36;
            case 39 -> 42;
            case 40 -> 30;
            case 41 -> 61;
            case 42 -> 55;
            case 43 -> 9;
            case 44 -> 26;
            case 45 -> 49;
            case 46 -> 38;
            case 47 -> 41;
            case 48 -> 56;
            case 49 -> 47;
            case 50 -> 33;
            case 51 -> 22;
            case 52 -> 11;
            case 53 -> 37;
            case 54 -> 25;
            case 55 -> 16;
            case 56 -> 4;
            case 57 -> 3;
            case 58 -> 19;
            case 59 -> 54;
            case 60 -> 1;
            case 61 -> 7;
            case 62 -> 17;
            default -> 45;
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
        WindowViewHandlerBase$2.f[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = e;
        e[0] = "\tQ\u0014I\u0007N\u0015K\u0016\u0015\u001dZ\u0005H]\u0004\u0019R\u0003M\u0007I\u0014K\u000f\r\u0006\u000e[L\u000fM\u0017\b\u0002\u0015\u0005L\u001d\u0013\u0010U\u0012\r$\u000e\u001b_\tT0\b\u001bO\u0003M\u0007";
        objectArray[1] = Double.TYPE;
        WindowViewHandlerBase$2.f[1] = "java/lang/Double";
        objectArray[2] = "\u001d$\u00182{\u0018\u0001>\u001ana\f\u0011=Q\u007ff\u001f\u0017x\u0016r}\b\u00000\u001e\u007fl\u001e\\\u001f1}d\b\u0016";
        objectArray[3] = "\u0015:+ML\u0016\u001e5:\u00021\u000e\r23K";
        objectArray[4] = "x:Of_7d M:E#t#\u0006+A+r&\\fL2~f]!\u00035~&L'Zla!M?\u0003\u0011t:G$A#u$M\u001eD'`";
        objectArray[5] = Boolean.TYPE;
        WindowViewHandlerBase$2.f[5] = "java/lang/Boolean";
        objectArray[6] = "Qea0Y\nM\u007fclC\u001e]|(}G\u0016[yr0J\u000fW9sw\u0005\bWybq\\QH~ci\u0005+_ud{O)Wrq";
        objectArray[7] = ".H<6\u0003\f2R>j\u0019\u0018\"Qu{\u001d\u0010$T/6\u0010\t(\u0014.q_\u000e(T?w\u0006W7S>o_.(T?w\u0006/(_,";
        objectArray[8] = Void.TYPE;
        WindowViewHandlerBase$2.f[8] = "java/lang/Void";
        objectArray[9] = ")Z(]a\u001d5@*\u0001{\t%Ca\u0010\u007f\u0001#F;]r\u0018/\u0006=\u0016}\f#Za\u0015|\u00062\u0006\u00065|\u00062z*\u001dw\r4M=";
        objectArray[10] = "$>8!T\u001c:6\"n6\u0000=+";
        objectArray[11] = Integer.TYPE;
        WindowViewHandlerBase$2.f[11] = "java/lang/Integer";
        objectArray[12] = "!\"Q\u0003TP=8S_ND-;\u0018NJL+>B\u0003GU'~PHGQ;\"S\u0003QL 4YZ\br'>RBQ";
        objectArray[13] = "\u001f}9\u0016v\t\u0001u#Y\u0011\b\u0010n.\u00037\u000e";
        objectArray[14] = ",#\u0010IPV09\u0012\u0015JB :Y\u0004NJ&?\u0003ICS*\u007f\u0002\u000e\fT*?\u0013\bU\r\u00148\u0019\u0003MT\u0000>\u0019\u0013GM7\u0019\u0016\tFO&#5\u0006QF";
        objectArray[15] = "\u0001(tf:|\u001d2v: h\r1=+$`\u000b4gf!d\u001e6=\u0500";
        objectArray[16] = "\u001b\u0010!t\"|\u0007\n#(8h\u0017\th9<`\u0011\f2t1y\u001dL33~~\u001d\f\"5''\u0002\u000b#-~E\u001d\u00112\f9l\u0003";
        objectArray[17] = "\u0005</Vp3\u0019&-\nj'\t%f\u001bn/\u000f <Vc6\u0003`=\fk*\u0019`'\u001ah#\t:;VQ%\u0018!$\u0014`'\u0018";
        objectArray[18] = "v\u00054G\u0011\u0000j\u001f6\u001b\u000b\u0014z\u001c}\n\u000f\u001c|\u0019'G\u0002\u0005pY!\f\r\u0011|\u0005} 1\u0010w\u00136\u001b\u0006\u0007+3";
        objectArray[19] = "f)\u0001Z5b{<Yxtoc:";
        objectArray[20] = "</\f48F7 \u001d{YH<+\u0019!";
        objectArray[21] = "\u001bl\u00141?\u001c\u0007v\u0016m%\b\u0017u]|!\u0000\u0011p\u00071$\u0004\u0004r]\u02df";
        objectArray[22] = "3`]\u001bM\f3`JGA\u0003)+JYA\u0016.Z\u0018\u0000\u0011";
        objectArray[23] = Float.TYPE;
        WindowViewHandlerBase$2.f[23] = "java/lang/Float";
        objectArray[24] = "\u0001Jyn\u007f5\u001dP{2e!\rS0#a)\u000bVjnl0\u0007\u0016k)#7\u0007Vz/zn\u0018Q{7#\f\u0007Kj\u0016d%\u0019\u001c]/a5\u0003V";
        objectArray[25] = "gQqShA{Ks\u000frUkH8\u001euFm\rc\tsX{\rU\u0012v[zvb\u0014vG";
        objectArray[26] = "\u0001kaL V\u001dqc\u0010:B\rr(\u0001>J\u000bwrL3S\u00077t\u0007<G\u000bk(+\u0001@\u0007ju\r B\fuc";
        objectArray[27] = "\u0001\u001a\u0019\b\u0002M\u001d\u0000\u001bT\u0018Y\r\u0003PE\u001cQ\u000b\u0006\n\b\u0019U\u001e\u0004P\u04ac";
        objectArray[28] = "~t):_\nbn+fE\u001erm`wA\u0016th::L\u000fx(;}\u0003\bxh*{ZQgo+c\u0003,xk>xH)xc9";
        objectArray[29] = "U]V@Z\u0005IGT\u001c@\u0011YD\u001f\rD\u0019_AE@I\u0000S\u0001D\u0007\u0006\u0007SAU\u0001_^mF_\nG\u0007rN_\nD\u0015HmP\u001dM";
        objectArray[30] = "\u0000p\u0016o\u00152\u001cj\u00143\u000f&\fi_\"\u000b.\nl\u0005o\u00067\u0006,\u0004(I0\u0006l\u0015.\u0010i\u0019k\u00146I\u000b\u0006q\u0005\u0017\u000e\"\u0018&=(\u00143&v\u0014,1.\nu";
        objectArray[31] = "<(Dw.\u001d 2F+4\t01\r:0\u000164Ww=\u0018:tV0r\u001f:4G6+F\u00043M=3\u001f\u00053F.\u0014\t=>O<.*2)F";
        objectArray[32] = ",\u0016f3\n92\u001e||g#*\u001bu1P%)\u0019";
        objectArray[33] = "\u0000\u001bTNx\u0019\u001c\u0001V\u0012b\r\f\u0002\u001d\u0003f\u0005\n\u0007GNk\u001c\u0006GA\u0005d\b\n\u001b\u001d)X\t\u0001\rV\u0012k\u000e\u0003\f\u0001$";
        objectArray[34] = "@bc\u0002N<N \u0011\f]%.\u001ai\u001cPhOb \u0003ZY";
        objectArray[35] = "e\u007fi%\u0016}z%-t+jn9I'Min?~0+ny~)qLoy+\u007fJ";
        objectArray[36] = "\bs*P1KJt6A\u0000Z\\v\u0005Z{MUc8}iP\\\nsUkWP4r@rT1";
        objectArray[37] = "D*N\u0006\\y\u0002>Q\u001d#~\u0004\u000fK\u001dLp\u001e%^/He\u0018'U\u001eJe09P\f#$\u001c#Q\u0017\u0013s\u00043]t";
        objectArray[38] = "rwk\bW{ $k\u0000ha#fN\f\u0014{0w[\u000e\u0002D/wxgU\"%~7Z\u0006q5d\u0007YSc%{v\u001dY\u007fu\u001a";
        objectArray[39] = "\u001eOxQ~-\u0010\r\n_m4q7rO`y\u0011O;PjH";
        objectArray[40] = "sn?5`0|ay'\u00029 wY)x7+d]4n*-\u000b8;i4,59.p7Ms}53f5:b?\u0002";
        objectArray[41] = "I\u0016jJ\u00145\u000fJn\u0010vu\u0017Zl.I|\u0012U>\u0016Jj\u0011M\u0001";
        objectArray[42] = "\u000b0r0#\u0013\u0005r\u0000*0\neHx.=G\u00040117vL7``m\u000e\u0005(jQ";
        objectArray[43] = "\u0016\u0010\u0016yl\t]\u001aI~\u0011\u0007K\t|\u007fv\u0014x\u0014Kg\u0011U\u001e\u001eB(,\u0006M\u000eX\u0018";
        objectArray[44] = "NF+-\u0007\"QT}{j9JQ|p\u0007\u0007BZoQ\r$XZ[p\u000b2@Z|\u0014WaHS )\u00042XI\u0010l\u00159\u0012\u0007h%\n3#Oot[i[\u0006p~jfQSm+ReGPu\u0014Q:CWs$\u0006\"S[\u0010";
        objectArray[45] = ">D\u0005i]7l\u0017\u0005ab9oU5o\b\bcD\u0016F\u000f7mI\u0015\u0006\u001a)b\u0018Y~S6h)";
        objectArray[46] = "o\u007f\u0004}d9:?\u000be\r2y/\u000ffq5yN\f7i#j/Ywf;\u0003";
        objectArray[47] = "<ce\u001d)bz?aGK8\u007f0t\u00107>y]?\u0014)!n1c\u0017.;\u0003";
        objectArray[48] = "Q\u0011N\u0007O\u0013\u0017MJ]-A\u0002Cl\u0007I(\u000bWZ\u0002LA\n]I\u0000-\u0013\rOE\u0000\u001dD\u0015_Ic";
        objectArray[49] = "\u000287\b]\u0000\r7q\u001a?\nF4u3C\u001c];eh\u0005\bW?kV\u0004\u001dN<\n\u0010@\u0006\rmrY_\f<%u\b\u000eVDlj\u0002?YN9wW\u0007ZX:ohG\u0019\\l:\u0010\u000e\u0006V]";
        objectArray[50] = "D.@1\f$Jl2?\u001f=51T,(,\u001d:_*\u001f;{hWm\u0012#\u001dgX+\u0000A";
        objectArray[51] = ">\u0003\\\u000b\u0005<)MW\u0017{$>ZY\f\u0016\u001e:ZY\u0005\u0001\u000f0ZI\u0005\u001d8W\u0003M\u001a\u001a:2\r\u000fh\u0003;7\r\u0005\u0010J$=<M\u0017\u001bugD\u0004\b\u0011Dj\u0004^\fKy9WN\u0016{zlE^\t\n>fY\u000eh";
        objectArray[52] = "OFcT-F\u0019\n(W]\u0203&\u0007![9\u0015\u001bTrK#";
        objectArray[53] = "3k\u001bE}\u00194a\u0003\u0004\u0017G4,0\u001csU<6\u0000{(\u001624\u0019@nJ6n{";
        objectArray[54] = "\u0013qk,Y\u0017@\"{6iQC5^)\u0004Un$a'\tV.1\u007f(X\u001aVx`\"i\u0014\u00150k)\u0018P\u001f,;H";
        objectArray[55] = "=\u000ehc\u0004<(Muib?:\u0000Vk\u0004<:\u0006Lk\u0003?7\u0000\f~\u001d0fLt7\u0002:W\u0004sfS`/Mllb((\u001c=6\u001aa7\u0016\f~\u001d0fLt7\u0002:W";
        objectArray[56] = "\u000b?cg\u007f\u0011^\u007fl\u007f\u0016\u001c\u000etdqlp\u000b?cg\u007f\u0011^\u007fl\u007f\u0016";
        objectArray[57] = "h[]\u000406}\u0018@\u000eV5oUc\f06oS~\u000f8!oU9\u0019):3\u0019AP60\u0002QF\u0001gjz\u0018Y\u000bV\"}I\bQ.kbC9\u0019):3\u0019AP60\u0002";
        objectArray[58] = "N/}rTG\u001d|mhd\u0001\u001ekHw\t\u0005,vzj\u0004z\u000bhv'T\u0002Bw|\u0016ZA\n|wg\u001eK\u0016,\u0016";
        objectArray[59] = "/~k0:hijt+Eayk_%#ryqh\u0002(o{whB=qt&$:tn~\u0017";
        objectArray[60] = "0cw\u0014\u0016\u00127ioU|X=\"k`\rh=<jO\u001a#5!&J\u0016Ie:(G|\u001da!|K\rYk=,*";
        objectArray[61] = "c\u0019aE}'0Jq_Mu3]U@!f>!r^-+nY;A'\u001a";
        objectArray[62] = "#O.\\im\"O{\nRf2\\j<?a4\\s\t6gHMj\u0006c:0\u0004u\fRr7U$V*;(_\u0015\u001e-jy\u0005mW2`HMj\u0006c:0\u0004u\fR5:QhYj6,Rpfl11^t\u0017(;-\u000e\u0015";
        objectArray[63] = "\u0006x`\u00016\u0002S8o\u0019_).\u0000O9_\u000f[-\u007f\u0013>Z\u001b\"g";
        objectArray[64] = "$JNO8\u001ar\u0006\u0005LH\u0392M\t\n@,\u001bvOVDv";
        objectArray[65] = "<\u0015t{\u001f zIp!}tnW\u001f \u000f\u007f~\u0014'#\u0019|f+r}\u0019vf\u0017xs\u001ek\u0003";
        objectArray[66] = "w\u0019|\u000fM\u001a$Jl\u0015}H']W\u0006\u001cH*]\u0017\u0013\u0002G{\u0011oZ\u001dMJ";
        objectArray[67] = "J\u00114:\u000ff\f\u0005+!pl\u000b\u0011$\u0004\u001dd\r\u0011\u001aH\b\u007f\u0011I{0A`\u001b";
        objectArray[68] = "\u0019RvMuy\u0006@ \u001b\u0018htM$\u0014t3\u001bY \n`\u0002\u001aJ-\u0018)m\u000eN3\f\u0018";
        objectArray[69] = "|4\u0001\u0013n:/g\u0011\t^h,p!\u00108{,j\u0016wa9*h\bL'e.2j";
        objectArray[70] = "\u0013*. O\u0016\u0012*{vt\u001d\u00029j]\t\r\u001c1sw\u0018+\u0015;is\u0012\u001e\u001c=\u0015b\u000b\u0011I`m+\u0014\u001bx(jzEA\u0000aupt\t\u00070$*\f@\u0018:\u0015b\u000b\u0011I`m+\u0014\u001bx?,kH\u0003\u0012*d!LqG\"qgKID4r\u007ftN\n4h%LM\u001c7p\u001aJJ\u0001;tk\u000e@\u001dk\u0015";
        objectArray[71] = "\u0011\u000eU~n\u000e\u0010\u000e\u0000(U\u0005\u0000\u001d\u0011\u001e8\u0002\u0006\u001d\b+1\u0004=\t\u0012 4\u000f\u0017t\u0016;5XJ\f_$?i\u0002\u000b\u000eue\u0011K\u0014\u0004D-\u0016\u001aE^<d\t\u0010t\u0016;5XJ\f_$?i\u0015M\u001fx'\u0003\u0000\u0005U|UV\b\u0010\u0013{mU\u001e\u0013\u000bDkR\u0003\u001f\u000f5/X\u001fOn";
        objectArray[72] = "=B{ \u001d>:Hcaw`:\u0005@y\rs\u001c\u001e\u007fc\u0012iW\u0016b/\u0017e=Fy!\u001a\u000f";
        objectArray[73] = "\u0007\\\u0013VeK\t\u001eaXvRsC\u0007Kv^Da\fQf.\u0007\u001a\nSy\u0015AF\u000e\t\u001b";
        objectArray[74] = "rhX\\R1g+EV4&s`[]P]`e\\\b\u0004%)zV9\u000f>xz_\tX&hv<\u0007\u000f$s{MC\u00058#\u001a";
        objectArray[75] = "#\u001a\u0019;;\u0014<\bOmV\u018dNPK}$\u0010(\u0016_b?o$\u0019Fg0\u00031Z[mV\u00171\u000b\u00132.^.\u0001\"z)\u000f\u007f[Z36\u0005N\u0013]bg_6ZBhV";
        objectArray[76] = "\tn\f93Y\u000bs\u0000:\u0002O\u0013{\u0006:zZ\u0013\u007f\u0006*s3V`\u0004<=\u000bUv\u0007$\u0002\\Pc\\3hI\u0018)XA=A\ro_y>W\u000ew`";
        objectArray[77] = "@Y&llU\u0006M9w\u0013H\u0016L\u0015dz\\\u0014Q?q\\I\u001aHY%pS\u001bSirhC\u00170!as\u0002KHh~y3E\u000b urB\u0001\u0001<%\u0013";
        objectArray[78] = "\\[rQb\u0019R\u0019\u0000_q\u00009Nf\\q\u0006\u000eY\u0000[fGY\u0018gZf\u0012\u000f#";
        objectArray[79] = "\u0006\u000e\u0012N6$T]\u0012F\t*W\u001f7Ju$D\u000e\"Hc\u001b[\u000e\u0001!4}Q\u0007N\u001cg.A\u001d~";
        objectArray[80] = "J\u001f(\u0012\u007f\u0015\u0016\u001c/\b\u0012\u001f\u0016\u00026j\u007f\u001b\u001f\u001f/Vu\u0015\u0018\u0002J";
        objectArray[81] = "\"s0!\b\u0006<!=3jG$5\t:\u000bD8*(\u001b\rOCsi(\u0001^27c4Q?";
        objectArray[82] = "@b\u0007\b\nB\u0006>\u0003Rh\u0018\u0004\u0011\t\u0014\u0014\b\u007fg\u000f\f\b\u001aO0\u0017\u001c\u0004y";
        objectArray[83] = "\tc\"j[<\u000ei:+1l\u0018\u0003%.MD\u00183/2]l\u00057BoRm\u0003;r8J}\u000fX";
        objectArray[84] = "ovg\u0015h 3u`\u000f\u0005,7`C\u0000u0^ f\re/nw~\u001diL";
        objectArray[85] = "_\u0007G*\u001cuV\u0016\u000b  \u0474=T\u000b<]u\u0005W\u001d?EJ";
        objectArray[86] = "x<\u000f'cpg.Yq\u000e\u03e2\u0015$Hdj{vr\u0004/i";
        objectArray[87] = "t_zMpE2KeV\u000fL\"J^TuD+RoVu#%DaZiO0\u0007|P\u000f";
        objectArray[88] = "Pr_\u0005]&N R\u0017?dZ-F\u000eXe{+MuG`Q}\r\r\u000e\u007f[LE\n_.\u00014\f\u0015U\u001fI3]D\u000fg\u0000,WuG`Q}\r\r\u000e\u007f[L\u0003NFtP=GDZ$1";
        objectArray[89] = "T\u001f]R\u000f'\u0004\u0004S_e\"V\u001a*[\u0000 ;\\\u0002Y\u0007,\u0005]\u0017@\u0004M";
        objectArray[90] = "#E@C{H([E\u0017C],I~M.Y\u001eTLP#c&YAB\"K;5XS#\u0017qM\u0011L)&\u007f\u000eYG\"W;\u0004E\u0017C";
        objectArray[91] = "c\"Uy<`%6JbCm1-q`9a</*0 f8(\u001ag8v4K";
        objectArray[92] = "#\u0004\u0014[y\u0010$\u000e\f\u001a\u0013N$C?\u0002w\\,Y+\u0004\u007f])?\u001b\u001c\"A#UK\u0007,LIG\u000b\u0005\"\u00111\u000e\u0014\u000f\u0013";
        objectArray[93] = "\u000bH\n\u0007\r\u000f]\u0004A\u0004}\u00bbb[\tR\u001d\u0006\b\u000b\u0012\\\u0010";
        objectArray[94] = "O\u00040{\u0016pF\u0001.ff\"A\u0002\u0013w\u0000!K\u0001\u0007q\u0002*V~|sV,Q\u001f7y\t+,\u0012}r\u001d$MG=}\u0005M";
        objectArray[95] = "ZF1aY0SW}ke\u01e18\u0015}w\u00180\u0000\u0016kt\u0000\u000f";
        objectArray[96] = "\rO\bt!/X\u000f\u0007lH!\f\u00026@\u0002N^\f\brwv]\u001a\u000bjH";
        objectArray[97] = "l\u0016~xMze\u0013`e=(b\u0010Ir[;b\n~UT!c\boo=.0\u0005akE9~\u000e}\u0015";
        objectArray[98] = "Xf\u0016e\u0010;V$de\u0015\u001e\u0000`\t~\u00032gf\u001bd_n\u001f/\u0004nn&\u0018~U4\u0016o\u0007td?\r>\u0007}Th\u0015.\u000b\u001e";
        objectArray[99] = "+7G{=\u0004,=_:WZ,pf9:P\u001fmJ:WQzn\u001c?h\nqg\u001eE";
        objectArray[100] = "{?nJ9\u0001)lnB\u0006\u000f*.^Ll\u001bGm<Nb\u0002|+`J8`";
        objectArray[101] = "=&/,)**h$0W2=\u007f*+:\u00173d=\"\u001c65r%\";Rka4.)7e#F7(2e)>~78Ta9/fb,(&%Wm&};pon0~#Ojj?}vr99/gFt424zv#,\"8\u0019";
        objectArray[102] = "'\u0013d \u000b]~\u001bi&oO\"\u0012nz\u0010p*\u0012ny\u0002JC\u0017xa\u0002@~\u001e}\u007f\u001f";
        objectArray[103] = "EMVV3iK\u000f$X p%TB[*sz\u0005A\u0007,q\u001bNKX+\f";
        objectArray[104] = "3%iQpC=g\u001bKcZ\\]cOn\u0017<%*Pd&t\"{\u0001>^==q0";
        objectArray[105] = "\u0010-_28GB~_:\u0007IA<x:aZA&O]8\u0018G$Qf~DC~3";
        objectArray[106] = "}\u0001ML60|\u0001\u0018\u001a\r;l\u0012\t1p+r\u001a\u0010\u001ba\u000bl\u001a\u001f\u0010b3{{\u000e\tmf&\u0003G\u0016gWn\u0004\u0016G=/'\u001b\u001cvu(vJF\u000e<7|{\u000e\tmf&\u0003G\u0016gWyB\u0007J\u007f=l\nMN\rhd\u001f\u000bI5kr\u001c\u0013v2%r\u0006IN13q\u001evH6.}\u001a\u0007\f<2-{";
        objectArray[107] = "|mH\u0007;\u0000i.U\r]\u0007rvI\u001a]Wu\u007fL\u0001m\u0000mo@b%\u0013v.\u001c\u001al\f|\u001fT\u001d=]&g\u001d\u00027l($U\t<\u001dl.IY]";
        Object[] objectArray2 = objectArray;
        objectArray[108] = ">#bG\u007f\u00181,$U\u001d\u0011m:\u0011@{\u0002@+>H}\u0002\u0000> G,Nxw?M\u001d";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = WindowViewHandlerBase$2.e(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                WindowViewHandlerBase$2.e[n] = clazz = Class.forName(f[n]);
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
        Field field = WindowViewHandlerBase$2.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = WindowViewHandlerBase$2.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = WindowViewHandlerBase$2.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowViewHandlerBase$2.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowViewHandlerBase$2.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowViewHandlerBase$2.c(clazz3, string2, clazz2)) != null) {
                    WindowViewHandlerBase$2.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowViewHandlerBase$2.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowViewHandlerBase$2.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowViewHandlerBase$2.f(1477117942109889L, 0L);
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
        Method method = WindowViewHandlerBase$2.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = WindowViewHandlerBase$2.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = WindowViewHandlerBase$2.e(l, l2);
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
                clazz3 = WindowViewHandlerBase$2.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowViewHandlerBase$2.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowViewHandlerBase$2.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowViewHandlerBase$2.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowViewHandlerBase$2.f(1477117942109889L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowViewHandlerBase$2.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowViewHandlerBase$2.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowViewHandlerBase$2.f(1477117942109889L, 0L);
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
            if (c == '\u00a2' || c == 'c' || c == '\u00c1' || c == '\u00f5') {
                field = WindowViewHandlerBase$2.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = WindowViewHandlerBase$2.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'p' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = WindowViewHandlerBase$2.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/WindowViewHandlerBase$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(WindowViewHandlerBase$2.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

