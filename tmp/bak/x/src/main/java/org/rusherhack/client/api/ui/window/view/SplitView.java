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
import java.util.ArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class SplitView
extends WindowView {
    private static final int method36 = 1;
    private WindowView field502;
    private WindowView invoke23;
    private final double field329;
    private WindowView field426;
    private static final long a = RusherhackImpl47.a(-1869875738745590418L, 7428818324345316791L, MethodHandles.lookup().lookupClass()).a(167209416784937L);
    private static final String c;
    private static final Object[] d;
    private static final String[] f;

    public SplitView(String string, Window window, WindowView windowView, WindowView windowView2, double d, WindowView windowView3) {
        long l = a ^ 0x2A782CF83437L;
        boolean bl = WindowView.invoke24();
        SplitView splitView = windowView4;
        WindowView windowView4 = windowView3;
        WindowView windowView5 = windowView3 = splitView;
        WindowView windowView6 = windowView5;
        WindowView windowView7 = windowView3;
        windowView3(string, window, new ArrayList());
        ((SplitView)windowView7).field502 = windowView;
        ((SplitView)windowView7).invoke23 = windowView2;
        ((SplitView)windowView3).field329 = d;
        ((SplitView)windowView5).field426 = windowView4;
        windowView5.add(((SplitView)windowView3).field502);
        if (!bl) {
            try {
                if (((SplitView)windowView6).invoke23 != null) {
                    WindowView windowView8 = windowView3;
                    windowView8.add(((SplitView)windowView8).invoke23);
                }
            }
            catch (class_151 class_1512) {
                throw SplitView.a(class_1512);
            }
            windowView6 = windowView3;
        }
        windowView6.add(((SplitView)windowView6).field426);
    }

    public SplitView(String string, Window window, WindowView windowView, WindowView windowView2) {
        super(string, window, windowView, null, 0.0, windowView3);
        SplitView splitView = windowView3;
        WindowView windowView3 = windowView2;
        windowView2 = splitView;
    }

    @Override
    public void renderViewContent(double d, double d2) {
        block10: {
            boolean bl;
            long l;
            block12: {
                block11: {
                    CallSite callSite;
                    reference var12_7;
                    reference var10_6;
                    reference var8_5;
                    CallSite callSite2;
                    block8: {
                        block9: {
                            l = a ^ 0x2777C3FB620FL;
                            callSite2 = SplitView.a("\u00c1", (long)2240641165961418805L, (long)l);
                            SplitView splitView = this;
                            SplitView splitView2 = this;
                            var8_5 = (SplitView.a("k", (Object)splitView, (long)2240821853460241147L, (long)l) - SplitView.a("p", (Object)splitView2, (long)2240839399453953736L, (long)l)) / 2.0 - 2.0;
                            var10_6 = SplitView.a("k", (Object)splitView2, (long)2242092117362338307L, (long)l) + 1.0;
                            var12_7 = SplitView.a("k", (Object)splitView, (long)2240585435950469232L, (long)l) - 2.0;
                            try {
                                try {
                                    SplitView.a("k", (Object)SplitView.a("p", (Object)splitView, (long)2241122450018939760L, (long)l), (double)(SplitView.a("k", (Object)this, (long)2241212767252262716L, (long)l) + 1.0), (long)2240966073576489746L, (long)l);
                                    SplitView.a("k", (Object)SplitView.a("p", (Object)this, (long)2241122450018939760L, (long)l), (double)var10_6, (long)2241382972580922798L, (long)l);
                                    SplitView splitView3 = this;
                                    SplitView.a("k", (Object)SplitView.a("p", (Object)splitView3, (long)2241122450018939760L, (long)l), (double)var8_5, (long)2241727589003120251L, (long)l);
                                    SplitView.a("k", (Object)SplitView.a("p", (Object)splitView3, (long)2241122450018939760L, (long)l), (double)var12_7, (long)2241746220360785512L, (long)l);
                                    SplitView.a("k", (Object)SplitView.a("k", (Object)SplitView.a("k", (Object)splitView3, (long)2241522581781744140L, (long)l), (long)2241267589361173677L, (long)l), (Object)SplitView.a("p", (Object)this, (long)2241122450018939760L, (long)l), (double)d, (double)d2, (long)2240894901093754233L, (long)l);
                                    callSite = SplitView.a("p", (Object)splitView, (long)2241539882094671354L, (long)l);
                                    if (callSite2 != false) break block8;
                                    if (callSite == null) break block9;
                                }
                                catch (class_151 class_1512) {
                                    throw SplitView.a("\u00c1", (Object)class_1512, (long)2241622981049459125L, (long)l);
                                }
                                SplitView.a("k", (Object)SplitView.a("p", (Object)this, (long)2241539882094671354L, (long)l), (double)(SplitView.a("k", (Object)this, (long)2241212767252262716L, (long)l) + 1.0 + var8_5 + 1.0), (long)2240966073576489746L, (long)l);
                                SplitView.a("k", (Object)SplitView.a("p", (Object)this, (long)2241539882094671354L, (long)l), (double)var10_6, (long)2241382972580922798L, (long)l);
                                SplitView splitView4 = this;
                                SplitView splitView5 = this;
                                SplitView.a("k", (Object)SplitView.a("p", (Object)splitView4, (long)2241539882094671354L, (long)l), (double)SplitView.a("p", (Object)splitView5, (long)2240839399453953736L, (long)l), (long)2241727589003120251L, (long)l);
                                SplitView.a("k", (Object)SplitView.a("p", (Object)splitView4, (long)2241539882094671354L, (long)l), (double)var12_7, (long)2241746220360785512L, (long)l);
                                SplitView.a("k", (Object)SplitView.a("k", (Object)SplitView.a("k", (Object)splitView5, (long)2241522581781744140L, (long)l), (long)2241267589361173677L, (long)l), (Object)SplitView.a("p", (Object)this, (long)2241539882094671354L, (long)l), (double)d, (double)d2, (long)2240894901093754233L, (long)l);
                            }
                            catch (class_151 class_1513) {
                                throw SplitView.a("\u00c1", (Object)class_1513, (long)2241622981049459125L, (long)l);
                            }
                        }
                        callSite = SplitView.a("p", (Object)this, (long)2241431054029963651L, (long)l);
                    }
                    try {
                        try {
                            SplitView.a("k", (Object)callSite, (double)(SplitView.a("k", (Object)this, (long)2241212767252262716L, (long)l) + SplitView.a("k", (Object)this, (long)2240821853460241147L, (long)l) - 1.0 - var8_5), (long)2240966073576489746L, (long)l);
                            SplitView.a("k", (Object)SplitView.a("p", (Object)this, (long)2241431054029963651L, (long)l), (double)var10_6, (long)2241382972580922798L, (long)l);
                            SplitView splitView = this;
                            SplitView.a("k", (Object)SplitView.a("p", (Object)splitView, (long)2241431054029963651L, (long)l), (double)var8_5, (long)2241727589003120251L, (long)l);
                            SplitView.a("k", (Object)SplitView.a("p", (Object)splitView, (long)2241431054029963651L, (long)l), (double)var12_7, (long)2241746220360785512L, (long)l);
                            SplitView.a("k", (Object)SplitView.a("k", (Object)SplitView.a("k", (Object)splitView, (long)2241522581781744140L, (long)l), (long)2241267589361173677L, (long)l), (Object)SplitView.a("p", (Object)this, (long)2241431054029963651L, (long)l), (double)d, (double)d2, (long)2240894901093754233L, (long)l);
                            if (callSite2 == false) break block10;
                            if (SplitView.a("\u00c1", (long)2241858965236160902L, (long)l) == false) break block11;
                        }
                        catch (class_151 class_1514) {
                            throw SplitView.a("\u00c1", (Object)class_1514, (long)2241622981049459125L, (long)l);
                        }
                        bl = false;
                        break block12;
                    }
                    catch (class_151 class_1515) {
                        throw SplitView.a("\u00c1", (Object)class_1515, (long)2241622981049459125L, (long)l);
                    }
                }
                bl = true;
            }
            SplitView.a("\u00c1", (boolean)bl, (long)2241080608898559334L, (long)l);
        }
    }

    public SplitView(Window window, WindowView windowView, WindowView windowView2) {
        super(c, window, windowView, windowView3);
        long l = a ^ 0xF1E0DE708FEL;
        SplitView splitView = windowView3;
        WindowView windowView3 = windowView2;
        windowView2 = splitView;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[31];
        f = new String[31];
        SplitView.c();
        long l = a ^ 0x2FEF5CB069E4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("7\u009c\u00f9\u0003c\u0083\u007f\u00e3".getBytes("ISO-8859-1"));
                c = SplitView.b(byArray3).intern();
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

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 44;
            case 1 -> 22;
            case 2 -> 20;
            case 3 -> 53;
            case 4 -> 60;
            case 5 -> 1;
            case 6 -> 40;
            case 7 -> 27;
            case 8 -> 62;
            case 9 -> 30;
            case 10 -> 12;
            case 11 -> 2;
            case 12 -> 31;
            case 13 -> 19;
            case 14 -> 16;
            case 15 -> 7;
            case 16 -> 42;
            case 17 -> 14;
            case 18 -> 59;
            case 19 -> 38;
            case 20 -> 21;
            case 21 -> 15;
            case 22 -> 55;
            case 23 -> 3;
            case 24 -> 0;
            case 25 -> 37;
            case 26 -> 25;
            case 27 -> 49;
            case 28 -> 51;
            case 29 -> 33;
            case 30 -> 4;
            case 31 -> 47;
            case 32 -> 56;
            case 33 -> 6;
            case 34 -> 32;
            case 35 -> 24;
            case 36 -> 29;
            case 37 -> 23;
            case 38 -> 48;
            case 39 -> 43;
            case 40 -> 35;
            case 41 -> 50;
            case 42 -> 17;
            case 43 -> 45;
            case 44 -> 34;
            case 45 -> 61;
            case 46 -> 8;
            case 47 -> 11;
            case 48 -> 18;
            case 49 -> 5;
            case 50 -> 36;
            case 51 -> 41;
            case 52 -> 9;
            case 53 -> 46;
            case 54 -> 10;
            case 55 -> 26;
            case 56 -> 58;
            case 57 -> 28;
            case 58 -> 13;
            case 59 -> 57;
            case 60 -> 63;
            case 61 -> 39;
            case 62 -> 54;
            default -> 52;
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
        SplitView.f[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = d;
        d[0] = "]\u0011yp7\u0005A\u000b{,-\u0011Q\b0=)\u0019W\rjp$\u0000[Mk7k\u0007[\rz12^Q\fp* \u001eFMI7+\u0014]\u0014]1+\u0004W\rj";
        objectArray[1] = Double.TYPE;
        SplitView.f[1] = "java/lang/Double";
        objectArray[2] = "G%\u0001-d<[?\u0003q~(K<H`z M9\u0012-w9Ay\u0013j8>A9\u0002lag^>\u0003t8\u001eA9\u0002la\u001fA2\u0011";
        objectArray[3] = Void.TYPE;
        SplitView.f[3] = "java/lang/Void";
        objectArray[4] = "j\u0003\u0000^GFv\u0019\u0002\u0002]Rf\u001aI\u0013ZA`_\u0014\u0015AGl\u001f\u0000^fVq\u0005\u000e\u001eR";
        objectArray[5] = Boolean.TYPE;
        SplitView.f[5] = "java/lang/Boolean";
        objectArray[6] = "\be\n:Y!\u0014\u007f\bfC5\u0004|CwG=\u0002y\u0019:J$\u000e9\u0018}\u0005#\u000ey\t{\\z0~\u0003pD#/v\u0003pG1\u0015U\fgN";
        objectArray[7] = "u|uAV*ifw\u001dL>ye<\fH6\u007f`fAE/s g\u0006\n(s`v\u0000Sqlgw\u0018\n\fjb{\u001br6\u007fy";
        objectArray[8] = "a\u0016P%FVa\u0016GyJY{]GgJL|,\u0015>\u001a";
        objectArray[9] = "4LeT\u007f\u001b(Vg\be\u000f8U,\u0019a\u0007>PvTl\u001e2\u0010w\u0013#\u00192Pf\u0015z@\fWl\u001eb\u0019\rWg\rE\u000f5Zn\u001f\u007f,:Mg";
        objectArray[10] = "ZE\u0010o\u0000,QJ\u0001 a\"ZA\u0005z";
        objectArray[11] = "#];B^o?DexL8=t\u0003AH59@y\u0003\u0019$y%";
        objectArray[12] = "|\u0017/\b\u0011\u0006/Q)\u0007z\u0014(\u0013\rV\u0017\u0010\u0005\u00022X\u001a\u0013EV8W\u0002\n?\u0014iFBo\u007f\u00055H\u001c^5T8^z";
        objectArray[13] = "\u0000858w7S~37\u001c%T<\u0017fq!f!%{|^\u0000+)\u007fy$Bz8?\u001cdS&6a-.\u0002+ \u0007";
        objectArray[14] = "\u0006MZ\u007f$QU\u000b\\pOQSY&\"7\u0000\u0005H\u001c>.^?\u000fL&0^\u000eE\u001d+&8";
        objectArray[15] = "Gq\u001bU\u0005O\u00194\u0011\u0001{\u03ac}6MX\t\u000f\u001du\u0016Q\u0010w";
        objectArray[16] = "%\u0011\u0011|\u0016?vW\u0017s}9q\u0015-*\u001b:x\u0004\u0017CA7-\u0004R2L.}\u0017m";
        objectArray[17] = "\u001fL\u0013>oVSCNg\u000e\u0460\"KV&1\u0006K\u0018\u0010 >";
        objectArray[18] = "w>\u000eC\u0005*;1S\u001adxJ>\f\u0018\u0003p{;\n\u001c\r\u0011t?\f@\u0005 q9\bNd";
        objectArray[19] = "9\u0013\u000b>H\u0002u\u001cVg)\u0166\u0004\u0014N&\u0016RmG\b \u0019";
        objectArray[20] = "\u001e\u0007g\u001eQU\u0002\u001e9$C\u0002\u0000/_\u001dG\u000f\u0004\u001a%_\u0016\u001eD\u007f";
        objectArray[21] = "~_+41\\2PvmP\u04fcCXn,o\f*\u000b(*`";
        objectArray[22] = "8\u001b(\fh+$\u0002v6n|&2\u0010\u000f~q\"\u0006jM/`bc)]ui?\u0019k\fd)Z";
        objectArray[23] = "\u001b2,\u0019,o\u0016+|\n\u0013qJ/C\u0015~ag:{\u0018ws]S#\u0018-a\u001e-c\u0016c&'";
        objectArray[24] = "@`.Yd1\u0000n`\u001e]/\u0017j|B0\u0015\u0013j|K'\u0011\u001faom:)\u0002avZ]v\u0006p/M4%@v &d$\u001etu\\&u\u000f4\u0010\u001f6/\u0006ij]g>F\f*L;0\u0018=`\u001d6&~";
        objectArray[25] = "C}\u0019Y\u001d\u001b\u000frD\u0000|\u029a~zO]\u0004E\u00048\u001eLD";
        objectArray[26] = "h(%GBy6m/\u0013<\u01a5RosJN92,(CWAh9/WZp\"h\"A<";
        objectArray[27] = "'e<a\f|;|b[\n+9M\u0004b\u001a&=x~ K7}\u001d=0\u0011> g\u007fa\u0000~E";
        objectArray[28] = "\u00010SNa\u007fRvUA\n\u017a8t\u0015\u0013xnX7N\u001aa\u0016";
        objectArray[29] = ">k4o\u0004Ym-2`o_jo\u00161\u0002OG~)?\u000fL\u0007*#0\u0017U}hr!W0";
        Object[] objectArray2 = objectArray;
        objectArray[30] = ">~=\u001f\u0010-m8;\u0010{+jz\u001fA\u0016;Xg-\\\u001bD>m!X\u001e>|<0\u0018{";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = SplitView.i(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                SplitView.d[n] = clazz = Class.forName(f[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = SplitView.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = SplitView.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = SplitView.i(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = SplitView.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SplitView.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SplitView.e(clazz3, string2, clazz2)) != null) {
                    SplitView.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SplitView.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SplitView.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SplitView.j(767196280494920L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = SplitView.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = SplitView.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = SplitView.i(l, l2);
        Object object = d[n];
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
                clazz3 = SplitView.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SplitView.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SplitView.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        SplitView.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SplitView.j(767196280494920L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SplitView.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SplitView.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SplitView.j(767196280494920L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'p' || c == '\u00b5' || c == '\u00f8' || c == '\u00d5') {
                field = SplitView.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'p' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00b5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = SplitView.l(l, l2);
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

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SplitView.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/view/SplitView" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(SplitView.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

