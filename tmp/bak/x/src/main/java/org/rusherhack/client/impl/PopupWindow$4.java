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
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.impl.JsonSerializableImpl;
import org.rusherhack.client.impl.ResizeableWindowImpl;
import org.rusherhack.client.impl.ResizeableWindowImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class PopupWindow$4
extends PopupWindow {
    private static final long b = RusherhackImpl47.a(-7582478811350212493L, -8932881138312162611L, MethodHandles.lookup().lookupClass()).a(179677942561121L);
    private static final String[] c;
    private static final String[] e;
    private static final Map j;
    private static final long k;
    private static final Object[] l;
    private static final String[] m;

    public PopupWindow$4(ResizeableWindowImpl iScrollable) {
        super(RusherhackImpl15.string74("Offline Login"), (Window)iScrollable, 150.0, 50.0);
        ComboContent comboContent;
        PopupWindow$4 c_C56476;
        long l;
        block5: {
            Object object;
            block4: {
                l = b ^ 0x3AE6F268AAFAL;
                CallSite callSite = PopupWindow$4.c("\u00c8", (long)-2614310449966143500L, (long)l);
                PopupWindow$4 c_C564762 = c_C56476 = object;
                long unused0 = 0x36778CE14CE9EF4BL ^ l;
                object = object = PopupWindow$4.c("J", (Object)c_C564762, (long)-2614584451817449073L, (long)l);
                try {
                    try {
                        if (callSite == false) break block4;
                        if (!(object instanceof SimpleView)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw PopupWindow$4.c("\u00c8", (Object)class_1512, (long)-2614481070674317751L, (long)l);
                    }
                    object = object;
                }
                catch (class_151 class_1513) {
                    throw PopupWindow$4.c("\u00c8", (Object)class_1513, (long)-2614481070674317751L, (long)l);
                }
            }
            iScrollable = (SimpleView)object;
            PopupWindow$4.c("\u00e4", (Object)iScrollable, (double)10.0, (long)-2614760785959573698L, (long)l);
        }
        long unused1 = 0x451815E0252EC747L ^ l;
        iScrollable = new TextComponent(c_C56476, (String)((Object)PopupWindow$4.c("\u00c8", "Username: ", (long)-2614372634520855672L, (long)l)));
        Object object = new TextFieldComponent(c_C56476, 100.0);
        PopupWindow$4.c("\u00e4", (Object)object, c -> {
            int n;
            block5: {
                int n2;
                block6: {
                    long l = b ^ 0x63E28DCA7475L;
                    boolean bl = ResizeableWindowImpl3.field359();
                    try {
                        try {
                            n = c.charValue();
                            n2 = (int)k;
                            if (!bl) break block5;
                            if (n != n2) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw PopupWindow$4.a(class_1512);
                        }
                        return 5 >> 2;
                    }
                    catch (class_151 class_1513) {
                        throw PopupWindow$4.a(class_1513);
                    }
                }
                n = 0;
                n2 = 1;
            }
            return n;
        }, (long)-2614160601010481144L, (long)l);
        ComboContent comboContent2 = comboContent = new ComboContent(c_C56476);
        PopupWindow$4.c("\u00e4", (Object)comboContent2, (Object)iScrollable, (Object)PopupWindow$4.c("\u00ed", (long)-2614428639347709981L, (long)l), (long)-2614641359566217334L, (long)l);
        PopupWindow$4.c("\u00e4", (Object)comboContent2, (Object)object, (Object)PopupWindow$4.c("\u00ed", (long)-2614118880631464987L, (long)l), (long)-2614641359566217334L, (long)l);
        long unused2 = 0x59C4C7AE4EE60F86L ^ l;
        PopupWindow$4 c_C564763 = c_C56476;
        ButtonComponent buttonComponent = new ButtonComponent(c_C564763, (String)((Object)PopupWindow$4.c("\u00c8", "QZz\\s", (long)-2613679453535988944L, (long)l)), () -> c_C564763.lambda$new$1((TextFieldComponent)object));
        PopupWindow$4 c_C564764 = c_C56476;
        PopupWindow$4.c("\u00e4", (Object)c_C564764, (Object)comboContent, (long)-2614216257393606074L, (long)l);
        PopupWindow$4.c("\u00e4", (Object)c_C564764, (Object)buttonComponent, (long)-2614216257393606074L, (long)l);
    }

    private /* synthetic */ void lambda$new$1(TextFieldComponent iScrollable) {
        long l = b ^ 0x165326AEE71DL;
        PopupWindow$4 c_C56476 = object;
        Object object = iScrollable;
        iScrollable = c_C56476;
        object = ((TextFieldComponent)object).getValue();
        try {
            if (!((String)object).isEmpty()) {
                RusherhackImpl49.field381.invoke44().string16(new JsonSerializableImpl((String)object, ""));
                ((PopupWindow)iScrollable).onClose();
            }
        }
        catch (class_151 class_1512) {
            throw PopupWindow$4.a(class_1512);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        l = new Object[42];
        m = new String[42];
        PopupWindow$4.i();
        j = new HashMap(13);
        long l = b ^ 0x38BC6663001DL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00fc\u00d3\u0085\u008b\"\u00cf\u008f\bt;\u00ef* \u0013\f\u008c \u00f5\u009bx9Q\u0097\u00b5\u009dM\u00e5\u00db\u00a0\u0014\u00b4SP\u00feG^)\u00feI\u0082\u00f3\u007f\u0086?\u00c5\u00dbAy\u000b \"\u0095H1\u008b\u009c2\u001e\u00c8\u000bQ\u00ac\u0006\u00bfte\u00d9\u00b1<\u00ee\\\u0000P\u00ce\u00f1\u008a\u00aaJ\u00d2hV ";
        int n2 = "\u00fc\u00d3\u0085\u008b\"\u00cf\u008f\bt;\u00ef* \u0013\f\u008c \u00f5\u009bx9Q\u0097\u00b5\u009dM\u00e5\u00db\u00a0\u0014\u00b4SP\u00feG^)\u00feI\u0082\u00f3\u007f\u0086?\u00c5\u00dbAy\u000b \"\u0095H1\u008b\u009c2\u001e\u00c8\u000bQ\u00ac\u0006\u00bfte\u00d9\u00b1<\u00ee\\\u0000P\u00ce\u00f1\u008a\u00aaJ\u00d2hV ".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = PopupWindow$4.d(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        c = stringArray;
        e = new String[3];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n6 = 1;
        while (true) {
            if (n6 >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l2 = -4582750473181618395L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                k = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                break;
            }
            byArray5 = byArray5;
            byArray5[n6] = (byte)(l << n6 * 8 >>> 56);
            ++n6;
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String d(byte[] byArray) {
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x62BB;
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])j.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/PopupWindow$4", exception);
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
            PopupWindow$4.e[n2] = PopupWindow$4.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PopupWindow$4.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PopupWindow$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int G(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (m[n3] != null) {
            return n3;
        }
        Object object = PopupWindow$4.l[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 46;
            case 1 -> 2;
            case 2 -> 0;
            case 3 -> 17;
            case 4 -> 37;
            case 5 -> 27;
            case 6 -> 4;
            case 7 -> 39;
            case 8 -> 30;
            case 9 -> 24;
            case 10 -> 16;
            case 11 -> 5;
            case 12 -> 58;
            case 13 -> 59;
            case 14 -> 62;
            case 15 -> 40;
            case 16 -> 54;
            case 17 -> 13;
            case 18 -> 18;
            case 19 -> 60;
            case 20 -> 28;
            case 21 -> 9;
            case 22 -> 12;
            case 23 -> 44;
            case 24 -> 25;
            case 25 -> 8;
            case 26 -> 10;
            case 27 -> 22;
            case 28 -> 31;
            case 29 -> 48;
            case 30 -> 53;
            case 31 -> 26;
            case 32 -> 7;
            case 33 -> 15;
            case 34 -> 21;
            case 35 -> 32;
            case 36 -> 20;
            case 37 -> 51;
            case 38 -> 34;
            case 39 -> 11;
            case 40 -> 49;
            case 41 -> 29;
            case 42 -> 42;
            case 43 -> 57;
            case 44 -> 55;
            case 45 -> 6;
            case 46 -> 19;
            case 47 -> 52;
            case 48 -> 3;
            case 49 -> 43;
            case 50 -> 41;
            case 51 -> 45;
            case 52 -> 61;
            case 53 -> 47;
            case 54 -> 38;
            case 55 -> 36;
            case 56 -> 23;
            case 57 -> 63;
            case 58 -> 35;
            case 59 -> 14;
            case 60 -> 56;
            case 61 -> 33;
            case 62 -> 1;
            default -> 50;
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
        PopupWindow$4.m[n3] = new String(cArray);
        return n3;
    }

    private static void i() {
        Object[] objectArray = l;
        l[0] = "0O\u00031m\u0010,U\u0001mw\u0004<VJ|s\f:S\u00101~\u00156\u0013\u0011v1\u00126S\u0000phK<R\nkz\u000b+\u0013'pr\u00070~\u000bqk\u00001I";
        objectArray[1] = "\u001bmr3dJ\u0007wpo~^\u0017t;~zV\u0011qa3wO\u001d1`t8H\u001dqqra\u0011\u0017p{isQ\u00001Btx[\u001bhVrxK\u0011qa";
        objectArray[2] = "Sd<\u0010\f}O~>L\u0016i_}u]\u0012aYx/\u0010\u001fxU8.WP\u007fUx?Q\t&_y5J\u001bfH8\u0018Q\u0013jSU4P\nmRb\u007f\u007f\u0010kTy)m\u0017lY";
        objectArray[3] = Void.TYPE;
        PopupWindow$4.m[3] = "java/lang/Void";
        objectArray[4] = "FT :dsZN\"f~gJMiwzoLH3:wv@\b2}8q@H#{a(_O\"c8U@K7xsP@C0";
        objectArray[5] = Double.TYPE;
        PopupWindow$4.m[5] = "java/lang/Double";
        objectArray[6] = "\u0005\nq=WX\u0019\u0010saML\t\u00138pID\u000f\u0016b=L@\u001a\u00148\u0559";
        objectArray[7] = "a\u001e}-Hda\u001ejqDk{UjoD~|$86\u0014";
        objectArray[8] = "M\r\u0002q\u0010>Q\u0017\u0000-\n*A\u0014K<\u000e\"G\u0011\u0011q\u0003;KQ\u0003:\u0003?W\r\u0000q\u0015\"L\u001b\n(L\u001bM\u000f\u0010/5\"L\u001b\n(";
        objectArray[9] = "\u0000Y.k!\"\u001cC,7;6\f@g&?>\nE=k2'\u0006\u0005<,} \u0006E-*$y\u0019B,2}\u0000\u0006E-*$\u0001\u0006N>";
        objectArray[10] = "0^\u00150M\u0006,D\u0017lW\u0012<G\\}S\u001a:B\u00060^\u00036\u0002\u0007w\u0011\u00046B\u0016qH]<C\u001cjZ\u000b+\u00021qQ\u0007:T\u0006_\\\u00076C\u001c";
        objectArray[11] = "I.qk\buB!`$umQ&im";
        objectArray[12] = "(i&35|4s$o/h$po~+`\"u53.d7wo\u03ce";
        objectArray[13] = Boolean.TYPE;
        PopupWindow$4.m[13] = "java/lang/Boolean";
        objectArray[14] = "1QI\"\u00067-KK~\u001c#=H\u0000o\u0018+;MZ\"\u001527\r[eZ57MJc\u0003l=L@x\u0011,*\rMc\u001921MKb\u0000l\nFVx2+;OJO\u001b/.L@i\u001a6";
        objectArray[15] = "P?6*W\u0012N7,e\u001f\u0012T=4\"\u0016\t\u0014\u000e2.\u001d\u000eY?4.";
        objectArray[16] = "[/xU'zG5z\t=nW61\u00189fQ3kU\u0391";
        objectArray[17] = "\u001f>[Qs,\u0003$Y\ri8\u0013'\u0012\u001cm0\u0015\"HQ\u045e";
        objectArray[18] = "Rd\u001ddOqN~\u001f8Ue^}T)QmXx\u000edTiMzT\u0192";
        objectArray[19] = "$zF\u0004^\u00108`DXD\u0004(c\u000fI@\f.fU\u0004E\b;d\u000f\u0456";
        objectArray[20] = "\t,gjz+\u0017$}%71\r.dy&;\r9?M!*\u0016?t";
        objectArray[21] = "\u001b]I'^.\u0010RXh3*\u0010N^%\u0004'\u0003";
        objectArray[22] = Character.TYPE;
        PopupWindow$4.m[22] = "java/lang/Character";
        objectArray[23] = "xZ\u000e\u001c~zsU\u001fS\u001ftx^\u001b\t";
        objectArray[24] = "`qCe2\u0001*f\nfP\u0011<v&k4\u0003<\nGyi\u001c!6\u0002\u007f`@Q";
        objectArray[25] = "a\\{MX/wJ}\u001d5\u025b\u000bLcNZ%aLz\u000fWL";
        objectArray[26] = "GtXi-f\u001e,O\u000b.eI\u0007Bm;dC0%2xwW6Z{,sDL\u001cw\u007f8\u001frAa7i%vC0xb\u001aw\u0014j,\t";
        objectArray[27] = "tk\u000e\u000fNcr>\tL~x\",\"S\u0018\u007f\"6\u0015l\u0017o#1\u000f[~8=0\u0011V\u0006f.*\t4Deto\u0002\u000bE2.;i";
        objectArray[28] = "!6jD4b!6yZK0\u001dbjG:<}`tL*Y 0`S.9\".kCK";
        objectArray[29] = "P.T\u0016\u0001M\r*[LcT\n-J/\u0002C\u0012J\b\u0015YA\u00116Q\u001f\u0004Q";
        objectArray[30] = "\u000f_\"H:hYZ HG#0\u0004cN%\u007f\fAeGy\u000f\u000f@!\u001573JF(IG";
        objectArray[31] = "\u0018\u001f\u0010IXsE\tX\u0018b\tl-tx[1\u0019R\u0012F\u0006'Q\u0003";
        objectArray[32] = "-|F\u0015\u0013WpxIOq]|to\u0015\u0017H}~XrH\u000bnj^\r\u0001_jy$H\u0017\u000f/s\u001bI@U{\u0018";
        objectArray[33] = "4{f\u0011\u001aO9wr\u001ad\u039b\u000465EU\u000evmuD\u00180";
        objectArray[34] = "\u001aM\u0017bYvG[_3c\u0012b~o\u000fcq_\t\u001ei],IAO";
        objectArray[35] = "N8i\n\u001aV\u0004/ \txR\u0012?\u0019\r\u0011S\u0016(.\u0000\u0002g\u001e'.\u0000\u0002)\u0016'/\u0007\u0006UD24]x\u0013\u0019xm\u0006G\u0012N\"9m";
        objectArray[36] = ":\u001d0[X :\u0004qV1\u016aQ\bvSSrj\buH\u000bJ<YmPSv!U1\u000e1";
        objectArray[37] = "Mc: k\u0002\be3|\u001b_\tUf:gOr)=x*\u0000\u0000r}yg>";
        objectArray[38] = "\u001b\u0010\u001d\btX\u0017XD\u0017\u0004S\u0016\u0000X(m\\\u000b\u0004\"\u0018}B\rVX\ryDKi";
        objectArray[39] = "P#\u0019L\u0006*F5\u001f\u001ck\u0381:2\u0003\u0013U$Y$\u0015\u0015\u0005";
        objectArray[40] = "5\u0004\u0015Yo\u0006e\r\u0011\u000b\u0005\u0298_\u000b\u000b\u0002g\u0004cN\r\u000b;t`OIYuH%I@\u0005\u0005";
        Object[] objectArray2 = objectArray;
        objectArray[41] = "LXfm\b{\u0011\\i7j\u007f\u0017w`m\u0011uq\u0006b1UsN\u00075k\u0001\u0018";
    }

    private static Class H(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PopupWindow$4.G(l, l2);
            object = PopupWindow$4.l[n];
            try {
                if (!(object instanceof String)) break block2;
                PopupWindow$4.l[n] = clazz = Class.forName(m[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field q(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field r(Class clazz, String string, Class clazz2) {
        Field field = PopupWindow$4.q(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PopupWindow$4.r(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field I(long l, long l2) {
        int n = PopupWindow$4.G(l, l2);
        Object object = PopupWindow$4.l[n];
        if (object instanceof String) {
            String string = m[n];
            int n2 = string.indexOf(8);
            Class clazz = PopupWindow$4.H(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PopupWindow$4.H(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PopupWindow$4.q(clazz3, string2, clazz2)) != null) {
                    PopupWindow$4.l[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PopupWindow$4.r(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PopupWindow$4.l[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PopupWindow$4.H(1642733268320197L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method q(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method r(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = PopupWindow$4.q(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PopupWindow$4.r(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method J(long l, long l2) {
        int n = PopupWindow$4.G(l, l2);
        Object object = PopupWindow$4.l[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = m[n];
                int n3 = string2.indexOf(8);
                clazz3 = PopupWindow$4.H(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PopupWindow$4.H(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PopupWindow$4.q(clazz, string, clazz2, n2, classArray2)) != null) {
                        PopupWindow$4.l[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PopupWindow$4.H(1642733268320197L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PopupWindow$4.r(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PopupWindow$4.l[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PopupWindow$4.H(1642733268320197L, 0L);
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

    private static MethodHandle i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'J' || c == '\u00aa' || c == '\u00ed' || c == '\u00d3') {
                field = PopupWindow$4.I(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'J' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00aa' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PopupWindow$4.J(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PopupWindow$4.i(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PopupWindow$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PopupWindow$4.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PopupWindow$4.class, "i", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

