/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.render.font;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_151;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import org.rusherhack.client.api.render.IScissorable;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public interface IFontRenderer
extends IScissorable {
    public static final long a = RusherhackImpl47.a(-5399151260858958125L, -202908161724040244L, MethodHandles.lookup().lookupClass()).a(166397856148768L);
    public static final Object[] i = new Object[44];
    public static final String[] j = new String[44];

    public double drawString(class_4587 var1, String var2, double var3, double var5, int var7, boolean var8);

    default public double drawWrappedText(class_5348 class_53482, double d, double d2, int n, boolean bl, double d3, double d4) {
        long l = a ^ 0x46BA029F6298L;
        boolean bl2 = bl;
        IFontRenderer iFontRenderer = this;
        return (double)IFontRenderer.c("a", (Object)iFontRenderer, null, (Object)class_53482, (double)d, (double)d2, (int)n, (boolean)bl2, (double)d3, (double)d4, (long)-5048343086684688372L, (long)l);
    }

    public double getFontHeight();

    default public double drawString(class_5481 class_54812, double d, double d2, int n) {
        long l = a ^ 0x7971269AF4DCL;
        int n2 = n;
        IFontRenderer iFontRenderer = this;
        return (double)IFontRenderer.c("a", (Object)iFontRenderer, null, (Object)class_54812, (double)d, (double)d2, (int)n2, (boolean)IFontRenderer.c("a", (Object)iFontRenderer, (long)3437936851849664750L, (long)l), (long)3437900057233505387L, (long)l);
    }

    default public double drawString(String string, double d, double d2, int n) {
        long l = a ^ 0x4DDF454597FFL;
        int n2 = n;
        IFontRenderer iFontRenderer = this;
        return (double)IFontRenderer.c("a", (Object)iFontRenderer, null, (Object)string, (double)d, (double)d2, (int)n2, (boolean)IFontRenderer.c("a", (Object)iFontRenderer, (long)5518376242336119757L, (long)l), (long)5519565501523643603L, (long)l);
    }

    public double drawWrappedText(class_4587 var1, String var2, double var3, double var5, int var7, boolean var8, double var9, double var11);

    public void setDefaultShadowState(boolean var1);

    default public String trimStringToWidth(String string, double d) {
        int n = 0;
        long l = a ^ 0x44655CD51D95L;
        CallSite callSite = IFontRenderer.c("\u00df", (long)-4108293522844911796L, (long)l);
        IFontRenderer iFontRenderer = stringBuilder;
        try {
            if (iFontRenderer.getStringWidth(string) <= d) {
                return string = null;
            }
        }
        catch (class_151 class_1512) {
            throw IFontRenderer.a(class_1512);
        }
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = n = 2 & 5;
        while (true) {
            char c = '\u0000';
            block9: {
                if (n2 >= string.length()) break;
                c = string.charAt(n);
                try {
                    try {
                        double d2 = iFontRenderer.getStringWidth(stringBuilder.toString() + c) - d;
                        n2 = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                        if (callSite != false) continue;
                        if (n2 > 0) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1513) {
                        throw IFontRenderer.a(class_1513);
                    }
                    return stringBuilder.toString();
                }
                catch (class_151 class_1514) {
                    throw IFontRenderer.a(class_1514);
                }
            }
            stringBuilder.append(c);
            n2 = ++n;
        }
        return stringBuilder.toString();
    }

    default public double drawString(class_5348 class_53482, double d, double d2, int n) {
        long l = a ^ 0x2E03F5E5EFBEL;
        int n2 = n;
        IFontRenderer iFontRenderer = this;
        return (double)IFontRenderer.c("a", (Object)iFontRenderer, null, (Object)IFontRenderer.c("a", (Object)IFontRenderer.c("\u00df", (long)3808106138813713854L, (long)l), (Object)class_53482, (long)3806900633373531591L, (long)l), (double)d, (double)d2, (int)n2, (boolean)IFontRenderer.c("a", (Object)iFontRenderer, (long)3806762318554350476L, (long)l), (long)3807662170474129161L, (long)l);
    }

    public double drawString(class_4587 var1, class_5481 var2, double var3, double var5, int var7, boolean var8);

    default public double drawWrappedText(class_5348 class_53482, double d, double d2, int n, double d3, double d4) {
        long l = a ^ 0x7DA1922EEC75L;
        int n2 = n;
        IFontRenderer iFontRenderer = this;
        return (double)IFontRenderer.c("a", (Object)iFontRenderer, null, (Object)class_53482, (double)d, (double)d2, (int)n2, (boolean)IFontRenderer.c("a", (Object)iFontRenderer, (long)3971899489749123143L, (long)l), (double)d3, (double)d4, (long)3971495021729660641L, (long)l);
    }

    default public List<String> splitString(String string, double d) {
        int n = 0;
        CallSite callSite = null;
        String string2 = null;
        CallSite callSite2 = null;
        ArrayList<String> arrayList = null;
        IFontRenderer iFontRenderer = null;
        Object object = null;
        long l = 0L;
        block9: {
            block10: {
                ArrayList<String> arrayList2 = null;
                block11: {
                    int n2 = 0;
                    l = a ^ 0x2752288F5BDDL;
                    iFontRenderer = object;
                    arrayList = new ArrayList<String>();
                    callSite2 = IFontRenderer.c("\u00df", (long)-9170612385380554509L, (long)l);
                    try {
                        string2 = string;
                        callSite = IFontRenderer.c("\u00df", "K", (long)-9172375674255074976L, (long)l);
                        if (callSite2 == false) break block9;
                        if (IFontRenderer.c("a", string2, (Object)callSite, (long)-9172460460071624790L, (long)l) == false) break block10;
                    }
                    catch (class_151 class_1512) {
                        throw IFontRenderer.c("\u00df", (Object)class_1512, (long)-9171502315293364311L, (long)l);
                    }
                    CallSite callSite3 = IFontRenderer.c("a", string, (Object)IFontRenderer.c("\u00df", "+", (long)-9172296188570012520L, (long)l), (long)-9171567898473094645L, (long)l);
                    int n3 = ((CallSite)callSite3).length;
                    int n4 = n2 = 3 ^ 3;
                    while (n4 < n3) {
                        CallSite callSite4 = callSite3[n2];
                        try {
                            arrayList2 = arrayList;
                            if (callSite2 != false) {
                                IFontRenderer.c("a", arrayList2, (Object)IFontRenderer.c("a", (Object)iFontRenderer, (Object)callSite4, (double)d, (long)-9170751074251058816L, (long)l), (long)-9171816695169865864L, (long)l);
                                n4 = ++n2;
                            }
                            break block11;
                        }
                        catch (class_151 class_1513) {
                            throw IFontRenderer.c("\u00df", (Object)class_1513, (long)-9171502315293364311L, (long)l);
                        }
                    }
                    arrayList2 = arrayList;
                }
                return arrayList2 = null;
            }
            string2 = string;
            callSite = IFontRenderer.c("\u00df", "a", (long)-9172375674255074976L, (long)l);
        }
        CallSite callSite5 = IFontRenderer.c("a", string2, (Object)callSite, (long)-9171567898473094645L, (long)l);
        object = new StringBuilder();
        CallSite callSite6 = callSite5;
        int n5 = ((CallSite)callSite6).length;
        Object object2 = n = 3 ^ 3;
        while (object2 < n5) {
            block12: {
                callSite5 = callSite6[n];
                try {
                    reference tmp0 = IFontRenderer.c("a", (Object)iFontRenderer, (Object)((String)((Object)IFontRenderer.c("\u00df", (Object)object, (long)-9171415215468424123L, (long)l)) + (String)((Object)callSite5)), (long)-9170926140203829565L, (long)l) - d;
                    object2 = tmp0 == 0 ? 0 : (tmp0 > 0 ? 1 : -1);
                    if (callSite2 == false) continue;
                    if (object2 <= 0) break block12;
                }
                catch (class_151 class_1514) {
                    throw IFontRenderer.c("\u00df", (Object)class_1514, (long)-9171502315293364311L, (long)l);
                }
                IFontRenderer.c("a", arrayList, (Object)IFontRenderer.c("a", (Object)object, (long)-9170582423854787850L, (long)l), (long)-9170486552664687619L, (long)l);
                object = new StringBuilder();
            }
            IFontRenderer.c("a", (Object)IFontRenderer.c("a", (Object)object, (Object)callSite5, (long)-9172278887327321375L, (long)l), (Object)IFontRenderer.c("\u00df", "\u0001", (long)-9172296188570012520L, (long)l), (long)-9172278887327321375L, (long)l);
            object2 = ++n;
        }
        ArrayList<String> arrayList3 = arrayList;
        IFontRenderer.c("a", arrayList3, (Object)IFontRenderer.c("a", (Object)object, (long)-9170582423854787850L, (long)l), (long)-9170486552664687619L, (long)l);
        return arrayList3 = null;
    }

    public double getStringWidth(String var1);

    default public double drawWrappedText(String string, double d, double d2, int n, boolean bl, double d3, double d4) {
        long l = a ^ 0x4B800F7ADD54L;
        boolean bl2 = bl;
        IFontRenderer iFontRenderer = this;
        return (double)IFontRenderer.c("a", (Object)iFontRenderer, null, (Object)string, (double)d, (double)d2, (int)n, (boolean)bl2, (double)d3, (double)d4, (long)446944952450064612L, (long)l);
    }

    public double drawWrappedText(class_4587 var1, class_5348 var2, double var3, double var5, int var7, boolean var8, double var9, double var11);

    default public double drawString(String string, double d, double d2, int n, boolean bl) {
        long l = a ^ 0x2D05DDA8C834L;
        boolean bl2 = bl;
        IFontRenderer iFontRenderer = this;
        return (double)IFontRenderer.c("a", (Object)iFontRenderer, null, (Object)string, (double)d, (double)d2, (int)n, (boolean)bl2, (long)1392192066523239192L, (long)l);
    }

    default public double drawWrappedText(String string, double d, double d2, int n, double d3, double d4) {
        long l = a ^ 0x7C7715CFFAD7L;
        int n2 = n;
        IFontRenderer iFontRenderer = this;
        return (double)IFontRenderer.c("a", (Object)iFontRenderer, null, (Object)string, (double)d, (double)d2, (int)n2, (boolean)IFontRenderer.c("a", (Object)iFontRenderer, (long)2431104168072337125L, (long)l), (double)d3, (double)d4, (long)2427697381496948583L, (long)l);
    }

    public boolean getDefaultShadowState();

    public void begin(class_332 var1);

    public void end();

    default public double drawString(class_5348 class_53482, double d, double d2, int n, boolean bl) {
        long l = a ^ 0x268ABFE508BDL;
        boolean bl2 = bl;
        IFontRenderer iFontRenderer = this;
        return (double)IFontRenderer.c("a", (Object)iFontRenderer, null, (Object)IFontRenderer.c("a", (Object)IFontRenderer.c("\u00df", (long)-3181207293853619523L, (long)l), (Object)class_53482, (long)-3181833279624922428L, (long)l), (double)d, (double)d2, (int)n, (boolean)bl2, (long)-3182778192892182518L, (long)l);
    }

    default public double drawString(class_5481 class_54812, double d, double d2, int n, boolean bl) {
        long l = a ^ 0x7A53CC646925L;
        boolean bl2 = bl;
        IFontRenderer iFontRenderer = this;
        return (double)IFontRenderer.c("a", (Object)iFontRenderer, null, (Object)class_54812, (double)d, (double)d2, (int)n, (boolean)bl2, (long)-5598857511780474478L, (long)l);
    }

    public boolean isBuilding();

    // [decompilation] static initialiser removed: illegal in interfaces

    private static class_151 a(class_151 class_1512) {
        return class_1512 = null;
    }

    private static int a(long l, long l2) {
        int n = 0;
        int n2 = 0;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3 = null;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3 = null;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 17;
            case 1 -> 4;
            case 2 -> 13;
            case 3 -> 14;
            case 4 -> 39;
            case 5 -> 6;
            case 6 -> 50;
            case 7 -> 44;
            case 8 -> 46;
            case 9 -> 15;
            case 10 -> 29;
            case 11 -> 60;
            case 12 -> 21;
            case 13 -> 49;
            case 14 -> 19;
            case 15 -> 41;
            case 16 -> 1;
            case 17 -> 62;
            case 18 -> 45;
            case 19 -> 42;
            case 20 -> 63;
            case 21 -> 37;
            case 22 -> 8;
            case 23 -> 2;
            case 24 -> 38;
            case 25 -> 47;
            case 26 -> 20;
            case 27 -> 33;
            case 28 -> 32;
            case 29 -> 40;
            case 30 -> 51;
            case 31 -> 9;
            case 32 -> 35;
            case 33 -> 27;
            case 34 -> 10;
            case 35 -> 5;
            case 36 -> 53;
            case 37 -> 61;
            case 38 -> 16;
            case 39 -> 56;
            case 40 -> 48;
            case 41 -> 31;
            case 42 -> 52;
            case 43 -> 24;
            case 44 -> 3;
            case 45 -> 0;
            case 46 -> 7;
            case 47 -> 28;
            case 48 -> 18;
            case 49 -> 34;
            case 50 -> 58;
            case 51 -> 54;
            case 52 -> 26;
            case 53 -> 36;
            case 54 -> 11;
            case 55 -> 55;
            case 56 -> 59;
            case 57 -> 43;
            case 58 -> 23;
            case 59 -> 30;
            case 60 -> 22;
            case 61 -> 57;
            case 62 -> 25;
            default -> 12;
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
        IFontRenderer.j[n3] = new String(cArray);
        return n3 = null;
    }

    private static void a() {
        Object[] objectArray = i;
        i[0] = "\u000b\r\u001ev\u0001\u0017\u0017\u0017\u001c*\u001b\u0003\u0007\u0014W;\u001f\u000b\u0001\u0011\rv\u0012\u0012\rQ\u000b=\u001d\u0006\u0001\rW>\u001c\f\u0010Q0\u001e\u001c\f\u0010-\u001c6\u0017\u0007\u0016\u001a\u000b";
        objectArray[1] = "}P\u0004n9R}P\u001325]g\u001b\u0013,5H`jDul\f";
        objectArray[2] = "[A\u001d,h][A\npdRA\n\nndGF{\\6=\u0005";
        objectArray[3] = Double.TYPE;
        IFontRenderer.j[3] = "java/lang/Double";
        objectArray[4] = Integer.TYPE;
        IFontRenderer.j[4] = "java/lang/Integer";
        objectArray[5] = Boolean.TYPE;
        IFontRenderer.j[5] = "java/lang/Boolean";
        objectArray[6] = "\u0015P^M]C\u001e_O\u0002 [\rXFK";
        objectArray[7] = "T{\u001b\n\"\u001eT{\fV.\u0011N0\fH.\u0004IA]\u0010x@";
        objectArray[8] = "\u0002\u0018e\u0006$'\u0002\u0018rZ((\u0018SrD(=\u001f\"$\u001b}v";
        objectArray[9] = "i^\u007fQ?Ii^h\r3Fs\u0015h\u00133Std:Jc";
        objectArray[10] = Character.TYPE;
        IFontRenderer.j[10] = "java/lang/Character";
        objectArray[11] = "kV]Jp/`YL\u0005\r7s^EL\u001c6h[ON,";
        objectArray[12] = "\u001bxphV\f\u0007br4L\u0018\u0017a9%H\u0010\u0011dchE\t\u001d$t)J\u001f\u001dm9\fW\u0016\u001aIx(B\u0010\u0013\u007fe'P\u0010\u001bd";
        objectArray[13] = "F\u0000hVRk3 cYC$N8p^Jm&";
        objectArray[14] = "\u0018Vm}h\u001e\u0013Y|2\t\u0010\u0018Rxh";
        objectArray[15] = ",W{?\u000f\\2_apm@5B";
        objectArray[16] = "\f\u00109]\u0010<\u0010\n;\u0001\n(\u0000\tp\u0010\u000e \u0006\f*]\u00039\nL+\u0007\u000b%\u0010L1\u0011\b,\u0000\u0016-]2%\u0002\u001b;\u0001/,\u0010\u0011?\u0014\u0007";
        objectArray[17] = "4oq\u0012\b\r(usN\u0012\u00198v8_\u0015\n>3uS\u0017\u0015:sr\u00129\u00176pwR\u001e-/tzO";
        objectArray[18] = "_Xoq\u0019yTW~>t}TKJuF`PWzu";
        objectArray[19] = "\u0007bqF3\b\u0019jk\t^\u0012\u0001obDi\u0014\u0002m";
        objectArray[20] = "'a\t-tnphB>\u0011yccS0\u0011>}<S)}itw@L 8k`P*)8gd2";
        objectArray[21] = "Z\u0006\u0015X|d\u0018\b\u0010#~]]\u0016G\u0012kl\u0018\u0011\u001bY\u0017c\u001dQO_&&\u001a\r\u0004#";
        objectArray[22] = "T\u001a2!k1\u0003\u0013y2\u000e#\u0001\u0018t-I3h\u00157 j&\u0002\u001cy\"c]T\u001a2!k1\u0003\u0013y2\u000e";
        objectArray[23] = "9\u0007's\u001d\u001cn\u000el`x\u001be\bf[\u0004p?\u001a&y\u0013L8^}qxO?\u001dxs\u0000My\u000f-\u0012";
        objectArray[24] = "vx[\u001e:\u00144v^e=W&ik\u0019+L)y0\u00144W#fZYhSO*V^0H#}_\u0015#-u+\\\u0019kC$t\u000f\u0001Q\u0017rzL_?F-)TekVu}[Yl\u0012.u0^!Ts(NU6P+\u0016\nX=Qux[\u0007nIO";
        objectArray[25] = "\u0017\u0015\u0013^IxM\u001bR\u0004)\u0265'O\u0017YB|\u001bHS\u0002J\u0017";
        objectArray[26] = "FANl\u000e|G\u0007\u0018mdg\u0011'^w\u0005}\u0019|\u001ek_z\u0013\u0010Ib\u0014iv";
        objectArray[27] = "\u0017sLeJ\u007f\u001bb]75f\u0012c/n\u000bo\u001atEgEm\u0013\u000f\u0014wL3@q\u001f`Hk~";
        objectArray[28] = "n\u000en^\u0019-!\u0001r^i\">\u0019rI\u0005\u0010j]/\u0017VGn\u000en^\u0019-!\u0001r^i";
        objectArray[29] = "VL(vMq\u0014B-\rI%\u0013y?wG.\u0000}\"aZ(o\u001e%6G-\u0003I,}THU\u001f/q\u001c&\u0004@|i&";
        objectArray[30] = "G?3<M\u0000\u000516GJC\u0017.\u0007=OA\u0006<4\u001bKI\u0002Q)\"\\U\u000e;d~X9B7c&CU\u0015>(5&\u0003C=$}HR\u001cn<G\u001c\u0004\u0012-b)M[A5X}]\u0003\u0015:dz\u0019X\u001dQc7_\u0005@/h []~ke+Z\u0003\u0010::xB9Dl4;\u001cW\u00153g#&\u0003C=$}HR\u001cn<G";
        objectArray[31] = "f\u0017|\u0019\u0014#$\u0019yb\u0004b;\u0018k9\u0003`>\u001fxbC|d\u0018r\u000e\u0014u/\u000b\u0017XBv#Cy\t\u001d%;y~\u001e\u001cx \tr\u000f\r*_";
        objectArray[32] = "_1x&E#K9id(n5lf\"I'Y;oiZB\t6;xM.^?pk(";
        objectArray[33] = "'ol\u0000)\u0017$~8\rJ[M-;Z+\u0012!z2\u00118wqwf\u0000/\u001b&~-\u0013J";
        objectArray[34] = "&sFtMH'5\u0010u'Fn6GsK/*(\u0011tBC}!Zg'\u001f+\"K\u007f@\u001emtJ\u0015";
        objectArray[35] = "*g]LkXhiX7l\u001bzviMi\u0019kdZkm\u0011o\tGRz\rcc\n\u000e~a.lV\u000f;\u0000)cIF\u0000[.eJ\rn\nq6R7:\\\u007fu\fYk\u0003,m6\r{[xb\n\n?\u0000p\t\rGy]-w\u0006P}\u0005\u00133\u000b[|[}bT\bda)4ZK:\u000fxk\tS\u0000[.eJ\rn\nq6R7";
        objectArray[36] = ">JX;_jdD\u0019a?\u047e\u000e\u0010\\<Tn2\u0017\u0018g\\\u0005";
        objectArray[37] = "?(\u0001bo\u0011h!Jq\n\u0019n(U\u007fj}95\u0000haA>q[`\n";
        objectArray[38] = "\t|\u0006Z\t+Kr\u0003!\u000ehYm6]\u0018sV}mP\u0007h\\b\u0007\u001d[l0+\u0016P^*\ni\u000f\u0011Y\u0012\n/\u0001]X|[pREb(\r~\u0011\u001b\fyR-\t!Xi\ny\u0006\u001d_-Qqm\u001a\u0012k\f,\u0013\u0011\u0005oT\u0012W\u001c\u000en\n|\u0006C]v0";
        objectArray[39] = "N\u0002v<i9\u0019\u000b=/\f>\u0015\u000214m3\td& tn\u0002\u0007t2shr_=$0k\fT* hU";
        objectArray[40] = "Z\u000e(WQdV\u001f9\u0005.}_\u001e\u0002QJ\u0014_\u000b-E\u0014uP\u000bw\u000b./C\u000bw\u000bP$T\u000f/5";
        objectArray[41] = "D~&o\"\u0014\u0006p#\u0014&@\u0001\\ z P\u0019l\u0016t A\u001ao\u0016h Q\u0010\u0010vd0\u0011Cn}s4I}";
        objectArray[42] = "+T\u000b==k*\u0012]<Wec\u0011\n:;\f$S\u001b86t&\u0015\tmW<&\u0005\u000660=`S\u0007\\";
        Object[] objectArray2 = objectArray;
        objectArray[43] = "V-e#d\u0001\u0019\"y#\u0014\u000e\u0006:y4x<P~(h(kV#yk/\nQ,f\"\u0014R\u00107%k.\u0010\tv\"S";
    }

    private static Class b(long l, long l2) {
        Object object = null;
        Class<?> clazz = null;
        block2: {
            clazz = null;
            int n = IFontRenderer.a(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                IFontRenderer.i[n] = clazz = Class.forName(j[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz = null;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field = null;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = IFontRenderer.a(clazz, string, clazz2);
        if (field != null) {
            return field = null;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = IFontRenderer.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field = null;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = IFontRenderer.a(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = IFontRenderer.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IFontRenderer.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field = null;
                if ((field = IFontRenderer.a(clazz3, string2, clazz2)) != null) {
                    IFontRenderer.i[n] = field;
                    return field = null;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IFontRenderer.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IFontRenderer.i[n] = field;
                        return field = null;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IFontRenderer.b(1033905841712906L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2 = null;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method = null;
        }
        return null;
    }

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = IFontRenderer.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method = null;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = IFontRenderer.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method = null;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = IFontRenderer.a(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray = null;
            Class clazz = null;
            Class clazz2 = null;
            Class[] classArray2 = null;
            int n2 = 0;
            String string = null;
            Class clazz3 = null;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = IFontRenderer.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IFontRenderer.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IFontRenderer.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        IFontRenderer.i[n] = classArray;
                        return classArray = null;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IFontRenderer.b(1033905841712906L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IFontRenderer.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IFontRenderer.i[n] = method;
                        return method = null;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IFontRenderer.b(1033905841712906L, 0L);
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

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cc' || c == 'e' || c == '\u00c2' || c == 'h') {
                field = IFontRenderer.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = IFontRenderer.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'a' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00df' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IFontRenderer.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/render/font/IFontRenderer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite = null;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(IFontRenderer.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

