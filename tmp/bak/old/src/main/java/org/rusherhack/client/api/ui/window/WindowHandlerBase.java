/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
package org.rusherhack.client.api.ui.window;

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
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase$WindowSide;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class WindowHandlerBase
extends ElementHandlerBase<Window> {
    private static final long b = RusherhackImpl47.a(3174940661003371804L, 2423059284467103040L, MethodHandles.lookup().lookupClass()).a(131070808487346L);
    private static final Object[] p = new Object[102];
    private static final String[] q = new String[102];

    @Override
    public void initialize() {
    }

    @Override
    public void renderElement(Window window, RenderContext object, double d, double d2) {
        block10: {
            boolean bl;
            long l;
            block12: {
                block11: {
                    Object object2;
                    l = b ^ 0x56EFA0471B61L;
                    WindowHandlerBase windowHandlerBase = object2;
                    object2 = object;
                    object = windowHandlerBase;
                    CallSite callSite = WindowHandlerBase.e("\u00d5", (long)-7455458032122463523L, (long)l);
                    CallSite callSite2 = WindowHandlerBase.e("n", (Object)object, (long)-7451563482107401310L, (long)l);
                    WindowHandlerBase.e("n", (Object)object2, (long)-7453733807599847090L, (long)l);
                    CallSite callSite3 = callSite;
                    CallSite callSite4 = WindowHandlerBase.e("n", (Object)callSite2, (long)-7453545256967798801L, (long)l);
                    try {
                        if (callSite4 == false) {
                            WindowHandlerBase.e("n", (Object)callSite2, (Object)WindowHandlerBase.e("n", (Object)object2, (long)-7451810424613129891L, (long)l), (Object)WindowHandlerBase.e("n", (Object)object, (long)-7452077300451991312L, (long)l), (long)-7451962376396778435L, (long)l);
                        }
                    }
                    catch (class_151 class_1512) {
                        throw WindowHandlerBase.e("\u00d5", (Object)class_1512, (long)-7454711280516317124L, (long)l);
                    }
                    Window window2 = window;
                    object2 = WindowHandlerBase.e("n", (Object)window2, (long)-7452121420078333469L, (long)l);
                    Object object3 = object;
                    WindowHandlerBase.e("n", (Object)object3, (Object)window, (double)d, (double)d2, (long)-7455281544172985155L, (long)l);
                    CallSite callSite5 = WindowHandlerBase.e("n", (Object)object3, (Object)WindowHandlerBase.e("U", (long)-7455864641132919858L, (long)l), (long)-7455706077755137336L, (long)l);
                    CallSite callSite6 = WindowHandlerBase.e("n", (Object)object3, (Object)WindowHandlerBase.e("U", (long)-7454427412439816568L, (long)l), (long)-7455706077755137336L, (long)l);
                    reference var13_11 = WindowHandlerBase.e("n", (Object)window2, (long)-7453507656716328825L, (long)l) + (double)callSite5;
                    reference var15_12 = WindowHandlerBase.e("n", (Object)window2, (long)-7455982313914026478L, (long)l) + (double)callSite6;
                    reference var17_13 = WindowHandlerBase.e("n", (Object)window2, (long)-7453222706437294480L, (long)l) - (double)callSite5 - (double)WindowHandlerBase.e("n", (Object)object, (Object)WindowHandlerBase.e("U", (long)-7455304570625537596L, (long)l), (long)-7455706077755137336L, (long)l);
                    reference var19_14 = WindowHandlerBase.e("n", (Object)window2, (long)-7454192667118731989L, (long)l) - (double)callSite6 - (double)WindowHandlerBase.e("n", (Object)object, (Object)WindowHandlerBase.e("U", (long)-7451535222612665003L, (long)l), (long)-7455706077755137336L, (long)l);
                    try {
                        WindowHandlerBase.e("n", (Object)object2, (double)var13_11, (long)-7455785979118184490L, (long)l);
                        WindowHandlerBase.e("n", (Object)object2, (double)var15_12, (long)-7452197655869792984L, (long)l);
                        Object object4 = object2;
                        WindowHandlerBase.e("n", (Object)object4, (double)var17_13, (long)-7452917991070832573L, (long)l);
                        WindowHandlerBase.e("n", (Object)object4, (double)var19_14, (long)-7453035867330124132L, (long)l);
                        CallSite callSite7 = callSite2;
                        WindowHandlerBase.e("n", (Object)callSite7, (double)var13_11, (double)var15_12, (double)var17_13, (double)var19_14, (long)-7455121462151566147L, (long)l);
                        WindowHandlerBase.e("n", (Object)WindowHandlerBase.e("n", (Object)object, (long)-7455632542746071339L, (long)l), (Object)object2, (double)d, (double)d2, null, (long)-7452767559279006922L, (long)l);
                        WindowHandlerBase.e("n", (Object)callSite7, (long)-7454445426948593476L, (long)l);
                        if (callSite4 == false) {
                            WindowHandlerBase.e("n", (Object)callSite2, (long)-7452851993429306376L, (long)l);
                        }
                    }
                    catch (class_151 class_1513) {
                        throw WindowHandlerBase.e("\u00d5", (Object)class_1513, (long)-7454711280516317124L, (long)l);
                    }
                    try {
                        try {
                            if (callSite3 != null) break block10;
                            if (WindowHandlerBase.e("\u00d5", (long)-7453331860269580380L, (long)l) == false) break block11;
                        }
                        catch (class_151 class_1514) {
                            throw WindowHandlerBase.e("\u00d5", (Object)class_1514, (long)-7454711280516317124L, (long)l);
                        }
                        bl = false;
                        break block12;
                    }
                    catch (class_151 class_1515) {
                        throw WindowHandlerBase.e("\u00d5", (Object)class_1515, (long)-7454711280516317124L, (long)l);
                    }
                }
                bl = true;
            }
            WindowHandlerBase.e("\u00d5", (boolean)bl, (long)-7452375681117139671L, (long)l);
        }
    }

    @Override
    public boolean isElementHovered(Window iDraggable, double d, double d2) {
        double d3;
        block20: {
            block21: {
                long l = b ^ 0x5FB5797389C2L;
                WindowHandlerBase windowHandlerBase = iDraggable2;
                IDraggable iDraggable2 = iDraggable;
                iDraggable = windowHandlerBase;
                IDraggable iDraggable3 = iDraggable2;
                double d4 = ((ElementBase)((Object)iDraggable3)).getX();
                double d5 = ((ElementBase)((Object)iDraggable3)).getY();
                double d6 = ((Window)iDraggable3).getWidth();
                double d7 = ((Window)iDraggable3).getHeight();
                String string = WindowViewHandlerBase.y();
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                d3 = d == d4 ? 0 : (d > d4 ? 1 : -1);
                                                if (string == null) break block20;
                                                if (d3 < 0) break block21;
                                            }
                                            catch (class_151 class_1512) {
                                                throw WindowHandlerBase.a(class_1512);
                                            }
                                            double d8 = d - (d4 + d6);
                                            d3 = d8 == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1);
                                            if (string == null) break block20;
                                        }
                                        catch (class_151 class_1513) {
                                            throw WindowHandlerBase.a(class_1513);
                                        }
                                        if (d3 > 0) break block21;
                                    }
                                    catch (class_151 class_1514) {
                                        throw WindowHandlerBase.a(class_1514);
                                    }
                                    d3 = d2 == d5 ? 0 : (d2 > d5 ? 1 : -1);
                                    if (string == null) break block20;
                                }
                                catch (class_151 class_1515) {
                                    throw WindowHandlerBase.a(class_1515);
                                }
                                if (d3 < 0) break block21;
                            }
                            catch (class_151 class_1516) {
                                throw WindowHandlerBase.a(class_1516);
                            }
                            double d9 = d2 - (d5 + d7);
                            d3 = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                            if (string == null) break block20;
                        }
                        catch (class_151 class_1517) {
                            throw WindowHandlerBase.a(class_1517);
                        }
                        if (d3 <= 0) {
                        }
                        break block21;
                    }
                    catch (class_151 class_1518) {
                        throw WindowHandlerBase.a(class_1518);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1519) {
                    throw WindowHandlerBase.a(class_1519);
                }
            }
            d3 = 0.0;
        }
        try {
            if (Setting.string140()) {
                WindowViewHandlerBase.string103("azaIVb");
            }
        }
        catch (class_151 class_15110) {
            throw WindowHandlerBase.a(class_15110);
        }
        return (boolean)d3;
    }

    @Override
    public boolean charTyped(char c) {
        block3: {
            IDraggable iDraggable;
            block2: {
                long l = b ^ 0xC68D1CC8088L;
                String string = WindowViewHandlerBase.y();
                WindowHandlerBase windowHandlerBase = iDraggable2;
                IDraggable iDraggable2 = RusherHackAPI.getWindowManager().getFocusedWindow();
                iDraggable = iDraggable2;
                try {
                    if (string == null) break block2;
                    if (iDraggable == null) break block3;
                }
                catch (class_151 class_1512) {
                    throw WindowHandlerBase.a(class_1512);
                }
                iDraggable = iDraggable2;
            }
            return ((Window)iDraggable).charTyped(c);
        }
        return false;
    }

    @Override
    public boolean consumeElementMouseRelease(Window window, double d, double d2, int n) {
        long l = b ^ 0x30D7E46FC339L;
        int n2 = n;
        WindowHandlerBase windowHandlerBase = this;
        boolean bl = 3 >> 2;
        Window window2 = window;
        window2.mouseReleased(d, d2, n2);
        window2.setDragging(bl, 0.0, 0.0);
        return bl;
    }

    @Override
    public void tick() {
        long l = b ^ 0x50E483DE8319L;
        String string = WindowViewHandlerBase.y();
        WindowHandlerBase windowHandlerBase = this;
        Object object = this = RusherHackAPI.getWindowManager().getVisibleWindows().iterator();
        while (true) {
            block5: {
                Window window;
                block6: {
                    if (!object.hasNext()) break;
                    window = (Window)this.next();
                    try {
                        try {
                            if (string == null) break block5;
                            if (windowHandlerBase.isEnabled((ElementBase)window)) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw WindowHandlerBase.a(class_1512);
                        }
                        object = this;
                    }
                    catch (class_151 class_1513) {
                        throw WindowHandlerBase.a(class_1513);
                    }
                }
                window.tick();
            }
            object = this;
        }
    }

    @Override
    public void consumeMouseRelease(double d, double d2, int n) {
        long l = b ^ 0x78E778565EE6L;
        WindowHandlerBase windowHandlerBase = callSite;
        CallSite callSite = WindowHandlerBase.e("n", (Object)WindowHandlerBase.e("n", (Object)WindowHandlerBase.e("\u00d5", (long)-2521772856164478527L, (long)l), (long)-2519384131223559060L, (long)l), (long)-2516333839842920308L, (long)l);
        CallSite callSite2 = WindowHandlerBase.e("\u00d5", (long)-2517571138019606694L, (long)l);
        while (WindowHandlerBase.e("n", (Object)callSite, (long)-2518565421860691947L, (long)l) != false) {
            Window window = (Window)((Object)WindowHandlerBase.e("n", (Object)callSite, (long)-2518875532553997514L, (long)l));
            while (WindowHandlerBase.e("n", (Object)windowHandlerBase, (Object)window, (double)d, (double)d2, (int)n, (long)-2518167778271563298L, (long)l) != false) {
                if (callSite2 == null) continue;
                return;
            }
        }
    }

    public WindowHandlerBase() {
        super((3 & 4) != 0);
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        block3: {
            IDraggable iDraggable;
            block2: {
                long l = b ^ 0x54559985A8CAL;
                String string = WindowViewHandlerBase.y();
                WindowHandlerBase windowHandlerBase = iDraggable2;
                IDraggable iDraggable2 = RusherHackAPI.getWindowManager().getFocusedWindow();
                iDraggable = iDraggable2;
                try {
                    if (string == null) break block2;
                    if (iDraggable == null) break block3;
                }
                catch (class_151 class_1512) {
                    throw WindowHandlerBase.a(class_1512);
                }
                iDraggable = iDraggable2;
            }
            return ((Window)iDraggable).keyTyped(n, n2, n3);
        }
        return false;
    }

    @Override
    public List<Window> getElements() {
        long l = b ^ 0x7A3083DA33FEL;
        return ImmutableList.copyOf(RusherHackAPI.getWindowManager().getFeatures());
    }

    public abstract void renderWindowFrame(Window var1, double var2, double var4);

    public abstract WindowContentHandlerBase getContentHandler();

    public abstract WindowViewHandlerBase getViewHandler();

    @Override
    public void consumeMouseMove(double d, double d2) {
        block3: {
            IDraggable iDraggable;
            block2: {
                long l = b ^ 0x13A511E7110AL;
                String string = WindowViewHandlerBase.y();
                WindowHandlerBase windowHandlerBase = iDraggable2;
                IDraggable iDraggable2 = RusherHackAPI.getWindowManager().getFocusedWindow();
                iDraggable = iDraggable2;
                try {
                    if (string == null) break block2;
                    if (iDraggable == null) break block3;
                }
                catch (class_151 class_1512) {
                    throw WindowHandlerBase.a(class_1512);
                }
                iDraggable = iDraggable2;
            }
            ((Window)iDraggable).mouseMoved(d, d2);
        }
    }

    @Override
    public boolean consumeElementMouseClick(Window iDraggable, double d, double d2, int n) {
        boolean bl;
        block4: {
            block5: {
                long l = b ^ 0x7302A672E6C4L;
                String string = WindowViewHandlerBase.y();
                WindowHandlerBase windowHandlerBase = iDraggable2;
                IDraggable iDraggable2 = iDraggable;
                iDraggable = windowHandlerBase;
                try {
                    try {
                        bl = ((Window)iDraggable2).isHovered(d, d2);
                        if (string == null) break block4;
                        if (!bl) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw WindowHandlerBase.a(class_1512);
                    }
                    IDraggable iDraggable3 = iDraggable2;
                    ((WindowHandlerBase)iDraggable).moveElementToTop((Window)iDraggable3);
                    ((Window)iDraggable3).setFocused((2 ^ 3) != 0);
                    ((Window)iDraggable3).mouseClicked(d, d2, n);
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw WindowHandlerBase.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    public Color getWindowColor(Window window) {
        long l = b ^ 0x1F83838E5831L;
        WindowHandlerBase windowHandlerBase = object;
        Object object = RusherHackAPI.colors().primaryColor().getValue();
        try {
            if (window.isFocused()) {
                return object;
            }
        }
        catch (class_151 class_1512) {
            throw WindowHandlerBase.a(class_1512);
        }
        return ((Color)object).darker();
    }

    @Override
    public void moveElementToTop(Window iDraggable) {
        long l = b ^ 0x3EE4F7CD4064L;
        WindowHandlerBase windowHandlerBase = iDraggable2;
        IDraggable iDraggable2 = iDraggable;
        iDraggable = windowHandlerBase;
        RusherHackAPI.getWindowManager().moveToTop((Window)iDraggable2);
    }

    @Override
    public void renderElements(RenderContext renderContext, double d, double d2) {
        long l = b ^ 0xCFEC587FABAL;
        WindowHandlerBase windowHandlerBase = this;
        Object object = this = WindowHandlerBase.e("n", (Object)WindowHandlerBase.e("n", (Object)WindowHandlerBase.e("\u00d5", (long)8745050305827812765L, (long)l), (long)8742944153231966256L, (long)l), (long)8739335879091264720L, (long)l);
        while (WindowHandlerBase.e("n", (Object)object, (long)8741546310546015305L, (long)l) != false) {
            Window window = (Window)((Object)WindowHandlerBase.e("n", (Object)this, (long)8743558450138814314L, (long)l));
            try {
                if (WindowHandlerBase.e("n", (Object)window, (long)8739498557808187789L, (long)l) != false) {
                    object = this;
                    continue;
                }
            }
            catch (class_151 class_1512) {
                throw WindowHandlerBase.e("\u00d5", (Object)class_1512, (long)8741717255156048359L, (long)l);
            }
            WindowHandlerBase.e("n", (Object)windowHandlerBase, (Object)window, (Object)renderContext, (double)d, (double)d2, (long)8743064833572362287L, (long)l);
            object = this;
        }
    }

    @Override
    public void setDefaultPositions() {
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public boolean consumeMouseClick(double var1_1, double var3_2, int var5_3) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public abstract int getFramePadding(WindowHandlerBase$WindowSide var1);

    static {
        WindowHandlerBase.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (q[n3] != null) {
            return n3;
        }
        Object object = p[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 6;
            case 1 -> 25;
            case 2 -> 61;
            case 3 -> 52;
            case 4 -> 56;
            case 5 -> 41;
            case 6 -> 19;
            case 7 -> 60;
            case 8 -> 9;
            case 9 -> 29;
            case 10 -> 10;
            case 11 -> 22;
            case 12 -> 23;
            case 13 -> 38;
            case 14 -> 33;
            case 15 -> 55;
            case 16 -> 53;
            case 17 -> 0;
            case 18 -> 20;
            case 19 -> 1;
            case 20 -> 36;
            case 21 -> 42;
            case 22 -> 27;
            case 23 -> 18;
            case 24 -> 31;
            case 25 -> 32;
            case 26 -> 40;
            case 27 -> 4;
            case 28 -> 62;
            case 29 -> 14;
            case 30 -> 16;
            case 31 -> 28;
            case 32 -> 35;
            case 33 -> 58;
            case 34 -> 15;
            case 35 -> 48;
            case 36 -> 11;
            case 37 -> 45;
            case 38 -> 57;
            case 39 -> 3;
            case 40 -> 51;
            case 41 -> 13;
            case 42 -> 5;
            case 43 -> 49;
            case 44 -> 26;
            case 45 -> 54;
            case 46 -> 46;
            case 47 -> 7;
            case 48 -> 63;
            case 49 -> 47;
            case 50 -> 17;
            case 51 -> 8;
            case 52 -> 39;
            case 53 -> 43;
            case 54 -> 59;
            case 55 -> 24;
            case 56 -> 2;
            case 57 -> 44;
            case 58 -> 12;
            case 59 -> 30;
            case 60 -> 34;
            case 61 -> 21;
            case 62 -> 37;
            default -> 50;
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
        WindowHandlerBase.q[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = p;
        p[0] = "t<BTwAh&@\bmUx%\u000b\u0019i]~ QTdDr`C\u001fd@n<@Tr]u*J\r+cr A\u0015r";
        objectArray[1] = Double.TYPE;
        WindowHandlerBase.q[1] = "java/lang/Double";
        objectArray[2] = Boolean.TYPE;
        WindowHandlerBase.q[2] = "java/lang/Boolean";
        objectArray[3] = "(:&>Il4 $bSx$#osWp\"&5>Zi.f4y\u0015n.&%\u007fL7\u0010!/tTn\u000f)/tW|5\n c^";
        objectArray[4] = Void.TYPE;
        WindowHandlerBase.q[4] = "java/lang/Void";
        objectArray[5] = Integer.TYPE;
        WindowHandlerBase.q[5] = "java/lang/Integer";
        objectArray[6] = "$D\u001e\u0003Gh8^\u001c_]|(]WNYt.X\r\u0003Tm\"\u0018\fD\u001bj\"X\u001dBB3\u001c_\u0017IZj\u001d_\u001cZ}|%R\u0015HG_*E\u001c";
        objectArray[7] = " :\tWs7+5\u0018\u0018\u000e/82\u0011Q";
        objectArray[8] = "3L\u0007\u007f@V3L\u0010#LY)\u0007\u0010=LL.vBd\u001c";
        objectArray[9] = "bA\u000b\u0002CD~[\t^YPnXBO]Xh]\u0018\u0002PAd\u001d\u001fUBEh^BefXcW\u0003[|PcR\u000bIC";
        objectArray[10] = "\u000e(-J\u001ah\u0010 7\u0005xt\u0017=";
        objectArray[11] = "4!8OH;*)\"\u0000*'-4\u0007Z\u0003<?4!\\";
        objectArray[12] = "\u0018\u0010>CK\u000b\u0013\u001f/\f*\u0005\u0018\u0014+V";
        objectArray[13] = "D\n\u001fl+4X\u0010\u001d01 H\u0013V!5(N\u0016\fl81BV*7*)N\n0#:*j(1";
        objectArray[14] = "u*B\u0012)\u001bi0@N3\u000fy3\u000b_4\u001c\u007fvVY/\u001as6B\u0012\b\u000bn,LR<";
        objectArray[15] = "*yy\\-z6c{\u00007n&`0\u00113f ej\\>\u007f,%k\u001bqJ)ns\u00171{\u0007jm\u0017";
        objectArray[16] = "[,l)(JG6nu2^W5%d6VQ0\u007f);O]p~ntzX;fb4K|?ec6ZF\u001cjt?";
        objectArray[17] = "\u0019V]\u000e\u0005\u000e\u0007^GAb\u000f\u0016EJ\u001bD\t";
        objectArray[18] = "NJK|JHRPI P\\BS\u00021TTDVX|YMH\u0016^7VYDJ\u0002\u001bjXO\\I Y_M]\u001e\u0016";
        objectArray[19] = "\u001b4.F\u000f\u0005\u0007.,\u001a\u0015\u0011\u0017-g\u000b\u0011\u0019\u0011(=F\u001c\u0000\u001dh;\r\u0013\u0014\u00114g!/\u0015\u001a\",\u001a\u0018\u0002F\u0002";
        objectArray[20] = "@\u0017\u0005\fk1\\\r\u0007Pq%L\u000eLAu-J\u000b\u0016\fx4FK\u0017K73F\u000b\u0006Mnjx\f\fFv3g\u0004\fFu!]'\u0003Q|`x\f\fFv3|\f\u0006G";
        objectArray[21] = "ZIjt\u007faZI}(sn@\u0002}6s{Gs-i ";
        objectArray[22] = "P\u0017\u0012IaDL\r\u0010\u0015{P\\\u000e[\u0004\u007fXZ\u000b\u0001IrAVK\u0007\u0002}UZ\u0017[\u0001|_KK<!|_K7\u0010\twTM\u0000\u0007";
        objectArray[23] = "([$bY^4A&>CJ$Bm/GB\"G7bJ[.\u00071)EO\"[m\u001eNE#L1\u000fDE3L;8";
        objectArray[24] = "\u0010cU\u000f\u001aq\fyWS\u0000e\u001cz\u001cB\u0004m\u001a\u007fF\u000f\tt\u0016?@D\u0006`\u001ac\u001ch;g\u0016bAN\u001ae\u001d}W";
        objectArray[25] = "v,yuL%j6{)V1z508R9|0ju_ ppk2\u0010'p0z4I~z1p/[>mpI2P4v)]4P$|0j";
        objectArray[26] = "e;k?l\u000fy!icv\u001bi\"\"rr\u0013o'x?\u007f\ncgyx0\rc'h~iT| if0-c'h~i,c,{";
        objectArray[27] = "\u0004b|3n^\u0018x~otJ\b{5~pB\u000e~o3}[\u0002>nt2\\\u0002~\u007frk\u0005<yuys\\(\u007fuiyE\u001fXzsxG\u000ebY|oN";
        objectArray[28] = "3\bIazx1\u0016\u0000\u0002qc.\u0013V|h%:)Z.s|";
        objectArray[29] = Character.TYPE;
        WindowHandlerBase.q[29] = "java/lang/Character";
        objectArray[30] = "(\t~-:\u00004\u0013|q \u0014$\u00107`$\u001c\"\u0015m-)\u0005.Ujf<\u0001.\u0015~-\u000b\u001a+\u0014kP-\u00013\u0012wd";
        objectArray[31] = "M?0yv\u0004P*h[7\tH,";
        objectArray[32] = "r=Za\u0015Jn'X=\u000f^~$\u0013,\u000bVx!Ia\u0006OtaN6\u0014Kx\"\u0013\f\bSr=N";
        objectArray[33] = "s4\u0004&U\u000f\u007f<\u0005m\u001c\u0003\u007f6\u0004g\\Ns4\u0005dW\u0003du e_\u0015d:\u000bdW,y(\u001d";
        objectArray[34] = "`r\u0013O\u00171k}\u0002\u0000p)oa\u0004LU8";
        objectArray[35] = "Pp-t\u001daLj/(\u0007u\\id9\u0000fZ,,?\u000e`Jp/t&RZc>/\u001dqrc$;\bqM";
        objectArray[36] = "Fb\u0002S`F]=\u000b#7HJ{3R$EO\u0001\f\u0013$RGhUQ-O#;U\u001flCJsR\u001c<(";
        objectArray[37] = "\u000eqN\u0010+\u0004\u0014bN\u0006K\u0010\u0007`+\u0001/\u0002\u0007\u001c\u0011\u0015{\u0012W\u007f\u0018R2\u0001j";
        objectArray[38] = "L\u001f\u0003=,Q\u001b\u0007\u0002>QWJ\u0003%47TJ\u0005\u0012#QTD\u0014\r3#Y\u001eG\u0014Y";
        objectArray[39] = "\u0001_=\u0000M\t\u000e\n>\u0005r{+<Z-71\u0001_=\u0000M\t\u000e\n>\u0005";
        objectArray[40] = "[',PL\u0004@x% \u0015\rC?,k\u0014\u000bU',Lp\u001aB*%\u001aN\u000eO6AP\f\u0004Z~\u007fD\u0001\u0018>\u007f'\u0019M\u0005\u0004txB\bj\u0004~}\u0010\u001b\u0003Ly~@p";
        objectArray[41] = "\u0005F<q\u0017\u0004\b\u001coh}\u001c\u0004J6e}\u001b\r\u001e-c\u0014\u0013\u0014[n\u0003\u0013\u0018\u0016B2hF\u001b\u0003JW8\u0017\f\u0017Cld\u0010\u0017\u0012%";
        objectArray[42] = "\u0002\u0000\u001b\u001f\u001d\b\u0019_\u0012o@\u001d)\u0004\u001d\u0012Z\u000b\u000bcLU\u001dV\f\n\u0004R\u001e\u0006g";
        objectArray[43] = "G9cfS`W6p!,tR0c=MpSYv9\u0017aH0~ R\"(";
        objectArray[44] = "\u000e0z\fax_bw]\u0013xP/}<(e\b`\u007f\u0006#:S%\u0010";
        objectArray[45] = "M\u001c=\f\u0018 \u0015\u001a`\u0016cd@\u0001\u000fm\u0013cC\u0019dS\u0007n_}.\u0011\r{\u0017C:\u001c\u0011\u001f";
        objectArray[46] = "2i\u0018\u001eK/)6\u0011n\u0018,+P\u0012\t\u000b\u001f6g\nn\u0016pof\u000f\u0002\u0014\u007ff1u";
        objectArray[47] = "\u0012qV\u007f>+EiW|C-\u0014md|%>#|Lw.8\u0014k*u-=\u001etA .(\u0016\u0011";
        objectArray[48] = "?\u0015i;u+nGdj\u00071|\u0015yb{7zxiu?`yC|3co\u0000";
        objectArray[49] = "uZbFQZn\u0005k6\u0016Yluu_\u0002[q_`6W\u000e,\td_\u001f\t/Y\u000fF\u0011Zt\u00031R\u001cF\u0010IsX\t\u000e.]~Dm\u000fzCqPVS}Xt6";
        objectArray[50] = "-9|<\b\"6fuLU7\b;} Y*H`+p\u0004'!(,sTL";
        objectArray[51] = "\u0018\u0013\u000bE~Q\u0001T\u0012G\u0012\u01c9q\u0012HD\"F\u0018ZOGr-JB\b\u0006t\u0016\u0016E\u0013\u0003\u0012";
        objectArray[52] = "\u001b:[I\u0017<\u0016`\bP}#\u001150\u0000\u00174\t?\u000b\\\u0010/\fY";
        objectArray[53] = "rT2\rQ\u0017(\u0010{DkMzOe\u0018\u0006w~Oe\u0011\u0011ftOu\u0011\rQ\u0013Ih\u001f\nV,\u0011nB\u0010-cUg\u0018Q\u0013wX{|\u001bQ}M3B\u000f\\a)hMSAiEjBZ\u0016\u0013\u0012c\u0006\u0015K(Nd\u001d\u0010-";
        objectArray[54] = "6\u0017,d+tbC)zGqk\u001c(c\"wA\u001e>{*|p?4c<wG\u001e2u$\u001ai\u0019>n{trF7\u001e7fb\u001ei #k~z#b)~6D7o5\u001a7\u001cj#( <C1fG 6Fcu.h1E3\u001e";
        objectArray[55] = "x}-A\u001cMa:4Cp\u0530\u0011|n@@Zx4iC\u00101";
        objectArray[56] = "\u0019z~f\u0002p\u0002%w\u0016[y\u0001b~SY`\u0011u\u0013fBp\u0018#-rOl|ioxZ$B}bd>%\u0016cmp\u0005y\u0011xh\u0016";
        objectArray[57] = "\u0010\"fn/\u0000\u0012-o9U\u0017\u001co\u0000c8\u00131~?m5\u0010qc\"l1VOw/pUW\u001bi dn\u000b\u001cr%\u0002";
        objectArray[58] = "2#\u0001Dk_;dHWVP?$RD,<2#\u0001Dk_;dHWV";
        objectArray[59] = "e{D0>#gtMgD4i6\"=)0[+\u0010 $Ot6\u00128~q`;\u000e\\\u007f%~4\u001ag#\"e1|";
        objectArray[60] = "\u0017A37m<F\u0013>f\u001f#IW%Fc*RE%`eG\u0013J`:p}\u0018\u0015;\u007f\u001fxUE<>c\u007fQQ)\u0007";
        objectArray[61] = "SIp-.CJ\u000ei/B\u03e4:H3,rTS\u00004/\"?";
        objectArray[62] = "~x:oXQ%iqlfTab$j\u001c]Pd%d\u001c,\u007fnz{\u0006We}zmf";
        objectArray[63] = " l8\\x8;31,+;9P4@86E\u007f)B l{k$^D";
        objectArray[64] = ")mA\u001dGM9bRZ8N!vT&ZN#wULT_!o9";
        objectArray[65] = "\u0012]bZb~F\tgD\u000eqS}yMk}NL]Gp}R]q ksE@!Np,L0m\\`t\u0012\u000eyQ|\u0010XLsD4.LAo 4*\u0014\u0000vI|-\u0017P\u001d";
        objectArray[66] = "$\u001a|\"\u007fE)@/;\u0015V33j1q[)\u001fxP/\rtI|9g\nw\u0019\u0017";
        objectArray[67] = "Rr\u0010k\u0018t^nDg`wVw\u007f\u0001\u0010dUo\u0015?\u0004iI\u000b";
        objectArray[68] = "=\u0018Z\b\"\u0000f@\u001c\\\u001a\u001e7\u0000,^s\r'\u0006\u000fH\u001a\u0017+\u0011\bS*K:\r\u00033";
        objectArray[69] = "C\\=Q8\"LY-\tB+\u0010G\u001aQ9%\u0017_)o#\"\u0011\\;KB{\u0010QtB9*B\\%0";
        objectArray[70] = "mYUHN\u0012j]A]w\u0016(IBL\u0010\u0013)$\fLM\u0016mD[G\r\u001cR";
        objectArray[71] = "\u000fG2bN5[\u00137|\"!XL!uX\u0016QG(uD'5O.uRg[Tq|\"4URvgY$ZA1\u0018R'[Nw&F*G*=dL?\u000f\u0014)iP[\u000e@7fD`RG,c\"";
        objectArray[72] = "x!,_Guc~%/\u001e|`9,u\u0016\u007fp+:B\u0017\u001bm>/KA%y33/\u000bgs&{\u0011\u001fjoBzIB&rxq\u0016\u0019c\u001dy+U\u0005}&%,N\u0000\u001b";
        objectArray[73] = "\u0012^0]\u001b~\t\u00019-H}\u000b}0LHp\u000b=-QItM\u00039\\U\u0010";
        objectArray[74] = "cO\t){\r7\u001e\u0015i\u0006Sr?\u000b<lVd\u001em<\u007f\rc\n\u00010cYorWo:\u0002b\u001b\u001fh9R\t";
        objectArray[75] = "RZ\u001a\u000e\u0012\u0004\u000fUA@p_\u0004ZMD\u000b4\u0006EQRNI]T\u001aQp";
        objectArray[76] = "BlyD8(W*%KAuEb=tqr\u0012j~\u0014&yR`A";
        objectArray[77] = "(a\u0015G&v$>\bLIt/&\"F(w39\u0003g.|He\u0013W7js9\u0014L2\f";
        objectArray[78] = "%r\u00191F<*'\u001a4yX\u000f\u0015\"6F?\"r\u001a9\u0013<'";
        objectArray[79] = "\u0005~#\u0014>q\u0002z7\u0001\u0007mSx\u0012\u000bjs[d7\n\u00077\u0000?z\u001an\u007f\u0007<*q";
        objectArray[80] = "(pB,=_h,\u001a/L\u0441\u0014rGtr[r-U+ c/%Q3*Xs\"J6L";
        objectArray[81] = "P%\u001c\u001cM|Ec@\u00134'S bAD;:a\u001e\u0010\u0004,S)\u0019\u0013TG";
        objectArray[82] = "f3pL`\u00102guR\f\u0017\\cv\u000fw\u0003\" \u007fSb~a'6Mq\u0000\".jX\f";
        objectArray[83] = "2Mg\u001d25)\u0012nmu6+`m\u0006s :B\nW4ggEc\u001f3d7.1\u0007t%1\u0015m\u0000o W";
        objectArray[84] = "\u000ed`aL\u0017\u0002;}j#\u0016\u0005:wpD\u0017$<|\u000bS\u0011\u0000?65G\u001c\u001c[|wM\tTehzQm\u001e'bo\u0019S\n*~\u000bS\u0011\u0000?65G\u001c\u001c[7aY\u0013\b`kfB\u0016n";
        objectArray[85] = "pj,;nqk5%K3dUn?&(ry\t17<{/7%: \u001feu//h!qx3Kh%)9*\" \"*iA";
        objectArray[86] = ">\u0003}UDkjWxK(nc\byRMhI\noJEcx+eRSh^\u0003fBA~ingLEu8\u0000|\u0013L\u0005t\u0012lK\u0012;`\u001fp/Xyj\n8\u0011Ltvn9I\u00118kT2\u0016J}\u0004T8\u0013\u0018nm\u001c?\u0010H\u0005";
        objectArray[87] = "|3E4fK(g@*\n@! W\u0003nH#3\\2VB\u001a9BNoF+.\u0006 t\u0019\"^\u0001$p[ e]#k^F";
        objectArray[88] = "\u0018h\u000f\\\u001e3\u00037\u0006,^<\u0016hb\u0017H'\u0003mYKO<\u0006\u000b";
        objectArray[89] = "+pT1S-$%W4lO\u0007\u0000/\u0007lxyt\u0005dTw,w\u0000";
        objectArray[90] = "\u00072\u007f\u0007[\u000fSfz\u00197\u001bP9l\u0010M>\\9l\u001aH/G6e\u00107\u0004^2pAY\u001f\u0001;\u0000\rK\u000fYe>\u0019F\u0013=/|\u0013S[\u0003;q\u000f7ZW%~\u001b\f\u0006P>{}";
        objectArray[91] = "5`a\u007fT,n!~s:\"7ihWTI6`tzZyjqhq:,!iv~_w`vz\u0010";
        objectArray[92] = "_~Op\\}\u000b*Jn0|\bo~pYv\bKYf\\r\u0003|0g\u000f(\u000f,\bhZ+\n\u0013\u000bl\t.\n)\u00003Rke";
        objectArray[93] = "\u0018l\u000bq5IL8\u000eoYHO}?l?[Og\bK0ANe\u0019qYF_:\u00051c\u001c\u001bsL\u000b";
        objectArray[94] = "iN:>HHfK*f2A:U\r8YS,D/\u0000SH;N<_WM:Y\u007f1L\u00123)";
        objectArray[95] = "m\u000f1\tf)-Si\n\u0017dQ\r4Q)-7R&\u000e{\u0015";
        objectArray[96] = "\u000f\teI:\u001e\u0003\u00151EB\u001d\u000b\f\u000b#2\u000e\b\u0014`\u001d&\u0003\u0014p";
        objectArray[97] = "y\u001d1\u001e\u0005}vH2\u001b:\u0001YlVtWz/H5LX/,M";
        objectArray[98] = "B{mRb\u000b\u001a}0H\u0019OOf^3iHL~4\r}EP\u001a~OwP\u0018$jBk4";
        objectArray[99] = "7DC1\u0011\u0003jK\u0018\u007fs\\k\\,`\u0015_a_6h\u0015ZiM\t\u0001MT\u007fA\tgBQo\u0019s";
        objectArray[100] = "\nKaX\fm\u0011\u0014h(Sn\u001et}P]oo\u0013j\u0011\rlU\u00185JH\u0003TN5\u0015_9_\u0011nP08\t\u00111G\n3VJt(\n9S\u0018gAB>PH\f";
        Object[] objectArray2 = objectArray;
        objectArray[101] = "P\u0006\u0004W&s_\u0003\u0014\u000f\\p\t\u001f\u0010j;I\t\u0019}S?x\u001e]\u0013H`qnZ\u0017L\"sU\u0006\u0010W'\u0015";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = WindowHandlerBase.m(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                WindowHandlerBase.p[n] = clazz = Class.forName(q[n]);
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
        Field field = WindowHandlerBase.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = WindowHandlerBase.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = WindowHandlerBase.m(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = q[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowHandlerBase.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowHandlerBase.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowHandlerBase.g(clazz3, string2, clazz2)) != null) {
                    WindowHandlerBase.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowHandlerBase.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowHandlerBase.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowHandlerBase.n(863471232519839L, 0L);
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
        Method method = WindowHandlerBase.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = WindowHandlerBase.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = WindowHandlerBase.m(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = q[n];
                int n3 = string2.indexOf(8);
                clazz3 = WindowHandlerBase.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowHandlerBase.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowHandlerBase.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowHandlerBase.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowHandlerBase.n(863471232519839L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowHandlerBase.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowHandlerBase.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowHandlerBase.n(863471232519839L, 0L);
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
            if (c == '\u00e4' || c == '\u00e0' || c == 'U' || c == '\u00d0') {
                field = WindowHandlerBase.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = WindowHandlerBase.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'n' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = WindowHandlerBase.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/WindowHandlerBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(WindowHandlerBase.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

