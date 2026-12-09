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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.impl.ResizeableWindowImpl3;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.ListView$5;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ListItemContent$8;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class ResizeableWindowImpl7
extends ResizeableWindow {
    private final ListView$5 string110;
    private final List<ListItemContent$8> field282;
    private final ListView$5 method26;
    private final TabbedView field356;
    private final List<ListItemContent$8> string104;
    public static ResizeableWindowImpl7 invoke106;
    private static final long c;
    private static final String[] e;
    private static final String[] p;
    private static final Map q;
    private static final long[] r;
    private static final Integer[] s;
    private static final Map t;
    private static final Object[] u;
    private static final String[] D;

    public ResizeableWindowImpl7() {
        super("Relations", 300.0, 310.0, 150.0, 100.0);
        ResizeableWindowImpl7 c_E7E43C;
        ResizeableWindowImpl7 c_E7E43C2;
        long l = c ^ 0x214E39C2E35L;
        ResizeableWindowImpl7 c_E7E43C3 = c_E7E43C2 = this;
        long unused0 = 0x677704625A110071L ^ l;
        ResizeableWindowImpl7 c_E7E43C4 = c_E7E43C2;
        c_E7E43C3.string104 = new ArrayList<ListItemContent$8>();
        ResizeableWindowImpl7 c_E7E43C5 = c_E7E43C2;
        c_E7E43C4.field282 = new ArrayList<ListItemContent$8>();
        invoke106 = c_E7E43C3;
        try {
            long unused1 = 0x3B389EC35DDA5378L ^ l;
            c_E7E43C2.setIcon(new VectorGraphic("rusherhack/graphics/windows/relations_window.svg", (int)64, (int)64));
            c_E7E43C = c_E7E43C2;
        }
        catch (Exception exception) {
            long unused2 = 0x174D2C5BA223A9BCL ^ l;
            Object[] objectArray = new Object[3 >> 1];
            objectArray[3 & 4] = exception;
            RusherhackImpl49.field591.error("Relations", objectArray);
            c_E7E43C = c_E7E43C2;
        }
        c_E7E43C.setMinWidth(100.0);
        c_E7E43C2.setMinHeight(100.0);
        ResizeableWindowImpl7 c_E7E43C6 = c_E7E43C2;
        long unused3 = 0x49808953A96B095AL ^ l;
        ResizeableWindowImpl7 c_E7E43C7 = c_E7E43C2;
        c_E7E43C2.string110 = new ListView$5(c_E7E43C7, "Friends", c_E7E43C7, c_E7E43C7.string104);
        ResizeableWindowImpl7 c_E7E43C8 = c_E7E43C2;
        long unused4 = 0x465AC65A2D3881CBL ^ l;
        ResizeableWindowImpl7 c_E7E43C9 = c_E7E43C2;
        c_E7E43C6.method26 = new ListView$5(c_E7E43C9, RusherhackImpl31.p("<enc:9a72eee>"), c_E7E43C9, c_E7E43C9.field282);
        ResizeableWindowImpl7 c_E7E43C10 = c_E7E43C2;
        ResizeableWindowImpl7 c_E7E43C11 = c_E7E43C2;
        c_E7E43C2.field356 = new TabbedView((Window)c_E7E43C11, List.of(c_E7E43C2.string110, c_E7E43C11.method26));
        RusherhackImpl49.invoke132.subscribe(c_E7E43C2);
    }

    @Override
    public WindowView getRootView() {
        long l = c ^ 0x4D17CB71B227L;
        return this.field356;
    }

    @Subscribe
    private void decode11(EventRusherHack$PostInit object) {
        long l = c ^ 0x5D6108DE6EB5L;
        ResizeableWindowImpl7 c_E7E43C = object2;
        Object object2 = object;
        object = c_E7E43C;
        ((ResizeableWindowImpl7)object).field629();
    }

    public void field629() {
        block9: {
            PlayerRelation playerRelation;
            Object object;
            boolean bl;
            ResizeableWindowImpl7 c_E7E43C;
            block8: {
                long l = c ^ 0x1D1F1AAA4D33L;
                c_E7E43C = this;
                boolean bl2 = ResizeableWindowImpl3.invoke15();
                c_E7E43C.string104.clear();
                bl = bl2;
                object = this = RusherhackImpl49.field381.invoke111().getFriends().iterator();
                while (true) {
                    if (!object.hasNext()) break;
                    playerRelation = (PlayerRelation)this.next();
                    try {
                        object = this;
                        ResizeableWindowImpl7 c_E7E43C2 = c_E7E43C;
                        c_E7E43C.string104.add(new ListItemContent$8(c_E7E43C2, playerRelation, c_E7E43C2.string110));
                        if (!bl) {
                            continue;
                        }
                        break block8;
                    }
                    catch (class_151 class_1512) {
                        throw ResizeableWindowImpl7.e(class_1512);
                    }
                }
                ResizeableWindowImpl7 c_E7E43C3 = c_E7E43C;
                c_E7E43C3.string110.resort();
                c_E7E43C3.field282.clear();
                object = RusherhackImpl49.field381.invoke111().getEnemies().iterator();
            }
            Object object2 = this = object;
            while (true) {
                if (!object2.hasNext()) break;
                playerRelation = (PlayerRelation)this.next();
                try {
                    if (!bl) {
                        object2 = this;
                        ResizeableWindowImpl7 c_E7E43C4 = c_E7E43C;
                        c_E7E43C.field282.add(new ListItemContent$8(c_E7E43C4, playerRelation, c_E7E43C4.method26));
                        continue;
                    }
                    break block9;
                }
                catch (class_151 class_1513) {
                    throw ResizeableWindowImpl7.e(class_1513);
                }
            }
            c_E7E43C.method26.resort();
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 e(class_151 class_1512) {
        return class_1512;
    }

    private static String f(byte[] byArray) {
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

    private static String d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2603;
        if (p[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])q.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl7", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = e[n2].getBytes("ISO-8859-1");
            ResizeableWindowImpl7.p[n2] = ResizeableWindowImpl7.f(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return p[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableWindowImpl7.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x23F4;
        if (s[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = r[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])t.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    t.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl7", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ResizeableWindowImpl7.s[n2] = n3;
        }
        return s[n2];
    }

    private static int e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ResizeableWindowImpl7.e(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int K(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (D[n3] != null) {
            return n3;
        }
        Object object = u[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 11;
            case 1 -> 63;
            case 2 -> 22;
            case 3 -> 12;
            case 4 -> 40;
            case 5 -> 39;
            case 6 -> 36;
            case 7 -> 17;
            case 8 -> 59;
            case 9 -> 34;
            case 10 -> 37;
            case 11 -> 45;
            case 12 -> 13;
            case 13 -> 14;
            case 14 -> 2;
            case 15 -> 25;
            case 16 -> 56;
            case 17 -> 0;
            case 18 -> 60;
            case 19 -> 31;
            case 20 -> 20;
            case 21 -> 18;
            case 22 -> 44;
            case 23 -> 55;
            case 24 -> 3;
            case 25 -> 50;
            case 26 -> 42;
            case 27 -> 35;
            case 28 -> 54;
            case 29 -> 33;
            case 30 -> 57;
            case 31 -> 5;
            case 32 -> 15;
            case 33 -> 61;
            case 34 -> 16;
            case 35 -> 8;
            case 36 -> 7;
            case 37 -> 58;
            case 38 -> 41;
            case 39 -> 26;
            case 40 -> 62;
            case 41 -> 48;
            case 42 -> 30;
            case 43 -> 47;
            case 44 -> 23;
            case 45 -> 53;
            case 46 -> 21;
            case 47 -> 6;
            case 48 -> 1;
            case 49 -> 4;
            case 50 -> 43;
            case 51 -> 28;
            case 52 -> 19;
            case 53 -> 27;
            case 54 -> 24;
            case 55 -> 52;
            case 56 -> 51;
            case 57 -> 38;
            case 58 -> 46;
            case 59 -> 9;
            case 60 -> 10;
            case 61 -> 49;
            case 62 -> 29;
            default -> 32;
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
        ResizeableWindowImpl7.D[n3] = new String(cArray);
        return n3;
    }

    private static void j() {
        Object[] objectArray = u;
        u[0] = "koB\rd<wu@Q~(gv\u000b@z asQ\rw9m3PJ8>msALagrt@T8\u0005mnQu\u007f,s";
        objectArray[1] = Void.TYPE;
        ResizeableWindowImpl7.D[1] = "java/lang/Void";
        objectArray[2] = "IKs@\"8UQq\u001c8,ER:\r<$CW`@9 VU:\u01d2";
        objectArray[3] = "~\u0005[\u0006F'`\rAI$;g\u0010";
        objectArray[4] = "T^>G%\u001b_Q/\bD\u0015TZ+R";
        objectArray[5] = Boolean.TYPE;
        ResizeableWindowImpl7.D[5] = "java/lang/Boolean";
        objectArray[6] = "\u001aCs[Uo\u0004Ki\u00142n\u0015PdN\u0014h";
        objectArray[7] = "Rq'c\u0017pNk%?\rd^hn.\tlXm4c\fhMon\u02ae";
        objectArray[8] = "8\u007f!Q\u0001\b8\u007f6\r\r\u0007\"46\u0013\r\u0012%EdJ]";
        objectArray[9] = "SF-\u0006D5O\\/Z^!__dKZ)YZ>\u0006_-LXd\u0446";
        objectArray[10] = "AG\u001eT\u0017z]]\u001c\b\rnM^W\u0019\tfK[\rT\u043a";
        objectArray[11] = "\b6Zdm\u007f\u0014,X8wk\u0004/\u0013)sc\u0002*Idvg\u0017(\u0013\u0399";
        objectArray[12] = "\u001aJ4K\u001ad\u0006P6\u0017\u0000p\u0016S}\u0006\u0004x\u0010V'K\ta\u001c\u0016&\fFf\u001cV7\n\u001f?\u0003Q6\u0012FE\u0014Z1\u0000\fG\u001c]$";
        objectArray[13] = "y\u0007<=\u000eKe\u001d>a\u0014_u\u001eup\u0013Ls[7|\u001bY\u007f\u001b<=5ry\u0012";
        objectArray[14] = "A\ftW\u001eGJ\u0003e\u0018c_Y\u0004lQ";
        objectArray[15] = "}\u0017\u0017\u0001`.\b7\u001c\u000eqai9\u0017\u0005u;\u001d";
        objectArray[16] = "~\u000f''bMb\u0015%{xYr\u0016nj\u007fJtS%\u007fuVeS\u0005\u007fuVe?5z";
        objectArray[17] = "1ABT/y-[@\b5m=X\u000b\u00191e;]QT4a._\u000b\u03f2";
        objectArray[18] = "x'iW\u0012Yd=k\u000b\bMt> \u001a\u000f^r{m\u0016\rAv;jW\u0005Tt0~\r\tCy& =\t_g4z\u001a\bio6k\t\u0014Ex;";
        objectArray[19] = "\r&=2 G\u0011<?n:S\u0001?t\u007f>[\u0007:.23B\u000bz<y3F\u0017&?2%[\f05k|`\u0007'3f7S\u00008?K;\\\u0006;-";
        objectArray[20] = Double.TYPE;
        ResizeableWindowImpl7.D[20] = "java/lang/Double";
        objectArray[21] = "Yip0\r2Esrl\u0017&Up9}\u00105S5{q\u0018 _up03(Q|rl";
        objectArray[22] = "t\u001bv%[\\h\u0001tyAHx\u0002?hE@~\u0007e%HYrGwnH]n\u001bt%^@u\r~|\u0007~r\u0007ud^";
        objectArray[23] = "&\u0005\u001a4#<:\u001f\u0018h9(*\u001cSy= ,\u0019\t409 Y\u000f\u007f?-,\u0005S}#(9\u001f\u0014y\u007f\u0000\u000e\u0005\u001cj9 *";
        objectArray[24] = ",H6V3{w\u0012!:$mgE4F^z O7B:9z\\N";
        objectArray[25] = "\u0010vx\u0014q@C}(\u001b\u0017ND\u001c|\u0018'\u0017Hf5\u0015/V*'(G)KPn%Oh)\u0010vx\u0014q@C}(\u001b\u0017";
        objectArray[26] = "Y\u0011\u000e\u0006E}H\u0018QS vN\u0017N\bZlY\u00105XO=\r\u001fO\u0011B5L}O_MtK\u0019\f\u0005^\r";
        objectArray[27] = "\u000b\u001eJ3\u0004,YN\u0005%y5`NI7\u0001'Z\u001d\u0016`\u0013M\t\u001b\u001e$\u0013wZDI6y";
        objectArray[28] = ";%Fw\u0014y>>Ih+$j,V\u0006\u0010-7bH|Y ?#*";
        objectArray[29] = "<\u000f\u0000:Nq0C\u001a067PZE:Nqj\t\u001am\\\u001b9\u000f\u0012)\\!jPE;6";
        objectArray[30] = "'6f,[Z{m8}0\u051a\u0018;bf\u000fK&41{\f";
        objectArray[31] = "]J\u00194=\f\u000eAI;[\u0004\u001bM\\>'\u0002\u001d \u001a.7\u0014X\u001b\u001f58\u000bg";
        objectArray[32] = "`\u000f+l\u0001b0\u0015/j1xa\u0018SbW\\m\bjc1n1\u0005)>\bq1\u000ei\u0003K?a\u001dng\berd";
        objectArray[33] = "?_[S1bqALPO\u027f\u0003\u001bZ\u001e,ujHQN#";
        objectArray[34] = "\u0003x\u0010D\u001b]\u0006c\u001f[$\u0006Vz:XT\u001a?:\f\u000eG\u001eEo\u0017\u0004\u0014f";
        objectArray[35] = "\u0013P-Lx<@[}C\u001e>MW{U\u001e/\u0015WkWzlOD\u0012";
        objectArray[36] = "EI\u007fnGZ\u000bWhm9\u0212y\tt,BL\u0004U*,X";
        objectArray[37] = "j Z(|&$>M+\u0002\u041cV`Qjy0+<\u000fjc";
        objectArray[38] = "uaDL}N1+X\t\f\u001a\"%dMm\u0018)5Q76\u001fp:L^e\u0014 5*";
        objectArray[39] = "]'P\u0015?N\u0001|\u000eDT\u0564b.\u0007\u00141G\u0012?\u000eKd";
        objectArray[40] = "\u001b\u0001SXs5_KO\u001d\u0002aLEpEok@TF#8d\u001eZ[JkoNU=";
        objectArray[41] = " 4s^JEn*d]4\u03a7\u001czrFJH#&vE\b";
        objectArray[42] = "S$?7h(Z 8iP}\u0018?dwPy^.{gj*\u0001yi\r:(\u001e\u007fxr<`\b*\u0003wl}\u001b=g46nb";
        objectArray[43] = "cmC>\u001bk-sT=e\u0567_i\u0014!\u001cb;*N2e";
        objectArray[44] = "&!\"g\u00063u*rh`3p'\u001d?\u000fj\")gv\u0002bcK&t[9d1soQj\u001c";
        objectArray[45] = "N\u001ebI\u000e=\u0000\u0000uJp!r^4\u0002\u001b7O\f6B\u0016LL]0P\u000bq\u001e_p]p";
        objectArray[46] = "Y(pPsm\t2tVCwX?\b^%LX\"\"_?\fX~,\u0000~5G~'@Cv\t.4G'5S=M";
        objectArray[47] = "\u001f\u001fZ\u0013XrQ\u0001M\u0010&\u04ab#]O\nT}R\u0013Q\u001dW";
        objectArray[48] = "\u0007\u001f\r\u0007\u0013\u0007I\u0001\u001a\u0004m\u0452;[\fJ\u000e\u0010R\b\u0007\u001a\u0001";
        objectArray[49] = "\u0006\u0011^j_\u0005U@Vuo\u0003\u0005\fos\b\u001eh\u001f\u0013\"PD\u0016\u001f\u0015!_x\u0012LCa\u0017\u001cQ\u0016P\u0018";
        objectArray[50] = "GivX\u001ft\u001b2(\tt\u04c6x0u\f\u000fiCt?\u0010J\u0018";
        objectArray[51] = "\u0011h7\u000eL\u0000M3i_'\u03a4.4o\u000f\u001d\u0007Bh4QL";
        Object[] objectArray2 = objectArray;
        objectArray[52] = "&y>\u0002v&h4e\u001c\u0013\u0145\u00192+Bp,cg0H#T";
    }

    private static Class L(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ResizeableWindowImpl7.K(l, l2);
            object = u[n];
            try {
                if (!(object instanceof String)) break block2;
                ResizeableWindowImpl7.u[n] = clazz = Class.forName(D[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field s(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field t(Class clazz, String string, Class clazz2) {
        Field field = ResizeableWindowImpl7.s(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ResizeableWindowImpl7.t(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field M(long l, long l2) {
        int n = ResizeableWindowImpl7.K(l, l2);
        Object object = u[n];
        if (object instanceof String) {
            String string = D[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableWindowImpl7.L(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableWindowImpl7.L(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableWindowImpl7.s(clazz3, string2, clazz2)) != null) {
                    ResizeableWindowImpl7.u[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableWindowImpl7.t(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableWindowImpl7.u[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableWindowImpl7.L(350458798395920L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method s(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method t(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ResizeableWindowImpl7.s(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ResizeableWindowImpl7.t(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method N(long l, long l2) {
        int n = ResizeableWindowImpl7.K(l, l2);
        Object object = u[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = D[n];
                int n3 = string2.indexOf(8);
                clazz3 = ResizeableWindowImpl7.L(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableWindowImpl7.L(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableWindowImpl7.s(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableWindowImpl7.u[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableWindowImpl7.L(350458798395920L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableWindowImpl7.t(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableWindowImpl7.u[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableWindowImpl7.L(350458798395920L, 0L);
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

    private static MethodHandle j(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00aa' || c == 'p' || c == '\u00f0' || c == 'G') {
                field = ResizeableWindowImpl7.M(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00aa' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ResizeableWindowImpl7.N(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object j(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ResizeableWindowImpl7.j(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite o(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl7.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl7.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl7.class, "j", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T j(Object... args) { return null; }
    static <T> T o(Object... args) { return null; }
}

