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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.impl.JsonSerializableImpl2;
import org.rusherhack.client.impl.ListHudElementImpl4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ListHudElementImpl5;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.local.LocalAccess;

public final class ListHudElement$ListItem$6
extends ListHudElement$ListItem {
    public final /* synthetic */ ListHudElementImpl5 field41;
    private final JsonSerializableImpl2 method22;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final Object[] j;
    private static final String[] k;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public double getHeight() {
        double d;
        block5: {
            ListHudElement$ListItem$6 c_DDF1A8;
            ListHudElement$ListItem$6 c_DDF1A82;
            block4: {
                long l = b ^ 0x70C0259AA56FL;
                boolean bl = ListHudElementImpl4.invoke43();
                ListHudElement$ListItem$6 c_DDF1A83 = c_DDF1A82 = iFontRenderer;
                c_DDF1A8 = c_DDF1A83;
                d = super.getHeight();
                try {
                    try {
                        if (bl) break block4;
                        if (!((Boolean)c_DDF1A8.field41.decrypt2.getValue()).booleanValue()) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ListHudElement$ListItem$6.a(class_1512);
                    }
                    c_DDF1A8 = c_DDF1A82;
                }
                catch (class_151 class_1513) {
                    throw ListHudElement$ListItem$6.a(class_1513);
                }
            }
            IFontRenderer iFontRenderer = c_DDF1A8.getFontRenderer();
            d += (iFontRenderer.getFontHeight() + 1.0) * (double)c_DDF1A82.method22.method51().size();
        }
        return d;
    }

    @Override
    public void render(RenderContext object, int n) {
        block6: {
            int n2;
            ListHudElement$ListItem$6 c_DDF1A8;
            ListHudElement$ListItem$6 c_DDF1A82;
            Object object2;
            long l;
            block5: {
                l = b ^ 0x68581EC0824AL;
                CallSite callSite = ListHudElement$ListItem$6.c("\u00f6", (long)10292419815312771L, (long)l);
                c_DDF1A82 = object2;
                try {
                    try {
                        ListHudElement$ListItem$6 c_DDF1A83 = c_DDF1A82;
                        c_DDF1A8 = c_DDF1A83;
                        super.render((RenderContext)object, n);
                        if (callSite != false) break block5;
                        if (ListHudElement$ListItem$6.c("\u00e4", (Object)((Boolean)((Object)ListHudElement$ListItem$6.c("\u00e4", (Object)ListHudElement$ListItem$6.c("\u00f4", (Object)ListHudElement$ListItem$6.c("\u00f4", (Object)c_DDF1A8, (long)12135279547798005L, (long)l), (long)12029526545745853L, (long)l), (long)12284160446874101L, (long)l))), (long)10686637885100604L, (long)l) == false) break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ListHudElement$ListItem$6.c("\u00f6", (Object)class_1512, (long)10552679924962490L, (long)l);
                    }
                    c_DDF1A8 = c_DDF1A82;
                }
                catch (class_151 class_1513) {
                    throw ListHudElement$ListItem$6.c("\u00f6", (Object)class_1513, (long)10552679924962490L, (long)l);
                }
            }
            object = ListHudElement$ListItem$6.c("\u00e4", (Object)c_DDF1A8, (long)12089061219262298L, (long)l);
            reference var6_6 = ListHudElement$ListItem$6.c("\u00e4", (Object)object, (long)11126686572760732L, (long)l) + 1.0;
            int n3 = n2 = 2 & 5;
            while (n3 < ListHudElement$ListItem$6.c("\u00e4", (Object)ListHudElement$ListItem$6.c("\u00e4", (Object)ListHudElement$ListItem$6.c("\u00f4", (Object)c_DDF1A82, (long)11958391919322143L, (long)l), (long)12212979222754605L, (long)l), (long)10257632509418187L, (long)l)) {
                object2 = (String)((Object)ListHudElement$ListItem$6.c("\u00e4", (Object)ListHudElement$ListItem$6.c("\u00e4", (Object)ListHudElement$ListItem$6.c("\u00f4", (Object)c_DDF1A82, (long)11958391919322143L, (long)l), (long)12212979222754605L, (long)l), (int)n2, (long)10384472256118460L, (long)l));
                long unused0 = 0x42E6C1B8197D7594L ^ l;
                object2 = ListHudElement$ListItem$6.c("\u00f6", n2 + (2 ^ 3) + ". " + (String)object2, (long)10719742497971537L, (long)l);
                ListHudElement$ListItem$6.c("\u00e4", (Object)object, (Object)object2, (double)10.0, (double)var6_6, (int)ListHudElement$ListItem$6.c("\u00e4", (Object)c_DDF1A82, (int)n, (long)10840238579692284L, (long)l), (long)11066289226059696L, (long)l);
                var6_6 += ListHudElement$ListItem$6.c("\u00e4", (Object)object, (long)11126686572760732L, (long)l) + 1.0;
                n3 = ++n2;
            }
        }
    }

    @Override
    public boolean shouldRemove() {
        boolean bl;
        block5: {
            block6: {
                long l = b ^ 0x3B57EFED90DFL;
                boolean bl2 = ListHudElementImpl4.invoke43();
                try {
                    try {
                        ListHudElement$ListItem$6 c_DDF1A8 = this;
                        bl = c_DDF1A8.field41.field147(c_DDF1A8.method22);
                        if (bl2) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ListHudElement$ListItem$6.a(class_1512);
                    }
                    return 3 >> 1;
                }
                catch (class_151 class_1513) {
                    throw ListHudElement$ListItem$6.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public class_2561 getText() {
        String string;
        ListHudElement$ListItem$6 c_DDF1A8;
        String string2;
        long l;
        block10: {
            boolean bl;
            IKey iKey;
            block11: {
                block12: {
                    IKey iKey2;
                    boolean bl2;
                    block8: {
                        IKey iKey3;
                        block9: {
                            l = b ^ 0x56B136EC3739L;
                            bl2 = ListHudElementImpl4.invoke43();
                            c_DDF1A8 = string2;
                            iKey2 = iKey3 = RusherhackImpl49.field381.invoke113().getBind(c_DDF1A8.method22);
                            try {
                                try {
                                    if (bl2) break block8;
                                    if (!(iKey2 instanceof NullKey)) break block9;
                                }
                                catch (class_151 class_1512) {
                                    throw ListHudElement$ListItem$6.a(class_1512);
                                }
                                long unused0 = 0x41F612E1EDFB0D9AL ^ l;
                                string = "7_ ^7_&";
                                break block10;
                            }
                            catch (class_151 class_1513) {
                                throw ListHudElement$ListItem$6.a(class_1513);
                            }
                        }
                        iKey2 = iKey3;
                    }
                    try {
                        try {
                            iKey = iKey2;
                            bl = iKey2 instanceof KeyboardKey;
                            if (bl2) break block11;
                            if (bl) break block12;
                        }
                        catch (class_151 class_1514) {
                            throw ListHudElement$ListItem$6.a(class_1514);
                        }
                        bl = 2 ^ 3;
                        break block11;
                    }
                    catch (class_151 class_1515) {
                        throw ListHudElement$ListItem$6.a(class_1515);
                    }
                }
                bl = false;
            }
            string = iKey.getLabel(bl);
        }
        string2 = string;
        long unused1 = 0x5D3F9375D0252563L ^ l;
        return class_2561.method_43470(c_DDF1A8.method22.getName() + " - " + (String)string2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public double getWidth() {
        double d;
        block11: {
            double d2;
            block10: {
                int n;
                ListHudElement$ListItem$6 c_DDF1A8;
                ListHudElement$ListItem$6 c_DDF1A82;
                boolean bl;
                long l;
                block9: {
                    l = b ^ 0x3F4AFA4E97BFL;
                    bl = ListHudElementImpl4.invoke129();
                    ListHudElement$ListItem$6 c_DDF1A83 = c_DDF1A82 = this;
                    c_DDF1A8 = c_DDF1A83;
                    d2 = super.getWidth();
                    try {
                        try {
                            if (!bl) break block9;
                            if (!((Boolean)c_DDF1A8.field41.decrypt2.getValue()).booleanValue()) break block10;
                        }
                        catch (class_151 class_1512) {
                            throw ListHudElement$ListItem$6.a(class_1512);
                        }
                        c_DDF1A8 = c_DDF1A82;
                    }
                    catch (class_151 class_1513) {
                        throw ListHudElement$ListItem$6.a(class_1513);
                    }
                }
                IFontRenderer iFontRenderer = c_DDF1A8.getFontRenderer();
                int n2 = n = 2 & 5;
                while (n2 < c_DDF1A82.method22.method51().size()) {
                    block12: {
                        double d3;
                        Object object = c_DDF1A82.method22.method51().get(n);
                        long unused1 = 0xF3B426503520BF5L ^ l;
                        object = n + (3 & 5) + ". " + (String)object;
                        d = iFontRenderer.getStringWidth((String)object) + 10.0;
                        try {
                            try {
                                if (!bl) break block11;
                                double d4 = d - d2;
                                n2 = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                                if (!bl) continue;
                            }
                            catch (class_151 class_1514) {
                                throw ListHudElement$ListItem$6.a(class_1514);
                            }
                            if (n2 <= 0) break block12;
                        }
                        catch (class_151 class_1515) {
                            throw ListHudElement$ListItem$6.a(class_1515);
                        }
                        d2 = d3;
                    }
                    n2 = ++n;
                }
            }
            d = d2;
        }
        return d;
    }

    public ListHudElement$ListItem$6(ListHudElementImpl5 c_E62C16, ListHudElement listHudElement, JsonSerializableImpl2 object) {
        ListHudElement$ListItem$6 c_DDF1A8 = object2;
        Object object2 = object;
        object = c_DDF1A8;
        ((ListHudElement$ListItem$6)object).field41 = c_E62C16;
        ((ListHudElement$ListItem$6)object).method22 = object2;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x15EE;
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ListHudElement$ListItem$6", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            ListHudElement$ListItem$6.d[n2] = ListHudElement$ListItem$6.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListHudElement$ListItem$6.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListHudElement$ListItem$6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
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
            case 0 -> 19;
            case 1 -> 22;
            case 2 -> 44;
            case 3 -> 20;
            case 4 -> 21;
            case 5 -> 57;
            case 6 -> 56;
            case 7 -> 12;
            case 8 -> 11;
            case 9 -> 37;
            case 10 -> 31;
            case 11 -> 41;
            case 12 -> 29;
            case 13 -> 39;
            case 14 -> 62;
            case 15 -> 16;
            case 16 -> 15;
            case 17 -> 32;
            case 18 -> 33;
            case 19 -> 18;
            case 20 -> 53;
            case 21 -> 42;
            case 22 -> 1;
            case 23 -> 35;
            case 24 -> 13;
            case 25 -> 27;
            case 26 -> 55;
            case 27 -> 24;
            case 28 -> 28;
            case 29 -> 58;
            case 30 -> 2;
            case 31 -> 38;
            case 32 -> 40;
            case 33 -> 59;
            case 34 -> 0;
            case 35 -> 9;
            case 36 -> 17;
            case 37 -> 47;
            case 38 -> 36;
            case 39 -> 51;
            case 40 -> 14;
            case 41 -> 43;
            case 42 -> 61;
            case 43 -> 52;
            case 44 -> 8;
            case 45 -> 48;
            case 46 -> 30;
            case 47 -> 23;
            case 48 -> 10;
            case 49 -> 5;
            case 50 -> 45;
            case 51 -> 3;
            case 52 -> 4;
            case 53 -> 60;
            case 54 -> 50;
            case 55 -> 25;
            case 56 -> 6;
            case 57 -> 7;
            case 58 -> 63;
            case 59 -> 26;
            case 60 -> 46;
            case 61 -> 49;
            case 62 -> 54;
            default -> 34;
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
        ListHudElement$ListItem$6.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "\u0014Nwdw\u000b\bTu8m\u001f\u0018W>)i\u0017\u001eRddl\u0013\u000bP>\u0533";
        objectArray[1] = "Pb)YVeLx+\u0005Lq\\{`\u0014HyZ~:YM}O|`\u018c";
        objectArray[2] = "W\u0007I`\u001eRK\u001dK<\u0004F[\u001e\u0000-\u0000N]\u001bZ`\u0005JH\u0019\u0000\u02e8";
        objectArray[3] = "\u0002)\u000e\u0001(O\u001e3\f]2[\u000e0GL5H\bu\u001aJ.N\u00045\u000e\u0001\u0018U\u00027\fN4i\b/\u001dF4]";
        objectArray[4] = "\u0005];\u001b^P\u0019G9GDD\tDrV@L\u000fA(\u001bMU\u0003\u0001:PMQ\u001f]9\u001bDP\u000e\u0001\u0010\\_Q\"Z8p@@\u0007J2A\bi\u0003\\(|X@\u0007";
        objectArray[5] = "B/Ts\u0002\u0004^5V/\u0018\u0010N6\u001d>\u001c\u0018H3Gs\u0011\u0001DsA8\u001e\u0015H/\u001d;\u001f\u001fYsz\u001b\u001f\u001fY\u000fV3\u0014\u0014_8A";
        objectArray[6] = "z`[)\u0005\ndhAfg\u0016cu";
        objectArray[7] = "y7^\u0010}Ae-\\LgUu.\u0017]`FskJ[{@\u007f+^\u0010\\Qb1PPh";
        objectArray[8] = "\u0004^+K`\u0014\u000fQ:\u0004\u0001\u001a\u0004Z>^";
        objectArray[9] = "R:W,@/Y5Fc=7J2O*";
        objectArray[10] = Double.TYPE;
        ListHudElement$ListItem$6.k[10] = "java/lang/Double";
        objectArray[11] = Integer.TYPE;
        ListHudElement$ListItem$6.k[11] = "java/lang/Integer";
        objectArray[12] = "qMb\u0002\u0004fqMu^\bik\u0006u@\b|lw'\u0019X";
        objectArray[13] = "3HLADb/RN\u001d^v?Q\u0005\fZ~9T_A_z,V\u0005\u0161";
        objectArray[14] = Boolean.TYPE;
        ListHudElement$ListItem$6.k[14] = "java/lang/Boolean";
        objectArray[15] = ",fa\u007f2\f'ip0^\u000f)kr\u007fr";
        objectArray[16] = "qezjEem\u007fx6_q}|3'Xb{9\u007f-Yt0Ut*S]\u007fy|#Rb\\vn!";
        objectArray[17] = "\u0001;_j$Q\u001d!]6>E\r\"\u0016'9V\u000bgZ-8@@\u0000z-8@\u000f+T!";
        objectArray[18] = "JXH\n:MVBJV YFA\u0001G'J@\u0004MM&\\\u000bAJ]fqnOV";
        objectArray[19] = "\u0017ku\f=E\u0017kbP1J\r bN1_\nQ3\u0017f\u001d";
        objectArray[20] = "\u0004&NG-\u0002\u0004&Y\u001b!\r\u001emY\u0005!\u0018\u0019\u001c\u000f[u[";
        objectArray[21] = "\u0007UV\u001a[V\u001bOTFAB\u000bL\u001fWEJ\rIE\u001a\u0476";
        objectArray[22] = "|p+^O\u007f`j)\u0002Ukpib\u0013Qcvl8^Tgcnb\u0170";
        objectArray[23] = "&/\u0004d\u0013x:5\u00068\tl*6M)\rd,3\u0017d\u0000} s\u0005/\u0000y</\u0006d\u0002b$0\u0002$\u0005#(/\u0004d$c*5\u0002$\u0015_,;\u00068\u0004c*8";
        objectArray[24] = ";}\u001atk\n;}\r(g\u0005!6\r6g\u0010&G[i2[";
        objectArray[25] = "t~uE\nKz\u007fo%\u01c1.}*bIJ\u001f}{vY";
        objectArray[26] = "\u0007D\u0019]v0^\u000e\u001f\n\t\u0178=F\bP`eV\u001d\u0012Xr";
        objectArray[27] = "^w\u000e\u0019].\u0005(\u000e\u001c,;\b4 \u0014J(?%\b\u001fA.\b2nHKi\t1Q\u0012Sd[H";
        objectArray[28] = "\n~aR!+\u0004\u007f{2\u00f4N\u0000(g\\guYba\u000b";
        objectArray[29] = "9Au$5b9\u0010a4L\u04e4\u0000G{wucg\u001bqwtS";
        objectArray[30] = "\re! \n^W?<+m\\]y\u0013x\tN]\u0005pa\f\tY5v{\u0000I0";
        objectArray[31] = "\u0015\u001c9\u0014g LV?C\u0018\u0196/\u001dy\u0011tb\u001e\u001d(\u0005d\u001b\u001e_{\u0002irNN\"\u0005\u0018";
        objectArray[32] = "_P6#}C\u0005H;q\u0004\u0013\tKP3~\u001d\u0002XT.h\u0000\u000475+x\u0017^G5+v\u001fd\be1hE\u0002I0\u007fy|";
        objectArray[33] = "n\u0013\r\n% 2\u0019\r\u000b\u0015<3\u0004_3*=(\u0013O^ey1\u00062";
        objectArray[34] = "\u0004p\u0011$+T\u0004?\te\u001a\u023e5\u007f\u0012mb_\\/\u00034e.";
        objectArray[35] = "'v\u0010z\u007f5{|\u0010{O=vo/|5(~nB3q1k\u0013\u00123.hr#\u0014)\"(\u001b";
        objectArray[36] = "a$N\bteadB\u0006\u0015;fiu\u000bs8\u000b~Q\rtd1wM\u0017dT`o\u000f\no(hw\u0006Z\u0015";
        objectArray[37] = "deV3-djdLS}\u0001dzC2*kml\u00153\u00141%bKm~834JS";
        objectArray[38] = "j+P \u0007\u0019jdHa6\u0575[$SiN\u00122tB0Ic";
        objectArray[39] = "\u0014\u0000$P\u0012;\u0006\u001exMm3\u001a\u0006'P\u0004?#\b'@\u0000YL\u001a{E\u001c0\u001c\u000b\"Bm";
        objectArray[40] = "[.V2}7JxS=\u0006<Z4\\dj\u000e\u000bs\u0000<>Y\t,@h<)\t,N`\u00064\r.CnybF0G\u0003";
        objectArray[41] = ">\u000e\u001d\f0@>_\t\u001cI\u001ejH0\t,\u001c\u0007\n\u0012\u001c\"Kw\n\u0012\u0012*q";
        objectArray[42] = "8[(yKoc\u0004(|:zn\u0018\u0003t^rydwi@p~\t8-Ye\u0003[2i_hn\u0014vpJ\u0015";
        objectArray[43] = ".<KA\u001e(.\"UZn\u04a3C/VIU/:0WAWJ";
        objectArray[44] = "\u0013g\u0019o%V\u001b\u007f\u0010?_E\u0015amf5G\u001c\u001d\u0018tgR\ttHe>Ux#Ms4\u0010\b#M}<*";
        objectArray[45] = "\bj\bz|=Rr\u0005(\u0005nIdJMyxRkZ\u0016e8\r1\u000exuhLj5)k|_4Sh>2N\r\nx{n\nkK-5\u007f32Ol`\u007f^}\u000buu\u0002\fcKz<dM6\u0005k\u0005";
        objectArray[46] = "8vaM\b;bnl\u001fqknm\u0012F\u0017xC|=N\u0011x\u0003.2_\u001d=eog\u0011\f\u0004";
        objectArray[47] = "+5\u001aPe+++\u0004K\u0015\u0381F%\u0019D\u007f9$%\u0007Zd";
        Object[] objectArray2 = objectArray;
        objectArray[48] = "V<j(\f'C3m.oj93r7\u0004|I3r9\fF\u0007ij U6\u0007id(o";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListHudElement$ListItem$6.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                ListHudElement$ListItem$6.j[n] = clazz = Class.forName(k[n]);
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
        Field field = ListHudElement$ListItem$6.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListHudElement$ListItem$6.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ListHudElement$ListItem$6.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElement$ListItem$6.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElement$ListItem$6.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElement$ListItem$6.c(clazz3, string2, clazz2)) != null) {
                    ListHudElement$ListItem$6.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElement$ListItem$6.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElement$ListItem$6.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElement$ListItem$6.f(602311937059971L, 0L);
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
        Method method = ListHudElement$ListItem$6.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListHudElement$ListItem$6.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ListHudElement$ListItem$6.e(l, l2);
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
                clazz3 = ListHudElement$ListItem$6.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElement$ListItem$6.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElement$ListItem$6.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElement$ListItem$6.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElement$ListItem$6.f(602311937059971L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElement$ListItem$6.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElement$ListItem$6.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElement$ListItem$6.f(602311937059971L, 0L);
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
            if (c == '\u00f4' || c == '\u00d3' || c == '\u00fe' || c == '\u00d2') {
                field = ListHudElement$ListItem$6.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListHudElement$ListItem$6.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListHudElement$ListItem$6.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListHudElement$ListItem$6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElement$ListItem$6.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElement$ListItem$6.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

