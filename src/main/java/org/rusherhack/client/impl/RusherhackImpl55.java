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
import java.security.Key;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.impl.RusherhackImpl11;
import org.rusherhack.client.impl.Rusherhack$56;
import org.rusherhack.client.impl.RusherhackImpl24;
import org.rusherhack.client.impl.ElementBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl32;
import org.rusherhack.client.impl.Rusherhack$97;
import org.rusherhack.client.impl.PanelBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RusherhackImpl50;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u04bf<org.rusherhack.client.impl.ElementBaseImpl>, not org.rusherhack.client.impl.RusherhackImpl11 - discarding signature.
 */
public final class RusherhackImpl55
extends RusherhackImpl11 {
    private final List<ElementBaseImpl> invoke61;
    private final RusherhackImpl50 field510;
    private static final long b = RusherhackImpl47.a(3516961047059501806L, 4665381280889804634L, MethodHandles.lookup().lookupClass()).a(88346977967688L);
    private static final long f;
    private static final Object[] n;
    private static final String[] o;

    @Override
    public IFontRenderer getFontRenderer() {
        long l = b ^ 0x789FD67D8398L;
        return RusherhackImpl49.field381.invoke130().getClickGuiHandler().getFontRenderer();
    }

    @Override
    public void field557(boolean bl) {
        boolean bl2 = bl;
        RusherhackImpl55 c_F69EEA = this;
        super.field557((3 & 5) != 0);
    }

    public List<ElementBaseImpl> field418() {
        long l = b ^ 0x48B17B9DBE38L;
        return this.invoke61;
    }

    @Override
    public boolean charTyped(char c) {
        char c2 = c;
        RusherhackImpl55 c_F69EEA = this;
        return super.charTyped(c2);
    }

    @Override
    public IRenderer2D getRenderer() {
        long l = b ^ 0x4157727B9D86L;
        return RusherhackImpl49.field381.invoke130().getClickGuiHandler().getRenderer();
    }

    @Override
    public Color field61() {
        long l = b ^ 0x48A97F8B64E9L;
        return RusherhackImpl49.field381.invoke130().getClickGuiTheme().getPrimaryColor();
    }

    @Override
    public double getScale() {
        long l = b ^ 0x229E61E6EC06L;
        return RusherHackAPI.getThemeManager().getClickGuiHandler().getScale();
    }

    public RusherhackImpl55(int n) {
        super(n);
        block6: {
            boolean bl;
            long l = b ^ 0x4A8534667DDAL;
            RusherhackImpl55 c_F69EEA = elementBase2;
            RusherhackImpl55 c_F69EEA2 = c_F69EEA;
            c_F69EEA.invoke61 = new ArrayList<ElementBaseImpl>();
            RusherhackImpl55 c_F69EEA3 = c_F69EEA;
            c_F69EEA2.field510 = new RusherhackImpl50(c_F69EEA);
            Iterator<?> iterator = RusherhackImpl49.field381.invoke130().getClickGuiHandler().getElements().iterator();
            int[] nArray = RusherhackImpl24.l();
            while (true) {
                ElementBase elementBase;
                block5: {
                    if (!iterator.hasNext()) break;
                    elementBase = (ElementBase)iterator.next();
                    try {
                        try {
                            if (nArray == null) break block5;
                            bl = elementBase instanceof PanelBaseImpl;
                            if (nArray == null) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw RusherhackImpl55.a(class_1512);
                        }
                        if (!bl) continue;
                    }
                    catch (class_151 class_1513) {
                        throw RusherhackImpl55.a(class_1513);
                    }
                    elementBase = elementBase2;
                }
                ElementBase elementBase2 = (PanelBaseImpl)elementBase;
                c_F69EEA.invoke61.add(new Rusherhack$97(c_F69EEA, (PanelBaseImpl)elementBase2));
                if (nArray == null) break;
            }
            RusherhackImpl55 c_F69EEA4 = c_F69EEA;
            bl = c_F69EEA.invoke61.add(new Rusherhack$56(c_F69EEA4, c_F69EEA4));
        }
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4;
        block10: {
            int n5;
            block11: {
                long l = b ^ 0xE4F7ED8053EL;
                int[] nArray = RusherhackImpl24.l();
                int n6 = n3;
                RusherhackImpl55 c_F69EEA = this;
                try {
                    try {
                        try {
                            try {
                                n4 = n;
                                n5 = (int)f;
                                if (nArray == null) break block10;
                                if (n4 == n5) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw RusherhackImpl55.a(class_1512);
                            }
                            n4 = n6 & 2;
                            if (nArray == null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw RusherhackImpl55.a(class_1513);
                        }
                        if (n4 != 0) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw RusherhackImpl55.a(class_1514);
                    }
                    c_F69EEA.invoke74();
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1515) {
                    throw RusherhackImpl55.a(class_1515);
                }
            }
            n4 = 0;
            n5 = 1;
        }
        return n4 != 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void invoke74() {
        block5: {
            PanelHandlerBase<?> panelHandlerBase;
            RusherhackImpl55 c_F69EEA;
            block4: {
                PanelHandlerBase<?> panelHandlerBase2;
                long l = b ^ 0xDD26AEB8F3L;
                int[] nArray = RusherhackImpl24.l();
                c_F69EEA = this;
                panelHandlerBase = panelHandlerBase2 = RusherhackImpl49.field381.invoke130().getClickGuiHandler();
                try {
                    try {
                        if (nArray == null) break block4;
                        if (!(panelHandlerBase instanceof RusherhackImpl32)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl55.a(class_1512);
                    }
                    panelHandlerBase = panelHandlerBase2;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl55.a(class_1513);
                }
            }
            ((RusherhackImpl32)panelHandlerBase).field445(c_F69EEA.field510);
            c_F69EEA.field510.invoke123((2 ^ 3) != 0);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        n = new Object[46];
        o = new String[46];
        RusherhackImpl55.c();
        long l = b ^ 0x6D833E2322F3L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -7116630482906967267L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (o[n3] != null) {
            return n3;
        }
        Object object = RusherhackImpl55.n[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 12;
            case 1 -> 44;
            case 2 -> 0;
            case 3 -> 8;
            case 4 -> 26;
            case 5 -> 43;
            case 6 -> 62;
            case 7 -> 38;
            case 8 -> 33;
            case 9 -> 45;
            case 10 -> 30;
            case 11 -> 13;
            case 12 -> 20;
            case 13 -> 34;
            case 14 -> 29;
            case 15 -> 56;
            case 16 -> 17;
            case 17 -> 31;
            case 18 -> 40;
            case 19 -> 18;
            case 20 -> 16;
            case 21 -> 37;
            case 22 -> 21;
            case 23 -> 63;
            case 24 -> 5;
            case 25 -> 60;
            case 26 -> 6;
            case 27 -> 52;
            case 28 -> 1;
            case 29 -> 32;
            case 30 -> 51;
            case 31 -> 57;
            case 32 -> 55;
            case 33 -> 19;
            case 34 -> 22;
            case 35 -> 41;
            case 36 -> 4;
            case 37 -> 50;
            case 38 -> 36;
            case 39 -> 3;
            case 40 -> 35;
            case 41 -> 49;
            case 42 -> 61;
            case 43 -> 2;
            case 44 -> 48;
            case 45 -> 47;
            case 46 -> 9;
            case 47 -> 14;
            case 48 -> 27;
            case 49 -> 46;
            case 50 -> 42;
            case 51 -> 54;
            case 52 -> 39;
            case 53 -> 59;
            case 54 -> 25;
            case 55 -> 53;
            case 56 -> 28;
            case 57 -> 10;
            case 58 -> 15;
            case 59 -> 58;
            case 60 -> 23;
            case 61 -> 7;
            case 62 -> 11;
            default -> 24;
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
        RusherhackImpl55.o[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = n;
        n[0] = "\u001d%\u0005U'G\u0001?\u0007\t=S\u0011<L\u00189[\u00179\u0016U4B\u001by\u0010\u001e;V\u0017%L2\u0007W\u001c3\u0007\t4P\u001e2P?";
        objectArray[1] = "3\u0017\u0015\u001d\u0005o/\r\u0017A\u001f{?\u000e\\P\u001bs9\u000b\u0006\u001d\u0016j5K\u0000V\u0019~9\u0017\\z%\u007f2\u0001\u0017A\u0012hn!";
        objectArray[2] = "\u001e\u001e\u0000\u001cU\u0018\u0002\u0004\u0002@O\f\u0012\u0007IQK\u0004\u0014\u0002\u0013\u001c\u0478";
        objectArray[3] = "-\u0010-;\u0004%1\n/g\u001e1!\tdv\u001a9'\f>;\u001f=2\u000ed\u04b5";
        objectArray[4] = "(\u00198\u001cXi4\u0003:@B}$\u0000qQFu\"\u0005+\u001cKl.E*[\u0004l&\u0005:^\u0004L&\u0005:^b})\u000f3WX^&\u0018:";
        objectArray[5] = "}[%\u001f\u0007naA'C\u001dzqBlR\u0019rwG6\u001f\u0014k{\u00077X[ozL/T[RFA'\\\u0010";
        objectArray[6] = "W\u000b6I}yJ\u001enk<tR\u0018";
        objectArray[7] = "\u0010\u0014|`\u0017I\f\u000e~<\r]\u001c\r5-\tU\u001a\bo`\fQ\u000f\n5\u0080";
        objectArray[8] = "\u001a\n3\u001a\u0004\u000f\u0006\u00101F\u001e\u001b\u0016\u0013zW\u001a\u0013\u0010\u0016 \u001a\u001f\u0017\u0005\u0014z\u04c6";
        objectArray[9] = Void.TYPE;
        RusherhackImpl55.o[9] = "java/lang/Void";
        objectArray[10] = "Ik\u000b\u0000\u0006\u007fUq\t\\\u001ckErBM\u0018cCw\u0018\u0000\u001dgVuB\u02a0";
        objectArray[11] = "sEC=s\u001asETa\u007f\u0015i\u000eT\u007f\u007f\u0000n\u007f\u0006&/";
        objectArray[12] = "{]M?]]gGOcGIwD\u0004rCAqA^?FEdC\u0004\u01ff";
        objectArray[13] = Boolean.TYPE;
        RusherhackImpl55.o[13] = "java/lang/Boolean";
        objectArray[14] = "\u00026\u001fGSG\u001e,\u001d\u001bIS\u000e/V\nM[\b*\fGH_\u001d(V\u0401";
        objectArray[15] = "\u0019.";
        objectArray[16] = "{,QA\u00027g6S\u001d\u0018#w5\u0018\f\u001c+q0BA\u00112}pC\u0006^\u0007x;[\n\u001e6\\?X\u000b\u001c'f\u001cW\u001c\u0015";
        objectArray[17] = Float.TYPE;
        RusherhackImpl55.o[17] = "java/lang/Float";
        objectArray[18] = "\u0005\u0019VKn \u0019\u0003T\u0017t4\t\u0000\u001f\u0006p<\u000f\u0005EK}%\u0003ED\f2!\u0002\u000e\\\u00002\u001c>\u0003T\by\u0018\u000b\u0005P\u0002y'";
        objectArray[19] = "RN{UVPNTy\tLD^W2\u0018HLXRhUEUT\u0012N\u000eWMXNT\u001aGN|lU";
        objectArray[20] = "lF5aaLp\\7={X`_|,\u007fPfZ&arIj\u001a *}]fF|)|Ww\u001a\u001b\t|Wwf7!w\\qQ ";
        objectArray[21] = "aT \u0014,)\u007f\\:[N5xA";
        objectArray[22] = "kp\u0002_O3`\u007f\u0013\u0010.=kt\u0017J";
        objectArray[23] = "\rc=|&Y\u0013k'3AX\u0002p*ig^";
        objectArray[24] = ")\rlD\u0002w \u000bj=\u0016v8:y[\u0015v>\rn=@! \u001dm\f\u001bw;\u000e\u0014";
        objectArray[25] = "\bC\u001dz]6PN\u001f?l\u04714\u0003\u001f)\u0001\"H\u0006]y\\Z\n\\\\%\u000f!V^\u00028l";
        objectArray[26] = "\u000f\n&q(<^\u000ft1\u0012h\b\u000e\u001f${c\br/wjj\u0002C.(cye";
        objectArray[27] = "\u0001#\u001c[TnR8\u0011Q9:V/?VT0V5\u000eI98Xn\rH\u0002m\u00069\u00122";
        objectArray[28] = "\u0019\u0016]\u0010\"7\u0011X^_B\u0574 SO\u0019:7\u001c\u0006]\u0007#K";
        objectArray[29] = "C7V^x\u0003\u0016i\u0001A\u0002QB8kO3W\u0013*TNmD\u0014TZEkX\u0013dS\u001drU.";
        objectArray[30] = "'R2U\u0012ga\u001c2V/4q\\\fSN>uZ%bH?{ZT\u0015\u001fdsN4J_6n ";
        objectArray[31] = "!1{\u000f*Jx1g]P\u02a8\u001ec`\t/Y%6>^0";
        objectArray[32] = "Qh\"m4\b\bh>?N\u03d9ni8g.\u0002\u00155:93a";
        objectArray[33] = "@\u0006\u0017\t M\u0015\u0014\t\u0010\\\u001e\u0017\u001a'\u0015=\u001a\u0019)\u0011\u0010\u0000\u0011\u0017\u0003\u0001qg\u0003\u001c\u001aQM!M\u001c\u0019l";
        objectArray[34] = "(Bc~a.qB\u007f,\u001b.\u0017B|8j&,C'tgG(\u001af4z|)A*9\u001b";
        objectArray[35] = "ZEX0[)ND\u0002p`,XY\u0018\t\u000e{Z\u0014\u001a6\u000f%I\u0013d";
        objectArray[36] = "\f/H.\u0013[U/T|i\u049e3 @oU\\Q!Av\r";
        objectArray[37] = "UE[+\u00016\u000e\u0019\f-m7SY}u\f3]jKp-1XIR|\u0017X\u0004UXx\u0000cWNUrm";
        objectArray[38] = "#\u0003W\u000bik&A\u0007V\u0011\u051c\u001e@_\u000fq*.I\u0007\u0016|\u0017 \u0013\n\u0006rl|\u0011T\u001b\u0011";
        objectArray[39] = "{?!@yE.av_\u0003\u001fj1fV\u007f\u0019l\\sS?G-?gRe\u0007\u0016";
        objectArray[40] = "Z\\_F3\u0006X\u000b\r\u001a\u0003\u0003[N<\u001dn\t[w\t\u001bj\u0003[H`\u0016c\u0001\f^\u000eM?V\n2";
        objectArray[41] = "l'\u0010zz&x&J:A%j0j.19\u0003zH*!x3s\u00103,E";
        objectArray[42] = "\u0006PUgYeSBK~%6QLe{D2_\u007fS~e0Z\\Jr_Y\u0006@@vHbU[M|%";
        objectArray[43] = "K]/,I}C\u0013,c)\u03c9r\u001b\",[a\u000e\u0013l/\u0014";
        objectArray[44] = "S_1N`\u001c\u000e[e^\r\u001ebKvFvB\u001c@mRnz";
        Object[] objectArray2 = objectArray;
        objectArray[45] = "\u007f3_k_\u0002,(Ra2V(?\u007feTE\u001f.Wn_C(91o\u000bV:)\u0000fCY+C";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl55.m(l, l2);
            object = RusherhackImpl55.n[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl55.n[n] = clazz = Class.forName(o[n]);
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
        Field field = RusherhackImpl55.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl55.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = RusherhackImpl55.m(l, l2);
        Object object = RusherhackImpl55.n[n];
        if (object instanceof String) {
            String string = o[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl55.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl55.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl55.g(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl55.n[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl55.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl55.n[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl55.n(1550055936707606L, 0L);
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
        Method method = RusherhackImpl55.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl55.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = RusherhackImpl55.m(l, l2);
        Object object = RusherhackImpl55.n[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = o[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl55.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl55.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl55.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl55.n[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl55.n(1550055936707606L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl55.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl55.n[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl55.n(1550055936707606L, 0L);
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
            if (c == '\u00ed' || c == 'e' || c == 'R' || c == '\u00d1') {
                field = RusherhackImpl55.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'R' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl55.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00db' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl55.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl55" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl55.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

