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
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.PanelItemBaseImpl;
import org.rusherhack.client.impl.ResizeableWindow$2;
import org.rusherhack.client.impl.RusherhackImpl8;
import org.rusherhack.client.impl.RusherhackImpl28;
import org.rusherhack.client.impl.RusherhackImpl41;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.OptionSetting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$80
extends PanelItemBaseImpl {
    public final /* synthetic */ RusherhackImpl8 field485;
    private String[] field496;
    private static final long c = RusherhackImpl47.a(-6565864867534809005L, -8072390025987794099L, MethodHandles.lookup().lookupClass()).a(235705468218121L);
    private static final long g;
    private static final Object[] h;
    private static final String[] i;

    private String field53() {
        String string;
        block8: {
            String string2;
            block11: {
                PanelItemBaseImpl c_007646;
                block9: {
                    block10: {
                        boolean bl;
                        block7: {
                            long l = c ^ 0x2071DDD61CB6L;
                            Rusherhack$80 c_75DDD5 = this;
                            string = "";
                            bl = ResizeableWindow$2.invoke86();
                            c_007646 = this = c_75DDD5.field485.string20;
                            try {
                                if (!bl) break block7;
                                if (c_007646 == null) break block8;
                            }
                            catch (class_151 class_1512) {
                                throw Rusherhack$80.a(class_1512);
                            }
                            c_007646 = this;
                        }
                        try {
                            try {
                                if (!bl) break block9;
                                if (((RusherhackImpl28)c_007646).field490()) {
                                }
                                break block10;
                            }
                            catch (class_151 class_1513) {
                                throw Rusherhack$80.a(class_1513);
                            }
                            string2 = ((RusherhackImpl28)this).field365();
                            break block11;
                        }
                        catch (class_151 class_1514) {
                            throw Rusherhack$80.a(class_1514);
                        }
                    }
                    c_007646 = this;
                }
                string2 = ((StringSetting)((RusherhackImpl41)c_007646).field613()).getDisplayValue();
            }
            string = string2;
        }
        return string;
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        Object object;
        block13: {
            Rusherhack$80 c_75DDD5;
            block14: {
                long l = c ^ 0x6B4CC131DDE8L;
                CallSite callSite = Rusherhack$80.a("\u00f6", (long)-2779246572606280412L, (long)l);
                c_75DDD5 = this;
                try {
                    object = Rusherhack$80.a("k", (Object)c_75DDD5, (double)d, (double)d2, (long)-2780381804128849627L, (long)l);
                    if (callSite != false) break block13;
                    if (object == false) break block14;
                }
                catch (class_151 class_1512) {
                    throw (Throwable)Rusherhack$80.a("\u00f6", (Object)class_1512, (long)-2778174391213631407L, (long)l);
                }
                Rusherhack$80 c_75DDD52 = c_75DDD5;
                reference var9_8 = Rusherhack$80.a("k", (Object)c_75DDD52, (long)-2778393095665210219L, (long)l).getFontRenderer().getFontHeight() + 1.0;
                double d3 = 0.0;
                CallSite callSite2 = Rusherhack$80.a("l", (Object)c_75DDD52, (long)-2777812636160587490L, (long)l);
                int n2 = ((CallSite)callSite2).length;
                int n3 = 2 & 5;
                object = n3;
                int n4 = n3;
                while (object < n2) {
                    block15: {
                        CallSite callSite3 = callSite2[n4];
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            double d4 = d2 - (Rusherhack$80.a("k", (Object)c_75DDD5, (long)-2780029173267627572L, (long)l) + d3);
                                            object = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                                            if (callSite != false) break block13;
                                            if (callSite != false) continue;
                                        }
                                        catch (class_151 class_1513) {
                                            throw (Throwable)Rusherhack$80.a("\u00f6", (Object)class_1513, (long)-2778174391213631407L, (long)l);
                                        }
                                        if (object < 0) break block15;
                                    }
                                    catch (class_151 class_1514) {
                                        throw (Throwable)Rusherhack$80.a("\u00f6", (Object)class_1514, (long)-2778174391213631407L, (long)l);
                                    }
                                    double d5 = d2 - (Rusherhack$80.a("k", (Object)c_75DDD5, (long)-2780029173267627572L, (long)l) + d3 + var9_8);
                                    object = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                                    if (callSite != false) continue;
                                }
                                catch (class_151 class_1515) {
                                    throw (Throwable)Rusherhack$80.a("\u00f6", (Object)class_1515, (long)-2778174391213631407L, (long)l);
                                }
                                if (object > 0) break block15;
                            }
                            catch (class_151 class_1516) {
                                throw (Throwable)Rusherhack$80.a("\u00f6", (Object)class_1516, (long)-2778174391213631407L, (long)l);
                            }
                            boolean bl = (3 >> 1) != 0;
                            Rusherhack$80.a("\u00f6", (Object)Rusherhack$80.a("l", (Object)c_75DDD5, (long)-2777123213806628355L, (long)l), (long)-2778906422912428151L, (long)l).parseValue(callSite3, bl);
                            return bl;
                        }
                        catch (class_151 class_1517) {
                            throw (Throwable)Rusherhack$80.a("\u00f6", (Object)class_1517, (long)-2778174391213631407L, (long)l);
                        }
                    }
                    d3 += var9_8;
                    object = ++n4;
                }
            }
            object = super.mouseClicked(d, d2, n);
        }
        return (boolean)object;
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public Rusherhack$80(RusherhackImpl8 c_2BDEC8, PanelBase panelBase, PanelItemBaseImpl c_007646) {
        long l = c ^ 0x65CD5014642L;
        Rusherhack$80 c_75DDD5 = c_0076462;
        PanelItemBaseImpl c_0076462 = c_007646;
        c_007646 = c_75DDD5;
        ((Rusherhack$80)c_007646).field485 = c_2BDEC8;
        c_007646(panelBase, c_0076462);
        ((Rusherhack$80)c_007646).field496 = new String[3 ^ 3];
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void render(RenderContext var1_1, double var2_2, double var4_4) {

    }
    @Override
    public double getHeight(boolean bl) {
        Rusherhack$80 c_75DDD5;
        long l = c ^ 0x3B4B0C0A7FD9L;
        boolean bl2 = bl;
        Rusherhack$80 c_75DDD52 = c_75DDD5 = this;
        double d = c_75DDD52.getPanel().getFontRenderer().getFontHeight() + 1.0;
        return (double)c_75DDD52.field496.length * d + 3.0;
    }

    public String[] field142(String string) {
        block21: {
            Object object2;
            block20: {
                boolean bl;
                block18: {
                    Rusherhack$80 c_75DDD5;
                    boolean bl2;
                    block19: {
                        block16: {
                            Object object3;
                            block17: {
                                long l = c ^ 0x1483CE227B66L;
                                bl2 = ResizeableWindow$2.invoke19();
                                c_75DDD5 = object3;
                                object3 = RusherhackImpl8.string140(c_75DDD5.field485);
                                try {
                                    try {
                                        bl = object3 instanceof EnumSetting;
                                        if (bl2) break block16;
                                        if (bl) {
                                        }
                                        break block17;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Rusherhack$80.a(class_1512);
                                    }
                                    return ((EnumSetting)object3).getOptions((5 >> 2) != 0);
                                }
                                catch (class_151 class_1513) {
                                    throw Rusherhack$80.a(class_1513);
                                }
                            }
                            object3 = RusherhackImpl8.invoke126(c_75DDD5.field485);
                            bl = object3 instanceof StringSetting;
                        }
                        try {
                            try {
                                if (bl2) break block18;
                                if (bl) {
                                }
                                break block19;
                            }
                            catch (class_151 class_1514) {
                                throw Rusherhack$80.a(class_1514);
                            }
                            return (String[])((StringSetting)object3).getOptions().stream().filter(string2 -> {
                                long l = c ^ 0x2FF0C0A9CD06L;
                                String string3 = string;
                                string = string2;
                                string2 = string3;
                                return string.toLowerCase().contains(string2.toLowerCase());
                            }).toArray(String[]::new);
                        }
                        catch (class_151 class_1515) {
                            throw Rusherhack$80.a(class_1515);
                        }
                    }
                    object2 = object3 = RusherhackImpl8.field532(c_75DDD5.field485);
                    try {
                        if (bl2) break block20;
                        bl = object2 instanceof OptionSetting;
                    }
                    catch (class_151 class_1516) {
                        throw Rusherhack$80.a(class_1516);
                    }
                }
                if (!bl) break block21;
                object2 = object3;
            }
            return (String[])((OptionSetting)object2).getOptions().stream().filter(object -> object instanceof INamed).filter(object -> {
                boolean bl;
                block11: {
                    block12: {
                        boolean bl2;
                        block9: {
                            long l = c ^ 0x554503A3115BL;
                            boolean bl3 = ResizeableWindow$2.invoke19();
                            try {
                                block10: {
                                    try {
                                        try {
                                            try {
                                                bl2 = object instanceof IHideable;
                                                if (bl3) break block9;
                                                if (bl2) {
                                                }
                                                break block10;
                                            }
                                            catch (class_151 class_1512) {
                                                throw Rusherhack$80.a(class_1512);
                                            }
                                            bl = ((IHideable)object).isHidden();
                                            if (bl3) break block11;
                                        }
                                        catch (class_151 class_1513) {
                                            throw Rusherhack$80.a(class_1513);
                                        }
                                        if (bl) break block12;
                                    }
                                    catch (class_151 class_1514) {
                                        throw Rusherhack$80.a(class_1514);
                                    }
                                }
                                bl2 = true;
                            }
                            catch (class_151 class_1515) {
                                throw Rusherhack$80.a(class_1515);
                            }
                        }
                        return bl2;
                    }
                    bl = false;
                }
                return bl;
            }).map(object -> {
                long l = c ^ 0x157D4455D790L;
                return ((INamed)object).getDisplayName();
            }).filter(string2 -> {
                long l = c ^ 0x64DCA9BE46E8L;
                String string3 = string;
                string = string2;
                string2 = string3;
                return string.toLowerCase().contains(string2.toLowerCase());
            }).toArray(String[]::new);
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        h = new Object[86];
        i = new String[86];
        Rusherhack$80.f();
        long l = c ^ 0x5AA02D111E26L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 3127865477570609340L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                g = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

    private static int q(long l, long l2) {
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
            case 0 -> 6;
            case 1 -> 26;
            case 2 -> 20;
            case 3 -> 62;
            case 4 -> 42;
            case 5 -> 49;
            case 6 -> 32;
            case 7 -> 57;
            case 8 -> 54;
            case 9 -> 4;
            case 10 -> 15;
            case 11 -> 3;
            case 12 -> 59;
            case 13 -> 48;
            case 14 -> 1;
            case 15 -> 21;
            case 16 -> 8;
            case 17 -> 58;
            case 18 -> 61;
            case 19 -> 50;
            case 20 -> 51;
            case 21 -> 16;
            case 22 -> 44;
            case 23 -> 24;
            case 24 -> 17;
            case 25 -> 7;
            case 26 -> 47;
            case 27 -> 34;
            case 28 -> 40;
            case 29 -> 11;
            case 30 -> 35;
            case 31 -> 33;
            case 32 -> 52;
            case 33 -> 55;
            case 34 -> 0;
            case 35 -> 41;
            case 36 -> 14;
            case 37 -> 60;
            case 38 -> 10;
            case 39 -> 36;
            case 40 -> 5;
            case 41 -> 2;
            case 42 -> 56;
            case 43 -> 63;
            case 44 -> 31;
            case 45 -> 27;
            case 46 -> 53;
            case 47 -> 38;
            case 48 -> 13;
            case 49 -> 28;
            case 50 -> 25;
            case 51 -> 19;
            case 52 -> 22;
            case 53 -> 23;
            case 54 -> 46;
            case 55 -> 18;
            case 56 -> 37;
            case 57 -> 29;
            case 58 -> 9;
            case 59 -> 30;
            case 60 -> 45;
            case 61 -> 43;
            case 62 -> 12;
            default -> 39;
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
        Rusherhack$80.i[n3] = new String(cArray);
        return n3;
    }

    private static void f() {
        Object[] objectArray = h;
        h[0] = "\r4\u0006b`r\u0011.\u0004>zf\u0001-O/~n\u0007(\u0015bsw\u000bh\u0014%<w\u0003(\u0004 <W\u0003(\u0004 [s\u0007+#-ab";
        objectArray[1] = "\f\u0006\u0014U^_\u0010\u001c\u0016\tDK\u0000\u001f]\u0018@C\u0006\u001a\u0007UMZ\nZ\u0006\u0012\u0002Z\u0002\u001a\u0016\u0017\u0002z\u0002\u001a\u0016\u0017nK\u0010\u0011";
        objectArray[2] = "'\u0015e3\"\u0016;\u000fgo8\u0002+\f,~<\n-\tv39\u000e8\u000b,\u0178";
        objectArray[3] = "O\u000f\u0018\u000f\u0000H:/\u0013\u0000\u0011\u0007G7\u0000\u0007\u0018N/";
        objectArray[4] = "\u0007#Y5Hv\u001b9[iRb\u000b:\u0010xVj\r?J5[s\u0001\u007fL~Tg\r#\u0010}Um\u001c\u007fw]Um\u001c\u0003[u^f\u001a4L";
        objectArray[5] = Double.TYPE;
        Rusherhack$80.i[5] = "java/lang/Double";
        objectArray[6] = "n\u001dt\u0003\u0014ue\u0012eLimv\u0015l\u0005";
        objectArray[7] = "\u001a^ OIN\u0011Q1\u0000$J\u0011M\u0005K\u0016W\u0015Q5K";
        objectArray[8] = Boolean.TYPE;
        Rusherhack$80.i[8] = "java/lang/Boolean";
        objectArray[9] = "I|I!>UUfK}$AEe\u0000l IC`Z!%MVb\u0000\u022c";
        objectArray[10] = "xT!h\u0011\u0010xT64\u001d\u001fb\u001f6*\u001d\nendsM";
        objectArray[11] = "UZjcb~I@h?xjYC#.\u007fy_\u0006~(d\u007fSFjcC\u007fHAc*CnN\\d#w";
        objectArray[12] = ")P\u0010$ p5J\u0012x:d%IYi>l#L\u0003$;h6NY\u04ee";
        objectArray[13] = "\u0015\u0016Po\\T\t\fR3F@\u0019\u000f\u0019\"BH\u001f\nCoGL\n\b\u0019\u0540";
        objectArray[14] = "\f\u0011WWx\u001c\u0010\u000bU\u000bb\b\u0000\b\u001e\u001ae\u001b\u0006MC\u001c~\u001d\n\rWWY\f\u0017\u0017Y\u0017m";
        objectArray[15] = "\u001aa\u0000K\u0017c\u0006{\u0002\u0017\rw\u0016xI\u0006\t\u007f\u0010}\u0013K\f{\u0005\u007fI\u0490";
        objectArray[16] = "$d%p,t8~',6`(}l=1s.81;*u\"x%p\u0011q?\u007f-0\rd?b+09";
        objectArray[17] = "[;q*8;E3keW<C;~\u0007\u007f=E";
        objectArray[18] = "lryf/7rzc)M+hxjcI#u{\\bu";
        objectArray[19] = "Dl\u001fm+*Zd\u0005\"v+\\h\ba+\fZ\u007f\fmh";
        objectArray[20] = "9\u0013\u001ciJp'\u001b\u0006&\u0002p=\u0011\u001ea\u000bk};\u0004|\"p=\u0011\u001ea\u000bk";
        objectArray[21] = "fY@\u0003N}\u0013yK\f_2rw@\u0007[h\u0006";
        objectArray[22] = ">\u000e FvR\"\u0014\"\u001alF2\u0017i\u000bkU4R4\rpS8\u0012 FAI$\u0011\u0014\rpS8\u0012 ";
        objectArray[23] = "p\u0017\u0018e >\u00057\u0013j1qx/\u0000m88\u0010";
        objectArray[24] = "+\r\u0016\\ee5\u0005\f\u0013-e/\u000f\u0014T$~o<\u0012X/y\"\r\u0014X";
        objectArray[25] = "{\u000eC&T=e\u0006Yi\u001c=\u007f\fA.\u0015&?)@)\u0019<x\u0000[";
        objectArray[26] = "%\"GQR098E\rH$);\u000e\u001cO7/~I\u0011T 86A\u001cE6d\u0019h\u0016D +2L\u001a";
        objectArray[27] = "g\u0007\u000fL#S{\u001d\r\u00109Gk\u001eF\u0001>Tm[\u0001\f%Cz\u0013\t\u00014U&<&\u0003<Cl";
        objectArray[28] = "Jk4LY.Vq6\u0010C:Fr}\u0001G2@w'LB6Uu}\u013f";
        objectArray[29] = "r>\u0007gbon$\u0005;x{~'N*|sx\"\u0014gqjtb\u0012,~~x>N\u0000B\u007fs(\u0005;qxq)R\r";
        objectArray[30] = "VG5\n|\u001aJ]7Vf\u000eZ^|Gb\u0006\\[&\no\u001fP\u001b A`\u000b\\G|m\\\nWQ7Vk\u001d\u000bq";
        objectArray[31] = "qjB\u0000\"\u000bl\u007f\u001a\"c\u0006ty";
        objectArray[32] = Integer.TYPE;
        Rusherhack$80.i[32] = "java/lang/Integer";
        objectArray[33] = Void.TYPE;
        Rusherhack$80.i[33] = "java/lang/Void";
        objectArray[34] = "Pm\u001c\u0007D1Lw\u001e[^%\\tUJZ-Zq\u000f\u0007_)OsU\u056d";
        objectArray[35] = ":o.Uxw1`?\u001a\u0019y:k;@";
        objectArray[36] = "\\D\u001fLZg@^\u001d\u0010@sP]V\u0001D{VX\fLIbZ\u0018\r\u000b\u0006W_S\u0015\u0007FfqW\u000b\u0007";
        objectArray[37] = "\u001aysrz\u0004\u0006cq.`\u0010\u0016`:?d\u0018\u0010e`ri\u0001\u001c%a5&\u0005\u001dny9&%\u001dny9J\u0010\u0006n";
        objectArray[38] = "JF&/Yd?f- H+B~>'Ab*";
        objectArray[39] = "gC[x~N4HE;\u0001\u043bY\u0011W-zV%\u0014J{1'";
        objectArray[40] = "V\u001d1\"\u007fnH\u001e+!\u0019\u00f14W=fygI\u0010e\"e\u0005";
        objectArray[41] = "6\u0001]\u0001\u0002<>\u0019\u0002\u00008\u0422_CTS\b}n\u0014UTR\u0000";
        objectArray[42] = "Qu!m\u001a|M$:k$s_2\u0007gBp_40p$x]3,3GuM$l\n";
        objectArray[43] = "G=VY\u001c5NnB\r `H|sS[wAiNtIjH\u0000\u0003Y\u001c?X1TX\u001be%";
        objectArray[44] = "2Ax5\u0014\u000fmMm6p\u001f(ab=\u001c\u00135!>,\u0019\u0005\"];1ONS";
        objectArray[45] = "c%{\u0018J{}&a\u001b,\u036f\u0001ow\\Lr|(/\u0018P\u0010:2lANm}j(],-|=jPP(ak!!";
        objectArray[46] = "`j:ryP<}~/B\u0097Y/mqr\u0010hxlv(m";
        objectArray[47] = "\u0012yH\u001a\u00115\u001bsJ\u0006~e\u0015d4\u000e\u0002k\u001f~\bv\u0015:\u0003fI\u001b\u000fi\u001e!s";
        objectArray[48] = "8)D\u0007L\u001101\u001b\u0006v\u04e5Q>X\u000b\u0018\u0017m6@T\u0019-8j\u001a\u0013\u001cSihDTv";
        objectArray[49] = "!!KIg/-mR\u001c\u000e26*TLkI&:TKo&73@L\u000e";
        objectArray[50] = ".\u001e\u001fb\u0014h4M\u0002%.~9T\tuK\u0005)D\trOj8M\u001du.";
        objectArray[51] = "AU#5]{^Qmu,\u0545&\u000b&qTnB\u0014\"?\u0014";
        objectArray[52] = "\u0016fyQu\u001d\n7bWK\u0012\u0018!KQ-\u0001/0cZ&\u0007\u0018'\u0005\f4\u0010\b<bNv\u0014\u000b]";
        objectArray[53] = "\u0010CQG>9I\u0002VJ\u0001\u03a6 \u0003VF1y\u0011TWAk\u0004";
        objectArray[54] = "W?QY\u000fP]bJ[c\u0531fn\u0005\u001b\u0019\u0002\u0018?\u0007E^h";
        objectArray[55] = "\u0004l.\u001eND\u0001vfZ3\u0011\u0007rY^O\u001f\rhe&\u000e\u0003\u0003uoZ\u000b\u001eU>\u001e_]@\u000fuf@B\u001f\u0016\u000e";
        objectArray[56] = "^NU\u0005^\u0003VV\n\u0004d\u03847YI\t\n\u0005\u000bQQV\u000b?^\r\u000b\u0011\u000eA\u000f\u000fUVd";
        objectArray[57] = "\u000f+\u0014;\u001b\nS<Pf X[.hiAXV.(9]^M#T<@\b\u0006R\u0013b]WT/T:\u0019K6";
        objectArray[58] = "D\u0003q<FpG\u0006-a\"\"P\u0016J%C(T\u0010c\u0014E)Z\u0010\u0012;_,W\u0003k#\u001a|Wj";
        objectArray[59] = "j`8?:?(\"<<[4*v*\u0019'\"1y:Bg3l/(s02kuUy=%0}(>ea,\u001fn$&82b)|b$Pz12;#l/-04Xky(\"9%,!l>[";
        objectArray[60] = "\u000f\u0003N\"OU\u001e\nZ%.T\u0002\r_!T:\u0003PAuPX\u0003\u0018M+.V\t\u0004M-AG\u0000\u0010JL";
        objectArray[61] = "%+L\u0000 Uv RC_\u0104\u001by@U$Mg|]\u0003o<";
        objectArray[62] = "\u001fx>p.<Coz-\u0015\u0175&=is%|\u0017jht\u007f\u0001_o<*ny@pc3\u0015";
        objectArray[63] = "EE\u0012W\u001awPB\u0018VktP\u00049X\nt]\u0004y\u000e\rf]\u001a\u0004IU\"Ax";
        objectArray[64] = "i\fej(|a\u0014:k\u0012\u0559\u0000\u001byf|z<\u0013a9}@iO;~x>8Me9\u0012";
        objectArray[65] = "O\\v'D$\\\f-X[ Y5#>Y)%\u001c*5^qLP5f4";
        objectArray[66] = "+5+~P$w\"o#kp\u0012s&{\u0002a,/t;\u000b\u0019-}-(\u0013'q/m!k";
        objectArray[67] = "pUt\u0018I\u001ch\u0010$\u0018 \nyTO=jeqLe\u0012[Y$Pg\u001d ";
        objectArray[68] = "\u001aFT#^\f\u0017VCcg\u0003\u0004@V\b\n\u0004\u0002@O=\u0003\u0002~\u0012O/\u0007\r\u0003U\u0017k\u001boEOT2\u0005\u0012\u0002\u0017\u0010.gT\u0018TI0\u001a\u0013@\u0010UR\\\t\u0003IK/\u001bQGU)7\u0003\u001f\u001eR\u0015b\u001f\u001d\u0011)ObW\bF\u0014U3]\n~";
        objectArray[69] = "\\\u0011)Pz\u0019\u000b\u0010.\n\u0007T\u0007>r\u001fjR+\u0013n\r\u0007\u0014\u000bF%\u001d6C\nA\u007f`";
        objectArray[70] = "\u0004wzp=YMt/z\u0007OY5]t|XP `KnDI$\u0011)l\u001c\u00044 ~m\u001b^I";
        objectArray[71] = "X\u0001m\u0017\faI\by\u0010mrS\"z\u0003\u0004\u007f4\u0007p\u0003\u0001lTR}\u0002\u0003\u000eZQ<\u001d]?\u000e\u001b<\u0004m";
        objectArray[72] = "\u001ef\u0006r6nIg\u0001(K2[pS&0_E`E<('\u001er\u0006?Kb_dA37gB2\nB";
        objectArray[73] = "\u0007DS=Ni[S\u0017`u\u0423>D\u0001<\u0010/F[\u001ec\t";
        objectArray[74] = "NV}IY|FN\"Hc\u0541'AaE\rz\u001bIy\u001a\f@N\u0015#]\t>\u001f\u0017}\u001ac";
        objectArray[75] = "4\u0012?\\s5e\u0010a\u001b\u001934UxKG\"9Rn&% a\u001f~\u0017r!fE\u0003\u001bd\"&^\u007f\u001eytm/dKf5>W?Y%6]";
        objectArray[76] = "V&?J!,\u000fg8G\u001e\u046ffg.\u001ee`\u001ab3H.\u0011";
        objectArray[77] = "_4q6Z:J3{7+9JuKT\u00100Zix)Wh\u001eu\u001a";
        objectArray[78] = "N\u0016.E\u0005<\u0019\u0017)\u001fxf\u0015\u001bn\u001c\u0019k\t}/\u001f\u001fg\u0002\fr\u0005F6r@o\u001c\u0003|\u000eErJH\r";
        objectArray[79] = "]`WS#Y\u0011\u007f\u00049p]PN]_cjAfVTe]V\u0000\u0000FrMMgB\u0004vN,";
        objectArray[80] = "ox\u0018K\r@q{\u0002HkD`u-\u0013\u0007Wm\tI\u0014\u0016Kot\u000eLRW\r";
        objectArray[81] = "-\u0003^&\u001b'%\u001b\u0001'!\u0127DM@$\u001c$y\u0014\u0001#\u0011";
        objectArray[82] = "7\u0017  \u0007/uU$#f'`\u0014\u0003:\u00004M\u0005,2\u00064\rS+ \u0006*p\u0014sd\u001aH";
        objectArray[83] = "\u0011A\u0014\u0000@KMVP]{\u0413(QV]\u0015L\u0014YN\u0002\u0014";
        objectArray[84] = "\u0003',E\t4J$yO3\"^e\u0000XO,T\u007f< X<Au.FTpX G";
        Object[] objectArray2 = objectArray;
        objectArray[85] = "!\u007f\u0018tUZ0v\fs4P$muzT\u000eqj\u0005\u007fP_0\u0015\u0019pY[,z\byM\\M";
    }

    private static Class r(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$80.q(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$80.h[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field i(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field j(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$80.i(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$80.j(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field s(long l, long l2) {
        int n = Rusherhack$80.q(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$80.r(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$80.r(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$80.i(clazz3, string2, clazz2)) != null) {
                    Rusherhack$80.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$80.j(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$80.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$80.r(2479510883792046L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method i(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method j(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$80.i(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$80.j(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method t(long l, long l2) {
        int n = Rusherhack$80.q(l, l2);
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
                clazz3 = Rusherhack$80.r(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$80.r(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$80.i(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$80.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$80.r(2479510883792046L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$80.j(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$80.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$80.r(2479510883792046L, 0L);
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

    private static MethodHandle e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'l' || c == '\u00de' || c == '\u00c6' || c == 'o') {
                field = Rusherhack$80.s(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'l' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$80.t(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'k' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$80.e(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$80" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$80.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T e(Object... args) { return null; }
}

