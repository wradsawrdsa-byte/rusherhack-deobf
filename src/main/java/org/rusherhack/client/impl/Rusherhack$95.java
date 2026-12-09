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
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.ClickableImpl;
import org.rusherhack.client.impl.RusherhackImpl18;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$229;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$95
extends ClickableImpl {
    private double field64;
    private final double string42;
    private final Rusherhack$229 method36;
    private boolean method29;
    private static final long a = RusherhackImpl47.a(-875069221230718575L, -5109421563309331930L, MethodHandles.lookup().lookupClass()).a(5257793015940L);
    private static final long c;
    private static final Object[] e;
    private static final String[] f;

    /*
     * Exception decompiling
     */
    public Rusherhack$95(RusherhackImpl18 var1_1, double var2_2, RusherhackImpl18 var4_3, Rusherhack$229 var5_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 3[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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
    public boolean isHovered(double d, double d2) {
        double d3;
        block20: {
            block21: {
                long l = a ^ 0x20B4AAC7CE97L;
                double d4 = this.invoke32.method16() + this.string42;
                boolean bl = ClickableImpl.invoke88();
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                d3 = d == d4 ? 0 : (d > d4 ? 1 : -1);
                                                if (!bl) break block20;
                                                if (d3 >= 0) {
                                                }
                                                break block21;
                                            }
                                            catch (class_151 class_1512) {
                                                throw Rusherhack$95.a(class_1512);
                                            }
                                            double d5 = d - (d4 + this.invoke116());
                                            d3 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                                            if (!bl) break block20;
                                        }
                                        catch (class_151 class_1513) {
                                            throw Rusherhack$95.a(class_1513);
                                        }
                                        if (d3 <= 0) {
                                        }
                                        break block21;
                                    }
                                    catch (class_151 class_1514) {
                                        throw Rusherhack$95.a(class_1514);
                                    }
                                    double d6 = d2 - (this.invoke32.invoke11() + this.invoke29);
                                    d3 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                                    if (!bl) break block20;
                                }
                                catch (class_151 class_1515) {
                                    throw Rusherhack$95.a(class_1515);
                                }
                                if (d3 >= 0) {
                                }
                                break block21;
                            }
                            catch (class_151 class_1516) {
                                throw Rusherhack$95.a(class_1516);
                            }
                            double d7 = d2 - (this.invoke32.invoke11() + this.invoke29 + this.invoke33());
                            d3 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                            if (!bl) break block20;
                        }
                        catch (class_151 class_1517) {
                            throw Rusherhack$95.a(class_1517);
                        }
                        if (d3 <= 0) {
                        }
                        break block21;
                    }
                    catch (class_151 class_1518) {
                        throw Rusherhack$95.a(class_1518);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1519) {
                    throw Rusherhack$95.a(class_1519);
                }
            }
            d3 = 0.0;
        }
        return (boolean)d3;
    }

    @Override
    public double invoke33() {
        return 6.0;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void render(RenderContext var1_1, double var2_2, double var4_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[TRYBLOCK]], but top level block is 19[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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
    public double invoke116() {
        long l = a ^ 0x479209B585F0L;
        return this.field64;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = a ^ 0x3214640A026L;
        int n2 = n;
        Rusherhack$95 c_88A257 = this;
        c_88A257.method29 = (3 ^ 3) != 0;
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = a ^ 0xB5CFCC64852L;
        int n2 = n;
        Rusherhack$95 c_88A257 = this;
        c_88A257.method29 = (5 >> 2) != 0;
        super.mouseClicked(d, d2, n2);
        return (3 & 5) != 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = new Object[60];
        f = new String[60];
        Rusherhack$95.b();
        long l = a ^ 0x2AD813D8BF0DL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 6255612014265402510L;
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
            case 0 -> 32;
            case 1 -> 2;
            case 2 -> 16;
            case 3 -> 45;
            case 4 -> 22;
            case 5 -> 51;
            case 6 -> 34;
            case 7 -> 38;
            case 8 -> 58;
            case 9 -> 28;
            case 10 -> 60;
            case 11 -> 48;
            case 12 -> 54;
            case 13 -> 49;
            case 14 -> 23;
            case 15 -> 61;
            case 16 -> 7;
            case 17 -> 43;
            case 18 -> 36;
            case 19 -> 20;
            case 20 -> 6;
            case 21 -> 15;
            case 22 -> 0;
            case 23 -> 30;
            case 24 -> 63;
            case 25 -> 62;
            case 26 -> 17;
            case 27 -> 35;
            case 28 -> 8;
            case 29 -> 9;
            case 30 -> 39;
            case 31 -> 24;
            case 32 -> 12;
            case 33 -> 53;
            case 34 -> 1;
            case 35 -> 50;
            case 36 -> 52;
            case 37 -> 5;
            case 38 -> 55;
            case 39 -> 31;
            case 40 -> 56;
            case 41 -> 57;
            case 42 -> 46;
            case 43 -> 59;
            case 44 -> 19;
            case 45 -> 13;
            case 46 -> 18;
            case 47 -> 40;
            case 48 -> 4;
            case 49 -> 47;
            case 50 -> 29;
            case 51 -> 33;
            case 52 -> 27;
            case 53 -> 41;
            case 54 -> 11;
            case 55 -> 3;
            case 56 -> 37;
            case 57 -> 25;
            case 58 -> 14;
            case 59 -> 42;
            case 60 -> 21;
            case 61 -> 44;
            case 62 -> 26;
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
        Rusherhack$95.f[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = e;
        e[0] = "#x\u0016j\u0006\u0005?b\u00146\u001c\u0011/a_'\u0018\u0019)d\u0005j\u0015\u0000%$\u0002!\u0000\u0004%d\u0016j7\u001f e\u0003\u0017\u0011\u00048c\u001f#";
        objectArray[1] = "\u0014G/\u0013\u001di\tRw1\\d\u0011T";
        objectArray[2] = "\b\u0006:*\b\u001b\u0014\u001c8v\u0012\u000f\u0004\u001fsg\u0016\u0007\u0002\u001a)*\u0013\u0003\u0017\u0018s\u012c";
        objectArray[3] = Boolean.TYPE;
        Rusherhack$95.f[3] = "java/lang/Boolean";
        objectArray[4] = Integer.TYPE;
        Rusherhack$95.f[4] = "java/lang/Integer";
        objectArray[5] = "=k}^-\\!q\u007f\u00027H1r4\u00133@7wn^6D\"u4\u02e7";
        objectArray[6] = Double.TYPE;
        Rusherhack$95.f[6] = "java/lang/Double";
        objectArray[7] = ")A\\6{Q5[^jaE%X\u0015{eM#]O6`I6_\u0015\u03c6";
        objectArray[8] = "\u0001\\1Y[\\\u001dF3\u0005AH\rEx\u0014F[\u000b\u0000#\u0003@E\u001d\u0000\u001b\u0016]A;Z?\u001bZ";
        objectArray[9] = "ub}*yhix\u007fvc|y{4ggt\u007f~n*bpj|4\u054d";
        objectArray[10] = Void.TYPE;
        Rusherhack$95.f[10] = "java/lang/Void";
        objectArray[11] = "8\u0006W3#>$\u001cUo9*4\u001f\u001e~=\"2\u001aD30;>ZBx?/2\u0006\u001eT\u0002(>\u0007Cr#*5\u0018U";
        objectArray[12] = "N.\u0000R\u0017\u0006N.\u0017\u000e\u001b\tTe\u0017\u0010\u001b\u001cS\u0014EIK";
        objectArray[13] = "4BB\u0019{)(X@Ea=8[\u000bTe5>^Q\u0019h,2\u001eWRg8>B\u000b~[95T@El.it";
        objectArray[14] = "pL\u0006V\fD{C\u0017\u0019mJpH\u0013C";
        objectArray[15] = "\u0002AO)4i\u001e[Mu.}\u000eX\u0006d*u\b]\\)/q\u001d_\u0006\u015a";
        objectArray[16] = "YY7W\u001axEC5\u000b\u0000lU@~\u001a\u0007\u007fS\u0005%\r\u0001aE\u0005\u0013\u0016\u0004bD~$\u0010\u0004~";
        objectArray[17] = "@\u0001\u007fH\u0003~K\u0019zq\u0003aX$s\u0015\u0011a$\u0001z\u001d\u0015|CG|\u000el";
        objectArray[18] = "-@Nf:P.\u0000Dt\\\u012a\u0017CAp&]+\u0013Bw=7";
        objectArray[19] = "?\fp9F]4\u0014u\u0000FB'=q}D/`H+9SDe\u0013s~)";
        objectArray[20] = "9S[2[Ha\\_2b\u00d3P\r\n$RD3[\r`\u001f'";
        objectArray[21] = ").:\r5d++iQI\u01ab\u0012hi\u0012yvq>nV4";
        objectArray[22] = "Z9GX^[X<\u0014\u0004\"\u0181a\u007f\u0014G\u0012I\u0002)\u0013\u0003_*";
        objectArray[23] = "7\b\u0004e\u0000\\5\rW9|\u027b\fH^y\u0006G0\u0018]~\u001d";
        objectArray[24] = "B\u0017\u001dT4\u0007@\u0012N\bH\u02d4yQWU+M\bTG\\\"";
        objectArray[25] = "]c#Z\u001dbV{&c\u001d}EQ\"\u001b\u0012y9#y]KjR&\"\u0005\f\u0010";
        objectArray[26] = "\u0015IhTY8O_bA$4L]uK$cAN PG5F\nm3\u00186R\u0004sPN1\u0016I\u0010\u000fM%\u0018WsYJaU4,Z^oKWz]\u001a\"(";
        objectArray[27] = "U\u001f\u0016\u0017>m^\u0007\u0013.0dk\r\u0012H;xNdIN(e[X\u0019M/~1";
        objectArray[28] = "<;x\u001dM\u0012>>+A1\u0483\u0007}+\u0002\u0001\u0000d+,FLc";
        objectArray[29] = "]Y\u0012M\u001b ^\u0019\u0018_}\u01edg^\u0001\u001c\u0007;\u0001XGP\u0004";
        objectArray[30] = "\u001ay>!\u000f*\u001c?r\"s\u03ce$:c1Ov\u0019`z6\u0002L";
        objectArray[31] = "j\u000eA[KF:BY\u001c)\\=H}HH_!W\\iNTZ\u000fEI\u0015\u001egU\\NX$";
        objectArray[32] = "V\u0011#xK^T\u0014p$7Fm[erV\u0010\n\u0019\u007fqM/]\u0017v|\bH\u001f\rug7";
        objectArray[33] = "K4\u001b'\u0013)@,\u001e\u001e\u00136S\u0000\u0004s\u0011=/tA E!Dq\u001ax\u0002[";
        objectArray[34] = "z(vbQ=yh|p7\u0445@+ytM0|{zsVZ";
        objectArray[35] = ",'J\u0016\u00136)7C\u001f(\u000eT\u000fn<({`3MNY~p:D";
        objectArray[36] = "|;UA^\b:=F8a5J\u0016\u007f8U\u000fk\"I_\u0013\tx";
        objectArray[37] = "\u001c`z3FyZfiJ|Z:M\u00161Vr\u001epqwPa";
        objectArray[38] = "x_B~~9sGGGj&`nC:|K'\u001b\u0019~k \"@A9\u0011t\u007fN\u001b},.fIVG";
        objectArray[39] = " ja[\u000eU\"o2\u0007r\u012e\u001b,2DBGxz5\u0000\u000f";
        objectArray[40] = "DVm\u001b1O\u0014\u001au\\SV\u001f\tq\u00184W>\u000fzcoD\u000eXi\u00009CJ\u0015\n_:WD\u000bi\t=\u0013\th6\n)\u001d\u0017\u000b`\rmPtTc\u0019cN\u0017\u0002d].-K\u000b`_i\u0010\u0011\u0012g\u0012S";
        objectArray[41] = "r/=&\u000bA4)._!kEO*?\u0017_y(l9\u0004";
        objectArray[42] = "\u000bml\t95\r+ \nE\u02555u)\u0016|<G~1\u0013";
        objectArray[43] = "\u001cR\u0007W\u0007XL[\u0003ZkQWR\u0001v\u0011TAZ\u0013_\u0017g@P\u0002P\rRIV~\u0005\u0002G\u001dX\u001dS\u0005\u0003P;BP\u0011\rNX\u0014WU@-\u0007\u0017C[^NQ\u0010\u0007\u0016=\u0011R\u0004\t\b^GU@Dk\u0001DANZ\bWC\u0005\u00039WTW\u000b\u001dZ\u0001S\u0013F~\u0002T\u0003\u0014A\u0015\u0007\u000f[S;E\u0006U\u0004WP@]\rC-\u0004\u001dSW\u0007\u0010^\u0004T\u001a=";
        objectArray[44] = "\u0010B7V's\u001bZ2o3l\bc?\u0003H:K\u0007k\u0015#?\u0010_,owb\u001e\u0005hR-{\u0019HR";
        objectArray[45] = "71f>m\u0000<)c\u0007y\u001f/\u0003g\u007fb\u001bSq<9;\b8tga|rl)i;8O60nv\u0002";
        objectArray[46] = "V%Rw?\u0010S5[~\u0004\f\u0013(_p\u007fa\u0003oQjc\u0001Z?T(\u0004[\n,L~8\u000b\t+W\u0014";
        objectArray[47] = "Od!u|~D|$LhaWP>!~j+${r*v@! *m\f\u0014|.p)1Ne)=\u0013";
        objectArray[48] = "2|V\u0000J7tzEye\u0010\b@wyA0%eJ\u001e\u000766";
        objectArray[49] = "_=4YKk\\}>K-c\bx\u0001[K`\b~6L-=\f}5ZHm\u0005y86";
        objectArray[50] = "r\u001c^uHQ4\u001aM\fW[u&}F8\r6B\u000bvS\bm\u001aL\f";
        objectArray[51] = "W\u0016\u0016~Y8\u0007\u001f\u0012s51\u001c\u0016\u0010JX6\u001a\u0016\t\u007fQ0fC\u0006j\u0005>\u0005\u0015\u0001.H]Z\u0016\u0015 V>\f\u0011Qm5a\u000f\u0005_sV7\bA\u0012\u0010\t4\u001cO\fs_3X\u0002o+\nc_\u0005\u0004.Q;\u0018\u007fPs_a\\B\njX,f";
        objectArray[52] = "NX\u0003)z\u001e\u0016W\u0007)C\u01d7'\u0006R?s\u0012DPU{>q";
        objectArray[53] = "TC  ?\u0014\u0012E3Y\u00057fh\u000fY4\u0013CZ<>r\u0015P";
        objectArray[54] = "Zn^aK\u000e\u001chM\u0018\u007f(nNnOt3h_2c[\u0005X~U%]\u0016";
        objectArray[55] = "\u0018M|td\u0014\n\u001d=$XR\b\u0018'n G\b\u001c'~).\t\u0011-l(IO\u0017>\u0015c\u0011LH;~fJ\u0014\u000fAn8B\u000b\u0001&(>Qr";
        objectArray[56] = "I5\\=/\u0013\u0011:X=\u0016\u0013M+;0z\u0000@WX8lLC4\u000e?(\u0001 ";
        objectArray[57] = "#4I\t5Z&$@\u0000\u000eLe(L\fgO\u001f\u007f\u0012T7QtzI\fp+";
        objectArray[58] = "|*\fMiG\u007fj\u0006_\u000f\u01bcF/\nX?C%y\r\u001cr";
        Object[] objectArray2 = objectArray;
        objectArray[59] = "\tQ\u0006gvk\u0002I\u0003^vt\u0011p\u000e2\u0019\"R\u0014Z$r'\tL\u001d^";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$95.e(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$95.e[n] = clazz = Class.forName(f[n]);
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
        Field field = Rusherhack$95.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$95.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$95.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$95.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$95.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$95.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$95.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$95.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$95.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$95.f(1023191486819680L, 0L);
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
        Method method = Rusherhack$95.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$95.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$95.e(l, l2);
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
                clazz3 = Rusherhack$95.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$95.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$95.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$95.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$95.f(1023191486819680L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$95.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$95.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$95.f(1023191486819680L, 0L);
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
            if (c == 'l' || c == '\u00ea' || c == '\u00fe' || c == '\u00ba') {
                field = Rusherhack$95.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'l' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$95.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$95.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$95" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$95.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

