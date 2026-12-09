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
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.hud.ListHudElement$ColorMode;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.impl.ListHudElementImpl;
import org.rusherhack.client.impl.ListHudElement$ListItem$5;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public class Rusherhack$137
extends ListHudElement$ListItem$5 {
    private int string61;
    public final List<class_1297> field588;
    private final class_1299<?> field474;
    public final /* synthetic */ ListHudElementImpl method43;
    private static final long b = RusherhackImpl47.a(-5116420728344197582L, 8978913497290994621L, MethodHandles.lookup().lookupClass()).a(151310129850802L);
    private static final String d;
    private static final Object[] j;
    private static final String[] k;

    @Override
    public double method52() {
        double d;
        block5: {
            long l = b ^ 0x6A8A417C7D97L;
            Rusherhack$137 c_C7689E = class_12972;
            double d2 = 9999.0;
            Iterator<class_1297> iterator = c_C7689E.field588.iterator();
            String[] stringArray = ListHudElementImpl.field419();
            while (true) {
                block6: {
                    if (!iterator.hasNext()) break;
                    class_1297 class_12972 = iterator.next();
                    try {
                        try {
                            d = Globals.mc.field_1724.method_5739(class_12972);
                            if (stringArray != null) break block5;
                            if (stringArray != null) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw Rusherhack$137.a(class_1512);
                        }
                        if (!(d < d2)) continue;
                    }
                    catch (class_151 class_1513) {
                        throw Rusherhack$137.a(class_1513);
                    }
                    double d3 = d2 = (double)Globals.mc.field_1724.method_5739(class_12972);
                }
                if (stringArray != null) break;
            }
            d = d2;
        }
        return d;
    }

    @Override
    public boolean shouldRemove() {
        long l = b ^ 0x2C984439B72DL;
        return this.field588.isEmpty();
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public Rusherhack$137(ListHudElementImpl object, class_1299 class_12992) {
        long l = b ^ 0x105447EE7E57L;
        Rusherhack$137 c_C7689E = object2;
        Object object2 = object;
        Object object3 = object = c_C7689E;
        ((Rusherhack$137)object).method43 = object2;
        Object object4 = object;
        ((Rusherhack$137)object).field588 = new ArrayList<class_1297>();
        ((Rusherhack$137)object3).string61 = -1;
        ((Rusherhack$137)object3).field474 = class_12992;
    }

    @Override
    public int getColor(int n) {
        int n2;
        block22: {
            Rusherhack$137 c_C7689E;
            int n3;
            block20: {
                Rusherhack$137 c_C7689E2;
                block21: {
                    String[] stringArray;
                    block23: {
                        block24: {
                            long l = b ^ 0x2270468B3D3FL;
                            stringArray = ListHudElementImpl.field419();
                            n3 = n;
                            c_C7689E2 = this;
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    c_C7689E = c_C7689E2;
                                                    if (stringArray != null) break block20;
                                                    if (ListHudElementImpl.string85(c_C7689E.method43).getValue() == ListHudElement$ColorMode.DYNAMIC) {
                                                    }
                                                    break block21;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw Rusherhack$137.a(class_1512);
                                                }
                                                n2 = ListHudElementImpl.string144(c_C7689E2.method43).isRainbow() ? 1 : 0;
                                                if (stringArray != null) break block22;
                                            }
                                            catch (class_151 class_1513) {
                                                throw Rusherhack$137.a(class_1513);
                                            }
                                            if (n2 == 0) {
                                            }
                                            break block21;
                                        }
                                        catch (class_151 class_1514) {
                                            throw Rusherhack$137.a(class_1514);
                                        }
                                        n2 = c_C7689E2.field588.isEmpty() ? 1 : 0;
                                        if (stringArray != null) break block23;
                                    }
                                    catch (class_151 class_1515) {
                                        throw Rusherhack$137.a(class_1515);
                                    }
                                    if (n2 == 0) {
                                    }
                                    break block24;
                                }
                                catch (class_151 class_1516) {
                                    throw Rusherhack$137.a(class_1516);
                                }
                                c_C7689E2.string61 = ((Color)((Object)Rusherhack$137.a("R", (Object)RusherHackAPI.colors(), (Object)c_C7689E2.field588.get(3 & 4), (Object)((Object)Colors$ColorMode.STATIC), (long)-7447498096148520450L, (long)l))).getRGB();
                                return c_C7689E2.string61;
                            }
                            catch (class_151 class_1517) {
                                throw Rusherhack$137.a(class_1517);
                            }
                        }
                        n2 = c_C7689E2.string61;
                    }
                    try {
                        try {
                            if (stringArray != null) break block22;
                            if (n2 != -1) {
                            }
                            break block21;
                        }
                        catch (class_151 class_1518) {
                            throw Rusherhack$137.a(class_1518);
                        }
                        return c_C7689E2.string61;
                    }
                    catch (class_151 class_1519) {
                        throw Rusherhack$137.a(class_1519);
                    }
                }
                c_C7689E = c_C7689E2;
            }
            n2 = super.getColor(n3);
        }
        return n2;
    }

    @Override
    public void tick() {
        long l = b ^ 0x4E853DCE63A5L;
        Rusherhack$137 c_C7689E = this;
        super.tick();
        c_C7689E.field588.removeIf(object -> {
            boolean bl;
            block5: {
                block6: {
                    long l = b ^ 0x607D27261BA7L;
                    String[] stringArray = ListHudElementImpl.field419();
                    Rusherhack$137 c_C7689E = object2;
                    Object object2 = object;
                    object = c_C7689E;
                    try {
                        try {
                            bl = ((Rusherhack$137)object).method43.string101.contains(object2);
                            if (stringArray != null) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw Rusherhack$137.a(class_1512);
                        }
                        return (3 & 5) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw Rusherhack$137.a(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public class_2561 getText() {
        Rusherhack$137 c_C7689E;
        long l = b ^ 0x417E9D3810CBL;
        String[] stringArray = ListHudElementImpl.field419();
        Rusherhack$137 c_C7689E2 = c_C7689E = stringJoiner;
        class_5250 class_52502 = c_C7689E2.field474.method_5897().method_27661();
        if (((Boolean)c_C7689E2.method43.field62.getValue()).booleanValue()) {
            int n;
            block12: {
                block13: {
                    block10: {
                        block11: {
                            StringJoiner stringJoiner = new StringJoiner(d);
                            try {
                                try {
                                    n = ((Boolean)c_C7689E.method43.field418.getValue()).booleanValue();
                                    if (stringArray != null) break block10;
                                    if (n == 0) break block11;
                                }
                                catch (class_151 class_1512) {
                                    throw Rusherhack$137.a(class_1512);
                                }
                                stringJoiner.add("x" + c_C7689E.field588.size());
                            }
                            catch (class_151 class_1513) {
                                throw Rusherhack$137.a(class_1513);
                            }
                        }
                        n = ((Boolean)c_C7689E.method43.R.getValue()).booleanValue() ? 1 : 0;
                    }
                    try {
                        try {
                            if (stringArray != null) break block12;
                            if (n == 0) break block13;
                        }
                        catch (class_151 class_1514) {
                            throw Rusherhack$137.a(class_1514);
                        }
                        stringJoiner.add(MathUtils.round(c_C7689E.method52(), 2 ^ 3) + "m");
                    }
                    catch (class_151 class_1515) {
                        throw Rusherhack$137.a(class_1515);
                    }
                }
                n = stringJoiner.length();
            }
            if (n > 0) {
                class_2583 class_25832 = class_2583.field_24360.method_10977(class_124.field_1080);
                class_2583 class_25833 = class_2583.field_24360.method_36139(c_C7689E.method43.field158.getValueRGB());
                class_5250 class_52503 = class_2561.method_43470("b");
                class_52503.method_10852(class_2561.method_43470("=").method_27696(class_25832));
                class_52503.method_10852(class_2561.method_43470(String.valueOf(stringJoiner)).method_27696(class_25833));
                class_52503.method_10852(class_2561.method_43470(EnchantReference.$("\u001f")).method_27696(class_25832));
                class_52502.method_10852(class_52503);
            }
        }
        return class_52502;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        j = new Object[87];
        k = new String[87];
        Rusherhack$137.b();
        long l = b ^ 0x241F46716F9FL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00c7\u00bcl\u00c2\u001e#\u00b6\u0083".getBytes("ISO-8859-1"));
                d = Rusherhack$137.a(byArray3).intern();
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

    private static String a(byte[] byArray) {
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

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 39;
            case 1 -> 25;
            case 2 -> 17;
            case 3 -> 21;
            case 4 -> 12;
            case 5 -> 23;
            case 6 -> 36;
            case 7 -> 54;
            case 8 -> 26;
            case 9 -> 63;
            case 10 -> 28;
            case 11 -> 24;
            case 12 -> 16;
            case 13 -> 7;
            case 14 -> 59;
            case 15 -> 55;
            case 16 -> 47;
            case 17 -> 3;
            case 18 -> 62;
            case 19 -> 19;
            case 20 -> 20;
            case 21 -> 1;
            case 22 -> 4;
            case 23 -> 57;
            case 24 -> 14;
            case 25 -> 35;
            case 26 -> 51;
            case 27 -> 22;
            case 28 -> 27;
            case 29 -> 2;
            case 30 -> 41;
            case 31 -> 38;
            case 32 -> 42;
            case 33 -> 60;
            case 34 -> 50;
            case 35 -> 0;
            case 36 -> 11;
            case 37 -> 9;
            case 38 -> 53;
            case 39 -> 45;
            case 40 -> 61;
            case 41 -> 10;
            case 42 -> 8;
            case 43 -> 32;
            case 44 -> 29;
            case 45 -> 49;
            case 46 -> 44;
            case 47 -> 13;
            case 48 -> 43;
            case 49 -> 52;
            case 50 -> 56;
            case 51 -> 40;
            case 52 -> 6;
            case 53 -> 33;
            case 54 -> 31;
            case 55 -> 37;
            case 56 -> 46;
            case 57 -> 58;
            case 58 -> 30;
            case 59 -> 18;
            case 60 -> 48;
            case 61 -> 34;
            case 62 -> 5;
            default -> 15;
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
        Rusherhack$137.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = ":bWhNh&xU4T|6{\u001e%Pt0~DhUp%|\u001e\u0503";
        objectArray[1] = Integer.TYPE;
        Rusherhack$137.k[1] = "java/lang/Integer";
        objectArray[2] = "kA-4%aw[/h?ugXdy8fa\u001d9\u007f#`m]-4\u0004qpG#t0";
        objectArray[3] = "xmIu\u00070sbX:f>xi\\`";
        objectArray[4] = "A\u001c6\bx\u0017\\\tn*9\u001aD\u000f";
        objectArray[5] = "\u0013D\u0010X\u0002\u0016\u000f^\u0012\u0004\u0018\u0002\u001f]Y\u0015\u001c\n\u0019X\u0003X\u0011\u0013\u0015\u0018\u0004\u0013\u0004\u0017\u0015X\u0010X3\f\u0010Y\u0005%\u0015\u0017\b_\u0019\u0011";
        objectArray[6] = Boolean.TYPE;
        Rusherhack$137.k[6] = "java/lang/Boolean";
        objectArray[7] = "4\u001en-\u0019`(\u0004lq\u0003t8\u0007'`\u0007|>\u0002}-\ne2B[v\u0018}>\u001eAb\b~\u001a<@";
        objectArray[8] = "#\u0016\"j|.?\f 6f:/\u000fk'b2)\n1jo+%J6=}/)\tk\u0007a7#\u00166";
        objectArray[9] = "Ih_\fQ\u0004Ur]PK\u0010Eq\u0016AO\u0018CtL\fJ\u001cVv\u0016\u04fc";
        objectArray[10] = "[+\u000b1\u001f@G1\tm\u0005TW2B|\u0002GQw\u001fz\u0019A]7\u000b1([A4?z\u0019A]7\u000b";
        objectArray[11] = "\r:rZR*\u00132h\u001506\u0014/";
        objectArray[12] = "eNZ\u0006Vc\u0010nQ\tG,mvB\u000eNe\u0005";
        objectArray[13] = "\u0017:\u0017\b\u001bf\u000b \u0015T\u0001r\u001b#^E\u0005z\u001d&\u0004\b\bc\u0011f\u0016C\bg\r:\u0015\b\u0001f\u001cf<O\u001ag0=\u0014c\u0005v\u0015-\u001eRMP\u0017$\u001fT$|\u001c-";
        objectArray[14] = "\u0004T\u001dy\tz\u0004T\n%\u0005u\u001e\u001f\n;\u0005`\u0019nXe]$";
        objectArray[15] = "QtZ2-\tMnXn7\u001d]m\u0013\u007f3\u0015[hI2>\fW(Ne,\b[k\u0013_0\u0010QtN8\u001c\u0013RiOQ0\u0018[";
        objectArray[16] = ">d(\n]:>d?VQ5$/?HQ #^m\u0011\u0001";
        objectArray[17] = "U%\f\u0015!LK-\u0016ZGXL,)\u0011{";
        objectArray[18] = "=G\u001d?\\\n#O\u0007p\u0014\n9E\u001f7\u001d\u0011yv\u0019;\u0016\u00164G\u001f;";
        objectArray[19] = "\u0000z\u0006^gN\u0000z\u0011\u0002kA\u001a1\u0011\u001ckT\u001d@AA:";
        objectArray[20] = "TSo}K0TSx!G?N\u0018x?G*Ii,g\u0010";
        objectArray[21] = "9\u0005!^qZ'\r;\u0011\u0016[6\u00166K0]";
        objectArray[22] = Float.TYPE;
        Rusherhack$137.k[22] = "java/lang/Float";
        objectArray[23] = "[_X\u0017bkGEZKx\u007fWF\u0011Z|wQCK\u0017qn]\u0003xU\u007f|UAL";
        objectArray[24] = "8\u001cPf\u0018^8\u001cG:\u0014Q\"WG$\u0014D%&\u0016}M\u0004";
        objectArray[25] = "R\"XxBjR\"O$NeHiO:NpO\u0018\u001dd\u001b";
        objectArray[26] = "\u0010vr\"k\u0017\u001bycm\u0016\u000f\b~j$";
        objectArray[27] = "M\u0013\u0007\u0016D\u001dM\u0013\u0010JH\u0012WX\u0010TH\u0007P)F\n\u001cD";
        objectArray[28] = "\u0004\u007f]Y%\u000f\u0018e_\u0005?\u001b\bf\u0014\u00148\b\u000e#I\u0012#\u000e\u0002c]Y\u0015\u0015\u0004a_\u00169)\u000eyN\u001e9\u001d";
        objectArray[29] = "/T86\u0017\u0019/T/j\u001b\u00165\u001f/t\u001b\u00032n~-LA";
        objectArray[30] = "7&FL\u001dk<)W\u0003qh2+UL]";
        objectArray[31] = "\u0016R,j5\u0002\nH.6/\u0016\u001aKe'(\u0005\u001c\u000e>0.\u001b\n\u000e\u0006%3\u001f,T\"(4";
        objectArray[32] = Double.TYPE;
        Rusherhack$137.k[32] = "java/lang/Double";
        objectArray[33] = "T}cED\u001aT}t\u0019H\u0015N6t\u0007H\u0000IG&Y\u0010J";
        objectArray[34] = "\n9Mv\u0003\u001b\u0016#O*\u0019\u000f\u0006 \u0004;\u001d\u0007\u0000%^v\u0010\u001e\feL=\u0010\u001a\u00109Ov\u0012\u0001\b&K6\u0015@\u00049Mv4\u0000\u0006#K6\u0005<\u0000-O*\u0014\u0000\u0006.";
        objectArray[35] = "$\u001c\u001a\\\u0002`:\u0014\u0000\u0013\u007fa<\u0014\u0002Zfz'\u0013\tO";
        objectArray[36] = "\u0003G.x<a\bH?7Qe\bT\u000b|cx\fH;|";
        objectArray[37] = " ?W\u0005\u0002L<%UY\u0018X,&\u001eH\u001cP*#D\u0005\u0011I&cVN\u0011M:?U\u0005\u0013V\" QE\u0014\u0017.?W\u0005 U.4UY\"\\)(BN\u001eZ*";
        objectArray[38] = "\u00000\u0017O\\\u0016K/EX8AT!&H\\ST]BC\u0000E\u0004`\b\u001bYO9";
        objectArray[39] = "\u0018\u0006];U8XA\u001869\u01c8&E\u0007n\u0000(WF\u0003fX";
        objectArray[40] = "\n>WcOG\u0006`R0>][tF\t\u0007M\u000b`Q4\u0007K^~+";
        objectArray[41] = "1E\u0007\b}Iq\u0002B\u0005\u0011\u03ee\u000f\u0003A\u0007 HbC\u0006B-$0\u0001V\u0007,V?XCZ\u0011";
        objectArray[42] = "ZR0KsYYV8\u0013\u000eG\fJ\n\u001bjU\fl\u001b8\u000e\u0011\n\u00072\b3\u0011\fR,r";
        objectArray[43] = "\u0014/ECgs\u000f([\u0014Xg\u0015=DE\u000f0L`\u0018)8v\u0011:\u001fS#q\u000fm";
        objectArray[44] = "\u0016Bs\u0007\u001dmV\u00056\nqZ(X6G\u0003;\u0019T0\n@";
        objectArray[45] = "8w~7\r<eig!ic6o}/\u0005Qa,#vP\u00069zyu\u000b{?/ari";
        objectArray[46] = "T\f\u0014&}x@L\u0011;\r\u007fWP\u001b1dsn^\u001b!`\u0015\f^\u00037m(VF\u0012$\r";
        objectArray[47] = "jX\u0014_\u001e4f\u0006\u0011\fo4&\r\u0012\\\u00132 `\u0005SRj:YQW\b)Z";
        objectArray[48] = "A$ynWaY(k8-aB:m>-~\u0014-n3\u0011jK%fR\u0014p\u0014!qo\u0014vA?\u000b7\u001cq@&7#CyHG";
        objectArray[49] = "j  \bd\":l/3\u0446]188\u000fag7/#N";
        objectArray[50] = "uiI\u0000/35.\f\rC\u0576K/\u000f\u000fr2&oHJ\u007f^pu\u0013\b>/sq\u001bPC";
        objectArray[51] = "l\u0013wj\\\u000b<_xQIt;^g,DOl\u0001>< \u001em\u0000x5\u001bI2YhQ";
        objectArray[52] = " \fMY1\rzU\rBTJGTKNm\u001e\u007f\f\u0014R)f&\u000b\b\n,^~T\u0014NT";
        objectArray[53] = "T\u0006x87aXX}kFz\t[c,+A\n>hkz9\u0003N:=~{d\u0002m.-`YXu?>\u0000";
        objectArray[54] = "\u00151.Jbm\u0013d6M\u0000u\u001a$*\u0010lGN`zJ:\u0010\u0014<)\bd*I\"0\u001e\u0000r\u001e<w\u0015}tK$pw";
        objectArray[55] = "\fI?Zfs\u0000\u0017:\t\u0017}Q\rC\t|#Z\u000b~\tzvDqyR/y\u0001L3\nvs<";
        objectArray[56] = "R$HN6'\u0012c\rCZ\u03b5lmNC(5\u0016`I\u0002:J";
        objectArray[57] = "Pf\u0000SL\u0010\u0014hUL7E\u0000j|JKK\u0011gzKSM\u0017\u0016\u0000TXM\u0004j\fP\u000e\u001bm\u007f_BMW\u0015u\u000eUY*Wf\u0001@Q\u0017\u0002hIJ7";
        objectArray[58] = "`F)\u0000Xuj\u0017>\u0014%VUa\u001b;n\r`F)\u0000Xuj\u0017>\u0014";
        objectArray[59] = "zp8r@K|;jx#[{-eyt\u000f&{?-#U*yfv]Sa+l";
        objectArray[60] = "X0>|tX^'%=\r\u0007S%4'a5\u0003ie\u007f\r\u0001Z:+$7\\D#=@";
        objectArray[61] = "<C/\u0016IUl\u000f -\u0403*?Jc\u001cYG\u007f\r&\u0011";
        objectArray[62] = "?49\u001bhY55?\fS\u0011G%n\rjE\u007f}1\u0011.=&z-I+\u0005~%1\rS";
        objectArray[63] = "FX\f\u0015T\b@\u0013^\u001f7\u0013K\u0014U\u0015[!\u001fP\u0004M\bvF\u0017P\u0018\b\f]\u0010NO7\u0016\u0016QR\u0011I\u0010]\u0003Xr";
        objectArray[64] = "=/?u6,ep#1Nj5u?!\tz\\+ t%)aax-/\u0014=/?u6,ep#1N";
        objectArray[65] = "V\tlp}\u0016\u0006EcK\u024biR\u0013/-{TR\u0015z3";
        objectArray[66] = "}bA\u0006+\u0000xnM\u000bD\u0001plJ\u0007\u0013V.;\u0012k)\u0001axG\u001a!\u0003{=";
        objectArray[67] = ";Wt\u0019I^8S|A4N{iyAREgL\u0010\u001c]SkS-FEBx3";
        objectArray[68] = "z\u0006hSM}~ZjB3& _nQHMzK8THw>EmK3";
        objectArray[69] = "]P\u00021\u000fo\tTXro0]FC\u000eU4\b]\u00023\u001flQW?";
        objectArray[70] = "c?z;c\u0013ejb<\u0001\u000bl*~am9;i 7?naf'ab\u0010g-uk\u0001\fh2#d|\n=*$\u0006";
        objectArray[71] = "C^\u000f8\u0007\u0005O\u0000\nkv\u0005\b+\u0016*\n\u0015sZ\u001a.\u001d\u0004N\u0000\u0002?\u000ed";
        objectArray[72] = "[q\u001bR{S\u0006o\u0002D\u001f\fUi\u0018Js>\u0004.D\u0012'iY+\u0005\u0014gQ\u0001t\u0019P\u001f\u000bQqEOb\r\u0004iB-";
        objectArray[73] = "5\u0007w@\u0016=a\u0003-\u0003vd1\u001a\f\u0012\u0006xX]#\u0003\u001dde\u0007;\u0012\u000e\u0004";
        objectArray[74] = "SgO^\u0007a\u0003+@e\u056e\u001e^.A\u000f\n\u007fRpD\\";
        objectArray[75] = "#|ij)\u001cs0fQ\u0545c{<q44_ocy<U";
        objectArray[76] = "F\f!}v_B\u0003';\rIJ\u0000 nlDVffe5I\u0010[,=lC-Z5{fB\u0010\u0000-ju\"";
        objectArray[77] = "\u0016\u0016\u0017\u007f\u000b.VQRrg\u014b(\fR?\u0015x\u0019\u0000TrV";
        objectArray[78] = ":\u0017\u0004\u000eh\u0018<\\V\u0004\u000b\u00037[]\u000eg1a\u0019\u0004R:fcL\f\u000fq[cJY\u0011\u000b\u0006j\u001eZ\nu\u0000!LPi";
        objectArray[79] = "AB|\u0000:$\\F\"\u0006[8KB+\u001c;\\\u001fOu\u0006!a\u001fI \u0018[";
        objectArray[80] = "4\u007f\u001a3\u0017\raqR9q_csp\u0010;07d\u001b9\u000b\r7bN'q";
        objectArray[81] = "x#!\ffDp!;I\u000fPx11\u0012cb(rjD\u000f\u0004m\"6\u001cs\bit`uaSn/m\u0007>Py.Q";
        objectArray[82] = "I\u001e\rz\u0007z\bI\u001b#\u007f\u0006)7)\u0003>\u0001x@\u000f+C2H\u0001X=\u001a";
        objectArray[83] = "\u001e1\u0004{v'\u00136X}\u0014-\u001a\u000f\nx{%\u001e`\u000ftw(";
        objectArray[84] = "|K\u0013Z\u0001'aOM\\`6wA+B\t?{\u0012E]\u00196e-L\\X?zUQX\u00069\u001b";
        objectArray[85] = "pZx\\|W0\u001d=Q\u0010\u03c7N@=\u001cb\u0001\u007fL;Q!";
        Object[] objectArray2 = objectArray;
        objectArray[86] = "4A'7\u001c}t\u0006b:p\u043c\nRs{\nkwV|}L";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$137.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$137.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Rusherhack$137.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$137.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$137.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$137.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$137.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$137.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$137.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$137.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$137.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$137.f(256747435238394L, 0L);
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
        Method method = Rusherhack$137.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$137.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$137.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$137.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$137.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$137.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$137.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$137.f(256747435238394L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$137.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$137.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$137.f(256747435238394L, 0L);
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
            if (c == 'I' || c == '\u00e0' || c == 'C' || c == 'T') {
                field = Rusherhack$137.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'I' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$137.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$137.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$137" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$137.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

