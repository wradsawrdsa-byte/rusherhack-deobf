/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.view;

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
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.local.LocalAccess;

public class ScrollableView
extends SimpleView {
    public boolean isDraggingScrollbarGrip;
    public double prevMax;
    public final Scrollbar scrollbar;
    public double dragDeltaY;
    private static final long c = RusherhackImpl47.a(5557071039238532119L, 6121037945735743404L, MethodHandles.lookup().lookupClass()).a(93959901993636L);
    private static final long[] k;
    private static final Long[] l;
    private static final Map m;
    private static final Object[] t;
    private static final String[] u;

    public boolean shouldAutoJumpToBottom() {
        return (2 & 5) != 0;
    }

    public Scrollbar getScrollbar() {
        long l = c ^ 0x71394C9460A5L;
        return this.scrollbar;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = c ^ 0x7618B0552207L;
        int n2 = n;
        ScrollableView scrollableView = this;
        scrollableView.isDraggingScrollbarGrip = (3 ^ 3) != 0;
        super.mouseReleased(d, d2, n2);
    }

    @Override
    public double getTopOffset() {
        long l = c ^ 0x1CF617901101L;
        return -this.scrollbar.getScrollOffset();
    }

    public void scrollToBottom() {
        long l = c ^ 0x6EDCE34F880L;
        ScrollableView scrollableView = this;
        double d = this.getContentHeight() - scrollableView.getHeight();
        double d2 = d;
        scrollableView.scrollbar.clamp((5 >> 2) != 0, d2, d2);
    }

    public void scrollToTop() {
        long l = c ^ 0x206A6945F73BL;
        this.scrollbar.clamp((5 >> 2) != 0, 0.0, 0.0);
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        boolean bl;
        block14: {
            boolean bl2;
            block15: {
                long l = c ^ 0x6DFD60D3DA6CL;
                boolean bl3 = WindowView.invoke24();
                ScrollableView scrollableView = this;
                bl = bl2 = super.mouseScrolled(d, d2, d3);
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        if (bl3) break block14;
                                        if (!bl) {
                                        }
                                        break block15;
                                    }
                                    catch (class_151 class_1512) {
                                        throw ScrollableView.b(class_1512);
                                    }
                                    bl = scrollableView.isHovered(d, d2);
                                    if (bl3) break block14;
                                }
                                catch (class_151 class_1513) {
                                    throw ScrollableView.b(class_1513);
                                }
                                if (bl) {
                                }
                                break block15;
                            }
                            catch (class_151 class_1514) {
                                throw ScrollableView.b(class_1514);
                            }
                            bl = scrollableView.canScroll();
                            if (bl3) break block14;
                        }
                        catch (class_151 class_1515) {
                            throw ScrollableView.b(class_1515);
                        }
                        if (!bl) break block15;
                    }
                    catch (class_151 class_1516) {
                        throw ScrollableView.b(class_1516);
                    }
                    ScrollableView scrollableView2 = scrollableView;
                    scrollableView2.scrollbar.scroll(-d3 * 20.0, (3 >> 2) != 0);
                    scrollableView2.scrollbar.clamp((3 >> 1) != 0, 0.0, scrollableView.getContentHeight() - scrollableView.getHeight());
                }
                catch (class_151 class_1517) {
                    throw ScrollableView.b(class_1517);
                }
            }
            bl = bl2;
        }
        return bl;
    }

    public void setDraggingGrip(boolean bl, double d) {
        ScrollableView scrollableView;
        long l = c ^ 0x74166AC3335CL;
        boolean bl2 = bl;
        ScrollableView scrollableView2 = scrollableView = this;
        scrollableView2.isDraggingScrollbarGrip = bl2;
        scrollableView2.dragDeltaY = d;
    }

    public boolean canScroll() {
        double d;
        block5: {
            block6: {
                long l = c ^ 0x555D24CFDB30L;
                boolean bl = WindowView.invoke59();
                try {
                    try {
                        double d2 = this.getContentHeight() - this.getHeight();
                        d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                        if (!bl) break block5;
                        if (d > 0) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ScrollableView.b(class_1512);
                    }
                    return (5 >> 2) != 0;
                }
                catch (class_151 class_1513) {
                    throw ScrollableView.b(class_1513);
                }
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    public boolean isDraggingScrollbarGrip() {
        long l = c ^ 0x78546FED7E86L;
        return this.isDraggingScrollbarGrip;
    }

    @Override
    public void renderViewContent(double d, double d2) {
        double d3;
        block41: {
            ScrollableView scrollableView;
            boolean bl;
            ScrollableView scrollableView2;
            block35: {
                boolean bl2;
                block36: {
                    ScrollableView scrollableView3;
                    block40: {
                        block39: {
                            double d4;
                            block37: {
                                double d5;
                                block33: {
                                    block34: {
                                        long l = c ^ 0x4C176AC80C0DL;
                                        bl2 = WindowView.invoke59();
                                        scrollableView2 = this;
                                        ScrollableView scrollableView4 = scrollableView2;
                                        d3 = scrollableView2.getContentHeight() - scrollableView4.getHeight();
                                        try {
                                            try {
                                                double d6 = scrollableView4.scrollbar.getScrollOffset() - (scrollableView2.prevMax - scrollableView2.getHeight() / 2.0);
                                                d5 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                                                if (!bl2) break block33;
                                                if (d5 < 0) break block34;
                                            }
                                            catch (class_151 class_1512) {
                                                throw ScrollableView.b(class_1512);
                                            }
                                            d5 = 3 & 5;
                                            break block33;
                                        }
                                        catch (class_151 class_1513) {
                                            throw ScrollableView.b(class_1513);
                                        }
                                    }
                                    d5 = 0.0;
                                }
                                double d7 = d5;
                                try {
                                    try {
                                        block38: {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                ScrollableView scrollableView5 = scrollableView2;
                                                                super.renderViewContent(d, d2);
                                                                bl = scrollableView5.shouldAutoJumpToBottom();
                                                                if (!bl2) break block35;
                                                                if (bl) {
                                                                }
                                                                break block36;
                                                            }
                                                            catch (class_151 class_1514) {
                                                                throw ScrollableView.b(class_1514);
                                                            }
                                                            double d8 = scrollableView2.prevMax - d3;
                                                            d4 = d8 == 0.0 ? 0 : (d8 > 0.0 ? 1 : -1);
                                                            if (!bl2) break block37;
                                                        }
                                                        catch (class_151 class_1515) {
                                                            throw ScrollableView.b(class_1515);
                                                        }
                                                        if (d4 == false) break block38;
                                                    }
                                                    catch (class_151 class_1516) {
                                                        throw ScrollableView.b(class_1516);
                                                    }
                                                    d4 = d7;
                                                    if (!bl2) break block37;
                                                }
                                                catch (class_151 class_1517) {
                                                    throw ScrollableView.b(class_1517);
                                                }
                                                if (d4 != false) break block39;
                                            }
                                            catch (class_151 class_1518) {
                                                throw ScrollableView.b(class_1518);
                                            }
                                        }
                                        scrollableView3 = scrollableView2;
                                        if (bl2) {
                                        }
                                        break block40;
                                    }
                                    catch (class_151 class_1519) {
                                        throw ScrollableView.b(class_1519);
                                    }
                                    d4 = (double)scrollableView3.canScroll();
                                }
                                catch (class_151 class_15110) {
                                    throw ScrollableView.b(class_15110);
                                }
                            }
                            if (d4 != false) {
                                Window window = scrollableView2.getWindow();
                                try {
                                    try {
                                        try {
                                            bl = window instanceof ResizeableWindow;
                                            if (!bl2) break block35;
                                            if (bl) {
                                            }
                                            break block36;
                                        }
                                        catch (class_151 class_15111) {
                                            throw ScrollableView.b(class_15111);
                                        }
                                        bl = ((ResizeableWindow)window).isResizing();
                                        if (!bl2) break block35;
                                    }
                                    catch (class_151 class_15112) {
                                        throw ScrollableView.b(class_15112);
                                    }
                                    if (!bl) break block36;
                                }
                                catch (class_151 class_15113) {
                                    throw ScrollableView.b(class_15113);
                                }
                            }
                        }
                        scrollableView3 = scrollableView2;
                    }
                    double d9 = d3;
                    scrollableView3.scrollbar.clamp((2 ^ 3) != 0, d9, d9);
                }
                try {
                    scrollableView = scrollableView2;
                    if (!bl2) break block41;
                    bl = scrollableView.canScroll();
                }
                catch (class_151 class_15114) {
                    throw ScrollableView.b(class_15114);
                }
            }
            try {
                if (bl) {
                    scrollableView2.scrollbar.clamp((3 >> 1) != 0, 0.0, d3);
                }
            }
            catch (class_151 class_15115) {
                throw ScrollableView.b(class_15115);
            }
            scrollableView = scrollableView2;
        }
        scrollableView.prevMax = d3;
    }

    @Override
    public double getContentHeight() {
        double d;
        block2: {
            ScrollableView scrollableView;
            long l = c ^ 0x300C73238D27L;
            boolean bl = WindowView.invoke59();
            ScrollableView scrollableView2 = scrollableView = this;
            double d2 = scrollableView2.topPadding;
            Object object = this = scrollableView2.contentList.iterator();
            while (true) {
                if (!object.hasNext()) break;
                WindowContent windowContent = (WindowContent)this.next();
                d = d2 + (windowContent.getHeight() + scrollableView.contentPadding);
                if (bl) {
                    d2 = d;
                    object = this;
                    continue;
                }
                break block2;
                break;
            }
            d = d2;
        }
        return d;
    }

    public ScrollableView(Window window, List<? extends WindowContent> object) {
        long l = c ^ 0x27C8303C5E8EL;
        ScrollableView scrollableView = object2;
        Object object2 = object;
        Object object3 = object = scrollableView;
        ((ScrollableView)object3).isDraggingScrollbarGrip = (5 >> 3) != 0;
        ((ScrollableView)object3).dragDeltaY = 0.0;
        ((ScrollableView)object).prevMax = 0.0;
        Object object4 = object;
        ((ScrollableView)object4).scrollbar = new Scrollbar(new Animation(Easing.LINEAR, (long)ScrollableView.b("p", (int)1502, (long)(0x6A245421152C140FL ^ l))));
    }

    public ScrollableView(String string, Window window, List<? extends WindowContent> object) {
        long l = c ^ 0x169DAFD599B9L;
        ScrollableView scrollableView = object2;
        Object object2 = object;
        Object object3 = object = scrollableView;
        ((ScrollableView)object3).isDraggingScrollbarGrip = (3 & 4) != 0;
        ((ScrollableView)object3).dragDeltaY = 0.0;
        ((ScrollableView)object).prevMax = 0.0;
        Object object4 = object;
        ((ScrollableView)object4).scrollbar = new Scrollbar(new Animation(Easing.LINEAR, (long)ScrollableView.b("p", (int)26736, (long)(0xE64DD72DAC73E97L ^ l))));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        t = new Object[40];
        u = new String[40];
        ScrollableView.d();
        m = new HashMap(13);
        long l = c ^ 0x7DD8407765A0L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "}\u0085\u00e9nk\u00a2\u007f\u009f\u0005v\u00a5F\u00a3\u00ca\u00fby";
        int n2 = "}\u0085\u00e9nk\u00a2\u007f\u009f\u0005v\u00a5F\u00a3\u00ca\u00fby".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        k = lArray;
        ScrollableView.l = new Long[2];
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static long b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5C4C;
        if (ScrollableView.l[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/api/ui/window/view/ScrollableView", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            ScrollableView.l[n2] = l4;
        }
        return ScrollableView.l[n2];
    }

    private static long b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = ScrollableView.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/view/ScrollableView" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (u[n3] != null) {
            return n3;
        }
        Object object = t[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 16;
            case 2 -> 63;
            case 3 -> 39;
            case 4 -> 0;
            case 5 -> 34;
            case 6 -> 47;
            case 7 -> 35;
            case 8 -> 8;
            case 9 -> 29;
            case 10 -> 59;
            case 11 -> 44;
            case 12 -> 13;
            case 13 -> 45;
            case 14 -> 19;
            case 15 -> 56;
            case 16 -> 62;
            case 17 -> 49;
            case 18 -> 27;
            case 19 -> 25;
            case 20 -> 50;
            case 21 -> 22;
            case 22 -> 4;
            case 23 -> 6;
            case 24 -> 42;
            case 25 -> 54;
            case 26 -> 11;
            case 27 -> 52;
            case 28 -> 48;
            case 29 -> 33;
            case 30 -> 55;
            case 31 -> 10;
            case 32 -> 53;
            case 33 -> 17;
            case 34 -> 43;
            case 35 -> 9;
            case 36 -> 32;
            case 37 -> 1;
            case 38 -> 30;
            case 39 -> 23;
            case 40 -> 28;
            case 41 -> 58;
            case 42 -> 20;
            case 43 -> 3;
            case 44 -> 51;
            case 45 -> 24;
            case 46 -> 36;
            case 47 -> 40;
            case 48 -> 7;
            case 49 -> 12;
            case 50 -> 46;
            case 51 -> 37;
            case 52 -> 38;
            case 53 -> 60;
            case 54 -> 57;
            case 55 -> 15;
            case 56 -> 18;
            case 57 -> 61;
            case 58 -> 31;
            case 59 -> 5;
            case 60 -> 2;
            case 61 -> 41;
            case 62 -> 26;
            default -> 21;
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
        ScrollableView.u[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = t;
        t[0] = "[MJ+WlGWHwMxWT\u0003fIpQQY+Di]\u0011Xl\u000bn]QIjR7BVHr\u000bJWMBiIxVSHSL|C";
        objectArray[1] = "R\n\u007fQ\b\u0007N\u0010}\r\u0012\u0013^\u00136\u001c\u0016\u001bX\u0016lQ\u001b\u0002TVm\u000b\u0013\u001eNVw\u001d\u0010\u0017^\fkQ)\u0011O\u0017t\u0013\u0018\u0013O";
        objectArray[2] = Double.TYPE;
        ScrollableView.u[2] = "java/lang/Double";
        objectArray[3] = "\u0003\n0\u0018W\u0016\u001f\u00102DM\u0002\u000f\u0013yUI\n\t\u0016#\u0018D\u0013\u0005V\"_\u000b\u0014\u0005\u00163YRM\u001a\u00112A\u000b4\u0005\u00163YR5\u0005\u001d ";
        objectArray[4] = Boolean.TYPE;
        ScrollableView.u[4] = "java/lang/Boolean";
        objectArray[5] = Void.TYPE;
        ScrollableView.u[5] = "java/lang/Void";
        objectArray[6] = "\u0018'o\u0005|F\u0004=mYfR\u0014>&HaA\u0012{iEg^\u0016!aD`\u001d24{B`T";
        objectArray[7] = "e\u0014'HH6y\u000e%\u0014R\"i\rn\u0005V*o\b4H[3cH5\u000f\u00144c\b$\tMm|\u000f%\u0011\u0014\u0010c\u000b0\n_\u0015c\u00037";
        objectArray[8] = "y\u0004,5I\u0006g\f6z+\u001a`\u0011";
        objectArray[9] = "= iH6i!:k\u0014,}19 \u0005(u7<zH%l;|{\u000fjk;<j\t321=`\u0012!r&|Y\u000f*x=%M\t*h7<z";
        objectArray[10] = "pO\u000f(`\u0015nG\u0015g\u0007\u0014\u007f\\\u0018=!\u0012";
        objectArray[11] = "\u0019V^u1s\u0012YO:P}\u0019RK`";
        objectArray[12] = "b\u0012\"\u00031fb\u00125_=ixY5A=|\u007f(g\u0018m";
        objectArray[13] = "}\u0004\u001f\u0000=\fa\u001e\u001d\\'\u0018q\u001dVM#\u0010w\u0018\f\u0000.\t{X\u001eK.\rg\u0004\u001d\u00008\u0010|\u0012\u0017Ya+w\u0005\u0011T*\u0018p\u001a\u001dy&\u0017v\u0019\u000f";
        objectArray[14] = "&\u001f\f\u0003}p:\u0005\u000e_gd*\u0006ENcl,\u0003\u001f\u0003nu C\rHnq<\u001f\u000e\u0003xl'\t\u0004Z!R \u0003\u000fBx";
        objectArray[15] = "\t\r<;\u0010aT\u0012\"0qeR\u0014.'\u0017rm\u001b>&\u0010hZrhr\u001b4\u000e\u000f=,\u0014j";
        objectArray[16] = "s'u-.\u0011+$,eN\u0010!hi\u001cq\r<wxs+\u0004t|\u0015";
        objectArray[17] = "(&\u0001 E\u0011u9\u001f+$\u0002s!78H\u0012u?\u0000Q\u001eF~cT,K\u0018q=";
        objectArray[18] = "E3X\u000e<C\u0017b]\u0010S\u0019\u000fXJ\u001b2\n\u0015dH`hD\u0014|K\r5\u0000\nd'";
        objectArray[19] = "`X\u001b%~\u00123QG)D\u001e!Q\u0003*8\u0018'<F|$N=[\u001e\u007f}\u0006]";
        objectArray[20] = "<D\u0004DLFiG\t\u00172\u0250\u0006\u0006\b\u0014LIk[L\nT%";
        objectArray[21] = "\u001f\u001aWMBjG\u0019\u000e\u0005\"mI^q\u0011Rq \u001e\u000b\u001c\\aMCO\u0002D\r";
        objectArray[22] = "?R\\c\u000eajQQ0p\u016e\u0005\u0010P3\u000enhM\u0014-\u0016\u0002";
        objectArray[23] = "Jr\u0016X0VJtC>j^NHMDfSL\u0013\u001d\u0002aID~@F\u007fQ(";
        objectArray[24] = "%\u0011C{tXpK\u001e2\u0004Uq\u0006&h~]x\u001e:mjAq\u0006}9<P&A\u0000lb_xz";
        objectArray[25] = "\bYUma1\b_\u0000\u000b+;\u0010_\u0001o:9\u00108\\`n(\u001aZ\t:3a";
        objectArray[26] = "A?2;6%A9g]h)_\u0015e;{)E\"B0f+C\"\u0002g?.\u0019e\u007f2a!G^";
        objectArray[27] = "8s\r>;\u001d8uXXr\u00067lx1z|`*Wb1\u00015tX<";
        objectArray[28] = "\f}F^M$^?B\u0012t\u0003q\u0004ak.G\f}F^M$^?B\u0012";
        objectArray[29] = "4`0h \u0012ac=;^\u001ai\u007f|58\rJx{$^Lj{fb3\u001fc'j";
        objectArray[30] = "{\u001fC\u0011s,9N_\fH~(\u000ec\u0011)~%\u000e#Fp{\u007fI^\u0013.t!r";
        objectArray[31] = "GY c\u0001H\u0005\b<~:\u0014\u0002t'pW\u000f\u0014X@4\u0002\u001fC\u000f=a\\\u0010\u001d4z6POBI/h_\u0011y\u000f|nD\u0019\u0014R8p\\u";
        objectArray[32] = "6D1\u0004*gcG<WTkaAAY5klA\u0001\u000eln6\u0006|[2ah=";
        objectArray[33] = "%l\\:\u0000\u000b%j\t\\]\u0010.b 1U\u0016.\\lf\t\u0000}6\u00113W\u000f#";
        objectArray[34] = "?jS\u0013vs?l\u0006u<r:v\u0007\u0019\u000eo!l!\b\"j\u0001l)\u0012;n:ncN{r#g\u000e\u0013?l;\u000b";
        objectArray[35] = "D)1Ac@\u0006x-\\X\u0012\u00178\u000eM>\u0011\u001d;QE4\u000f@y*L#\u0004GD";
        objectArray[36] = "@\u001b\u000b]\u0001W@\u001d^;Z6\u0012\u001eVV\tKBCEZ0\u0006F\u0017V\u0002MV\u001b\u0004Z;";
        objectArray[37] = "JPkcGp\u001f\n6*7y\u0017R0c7)O[+wZt\u000bE3\u001b\r*\u0019\u0001nfXt\u0016_U!\u000fxI\u0000(tQw\u0017;nbEo\u0019X>%Z,s";
        objectArray[38] = "@\u001e\u0011(Jt@\u0018DN\u001ann\u0005H!\u0014tD\u0010z%\u0001rF\u001bK'\u0001ZX\u001eYN@)B\u0001M#\u001dm\\\u0019";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "|!5m\u0011;){h$a\".0lq\u0005Y\u007fra/Z$*,nqaby*uy\f?=4m\u0015Z 77av\ng(t\u000b";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ScrollableView.m(l, l2);
            object = t[n];
            try {
                if (!(object instanceof String)) break block2;
                ScrollableView.t[n] = clazz = Class.forName(u[n]);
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
        Field field = ScrollableView.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ScrollableView.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = ScrollableView.m(l, l2);
        Object object = t[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = ScrollableView.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ScrollableView.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ScrollableView.g(clazz3, string2, clazz2)) != null) {
                    ScrollableView.t[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ScrollableView.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ScrollableView.t[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ScrollableView.n(792532494492357L, 0L);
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
        Method method = ScrollableView.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ScrollableView.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = ScrollableView.m(l, l2);
        Object object = t[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = u[n];
                int n3 = string2.indexOf(8);
                clazz3 = ScrollableView.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ScrollableView.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ScrollableView.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        ScrollableView.t[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ScrollableView.n(792532494492357L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ScrollableView.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ScrollableView.t[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ScrollableView.n(792532494492357L, 0L);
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
            if (c == '\u00f9' || c == '\u00f0' || c == 'q' || c == 'V') {
                field = ScrollableView.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ScrollableView.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'k' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ScrollableView.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/view/ScrollableView" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ScrollableView.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(ScrollableView.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T f(Object... args) { return null; }
}

