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
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.local.LocalAccess;

public abstract class WindowView
extends WindowContent
implements INamed {
    public double viewWidth;
    public double viewHeight;
    public List<? extends WindowContent> contentList;
    public String viewName;
    private static boolean field395;
    private static final long e;
    private static final String g;
    private static final Object[] p;
    private static final String[] q;

    @Override
    public double getHeight() {
        long l = e ^ 0x78B6124DCE6FL;
        return this.viewHeight;
    }

    public void setViewWidth(double d) {
        long l = e ^ 0x7F4D9700C67CL;
        this.viewWidth = d;
    }

    public WindowView(String string, Window window, List<? extends WindowContent> object) {
        long l = e ^ 0x7F2F989B019L;
        WindowView windowView = object2;
        Object object2 = object;
        Object object3 = object = windowView;
        ((WindowView)object3).viewName = string;
        ((WindowView)object3).contentList = object2;
    }

    public void remove(WindowContent windowContent) {
        long l = e ^ 0xC7F2572A74FL;
        WindowView windowView = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = windowView;
        ((WindowView)windowContent).getContent().remove(windowContent2);
    }

    @Override
    public String getName() {
        long l = e ^ 0x5D509192AB43L;
        return this.viewName;
    }

    public double getViewHeight() {
        long l = e ^ 0x6E807F08C3C7L;
        return this.getHeight();
    }

    @Override
    public void tick() {
        long l = e ^ 0x6D7637D0368DL;
        WindowView windowView = this;
        Object object = this = windowView.contentList.iterator();
        try {
            while (true) {
                if (object.hasNext()) {
                    ((WindowContent)this.next()).tick();
                    object = this;
                    continue;
                }
                break;
            }
        }
        catch (class_151 class_1512) {
            throw WindowView.c(class_1512);
        }
    }

    public double getViewWidth() {
        long l = e ^ 0x5CDE48508402L;
        return this.getWidth();
    }

    public WindowView(Window window, List<? extends WindowContent> object) {
        long l = e ^ 0x687EAF6F2A49L;
        WindowView windowView = object2;
        Object object2 = object;
        object = windowView;
    }

    @Override
    public double getWidth() {
        long l = e ^ 0x25D7FC48467DL;
        return this.viewWidth;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = e ^ 0x3C4CADAA077FL;
        WindowView windowView = this;
        Object object = this = windowView.contentList.iterator();
        try {
            while (true) {
                if (object.hasNext()) {
                    ((WindowContent)this.next()).mouseReleased(d, d2, n);
                    object = this;
                    continue;
                }
                break;
            }
        }
        catch (class_151 class_1512) {
            throw WindowView.c(class_1512);
        }
    }

    public void setViewHeight(double d) {
        long l = e ^ 0x7464633844BDL;
        this.viewHeight = d;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        boolean bl;
        block5: {
            Iterator<? extends WindowContent> iterator;
            long l = e ^ 0x27A97D2CFF14L;
            WindowView windowView = iterator;
            int bl2 = 3 >> 2;
            iterator = windowView.contentList.iterator();
            boolean bl3 = WindowView.invoke59();
            while (true) {
                int n;
                block6: {
                    if (!iterator.hasNext()) break;
                    try {
                        try {
                            bl = ((WindowContent)iterator.next()).mouseScrolled(d, d2, d3);
                            if (!bl3) break block5;
                            if (!bl3) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw WindowView.c(class_1512);
                        }
                        if (!bl) continue;
                    }
                    catch (class_151 class_1513) {
                        throw WindowView.c(class_1513);
                    }
                    n = 3 & 5;
                }
                var10_7 = n;
                if (!bl3) break;
            }
            bl = var10_7;
        }
        return bl;
    }

    public List<WindowContent> getContent() {
        long l = e ^ 0x6CA0BB842179L;
        return this.contentList;
    }

    @Override
    public void unfocus() {
        long l = e ^ 0xF1F1DCA3FE3L;
        WindowView windowView = this;
        Object object = this = windowView.contentList.iterator();
        try {
            while (true) {
                if (object.hasNext()) {
                    ((WindowContent)this.next()).unfocus();
                    object = this;
                    continue;
                }
                break;
            }
        }
        catch (class_151 class_1512) {
            throw WindowView.c(class_1512);
        }
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = e ^ 0x3431172CEF0BL;
        int n2 = n;
        WindowView windowView = this;
        return (boolean)WindowView.d("o", (Object)WindowView.d("o", (Object)windowView, (long)-2779959087985426284L, (long)l), (Object)windowView, (double)d, (double)d2, (int)n2, (long)-2780630474772120749L, (long)l);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        boolean bl;
        block5: {
            Iterator<? extends WindowContent> iterator;
            long l = e ^ 0x69C72D8B1D5EL;
            WindowView windowView = iterator;
            int bl2 = 5 >> 3;
            boolean bl3 = WindowView.invoke59();
            iterator = windowView.contentList.iterator();
            while (true) {
                int n4;
                block6: {
                    if (!iterator.hasNext()) break;
                    try {
                        try {
                            bl = ((WindowContent)iterator.next()).keyTyped(n, n2, n3);
                            if (!bl3) break block5;
                            if (!bl3) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw WindowView.c(class_1512);
                        }
                        if (!bl) continue;
                    }
                    catch (class_151 class_1513) {
                        throw WindowView.c(class_1513);
                    }
                    n4 = 4 ^ 5;
                }
                var7_7 = n4;
                if (!bl3) break;
            }
            bl = var7_7;
        }
        return bl;
    }

    public void setContentList(List<? extends WindowContent> object) {
        long l = e ^ 0x7794E73C5559L;
        WindowView windowView = object2;
        Object object2 = object;
        object = windowView;
        ((WindowView)object).contentList = object2;
    }

    public abstract void renderViewContent(double var1, double var3);

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean charTyped(char c) {
        boolean bl;
        block5: {
            Iterator<? extends WindowContent> iterator;
            long l = e ^ 0x31FA65C2351CL;
            WindowView windowView = iterator;
            int bl2 = 3 >> 2;
            iterator = windowView.contentList.iterator();
            boolean bl3 = WindowView.invoke24();
            while (true) {
                int n;
                block6: {
                    if (!iterator.hasNext()) break;
                    try {
                        try {
                            bl = ((WindowContent)iterator.next()).charTyped(c);
                            if (bl3) break block5;
                            if (bl3) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw WindowView.c(class_1512);
                        }
                        if (!bl) continue;
                    }
                    catch (class_151 class_1513) {
                        throw WindowView.c(class_1513);
                    }
                    n = 4 ^ 5;
                }
                var5_5 = n;
                if (bl3) break;
            }
            bl = var5_5;
        }
        return bl;
    }

    public WindowViewHandlerBase getViewHandler() {
        long l = e ^ 0x114B94A1CC31L;
        return RusherHackAPI.getWindowManager().getWindowHandler().getViewHandler();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void renderContent(double d, double d2, WindowView windowView) {
        long l = e ^ 0x3B9AA92067F7L;
        WindowView windowView2 = object;
        Object object = windowView;
        windowView = windowView2;
        object = WindowView.d("o", (Object)windowView, (long)5879040559784011648L, (long)l);
        synchronized (object) {
            WindowView windowView3 = windowView;
            CallSite callSite = WindowView.d("o", (Object)windowView3, (long)5880344255493375304L, (long)l);
            WindowView.d("o", (Object)callSite, (double)WindowView.d("o", (Object)windowView, (long)5880433343897711571L, (long)l), (double)WindowView.d("o", (Object)windowView, (long)5879717044287978697L, (long)l), (double)WindowView.d("o", (Object)windowView, (long)5879228836092296482L, (long)l), (double)WindowView.d("o", (Object)windowView, (long)5878917814845056221L, (long)l), (long)5878789536553181261L, (long)l);
            WindowView.d("o", (Object)WindowView.d("o", (Object)windowView3, (long)5879333158432671848L, (long)l), (Object)windowView, (double)d, (double)d2, (long)5880047035514101070L, (long)l);
            WindowView.d("o", (Object)callSite, (long)5880495141346281402L, (long)l);
            return;
        }
    }

    public void add(WindowContent windowContent) {
        long l = e ^ 0x7EA6F58BE165L;
        WindowView windowView = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = windowView;
        ((WindowView)windowContent).getContent().add(windowContent2);
    }

    public WindowHandlerBase getHandler() {
        long l = e ^ 0x221682527879L;
        return RusherHackAPI.getWindowManager().getWindowHandler();
    }

    public static void field567(boolean bl) {
        field395 = bl;
    }

    public static boolean invoke59() {
        return field395;
    }

    public static boolean invoke24() {
        boolean bl = WindowView.invoke59();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw WindowView.c(class_1512);
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = RusherhackImpl47.a(6336073076013183371L, -7462549817143132456L, MethodHandles.lookup().lookupClass()).a(163350538272802L);
        long l = e ^ 0x75D6CC21FA9DL;
        p = new Object[55];
        q = new String[55];
        WindowView.b();
        if (!WindowView.invoke59()) {
            WindowView.field567(true);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u009d\u008fjA9\u00ac\u0087\u00ba".getBytes("ISO-8859-1"));
                g = WindowView.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 c(class_151 class_1512) {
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

    private static int e(long l, long l2) {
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
            case 0 -> 50;
            case 1 -> 61;
            case 2 -> 38;
            case 3 -> 10;
            case 4 -> 24;
            case 5 -> 18;
            case 6 -> 56;
            case 7 -> 12;
            case 8 -> 0;
            case 9 -> 47;
            case 10 -> 22;
            case 11 -> 28;
            case 12 -> 2;
            case 13 -> 55;
            case 14 -> 14;
            case 15 -> 51;
            case 16 -> 31;
            case 17 -> 16;
            case 18 -> 36;
            case 19 -> 5;
            case 20 -> 57;
            case 21 -> 1;
            case 22 -> 48;
            case 23 -> 52;
            case 24 -> 4;
            case 25 -> 49;
            case 26 -> 6;
            case 27 -> 54;
            case 28 -> 63;
            case 29 -> 21;
            case 30 -> 46;
            case 31 -> 33;
            case 32 -> 8;
            case 33 -> 11;
            case 34 -> 30;
            case 35 -> 23;
            case 36 -> 19;
            case 37 -> 25;
            case 38 -> 32;
            case 39 -> 42;
            case 40 -> 45;
            case 41 -> 41;
            case 42 -> 20;
            case 43 -> 9;
            case 44 -> 26;
            case 45 -> 59;
            case 46 -> 34;
            case 47 -> 13;
            case 48 -> 53;
            case 49 -> 27;
            case 50 -> 39;
            case 51 -> 40;
            case 52 -> 60;
            case 53 -> 62;
            case 54 -> 3;
            case 55 -> 15;
            case 56 -> 37;
            case 57 -> 43;
            case 58 -> 17;
            case 59 -> 35;
            case 60 -> 29;
            case 61 -> 7;
            case 62 -> 58;
            default -> 44;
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
        WindowView.q[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = p;
        p[0] = "\u0006K[\r\u000f8\u001aQYQ\u0015,\nR\u0012@\u0011$\fWH\r\u001c=\u0000\u0017IJS:\u0000WXL\nc\u001fPYTS\u001a\u0000WXL\n\u001b\u0000\\K";
        objectArray[1] = Double.TYPE;
        WindowView.q[1] = "java/lang/Double";
        objectArray[2] = "xON+pNxOYw|Ab\u0004Yi|Teu\u000b0,";
        objectArray[3] = "_\u0019\nO\u001b:A\u0011\u0010\u0000y&F\f";
        objectArray[4] = "\u001e\u000bF\u0002C%\u0000\u0003\\M$$\u0011\u0018Q\u0017\u0002\"";
        objectArray[5] = "#X\u0003m[B(W\u0012\":L#\\\u0016x";
        objectArray[6] = "p.tA~yl4v\u001ddm|7=\fc~zrz\u0001xim:r\fi\u007f1\u0015P\u0003eot=q\u0003i";
        objectArray[7] = Integer.TYPE;
        WindowView.q[7] = "java/lang/Integer";
        objectArray[8] = Void.TYPE;
        WindowView.q[8] = "java/lang/Void";
        objectArray[9] = Boolean.TYPE;
        WindowView.q[9] = "java/lang/Boolean";
        objectArray[10] = "tR[=9>hHYa#*xK\u0012p$9~\u000eU}?.iF]p.85iop9$wL]q'.";
        objectArray[11] = "2\u001b@l\u001d^9\u0014Q#`F*\u0013Xj";
        objectArray[12] = "\u0000GZmet\u001c]X1\u007f`\f^\u0013 xs\n\u001bT-cd\u001dS\\ rrA|i:gd\u000eWQ&";
        objectArray[13] = Character.TYPE;
        WindowView.q[13] = "java/lang/Character";
        objectArray[14] = "ZGzp\u000e?F]x,\u0014+V^3=\u0010#P[ip\u001d:\\\u001bh7R=\\[y1\u000bdb\\s:\u0013=c\\x)4+[Qq;\u000e\bTFx";
        objectArray[15] = "Iz\\Lv*U`^\u0010l>Ec\u0015\u0001k-C&R\fp:TnZ\u0001a,\bAo\u000bg4GjW\u0007";
        objectArray[16] = "\u0000\u0016{F\u0019|\u001c\fy\u001a\u0003h\f\u000f2\u000b\u0007`\n\nhF\ny\u0006Jo\u0011\u0018}\n\t2!<`\u0001\u0000s\u001f&h\u0001\u0005{\r\u0019";
        objectArray[17] = "M7\u0006\tmAQ-\u0004UwUA.ODs]G+\u0015\t~DKk\u0014N1CK+\u0005Hh\u001au,\u000fCpCj$\u000fCsQP\u0007\u0000Tz";
        objectArray[18] = "Z\u0013ucd\u0016F\tw?~\u0002V\n<.z\nP\u000ffcw\u0013\\O@8e\u000bP\u0013Z,u\bt1[";
        objectArray[19] = "XT^3noDN\\ot{TM\u0017~psRHM3}j^\bLt2m^H]rk4TIWiytC\bntr~XQzrrnRHM";
        objectArray[20] = "v(qGyNj2s\u001bcZz18\ngR|4bGjKptd\fe_|(8 Y^w>s\u001bnI+\u001e";
        objectArray[21] = "(\u0007W&Lt4\u001dUzV`$\u001e\u001ekRh\"\u001bD&_q.[BmPe\"\u0007\u001eAmb.\u0006CgL`%\u0019U";
        objectArray[22] = "\u00179|L|\u007fD9*\rE \u0016!\u00100=?E\"$R/ @]";
        objectArray[23] = "Y+fFBH\u0019$&\u0004&\u001c\t0 `W\u000f\u00045Z\rK\nP)aG\u001dOPYd]\u001f\f\u0013c1\u0007GKi";
        objectArray[24] = "JtzYst\u0019t,\u0018J+Kl\u0017%24\u0018o\"G +\u001d\u0010";
        objectArray[25] = ")\u0012N)\u0014iz\u0012\u0018h-6(\n)8K5(\f\u001e/-5;\r\u00185W&#\u0011\u000fU";
        objectArray[26] = "V`w\u0003UM\u0014*5\u0002:Y\u0000*s>\u0001BQ&e\u0005WF\f3\u000f";
        objectArray[27] = "6.\tx\u000b\u001fcdVfz\u001d?f=l\u001b\u001e#y\u001cM\u001d\u0015X#\u0017l\u001d\u0006%u_v\u0019e";
        objectArray[28] = "?\u0001u\u0011J'rDwC/>gAp\u0016t0z[o\u001fB7\u0000D{EP>bVd@/#p\u0002t\u001eM1o\u0007\u000b\u0003_e\u007fYi\u0011@`\u0000\u0002jBT!:W0\u001a\u0013[";
        objectArray[29] = "\u0002\u001fx\u007fQqW\u001bo)hr\u0002Dl \u0005H\u0006Dl)\u0012L\nO\u007f\u000f\u000ft\u0017Of8h(R\u001cpx\u0002*Q\u0018\u0000<\u0018,\u0014Gb.\u0007)kZpz\u0017w\tHo\u007fh/\u001aIg'\u0015yRScD";
        objectArray[30] = "@\u0010MX\u0013r\u001dLN\u000f}k\u0006@[\u000f\u0001m\u0000-\u001a\\\u00057\u0015_X\u0016G6z";
        objectArray[31] = "\u00017<DXi\u0003484\u0211\u0003\u0005o;O\u001e9P5c\bd";
        objectArray[32] = "+\u0010\u001c$\u0004riZ^%k`yQ\"t\u001b|\u0010\u0014\u0005 \u0010z*A_xW\u0000";
        objectArray[33] = ":#y\u001c\u001evo'nJ'u:xmCJK2s~b@h(sJCF~0sm'\u001d,mn=M\u001f/i\u001eyW\u0019j6|kH\u001c\u0015+n?XBw9q:'\u001a\u007fjs}IX|>w\u0001\u0019F,(d;L\u001cto\u001e";
        objectArray[34] = "j\u0015T\u001abPh\u0016Pj\u0132:nMS\u0011$\u0000;\u0017\u000bV^";
        objectArray[35] = "gnz\u0007+M2$%\u0019ZLb?n\u0003=MC9ex\"G7!p\u001a0X2^m\bdHl<\u007f\u0017a7q.+\u0007?Uc1.x\"G7!p\u001a0X2^(\t1Pj#~A+T\t";
        objectArray[36] = ",|\b;1[lsHyU\u0007q\u007fh0-\tp\u000e\t+l\t``K(8\r\u001c3^x8\u0018rq],<d!d\r,)\ncgY(UZ}7O;o\u000f'o\bA";
        objectArray[37] = "\u0015:QU\u001e\t\u00179U%\u04ddc\u0011bV^XYD8\u000e\u0019\"^^h\bF_\b\u0016r\f%";
        objectArray[38] = "&g\u0001$)B$d\u0005TkIq!\u007f9tG|\"?,e\u0016c;]>z\u0013";
        objectArray[39] = "\u00124-w\u000fj\u00107)\u0007X\u0000\u0011o/6V?\u0012sxz39J1\"b\f:Vfn\u0007";
        objectArray[40] = "[D[z]R\u0006\u0018X-3C\r\u00157\u007fN\u0016\u001d\u0013\f)JK\by\t%\nQ\u001bC\\\u007fR\u0016a";
        objectArray[41] = "`>~\u0005\u001fsb=zuLt&X!\u0019_yZ\u007f0K\\|8m/N#";
        objectArray[42] = "x\u0019\u0018_2\u000bz\u001a\u001c/e\u0006$\\KIr%#[Z/4\\.\u001eHWi\u0000-I";
        objectArray[43] = "\u0013\u0010Eb\u0004\u0010\u0011\u0013A\u0012W\u0017Uw\u001a\u007fG:@O\u0017vU\u0000)@Fj\u0003CJ\u0015B}Uz";
        objectArray[44] = "/c9>\u0004]-`=NFVx%X/TKuZ\u007f>\u0006Hp8m!\u0003";
        objectArray[45] = "qI3\u001c\u0005esJ7lVb70`\rVo7pu\u001c\u0007p.\u0012g\u0003\u0002\u000f";
        objectArray[46] = "\u001b2&#YOOs${!\u001a\u001dr@\"L\n0gx/E\u0018\n\u000ew~YNIm\"zN\u0018p";
        objectArray[47] = "\u0001!\u001b \u0003\n\u0003\"\u001fPP\rGSB6C\r]d%j\u0002\f\u0005v]7^\u000fR\u0018";
        objectArray[48] = "<]cL!,k]nCO gKyD\u0015(d[kR\")\u0000Nr\u00170 b\\m\u0012O=p\b}L-/o\r\u0002\u0014%|mJlV&(i6?X$\"cKi\u0010>&\u0000";
        objectArray[49] = "HcEU\u0015!\u0018;@Pd/O${\u000e\u0002,E'd\u0006\u0002,F5^o\u000f|\u001a8\\U[=\u0018`$";
        objectArray[50] = "=8\u0007|~^5zMt@V;8b$&U1;x,&P9)GE*\u00027~L$zZ2{=";
        objectArray[51] = "30RW?]13V'}Vdv*NfZ\t6\u001dEzUfj\u0001\u0016\u007f";
        objectArray[52] = "O[\u001f7tq\u0012\u0007\u001c`\u001as\u0018\u0003\u0014ww\tN\u001bOup2\u0018\u001f\u0012`\u001a7\u0014_\bs bN\u0007O\t";
        objectArray[53] = "D\u0003\f\nv/I\n\u001a\r\u000b8L\n\u0014c65F\u0006\u0014\u001e`}\\\u0002w";
        Object[] objectArray2 = objectArray;
        objectArray[54] = "`\u0012Gw\u000bs3\u0012\u001162>j\u0018\u001d`O8\fK\u000b`U q\u001dCzQC";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = WindowView.e(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                WindowView.p[n] = clazz = Class.forName(q[n]);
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
        Field field = WindowView.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = WindowView.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = WindowView.e(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = q[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowView.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowView.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowView.c(clazz3, string2, clazz2)) != null) {
                    WindowView.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowView.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowView.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowView.f(389690421427378L, 0L);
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
        Method method = WindowView.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = WindowView.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = WindowView.e(l, l2);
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
                clazz3 = WindowView.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowView.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowView.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowView.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowView.f(389690421427378L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowView.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowView.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowView.f(389690421427378L, 0L);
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
            if (c == '\u00d5' || c == '\u00e8' || c == 'i' || c == 'F') {
                field = WindowView.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = WindowView.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'P' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = WindowView.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/view/WindowView" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(WindowView.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

