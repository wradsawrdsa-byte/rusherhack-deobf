/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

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
import net.minecraft.class_2561;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ColorMode;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.local.LocalAccess;

public abstract class ListHudElement$ListItem {
    private double field278;
    private final Animation field505;
    private boolean invoke132;
    public final /* synthetic */ ListHudElement this$0;
    private class_2561 invoke20;
    private final ListHudElement field241;
    private static final long a = RusherhackImpl47.a(-2233178449561626364L, -4773065021595298899L, MethodHandles.lookup().lookupClass()).a(6600463947915L);
    private static final long f;
    private static final long g;
    private static final Object[] h;
    private static final String[] i;

// [decompilation] body replaced: obfuscated control flow
    public void tick() {

    }
    public abstract boolean shouldRemove();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private class_2561 invoke34() {
        class_2561 class_25612;
        block4: {
            block5: {
                long l = a ^ 0x503562643287L;
                int[] nArray = HudElement.invoke23();
                try {
                    try {
                        class_25612 = this.invoke20;
                        if (nArray != null) break block4;
                        if (class_25612 != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ListHudElement$ListItem.b(class_1512);
                    }
                    this.invoke20 = this.getText();
                }
                catch (class_151 class_1513) {
                    throw ListHudElement$ListItem.b(class_1513);
                }
            }
            class_25612 = this.invoke20;
        }
        return class_25612;
    }

    public double getWidth() {
        double d;
        block5: {
            block6: {
                long l = a ^ 0x5316C2DFA8E9L;
                int[] nArray = HudElement.invoke23();
                try {
                    try {
                        d = this.field278;
                        if (nArray != null) break block5;
                        if (d != -1.0) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ListHudElement$ListItem.b(class_1512);
                    }
                    return this.field278;
                }
                catch (class_151 class_1513) {
                    throw ListHudElement$ListItem.b(class_1513);
                }
            }
            d = this.getFontRenderer().getStringWidth(this.invoke34().getString());
        }
        return d;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int getColor(int n) {
        int n2;
        ListHudElement$ListItem listHudElement$ListItem;
        int n3;
        block9: {
            long l = a ^ 0x59E3D5CE259BL;
            int[] nArray = HudElement.invoke23();
            n3 = n;
            listHudElement$ListItem = this;
            try {
                int n4;
                block8: {
                    try {
                        try {
                            try {
                                n4 = ((ListHudElement$ColorMode)((Object)listHudElement$ListItem.this$0.colorMode.getValue())).equals((Object)ListHudElement$ColorMode.STATIC);
                                if (nArray != null) return n4;
                                if (n4 != 0) break block8;
                            }
                            catch (class_151 class_1512) {
                                throw ListHudElement$ListItem.b(class_1512);
                            }
                            n2 = listHudElement$ListItem.this$0.color.isRainbow();
                            if (nArray != null) return n2;
                        }
                        catch (class_151 class_1513) {
                            throw ListHudElement$ListItem.b(class_1513);
                        }
                        if (n2 != 0) break block9;
                    }
                    catch (class_151 class_1514) {
                        throw ListHudElement$ListItem.b(class_1514);
                    }
                }
                n4 = listHudElement$ListItem.this$0.color.getValueRGB();
                return n4;
            }
            catch (class_151 class_1515) {
                throw ListHudElement$ListItem.b(class_1515);
            }
        }
        n2 = listHudElement$ListItem.this$0.color.getRainbowWithOffset(n3 * (int)f);
        return n2;
    }

    public ListHudElement getParent() {
        long l = a ^ 0x49D2B2043FFL;
        return this.field241;
    }

    public String toString() {
        long l = a ^ 0x19D0BF01578CL;
        return ChatUtils.stripFormatting(this.invoke34().getString());
    }

    public void render(RenderContext renderContext, int n) {
        ListHudElement$ListItem listHudElement$ListItem;
        long l = a ^ 0x4042651BD1CL;
        int n2 = n;
        ListHudElement$ListItem listHudElement$ListItem2 = listHudElement$ListItem = this;
        listHudElement$ListItem2.addSubSettings((double)ListHudElement$ListItem.b("\u00d5", (Object)listHudElement$ListItem, (long)12031313085033158L, (long)l).drawString(ListHudElement$ListItem.b("\u00d5", (Object)listHudElement$ListItem2, (long)9063098556402406L, (long)l), 0.0, 0.0, ListHudElement$ListItem.b("\u00d5", (Object)listHudElement$ListItem, (int)n2, (long)9559657643749603L, (long)l)));
    }

    public abstract class_2561 getText();

    public IRenderer2D getRenderer() {
        long l = a ^ 0x22AC448DDB76L;
        return this.field241.getRenderer();
    }

    public boolean equals(Object object) {
        boolean bl;
        block7: {
            block8: {
                long l = a ^ 0x1A4DF4BD063BL;
                int[] nArray = HudElement.invoke23();
                ListHudElement$ListItem listHudElement$ListItem = object2;
                Object object2 = object;
                object = listHudElement$ListItem;
                try {
                    bl = object2 instanceof ListHudElement$ListItem;
                    if (nArray != null) break block7;
                    if (!bl) break block8;
                }
                catch (class_151 class_1512) {
                    throw ListHudElement$ListItem.b(class_1512);
                }
                object2 = (ListHudElement$ListItem)object2;
                try {
                    try {
                        bl = ((ListHudElement$ListItem)object).getText().equals(((ListHudElement$ListItem)object2).getText());
                        if (nArray != null) break block7;
                        if (bl) {
                        }
                        break block8;
                    }
                    catch (class_151 class_1513) {
                        throw ListHudElement$ListItem.b(class_1513);
                    }
                    return (5 >> 2) != 0;
                }
                catch (class_151 class_1514) {
                    throw ListHudElement$ListItem.b(class_1514);
                }
            }
            bl = false;
        }
        return bl;
    }

    public Animation getAnimation() {
        long l = a ^ 0x6AEF7CBD6C5EL;
        return this.field505;
    }

    public double getHeight() {
        long l = a ^ 0x1C9C1D0B9A39L;
        return this.getFontRenderer().getFontHeight();
    }

    public IFontRenderer getFontRenderer() {
        long l = a ^ 0x11D479A4B76EL;
        return this.field241.getFontRenderer();
    }

    public ListHudElement$ListItem(ListHudElement listHudElement, ListHudElement object) {
        long l = a ^ 0x4CDD33AC419AL;
        ListHudElement$ListItem listHudElement$ListItem = object2;
        Object object2 = object;
        object = listHudElement$ListItem;
        ((ListHudElement$ListItem)object).this$0 = listHudElement;
        object();
        Object object3 = object;
        ((ListHudElement$ListItem)object3).field505 = new Animation(Easing.LINEAR, (Boolean)((ListHudElement$ListItem)object).this$0.animations.getValue() != false ? g : 1L);
        Object object4 = object;
        ((ListHudElement$ListItem)object4).invoke132 = (3 & 4) != 0;
        ((ListHudElement$ListItem)object4).invoke20 = null;
        ((ListHudElement$ListItem)object).field278 = -1.0;
        ((ListHudElement$ListItem)object).field241 = object2;
        ((ListHudElement$ListItem)object).field505.play();
    }

    private boolean invoke102() {
        boolean bl;
        block14: {
            block15: {
                boolean bl2;
                block16: {
                    long l = a ^ 0x6042DBBE107DL;
                    int[] nArray = HudElement.invoke23();
                    try {
                        block17: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                bl = this.invoke132;
                                                if (nArray != null) break block14;
                                                if (bl) {
                                                }
                                                break block15;
                                            }
                                            catch (class_151 class_1512) {
                                                throw ListHudElement$ListItem.b(class_1512);
                                            }
                                            bl2 = (Boolean)this.this$0.animations.getValue();
                                            if (nArray != null) break block16;
                                        }
                                        catch (class_151 class_1513) {
                                            throw ListHudElement$ListItem.b(class_1513);
                                        }
                                        if (bl2) {
                                        }
                                        break block17;
                                    }
                                    catch (class_151 class_1514) {
                                        throw ListHudElement$ListItem.b(class_1514);
                                    }
                                    bl = this.field505.isPlaying();
                                    if (nArray != null) break block14;
                                }
                                catch (class_151 class_1515) {
                                    throw ListHudElement$ListItem.b(class_1515);
                                }
                                if (bl) break block15;
                            }
                            catch (class_151 class_1516) {
                                throw ListHudElement$ListItem.b(class_1516);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1517) {
                        throw ListHudElement$ListItem.b(class_1517);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        h = new Object[60];
        i = new String[60];
        ListHudElement$ListItem.a();
        long l = a ^ 0x2793D9DE2610L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long l2 = 6149343208673314156L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l3 = 5134723967622287858L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                g = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                break;
            }
            byArray5 = byArray5;
            byArray5[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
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
            case 0 -> 60;
            case 1 -> 55;
            case 2 -> 5;
            case 3 -> 16;
            case 4 -> 15;
            case 5 -> 56;
            case 6 -> 9;
            case 7 -> 40;
            case 8 -> 46;
            case 9 -> 24;
            case 10 -> 10;
            case 11 -> 52;
            case 12 -> 31;
            case 13 -> 42;
            case 14 -> 36;
            case 15 -> 35;
            case 16 -> 53;
            case 17 -> 62;
            case 18 -> 28;
            case 19 -> 38;
            case 20 -> 51;
            case 21 -> 1;
            case 22 -> 63;
            case 23 -> 50;
            case 24 -> 3;
            case 25 -> 8;
            case 26 -> 30;
            case 27 -> 32;
            case 28 -> 37;
            case 29 -> 6;
            case 30 -> 58;
            case 31 -> 34;
            case 32 -> 29;
            case 33 -> 7;
            case 34 -> 4;
            case 35 -> 44;
            case 36 -> 45;
            case 37 -> 18;
            case 38 -> 47;
            case 39 -> 23;
            case 40 -> 54;
            case 41 -> 12;
            case 42 -> 21;
            case 43 -> 11;
            case 44 -> 14;
            case 45 -> 61;
            case 46 -> 49;
            case 47 -> 43;
            case 48 -> 25;
            case 49 -> 26;
            case 50 -> 22;
            case 51 -> 48;
            case 52 -> 59;
            case 53 -> 27;
            case 54 -> 20;
            case 55 -> 0;
            case 56 -> 2;
            case 57 -> 57;
            case 58 -> 13;
            case 59 -> 19;
            case 60 -> 17;
            case 61 -> 39;
            case 62 -> 41;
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
        ListHudElement$ListItem.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] = "@vSO5G\\lQ\u0013/SLo\u001a\u0002(@J*G\u00043FFjSO\u0014W[p]\u000f ";
        objectArray[1] = "Bt_rsvI{N=\u0012xBpJg";
        objectArray[2] = "s\u0013z7Jao\txkPu\u007f\n3zT}y\u000fi7YduO{|Y`i\u0013x7PaxOQpK`T\u0014y\\Tqq\u0004sm";
        objectArray[3] = "#=4&Xg?'6zBs/$}kF{)!'&Kb%a m^f%!4&i}  ![Of8&=o";
        objectArray[4] = "Z*\u000e\u007f\u001e7F0\f#\u0004#V3G2\u0000+P6\u001d\u007f\r2\\v\u000f4\r6@*\f\u007f\u00047Qv%8\u001f6}-\r\u0014\u0000'X=\u0007%H\u0001Z4\u0006#!-Q=";
        objectArray[5] = Boolean.TYPE;
        ListHudElement$ListItem.i[5] = "java/lang/Boolean";
        objectArray[6] = "N/l\u001d\u000brR5nA\u0011fB6%P\u0015nD3\u007f\u001d\u0018wHsmV\u0018sT/n\u001d\u0011rEsCF\u001dBM8fV\u0017s";
        objectArray[7] = "\fh";
        objectArray[8] = Integer.TYPE;
        ListHudElement$ListItem.i[8] = "java/lang/Integer";
        objectArray[9] = "0c^Q8n,y\\\r\"z<z\u0017\u001c&r:\u007fMQ+k6?_\u001a+o*c\\Q\"n;?u\u00169o\u0017d]:&~2tW\u000bnW6bM6>~2";
        objectArray[10] = "O\u001c\u0006\\[\u001fO\u001c\u0011\u0000W\u0010UW\u0011\u001eW\u0005R&CG\u0007";
        objectArray[11] = "/2!V\u0010'3(#\n\n3#+h\u001b\r %n5\u001d\u0016&).!V'<5-\u0015\u001d\u0016&).!";
        objectArray[12] = "EtSeX`YnQ9BtIm\u001a(EgO(U%CxKr]$D;kh]&KaCiZ";
        objectArray[13] = "m=fk?Bq'd7%Va$/&!^g!uk,Gkas #Sg=/#\"YvaH\u0003\"Yv\u001dd+)Rp*s";
        objectArray[14] = "\u000fh9\u0016dB\u000fh.JhM\u0015#.ThX\u0012R\u007f\r?\u001a";
        objectArray[15] = Double.TYPE;
        ListHudElement$ListItem.i[15] = "java/lang/Double";
        objectArray[16] = "2t*EX+2t=\u0019T$(?=\u0007T1/NkX\u0001z";
        objectArray[17] = "RNF|\u0005=YAW3x%JF^z";
        objectArray[18] = "}\u007f\u0016DuGae\u0014\u0018oSqf_\tk[wc\u0005DfB{#\u0003\u000fiVw\u007f_#UW|i\u0014\u0018fP~hC.";
        objectArray[19] = "RdfX*DN~d\u00040P^}/\u00154XXxuX9AT8s\u00136UXd/?\nTSrd\u0004=C\u000fR";
        objectArray[20] = "\u0002N\u0017\u0003;\u0015\u001eT\u0015_!\u0001\u000eW^N&\u0012\b\u0012\u0011C \r\fH\u0019B'N(]\u0003D'\u0007";
        objectArray[21] = "KKsHk7WQq\u0014q#GR:\u0005v0A\u0017g\u0003m6MWsH[-KUq\u0007w\u0011AM`\u000fw%";
        objectArray[22] = "!It+w\u001a*Fed\u001b\u0019$Dg+7";
        objectArray[23] = "Sh\u007f\u000b\u0010XOr}W\nL_q6F\u000eDYtl\u000b\u0003]U4mQ\u000bAO4[M\u0003YinqI\u0011";
        objectArray[24] = "t/\u001e:Ko6r\\43\u055bJuA$\ts+rQ>A";
        objectArray[25] = "MFv_&|\u001d\u0003sJGhL\u0001II!kL\u0007~^Gk\u001f\u000fyJ8eM\u0000)$";
        objectArray[26] = "W\"$LoN\u0015\u007ffB\u0017S\u0004?UTq@3.}_zF\u00049\u001b\u0002p\u0007\u000f~w\u0003eEPC";
        objectArray[27] = "UQ\u0017&\u0016?\u0017\fU(n\u0260k\tP7\r1\u0005OI0\u001c";
        objectArray[28] = "\u0017n=\tZQJuvfIC\n[%\u0002[Cv< VICHkw\u0017\u001a.";
        objectArray[29] = "HPI$\u0000R\n\r\u000b*x\u0277vX\u00167@GKM\u00199\u001e";
        objectArray[30] = "\u0012\u000f8Hu/\u0017\u001e\u007fI\u0007#Q\u000elL|N\u0011\u001f5GjpFHt\u0014\u0007uH\u0012?FfrX\bw(";
        objectArray[31] = "Xdv\u0010\u007f\u0007\u0003a/A\u0013\r\u0019Z\"@u\u0006\u0005\u007fK\u001as\rXn*\u001dc\u0017\u0010\u0000";
        objectArray[32] = ";E\f8z%:PNgG&g^l\"=(lMh?+5j\"\\`:75\u001e\n>8x\nKW2\u007f.7^X<!I";
        objectArray[33] = "U\u007f\u0011q)x\n\u007fRf\u0010\u015ci\"L.l9\u000fbYi/\u0003";
        objectArray[34] = "e(:3.=>-cbB920Yk&+2\u0016HHBk'sb?&f0-a\u0002";
        objectArray[35] = "lR+,Hd.\u000fi\"0m2Ti7\\L?Vs-]\u0016iSui^wnCo!0";
        objectArray[36] = "?!\u001cgX\u0007y8\u001bv$\u0000`8\u0017mX\ba?\t\u0004JQ9$\u0003`H\u00028i";
        objectArray[37] = "c\u00059j\u0002Jn\u001c#ybI>\u001e\u000bf\u0018_8\u001e&`\u00042h\u0002&=\fSo\u0012<ub\u00024\u001c*g\u001a\u000f-\u00069\u0007";
        objectArray[38] = "c}V@7\bndLSW\u0011(BLD&\u00115u(\u00167\u0011itI\u0011'\u000b!\u001a";
        objectArray[39] = "\u000bI<\u000eQH_\u0016:\u0010;D\u0002N?\u0012RH;@?\u0002V.^I:EUOYY \r;";
        objectArray[40] = "M\u001dy\fN\u001e\u000f@;\u00026\u04fdsL!\r[\f\u000bA8\u0017H";
        objectArray[41] = "rB@&\u0012\u00130\u001f\u0002(j\u000bL\u001c\u001e$\u0012\u00076DB>QasB\u0002!\f\u001b+\u001e\u0018bj";
        objectArray[42] = "\u001ckdvqvZrcg\rsBwmoH\u007fI~\n*u!FjtihzZ";
        objectArray[43] = "yfDC)Lk~\n\u0018E\u0007j~\u001bX\u000b\u001bla\u0013\\9\u001dpkzK{\u0001h;F\u001d%\u0003'\u0004\u0011\u001e8\u0002)8G@:M\u0016";
        objectArray[44] = "G\u001ctDWj\u0005A6J/w\u0014\u0001\u0017V_dy\u0014t\\Ch\u001eG$\u0006\u0015\u0018";
        objectArray[45] = "\u0017\u001ecpaAUC!~\u0019OI\u001e'#!3\u0010\u00072le]V\u001e5}";
        objectArray[46] = "36WDu(l6\u0014SL<b*(E*/U;\u0000N!)b,f\u0013+hik\n\u0012>*6V";
        objectArray[47] = "\\d?\u0011eIQ}%\u0002\u0005P\u0017Y,\u0002hK\u0017n-|>Q\r9/\u001d9A\u0017qA";
        objectArray[48] = "zHN\u0014\u0011l8\u0015\f\u001ai\u01bbD@N\f\u0005n#\u0013\u001eVS\u001e";
        objectArray[49] = "\u001e.)DA/\u001373W!/J &)\u00110P$7Q\u001c)J7W";
        objectArray[50] = "U\u0018&u~\u001f\u0013\u0001!d\u0002\u001a\u000b\u0004/l\u0002K\b]yzi\u0010\r\u0004(";
        objectArray[51] = "\u0016\u0015CNwg\u001b\fY]\u0017pK\u000e=Jws\u001e\u0015\u0000_x}@r";
        objectArray[52] = "GyWBn#W)]\u001e\u001e^k\u0002}7D\u001aGyWBn#W)]\u001e";
        objectArray[53] = "wE\u0015\u00142\u00145\u0018W\u001aJ\u015bIM\u0015\f&\u0016.\u001eEVp";
        objectArray[54] = "dp@jw\u0013?u\u0019;\u001b\u00173h'2z\u001e4s\u0002\u0004z\u0004>S\u00135`\u0015\"\u0014@#$\u001dcpM4z\u001e^)\u0005d~E:$\u0012:}x";
        objectArray[55] = "1\u0003wz$8s^5t\\%b\u001e\u0003b8-ubu}c/2\u0006xj=,\u000f_0:9wkR'd:J";
        objectArray[56] = "IU`f/~H@\"9\u0012~\u0002[$[nh\u0019T4\u0000xt\u0016C+;*hAU[ir~@Uf|}p\u001e22`~*\u001f\u000f'optx\u000f#?w/\u001c\u00024at\u0012\u0011R78u/\u0004]9f\u0012";
        objectArray[57] = "\u001am9N\u0014N\u001bx{\u0011)MFvLOO^kgcGI^+cbD\u0011E\u0016vmJO\"";
        objectArray[58] = "Jr5\u000fMc\u0019\"oY=kN1\t\u001fGeE\"R\b\u0003y]rn^]{\u0012M";
        Object[] objectArray2 = objectArray;
        objectArray[59] = "X2\u0014\u0019*2]#S\u0018X\b>\u0007u8\u0013SX2\u0014\u0019*2]#S\u0018";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListHudElement$ListItem.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                ListHudElement$ListItem.h[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = ListHudElement$ListItem.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListHudElement$ListItem.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ListHudElement$ListItem.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElement$ListItem.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElement$ListItem.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElement$ListItem.a(clazz3, string2, clazz2)) != null) {
                    ListHudElement$ListItem.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElement$ListItem.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElement$ListItem.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElement$ListItem.b(138896984604604L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ListHudElement$ListItem.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListHudElement$ListItem.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ListHudElement$ListItem.a(l, l2);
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
                clazz3 = ListHudElement$ListItem.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElement$ListItem.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElement$ListItem.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElement$ListItem.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElement$ListItem.b(138896984604604L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElement$ListItem.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElement$ListItem.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElement$ListItem.b(138896984604604L, 0L);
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
            if (c == '\u00d2' || c == 'j' || c == 'Q' || c == 'C') {
                field = ListHudElement$ListItem.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListHudElement$ListItem.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'a' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListHudElement$ListItem.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement$ListItem" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElement$ListItem.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

