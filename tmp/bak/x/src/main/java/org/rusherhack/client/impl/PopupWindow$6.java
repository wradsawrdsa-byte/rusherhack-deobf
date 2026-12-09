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
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.impl.ResizeableWindowImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ResizeableWindowImpl7;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.local.LocalAccess;

public final class PopupWindow$6
extends PopupWindow {
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

    private /* synthetic */ void lambda$new$0(boolean bl, TextFieldComponent iScrollable) {
        IScrollable iScrollable2;
        block20: {
            block22: {
                boolean bl2;
                block21: {
                    boolean bl3;
                    block18: {
                        block19: {
                            long l = b ^ 0x203B8245FC6DL;
                            bl3 = ResizeableWindowImpl3.invoke15();
                            PopupWindow$6 c_D60BCE = iScrollable3;
                            IScrollable iScrollable3 = iScrollable;
                            iScrollable = c_D60BCE;
                            try {
                                try {
                                    try {
                                        try {
                                            bl2 = bl;
                                            if (bl3) break block18;
                                            if (bl2) {
                                            }
                                            break block19;
                                        }
                                        catch (class_151 class_1512) {
                                            throw PopupWindow$6.a(class_1512);
                                        }
                                        bl2 = RusherHackAPI.getRelationManager().isFriend(((TextFieldComponent)iScrollable3).getValue());
                                        if (bl3) break block18;
                                    }
                                    catch (class_151 class_1513) {
                                        throw PopupWindow$6.a(class_1513);
                                    }
                                    if (!bl2) {
                                    }
                                    break block19;
                                }
                                catch (class_151 class_1514) {
                                    throw PopupWindow$6.a(class_1514);
                                }
                                RusherhackImpl49.field381.invoke111().addFriend(((TextFieldComponent)iScrollable3).getValue());
                                iScrollable2 = iScrollable;
                                break block20;
                            }
                            catch (class_151 class_1515) {
                                throw PopupWindow$6.a(class_1515);
                            }
                        }
                        bl2 = bl;
                    }
                    try {
                        try {
                            if (bl3) break block21;
                            if (!bl2) {
                            }
                            break block22;
                        }
                        catch (class_151 class_1516) {
                            throw PopupWindow$6.a(class_1516);
                        }
                        bl2 = RusherHackAPI.getRelationManager().isEnemy(((TextFieldComponent)iScrollable3).getValue());
                    }
                    catch (class_151 class_1517) {
                        throw PopupWindow$6.a(class_1517);
                    }
                }
                try {
                    if (!bl2) {
                        RusherhackImpl49.field381.invoke111().addEnemy(((TextFieldComponent)iScrollable3).getValue());
                    }
                }
                catch (class_151 class_1518) {
                    throw PopupWindow$6.a(class_1518);
                }
            }
            iScrollable2 = iScrollable;
        }
        ((PopupWindow)iScrollable2).onClose();
    }

    private static /* synthetic */ boolean lambda$new$1(TextFieldComponent windowContent, ButtonComponent windowContent2) {
        boolean bl;
        block5: {
            block6: {
                long l = b ^ 0x77449EB69437L;
                boolean bl2 = ResizeableWindowImpl3.invoke15();
                TextFieldComponent textFieldComponent = windowContent;
                windowContent = windowContent2;
                windowContent2 = textFieldComponent;
                try {
                    try {
                        bl = ((TextFieldComponent)windowContent2).getValue().isEmpty();
                        if (bl2) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw PopupWindow$6.a(class_1512);
                    }
                    return 3 >> 1;
                }
                catch (class_151 class_1513) {
                    throw PopupWindow$6.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    public PopupWindow$6(ResizeableWindowImpl7 iScrollable, boolean bl) {
        super(String.format("New %s", objectArray), (Window)iScrollable, 130.0, 50.0);
        ComboContent comboContent;
        PopupWindow$6 c_D60BCE;
        long l;
        block7: {
            Object object;
            block6: {
                String string;
                l = b ^ 0x7C89377DA63FL;
                CallSite callSite = PopupWindow$6.c("S", (long)2928190239924960801L, (long)l);
                c_D60BCE = object;
                long unused0 = 0x40B0E020B56AAE9FL ^ l;
                Object[] objectArray = new Object[2 ^ 3];
                if (bl) {
                    long unused1 = 0x7361A290A9161F06L ^ l;
                    string = "Friend";
                } else {
                    long unused2 = 0x17D4FF3E39381ACFL ^ l;
                    string = "Enemy";
                }
                objectArray[3 ^ 3] = string;
                object = object = PopupWindow$6.c("M", (Object)c_D60BCE, (long)2931233884628250755L, (long)l);
                try {
                    try {
                        if (callSite == false) break block6;
                        if (!(object instanceof SimpleView)) break block7;
                    }
                    catch (class_151 class_1512) {
                        throw PopupWindow$6.c("S", (Object)class_1512, (long)2930844995489969834L, (long)l);
                    }
                    object = object;
                }
                catch (class_151 class_1513) {
                    throw PopupWindow$6.c("S", (Object)class_1513, (long)2930844995489969834L, (long)l);
                }
            }
            iScrollable = (SimpleView)object;
            PopupWindow$6.c("\u00cd", (Object)iScrollable, (double)5.0, (long)2931182214442056308L, (long)l);
        }
        long unused3 = 0x3FC368EFB67F84A8L ^ l;
        iScrollable = new TextComponent(c_D60BCE, (String)((Object)PopupWindow$6.c("S", "Username:", (long)2930913503674336563L, (long)l)));
        Object object = new TextFieldComponent(c_D60BCE, "", 100.0, (3 ^ 3) != 0);
        ComboContent comboContent2 = comboContent = new ComboContent(c_D60BCE);
        PopupWindow$6.c("\u00cd", (Object)comboContent2, (Object)iScrollable, (long)2931066355729337345L, (long)l);
        PopupWindow$6.c("\u00cd", (Object)comboContent2, (Object)object, (Object)PopupWindow$6.c("\u00e5", (long)2928351106157384026L, (long)l), (long)2931118408267151715L, (long)l);
        long unused4 = 0x80321968D6E2FB2L ^ l;
        PopupWindow$6 c_D60BCE2 = c_D60BCE;
        iScrollable = new ButtonComponent(c_D60BCE2, (String)((Object)PopupWindow$6.c("S", "b<G", (long)2928007965864247801L, (long)l)), () -> c_D60BCE2.lambda$new$0(bl, (TextFieldComponent)object));
        PopupWindow$6.c("\u00cd", (Object)iScrollable, arg_0 -> PopupWindow$6.lambda$new$1((TextFieldComponent)object, arg_0), (long)2928101008418310331L, (long)l);
        PopupWindow$6 c_D60BCE3 = c_D60BCE;
        PopupWindow$6.c("\u00cd", (Object)c_D60BCE3, (Object)comboContent, (long)2930933940940696694L, (long)l);
        PopupWindow$6.c("\u00cd", (Object)c_D60BCE3, (Object)iScrollable, (long)2930933940940696694L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xB4C;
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
                throw new RuntimeException("org/rusherhack/client/impl/PopupWindow$6", exception);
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
            PopupWindow$6.e[n2] = PopupWindow$6.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PopupWindow$6.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/PopupWindow$6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int G(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (PopupWindow$6.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 37;
            case 1 -> 35;
            case 2 -> 3;
            case 3 -> 43;
            case 4 -> 50;
            case 5 -> 17;
            case 6 -> 31;
            case 7 -> 9;
            case 8 -> 24;
            case 9 -> 52;
            case 10 -> 4;
            case 11 -> 33;
            case 12 -> 20;
            case 13 -> 8;
            case 14 -> 6;
            case 15 -> 39;
            case 16 -> 29;
            case 17 -> 57;
            case 18 -> 26;
            case 19 -> 38;
            case 20 -> 34;
            case 21 -> 32;
            case 22 -> 7;
            case 23 -> 16;
            case 24 -> 59;
            case 25 -> 12;
            case 26 -> 42;
            case 27 -> 56;
            case 28 -> 36;
            case 29 -> 40;
            case 30 -> 49;
            case 31 -> 22;
            case 32 -> 11;
            case 33 -> 51;
            case 34 -> 53;
            case 35 -> 1;
            case 36 -> 10;
            case 37 -> 45;
            case 38 -> 62;
            case 39 -> 18;
            case 40 -> 48;
            case 41 -> 47;
            case 42 -> 23;
            case 43 -> 0;
            case 44 -> 13;
            case 45 -> 30;
            case 46 -> 46;
            case 47 -> 15;
            case 48 -> 25;
            case 49 -> 28;
            case 50 -> 27;
            case 51 -> 14;
            case 52 -> 60;
            case 53 -> 61;
            case 54 -> 44;
            case 55 -> 54;
            case 56 -> 5;
            case 57 -> 21;
            case 58 -> 55;
            case 59 -> 41;
            case 60 -> 63;
            case 61 -> 2;
            case 62 -> 19;
            default -> 58;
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
        PopupWindow$6.l[n3] = new String(cArray);
        return n3;
    }

    private static void i() {
        Object[] objectArray = k;
        k[0] = "_\u0000)GO6C\u001a+\u001bU\"S\u0019`\nQ*U\u001c:G\\3Y\\;\u0000\u00134Y\u001c*\u0006JmS\u001d \u001dX-D\\\r\u0006P!_1!\u0007I&^\u0006";
        objectArray[1] = "\u0016Md\u0010\u000f_\nWfL\u0015K\u001aT-]\u0011C\u001cQw\u0010\u001cZ\u0010\u0011vWS]\u0010QgQ\n\u0004\u001aPmJ\u0018D\r\u0011TW\u0013N\u0016H@Q\u0013^\u001cQw";
        objectArray[2] = Void.TYPE;
        PopupWindow$6.l[2] = "java/lang/Void";
        objectArray[3] = ";\r\f\u0004bv'\u0017\u000eXxb7\u0014EI|j1\u0011\u001f\u0004qs=Q\u001eC>t=\u0011\u000fEg-7\u0010\u0005^um Q(E}a;<\u0004Ddf:\u000bOk~`<\u0010\u0019yyg1";
        objectArray[4] = "\u0007Wd'O9\u001bMf{U-\u000bN-jQ%\rKw'\\<\u0001\u000bv`\u0013;\u0001KgfJb\u001eLf~\u0013\u001f\u0001HseX\u001a\u0001@t";
        objectArray[5] = Double.TYPE;
        PopupWindow$6.l[5] = "java/lang/Double";
        objectArray[6] = ".v\u0012?Di2l\u0010c^}\"o[rZu$j\u0001?Wl(*\u0013tWh4v\u0010?Au/`\u001af\u0018L.t\u0000aau/`\u001af";
        objectArray[7] = "Xg-/\u000f~D}/s\u0015jT~db\u0011bR{>/\u001c{^;?hS|^{.n\n%A|/vS\\^{.n\n]^p=";
        objectArray[8] = "r~[i}qndY5ge~g\u0012$cmxbHifim`\u0012\u0105";
        objectArray[9] = "}A~}\u000bF}Ai!\u0007Ig\ni?\u0007\\`{;fW";
        objectArray[10] = "\u0013\u0011y\u000e\u0006\u0015\u000f\u000b{R\u001c\u0001\u001f\b0C\u0018\t\u0019\rj\u000e\u0015\u0010\u0015MkT\u001d\f\u000fMWN\u0004\u0015\b!kI\u0018\u0004\u0019\u0011";
        objectArray[11] = "c?h5\u0001=h0yz|%{7p3";
        objectArray[12] = "ev\u0013K\fVyl\u0011\u0017\u0016BioZ\u0006\u0012Joj\u0000K\u0017NzhZ\u03b6";
        objectArray[13] = Boolean.TYPE;
        PopupWindow$6.l[13] = "java/lang/Boolean";
        objectArray[14] = "?*,:<l#0.f&x33ew!k5v%{:p61(u:p?6e`7i5v\u0005{:p61(u:p?6";
        objectArray[15] = "f_;&|~zE9zfjjFrkbblC(&o{`\u0003)a |`C8gy%jB2|ke}\u0003?gc{fC9fz%KX(|aeJB1xaelC(";
        objectArray[16] = "\u0005\u0000}7\u0016|\u001b\bgx^|\u0001\u0002\u007f?WgA1y3\\`\f\u0000\u007f3";
        objectArray[17] = "v\u0010d^\u0017\u0003j\nf\u0002\r\u0017z\t-\u0013\t\u001f|\fw^\u0004\u0006pLv\u0019K\u0001p\fg\u001f\u0012Xz\rm\u0004\u0000\u0018mL`\u001f\b\u0006v\ff\u001e\u0011XM\u0007{\u0004#\u001f|\u000eg3\n\u001bi\rm\u0015\u000b\u0002";
        objectArray[18] = "JF7w0OV\\5+*[F_~:.S@Z$w#JL\u001a\u0002,1R@F\u00188!Qdd\u0019";
        objectArray[19] = "\")\u0010\u0003Q&>3\u0012_K2.0YNO:(5\u0003\u0003B#$u\u0004TP'(6Ydq6!:\u0003DL=\u0000:\u0019LD6?";
        objectArray[20] = "@E2={~\\_0aajL\\{pebJY!=`f_[{\u01af";
        objectArray[21] = "x]\u001aUq\u0019dG\u0018\tk\rtDS\u0018o\u0005rA\tU\u045c";
        objectArray[22] = "BS?MY=I\\.\u000283BW*X";
        objectArray[23] = "\u0018iXLRO\u0019i]\n(^\u001ex|\\LL\u001e\u0004\u001dG\u0011\fLdFELPs";
        objectArray[24] = "C\u0004)lA7O\u0001\u007f\u0001Ea\u00124\"gP`\u0018\u0003E8Fd\u001e\u0002;zRs\u0010\u007f|yC3\u0012\u0003,bNp~";
        objectArray[25] = "7w\u001ckd\u0014;rJ\u0006`BfG\u0017`uClpp?cGjq\u000e}wPd\fJ78Ke~Jf5P\n5\bi7Bve\u0013dt.";
        objectArray[26] = "\u001a\u0003Ex\u0010S[\u0014\u0019noRL\u0013cf\tUL\tTY\u0006EM\u000eNno\u0012F\u0017Cd^U_\u0015X\u0001VQNQD}\u0006JC\u0012(";
        objectArray[27] = "do4\u0018O\u00139`j\u001dq\u0003?g+&\u0010\u0014'\u0000jG\rG9{0\bIA";
        objectArray[28] = "67.b\\ce3rx7<04MuS:!)p~r:;!xuMS1'm)Sl4v/f7";
        objectArray[29] = "\u001dZ\u0014;f(ILO0\u001e: \u0018\b)w6YW\u000bs|S\u001e_\u0012#{*Q\\H(\u001e";
        objectArray[30] = "@U`i;{\u0004\u001fd=R3\u007fQt`o \u001f\nv=3\u001f@\u001c?dm\u007f\u001b\u001eb8R";
        objectArray[31] = ".\nw(@(s\u0005)-~+~\t_/\u0018>\u007f\u0003hHG({\u0005i6\u0005<l\u000b\u0014q\u0006-,\th!\u001d oe";
        objectArray[32] = "Cy3FLn\u001d'wC/\u03a7s,gARq\tca_F\f";
        objectArray[33] = "p\u0012s'e5uC1h\u0001kg0o{d{\u001cB{/<5|\u0019yr`\n-\u0017nk|pb\u0011p\u007f\u0001";
        objectArray[34] = "\u0006#\u0013@; \u0006r\u001e[T\b}]byTh\r#GJ&h\\.\\";
        objectArray[35] = "VdlOw']*`BLuVxOU!yK\u0014=Au!\u0005tfC(}:-z\\rpF}aQ1\u001c";
        objectArray[36] = "I?R?+ \u0012=\u000fc\u0014!\r\u0000\u000ezh1v|\u0001ei=\f3\u0007{}@";
        objectArray[37] = "j{X\u000f`d:)\u001fR\u001f3\u0003xQ[\" c#S\u0006~\u001f<5\u001a_ \u007fg7G\u0003\u001f";
        objectArray[38] = "gS\u0016zo0l\u0016Ex\u0003(`\u0017${n?l\u0000\u0015}nSgZ\u0005bimn\bBs\u0003ju\u0004Bm\u007f:n\t\u0001\u0001";
        objectArray[39] = "](\u001aR)^XyX\u001dM\u0000J\t\u001a\u0002 \u0007]G_\u0011t\\\u000e'\u0004\u0013)\u00001v\n\u00040\u001cK9\f\u001a$a";
        objectArray[40] = "{\u001f_T\b^uT^\u0013t\u04fc\u0015H\u001e\u0002\b\u0019.CP\u000e\u0005\"";
        objectArray[41] = "J$_\r\u00177Do^Jk\u0383$qU\u0004S7X\u007f\u001e\u0005\u0014";
        objectArray[42] = "\u0013-\u0018+\u0003YMs\\.`\u012a#xL,\u001dFY7J2\t;";
        objectArray[43] = ",k Fs\u0016'%,KHD,w\u0000@)@&wN\u0005:\u0014}$.^8I!\u001bwB'\u0013,g'Y*P@";
        Object[] objectArray2 = objectArray;
        objectArray[44] = "!J\u001a$JN|ED!tC{n\u001d#\u000fI\u001d\u001c\u0001+JHaL\u001a&\t$";
    }

    private static Class H(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PopupWindow$6.G(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                PopupWindow$6.k[n] = clazz = Class.forName(PopupWindow$6.l[n]);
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
        Field field = PopupWindow$6.q(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PopupWindow$6.r(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field I(long l, long l2) {
        int n = PopupWindow$6.G(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = PopupWindow$6.l[n];
            int n2 = string.indexOf(8);
            Class clazz = PopupWindow$6.H(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PopupWindow$6.H(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PopupWindow$6.q(clazz3, string2, clazz2)) != null) {
                    PopupWindow$6.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PopupWindow$6.r(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PopupWindow$6.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PopupWindow$6.H(1560131835287046L, 0L);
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
        Method method = PopupWindow$6.q(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PopupWindow$6.r(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method J(long l, long l2) {
        int n = PopupWindow$6.G(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = PopupWindow$6.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = PopupWindow$6.H(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PopupWindow$6.H(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PopupWindow$6.q(clazz, string, clazz2, n2, classArray2)) != null) {
                        PopupWindow$6.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PopupWindow$6.H(1560131835287046L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PopupWindow$6.r(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PopupWindow$6.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PopupWindow$6.H(1560131835287046L, 0L);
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
            if (c == 'M' || c == 'v' || c == '\u00e5' || c == '\u00d0') {
                field = PopupWindow$6.I(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'M' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'v' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PopupWindow$6.J(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'S' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = PopupWindow$6.i(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PopupWindow$6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PopupWindow$6.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PopupWindow$6.class, "i", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

