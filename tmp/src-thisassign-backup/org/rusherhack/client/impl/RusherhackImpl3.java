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
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_151;
import net.minecraft.class_332;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.GlobalsImpl8;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl3
extends GlobalsImpl8 {
    public static IGraphic field251;
    public static IGraphic decode2;
    private static final long a;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map i;
    private static final Object[] l;
    private static final String[] m;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public boolean method_25421() {
        return (2 & 5) != 0;
    }

    @Override
    public void method_16014(double d, double d2) {
        long l = a ^ 0x79D01F70460AL;
        super.method_16014(d, d2);
        RusherhackImpl49.field381.invoke130().getWindowHandler().mouseMoved(d, d2);
    }

    @Override
    public void method_25426() {
        super.method_25426();
    }

    @Override
    public void method_25419() {
        block6: {
            long l = a ^ 0x1C18CB63C077L;
            RusherhackImpl3 c_0DF0B1 = this;
            int n = GlobalsImpl8.field418();
            super.method_25419();
            int n2 = n;
            Object object = this = RusherhackImpl49.field381.invoke15().getVisibleWindows().iterator();
            try {
                while (true) {
                    try {
                        if (!object.hasNext()) break;
                        ((Window)this.next()).getRootView().unfocus();
                        if (n2 == 0) break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl3.a(class_1512);
                    }
                    object = this;
                }
            }
            catch (class_151 class_1513) {
                throw RusherhackImpl3.a(class_1513);
            }
            c_0DF0B1.method_25406(new class_11909(0.0, 0.0, new class_11910(3 >> 2, 5 >> 3)));
        }
    }

    @Override
    public boolean method_25402(class_11909 class_119092, boolean bl) {
        Iterator<Window> iterator;
        long l = a ^ 0xAA603D740DL;
        boolean bl2 = bl;
        RusherhackImpl3 c_0DF0B1 = this;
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
                    iterator.next().setFocused((2 & 5) != 0);
                    iterator2 = iterator;
                    continue;
                }
                break;
            }
        }
        catch (class_151 class_1512) {
            throw RusherhackImpl3.a(class_1512);
        }
        return bl3;
    }

    @Override
    public boolean method_25400(class_11905 class_119052) {
        long l = a ^ 0x76630E520C7BL;
        RusherhackImpl3 c_0DF0B1 = this;
        class_11905 class_119053 = class_119052;
        int n = class_119053.comp_4793();
        class_119053.comp_4794();
        RusherhackImpl49.field381.invoke130().getWindowHandler().charTyped((char)n);
        return super.method_25400(class_119052);
    }

    @Override
    public void method_25394(class_332 object, int n, int n2, float f) {
        long l = a ^ 0x3BB603A23AF3L;
        RusherhackImpl3 c_0DF0B1 = object2;
        Object object2 = object;
        object = c_0DF0B1;
        super.method_25394((class_332)object2, n, n2, f);
        CallSite callSite = RusherhackImpl3.d("W", (Object)RusherhackImpl3.d("\u00ff", (long)1971507536315028077L, (long)l), (long)1966824406483055021L, (long)l).getWindowHandler();
        object2 = new RenderContext((class_332)object2, f);
        callSite.render(object2, n, n2);
    }

    @Override
    public void method_25393() {
        long l = a ^ 0xF49A207E4DFL;
        RusherhackImpl49.field381.invoke130().getWindowHandler().tick();
        super.method_25393();
    }

    public RusherhackImpl3() {
        super("Windows");
        long l = a ^ 0x72C4ED2AC4A2L;
        RusherhackImpl3 c_0DF0B1 = this;
        long unused0 = 0x4613F41606295C96L ^ l;
        try {
            long unused1 = 0x1A32C38691B42374L ^ l;
            decode2 = new VectorGraphic(RusherhackImpl25.field83("u t=b'o4d>(2u4w=n6tzt6u0b;tzp<i1h\"t{t#`"), (int)128, (int)128);
            c_0DF0B1.R(decode2);
            long unused2 = 0xC5F860B0DC49E4BL ^ l;
            field251 = new VectorGraphic("rusherhack/graphics/windows/default_icon.svg", (int)32, (int)32);
            return;
        }
        catch (Throwable throwable) {
            long unused3 = 0x2AD3C135ED08ED57L ^ l;
            Object[] objectArray = new Object[3 & 5];
            objectArray[5 >> 3] = throwable;
            RusherhackImpl49.field591.error(RusherhackImpl25.field83("A4n9b1'!huk:f1'\"n;c:pun6h;to'"), objectArray);
            return;
        }
    }

    @Override
    public boolean method_25401(double d, double d2, double d3, double d4) {
        boolean bl;
        block5: {
            boolean bl2;
            block6: {
                long l = a ^ 0x3EB19232445CL;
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
                        throw RusherhackImpl3.a(class_1512);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl3.a(class_1513);
                }
            }
            bl = bl2;
        }
        return bl;
    }

    @Override
    public boolean method_25406(class_11909 class_119092) {
        long l = a ^ 0x2651A1EA159L;
        RusherhackImpl3 c_0DF0B1 = this;
        class_11909 class_119093 = class_119092;
        double d = class_119093.comp_4798();
        double d2 = class_119093.comp_4799();
        int n = class_119093.method_74245();
        super.method_25406(class_119092);
        RusherhackImpl49.field381.invoke130().getWindowHandler().mouseReleased(d, d2, n);
        return (3 & 5) != 0;
    }

    @Override
    public boolean method_25404(class_11908 class_119082) {
        boolean bl;
        block5: {
            RusherhackImpl3 c_0DF0B1;
            block6: {
                long l = a ^ 0x6CB5B83A7BEFL;
                c_0DF0B1 = this;
                class_11908 class_119083 = class_119082;
                int n = class_119083.comp_4795();
                int n2 = class_119083.comp_4796();
                int n3 = class_119083.comp_4797();
                int n4 = GlobalsImpl8.field501();
                try {
                    try {
                        bl = RusherhackImpl49.field381.invoke130().getWindowHandler().keyTyped(n, n2, n3);
                        if (n4 != 0) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl3.a(class_1512);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl3.a(class_1513);
                }
            }
            bl = super.method_25404(class_119082);
        }
        return bl;
    }

    @Override
    public float string48() {
        long l = a ^ 0x23A1CA6E1A96L;
        return RusherhackImpl49.field381.invoke130().getWindowHandler().getScale();
    }

    @Override
    public boolean method_25403(class_11909 object, double d, double d2) {
        RusherhackImpl3 c_0DF0B1 = object2;
        Object object2 = object;
        object = c_0DF0B1;
        return super.method_25403((class_11909)object2, d, d2);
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xFBD;
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl3", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = d[n2].getBytes("ISO-8859-1");
            RusherhackImpl3.e[n2] = RusherhackImpl3.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl3.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2F27;
        if (h[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = g[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl3", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RusherhackImpl3.h[n2] = n3;
        }
        return h[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = RusherhackImpl3.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (m[n3] != null) {
            return n3;
        }
        Object object = RusherhackImpl3.l[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 54;
            case 2 -> 53;
            case 3 -> 8;
            case 4 -> 4;
            case 5 -> 37;
            case 6 -> 9;
            case 7 -> 57;
            case 8 -> 39;
            case 9 -> 28;
            case 10 -> 58;
            case 11 -> 46;
            case 12 -> 60;
            case 13 -> 18;
            case 14 -> 12;
            case 15 -> 26;
            case 16 -> 43;
            case 17 -> 27;
            case 18 -> 22;
            case 19 -> 48;
            case 20 -> 14;
            case 21 -> 15;
            case 22 -> 63;
            case 23 -> 1;
            case 24 -> 50;
            case 25 -> 11;
            case 26 -> 13;
            case 27 -> 34;
            case 28 -> 49;
            case 29 -> 30;
            case 30 -> 25;
            case 31 -> 55;
            case 32 -> 19;
            case 33 -> 38;
            case 34 -> 24;
            case 35 -> 21;
            case 36 -> 32;
            case 37 -> 23;
            case 38 -> 7;
            case 39 -> 6;
            case 40 -> 45;
            case 41 -> 52;
            case 42 -> 20;
            case 43 -> 41;
            case 44 -> 40;
            case 45 -> 59;
            case 46 -> 35;
            case 47 -> 31;
            case 48 -> 42;
            case 49 -> 62;
            case 50 -> 33;
            case 51 -> 56;
            case 52 -> 5;
            case 53 -> 29;
            case 54 -> 44;
            case 55 -> 0;
            case 56 -> 16;
            case 57 -> 2;
            case 58 -> 17;
            case 59 -> 36;
            case 60 -> 3;
            case 61 -> 47;
            case 62 -> 61;
            default -> 51;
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
        RusherhackImpl3.m[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = l;
        l[0] = "C\u001f/2\u0002k_\u0005-n\u0018\u007fO\u0006f\u007f\u001cwI\u0003<2\u042f";
        objectArray[1] = "\bCL(Xm\u0014YNtBy\u0004Z\u0005eFq\u0002__(Cu\u0017]\u0005\u04a6";
        objectArray[2] = "@>'\u001by\u0018\\$%Gc\fL'nVg\u0004J\"4\u001bj\u001dFb5\\%\u001aF\"$Z|Cx%.Qd\u001ag-.Qg\b]\u000e!Fn";
        objectArray[3] = "TB>4{(HX<ha<X[wye4^^-4h-R\u001e,s'\u0018WU4\u007fg)sQ7~e8Ir8il";
        objectArray[4] = "6\u001c#M\u0014f*\u0006!\u0011\u000er:\u0005j\u0000\nz<\u00000M\u0007c0@6\u0006\bw<\u001cj1\u0003}=\u000b6 \t}-\u000b<\u0017";
        objectArray[5] = Double.TYPE;
        RusherhackImpl3.m[5] = "java/lang/Double";
        objectArray[6] = Void.TYPE;
        RusherhackImpl3.m[6] = "java/lang/Void";
        objectArray[7] = "Tm/\u000b\u0014\u0013Tm8W\u0018\u001cN&8I\u0018\tIWj\u0014@J\u0003";
        objectArray[8] = Integer.TYPE;
        RusherhackImpl3.m[8] = "java/lang/Integer";
        objectArray[9] = Float.TYPE;
        RusherhackImpl3.m[9] = "java/lang/Float";
        objectArray[10] = "j/Wi\bnv5U5\u0012zf6\u001e$\u0016r`3Di\u0013vu1\u001e\u01b6";
        objectArray[11] = "c[N>q\u0014}STq\u0013\bzN";
        objectArray[12] = "[\u0007:\u001fnaG\u001d8CtuW\u001esRp}Q\u001b)\u001f}d][(X2c]\u001b9^k:B\u001c8F2C]\u001b9^kB]\u0010*";
        objectArray[13] = "OHkqBFQ@q>%G@[|d\u0003A";
        objectArray[14] = "P%3\u001e\t\u0019[*\"Qh\u0017P!&\u000b";
        objectArray[15] = "5aG\u0005'q){EY=e9x\u000eH9m?}T\u00054t3=FN4p/aE\u0005\"m4wO\\{S3}DD\"";
        objectArray[16] = "E<2\u0015y<Y&0Ic(I%{Xg O !\u0015b$Z\"{\u0341";
        objectArray[17] = "_R(f~u_R?:rzE\u0019?$roBhm}\"";
        objectArray[18] = Boolean.TYPE;
        RusherhackImpl3.m[18] = "java/lang/Boolean";
        objectArray[19] = "SwQ\u0017g%OmSK}1_n\u0018Zy9YkB\u0017|=Li\u0018\u012a";
        objectArray[20] = "J#<G:\bJ#+\u001b6\u0007Ph+\u00056\u0012W\u0019yXnQ\u0011";
        objectArray[21] = Character.TYPE;
        RusherhackImpl3.m[21] = "java/lang/Character";
        objectArray[22] = ".T#\u001a&0.T4F*?4\u001f4X**3nf\u0005rix";
        objectArray[23] = "q\u0019|76nm\u0003~k,z}\u00005z(r{\u0005o7%kwEi|*\u007f{\u00195~6zn\u0003rzjRY\u0019zi,r}";
        objectArray[24] = "\b\u0016F\f[K\u0014\fDPA_\u0004\u000f\u000fAFL\u0002JMMNY\u000e\nF\f`r\b\u0003";
        objectArray[25] = "I\u000fg\r/9B\u0000vBR!Q\u0007\u007f\u000b";
        objectArray[26] = ":ZmsZ\u007fOzf|K0.tmwOjZ";
        objectArray[27] = "\u000f\u0011%<o\u0000\u0013\u000b'`u\u0014\u0003\blqr\u0007\u0005M.}z\u0012\t\r%<Q\u001a\u0007\u0004'`";
        objectArray[28] = "]\u0007|};qA\u001d~!!eQ\u001e50%mW\u001bo} iB\u00195\u012f";
        objectArray[29] = "s\u000b2/V`o\u00110sLt\u007f\u0012{bH|y\u0017!/EeuW h\nPp\u001c8dJa^\u0018&d";
        objectArray[30] = "\u000bH{F\u001f\nYQ{V/\u0011\u0002Sxj\u0013ET\t\u0000\u0000I\u0017\u001a\f1@U\n\u00056";
        objectArray[31] = "}hj~R\u0018'kjG\u0515&h+ .IGsm<G";
        objectArray[32] = "\u0011\\O&\u0002e\u001fV]=atGVF.\u001cr!\u0004Nx\u0011sQJP'Z\t";
        objectArray[33] = "TB`P~c\u0015\u001c*A\u0013;\b\u000e'!\"'\u0014@2^rl^\u0000[";
        objectArray[34] = "\u007f@x\fi\u0007qO`\f\u0000\u0124\u0015O4K}\rkNu\u00198";
        objectArray[35] = "jU@\u001dI\u00170V@$\u0120)1\bA^VM~\u0016MA1";
        objectArray[36] = "]59\u0010xFFs%ytJP\u0010\"\u001fw@S\u000f*\u001fwCA5CC#^\u0014s)\u0006tCWO";
        objectArray[37] = "&\u001bH\u0016<C)\u0013\u0004HW\u0015\"\u001dbL0\u0006\u0011\u0000UTWJ+\u000f[H;D!\u001d@+";
        objectArray[38] = "\u001f\u001f\u0011\u0000\u0016u\u001a\n\u0003\u0004(\u0010s\u001b^_U%\r\u001a\u001f\r\u0010JO\u001b]\u0010R:\u0001\u0005\u0002[(";
        objectArray[39] = "Dn\u0001|9_\u001em\u0001E\u056daA/U#*YK=\u000f#";
        objectArray[40] = "#W\u0013\u001cU,aW\u000b\u001am?yP\u0001-Qk/\u0005yA\t7e\n\u0013APh{5";
        objectArray[41] = "vcC\u0015A\u0006xl[\u0015(\n\u001ciCTV[}sJ\fYcvq\b\u0013\u0010\u0002lxP\u001c(";
        objectArray[42] = "FpxfE>\u0010$|y*`\u001b<~mob\u0002,i\u0000\u0011a\u001f::j\u00118@$\u0005;Nf\u0007~o;\u00179\u0019A9o\u0017u\u00061wqH>|";
        objectArray[43] = "mVH{MYm\u0007Mxp\u0003!\u0004Y-\f\u0005'i\u0012xK\u00130WS&\u0001\u0002]";
        objectArray[44] = "PwO3~+\u0006#K,\u0011j\u0007 ^8k\u0010P:S-ro\u000e&@9\u0011+\u000e%Ij{+WzWU*t\t=\r?*-V#2i~-\u001a<B'`rQF";
        objectArray[45] = ",g./Q'm9d><yt S3Le\u001d0i3Mfp'vf[\u0019";
        objectArray[46] = "r=$GVc|2<G?cu!6XSQ\"`j\u0007\u0001\u0006%?<Y\u0007~g?$_?md0'@Rz{e1?";
        objectArray[47] = "*L+!%w%Dg\u007fN5.J\u0015{%38[7\u001c%2.G$q2-{Q[ !s3L+n?,x6";
        objectArray[48] = "j4\u0013#I9/c\u000e`u/1g\t\u001bI<m|\u0010k\u0007\"27j";
        objectArray[49] = "jZ\u0006<PQ%D\n#7Z8Bi'LT?ZZ\u0019VS9YH=7\u0005jU\b{\f\u0005;P\u000bF";
        objectArray[50] = "pg3]CX\"~3MsCy|0qO\u0017/$H\u001b\u0015Ea#y[\tX~\u0019";
        objectArray[51] = "J\u0006\u0002q3dTL\bzHy_\u000e\fdHtN\u0016\b!/~A\u0017\u0014\u001e)*^\u0018R{)nA\rk\"')U\u000e\u001bl9v\u001et";
        objectArray[52] = "FU\nW>\u0006\u0004U\u0012Q\u0006\u0015\u001cR\u0018f:AJ\u0006`\nb\u001d\u0000\b\n\n;B\u001e7";
        objectArray[53] = "ZD\u001c8F\u0006\f\u0010\u0018')R\r\t:5@Y\ru_7H^XO\u000b#QE`";
        objectArray[54] = "<%v\u0002z\u0006/8d\f\u0004\u001f6-w'8K`t\u000fMb\u0019.r>\r~\u00041H";
        objectArray[55] = "P\u0015Q|>x\u0006AUcQ&\rYWw\u001a'\u000bOOw=CQ@Oan)Q\u0019\u0010\u007fQx\u000eGW%;xW\u0018I\u001al%\u0007[\u0016+,9\u001aD,q-.\u001b[Af2{\r$";
        objectArray[56] = "%xyL]\u0006+waL4\u0251Ow5\u000bI\f1vtY\f";
        objectArray[57] = "DqWZqk\u0012%SE\u001e5\u0019=QQE;\u0004'NXs<~{N_eo\u0014{\u0017\u0000{PE$IG!:E}\u0016Y\u001ek\u001a#Q\u0003tkC|O<u,\u00131UQb3F'*";
        objectArray[58] = "AmS\u0001iEDxA\u0005W\u04e0-;D\f(@\u001c{X\u00117z";
        objectArray[59] = "Z<73\u0011]I!%=oDP46\u0016S\u0010\u0006jN|\tBHk\u007f<\u0015_WQ";
        objectArray[60] = "XqV 9{\u001d&Kc\u0005z\u0002 UDti\u000f%/uu-]/\u0012ic~\u0001IDdh`\u001d$S{=vb";
        objectArray[61] = "n\flE\u0017kw\u000b\u007f\u0012l\u012f\rV~J\u000f9j\\qK\u0013\u0006m]wKSagRvWl";
        objectArray[62] = "\u007f<v\"a\u000fz)d&_\u03cd\u0013ja/ \n\"*}2?0";
        objectArray[63] = "!vs\u0000[%w\"w\u001f4{|:u\u000bns\u007f*g\u001dYr\u001b|j\u0005O!q|3ZQ\u001e #m\u001d\u000bt z2\u00034#}*q\\\u0005ca7nf\bq&7t\u0016Foy|\u000e";
        objectArray[64] = "A\u0014]V^s\u0013\r]FnhH\u000f^zR<\u001eT&\u0010\bnPP\u0017P\u0014sOj";
        objectArray[65] = "P<\u0011\u0002a\u0016\n?\u0011;\u03d1(P<\u0011\u0002a\u0016\n?\u0011";
        objectArray[66] = "/Z$Fk:mZ<@S'\u007fD.G?\u0015-\u0004t\u001cnB/^#_isoB>@S";
        objectArray[67] = "M%/\u0005\u000fP\br2F3Y\u001al\nLKW\u001b\u001dk[^EM,+GCZw 0PL\u0000F`,MS:J{;B\t\u000b\ng&]3Q\u000bp'B^F\u0014%1=";
        Object[] objectArray2 = objectArray;
        objectArray[68] = "\u007f\u0011\u0012\u001bXIx\u001f\u0010Y=\u0004\u001c\u001d\u0005\u000b^\u0017{\u0017\n\nB(|\u0016\f\n\u0002Ov\u0019\r\u0016=";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl3.i(l, l2);
            object = RusherhackImpl3.l[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl3.l[n] = clazz = Class.forName(m[n]);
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
        Field field = RusherhackImpl3.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl3.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = RusherhackImpl3.i(l, l2);
        Object object = RusherhackImpl3.l[n];
        if (object instanceof String) {
            String string = m[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl3.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl3.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl3.e(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl3.l[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl3.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl3.l[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl3.j(992887679051419L, 0L);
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
        Method method = RusherhackImpl3.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl3.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = RusherhackImpl3.i(l, l2);
        Object object = RusherhackImpl3.l[n];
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
                clazz3 = RusherhackImpl3.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl3.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl3.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl3.l[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl3.j(992887679051419L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl3.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl3.l[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl3.j(992887679051419L, 0L);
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
            if (c == '\u00f3' || c == '\u00da' || c == '\u00ff' || c == '\u00a3') {
                field = RusherhackImpl3.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00da' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ff' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl3.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl3.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl3.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl3.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl3.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

