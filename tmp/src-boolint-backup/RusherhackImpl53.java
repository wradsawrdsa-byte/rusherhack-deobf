/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.bind.key.MouseKey;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.PanelItemBaseImpl;
import org.rusherhack.client.impl.ResizeableWindow$2;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.RusherhackImpl41;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u0501<org.rusherhack.client.api.setting.BindSetting>, not org.rusherhack.client.impl.RusherhackImpl41 - discarding signature.
 */
public final class RusherhackImpl53
extends RusherhackImpl41 {
    private boolean field42;
    private final Animation field84;
    private static final long j = RusherhackImpl47.a(1429241151626921011L, 3575328245782273764L, MethodHandles.lookup().lookupClass()).a(256467617251322L);
    private static final String l;
    private static final long m;
    private static final Object[] q;
    private static final String[] r;

    /*
     * Exception decompiling
     */
    @Override
    public boolean keyTyped(int var1_2, int var2_4, int var3_5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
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
    public String string124() {
        RusherhackImpl53 c_E7F300;
        block9: {
            RusherhackImpl53 c_E7F3002;
            block10: {
                long l;
                block15: {
                    Object object;
                    double d;
                    block13: {
                        double d2;
                        block14: {
                            boolean bl;
                            block11: {
                                block12: {
                                    l = j ^ 0x53C36FE62DF9L;
                                    bl = ResizeableWindow$2.invoke86();
                                    c_E7F3002 = object;
                                    try {
                                        c_E7F300 = c_E7F3002;
                                        if (!bl) break block9;
                                        if (c_E7F300.field42) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw RusherhackImpl53.a(class_1512);
                                    }
                                    d2 = c_E7F3002.field84.get();
                                    try {
                                        double d3 = d2 - 0.25;
                                        d = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                                        if (!bl) break block11;
                                        if (d < 0) {
                                        }
                                        break block12;
                                    }
                                    catch (class_151 class_1513) {
                                        throw RusherhackImpl53.a(class_1513);
                                    }
                                    object = "T";
                                    break block15;
                                }
                                double d4 = d2 - 0.5;
                                d = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                            }
                            try {
                                if (!bl) break block13;
                                if (d < 0) {
                                }
                                break block14;
                            }
                            catch (class_151 class_1514) {
                                throw RusherhackImpl53.a(class_1514);
                            }
                            object = RusherhackImpl31.p("o");
                            break block15;
                        }
                        double d5 = d2 - 0.75;
                        d = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                    }
                    object = d < 0 ? BindManagerBase.$("'") : RusherhackImpl31.p(">");
                }
                Object[] objectArray = new Object[3 >> 1];
                objectArray[5 >> 3] = object;
                return RusherhackImpl53.a("K", BindManagerBase.$(RusherhackImpl53.l), (Object)objectArray, (long)-6971636528815450372L, (long)l);
            }
            c_E7F300 = c_E7F3002;
        }
        return super.string124();
    }

    @Subscribe
    private void field296(EventMouse$Key object) {
        block12: {
            Object object2;
            block13: {
                int n;
                block11: {
                    long l = j ^ 0x70E17C947A1AL;
                    boolean bl = ResizeableWindow$2.invoke19();
                    RusherhackImpl53 c_E7F300 = object3;
                    Object object3 = object;
                    object = c_E7F300;
                    try {
                        try {
                            try {
                                n = ((EventMouse$Key)object3).getAction();
                                if (bl) break block11;
                                if (n != (3 & 5)) break block12;
                            }
                            catch (class_151 class_1512) {
                                throw RusherhackImpl53.a(class_1512);
                            }
                            object2 = object;
                            if (!bl) {
                            }
                            break block13;
                        }
                        catch (class_151 class_1513) {
                            throw RusherhackImpl53.a(class_1513);
                        }
                        n = ((RusherhackImpl53)object2).field42 ? 1 : 0;
                    }
                    catch (class_151 class_1514) {
                        throw RusherhackImpl53.a(class_1514);
                    }
                }
                if (n == 0) break block12;
                object2 = object;
            }
            ((BindSetting)((RusherhackImpl41)object2).field144).setValue(new MouseKey(((EventMouse$Key)object3).getButton()));
            ((RusherhackImpl53)object).field42 = 3 ^ 3;
            ((EventCancellable)object3).setCancelled((3 & 5) != 0);
        }
    }

    @Override
    public boolean field461() {
        return (3 ^ 3) != 0;
    }

    @Override
    public String string103() {
        RusherhackImpl53 c_E7F300;
        block4: {
            block5: {
                long l = j ^ 0x216A8053EF14L;
                boolean bl = ResizeableWindow$2.invoke19();
                try {
                    try {
                        c_E7F300 = this;
                        if (bl) break block4;
                        if (!c_E7F300.field42) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl53.a(class_1512);
                    }
                    return "";
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl53.a(class_1513);
                }
            }
            c_E7F300 = this;
        }
        return ((BindSetting)c_E7F300.field144).getDisplayValue();
    }

    public RusherhackImpl53(PanelBase<?> panelBase, PanelItemBaseImpl c_007646, BindSetting c_A80DA6) {
        long l = j ^ 0x6D982F48558L;
        RusherhackImpl53 c_E7F300 = c_A80DA62;
        RusherhackImpl41<Object> c_A80DA62 = c_A80DA6;
        c_A80DA6 = c_E7F300;
        c_A80DA6(panelBase, c_007646, c_A80DA62);
        ((RusherhackImpl53)c_A80DA6).field42 = 3 & 4;
        RusherhackImpl41<Object> c_A80DA63 = c_A80DA6;
        ((RusherhackImpl53)c_A80DA6).field84 = new Animation(Easing.LINEAR, m).setLoop((2 ^ 3) != 0).play();
        RusherhackImpl49.invoke132.subscribe(c_A80DA6);
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        RusherhackImpl53 c_E7F300;
        RusherhackImpl53 c_E7F3002;
        int n2;
        block21: {
            int n3;
            block20: {
                boolean bl;
                block18: {
                    block19: {
                        long l = j ^ 0x7DF2D0A36BABL;
                        bl = ResizeableWindow$2.invoke86();
                        n2 = n;
                        c_E7F3002 = this;
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                n3 = c_E7F3002.field339(d, d2);
                                                if (!bl) break block18;
                                                if (n3 == 0) break block19;
                                            }
                                            catch (class_151 class_1512) {
                                                throw RusherhackImpl53.a(class_1512);
                                            }
                                            n3 = n2;
                                            if (!bl) break block18;
                                        }
                                        catch (class_151 class_1513) {
                                            throw RusherhackImpl53.a(class_1513);
                                        }
                                        if (n3 == 0) {
                                        }
                                        break block19;
                                    }
                                    catch (class_151 class_1514) {
                                        throw RusherhackImpl53.a(class_1514);
                                    }
                                    n3 = c_E7F3002.field42 ? 1 : 0;
                                    if (!bl) break block18;
                                }
                                catch (class_151 class_1515) {
                                    throw RusherhackImpl53.a(class_1515);
                                }
                                if (n3 != 0) break block19;
                            }
                            catch (class_151 class_1516) {
                                throw RusherhackImpl53.a(class_1516);
                            }
                            c_E7F300 = c_E7F3002;
                            c_E7F3002.field42 = (4 ^ 5) != 0;
                        }
                        catch (class_151 class_1517) {
                            throw RusherhackImpl53.a(class_1517);
                        }
                    }
                    n3 = c_E7F3002.field42;
                }
                try {
                    try {
                        if (!bl) break block20;
                        if (n3 != 0) {
                        }
                        break block21;
                    }
                    catch (class_151 class_1518) {
                        throw RusherhackImpl53.a(class_1518);
                    }
                    ((BindSetting)c_E7F3002.field144).setValue(new MouseKey(n2));
                    n3 = 3 >> 1;
                    c_E7F3002.field42 = (3 >> 2) != 0;
                }
                catch (class_151 class_1519) {
                    throw RusherhackImpl53.a(class_1519);
                }
            }
            return n3 != 0;
        }
        c_E7F300 = c_E7F3002;
        return super.mouseClicked(d, d2, n2);
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        long l = j ^ 0x449666311B99L;
        RusherhackImpl53 c_E7F300 = object2;
        Object object2 = object;
        Object object3 = object = c_E7F300;
        ((PanelItemBase)object3).getPanel().getRenderer();
        ((PanelItemBase)object3).getPanel().getFontRenderer();
        super.render((RenderContext)object2, d, d2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        q = new Object[52];
        r = new String[52];
        RusherhackImpl53.j();
        long l = j ^ 0x410521B7E311L;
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
        byte[] byArray3 = cipher.doFinal("\b\u0094\u00b4:_\u00f2\u00b8\u00ec\u00dd\u00cd0\u0093G8\u0011>".getBytes("ISO-8859-1"));
        RusherhackImpl53.l = RusherhackImpl53.b(byArray3).intern();
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l2 = 7369715333976588010L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                m = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                break;
            }
            byArray5 = byArray5;
            byArray5[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

    private static int G(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (r[n3] != null) {
            return n3;
        }
        Object object = q[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 4;
            case 1 -> 34;
            case 2 -> 31;
            case 3 -> 29;
            case 4 -> 11;
            case 5 -> 62;
            case 6 -> 32;
            case 7 -> 48;
            case 8 -> 13;
            case 9 -> 39;
            case 10 -> 61;
            case 11 -> 7;
            case 12 -> 9;
            case 13 -> 25;
            case 14 -> 35;
            case 15 -> 41;
            case 16 -> 38;
            case 17 -> 47;
            case 18 -> 58;
            case 19 -> 49;
            case 20 -> 27;
            case 21 -> 22;
            case 22 -> 52;
            case 23 -> 5;
            case 24 -> 18;
            case 25 -> 28;
            case 26 -> 54;
            case 27 -> 43;
            case 28 -> 6;
            case 29 -> 19;
            case 30 -> 17;
            case 31 -> 45;
            case 32 -> 57;
            case 33 -> 60;
            case 34 -> 8;
            case 35 -> 0;
            case 36 -> 55;
            case 37 -> 24;
            case 38 -> 36;
            case 39 -> 63;
            case 40 -> 23;
            case 41 -> 53;
            case 42 -> 42;
            case 43 -> 15;
            case 44 -> 46;
            case 45 -> 30;
            case 46 -> 59;
            case 47 -> 14;
            case 48 -> 21;
            case 49 -> 16;
            case 50 -> 40;
            case 51 -> 1;
            case 52 -> 2;
            case 53 -> 44;
            case 54 -> 50;
            case 55 -> 56;
            case 56 -> 20;
            case 57 -> 10;
            case 58 -> 12;
            case 59 -> 3;
            case 60 -> 26;
            case 61 -> 51;
            case 62 -> 33;
            default -> 37;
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
        RusherhackImpl53.r[n3] = new String(cArray);
        return n3;
    }

    private static void j() {
        Object[] objectArray = q;
        q[0] = "cj\u0004XTj\u007fp\u0006\u0004N~osM\u0015Jviv\u0017XOr|tM\u0255";
        objectArray[1] = Boolean.TYPE;
        RusherhackImpl53.r[1] = "java/lang/Boolean";
        objectArray[2] = "j*\\CLxv0^\u001fVlf3\u0015\u000eRd`6OCW`u4\u0015\u03da";
        objectArray[3] = "\u0013XH!la\u0013X_}`n\t\u0013_c`{\u000eb\r:0";
        objectArray[4] = "{\u001ffq\tng\u0005d-\u0013zw\u0006/<\u0017rq\u0003uq\u0012vd\u0001/\u03d7";
        objectArray[5] = "hV\u0011j\u001dVcY\u0000%`Np^\tl";
        objectArray[6] = "[S$^[\fGI&\u0002A\u0018WJm\u0013F\u000bQ\u000f\"\u001e@\u0014UU*\u001fGWuO*\u001dH\r]N-";
        objectArray[7] = Double.TYPE;
        RusherhackImpl53.r[7] = "java/lang/Double";
        objectArray[8] = "\u0014@;/1<\bZ9s+(\u0018Yrb,;\u001e\u001c>h--Up5o'\u0004\u001a\\=f&;9S/d";
        objectArray[9] = "!\u0010w\u007f/1T0|p>~5>w{:$A";
        objectArray[10] = "\u0017V1\u001e]\u0013\u000bL3BG\u0007\u001bOxS@\u0014\u001d\n3FJ\b\f\n\u0013FJ\b\ff#C";
        objectArray[11] = "f'a^Cem(p\u0011\"kf#tK";
        objectArray[12] = Void.TYPE;
        RusherhackImpl53.r[12] = "java/lang/Void";
        objectArray[13] = "(,Bkvh46@7l|$5\u000b&ko\"pD+mp&*L*j3\u0002?V,jz";
        objectArray[14] = "J0t?\u001f_V*vc\u0005KF)=r\u0001C@,g?\u0432";
        objectArray[15] = "@_C_.m\\EA\u00034yLF\n\u00120qJCP_5u_A\n\u0570";
        objectArray[16] = "L'\u0002\u0002\b\u007fP=\u0000^\u0012k@>KO\u0015xF{\u0016I\u000e~J;\u0002\u0002)oW!\fB\u001d";
        objectArray[17] = "\u0003Pu!vE\u001fJw}lQ\u000fI<lhY\tLf!e@\u0005\fajpD\u0005Lu!FY\u0002FAjpD\u0005Lu";
        objectArray[18] = "] 6\rl$A:4Qv0Q9\u007f@r8W<%\rw<B>\u007f\u017e";
        objectArray[19] = "{R\u0006X\u0010'gH\u0004\u0004\n3wKO\u0015\u000e;qN\u0015X\u0003\"}\u000e\u0004\u0000\u0007<`SO\u0015\u000e;qN\u0015X\u000b<dU\u0015X'$qN\u0015;\r'gEE=\u0007+";
        objectArray[20] = Integer.TYPE;
        RusherhackImpl53.r[20] = "java/lang/Integer";
        objectArray[21] = "J\u000blCA\u0018V\u0011n\u001f[\fF\u0012%\u000e\\\u001f@Wn\u001bV\u0003QW\u007f\u0014C\b\u000b<}\b]\u0019f\u0018e\u000eV\u0001I\u0018i\u0001V";
        objectArray[22] = "w@lH{1kZn\u0014a%{Y%\u0005e-}\\\u007fHh4q\u001c~\u000f'4y\\n\n'\u0014y\\n\n@0}_I\u0007z!";
        objectArray[23] = "g\u0014\u0014_)\u0004{\u000e\u0016\u00033\u0010k\r]\u00127\u0018m\b\u0007_:\u0001aH\u0006\u0018u\u0001i\b\u0016\u001du!i\b\u0016\u001d\u0019\u0010{\u0003";
        objectArray[24] = "|O~m\t^`U|1\u0013JpV7 \u0017BvSmm\u001a[z\u0013k&\u0015OvO7%\u0014Eg\u0013P\u0005\u0014Ego|-\u001fNaXk";
        objectArray[25] = "iG\u0013:\u0019\u0019u]\u0011f\u0003\re^Zw\u0007\u0005c[\u0000:\n\u001co\u001b\u0006q\u0005\bcGZ]9\thQ\u0011f\u000e\u001e4q";
        objectArray[26] = "\u0017\u0004\u000fS-2\u000b\u001e\r\u000f7&\u001b\u001dF\u001e05\u001dX\n\u00141#V\u001d\r\u0004q\t\r\u001a\u00046:>";
        objectArray[27] = "\u001aUl),\t\u0015V1S\u0451g\u000eO+\")[\u0018\u00179S";
        objectArray[28] = "=$u\"4P|uz$JB\u0004~*\u007f!@i='`!+>%)v!F}(6vJ";
        objectArray[29] = "&T\"\t@\u0018q\f%\f,\f'N\u0007ZP\u0002-TN]S\u001dv[7QU\u001ft2";
        objectArray[30] = "W\n_X\u000f\f\u000fJ\u0013\u0000b\u001a\u0015\\\u0015\u000f\u0018\u0000\u0002[n[\u0018^\u001aM\u0004_\u000f\u0001V6^\u0019\u001b\f\u0005[\u0001X\u001f\u000eh";
        objectArray[31] = "Pky%VK\u0012'90+\u000bj 0g\u0013\u0011V ?f@sQkxgIOQdy4+";
        objectArray[32] = "ruw'HWp'dx5\u034e\u001ep5uJ\t{-2nP1#qba\rT~vy{5N\u007f0xz\tX'\"\t";
        objectArray[33] = "VW0u#\u000f\u0017\u0006?s]\u0099oHo7,\u0010S^7%";
        objectArray[34] = "\u00007\u007f\u000fy\tWox\n\u0015\u001d\u0001-YJi\u000e\u000b7\u0013[j\fP8jWl\u000eRQ";
        objectArray[35] = "W+oA\tqZ<,\u0000h;jmm\u0005PuVmb\u0004\u0003\u0017Q&%\u0005\n+Q)$Vh";
        objectArray[36] = "\u0012lw{w\rF0(nO\u0019\u0014.\u0002j4\u000e\u001d;?U&\u0012\u0004?N0?NA0r00O\u0012R";
        objectArray[37] = "\u0002\"\rzWXQt\u000b\u007f1Z\u0001f'tWJ\u0001~\bp]!\u0013{\u0011lU\u001d\u0005#\u0003\u001d\u0001\\\u0015w\u0001p^\u001d\u0011ul";
        objectArray[38] = "\u0012@8\u000b&u\u001dCeq\u017f\u001b\u0006Z\u007f\u0000#'\u0010\u0002mq";
        objectArray[39] = "Pa\u001e\";\u0014_ \u0019*F\u0520a#I~z\u000b\f{\t2\"";
        objectArray[40] = "\u0001)?^A_\t:#\u000e3\u01a7h!a\u0001XR\u00179<\u000f]";
        objectArray[41] = "\u0005\u001d\u0002W>/DB\u000e\u0007G%]\u0017\u0001f{>KO\t\u0014:aG\u001fp";
        objectArray[42] = "\u00180L&={\u00176\u000f1V\u007f\u001b-i70}\u0012Q^24iH3\u000e0g!v";
        objectArray[43] = "3\u000f<&Fj+R2#;n4C\u0001$_h4?`7\u0004g\"Ud [+Y\u000f\"4Vx4Pc0T\u0015";
        objectArray[44] = "\u001d\u0001v\u001br\u000b\\^zK\u000b\u0016L\u001e\u0004\u00177\u0012^ZaJ0\tDb";
        objectArray[45] = "\u0005\u0000{?\u001bOQ\u000ffm\u007f5u*KN%q\u0005\u0000{?\u001bOQ\u000ffm";
        objectArray[46] = "\u0010b~\u0000IuQ=rP0|A}HVW\u007f,~mLAc\u0010h5^0;Os=HBz\u0010\u007fm1";
        objectArray[47] = "q\u0012\u0014\u0005]00C\u001b\u0003#\u0161HNIH\u00122:\u000f\u0016DB";
        objectArray[48] = ".S\f\u0012e\u000e~Q_Z[\u0003,C \f=\u0010\u001bR\b\u00076\u0016,En\u0004$\t8\u0005\u0004\u0001$\u0017;?";
        objectArray[49] = "L*>\u0007\"/\u001c(mO\u001c\"N:\u0006\u0013z!N<1\u0004\u001c-F a\u0002-/\\$a~";
        objectArray[50] = "q$\u0004-\u0003\u0011q+\u0005~aC-.Y|\u001d-q$\u0004-\u0003\u0011q+\u0005~a\u0013z*G-\u0001O3+Y\u0015Z]rl^)ZRs?<";
        Object[] objectArray2 = objectArray;
        objectArray[51] = "V\u007f<\u001bv#Gz3J\nSqK\u00022LYz\u0010?\u0014hrK!.\u0011g#";
    }

    private static Class H(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl53.G(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl53.q[n] = clazz = Class.forName(r[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field q(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field r(Class clazz, String string, Class clazz2) {
        Field field = RusherhackImpl53.q(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl53.r(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field I(long l, long l2) {
        int n = RusherhackImpl53.G(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = r[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl53.H(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl53.H(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl53.q(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl53.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl53.r(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl53.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl53.H(787716112398090L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method q(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method r(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RusherhackImpl53.q(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl53.r(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method J(long l, long l2) {
        int n = RusherhackImpl53.G(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = r[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl53.H(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl53.H(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl53.q(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl53.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl53.H(787716112398090L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl53.r(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl53.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl53.H(787716112398090L, 0L);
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

    private static MethodHandle i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'J' || c == 'd' || c == '\u00ea' || c == '\u00e4') {
                field = RusherhackImpl53.I(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'J' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl53.J(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RusherhackImpl53.i(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl53" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl53.class, "i", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T i(Object... args) { return null; }
}

