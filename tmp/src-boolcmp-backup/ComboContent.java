/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.Pair
 */
package org.rusherhack.client.api.ui.window.content;

import it.unimi.dsi.fastutil.Pair;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ComboContent
extends WindowContent {
    private final List<Pair<WindowContent, ComboContent$AnchorSide>> field136;
    private WindowView field438;
    private static final long a = RusherhackImpl47.a(909728456914695029L, -6599589638041853837L, MethodHandles.lookup().lookupClass()).a(271332839779158L);
    private static final Object[] c = new Object[61];
    private static final String[] d = new String[61];

    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = a ^ 0x1F94E70DD00BL;
        ComboContent comboContent = this;
        Object object = this = comboContent.field136.iterator();
        try {
            while (true) {
                if (object.hasNext()) {
                    ((WindowContent)((Pair)this.next()).left()).mouseReleased(d, d2, n);
                    object = this;
                    continue;
                }
                break;
            }
        }
        catch (class_151 class_1512) {
            throw ComboContent.a(class_1512);
        }
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        block2: {
            boolean bl;
            Iterator<Pair<WindowContent, ComboContent$AnchorSide>> iterator;
            long l = a ^ 0x471378B2860L;
            ComboContent comboContent = iterator;
            iterator = comboContent.field136.iterator();
            int[] nArray = WindowContent.invoke36();
            block0: while (true) {
                if (!iterator.hasNext()) break block2;
                bl = ((WindowContent)((Pair)iterator.next()).left()).mouseScrolled(d, d2, d3);
                do {
                    if (!bl) continue block0;
                    bl = (4 ^ 5) != 0;
                } while (nArray != null);
                break;
            }
            return bl;
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getWidth() {
        long l = a ^ 0x60FB6EF9109L;
        int[] nArray = WindowContent.invoke36();
        try {
            WindowView windowView;
            try {
                windowView = this.field438;
                if (nArray != null) return windowView.getViewWidth() - 1.0;
                if (windowView == null) return 0.0;
            }
            catch (class_151 class_1512) {
                throw ComboContent.a(class_1512);
            }
            windowView = this.field438;
            return windowView.getViewWidth() - 1.0;
        }
        catch (class_151 class_1513) {
            throw ComboContent.a(class_1513);
        }
    }

    @Override
    public boolean charTyped(char c) {
        block2: {
            boolean bl;
            Iterator<Pair<WindowContent, ComboContent$AnchorSide>> iterator;
            long l = a ^ 0x12222F65E268L;
            ComboContent comboContent = iterator;
            iterator = comboContent.field136.iterator();
            int[] nArray = WindowContent.invoke36();
            block0: while (true) {
                if (!iterator.hasNext()) break block2;
                bl = ((WindowContent)((Pair)iterator.next()).left()).charTyped(c);
                do {
                    if (!bl) continue block0;
                    bl = (3 >> 1) != 0;
                } while (nArray != null);
                break;
            }
            return bl;
        }
        return false;
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void renderContent(double var1_3, double var3_4, WindowView var5_5) {

    }
    @Override
    public double getHeight() {
        double d;
        int n;
        long l;
        block8: {
            l = a ^ 0x5B6E58EA191BL;
            ComboContent comboContent = this;
            int n2 = 5 >> 3;
            Iterator<Pair<WindowContent, ComboContent$AnchorSide>> iterator = comboContent.field136.iterator();
            int[] nArray = WindowContent.invoke36();
            while (true) {
                block9: {
                    if (!iterator.hasNext()) break;
                    double d2 = ((WindowContent)iterator.next().left()).getHeight();
                    try {
                        try {
                            double d3 = d2 - (double)n2;
                            n = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                            if (nArray != null) break block8;
                            if (nArray != null) break block9;
                        }
                        catch (class_151 class_1512) {
                            throw ComboContent.a(class_1512);
                        }
                        if (n <= 0) continue;
                    }
                    catch (class_151 class_1513) {
                        throw ComboContent.a(class_1513);
                    }
                    int n3 = n2 = (int)d2;
                }
                if (nArray != null) break;
            }
            n = n2;
        }
        try {
            d = n;
            if (Setting.string140()) {
                ComboContent.a("R", (Object)new int[4], (long)-572891229603993910L, (long)l);
            }
        }
        catch (class_151 class_1514) {
            throw ComboContent.a(class_1514);
        }
        return d;
    }

    public void addContent(WindowContent windowContent, ComboContent$AnchorSide object) {
        long l = a ^ 0x4384944F181FL;
        ComboContent comboContent = object2;
        Object object2 = object;
        object = comboContent;
        ((ComboContent)object).field136.add((Pair<WindowContent, ComboContent$AnchorSide>)Pair.of((Object)windowContent, (Object)object2));
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = a ^ 0x17E95D8B387FL;
        ComboContent comboContent = callSite;
        CallSite callSite = ComboContent.a("\u00e9", (Object)ComboContent.a("\u00f5", (Object)comboContent, (long)-2780802477066382109L, (long)l), (long)-2780462031305507267L, (long)l);
        CallSite callSite2 = ComboContent.a("R", (long)-2780615618327850691L, (long)l);
        while (ComboContent.a("\u00e9", (Object)callSite, (long)-2780899425343917308L, (long)l) != false) {
            Pair pair = (Pair)ComboContent.a("\u00e9", (Object)callSite, (long)-2781313368342618754L, (long)l);
            Object object = ComboContent.a("\u00e9", (Object)ComboContent.a("R", (long)-2778929047323220504L, (long)l), (long)-2779568957330643557L, (long)l).getContentHandler().handleMouseClicked(((WindowContent)((Object)ComboContent.a("\u00e9", (Object)pair, (long)-2781516620475138307L, (long)l))), d, d2, n, ComboContent.a("\u00f5", (Object)comboContent, (long)-2779812308278823402L, (long)l));
            while (object != false) {
                object = 4 ^ 5;
                if (callSite2 != null) continue;
                return (boolean)object;
            }
        }
        return false;
    }

    public ComboContent(Window iScrollable) {
        super((Window)iScrollable2);
        ComboContent comboContent = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = comboContent;
        IScrollable iScrollable3 = iScrollable;
        ((ComboContent)iScrollable3).field136 = new ArrayList<Pair<WindowContent, ComboContent$AnchorSide>>();
    }

    public void addContent(WindowContent windowContent) {
        long l = a ^ 0xD05D03B22EEL;
        ComboContent comboContent = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = comboContent;
        ComboContent.a("\u00e9", (Object)windowContent, (Object)windowContent2, (Object)ComboContent.a("\u00d2", (long)-4324591043337131061L, (long)l), (long)-4326016580958951960L, (long)l);
    }

    public List<Pair<WindowContent, ComboContent$AnchorSide>> getContents() {
        long l = a ^ 0x75DDE2332C9L;
        return this.field136;
    }

    @Override
    public void unfocus() {
        long l = a ^ 0x2CC7576DE897L;
        ComboContent comboContent = this;
        Object object = this = comboContent.field136.iterator();
        try {
            while (true) {
                if (object.hasNext()) {
                    ((WindowContent)((Pair)this.next()).left()).unfocus();
                    object = this;
                    continue;
                }
                break;
            }
        }
        catch (class_151 class_1512) {
            throw ComboContent.a(class_1512);
        }
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        block2: {
            boolean bl;
            Iterator<Pair<WindowContent, ComboContent$AnchorSide>> iterator;
            long l = a ^ 0x4A1F672CCA2AL;
            ComboContent comboContent = iterator;
            iterator = comboContent.field136.iterator();
            int[] nArray = WindowContent.invoke36();
            block0: while (true) {
                if (!iterator.hasNext()) break block2;
                bl = ((WindowContent)((Pair)iterator.next()).left()).keyTyped(n, n2, n3);
                do {
                    if (!bl) continue block0;
                    bl = (5 >> 2) != 0;
                } while (nArray != null);
                break;
            }
            return bl;
        }
        return false;
    }

    static {
        ComboContent.b();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 61;
            case 1 -> 58;
            case 2 -> 53;
            case 3 -> 52;
            case 4 -> 44;
            case 5 -> 12;
            case 6 -> 24;
            case 7 -> 10;
            case 8 -> 16;
            case 9 -> 9;
            case 10 -> 40;
            case 11 -> 42;
            case 12 -> 21;
            case 13 -> 60;
            case 14 -> 55;
            case 15 -> 26;
            case 16 -> 22;
            case 17 -> 36;
            case 18 -> 25;
            case 19 -> 63;
            case 20 -> 48;
            case 21 -> 7;
            case 22 -> 50;
            case 23 -> 43;
            case 24 -> 17;
            case 25 -> 8;
            case 26 -> 1;
            case 27 -> 59;
            case 28 -> 14;
            case 29 -> 46;
            case 30 -> 13;
            case 31 -> 5;
            case 32 -> 57;
            case 33 -> 37;
            case 34 -> 47;
            case 35 -> 41;
            case 36 -> 18;
            case 37 -> 3;
            case 38 -> 2;
            case 39 -> 15;
            case 40 -> 54;
            case 41 -> 45;
            case 42 -> 20;
            case 43 -> 38;
            case 44 -> 51;
            case 45 -> 19;
            case 46 -> 34;
            case 47 -> 11;
            case 48 -> 30;
            case 49 -> 35;
            case 50 -> 27;
            case 51 -> 23;
            case 52 -> 56;
            case 53 -> 31;
            case 54 -> 6;
            case 55 -> 29;
            case 56 -> 39;
            case 57 -> 4;
            case 58 -> 62;
            case 59 -> 32;
            case 60 -> 28;
            case 61 -> 0;
            case 62 -> 33;
            default -> 49;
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
        ComboContent.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = c;
        c[0] = "\u0012i\u0003l\u0016?\u000es\u00010\f+\u001epJ!\b#\u0018u\u0010l\u0005:\u00145\u0011+J=\u0014u\u0000-\u0013d\u001et\n6\u0001$\t53+\n.\u0012l'-\n>\u0018u\u0010";
        objectArray[1] = "aQ";
        objectArray[2] = "\u001fpW6XF\u0003jUjBR\u0013i\u001e{FZ\u0015lD6KC\u0019,Eq\u0004D\u0019lTw]\u001d\u0013m^lO]\u0004,swGQ\u001fA_v^V\u001ev";
        objectArray[3] = "X\u001dWcJ?D\u0007U?P+T\u0004\u001e.T#R\u0001DcY:^AE$\u0016=^\u0001T\"OdA\u0006U:\u0016\u001d^\u0001T\"O\u001c^\nG";
        objectArray[4] = "3^{!X\u001d3^l}T\u0012)\u0015lcT\u0007.d>:\u0004";
        objectArray[5] = Double.TYPE;
        ComboContent.d[5] = "java/lang/Double";
        objectArray[6] = "\u0012h9Yl)\u0016u9Hq)Uzv_v5\u000fu{\u0002R!\u0012n";
        objectArray[7] = "g~nj|\u0000lq\u007f%\u001d\u000egz{\u007f";
        objectArray[8] = "\bK$w\u0007\u0013\u0016C>8`\u0012\u0007X3bF\u0014";
        objectArray[9] = "I\\M\u0015\u0002PUFOI\u0018DEE\u0004X\u001cLC@^\u0015\u0011UO\u0000_R^RO@NT\u0007\u000bqGD_\u001fRnOD_\u001c@TlKH\u0015";
        objectArray[10] = "\u000ec\u000e1^'\u0012y\fmD3\u0002zG|@;\u0004\u007f\u001d1M\"\b?\u001cv\u0002%\b\u007f\rp[|6x\u0007{C%\"~\u0007kI<\u0015Y\bqH>\u0004c+~_7";
        objectArray[11] = Integer.TYPE;
        ComboContent.d[11] = "java/lang/Integer";
        objectArray[12] = Boolean.TYPE;
        ComboContent.d[12] = "java/lang/Boolean";
        objectArray[13] = "wnkM^zifq\u0002<fn{";
        objectArray[14] = "NTrj\n\u0003RNp6\u0010\u0017BM;'\u0014\u001fDHaj\u0019\u0006H\bf=\u000b\u0002DK;\r/\u001fOBz35\u0017OGr!\n";
        objectArray[15] = "2h:\u0011\tO.r8M\u0013[>qs\\\u0017S8t)\u0011\u001aJ44\u000fJ\bR8h\u0015^\u0018Q\u001cJ\u0014";
        objectArray[16] = "W\u0004U\u0005c1K\u001eWYy%[\u001d\u001cH~6]X[Ee!J\u0010SHt7\u0016?fRa!Y\u0014^N";
        objectArray[17] = Character.TYPE;
        ComboContent.d[17] = "java/lang/Character";
        objectArray[18] = Void.TYPE;
        ComboContent.d[18] = "java/lang/Void";
        objectArray[19] = "@m\rI%)\\w\u000f\u0015?=LtD\u00048.J1\u0003\t#9]y\u000b\u00042/\u0001V)\u000b>?D~\b\u000b2";
        objectArray[20] = "T\u0019\u000bT3mH\u0003\t\b)yX\u0000B\u0019.j^E\u0005\u00145}I\r\r\u0019$k\u0015\"?\u00193wW\u0007\r\u0018-}";
        objectArray[21] = "\n\u0019\u0018n;d\u0016\u0003\u001a2!p\u0006\u0000Q#%x\u0000\u0005\u000bn(a\fE\n)gf\f\u0005\u001b/>?\u0006\u0004\u00114,\u007f\u0011E</$s\n(\u0010.=t\u000b\u001f[\u0001'r\r\u0004\r\u0013 u\u0000";
        objectArray[22] = "\u001bk |\u0015r\u0007q\" \u000ff\u0017ri1\u000bn\u0011w3|\u0006w\u001d72;Ip\u001dw#=\u0010)\u0017v)&\u0002i\u00007$=\nw\u001bw\"<\u0013) |?&!n\u0011u#\u0011\bj\u0004v)7\ts";
        objectArray[23] = "\u0017\u0015\u0011'jL\u000b\u000f\u0013{pX\u001b\fXjwK\u001dI\u0005llM\u0011\t\u0011'K\\\f\u0013\u001fg\u007f";
        objectArray[24] = "\u0013w";
        objectArray[25] = "*\u000e^&/C/\u000fJT'$*\u0017[&;Z~\u000eBn";
        objectArray[26] = "#\f\u007fm*e*@!|Ilv\u0011\nz/yw\u001b=\u001dr|t\u000f9zw}`},d#;|A1|.<\u001a\u00163txj+\u0012:\u007f-\u0005";
        objectArray[27] = "+;K1Tf+zH!jk!(Q\u0000\u001bx,-+7Ur:<Q1Ti.A\u001b$\b>|0P<\u0011pA";
        objectArray[28] = "T\u000eM6\u0005E\u0002\u0004\f`o\u000fW\bch\u0003\bZt\u0007i\u0004\u0006V\nSp\u001dN:\u001fN`^\u001b\u000b\u001bGk\u000bt";
        objectArray[29] = "5 \u000e9i\u000er)\u0004>\u0017\u0000d\u007f\u001b@*\u0005s*\u001c,*\u00071mg";
        objectArray[30] = "\u001b#uc!IZ=d=Q\u001eK-r^l\u0019\\fu2l\u001b\u001e!\u000e";
        objectArray[31] = "mu&\\\f\u0012ht2.\u000f\u0018*]H\u0015\u0014\u001e$`6A\r\u0007l\fsN\u001f\u0007:r'W\u0006OV";
        objectArray[32] = "u\u0011K~&Mp\u0010_\f\u01bb*.P\u001a1e\u001a+\u0017\u001fh^";
        objectArray[33] = "LY7GS\\\\K.Y/_GV'TtQZL8]BV \u0010<R]V^D%K\u0015:\u001bK7KCDOR.\u0003/\u0001@@.UQUYYf9\u001fBB\u0015aHTZ[[\\";
        objectArray[34] = "A8E%Q3\u0015fB=4#\fi\u0006+H%\n\u0004A<O\u007f\u00005\u0000\"^!p";
        objectArray[35] = "\b0P?>\u0003\u0018zJ Z\u01deg:K%d\u0007\u0016qS<*:\fxZv5\u000b\bqQ#Z";
        objectArray[36] = ":[\u0010Ao\u0011{E\u0001\u001f\u001f@n^-\u0011o\\\u0007\u0015\u0013\u001e!\u001dv^\u000b\u0007o ";
        objectArray[37] = "\bc\f!A\u0012\rb\u0018SHu\bz\t!U\u000b\\c\u0010i";
        objectArray[38] = "=\fq6wv8\reD\u03b8\u0011fM y4!c\n% \u000fzt\u001c.+>~}\u0017{D";
        objectArray[39] = "qRa_~\u0014x\u001e?N\u001d\u010fH\u0012c\u0016z\u00119F=\u0011b";
        objectArray[40] = "n\u0010\u000b(*\f;\u0000\bwW\u00138\u001fXt:)<\u001fX}-86\u001fH}1\u000fQBM~%\u000b6GLjWH1\u0012F|)\u001c(\u000b\u000e\u0010l\u0013:\u000bXn8\n#C4*-\u00131@\fuk\u0016#y_b>B>H[k5\u0017Q";
        objectArray[41] = "\u001d\u0002WP\t\u0002\rHMOm\u053ar\bLJS\u0006\u0003CTS\u001d;";
        objectArray[42] = "01#\u0015Ag0p \u0005\u007fb7:\u001f\t\u0007l6Ks\u0011\u0014}g.}\u0006NjZ{*\u0013\u0003<?u=I\u0014\u0001j\"(\u0004Bdd5r\u0013\u007f1\")}E\u000ez:03x";
        objectArray[43] = "w]mR`\u0000#\u0003jJ\u0005\u0018*\rT\bd\u000b}\u001a8\bfI:adMgO{\u0010/U~\u0001F";
        objectArray[44] = "?S1\f\u001fN:R%~\bDxu>\u0012\u001bI\u0004\u0011?\u0015\u0015EzE&\f])";
        objectArray[45] = "^RV?/\u000f\u0019[\\8Q\u0002\fc\u0002'+^\u0019\u000f\u0002%i\u0019b^^<j\u001e\u000e^\\~-e^RV?/\u000f\u0019[\\8Q";
        objectArray[46] = "c]\u0013\fD!~E\u001e\u000b\"YCj%2Odd\u001a\u001f\u000eR|i\u001d";
        objectArray[47] = "'A\u0013/3\u0017`H\u0019(M\u0007z\u001f\u001a*M@z\nA-!@xH\u0006V";
        objectArray[48] = " T1\bYF%U%zNLgm2\u001bNAg-d\u001aJSwS0\u0003S\u001b\u001b";
        objectArray[49] = "\rKY8Q=\nPA{h-^Ste\u000e>^ICB\u0001$_KRxh}Z\u0010\u0007\u007f\u0017(J\u0013X\u0002";
        objectArray[50] = "GC>\u0014\u0012y\u0012S=Kof\u0011LmH\u0002C\u001fWzA$b\u0019AbA\u0003\u0006CSo^\u0017aFR{,Tf\u0013XmR\u0000\u007f\n\u0010\u0001\u0017\u000fm\nF\u007fC\u0016tB*1E\u0004zEO?R^mx\u0010{L\u000f?@O=I\u001d\u0006HRc\u0012Rw\u0003Jz\\o";
        objectArray[51] = "\u0001i\n\u00198v\u001dd\u001d@\u0000#\nz\u0001\u0017Z+\tj\u0013\u0001m*m<\u001a\u0011r*\u0013h\u0003\b:FVg\u0011\bl8\u0002~\b@\u0000v\u0004l\u0006Gex\u00136\u0011zk4\u00046\u0015Ko=\u000fcz";
        objectArray[52] = "\u0000k\u0003(!+\t']9B$Tf}5#$Yf=c\" KvC7;9\u0003\u001a";
        objectArray[53] = "}U\u007ftX$t\u0019!e;\u0457D\u001e;d[}|A}aI";
        objectArray[54] = "Nv\u0010\u001d\u0004\f\u0006w\r\u0018f\b\u0012w4\u001b\u0000\u000b\u0018t+\u0013\u0000\u000b\u001bf\u0011zX\u0003\u00191R\u0005_\u0018\u0001rk";
        objectArray[55] = "dt\u0007\u0006PIau\u0013tSC#]iOHE-a\u0017\u001bQ\\e\rR\u0014C\\3s\u0006\rZ\u0014_";
        objectArray[56] = "gF\u0003\u0003\u000ft\u007f@\u0006D4+`\u0003$\u001eR(j\u0000>\u0016R-b\u0012\u0001\u007f\u00059v\u0018\u0019\u0014M8k\u001d{";
        objectArray[57] = "8H1^\u0016\u001b1\u0004oOu\u0014lEPO\u0019\u0007a94N\u001e\tmG`W\u0007A\u0001";
        objectArray[58] = ".z\u00117z='6O&\u00194\u00171S\"y&lkD7p]-wJ'b&w`_.\u0019";
        objectArray[59] = "\u00120uiZ8Mvp{coE6Kh\u000e\u007fw+yu\u0003\u0000\u0013*~{\u000f~G3g3c";
        Object[] objectArray2 = objectArray;
        objectArray[60] = "\u001f![\u0019\r?\u001a Ok\b>J?^\u0016\u000eXO*\\Z\u001aiK#W\u000fu";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ComboContent.e(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                ComboContent.c[n] = clazz = Class.forName(d[n]);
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
        Field field = ComboContent.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ComboContent.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ComboContent.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = ComboContent.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ComboContent.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ComboContent.c(clazz3, string2, clazz2)) != null) {
                    ComboContent.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ComboContent.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ComboContent.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ComboContent.f(560703839601053L, 0L);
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
        Method method = ComboContent.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ComboContent.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ComboContent.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = ComboContent.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ComboContent.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ComboContent.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ComboContent.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ComboContent.f(560703839601053L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ComboContent.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ComboContent.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ComboContent.f(560703839601053L, 0L);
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
            if (c == '\u00f5' || c == 't' || c == '\u00d2' || c == 'q') {
                field = ComboContent.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 't' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ComboContent.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'R' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ComboContent.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/content/ComboContent" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ComboContent.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

