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
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.ClickableImpl;
import org.rusherhack.client.impl.RusherhackImpl18;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$30
extends ClickableImpl {
    private double string59;
    private final float string130;
    private double string86;
    private boolean field310;
    private static final long a = RusherhackImpl47.a(-1862322769568873205L, -8595693960333647845L, MethodHandles.lookup().lookupClass()).a(163262152737953L);
    private static final Object[] c = new Object[58];
    private static final String[] e = new String[58];

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = a ^ 0x25EA1042F361L;
        int n2 = n;
        Rusherhack$30 c_34347D = this;
        c_34347D.field310 = 4 ^ 5;
        super.mouseClicked(d, d2, n2);
        return (4 ^ 5) != 0;
    }

    @Override
    public double invoke33() {
        long l = a ^ 0x56D130915851L;
        return this.string130;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = a ^ 0x2D97AAC41B15L;
        int n2 = n;
        Rusherhack$30 c_34347D = this;
        c_34347D.field310 = 2 & 5;
    }

    @Override
    public void render(RenderContext object, double object2, double object3) {
        block22: {
            boolean bl;
            long l;
            block24: {
                block23: {
                    CallSite callSite;
                    Rusherhack$30 c_34347D;
                    CallSite callSite2;
                    block25: {
                        Rusherhack$30 c_34347D2;
                        CallSite callSite4;
                        block21: {
                            CallSite callSite3;
                            block19: {
                                block20: {
                                    l = a ^ 0x1C8EA6D08353L;
                                    callSite2 = Rusherhack$30.a("\u00d4", (long)-6244568056477991736L, (long)l);
                                    Rusherhack$30 c_34347D3 = c_34347D = callSite4;
                                    object = Rusherhack$30.a("$", (Object)c_34347D3, (long)-6243712421678820090L, (long)l);
                                    callSite4 = Rusherhack$30.a("K", (Object)Rusherhack$30.a("K", (Object)c_34347D3, (long)-6245254918439724249L, (long)l), (long)-6243254843775878407L, (long)l);
                                    callSite = Rusherhack$30.a("K", (Object)Rusherhack$30.a("K", (Object)Rusherhack$30.a("K", (Object)c_34347D3, (long)-6245254918439724249L, (long)l), (long)-6245319562536260954L, (long)l), (long)-6241990999399038982L, (long)l);
                                    try {
                                        try {
                                            try {
                                                try {
                                                    callSite3 = Rusherhack$30.a("K", (Object)c_34347D3, (long)-6245119043636924018L, (long)l);
                                                    if (callSite2 != false) break block19;
                                                    if (callSite3 == false) break block20;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw Rusherhack$30.a("\u00d4", (Object)class_1512, (long)-6242762448188987819L, (long)l);
                                                }
                                                callSite3 = Rusherhack$30.a("$", (Object)callSite4, (long)-6244929831665601167L, (long)l);
                                                if (callSite2 != false) break block19;
                                            }
                                            catch (class_151 class_1513) {
                                                throw Rusherhack$30.a("\u00d4", (Object)class_1513, (long)-6242762448188987819L, (long)l);
                                            }
                                            if (callSite3 != false) {
                                            }
                                            break block20;
                                        }
                                        catch (class_151 class_1514) {
                                            throw Rusherhack$30.a("\u00d4", (Object)class_1514, (long)-6242762448188987819L, (long)l);
                                        }
                                        Rusherhack$30.a("A", (Object)c_34347D, (3 ^ 3) != 0, (long)-6245119043636924018L, (long)l);
                                    }
                                    catch (class_151 class_1515) {
                                        throw Rusherhack$30.a("\u00d4", (Object)class_1515, (long)-6242762448188987819L, (long)l);
                                    }
                                }
                                try {
                                    c_34347D2 = c_34347D;
                                    if (callSite2 != false) break block21;
                                    callSite3 = Rusherhack$30.a("K", (Object)c_34347D2, (long)-6245119043636924018L, (long)l);
                                }
                                catch (class_151 class_1516) {
                                    throw Rusherhack$30.a("\u00d4", (Object)class_1516, (long)-6242762448188987819L, (long)l);
                                }
                            }
                            if (callSite3 == false) break block25;
                            c_34347D2 = c_34347D;
                        }
                        CallSite callSite5 = Rusherhack$30.a("$", (Object)Rusherhack$30.a("K", (Object)c_34347D2, (long)-6245254918439724249L, (long)l), (long)-6243961332625600737L, (long)l);
                        Rusherhack$30 c_34347D4 = c_34347D;
                        reference var13_10 = Rusherhack$30.a("$", (Object)Rusherhack$30.a("K", (Object)c_34347D2, (long)-6245254918439724249L, (long)l), (long)-6244787610457318797L, (long)l) + Rusherhack$30.a("K", (Object)c_34347D4, (long)-6242288871882938900L, (long)l);
                        object2 = Rusherhack$30.a("\u00d4", (double)(object2 - callSite5), (double)0.0, (double)((double)Rusherhack$30.a("K", (Object)c_34347D, (long)-6242133856271800341L, (long)l)), (long)-6244861321800644182L, (long)l);
                        object3 = Rusherhack$30.a("\u00d4", (double)(object3 - var13_10), (double)0.0, (double)((double)Rusherhack$30.a("K", (Object)c_34347D, (long)-6242133856271800341L, (long)l)), (long)-6244861321800644182L, (long)l);
                        Rusherhack$30.a("A", (Object)c_34347D4, (double)object2, (long)-6242500567870010581L, (long)l);
                        Rusherhack$30.a("A", (Object)c_34347D2, (double)object3, (long)-6242242938797204712L, (long)l);
                        CallSite callSite6 = callSite4;
                        CallSite callSite7 = callSite4;
                        Rusherhack$30.a("$", (Object)callSite7, (Object)Rusherhack$30.a("\u00d4", (Object)new Color((int)Rusherhack$30.a("$", (Object)Rusherhack$30.a("K", (Object)Rusherhack$30.a("K", (Object)c_34347D, (long)-6245254918439724249L, (long)l), (long)-6245319562536260954L, (long)l), (double)object2, (double)object3, (long)-6243419403235765554L, (long)l)), (int)Rusherhack$30.a("$", (Object)callSite7, (long)-6245048009840555433L, (long)l), (long)-6242081509692806827L, (long)l), (long)-6243503586113221964L, (long)l);
                    }
                    Object object4 = object;
                    Rusherhack$30.a("$", (Object)object, (double)0.0, (double)Rusherhack$30.a("K", (Object)c_34347D, (long)-6242288871882938900L, (long)l), (double)((double)Rusherhack$30.a("K", (Object)c_34347D, (long)-6242133856271800341L, (long)l)), (double)((double)Rusherhack$30.a("K", (Object)c_34347D, (long)-6242133856271800341L, (long)l)), (int)Rusherhack$30.a("\u00d4", (float)callSite, (float)1.0f, (float)1.0f, (long)-6244603192021241870L, (long)l), (long)-6244109172136568473L, (long)l);
                    Rusherhack$30.a("$", (Object)object4, (double)0.0, (double)Rusherhack$30.a("K", (Object)c_34347D, (long)-6242288871882938900L, (long)l), (double)((double)Rusherhack$30.a("K", (Object)c_34347D, (long)-6242133856271800341L, (long)l)), (double)0.0, (double)((double)Rusherhack$30.a("K", (Object)c_34347D, (long)-6242133856271800341L, (long)l)), (double)((double)Rusherhack$30.a("K", (Object)c_34347D, (long)-6242133856271800341L, (long)l)), (int)Rusherhack$30.a("$", (Object)Rusherhack$30.a("\u00e9", (long)-6243904965991851963L, (long)l), (long)-6243750033888160242L, (long)l), (int)Rusherhack$30.a("\u00d4", (int)Rusherhack$30.a("$", (Object)Rusherhack$30.a("\u00e9", (long)-6243904965991851963L, (long)l), (long)-6243750033888160242L, (long)l), (int)(5 >> 3), (long)-6243140250927272651L, (long)l), (long)-6243561532485448488L, (long)l);
                    Rusherhack$30.a("$", (Object)object4, (double)0.0, (double)Rusherhack$30.a("K", (Object)c_34347D, (long)-6242288871882938900L, (long)l), (double)0.0, (double)(Rusherhack$30.a("K", (Object)c_34347D, (long)-6242288871882938900L, (long)l) + (double)Rusherhack$30.a("K", (Object)c_34347D, (long)-6242133856271800341L, (long)l)), (double)((double)Rusherhack$30.a("K", (Object)c_34347D, (long)-6242133856271800341L, (long)l)), (double)((double)Rusherhack$30.a("K", (Object)c_34347D, (long)-6242133856271800341L, (long)l)), (int)Rusherhack$30.a("\u00d4", (int)Rusherhack$30.a("$", (Object)Rusherhack$30.a("\u00e9", (long)-6243904965991851963L, (long)l), (long)-6243750033888160242L, (long)l), (int)(2 & 5), (long)-6243140250927272651L, (long)l), (int)Rusherhack$30.a("$", (Object)Rusherhack$30.a("\u00e9", (long)-6244070775063760969L, (long)l), (long)-6243750033888160242L, (long)l), (long)-6243561532485448488L, (long)l);
                    CallSite callSite8 = Rusherhack$30.a("$", (Object)c_34347D, (long)-6242371253550694887L, (long)l);
                    try {
                        try {
                            Rusherhack$30.a("$", (Object)object, (double)callSite8[2 & 5], (double)(Rusherhack$30.a("K", (Object)c_34347D, (long)-6242288871882938900L, (long)l) + callSite8[4 ^ 5]), (double)1.5, (float)0.5f, (int)-1, (long)-6243360444358937679L, (long)l);
                            if (Rusherhack$30.a("\u00d4", (long)-6243838916010169384L, (long)l) != false) break block22;
                            if (callSite2 == false) break block23;
                        }
                        catch (class_151 class_1517) {
                            throw Rusherhack$30.a("\u00d4", (Object)class_1517, (long)-6242762448188987819L, (long)l);
                        }
                        bl = false;
                        break block24;
                    }
                    catch (class_151 class_1518) {
                        throw Rusherhack$30.a("\u00d4", (Object)class_1518, (long)-6242762448188987819L, (long)l);
                    }
                }
                bl = true;
            }
            Rusherhack$30.a("\u00d4", (boolean)bl, (long)-6243659079889197462L, (long)l);
        }
    }

    public double[] invoke22() {
        int n;
        Rusherhack$30 c_34347D;
        block3: {
            block4: {
                Object object;
                long l = a ^ 0x18B3AEC061EDL;
                boolean bl = ClickableImpl.invoke88();
                c_34347D = object;
                object = c_34347D.invoke32.field228;
                try {
                    n = ((ColorSetting)object).isRainbow();
                    if (!bl) break block3;
                    if (n != 0) {
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw Rusherhack$30.a(class_1512);
                }
                object = Rusherhack$30.a("\u00d4", (int)((ColorSetting)object).getRed(), (int)((ColorSetting)object).getGreen(), (int)((ColorSetting)object).getBlue(), null, (long)5469110035558209394L, (long)l);
                double[] dArray = new double[2];
                dArray[5 >> 3] = c_34347D.string130 * object[4 ^ 5];
                dArray[3 >> 1] = c_34347D.string130 * (1.0f - object[2]);
                return dArray;
            }
            n = 2;
        }
        double[] dArray = new double[n];
        dArray[3 >> 2] = c_34347D.string86;
        dArray[3 & 5] = c_34347D.string59;
        return dArray;
    }

    public Rusherhack$30(RusherhackImpl18 c_5A063F, int n, RusherhackImpl18 iClickable) {
        super(c_5A063F, n, (RusherhackImpl18)iClickable);
        long l = a ^ 0x37BC0D62E377L;
        Rusherhack$30 c_34347D = iClickable2;
        IClickable iClickable2 = iClickable;
        IClickable iClickable3 = iClickable = c_34347D;
        ((Rusherhack$30)iClickable3).field310 = 3 ^ 3;
        ((Rusherhack$30)iClickable3).string59 = 0.0;
        ((Rusherhack$30)iClickable).string130 = (float)(((ClickableImpl)iClickable).invoke32.getWidth() - 2.0);
    }

    static {
        Rusherhack$30.b();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 7;
            case 1 -> 18;
            case 2 -> 58;
            case 3 -> 34;
            case 4 -> 50;
            case 5 -> 24;
            case 6 -> 26;
            case 7 -> 11;
            case 8 -> 13;
            case 9 -> 54;
            case 10 -> 4;
            case 11 -> 12;
            case 12 -> 0;
            case 13 -> 31;
            case 14 -> 44;
            case 15 -> 30;
            case 16 -> 38;
            case 17 -> 62;
            case 18 -> 60;
            case 19 -> 57;
            case 20 -> 5;
            case 21 -> 9;
            case 22 -> 16;
            case 23 -> 6;
            case 24 -> 51;
            case 25 -> 61;
            case 26 -> 63;
            case 27 -> 14;
            case 28 -> 20;
            case 29 -> 39;
            case 30 -> 32;
            case 31 -> 29;
            case 32 -> 21;
            case 33 -> 17;
            case 34 -> 35;
            case 35 -> 56;
            case 36 -> 49;
            case 37 -> 42;
            case 38 -> 19;
            case 39 -> 55;
            case 40 -> 45;
            case 41 -> 25;
            case 42 -> 52;
            case 43 -> 28;
            case 44 -> 53;
            case 45 -> 47;
            case 46 -> 48;
            case 47 -> 59;
            case 48 -> 41;
            case 49 -> 23;
            case 50 -> 33;
            case 51 -> 2;
            case 52 -> 40;
            case 53 -> 27;
            case 54 -> 22;
            case 55 -> 36;
            case 56 -> 15;
            case 57 -> 8;
            case 58 -> 37;
            case 59 -> 1;
            case 60 -> 43;
            case 61 -> 46;
            case 62 -> 3;
            default -> 10;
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
        Rusherhack$30.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = c;
        c[0] = "\rS\u0000u5L\u0011I\u0002)/X\u0001JI8+P\u0007O\u0013u.T\u0012MI\u0106";
        objectArray[1] = Double.TYPE;
        Rusherhack$30.e[1] = "java/lang/Double";
        objectArray[2] = "\u0015=O9MQ\t'MeWE\u0019$\u0006tSM\u001f!\\9VI\n#\u0006\u013f";
        objectArray[3] = Boolean.TYPE;
        Rusherhack$30.e[3] = "java/lang/Boolean";
        objectArray[4] = ",u3%)p1`k\u0007h})f";
        objectArray[5] = Float.TYPE;
        Rusherhack$30.e[5] = "java/lang/Float";
        objectArray[6] = Integer.TYPE;
        Rusherhack$30.e[6] = "java/lang/Integer";
        objectArray[7] = "\u0014f\u0004D8h\b|\u0006\u0018\"|\u0018\u007fM\t&t\u001ez\u0017D+m\u0012:\u0010\u000f>i\u0012z\u0004D\tr\u0017{\u00119/i\u000f}\r\r";
        objectArray[8] = "\b\u0002HI\u0002W\u0014\u0018J\u0015\u0018C\u0004\u001b\u0001\u0004\u001fP\u0002^Z\u0013\u0019N\u0014^b\u0006\u0004J2\u0004F\u000b\u0003";
        objectArray[9] = "lGamK6p]c1Q\"`^( U*f[rmP.sY(\u050a";
        objectArray[10] = "q\u0014d(d\u0018m\u000eft~\f}\r-ez\u0004{\bw(\u007f\u0000n\n-\u014f";
        objectArray[11] = "H%G\u0004R\u001cT?EXH\bD<\u000eIL\u0000B9T\u0004I\u0004W;\u000e\u0532";
        objectArray[12] = "\u0006\u0005+0|\u0015\u001a\u001f)lf\u0001\n\u001cb}b\t\f\u001980o\u0010\u0000Y>{`\u0004\f\u0005bW\\\u0005\u0007\u0013)lk\u0012[3";
        objectArray[13] = Void.TYPE;
        Rusherhack$30.e[13] = "java/lang/Void";
        objectArray[14] = ">D-l\u0003\u0004\"^/0\u0019\u00102]d!\u001e\u00034\u0018?6\u0018\u001d\"\u0018\t-\u001d\u001e#c>+\u001d\u0002";
        objectArray[15] = "\u001c\u007f2an[\u0000e0=tO\u0010f{,s\\\u0016#&*hZ\u001ac2aOK\u0007y<!{";
        objectArray[16] = "\u0003\u0014\r\u001d\u001e\u0017\b\u001b\u001cR\u007f\u0019\u0003\u0010\u0018\b";
        objectArray[17] = "cz";
        objectArray[18] = "a\u0000m M\u001da\u0000z|A\u0012{KzbA\u0007|:(;\u0011";
        objectArray[19] = "p&";
        objectArray[20] = "W\u0002";
        objectArray[21] = "~6\bqHH#&\u001aH\u00c3qv6\u0000.R\t#e\u000777";
        objectArray[22] = "m'?\"8\u000f4hk/\u0007\u016aTck9a\u0016jd/8;w";
        objectArray[23] = "Di\u0002\u00102tC \u001bW\u0003W$\u001b\u0006\tYX5QA\u0016~&Gk\u0011Qj)\u007fj\u0002\u00132/E:E\u0007=\u0017D)\u0007_;-\u0014n\u0013P\u0003+\u001dk\u001e\u000brmAk\u0004n";
        objectArray[24] = "Gup]=y\b{/\t\u0003|\u0017`^\b~~z vVgv\u000bf*V}\u0013";
        objectArray[25] = "N~K1\u0000\u0016\u0001p\u0014e>\u0013\u001ekfdF\u001c\u001a\u0017\u0013b\u0004\u0018\u0016fU>\u0004\u0002s";
        objectArray[26] = ">5\u0017\\`39tD\u000b\u0004'g,\u001d\u001d\u0004uj'\u001e\u0000| 9 \u0007e=%a#\u001d\u001dhvf:x\\m.e \u0000\t>)|EA\ff*f=\u0014_a3\u0003";
        objectArray[27] = "Y\bjf<\u0016\u0016\u000652\u0002\u001d\u001f;g6d\u0016\u0003\u001e\u000em<\r\u0002\u00000jx\fXa";
        objectArray[28] = "G_\u001a'n\u0019\u001e\u0010N*Q\u01cb~\u001f\u0012,(\u0013\u001eHH01";
        objectArray[29] = "U/kCx\u0018\u0002uwZ\n\u0156kr;Vz\bR2p\u0004q";
        objectArray[30] = ">\u0014\u001dvd\"mV\u001b~\u0016\u02d9\u0001T@mp#?S\u0004l*";
        objectArray[31] = "\u0019aI\u0007+e@.\u001d\n\u0014\u0402 %\u001d\u001cr|\u001e\"Y\u001d(\u001d";
        objectArray[32] = "K]\u0005\n!\t\u0004SZ^\u001f\f\u001bH.Ar\u000e\u00104]Y%\u0007\u0013E\u001b\u0005%\u001dv";
        objectArray[33] = "&\u0000b P>u]}.-6l\u000f{\u0007L }\u0002i\u000bP&r\u0007b!-c\u007f\u0004b)U6,\u0003{L\u00143t\u0000a4A`s\u0019\u0004uD8p\u0003| \u0017?if?4Pk.\\osDd\u0016ZfvI?g\u001c:vSZ'\u0004f#\\e.\b\u007f>-";
        objectArray[34] = "\\\u0000X2=]VKP+_A\u0017\u0013O9'T\u0017\u0017O).=Q\u0018\u0013&:L\u0017D\u0013<_\u0001\u000f@M'.GS@WBc_W\u001eL3%\u0003W\u0004)";
        objectArray[35] = "\u001aFv-^OM\u001cj4,\u0229$\u0019~0\u001d\u0011NVpoI";
        objectArray[36] = "ckA-l506^#\u0011=)dX\u000ek8?lJ'm\u000b>f[(w>7`'xx35h_-+4,\r\u001e(s76uK{t.S4N#w4+a\u001d$nQjdE't)?7B>\u0011h:oA$i=ihXA(81kB9}k6r'}sk7hV;/k-\r\u001b#+56|]\u007f+/S<E#~ l5I:cQ";
        objectArray[37] = "b\u00011@h\n;NeMW\u0276[Ee[1\u0013eB!Zkrj\u001d9E&Mc\u0011 XW";
        objectArray[38] = "\u0016\u007f7p>]V4e{N\u04d3)w2b(\u0001Q\"ae1d\u0010'9f+\u001cEt>\u007fNXKt?e?\u001e\u0017t%\u0000";
        objectArray[39] = "=\u0019\u0011\u0004H60\u001d\u0010_7,9\u00066WS*9z\u0002]\u000f%j\bP\u0005\rhTK\n\\X&kB\u0006EEW";
        objectArray[40] = "\r\u001a,D\u001a\u001a\u0000\u001e-\u001fe\u03a0dCk\u000f\u0003\u001aZD/\u000eY{";
        objectArray[41] = "y%\u0014l\u001f1~l\r+.\r\u0002\\0_.ize\u0012#Mn3|U";
        objectArray[42] = ">L6\\R2g\u0003bQm%jN\u0006[\u000b&jH1LmzaT0K\t)<K>6";
        objectArray[43] = "W9aJ^-Ppx\ro!\u0001}C{%NPc#P\n?\u0016?#Jo";
        objectArray[44] = "\u0015Fz6K~F\u001be86v_Ic\u0000[qYIz5Rw%\u0019u8P\u007f]L&?I\u001a\u001cI~<SbI\u001ay%6#LBz?Nv\u001fEcZ\u000fsGFy\"Z @_\u001cfT AEm \b [ -8TuT\u001f$4Mh%";
        objectArray[45] = "n+,\f\rqib5K<H\u001aY(\u0015|I\u001f\u0013h\u0010\u0006v0b.L\u0006lU/6HXw$ijHB\u0012iqn\u0016Yc/-n\f<\u007f9j9LA-nv:rQ~,~j\u000f\u0003)0}T";
        objectArray[46] = "YcKNL\n\u0004sYw\u01953QcC\u0011VK\u00040D\b3";
        objectArray[47] = "bKj-G>e\u0002sjv\u0017\u001d:Y\u0010vfa\u000blb\u0015a(\u0012+";
        objectArray[48] = "\u001dkHAqNN)NI\u0003\u04e4\"*SV2\u0016\u0018z\u0014B=";
        objectArray[49] = "U&rZKp\u0006dtR9\u022fjexR_u\u00120+UF";
        objectArray[50] = "ZXn>d)\u001a\u0013<5\u0014\u0134eRz3%(_\u0002='*";
        objectArray[51] = "\u00193zi26\u0013xrpP*R mb(?R$mr!V\u0013qsga5\u00148j PjJso|!,\u0016su\u0019knP7:zl'Ip\u000b";
        objectArray[52] = "\u00188qSaEE(cjq\u0011U\u000ez\u0006b\u001c)hr\bx\u0019Q=!\u000fa|";
        objectArray[53] = "Q\u0005;;A\u0007\u0002G=33\u03a1nF13U\u0002\u0016\u0013b4L";
        objectArray[54] = "\u00025~*Xe[z*'g\u0181;r}\"\u0001xC'.%\u0018";
        objectArray[55] = " K\u0019XpNs\t\u001fP\u0002\u0170\u001f[\u0004\u000byM/\u0001\u0004\fk.";
        objectArray[56] = "A\"] \b2\u0012`[(z;~3Ct\u0007kD*L:\u0016R\u0015%\u00007Ch\f*N&z";
        Object[] objectArray2 = objectArray;
        objectArray[57] = "wXuwC%8V*#} 'MK+\u0011OvS+\"\u0018>0\u000f+8}";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$30.e(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$30.c[n] = clazz = Class.forName(e[n]);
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
        Field field = Rusherhack$30.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$30.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$30.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$30.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$30.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$30.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$30.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$30.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$30.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$30.f(1173658330471039L, 0L);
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
        Method method = Rusherhack$30.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$30.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$30.e(l, l2);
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
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$30.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$30.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$30.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$30.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$30.f(1173658330471039L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$30.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$30.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$30.f(1173658330471039L, 0L);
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
            if (c == 'K' || c == 'A' || c == '\u00e9' || c == 'j') {
                field = Rusherhack$30.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'K' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'A' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$30.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '$' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$30.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$30" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$30.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

