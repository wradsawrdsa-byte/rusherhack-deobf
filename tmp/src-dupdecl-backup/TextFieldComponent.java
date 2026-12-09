/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.content.component;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.function.Consumer;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.TextField;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public class TextFieldComponent
extends WindowContent {
    private Consumer<String> field291;
    private final Timer field161;
    public final TextField textField;
    public boolean focused;
    private boolean field284;
    private final boolean field255;
    private final double field272;
    private final Timer invoke4;
    private String field245;
    private double field105;
    private static final long a = RusherhackImpl47.a(-1517464225840796370L, -4307911653203309957L, MethodHandles.lookup().lookupClass()).a(100656743958812L);
    private static final long d;
    private static final Object[] h;
    private static final String[] i;

    public TextField getTextField() {
        long l = a ^ 0x7CB6272DEA60L;
        return this.textField;
    }

    @Override
    public double getHeight() {
        long l = a ^ 0x3382D6620609L;
        return this.getFontRenderer().getFontHeight() * this.field272;
    }

    public void setWidth(double d) {
        long l = a ^ 0x27D03218CF79L;
        this.field105 = d;
    }

    public String getLabel() {
        long l = a ^ 0x18AC37F52244L;
        return this.field245;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        boolean bl;
        block20: {
            block21: {
                char n4;
                block22: {
                    TextFieldComponent textFieldComponent;
                    char n5;
                    block24: {
                        TextFieldComponent textFieldComponent2;
                        block23: {
                            long l = a ^ 0x22F3E9A4D538L;
                            int[] nArray = TextComponent.invoke8();
                            n5 = n;
                            textFieldComponent2 = this;
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            bl = textFieldComponent2.isFocused();
                                                            if (nArray != null) break block20;
                                                            if (bl) {
                                                            }
                                                            break block21;
                                                        }
                                                        catch (class_151 class_1512) {
                                                            throw TextFieldComponent.a(class_1512);
                                                        }
                                                        bl = textFieldComponent2.invoke4.passed(200.0);
                                                        if (nArray != null) break block20;
                                                    }
                                                    catch (class_151 class_1513) {
                                                        throw TextFieldComponent.a(class_1513);
                                                    }
                                                    if (!bl) break block21;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw TextFieldComponent.a(class_1514);
                                                }
                                                n4 = n5;
                                                if (nArray == null) {
                                                }
                                                break block22;
                                            }
                                            catch (class_151 class_1515) {
                                                throw TextFieldComponent.a(class_1515);
                                            }
                                            if (n4 != (char)d) break block23;
                                        }
                                        catch (class_151 class_1516) {
                                            throw TextFieldComponent.a(class_1516);
                                        }
                                        textFieldComponent = textFieldComponent2;
                                        if (nArray == null) {
                                        }
                                        break block24;
                                    }
                                    catch (class_151 class_1517) {
                                        throw TextFieldComponent.a(class_1517);
                                    }
                                    if (textFieldComponent.field291 != null) {
                                    }
                                    break block23;
                                }
                                catch (class_151 class_1518) {
                                    throw TextFieldComponent.a(class_1518);
                                }
                                textFieldComponent2.field291.accept(textFieldComponent2.getValue());
                                return (2 ^ 3) != '\u0000';
                            }
                            catch (class_151 class_1519) {
                                throw TextFieldComponent.a(class_1519);
                            }
                        }
                        textFieldComponent = textFieldComponent2;
                    }
                    n4 = textFieldComponent.textField.keyTyped(n5, n2, n3) ? '\u0001' : '\u0000';
                }
                return n4 != '\u0000';
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public double getWidth() {
        long l = a ^ 0x6EE338678E1BL;
        return this.field105;
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void renderContent(double var1_1, double var3_3, WindowView var5_5) {

    }
    public void setFocused(boolean bl) {
        block5: {
            TextFieldComponent textFieldComponent;
            block4: {
                long l = a ^ 0x35205C34F97AL;
                int[] nArray = TextComponent.invoke8();
                boolean bl2 = bl;
                TextFieldComponent textFieldComponent2 = this;
                try {
                    try {
                        textFieldComponent = textFieldComponent2;
                        if (nArray != null) break block4;
                        textFieldComponent.focused = bl2;
                        if (!textFieldComponent.focused) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw TextFieldComponent.a(class_1512);
                    }
                    textFieldComponent = textFieldComponent2;
                }
                catch (class_151 class_1513) {
                    throw TextFieldComponent.a(class_1513);
                }
            }
            textFieldComponent.invoke4.reset();
        }
    }

    public void setValue(String object) {
        long l = a ^ 0x1701A639DDA3L;
        TextFieldComponent textFieldComponent = object2;
        Object object2 = object;
        Object object3 = object = textFieldComponent;
        ((TextFieldComponent)object3).textField.reset();
        ((TextFieldComponent)object3).textField.insertText((String)object2);
    }

    public TextFieldComponent(Window window, String object, double d) {
        TextFieldComponent textFieldComponent = object2;
        Object object2 = object;
        object = textFieldComponent;
    }

    public TextFieldComponent(Window window, String string, double d, boolean bl) {
        super(window);
        long l = a ^ 0xB2B935F3DACL;
        boolean bl2 = bl;
        TextFieldComponent textFieldComponent = this;
        int[] nArray = TextComponent.invoke8();
        TextFieldComponent textFieldComponent2 = textFieldComponent;
        TextFieldComponent textFieldComponent3 = textFieldComponent;
        TextFieldComponent textFieldComponent4 = textFieldComponent;
        textFieldComponent3.textField = new TextField();
        textFieldComponent3.focused = (3 >> 2) != 0;
        TextFieldComponent textFieldComponent5 = textFieldComponent;
        textFieldComponent3.invoke4 = new Timer();
        TextFieldComponent textFieldComponent6 = textFieldComponent;
        textFieldComponent.field161 = new Timer();
        textFieldComponent2.field284 = (3 >> 2) != 0;
        textFieldComponent2.field291 = object -> {
            long l = a ^ 0x23ABA5354455L;
            TextFieldComponent textFieldComponent = object2;
            Object object2 = object;
            object = textFieldComponent;
            ((TextFieldComponent)object).focused = 3 ^ 3;
        };
        int[] nArray2 = nArray;
        try {
            TextFieldComponent textFieldComponent7 = textFieldComponent;
            TextFieldComponent textFieldComponent8 = textFieldComponent;
            textFieldComponent8.field245 = string;
            textFieldComponent8.field105 = d;
            textFieldComponent7.field272 = 1.25;
            textFieldComponent7.field255 = bl2;
            if (Setting.string140()) {
                TextFieldComponent.b("S", (Object)new int[1], (long)-4348068645371842395L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw TextFieldComponent.a(class_1512);
        }
    }

    public String getValue() {
        long l = a ^ 0x53C6434B7578L;
        return this.textField.getDisplayText();
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        char n2;
        block4: {
            TextFieldComponent textFieldComponent;
            block5: {
                long l = a ^ 0x7F05D303276DL;
                int[] nArray = TextComponent.invoke8();
                int n3 = n;
                textFieldComponent = this;
                try {
                    try {
                        n2 = textFieldComponent.isHovered(d, d2);
                        if (nArray != null) break block4;
                        if (n2 == '\u0000') break block5;
                    }
                    catch (class_151 class_1512) {
                        throw TextFieldComponent.a(class_1512);
                    }
                    boolean bl = (3 & 5) != 0;
                    textFieldComponent.setFocused(bl);
                    return bl;
                }
                catch (class_151 class_1513) {
                    throw TextFieldComponent.a(class_1513);
                }
            }
            textFieldComponent.setFocused((2 & 5) != '\u0000');
            n2 = 5 >> 3;
        }
        return n2 != '\u0000';
    }

    public void setCharacterFilter(Predicate<Character> object) {
        long l = a ^ 0x11E2CB9B0048L;
        TextFieldComponent textFieldComponent = object2;
        Object object2 = object;
        object = textFieldComponent;
        ((TextFieldComponent)object).textField.setCharacterFilter((Predicate)object2);
    }

    @Override
    public void unfocus() {
        long l = a ^ 0x442BD9E5F785L;
        this.focused = (5 >> 3) != 0;
    }

    public void setLabel(String object) {
        long l = a ^ 0x31F4F2164C94L;
        TextFieldComponent textFieldComponent = object2;
        Object object2 = object;
        object = textFieldComponent;
        ((TextFieldComponent)object).field245 = object2;
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        return (2 & 5) != '\u0000';
    }

    @Override
    public boolean charTyped(char c) {
        boolean bl;
        block13: {
            block14: {
                char c2;
                block15: {
                    char c3;
                    block16: {
                        long l = a ^ 0x7ACEA1EDFD7AL;
                        int[] nArray = TextComponent.invoke8();
                        c3 = c;
                        TextFieldComponent textFieldComponent = this;
                        try {
                            try {
                                try {
                                    bl = textFieldComponent.isFocused();
                                    if (nArray != null) break block13;
                                    if (bl) {
                                    }
                                    break block14;
                                }
                                catch (class_151 class_1512) {
                                    throw TextFieldComponent.a(class_1512);
                                }
                                bl = textFieldComponent.invoke4.passed(200.0);
                                if (nArray != null) break block13;
                            }
                            catch (class_151 class_1513) {
                                throw TextFieldComponent.a(class_1513);
                            }
                            if (bl) {
                            }
                            break block14;
                        }
                        catch (class_151 class_1514) {
                            throw TextFieldComponent.a(class_1514);
                        }
                        char c4 = textFieldComponent.textField.charTyped(c3);
                        c2 = c4;
                        c3 = c4;
                        try {
                            try {
                                if (nArray != null) break block15;
                                if (c2 != '\u0000') {
                                }
                                break block16;
                            }
                            catch (class_151 class_1515) {
                                throw TextFieldComponent.a(class_1515);
                            }
                            textFieldComponent.field161.reset();
                            textFieldComponent.field284 = (5 >> 3) != 0;
                        }
                        catch (class_151 class_1516) {
                            throw TextFieldComponent.a(class_1516);
                        }
                    }
                    c2 = c3;
                }
                return c2 != '\u0000';
            }
            bl = false;
        }
        return bl;
    }

    public boolean isFocused() {
        long l = a ^ 0x163380C7A912L;
        return this.focused;
    }

    public void setReturnCallback(Consumer<String> object) {
        long l = a ^ 0x7CA67F9F9C39L;
        TextFieldComponent textFieldComponent = object2;
        Object object2 = object;
        object = textFieldComponent;
        ((TextFieldComponent)object).field291 = object2;
    }

    public String getDisplayValue() {
        TextFieldComponent textFieldComponent;
        block5: {
            block6: {
                long l = a ^ 0x7E4BE62E431L;
                int[] nArray = TextComponent.invoke8();
                try {
                    try {
                        textFieldComponent = this;
                        if (nArray != null) break block5;
                        if (textFieldComponent.field255) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw TextFieldComponent.a(class_1512);
                    }
                    return this.textField.getDisplayText().replaceAll(RenderImpl7.field245("1"), "*");
                }
                catch (class_151 class_1513) {
                    throw TextFieldComponent.a(class_1513);
                }
            }
            textFieldComponent = this;
        }
        return textFieldComponent.textField.getDisplayText();
    }

    public TextFieldComponent(Window iScrollable, double d) {
        super((Window)iScrollable2, "", d);
        TextFieldComponent textFieldComponent = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = textFieldComponent;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        h = new Object[76];
        i = new String[76];
        TextFieldComponent.b();
        long l = a ^ 0x29496DB77A5CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 2518272946341153315L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 9;
            case 2 -> 40;
            case 3 -> 33;
            case 4 -> 63;
            case 5 -> 27;
            case 6 -> 4;
            case 7 -> 22;
            case 8 -> 2;
            case 9 -> 18;
            case 10 -> 12;
            case 11 -> 59;
            case 12 -> 60;
            case 13 -> 26;
            case 14 -> 3;
            case 15 -> 21;
            case 16 -> 45;
            case 17 -> 35;
            case 18 -> 43;
            case 19 -> 31;
            case 20 -> 11;
            case 21 -> 15;
            case 22 -> 37;
            case 23 -> 56;
            case 24 -> 1;
            case 25 -> 41;
            case 26 -> 32;
            case 27 -> 42;
            case 28 -> 6;
            case 29 -> 39;
            case 30 -> 29;
            case 31 -> 50;
            case 32 -> 25;
            case 33 -> 16;
            case 34 -> 46;
            case 35 -> 34;
            case 36 -> 54;
            case 37 -> 5;
            case 38 -> 30;
            case 39 -> 7;
            case 40 -> 17;
            case 41 -> 36;
            case 42 -> 23;
            case 43 -> 57;
            case 44 -> 14;
            case 45 -> 61;
            case 46 -> 49;
            case 47 -> 28;
            case 48 -> 24;
            case 49 -> 13;
            case 50 -> 48;
            case 51 -> 8;
            case 52 -> 58;
            case 53 -> 38;
            case 54 -> 52;
            case 55 -> 47;
            case 56 -> 53;
            case 57 -> 19;
            case 58 -> 44;
            case 59 -> 0;
            case 60 -> 51;
            case 61 -> 62;
            case 62 -> 20;
            default -> 55;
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
        TextFieldComponent.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = h;
        h[0] = "\u0016N\u001c\u0018q@\nT\u001eDkT\u001aWUUo\\\u001cR\u000f\u0018bE\u0010\u0012\u000e_-B\u0010R\u001fYt\u001b\u001aS\u0015Bf[\r\u0012\u0018YnE\u0016R\u001eXw\u001b-Y\u0003BE\\\u001cP\u001fulX\tS\u0015SmA";
        objectArray[1] = "\u000f/]>\u001f[\u0004 LqbC\u0017'E8";
        objectArray[2] = "?>\u001eDd{#$\u001c\u0018~o3'W\ty|5b\f\u001e\u007fb#b-\u0003{k\"";
        objectArray[3] = "*\bj8g\u00006\u0012hd}\u0014&\u0011#uy\u001c \u0014y8t\u0005,Tx\u007f;\u0002,\u0014iyb[&\u0015cbp\u001b1Tnyx\u0005*\u0014hxa[\u0011\u001fubV\u001a(\nbxp\u001b1";
        objectArray[4] = "-H";
        objectArray[5] = "w]\u0013PkEkG\u0011\fqQ{DZ\u001duY}A\u0000Px@q\u0001\u0001\np\\k\u0001\u001b\u001csU{[\u0007PMU`[2\u0017|\\|";
        objectArray[6] = "4\u0013\u0019mj\r4\u0013\u000e1f\u0002.X\u000e/f\u0017))\\v6";
        objectArray[7] = Character.TYPE;
        TextFieldComponent.i[7] = "java/lang/Character";
        objectArray[8] = Boolean.TYPE;
        TextFieldComponent.i[8] = "java/lang/Boolean";
        objectArray[9] = Double.TYPE;
        TextFieldComponent.i[9] = "java/lang/Double";
        objectArray[10] = Void.TYPE;
        TextFieldComponent.i[10] = "java/lang/Void";
        objectArray[11] = "v\u0016e\u001bk\u0019j\fgGq\rz\u000f,Vv\u001e|JqPm\u0018p\ne\u001bJ\tm\u0010k[~";
        objectArray[12] = "\u0018\r";
        objectArray[13] = "\u000e\u0001\u001e!\u001c$\u0010\t\u0004nT$\n\u0003\u001c)]?J#\u0007.A$\t\u0005\u001a";
        objectArray[14] = "}@\u0013Fb\u001baZ\u0011\u001ax\u000fqYZ\u000b|\u0007w\\\u0000Fy\u0003b^Z\u001au\u0000vW\u0006F\u027d";
        objectArray[15] = Integer.TYPE;
        TextFieldComponent.i[15] = "java/lang/Integer";
        objectArray[16] = "H9/\u000bo C6>D\u000e.H=:\u001e";
        objectArray[17] = "\u001a}9DQ\u001c\u0006g;\u0018K\b\u0016dp\tO\u0000\u0010a*DB\u0019\u001c!+\u0003\r\u001e\u001ca:\u0005TG\u0016`0\u001eF\u0007\u0001!\t\u0003M\r\u001ax\u001d\u0005M\u001d\u0010a*";
        objectArray[18] = "=P.kZ4#X4$\u001249R,c\u001b/ya*o\u0010(4P,o";
        objectArray[19] = "PpkJ1\u0010Lji\u0016+\u0004\\i\"\u0007/\fZlxJ\"\u0015V,~\u0001-\u0001Zp\"\u0002,\u000bK,E\",\u000bKPi\n'\u0000Mg~";
        objectArray[20] = "ab!\u0002\u0019\u0006}x#^\u0003\u0012m{hO\u0007\u001ak~2\u0002\n\u0003g>4I\u0005\u0017kbhe9\u0016`t#^\u000e\u0001<T";
        objectArray[21] = "\u0017_E%m/\u000bEGyw;\u001bF\fhs3\u001dCV%~*\u0011\u0003Pnq>\u001d_\fBL9\u0011^Qdm;\u001aAG";
        objectArray[22] = "DI#HjNY\\{j+CAZ";
        objectArray[23] = "\u0018Rb\u001bN{\u0014[>zJm\u0002o:\u001eXm~\bc\u000bCbNN6@A\u0000";
        objectArray[24] = "\t82!\u001b<V''4$fT$- X[_/<Z\u001d7C9\"j[b\b;@e\u001df[;{%Yg[_";
        objectArray[25] = ":/7\u0012T:6&ks\u0262Ab2;LR/2+\u007fC";
        objectArray[26] = "\u0012tE\\v\u001a\u001ejS\u001bHK\u0013mbZ2E\u0018~fG$X\u001e\u0011\u0000\u00169B\u001c!FCr@~/G\u001bwI\u0010\u007f^_x$";
        objectArray[27] = "{?!'\u001c}$ 42#)-$\u0013=L&$9<<_\u000b&4\u000b;XF)?bcL*<:o1#";
        objectArray[28] = "p[\u0012q\\\u00013\u0019\u0013*d\u001d#\u001a\r}\bet\u001fK/\t\u000b$\u0006\u000f d[p\u001e\u001d~\u0000\u00070\u0019H\u0010";
        objectArray[29] = "dQ9gV]\"\u0004re4\u0016 \u000b3}N\f;\u000eHhS\\b\u000e$}VQ0a!f\u0005R2\r4c\b\u0000]XxpR\u000fm\u001e-;Pm";
        objectArray[30] = " \u001b\rq\u0002\u000b\u007f\u0004\u0018d=_v\u0000?kRP\u007f\u001d\u0010jA]w|F:LVyL\u0000o\u0007T\u001b";
        objectArray[31] = "\u001fS)\u001a7d\u001e\u001c,\tP\u01b0/Rk\u0007;:K\u000e+\u0000nT\u0010U0\u00114oP\u00111\u0011P";
        objectArray[32] = "2\u0017V=\u0003Um\bC(<\u0001d\fh'G\u0016m\u0019U\u001aQ\u001eup\u001dvM\bk@[#\u0006\n\t";
        objectArray[33] = "\"MhdGB.S~#y\u00104AkE\u0005\u0006/N{\u001e@L?Nv.\u0006\u0019tL\u0014 \u0007AqEzp\u001e\u0005~(*`DC#Fzy\u0000LNAs/F\u0013\"Tv\"\u0014|pV)!\u0014\u0012 Om.y";
        objectArray[34] = ")JJ2F1mV^g=\u048f\u0013\u0000S?\u0004m(\tJc[\\,\tR2YglMS2=";
        objectArray[35] = "\u0002z-r\u000bP]e8g4\u0010Ta\u0014i]\u0011Pv#dN%Xy#dNkRm/7H\u0015I!ef4T\u0000|6m\u000f\u0014D}6\t";
        objectArray[36] = "8t7\u007f\u0003Y4}k\u001e\u0007O\"Hgr\u0014B^)x#WO0yagX\"";
        objectArray[37] = "\u00003\u001b}srW'Y4\u00152kfU2*.\u00056Lv%";
        objectArray[38] = "vf\b\u0011\u0006@!rJX`\u001epqv\u0004\u0006\rG`^\u000f\r\u000bpw8\u000f\u0005\rg3\u0006\u0003\u001b\u001b \r";
        objectArray[39] = "A4,#Q|\u0007ag!37\u0005n&9I-\u001ek],T}Gk19Qp\u0015\u0004duB*\u001a4\" \t(x";
        objectArray[40] = "\u0011\u001ao\u001c\"LN\u0005z\t\u001d\rG\u0006p\u001b\u001dH\u0013\u001ct\u0003&\bW\u001dtg";
        objectArray[41] = "\ta'UE{\b.\"F\"\u054a9`eHI%]<%O\u001cK";
        objectArray[42] = "P\f\u0012,> \bDP.R\u0234aM[%4sQ\u000b\u000en6\u0011XD\u001a20!\u001e\u0011Q0R";
        objectArray[43] = "\u0002}@]_U\u000et\u001c<].X.\u0010S\u000b\u0015Y\u007f\u0010W4\u0012T\u007f\u001e\u0003\u000f\u0013\u0005\u007f\u001a<";
        objectArray[44] = " J2(\t\u0013!\u00057;n\u03f8\u0010Kp5\u0005Mt\u001702P#";
        objectArray[45] = "\bIb|N<\u0004@>\u001d\u00f8GT\u00107|\u001d#\u0017R6'";
        objectArray[46] = "l4cE6I`=?$\u011024)o\u001b0\\d0+\u0014";
        objectArray[47] = "&A,\u0019\u0015m0\u0010'Z(z1\u0016c|E}7\u0016zIL{KAb\u001b\u0017{%\u0011{_\u0018\u0016u\u0001!\u0019Ex%\u0018e\u0016((5B#KFx,\u0006,&\u0016hv@qHFq2O\u001cOO't\u0010pZJ*&\u007f#\u001fI\u007f/Dc[H\u007fK";
        objectArray[48] = "\u0019aT\u0003`7\u0015h\bbj71e\u000e\u001fp!\u0013\u0002[Xt'\u0011f\u0007\u0018sr\u007f";
        objectArray[49] = "^\u0013U\r>_\u0018F\u001e\u000f\\\u0015\n[@\u00027\u0002.G@ke_\u0016EF[#\n]G$Rl\u001e\u0001A\u0014\u00149U\u0003#\u001d[-\t\u0005\u0013[\u000ef\u000bg";
        objectArray[50] = "\u0014n\u001a\u001c~+\u0018gF}\u027aPL7T\u0016{4\u0010wSC";
        objectArray[51] = "sb>_0O\u007fkb>4YiMnE#P|pQW?Ix\u00016\u000e*Rw1p[aP\u0015";
        objectArray[52] = "i7K(\t\u001a/b\u0000*kK+J_6\u0017[P9\u00001\u0000D4e@6U*";
        objectArray[53] = "u\u007fb/\\\u0006yv>NL\u0010oR4%J\u0006~pSp\r\u0002xr7,M\u0005-\u001clwV\u0014w',3W\u0014\u0013";
        objectArray[54] = "`Iz3O\nl@&R\u0213q8\u001049J\u0015dP3l";
        objectArray[55] = "\u001a,CC|\u000fK1SV\u00050.\u0003i$k\u0019\u000f-AT:\u0004\u001f8";
        objectArray[56] = "x-\bO*\u001at$T./\u0006u3BC-a tFE/\u0005|4A\u0010";
        objectArray[57] = "Yg\u0014\u0017uA\u0006x\u0001\u0002J\u0015\u000f|&\r%\u001a\u0006a\t\f6!\u001ei\u001c\u0010\u0012\u001d\u0019\u0000\u000f\u000b{E\rl\u001a\u000ev\u0017b";
        objectArray[58] = "-I5#U(rV 6j|{R\f%\u0010hqT\u001f?\u0011rjO >jzq\u001fx7\u0006ot\u0012*X";
        objectArray[59] = "\u00029*\u0006lkU-hO\n*ildI57\u0007<}\r:";
        objectArray[60] = ")w\u00038d\u0019%~_Y\u022abv$C?mR0q\b=";
        objectArray[61] = "k\t.)]jg\u0000rHY|q*r)Yqqj!6\u000b.`\u0004q/O!\r";
        objectArray[62] = "1@\u0016Y\u0002rfTT\u0010d,7W|F\u0002/7QKQd.d\u001b\u0019\u0016\u001f85\u0010Z+";
        objectArray[63] = "uU\u001d6VoaA@?<+\u007fK*4](cT\u000b\u0015[#\u0018\fH>U7#L\f?US";
        objectArray[64] = "\b\b9X\u0015F\u001c\u001cdQ\u007f\u0001\u000e\u000f.J\u0018\u0000/\t%1A\u0004XQ8_\u0011\u001d\u001c^U\u000f\u0001GZ\u0003;_\u0018\u0003UnkOBE\b\u0000;V\u0006JeP+\f@\u0017\u000b\u00002HOzZW4X\u001bA\u001a\u00135X\u007f";
        objectArray[65] = "K%\tibXCf\u0000`\u0007^\u0011\u007f\u0004({7\u0010$\r(9I\u001cpS4\u0007\bCu\u00004<H\u0007t\u0000P";
        objectArray[66] = "\u000brSDO7H0R\u001fw)\\3ZYwl\b)^AL,L(^%";
        objectArray[67] = "$C\u00030:\\(J_Q\u01c0'x\u001aV0iC;XWk";
        objectArray[68] = "izT\u001a\u0000M-f@O{\u00ceS0M\u0017B\u0011h9TK\u001d ";
        objectArray[69] = "\u0004\u0010-\ngo\b\u0019qkpy\u0012\u000fR\nap\u000es'\f~o]Hx\u0013kz";
        objectArray[70] = "9\u001a`~\u00001f\u0005uk?ab\u0014hYNro\u0011\u00128\u0005w:Ly5Mh:},?@al\u0019p\u007fG4\u0002";
        objectArray[71] = ":{(uiUkf8`\u0010J9a\t]Z%=zb-\u007fI(\u007fo\u007f\u0010";
        objectArray[72] = "Y\u0018N\u0015%\u0018\u000e\f\f\\CHI3\u0019\u0019.S_\u001f~Y=\u0014\r\u001e\u0010\t$P\u0002s@\u0019~\u0016_\u001d\u0010\u0000:\u00192MD\u0018(GV\u0011\u0004\u001f})";
        objectArray[73] = "Fni@(_\u0019q|U\u0017\u0007\u0010xGJo\t\u0011\tr\\&[\u0012egY+\t}`|\n(\u000b\u0011uy\u0007zd\u0014n*\u0004x\b\u0001k'V\u0017ZGvpUs\u0006\u0007q%;";
        objectArray[74] = "Yo%>,sUq3y\u0012\"Xv\u0017#t1ug8+r154'y- [d>=\"M";
        Object[] objectArray2 = objectArray;
        objectArray[75] = "w\u0012}mb!{\u001b!\f\u0272Z @,5l5(\u0003%<";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextFieldComponent.e(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                TextFieldComponent.h[n] = clazz = Class.forName(i[n]);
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
        Field field = TextFieldComponent.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextFieldComponent.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = TextFieldComponent.e(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = TextFieldComponent.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextFieldComponent.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextFieldComponent.c(clazz3, string2, clazz2)) != null) {
                    TextFieldComponent.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextFieldComponent.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextFieldComponent.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextFieldComponent.f(1141428885582189L, 0L);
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
        Method method = TextFieldComponent.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextFieldComponent.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = TextFieldComponent.e(l, l2);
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
                clazz3 = TextFieldComponent.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextFieldComponent.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextFieldComponent.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextFieldComponent.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextFieldComponent.f(1141428885582189L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextFieldComponent.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextFieldComponent.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextFieldComponent.f(1141428885582189L, 0L);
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
            if (c == '\u00a2' || c == '\u00d8' || c == 'x' || c == '\u00ea') {
                field = TextFieldComponent.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'x' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextFieldComponent.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'S' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TextFieldComponent.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/content/component/TextFieldComponent" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextFieldComponent.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
}

