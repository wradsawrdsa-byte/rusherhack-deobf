/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.RusherhackImpl43;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.utils.WebUtils;
import org.rusherhack.client.impl.ListHudElementImpl;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ShortListHudElementImpl7
extends ShortListHudElement {
    private final BooleanSetting field262;
    private final Timer invoke89;
    private int field316;
    private final BooleanSetting string20;
    private int field145;
    private static final long e;
    private static final String[] g;
    private static final String[] o;
    private static final Map p;
    private static final long q;
    private static final Object[] u;
    private static final String[] v;

    public ShortListHudElementImpl7() {
        super(RusherhackImpl31.p("iz]z]"));
        long l = e ^ 0x191C2ADA6BCAL;
        ShortListHudElementImpl7 c_FD0158 = this;
        long unused0 = 0x237525C78523AB82L ^ l;
        ShortListHudElementImpl7 c_FD01582 = this;
        long unused1 = 0x41F799C355141901L ^ l;
        ShortListHudElementImpl7 c_FD01583 = this;
        long unused2 = 0x68A79BC240F81412L ^ l;
        this.field262 = new BooleanSetting("Normal", (3 & 5) != 0);
        ShortListHudElementImpl7 c_FD01584 = this;
        long unused3 = 0x461736511DE4FA6AL ^ l;
        c_FD01583.string20 = new BooleanSetting(RusherhackImpl31.p("<enc:b17f68>"), (4 ^ 5) != 0);
        ShortListHudElementImpl7 c_FD01585 = this;
        this.invoke89 = new Timer(0L);
        c_FD01582.field145 = -1;
        c_FD01582.field316 = -1;
        c_FD0158.setDescription(Notification.$("I+|:v*=-u<=7h4\\u007F<oyr?=)q8d<o*=0sy/;/-:*=(h<h<"));
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = this.field262;
        settingArray[2 ^ 3] = this.string20;
        ShortListHudElementImpl7.e("x", (Object)c_FD0158, (Object)settingArray, (long)2958318617978388776L, (long)l);
    }

    private void string98() {
        long l = e ^ 0x38F24B013BD0L;
        RusherhackImpl43.field33.execute(() -> {
            long l = e ^ 0x5489E4C0096CL;
            ShortListHudElementImpl7 c_FD0158 = object;
            try {
                int[] nArray = ShortListHudElementImpl7.method35();
                Object object = nArray;
                ShortListHudElementImpl7 c_FD01582 = c_FD0158;
                c_FD01582.field145 = (int)object[3 >> 2];
                c_FD01582.field316 = nArray[3 >> 1];
                return;
            }
            catch (Throwable throwable) {
                long unused0 = 0x1430F584F911152BL ^ l;
                Object[] objectArray = new Object[2];
                objectArray[5 >> 3] = throwable.getMessage();
                objectArray[3 >> 1] = throwable;
                c_FD0158.getLogger().warn("Unable to update queue length: {0}", objectArray);
                return;
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void decrypt2(EventUpdate object) {
        block5: {
            Timer timer;
            block4: {
                long l = e ^ 0xEA0D833F7E4L;
                String[] stringArray = ListHudElementImpl.field419();
                ShortListHudElementImpl7 c_FD0158 = object2;
                Object object2 = object;
                object = c_FD0158;
                try {
                    try {
                        timer = ((ShortListHudElementImpl7)object).invoke89;
                        if (stringArray != null) break block4;
                        if (!timer.passed(TimeUnit.MINUTES.toMillis(q))) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ShortListHudElementImpl7.a(class_1512);
                    }
                    Object object3 = object;
                    ((ShortListHudElementImpl7)object3).string98();
                    timer = ((ShortListHudElementImpl7)object3).invoke89;
                }
                catch (class_151 class_1513) {
                    throw ShortListHudElementImpl7.a(class_1513);
                }
            }
            timer.reset();
        }
    }

    public static int[] method35() {
        long l = e ^ 0x8A7D069DA85L;
        long unused0 = 0x1E3E7E98B5CBF3ECL ^ l;
        JsonObject jsonObject = (JsonObject)WebUtils.sendGetRequest(URI.create(RusherhackImpl31.p("*>6:1pme#:+dp(p>l<!e3?'?'")), (URI)((Object)WebUtils.ofJson(JsonObject.class))).body();
        int[] nArray = new int[2];
        long unused1 = 0x3A1A432BDE00596BL ^ l;
        nArray[3 ^ 3] = jsonObject.get(Notification.$("Q=D-O9Q")).getAsInt();
        long unused2 = 0x509B2E82CFD25357L ^ l;
        nArray[5 >> 2] = jsonObject.get(RusherhackImpl31.p(":0#-")).getAsInt();
        return nArray;
    }

    @Override
    public class_2561[] getComponents() {
        long l;
        block20: {
            Object object;
            int n;
            ArrayList arrayList;
            block21: {
                ShortListHudElementImpl7 c_FD0158;
                block22: {
                    boolean bl;
                    String[] stringArray;
                    block16: {
                        block17: {
                            Object object2;
                            int n2;
                            Object object3;
                            block18: {
                                block19: {
                                    l = e ^ 0x15B58C61E352L;
                                    c_FD0158 = arrayList2;
                                    ArrayList arrayList2 = new ArrayList();
                                    stringArray = ListHudElementImpl.field419();
                                    try {
                                        try {
                                            try {
                                                try {
                                                    bl = (Boolean)c_FD0158.field262.getValue();
                                                    if (stringArray != null) break block16;
                                                    if (!bl) break block17;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw ShortListHudElementImpl7.a(class_1512);
                                                }
                                                object3 = arrayList2;
                                                n2 = c_FD0158.field145;
                                                if (stringArray == null) {
                                                }
                                                break block18;
                                            }
                                            catch (class_151 class_1513) {
                                                throw ShortListHudElementImpl7.a(class_1513);
                                            }
                                            if (n2 != -1) break block19;
                                        }
                                        catch (class_151 class_1514) {
                                            throw ShortListHudElementImpl7.a(class_1514);
                                        }
                                        long unused0 = 0xBF39D4D58E54DE0L ^ l;
                                        object2 = RusherhackImpl31.p("<enc:463d48b2>");
                                    }
                                    catch (class_151 class_1515) {
                                        throw ShortListHudElementImpl7.a(class_1515);
                                    }
                                }
                                n2 = c_FD0158.field145;
                            }
                            long unused1 = 0x1401662B7A44DD07L ^ l;
                            object2 = "Queue: " + n2;
                            object3.add(class_2561.method_43470((String)object2));
                        }
                        bl = (Boolean)c_FD0158.string20.getValue();
                    }
                    try {
                        try {
                            try {
                                if (!bl) break block20;
                                arrayList = arrayList2;
                                n = c_FD0158.field316;
                                if (stringArray == null) {
                                }
                                break block21;
                            }
                            catch (class_151 class_1516) {
                                throw ShortListHudElementImpl7.a(class_1516);
                            }
                            if (n != -1) break block22;
                        }
                        catch (class_151 class_1517) {
                            throw ShortListHudElementImpl7.a(class_1517);
                        }
                        long unused2 = 0x34A8FA5901076618L ^ l;
                        object = "Grabbing priority queue length";
                    }
                    catch (class_151 class_1518) {
                        throw ShortListHudElementImpl7.a(class_1518);
                    }
                }
                n = c_FD0158.field316;
            }
            long unused3 = 0x3620085CCF24D27EL ^ l;
            object = "Priority Queue: " + n;
            arrayList.add(class_2561.method_43470((String)object));
        }
        return (class_2561[])ShortListHudElementImpl7.e("x", (Object)arrayList2, (Object)new class_2561[3 ^ 3], (long)-6806872493654123190L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String e(byte[] byArray) {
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x71B;
        if (o[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])p.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl7", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = g[n2].getBytes("ISO-8859-1");
            ShortListHudElementImpl7.o[n2] = ShortListHudElementImpl7.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ShortListHudElementImpl7.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (v[n3] != null) {
            return n3;
        }
        Object object = u[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 62;
            case 1 -> 50;
            case 2 -> 28;
            case 3 -> 47;
            case 4 -> 37;
            case 5 -> 24;
            case 6 -> 1;
            case 7 -> 55;
            case 8 -> 45;
            case 9 -> 8;
            case 10 -> 49;
            case 11 -> 42;
            case 12 -> 3;
            case 13 -> 26;
            case 14 -> 25;
            case 15 -> 5;
            case 16 -> 14;
            case 17 -> 9;
            case 18 -> 48;
            case 19 -> 43;
            case 20 -> 33;
            case 21 -> 63;
            case 22 -> 22;
            case 23 -> 15;
            case 24 -> 12;
            case 25 -> 34;
            case 26 -> 7;
            case 27 -> 21;
            case 28 -> 23;
            case 29 -> 53;
            case 30 -> 19;
            case 31 -> 4;
            case 32 -> 40;
            case 33 -> 2;
            case 34 -> 46;
            case 35 -> 31;
            case 36 -> 58;
            case 37 -> 20;
            case 38 -> 52;
            case 39 -> 10;
            case 40 -> 29;
            case 41 -> 60;
            case 42 -> 17;
            case 43 -> 57;
            case 44 -> 18;
            case 45 -> 39;
            case 46 -> 36;
            case 47 -> 0;
            case 48 -> 32;
            case 49 -> 13;
            case 50 -> 30;
            case 51 -> 38;
            case 52 -> 11;
            case 53 -> 59;
            case 54 -> 44;
            case 55 -> 27;
            case 56 -> 51;
            case 57 -> 6;
            case 58 -> 61;
            case 59 -> 35;
            case 60 -> 56;
            case 61 -> 41;
            case 62 -> 16;
            default -> 54;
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
        ShortListHudElementImpl7.v[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = u;
        u[0] = "+[\u0019\u0014+X7A\u001bH1L'BPY5D!G\n\u00140@4EP\u03b2";
        objectArray[1] = "F\u0014D\tI\u007fM\u001bUF4g^\u001c\\\u000f";
        objectArray[2] = "\u000bMLK5\u000b\u0017WN\u0017/\u001f\u0007T\u0005\u0006+\u0017\u0001Q_K.\u0013\u0014S\u0005\u03b7";
        objectArray[3] = "\n0\u00151.Z\n0\u0002m\"U\u0010{\u0002s\"@\u0017\nP*r";
        objectArray[4] = "MIp0^USAj\u007f<IT\\";
        objectArray[5] = "t\u0002oiO*\u007f\r~&.$t\u0006z|";
        objectArray[6] = Boolean.TYPE;
        ShortListHudElementImpl7.v[6] = "java/lang/Boolean";
        objectArray[7] = "!~\u007f\u001d`\u0005=d}Az\u0011-g6P}\u0002+\"kVf\u0004'b\u007f\u001dA\u0015:xq]u";
        objectArray[8] = "\f\u0013Y6\u0012]\u0010\t[j\bI\u0000\n\u0010{\u000fZ\u0006OM}\u0014\\\n\u000fY6\"G\f\r[y\u000e{\u0006\u0015Jq\u000eO";
        objectArray[9] = Integer.TYPE;
        ShortListHudElementImpl7.v[9] = "java/lang/Integer";
        objectArray[10] = "wGeM\t9wGr\u0011\u00056m\fr\u000f\u0005#j}#VRa";
        objectArray[11] = "\u00076\u0006C\u0000}\u00076\u0011\u001f\fr\u001d}\u0011\u0001\fg\u001a\fG_X$";
        objectArray[12] = "1_)4j\u0015:P8{\u0006\u00164R:4*";
        objectArray[13] = "{(q<\u0012\rg2s`\b\u0019w18q\f\u0011q4b<\t\u0015d68\u04cc";
        objectArray[14] = "\u0006g {(gsG+t9(\u000e_8s0af";
        objectArray[15] = "gH@U\r7{RB\t\u0017#kQ\t\u0018\u00100m\u0014I\u0014\u000b+nSD\u001a\u000b+gT\t\u000f\u00062m\u0014i\u0014\u000b+nSD\u001a\u000b+gT";
        objectArray[16] = "h\u001by@l:\u001d;rO}u|5yDy/\b";
        objectArray[17] = "q\u001b&#sr\u0004;-,b=e5&'fg\u0011";
        objectArray[18] = "ixZ-/\nfm\u0002\u0019S-";
        objectArray[19] = "W=4\u001a\u001cf[55QUnG=7\u001a1z[<\u001cX\u001edQ<-";
        objectArray[20] = "V&Io^\fZ.H$\u0017\u0004F&Jos\u0010Z'k#S\u0006V=";
        objectArray[21] = "C'uUHW_=w\tRCO><\u0018VKI;fU[RE{g\u000fSN_{E\u001eXwX<~\b";
        objectArray[22] = "s/uSUV|:-Z\u000fLi`KF\u000fHK+pB\u0014Vj+'p\u0014\\`\u0006b\\\u001fT|<";
        objectArray[23] = "YRX<[lVG\u00005\u0001vC\u001df)\u0001raV]-\u001al@V";
        objectArray[24] = "vm\u0018\tSL}b\tF>L}\u007f\u001d";
        objectArray[25] = "Tjf\u0011g\u0000HpdM}\u0014Xs/\\y\u001c^vu\u0011t\u0005R6gZt\u0001Njd\u0011}\u0000_6IJq0W}lZ{\u0001";
        objectArray[26] = Void.TYPE;
        ShortListHudElementImpl7.v[26] = "java/lang/Void";
        objectArray[27] = "egj#6^y}h\u007f,Ji~#n+Yo;kh%_\u007fgh#\rmotyx6NIzck-L\u007fglo(N";
        objectArray[28] = "\u0014k\u0016\n\u00121=R\n\u0010\u0010m'F\u001a\u0013[| U\u001cV\u0006z;S\u0010\u0016\u00121\u001cB\r\f\u001cq(\u001c";
        objectArray[29] = "4dL\u0016\u0001y*lVYLc0fO\u0005]i0q\u00142Wi=pN\u0018]_;wL\u001eLi";
        objectArray[30] = "2g1~{v9h 1\u0007o6h&}9\u007f";
        objectArray[31] = "zoYM\u0011lfu[\u0011\u000bxvv\u0010\u0000\u000fppsJM\u0137";
        objectArray[32] = "`\u000eZ\u0003j\u001e|\u0014X_p\nl\u0017\u0013Nw\u0019jRQB\u007f\ff\u0012Z\u0003Q'`\u001bZHj";
        objectArray[33] = "$hZb=;8rX>'/(q\u0013/ <.4Q#()\"tZb\u0006\u0002$}";
        objectArray[34] = "r\u001eg$y~\u0007>l+h1f0g lk\u0012";
        objectArray[35] = "2<";
        objectArray[36] = "`5,*<;k:=eF?x;-*p;o";
        objectArray[37] = "bty\u001aYY~n{FCMnm0WD^h(k@B@~(J]FI\u007f";
        objectArray[38] = Double.TYPE;
        ShortListHudElementImpl7.v[38] = "java/lang/Double";
        objectArray[39] = "r$_Gill,E\b$vv&\\T5|v1\u0007r.t}\u0010GO3";
        objectArray[40] = Long.TYPE;
        ShortListHudElementImpl7.v[40] = "java/lang/Long";
        objectArray[41] = "B53w=\u0013H*)o\u0005\u0005S8;hhn\u0010m1lx\fJm7}\u0005\u0005I41,x\u000fV.)\u0014";
        objectArray[42] = "\nf?\u0004+3\u0010g+m6ZSf!\u001538\tf'\u0004NcR=:\u0010,9R;+m";
        objectArray[43] = "'('<lX|>:4\u0002K\u001e}bvlF`z4or\"$z-jf\\#,4t\u0002";
        objectArray[44] = "Ry\\LvT\u000b9\fK\u0004]\u00028m\u001a`O\u0002D\b\u0012~]R?KOu\ro";
        objectArray[45] = "Z\u0014\u001eFY>JD\u0016Ee*JP\u0017L\tRZ[\rE\u0017kHV\fQen\u0013K]C\u0018=]L\\!";
        objectArray[46] = "2$3\u0010|) ydK\u0012=1|1d\u007f:\u0006w$V\u007f= \u001a6Ks%dg<Ti=\\t\"D|<<j2B}F3\u007f1Hm80&mL\u0012";
        objectArray[47] = "\u0004\u000fcbbkG\u001bg?\u001d0V\u0017?`q\u0002\u0007Pc8%U\u0002S<\u007f`7XS:n\u001de\u0000\f'6fj\u0006\u000e1\u0007";
        objectArray[48] = "\u0003_Kl\u007f\u0004\tV\u001ewE\bT]@},\u0004mS@m(b\u000f\nD!'\u001f\\DC E";
        objectArray[49] = "\u001aH'E!\u0017[\u001b9Y\u001e\u0015\u0007d4]z\b\u001b!/@.\b\u001a\u001a5Ve\u0003`[,\t\u007f\u0013[A:Bti";
        objectArray[50] = "G\u0006=O.\u000fU[j\u0014@\u0007Gz(\u0013&`F@n\tpPLG.\r@\u000eVW=\u000e \u0010FQ<t";
        objectArray[51] = "}\f\u0007I{G~U[M\u0004Su\u0005\u001a*?Xh\u0006VQ|\u0005cVk";
        objectArray[52] = "y\u001f\u0018ep\u000f%\u0006T{\u001a\u001fu\b\u000bbf\bb<\u0007ef\u0004~\b\u0011\u0019x\u0018 \u001f\u0018#\"Y'\u0004jx+U![\u000e\u007fyY%g";
        objectArray[53] = "5<_w?'n/C3Vt82bm9t84&o;t(0Ea1|'N";
        objectArray[54] = "Nu|grK\u0014ghfN_B}`\u0007w\u0018H\u007f{e-\u0018Nn\u0006a5ER<tgqRM\u0007g6~\u0019\u0017c`dr\u001d+";
        objectArray[55] = "\u0011o(\u001e|v\tkyG\u0016\u009duvy\u001du:\u001ej>\u000bw";
        objectArray[56] = "\u001c \u0003\u0012)\u0006\fp\u000b\u0011\u0015\u0010\bd\u001c\t\u0015\u000bT/HIq\f\u0006#Lu";
        objectArray[57] = "\u0012\\\u0005oLJV]\nb2AE\t`=SRFX\u001b~\u000eY\u0016e\\6R\u0019K\u0018\u000fxU\u0018)";
        objectArray[58] = "o2X(Ioe;\r3sw63J94g_k\u00074Bk\"8I3C\to2X(Ioe;\r3s";
        objectArray[59] = "\u0018\u0016x*A8\b\rn#<m\u0019\u0017U*}d\bk\"6[nN\u0000`*@nt";
        objectArray[60] = "\u0013>\u0001C\u0004fH-\u001d\u0007m!\u001e04S\u00161\t-\u0000B\f=\u0015LA\u0006\u000e\"\u000e.\u001b\u0006\b3s-I\u000eTf\u0017*\u001b\u0002PZ";
        objectArray[61] = "uk*,i\u001a.}7$\u0007\u0222L:ium\trc5ha";
        objectArray[62] = ":Wn&\u000f=aAs.a\u017b\u0003\u0006-\u007f\u000b.=_qb\u0007";
        objectArray[63] = "Q\u0015{V\\\u0006\n\u0003f^2\u01f6hDd\t^F\u0003\u0006x\u0012^";
        objectArray[64] = "B\u00180\u000b\u00009O\bnMf+B\t\u0001J^'W\bc\u0010^!Fum\u000e\u0002?RO}\u0015\u00146/";
        objectArray[65] = "\u0015\u001a=5\u0013\u0014N\f =}\u02f8,K\"j\u0011TG\t>q\u0011";
        objectArray[66] = "\u0014)ON=LUzQR\u0002w/\u0006`nOin:T@~\r\u0010{\u0007^b";
        objectArray[67] = "i>F_\u0012Q'?A\u001bm\u03c1X=\u001a\r\u0016C63E\u0000\n>";
        objectArray[68] = "*BAT=~$B[\u0016M9C\u001b\u0000M5h!A\u0000K$\u0015z\u001a[V0w \u001a]GM";
        objectArray[69] = "\t\u001bn1x\u0010\u0015\\x3\u0005\u0016\u001aJb/y\u0016jDx(|\u0016\u0007Bo(b{\u000b\u00169k9\u001f\fD5o\u0005";
        objectArray[70] = "VZ\u001dTA9\rL\u0000\\/\u02edoRTQ\u0017\u007f\u0002\\]\u0001OC";
        objectArray[71] = "\u001f+fyy\\D={q\u0017\u043c&%/q.\u001aB\"}}*&";
        objectArray[72] = "oj?w:N+k0zDP3\u001a d-]T5!{=\u0017&3el\",2(?g\u007f^4l(xD";
        objectArray[73] = "N\u0011vNU-U\u0003gH3y[\u0000Z\u0019Hm_\u0013rt\n.U\u0004b\u0016P.S\u0015\u001f";
        Object[] objectArray2 = objectArray;
        objectArray[74] = "*$vjGaq2kb)\u0409\u001321 N'\u007f\"a(M";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ShortListHudElementImpl7.S(l, l2);
            object = u[n];
            try {
                if (!(object instanceof String)) break block2;
                ShortListHudElementImpl7.u[n] = clazz = Class.forName(v[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field w(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field x(Class clazz, String string, Class clazz2) {
        Field field = ShortListHudElementImpl7.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ShortListHudElementImpl7.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = ShortListHudElementImpl7.S(l, l2);
        Object object = u[n];
        if (object instanceof String) {
            String string = v[n];
            int n2 = string.indexOf(8);
            Class clazz = ShortListHudElementImpl7.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ShortListHudElementImpl7.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ShortListHudElementImpl7.w(clazz3, string2, clazz2)) != null) {
                    ShortListHudElementImpl7.u[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ShortListHudElementImpl7.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ShortListHudElementImpl7.u[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ShortListHudElementImpl7.T(357610859820367L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method w(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method x(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ShortListHudElementImpl7.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ShortListHudElementImpl7.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = ShortListHudElementImpl7.S(l, l2);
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
                String string2 = v[n];
                int n3 = string2.indexOf(8);
                clazz3 = ShortListHudElementImpl7.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ShortListHudElementImpl7.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ShortListHudElementImpl7.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        ShortListHudElementImpl7.u[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ShortListHudElementImpl7.T(357610859820367L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ShortListHudElementImpl7.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ShortListHudElementImpl7.u[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ShortListHudElementImpl7.T(357610859820367L, 0L);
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

    private static MethodHandle l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'H' || c == '\u00ea' || c == '\u00d8' || c == 'M') {
                field = ShortListHudElementImpl7.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ShortListHudElementImpl7.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'x' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'N' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ShortListHudElementImpl7.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ShortListHudElementImpl7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ShortListHudElementImpl7.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ShortListHudElementImpl7.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T e(Object... args) {
        return null;
    }
    private static <T> T add(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T l(Object... args) { return null; }
}

