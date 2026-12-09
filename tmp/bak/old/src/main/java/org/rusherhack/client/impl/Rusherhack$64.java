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
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.RusherhackImpl12;
import org.rusherhack.client.impl.RusherhackImpl24;
import org.rusherhack.client.impl.ElementBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$64
extends ElementBaseImpl {
    private final Window field427;
    public final /* synthetic */ RusherhackImpl12 field154;
    private static final long a = RusherhackImpl47.a(7775359382555374272L, -4747324416632833926L, MethodHandles.lookup().lookupClass()).a(20548113741533L);
    private static final long c;
    private static final Object[] e;
    private static final String[] f;

    @Override
    public boolean field393() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x510338DBC48CL;
                int[] nArray = RusherhackImpl24.l();
                try {
                    try {
                        bl = this.field427.isHidden();
                        if (nArray == null) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$64.a(class_1512);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$64.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public void field463() {
        boolean bl;
        Window window;
        block4: {
            block5: {
                long l = a ^ 0x102E72AE521BL;
                int[] nArray = RusherhackImpl24.l();
                try {
                    try {
                        Rusherhack$64 c_5AFF98 = this;
                        window = c_5AFF98.field427;
                        bl = c_5AFF98.field427.isHidden();
                        if (nArray == null) break block4;
                        if (bl) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$64.a(class_1512);
                    }
                    bl = 3 >> 1;
                    break block4;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$64.a(class_1513);
                }
            }
            bl = false;
        }
        window.setHidden(bl);
        RusherHackAPI.schedule(() -> {
            long l = a ^ 0x1E8EC708E705L;
            RusherhackImpl49.field381.invoke15().moveToTop(this.field427);
        });
    }

    public Rusherhack$64(RusherhackImpl12 c_426697, RusherhackImpl12 c_4266972, Window elementBase) {
        super(c_4266972);
        Rusherhack$64 c_5AFF98 = elementBase2;
        ElementBase elementBase2 = elementBase;
        elementBase = c_5AFF98;
        ((Rusherhack$64)elementBase).field154 = c_426697;
        ((Rusherhack$64)elementBase).field427 = elementBase2;
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        block8: {
            boolean bl;
            long l;
            block10: {
                block9: {
                    Object object2;
                    CallSite callSite;
                    CallSite callSite2;
                    CallSite callSite3;
                    CallSite callSite4;
                    CallSite callSite5;
                    Object object3;
                    CallSite callSite6;
                    block7: {
                        reference var19_13;
                        reference var17_12;
                        CallSite callSite7;
                        block6: {
                            l = a ^ 0x7069F629CBC7L;
                            callSite6 = Rusherhack$64.a("q", (long)-6250331424248067675L, (long)l);
                            Rusherhack$64 c_5AFF98 = object3;
                            object3 = object;
                            Object object4 = object = c_5AFF98;
                            callSite7 = Rusherhack$64.a("x", (Object)object4, (long)-6243439293854819028L, (long)l);
                            callSite5 = Rusherhack$64.a("x", (Object)object4, (long)-6243212525614243264L, (long)l);
                            object3 = Rusherhack$64.a("x", (Object)object3, (long)-6242816595463930930L, (long)l);
                            callSite4 = Rusherhack$64.a("x", (Object)object4, (long)-6250114870410756609L, (long)l);
                            callSite3 = Rusherhack$64.a("x", (Object)object4, (long)-6242951210917672243L, (long)l);
                            Rusherhack$64.a("x", (Object)object4, (long)-6243516483735582462L, (long)l);
                            callSite2 = Rusherhack$64.a("x", (Object)object4, (long)-6243594068754903147L, (long)l);
                            callSite = Rusherhack$64.a("x", (Object)Rusherhack$64.a("\u00ce", (Object)object4, (long)-6243993294836776779L, (long)l), (long)-6242032564262816513L, (long)l);
                            var17_12 = callSite4 + (double)Rusherhack$64.a("q", (Object)Rusherhack$64.a("\u00ce", (Object)object, (long)-6243993294836776779L, (long)l), (long)-6243946043474542879L, (long)l);
                            var19_13 = callSite3 + (double)Rusherhack$64.a("q", (Object)Rusherhack$64.a("\u00ce", (Object)object, (long)-6243993294836776779L, (long)l), (long)-6242208220651829375L, (long)l);
                            try {
                                CallSite callSite8 = callSite;
                                if (Rusherhack$64.a("x", (Object)Rusherhack$64.a("\u00ce", (Object)object4, (long)-6242440008120174219L, (long)l), (double)var17_12, (double)var19_13, (double)callSite8, (double)callSite8, (long)-6242329521045528170L, (long)l) == false) break block6;
                                object2 = object3;
                                break block7;
                            }
                            catch (class_151 class_1512) {
                                throw Rusherhack$64.a("q", (Object)class_1512, (long)-6243025575266990436L, (long)l);
                            }
                        }
                        CallSite callSite9 = callSite7;
                        CallSite callSite10 = callSite;
                        Rusherhack$64.a("x", (Object)callSite9, (double)var17_12, (double)var19_13, (double)callSite10, (double)callSite10, (int)Rusherhack$64.a("q", (int)Rusherhack$64.a("x", (Object)Rusherhack$64.a("x", (Object)Rusherhack$64.a("x", (Object)Rusherhack$64.a("x", (Object)Rusherhack$64.a("a", (long)-6249981982578059968L, (long)l), (long)-6243644043318665645L, (long)l), (long)-6243089390198683722L, (long)l), (long)-6242531350978873174L, (long)l), (long)-6242386334011770389L, (long)l), (float)0.5f, (long)-6243316312218678426L, (long)l), (long)-6242733326106641436L, (long)l);
                        CallSite callSite11 = callSite;
                        Rusherhack$64.a("x", (Object)callSite9, (Object)Rusherhack$64.a("a", (long)-6242597450037572625L, (long)l), (double)var17_12, (double)var19_13, (double)callSite11, (double)callSite11, (long)-6250179025269406630L, (long)l);
                        object2 = object3;
                    }
                    try {
                        try {
                            Rusherhack$64.a("x", (Object)object2, (long)-6249877345473692952L, (long)l);
                            Rusherhack$64.a("x", (Object)object3, (float)((float)(callSite4 + callSite + 5.0)), (float)((float)(callSite3 + (callSite2 - Rusherhack$64.a("x", (Object)callSite5, (long)-6250384289306614677L, (long)l) * 0.8) / 2.0)), (long)-6250072976672065548L, (long)l);
                            Rusherhack$64.a("x", (Object)object3, (float)0.8f, (float)0.8f, (long)-6242870056806037805L, (long)l);
                            Rusherhack$64.a("x", (Object)callSite5, (Object)Rusherhack$64.a("x", (Object)Rusherhack$64.a("\u00ce", (Object)object, (long)-6242440008120174219L, (long)l), (long)-6244177735030725588L, (long)l), (double)0.0, (double)0.0, (int)-1, (long)-6244146396216159068L, (long)l);
                            Rusherhack$64.a("x", (Object)object3, (long)-6243361772162095166L, (long)l);
                            if (callSite6 != null) break block8;
                            if (Rusherhack$64.a("q", (long)-6244060693089634934L, (long)l) == false) break block9;
                        }
                        catch (class_151 class_1513) {
                            throw Rusherhack$64.a("q", (Object)class_1513, (long)-6243025575266990436L, (long)l);
                        }
                        bl = false;
                        break block10;
                    }
                    catch (class_151 class_1514) {
                        throw Rusherhack$64.a("q", (Object)class_1514, (long)-6243025575266990436L, (long)l);
                    }
                }
                bl = true;
            }
            Rusherhack$64.a("q", (boolean)bl, (long)-6243782804519586345L, (long)l);
        }
    }

    @Override
    public double getHeight() {
        long l = a ^ 0x5002DC7FA3C1L;
        return (int)c + RusherhackImpl12.string105(this.field154) * 2;
    }

    @Override
    public double getWidth() {
        long l = a ^ 0x4E4CA023162BL;
        return this.field154.field616();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = new Object[71];
        f = new String[71];
        Rusherhack$64.b();
        long l = a ^ 0x4F6DD65753FBL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -5751082440884008886L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                c = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 a(class_151 class_1512) {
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
            case 0 -> 11;
            case 1 -> 9;
            case 2 -> 49;
            case 3 -> 29;
            case 4 -> 3;
            case 5 -> 38;
            case 6 -> 51;
            case 7 -> 8;
            case 8 -> 63;
            case 9 -> 36;
            case 10 -> 60;
            case 11 -> 1;
            case 12 -> 35;
            case 13 -> 13;
            case 14 -> 20;
            case 15 -> 10;
            case 16 -> 56;
            case 17 -> 28;
            case 18 -> 52;
            case 19 -> 0;
            case 20 -> 32;
            case 21 -> 59;
            case 22 -> 17;
            case 23 -> 53;
            case 24 -> 24;
            case 25 -> 54;
            case 26 -> 7;
            case 27 -> 18;
            case 28 -> 44;
            case 29 -> 34;
            case 30 -> 41;
            case 31 -> 21;
            case 32 -> 4;
            case 33 -> 23;
            case 34 -> 40;
            case 35 -> 2;
            case 36 -> 6;
            case 37 -> 16;
            case 38 -> 55;
            case 39 -> 58;
            case 40 -> 61;
            case 41 -> 47;
            case 42 -> 39;
            case 43 -> 48;
            case 44 -> 62;
            case 45 -> 57;
            case 46 -> 14;
            case 47 -> 37;
            case 48 -> 27;
            case 49 -> 31;
            case 50 -> 43;
            case 51 -> 46;
            case 52 -> 42;
            case 53 -> 19;
            case 54 -> 26;
            case 55 -> 15;
            case 56 -> 30;
            case 57 -> 5;
            case 58 -> 50;
            case 59 -> 22;
            case 60 -> 45;
            case 61 -> 25;
            case 62 -> 12;
            default -> 33;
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
        Rusherhack$64.f[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = e;
        e[0] = ".^M>\u0018n2DOb\u0002z\"G\u0004s\u0006r$B^>\u0003v1@\u0004\u043e";
        objectArray[1] = "\u0012K\u0012^Q\u0005\u000eQ\u0010\u0002K\u0011\u001eR[\u0013O\u0019\u0018W\u0001^J\u001d\rU[\u00af";
        objectArray[2] = Double.TYPE;
        Rusherhack$64.f[2] = "java/lang/Double";
        objectArray[3] = "F\r0R2&Z\u00172\u000e(2J\u0014y\u001f,:L\u0011#R)>Y\u0013y\u018d";
        objectArray[4] = "@0Ce\rO\\*A9\u0017[L)\n(\u0013SJ,Pe\u001eJFlB.\u001eNZ0Ae\bSA&K<QmF,@$\b";
        objectArray[5] = Void.TYPE;
        Rusherhack$64.f[5] = "java/lang/Void";
        objectArray[6] = "#95\u001e3l?#7B)x/ |S-p)%&\u001e\u041e";
        objectArray[7] = Boolean.TYPE;
        Rusherhack$64.f[7] = "java/lang/Boolean";
        objectArray[8] = "\u000e\u0015Fw\u00057\u0012\u000fD+\u001f#\u0002\f\u000f:\u001b+\u0004\tUw\u00162\bIs,\u0004*\u0004\u0015i8\u0014) 7h";
        objectArray[9] = "\u0013kS\u0003\"6\u0018dBL^/\u0017dD\u0000`?";
        objectArray[10] = "{\u001cj\u0014\u0007`{\u001c}H\u000boaW}V\u000bzf&/\u000f[";
        objectArray[11] = "F\ff\u000bO Z\u0016dWU4J\u0015/FQ<L\u0010u\u000bT8Y\u0012/\u044d";
        objectArray[12] = "O<";
        objectArray[13] = Integer.TYPE;
        Rusherhack$64.f[13] = "java/lang/Integer";
        objectArray[14] = "C68\u0017< _,:K&4O/qZ!'Ij*M'9_j\u001cV\":^\u0011+P\"&";
        objectArray[15] = Float.TYPE;
        Rusherhack$64.f[15] = "java/lang/Float";
        objectArray[16] = "{4\u001du*\u001ay*T\u0016!\u0001f/\u0002h8Gr\u0015\u000e:#\u001e";
        objectArray[17] = "\u0004g\u0003\bvH\u0018}\u0001Tl\\\b~JEhT\u000e{\u0010\bmP\u001byJ\u00d5";
        objectArray[18] = "\b\u0007i\u001a\bn\u0014\u001dkF\u0012z\u0004\u001e W\u0016r\u0002\u001bz\u001a\u001bk\u000e[|Q\u0014\u007f\u0002\u0007 R\u0015u\u0013[Gr\u0015u\u0013'kZ\u001e~\u0015\u0010|";
        objectArray[19] = ",d^R>J0~\\\u000e$^ }\u0017\u001f V&xMR%R3z\u0017\u04dc";
        objectArray[20] = "dW%\u0001+VxM']1BhNlL5JnK6\u00018Sb\u000b0J7GnWlf\u000bFeA']<Q9a";
        objectArray[21] = "h(\u0001C\u0013mt2\u0003\u001f\tyd1H\u000e\u000ejbt\u0015\b\u0015ln4\u0001C2}s.\u000f\u0003\u0006";
        objectArray[22] = "\u0002tlj\u0004O\t{}%yW\u001a|tl";
        objectArray[23] = "ujMK3\u0011ipO\u0017)\u0005ys\u0004\u0006-\r\u007fv^K \u0014s6_\fo\u0010r}G\u0000o-NpO\b$";
        objectArray[24] = "#=kG,;>(3em6&.";
        objectArray[25] = "ZTzS\u00035FNx\u000f\u0019!VM3\u001e\u001d)PHiS\u00100\\\bo\u0018\u001f$PT3/\u0014.QCo>\u001e.ACe\t";
        objectArray[26] = "c*b\u0016w\u0001\u007f0`Jm\u0015o3+[i\u001di6q\u0016l\u0019|4+\u0342";
        objectArray[27] = "G>L:H\r[$NfR\u0019K'\u0005wV\u0011M\"_:[\bAbYqT\u001cM>\u0005sH\u0019X$Bw\u00141o>JdR\u0011K";
        objectArray[28] = "M#/=DDO=f^O_P80 V\u0019D";
        objectArray[29] = "dxGDHWxbE\u0018RCha\u000e\tVKndTD[Rb$U\u0003\u0014ggoM\u000fTVIkS\u000f";
        objectArray[30] = "\u0017P\u00186\u0015o\u001c_\tyta\u0017T\r#";
        objectArray[31] = "yp]Ec=zy\u0013\u0005\u001a?$a\u000e%}\u0006$gcCj6<}RGh;=\u001f_B~$;d\n\u001a!jC";
        objectArray[32] = ">z\u0019#Qx?c\r~)pua\u0012.U|b{\u0006N\u0018~i9\f'O#?:}'F#w<\u001b\u007fE~r\u0000L*O#~i\u001bw\u0019 \u000f";
        objectArray[33] = "sA\"vWhd\u0019$|o+~\u0006]p\u0013)x\u000e\u0018sPivF#d\bo|~";
        objectArray[34] = "}\u0016*I\u0000\u0017*Fg\u0017q\u0443DEp\u001e\u0016\u00175\u0012 SHfu\u0018|\u0017\u0000\u000f\"E*\u0014q";
        objectArray[35] = "3I^lk5fE\no\u000fc5\u0004(wip\u0002\u0015\u0000|bv5\u0002f{vt9\u0004\u001clcn=x";
        objectArray[36] = "\u0004\u000f/d1TB\u00131X'\\E3?9'QEsk%vZX\u0010##+Q9";
        objectArray[37] = "\u0002sgIN8\\$rI0\u057d>tqF\r,[(!HYB";
        objectArray[38] = "911*Gsl=e)#%?|S;E&?zd,#'?=c:Y0>phV";
        objectArray[39] = "\u000f,\u001c,\u007frI0\u0002\u0010izN\u000f\u0000|zw2i\u001c.mvQ!\u001asf\u0017";
        objectArray[40] = "\u001f1x?\u000eRAfm?p\u0139#`hcLQDca-\f(";
        objectArray[41] = "!\fojtiv\\\"4\u0005\u014d\u0018_5=bii\bep<\u0018)\u000294tq~_o7\u0005";
        objectArray[42] = "\"\u001bsGDb&\u0019~F&2c+~TJ>~k\"\tDocS\u007f]\u00181\u0018";
        objectArray[43] = "mW~ii\u0019`\u0011v\"\u0017\u0186\u0003S&1+\u0019;\u000ermub?Us-o\u0019j\r,c\u0017";
        objectArray[44] = "ib\u00054\u000e\u0004~w\u001f0r\u0012xr\u0002\u000e\u000e\u0004c}\u0012U\u001c\u0014|q\u001e<\u0013\u0012|v}l\u000f@iz\u001e$\t\u001db\u001bD(L\u0015cx\f.\u0011\u001e\u0002*\u00193K\u000fk}DeH~;fC>\u0013\u001ds`\u001e5r";
        objectArray[45] = "Q1\u0002=\b~U3\u000f<j \u0006=\"#\u00117\u000f(\u001f\u0004\u0003*\u0006A\u0000(\u0014%\b(\u000f.\u0014\"k";
        objectArray[46] = "i,0`mB/0.\\\u0193'm:};eV:j0e";
        objectArray[47] = "Vf:liL[ 2'\u0017\u05368bb4+L\u0000?6hu7";
        objectArray[48] = "1Z\u001b_h\u00005X\u0016^\nJfV7Af]fLw\u001d;S7QO@o\u000fi*K\u001bnOsQ\u001eC1\u0001\u000b";
        objectArray[49] = "YtV`\\c\u000e$\u001b>-\u03fa`'\f7Jc\u0011p\\z\u0014\u0012Qz\u0000>\\{\u0006'V=-";
        objectArray[50] = "J\u000e^4\u0007\u0016\u001d^\u0013jv\u015as]\u0013m\u001d\u0006\u0010\u0015\u00150\u0016g";
        objectArray[51] = "!\u0013>#g\u0005vCs}\u0016\u051d\u0018@sz}\u0015{\bu'vt";
        objectArray[52] = "7O\u0019oisqS\u0007S\u041e\u00160C\b,r'4A\u0005-";
        objectArray[53] = "\u000f>m\u0006tF\u001ff3\u0006\u0014\u0015\ry\u0004\u001du\u001f\t\u007f-,s\u001e\u0007\u007f\\\u0007*\u001d\u0003a<]l\u0019\u001c\u0005";
        objectArray[54] = "\r!u}9>\t#x|[uZ7uo!N\\6\u007f\u0002br\t:xa*tT1\u0019;&1\\0zs lWQ \u007fedV2hy8o7hd<0nT ba;\u000f\n`{> 7W4'`[";
        objectArray[55] = "\"\n`IgJxLdV\u0003E/H]eI*sPa\u0013rC$\r7\u0010\u0003";
        objectArray[56] = "s\u0010/S\u0002\nd\u0011bXn\u001cd\u0014mc\u0003\u001bb\u0014tV\n\u001d\u001eDo\u0007\u0005\u0011}\fiZ\u000ep'\u0000,R\u000f\u0013o\u0006qYnIcCyX\r\u0001e\u001er9W\r \u0016sZ\u001f\u000b}\u001d\u0012\b\n\u0016'\f{_W@$}.\u0002\n\u000ef\u0006{ZU@\u001e";
        objectArray[57] = "P=\f\u0010u\u0015I+\u0001\u000b\u000b\u000bW<\u001eaaL\n(KZv\u0014\f\"s";
        objectArray[58] = "Y*^\u001agxE*\u0002C\u001d\u02368/JA-xX>GVt";
        objectArray[59] = "kT|\u0006U\u000b?Tn\u0006<\u0012>\u000e{SA\r8n(EZ\f6\u0012q_XSUR-[B\u0011.\u0007u\u0004\fi";
        objectArray[60] = "USswR~\u0013OmKB\u001bWKlp@q\u000f\u0010hq+$\fM5 A|WI4K";
        objectArray[61] = "(\u0011 7->tA.cC4)\u0004\u0012k%7#\u00076V#6!\u0015Mexj%\u0018qu 4%x";
        objectArray[62] = "],Bs\u0000bJtDy8\"\\z\u001cq80X*\u0000 ^h[w\u0005\u001cQ6\u000ekDz\t5Snx~\\e\tc\u0000%G>Z\u0013";
        objectArray[63] = "y%`\u0005Gb&/=_9ow6\u0000a\u0000}$!0\u0002H{y*Q";
        objectArray[64] = "U\u001egv\u0003.BFa|;iEH;b_|CL]pT,G\u001d;(WqB!4v\u0002m\u0003Glu_h?C9%\u0005eG\u0018\"~V\u0015";
        objectArray[65] = "\u001aXNCnqER\u0013\u0019\u0010|\u0014K/')nG\\\u001eDah\u001aW\u007f";
        objectArray[66] = "\u001d\tjX\u0013\u0004\nQlR+G\nM0rBC\rW 7A\u0000MYh\fVXKSP";
        objectArray[67] = "|3}\t,\u0007\"dh\tR\u03b5@di\u00140\u0003::>\u00010";
        objectArray[68] = "H\u000f!9. \u0015\u000f94\u0015>wO9|%&I\u0019ktdZ";
        objectArray[69] = "\tw|5+\u000f\u001ebf1W\u001a\u000frJ31\t\"ce;7\tb7yj<\u0014\u0001\u007f\u007f77u";
        Object[] objectArray2 = objectArray;
        objectArray[70] = "@nHgD=Wo\u0005l(+Wj\nBR.Uc\u0014fr*F\u007f\u001ckG#@\u0003\u0014\u007fNwQc\u0005rY.-:\b3C&Nr\u000enHG\u0014~KfI$\\x\u0016m(~P=\u001elK6V`\u0015\r\u0011:\u0013h\u0014nY<Ncu1\u0013#S{\u000edK|\u001d\u0003";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$64.e(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$64.e[n] = clazz = Class.forName(f[n]);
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
        Field field = Rusherhack$64.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$64.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$64.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$64.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$64.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$64.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$64.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$64.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$64.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$64.f(2133516948727187L, 0L);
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
        Method method = Rusherhack$64.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$64.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$64.e(l, l2);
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
                clazz3 = Rusherhack$64.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$64.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$64.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$64.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$64.f(2133516948727187L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$64.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$64.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$64.f(2133516948727187L, 0L);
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
            if (c == '\u00ce' || c == '\u00d5' || c == 'a' || c == '\u00eb') {
                field = Rusherhack$64.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ce' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$64.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'x' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'q' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$64.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$64" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$64.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

