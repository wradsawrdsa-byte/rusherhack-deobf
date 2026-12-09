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
import java.util.Iterator;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.RusherhackImpl;
import org.rusherhack.client.impl.GlobalsImpl8;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl22
extends RusherhackImpl {
    private final Window field158;
    private static final long b = RusherhackImpl47.a(2253508099236993837L, 218218588531110644L, MethodHandles.lookup().lookupClass()).a(136104740444671L);
    private static final Object[] h = new Object[50];
    private static final String[] i = new String[50];

    @Override
    public void method_16014(double d, double d2) {
        long l = b ^ 0x7AE61F93E6DDL;
        super.method_16014(d, d2);
        RusherhackImpl49.field381.invoke130().getWindowHandler().mouseMoved(d, d2);
    }

    @Override
    public boolean method_25406(class_11909 class_119092) {
        long l = b ^ 0x78ED94223788L;
        RusherhackImpl22 c_6A1E03 = this;
        class_11909 class_119093 = class_119092;
        double d = class_119093.comp_4798();
        double d2 = class_119093.comp_4799();
        int n = class_119093.method_74245();
        super.method_25406(class_119092);
        RusherhackImpl49.field381.invoke130().getWindowHandler().mouseReleased(d, d2, n);
        return (2 ^ 3) != 0;
    }

    @Override
    public boolean method_25404(class_11908 class_119082) {
        boolean bl;
        block5: {
            RusherhackImpl22 c_6A1E03;
            block6: {
                long l = b ^ 0x6C3A0DFB433FL;
                c_6A1E03 = this;
                class_11908 class_119083 = class_119082;
                int n = class_119083.comp_4795();
                int n2 = class_119083.comp_4796();
                int n3 = class_119083.comp_4797();
                int n4 = GlobalsImpl8.field418();
                try {
                    try {
                        bl = RusherhackImpl49.field381.invoke130().getWindowHandler().keyTyped(n, n2, n3);
                        if (n4 == 0) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl22.b(class_1512);
                    }
                    return (3 >> 1) != 0;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl22.b(class_1513);
                }
            }
            bl = super.method_25404(class_119082);
        }
        return bl;
    }

    @Override
    public boolean method_25402(class_11909 class_119092, boolean bl) {
        Iterator<Window> iterator;
        long l = b ^ 0x1C04F44E99B9L;
        boolean bl2 = bl;
        RusherhackImpl22 c_6A1E03 = this;
        class_11909 class_119093 = class_119092;
        double d = class_119093.comp_4798();
        double d2 = class_119093.comp_4799();
        int n = class_119093.method_74245();
        boolean bl3 = super.method_25402(class_119092, bl2);
        if (!bl3) {
            WindowHandlerBase windowHandlerBase = RusherhackImpl49.field381.invoke130().getWindowHandler();
            windowHandlerBase.mouseClicked(d, d2, n);
            return bl3;
        }
        Iterator<Window> iterator2 = iterator = RusherhackImpl49.field381.invoke15().getVisibleWindows().iterator();
        try {
            while (true) {
                if (iterator2.hasNext()) {
                    iterator.next().setFocused((5 >> 3) != 0);
                    iterator2 = iterator;
                    continue;
                }
                break;
            }
        }
        catch (class_151 class_1512) {
            throw RusherhackImpl22.b(class_1512);
        }
        return bl3;
    }

    @Override
    public boolean method_25401(double d, double d2, double d3, double d4) {
        boolean bl;
        block5: {
            boolean bl2;
            block6: {
                long l = b ^ 0x438001A4AD25L;
                bl2 = super.method_25401(d, d2, d3, d4);
                int n = GlobalsImpl8.field418();
                try {
                    try {
                        bl = RusherhackImpl49.field381.invoke130().getWindowHandler().mouseScrolled(d, d2, d4);
                        if (n == 0) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl22.b(class_1512);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl22.b(class_1513);
                }
            }
            bl = bl2;
        }
        return bl;
    }

    public Window field43() {
        long l = b ^ 0x2D73E24AFA27L;
        return this.field158;
    }

    @Override
    public void method_25393() {
        long l = b ^ 0x60CA6BBFEABL;
        RusherhackImpl49.field381.invoke130().getWindowHandler().tick();
        super.method_25393();
    }

    @Override
    public void method_25419() {
        long l = b ^ 0x2CCA30B43EC9L;
        RusherhackImpl22 c_6A1E03 = this;
        super.method_25419();
        c_6A1E03.field158.onClose();
        this.method_25406(new class_11909(0.0, 0.0, new class_11910(3 ^ 3, 3 & 4)));
    }

    @Override
    public boolean method_25400(class_11905 class_119052) {
        long l = b ^ 0x36EC997A8578L;
        RusherhackImpl22 c_6A1E03 = this;
        char c = (char)class_119052.comp_4793();
        RusherhackImpl49.field381.invoke130().getWindowHandler().charTyped(c);
        return super.method_25400(class_119052);
    }

    @Override
    public void method_25426() {
        super.method_25426();
    }

    public RusherhackImpl22(Window object, class_437 class_4372) {
        RusherhackImpl22 c_6A1E03 = object2;
        Object object2 = object;
        object = c_6A1E03;
        ((RusherhackImpl22)object).field158 = object2;
    }

    @Override
    public boolean method_25421() {
        return (3 & 4) != 0;
    }

    @Override
    public void method_25394(class_332 class_3322, int n, int n2, float f) {
        long l = b ^ 0x403667E54B8CL;
        RusherhackImpl22 c_6A1E03 = callSite;
        super.method_25394(class_3322, n, n2, f);
        CallSite callSite = RusherhackImpl22.c("j", (Object)RusherhackImpl22.c("\u00de", (long)5201289183938530051L, (long)l), (long)5197410963097138633L, (long)l).getWindowHandler();
        callSite.render(new RenderContext(class_3322, f), n, n2);
    }

    static {
        RusherhackImpl22.b();
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 35;
            case 1 -> 20;
            case 2 -> 11;
            case 3 -> 6;
            case 4 -> 19;
            case 5 -> 31;
            case 6 -> 50;
            case 7 -> 57;
            case 8 -> 41;
            case 9 -> 12;
            case 10 -> 42;
            case 11 -> 63;
            case 12 -> 32;
            case 13 -> 53;
            case 14 -> 0;
            case 15 -> 51;
            case 16 -> 44;
            case 17 -> 37;
            case 18 -> 30;
            case 19 -> 14;
            case 20 -> 28;
            case 21 -> 22;
            case 22 -> 26;
            case 23 -> 10;
            case 24 -> 17;
            case 25 -> 15;
            case 26 -> 1;
            case 27 -> 43;
            case 28 -> 2;
            case 29 -> 40;
            case 30 -> 7;
            case 31 -> 3;
            case 32 -> 38;
            case 33 -> 9;
            case 34 -> 45;
            case 35 -> 54;
            case 36 -> 46;
            case 37 -> 59;
            case 38 -> 60;
            case 39 -> 62;
            case 40 -> 8;
            case 41 -> 55;
            case 42 -> 61;
            case 43 -> 48;
            case 44 -> 56;
            case 45 -> 39;
            case 46 -> 36;
            case 47 -> 16;
            case 48 -> 33;
            case 49 -> 4;
            case 50 -> 58;
            case 51 -> 21;
            case 52 -> 23;
            case 53 -> 29;
            case 54 -> 27;
            case 55 -> 34;
            case 56 -> 5;
            case 57 -> 52;
            case 58 -> 13;
            case 59 -> 25;
            case 60 -> 49;
            case 61 -> 24;
            case 62 -> 18;
            default -> 47;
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
        RusherhackImpl22.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] = "iyPaLUucR=VAe`\u0019,RIceCa\u0461";
        objectArray[1] = "$\u001b%4Xt8\u0001'hB`(\u0002lyFh.\u000764Cl;\u0005l\u04ba";
        objectArray[2] = "\\$NH\u0017[@>L\u0014\rOP=\u0007\u0005\tGV8]H\u0004^Zx\\\u000fKYZ8M\t\u0012\u0000d?G\u0002\nY{7G\u0002\tKA\u0014H\u0015\u0000";
        objectArray[3] = Void.TYPE;
        RusherhackImpl22.i[3] = "java/lang/Void";
        objectArray[4] = "j_\u0003LR5vE\u0001\u0010H!fFJ\u0001L)`C\u0010LA0l\u0003\u0002\u0007A4p_\u0001LW)kI\u000b\u0015\u000e\u0017lC\u0000\rW";
        objectArray[5] = "De<9N\u0006X\u007f>eT\u0012H|utP\u001aNy/9U\u001e[{ue";
        objectArray[6] = "p\u007fDI\u0004\u000bp\u007fS\u0015\b\u0004j4S\u000b\b\u0011mE\u0001VPR'";
        objectArray[7] = Boolean.TYPE;
        RusherhackImpl22.i[7] = "java/lang/Boolean";
        objectArray[8] = "i#Rc\u001d\u0004i#E?\u0011\u000bshE!\u0011\u001et\u0019\u0017|I]2";
        objectArray[9] = Integer.TYPE;
        RusherhackImpl22.i[9] = "java/lang/Integer";
        objectArray[10] = Character.TYPE;
        RusherhackImpl22.i[10] = "java/lang/Character";
        objectArray[11] = Double.TYPE;
        RusherhackImpl22.i[11] = "java/lang/Double";
        objectArray[12] = "X>f8\u0012bD$dd\bvT'/u\f~R\"u8\u0001g^bt\u007fNR[)ls\u000ec\u007f-or\frE\u000e`e\u0005";
        objectArray[13] = "jNy\"#\u0016vT{~9\u0002fW0o=\n`Rj\"0\u0013l\u0012li?\u0007`N0^4\raYlO>\rqYfx";
        objectArray[14] = "<IA\u000e[\u000b<IVRW\u0004&\u0002VLW\u0011!s\u0004\u0015\u0007";
        objectArray[15] = "e\u0002G<)\u0002y\u0018E`3\u0016i\u001b\u000eq7\u001eo\u001eT<2\u001az\u001c\u000e\u0101";
        objectArray[16] = "9ZrfR!%@p:H55C;+L=3FafI9&D;\u01b9";
        objectArray[17] = "&\u001d\u000bk\f\u00138\u0015\u0011$n\u000f?\b";
        objectArray[18] = "wWNvywi_T9\u001evxDYc8p";
        objectArray[19] = "\u0000?\u0017z#!\u000b0\u00065B/\u0000;\u0002o";
        objectArray[20] = "\u0007]JKDr\u0007]]\u0017H}\u001d\u0016]\tHh\u001ag\u000fT\u0010+Q";
        objectArray[21] = "RL#\"g>X\n>6\u000biX\u0013!\b7=\u000eIYam~O\u0010&%b?Ov";
        objectArray[22] = "\u00187fqL>\\t&&+%#!%s\u0016rX.r\"ZOJvv#\u00164E!'o+";
        objectArray[23] = "k\u0007{\u0000\r'=\u0002q~\u0553]nFs\u0001V>m\u0001a\u0007l";
        objectArray[24] = "\u007f3\u007fDl8 #eN\fe\"\u0014}RwoDec\u0004r2\":kDa\u0002";
        objectArray[25] = "\u0007V\u001cZs\u0011\u0001M\u001b\u0002L\u001c\u0001A]e \u0006\tX^T2\u0016\u0000V!";
        objectArray[26] = "DI+\u0015\u0000\u000f\u0012L!k\u0170u\u0012M>P\u001a\u0010\u001cV Sa";
        objectArray[27] = "\u0019b.q:\f\u001a%<w\u0000\u0000M#\u001eof\u0003G \u0001gf\u0003D2;\u000e9\bD21o:\u0014\u001c&A";
        objectArray[28] = "!\bL\u000f\u001eZd\tS\u0016$\fzST&\u0018X,\u0006,A\u0014\u001cp\r\u0015\u0003X\u0002c6";
        objectArray[29] = "v9,\u0006J6!:l[r#!;(\u000e7!8+?cBv=+hZ\u0000:#8SSB=+}j\u0011\u000e#8Fi\u0019C8v 6\u0011\u0003+F";
        objectArray[30] = "q\u0015\fXe%5VL\u000f\u00021'\u0016\u0011Pn\u0003pWM\u000f<TvT\u0011I8i3U\u000eP\u0002h8\u0017MGx/'\u0015H7";
        objectArray[31] = "[\u001dH(K*\\\u001d\u0010{4;LO\f#H=J\"\u001d-\te\u000fI\u001b6\u000e=0";
        objectArray[32] = "y\u0007AqMM.\u0004\u0001,uG$\u001eRy\u000f=xHS\u007f\u0005Y6\u0017S-u\ry\u0003S/LO5\u001d@\u0014E\r2\u0015\u0005-\u0007A,\u0006>.\u000f\f7HXq\u0007L$x";
        objectArray[33] = "~\u0003I_\u000eux\u0018N\u00071~|\u001f2\rAb\u0015X\u0006\u001d\rno\u001f\u0019\u001f\b\u001e";
        objectArray[34] = "\u0015,);t&J<31\u0014gC<\u0001-\u007faU-#J(nS|?0oqQyOpn-Pp)/fmC@";
        objectArray[35] = "]C\\\u007f\u001aE^_\u0004kjX\u0005O[\u0012P^UZ\bt\u000fV\u0015I8";
        objectArray[36] = "jOj*\u00183dTt)c9mKFp\u00187jSuN\u00020lPgjc=?\tzn\u0013:?Q)\u0011";
        objectArray[37] = "\u0004k;q1o\u000e-&e]8\u000e49[alXlA2;/\u00197>v4n\u0019Q";
        objectArray[38] = "8(9s1v})&j\u000b cs!Z7t5'Y=;0i-`\u007fw.z\u0016";
        objectArray[39] = "DNh=G8\u0013M(`\u007f-\u0013Ll54,\u0015Zt5\u0013HD\u0001l5Dq\u0006Mr&\u007fxDJzcF:\bTiXA.\bAq'\u0005!IA\u0017d\r5HAm#\u00127M1";
        objectArray[40] = "&.\u0010\u0000g(q-P]_=q,\u0014\b\u00043l6\u000b\u000124\u0016a_\u001e2c/#\u0013\u0000!X&a\u0014\bdad-\n\u001b_h&*\u0002^f*j4\u0011ec*km\u001f\u001f$5iho";
        objectArray[41] = "hX[A\u0010 iCS\fv$2C\u0012*Jpd\u001djC\u00103%@\u0015\u0007\u001fr%&";
        objectArray[42] = "\u0007\u0014VIFB\u0004\b\u000e]6H^\u001aHxG[S\u001f2\u001bTM\u0007\u001d\u000e\u0019YZYs\u000eVK\u001fN\tIII\u001a>";
        objectArray[43] = "\u0019\u001aIzY\u001c\r\u0002\fw<\u03d1pF\u0010dLJ\u000f\u0002\u001f%L,";
        objectArray[44] = "A#\u0013\u0005w\r\u0016 SXO\u0018\u0016!\u0017\r\u0015\u0010\u00151\u0005\u001b\"\u0011ql\\\u001b\"FH.\u0010\u00051}Al\u0017\rtD\u0003 \t\u001eOC\u0017 \u001c\u00060\u0007\u0018a\u001c`u\u0007@\"\\\u0006*\u000f\u00001l";
        objectArray[45] = "cFO4\u0018ji\u0000R t=i\u0019M\u001eHi?B5w\u0012*~\u001aJ3\u001dk~|";
        objectArray[46] = "\u0006&U'0\u000bP#_Y\u0399q\u0006&U'0\u000bP#_";
        objectArray[47] = "8=%\"\u0010:}<:;*bi\u007f%;FP;?\u007f`\u0017\u0007:e9,Lx~jx,*";
        objectArray[48] = "8P\u001c\rMr;LD\u0019=plF$\u0011E~m7F\u0006AcgH\u0002\t\u0000c\u0001\t\u001e\u001cMu~M\u0011]M\u0013?Q\u0004\u0010[l{^E\u0010=/sJD\u0010GhlHA`";
        Object[] objectArray2 = objectArray;
        objectArray[49] = "\f<|:\u0002dH\u007f<me\u01887xm3\u0014u\r'})\u001e";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl22.e(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl22.h[n] = clazz = Class.forName(i[n]);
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
        Field field = RusherhackImpl22.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl22.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = RusherhackImpl22.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl22.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl22.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl22.c(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl22.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl22.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl22.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl22.f(1403839354936956L, 0L);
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
        Method method = RusherhackImpl22.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl22.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = RusherhackImpl22.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl22.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl22.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl22.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl22.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl22.f(1403839354936956L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl22.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl22.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl22.f(1403839354936956L, 0L);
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
            if (c == '\u00a3' || c == 'T' || c == '\u00de' || c == '\u00ea') {
                field = RusherhackImpl22.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl22.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'j' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl22.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl22" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl22.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

