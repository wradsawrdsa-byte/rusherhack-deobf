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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3965;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.events.game.Game$7;
import org.rusherhack.client.impl.events.game.EventCancellableImpl19;
import org.rusherhack.client.impl.field267;
import org.rusherhack.client.impl.field275;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class BaseFinder
extends ToggleableModule {
    public static class_2338 field547;
    public static class_243 field463;
    private final BlockListSetting field275;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    public BaseFinder() {
        super(RusherhackImpl26.field571("igOwJ"), ModuleCategory.CLIENT);
        long l = a ^ 0x5140F5496D0DL;
        long unused0 = 0x483C5530A3463E70L ^ l;
        BaseFinder module_14C56F = this;
        long unused1 = 0x57C5B03756ECC206L ^ l;
        long unused2 = 0x1939908CC6FBBD2EL ^ l;
        module_14C56F.field275 = new BlockListSetting("Blocks1", RusherhackImpl26.field571("$8)1.02%\"w%;(4,$"), new class_2248[3 >> 2]);
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[3 ^ 3] = this.field275;
        this.registerSettings(settingArray);
    }

    @Subscribe
    private void string105(Game$7 object) {
        long l = a ^ 0x40AFCF6BDAA0L;
        BaseFinder module_14C56F = object2;
        Object object2 = object;
        object = module_14C56F;
        field547 = ((EventCancellableImpl19)object2).invoke71();
    }

    @Subscribe
    private void string9(EventRender3D eventRender3D) {
        Object object;
        long l;
        block9: {
            Object object2;
            block8: {
                class_239 class_2393;
                Setting[] settingArray;
                block6: {
                    block7: {
                        l = a ^ 0x4E37A58D0AEEL;
                        settingArray = org.rusherhack.client.impl.field275.invoke63();
                        BaseFinder module_14C56F = object3;
                        try {
                            class_2393 = Globals.mc.field_1765;
                            if (settingArray == null) break block6;
                            if (class_2393 != null) break block7;
                        }
                        catch (class_151 class_1512) {
                            throw field267.a(class_1512);
                        }
                        return;
                    }
                    class_2393 = Globals.mc.field_1765;
                }
                object2 = object3 = class_2393;
                try {
                    try {
                        if (settingArray == null) break block8;
                        if (!(object2 instanceof class_3965)) break block9;
                    }
                    catch (class_151 class_1513) {
                        throw field267.a(class_1513);
                    }
                    object2 = object3;
                }
                catch (class_151 class_1514) {
                    throw field267.a(class_1514);
                }
            }
            object = (class_3965)object2;
        }
        object = eventRender3D.getRenderer();
        Object object3 = Globals.mc.field_1765.method_17784();
        Object object4 = object;
        object4.begin(eventRender3D.getMatrixStack());
        int n = ColorUtils.transparency(Color.RED, (float)((Color)0.3f)).getRGB();
        CallSite callSite = BaseFinder.d("c", (Object)Globals.mc, (long)-7172811075978866147L, (long)l).l;
        object = ((class_243)((Object)callSite)).method_1031(1.0, 0.0, 0.0);
        object3 = ((class_243)((Object)callSite)).method_1031(1.0, 0.0, 1.0);
        class_243 class_2432 = ((class_243)((Object)callSite)).method_1031(0.0, 0.0, 1.0);
        object4.drawQuad((class_243)((Object)callSite), (class_243)object, (class_243)object3, class_2432, (int)((class_243)n));
        object4.end();
    }

    @Subscribe
    private void field533(EventUpdate object) {
        BaseFinder module_14C56F = object2;
        Object object2 = object;
        object = module_14C56F;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(6849301748817173598L, -8735892406272965603L, MethodHandles.lookup().lookupClass()).a(93224044753242L);
        long l = a ^ 0x4FE1FFF42E2FL;
        f = new Object[52];
        g = new String[52];
        BaseFinder.b();
        e = new HashMap(13);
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
        String string = "\u00d4\u001c\u00c8\u0082%\u00cb\u0092\u0089\u0014\u0011\u001f\u00f2\u00fcK\f\u00840q\u00d7f\u0018\u00efu\u00e1wy$\u0001\u00aa6\u009e\u00a2)Xc#\n(\u00c8\u0011\u00fc\u00c3V.\u00c5\u009d2\u00e1*]\u0011\u00cf\u00fe\u00a5\u0011\u008f_\u00cd\u0010\u00c3N\u00e2\u00d4\u00b0O\u0010){\u00ac{\u0004m\u00e0\u0082\u009c\u00d9\u00ee\u0095\u000f\u00865G";
        int n2 = "\u00d4\u001c\u00c8\u0082%\u00cb\u0092\u0089\u0014\u0011\u001f\u00f2\u00fcK\f\u00840q\u00d7f\u0018\u00efu\u00e1wy$\u0001\u00aa6\u009e\u00a2)Xc#\n(\u00c8\u0011\u00fc\u00c3V.\u00c5\u009d2\u00e1*]\u0011\u00cf\u00fe\u00a5\u0011\u008f_\u00cd\u0010\u00c3N\u00e2\u00d4\u00b0O\u0010){\u00ac{\u0004m\u00e0\u0082\u009c\u00d9\u00ee\u0095\u000f\u00865G".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = BaseFinder.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[3];
                field463 = null;
                break;
            }
            n3 = string.charAt(n4);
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3D0C;
        if (c[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/impl/BaseFinder", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            BaseFinder.c[n2] = BaseFinder.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BaseFinder.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/BaseFinder" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 50;
            case 1 -> 31;
            case 2 -> 35;
            case 3 -> 52;
            case 4 -> 28;
            case 5 -> 45;
            case 6 -> 57;
            case 7 -> 15;
            case 8 -> 40;
            case 9 -> 11;
            case 10 -> 3;
            case 11 -> 0;
            case 12 -> 21;
            case 13 -> 58;
            case 14 -> 33;
            case 15 -> 63;
            case 16 -> 6;
            case 17 -> 43;
            case 18 -> 9;
            case 19 -> 59;
            case 20 -> 5;
            case 21 -> 10;
            case 22 -> 37;
            case 23 -> 62;
            case 24 -> 32;
            case 25 -> 4;
            case 26 -> 38;
            case 27 -> 17;
            case 28 -> 23;
            case 29 -> 1;
            case 30 -> 25;
            case 31 -> 51;
            case 32 -> 34;
            case 33 -> 56;
            case 34 -> 8;
            case 35 -> 44;
            case 36 -> 55;
            case 37 -> 12;
            case 38 -> 30;
            case 39 -> 46;
            case 40 -> 41;
            case 41 -> 48;
            case 42 -> 20;
            case 43 -> 53;
            case 44 -> 27;
            case 45 -> 42;
            case 46 -> 36;
            case 47 -> 61;
            case 48 -> 18;
            case 49 -> 24;
            case 50 -> 13;
            case 51 -> 26;
            case 52 -> 60;
            case 53 -> 14;
            case 54 -> 49;
            case 55 -> 2;
            case 56 -> 19;
            case 57 -> 54;
            case 58 -> 22;
            case 59 -> 29;
            case 60 -> 47;
            case 61 -> 39;
            case 62 -> 16;
            default -> 7;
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
        BaseFinder.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "\u0013_GxGf\u000fEE$]r\u001fF\u000e5Yz\u0019CTxTc\u0015\u0003R3[w\u0019_\u000e\u001fgv\u0012IE$PaOi";
        objectArray[1] = "\u001a;\u0011I;.\u001a;\u0006\u00157!\u0000p\u0006\u000b74\u0007\u0001WSe";
        objectArray[2] = Integer.TYPE;
        BaseFinder.g[2] = "java/lang/Integer";
        objectArray[3] = Void.TYPE;
        BaseFinder.g[3] = "java/lang/Void";
        objectArray[4] = ",>L\u001f\u000e\",>[C\u0002-6u[]\u000281\u0004\f\u0004[|";
        objectArray[5] = "~op\b\u0004K~ogT\bDd$gJ\bQcU7\u0017Y";
        objectArray[6] = "({>H8h({)\u00144g20)\n4r5A}Rc";
        objectArray[7] = "\u0015\"x \fa\t8z|\u0016u\u0019;1m\u0012}\u001f>k \u001fd\u0013~zx\u001bz\u000e#1|\u001bz\u001e5m ;b\u001f>k\\\u001bz\u001e5m=:";
        objectArray[8] = "h\u0012.\u0017Vwu\u0007v5\u0017zm\u0001";
        objectArray[9] = "b{\u0007R\u0001#~a\u0005\u000e\u001b7nbN\u001f\u001f?hg\u0014R\u001a;}eN\u0225";
        objectArray[10] = "I*,8M\u0012`\u00130\"ONz\u0007 !\u0004_}\u0014&dYYf\u0012*$M\u0012A\u00037>CRu]";
        objectArray[11] = "LBb%p\u0007LBuy|\bV\tug|\u001dQx$8$";
        objectArray[12] = Double.TYPE;
        BaseFinder.g[12] = "java/lang/Double";
        objectArray[13] = ")\u001c\n1\u0012\u00035\u0006\bm\b\u0017%\u0005C|\f\u001f#\u0000\u00191\t\u001b6\u0002C\u024f";
        objectArray[14] = "\u0006-\n \u0002\u0001\u0006-\u001d|\u000e\u000e\u001cf\u001db\u000e\u001b\u001b\u0017O;^";
        objectArray[15] = "A\u0007D\u0017Dz]\u001dFK^nM\u001e\rZY}K[VM_c][`VZ`\\ WPZ|";
        objectArray[16] = Float.TYPE;
        BaseFinder.g[16] = "java/lang/Float";
        objectArray[17] = "\t\u0004\rHVZ\u0015\u001e\u000f\u0014LN\u0005\u001dD\u0005HF\u0003\u0018\u001eHE_\u000fX-\nKM\u0007\u001a\u0019";
        objectArray[18] = "N\u0005G@x?R\u001fE\u001cb+B\u001c\u000e\rf#D\u0019T@k:HYF\u000bk>T\u0005E@g%E\u0002L\u000b$\u0007N\u0013U\u0002o\t@\u0003E\te8X";
        objectArray[19] = "-%~\u00160c1?|J*w!<7[.\u007f'9m\u0016#f+yj]6b+9~\u0016\u0000z-4rt+e6\u0004|L6\u007f,0";
        objectArray[20] = ";\u0003\"5a)'\u0019 i{=7\u001akx\u007f51\u001f15z1$\u001dk\u00da";
        objectArray[21] = "y[\u0014h\u000e\u0006rT\u0005's\u001eaS\fn";
        objectArray[22] = "X?Jhe\u001bD%H4\u007f\u000fT&\u0003%{\u0007R#Yhv\u001e^cK#v\u001aB?Hhz\u0001S8A#9#X)X*r";
        objectArray[23] = "\u0012I\u0011S\u0003t;p\rI\u0001(!d\u001dJJ9&w\u001b\u000f\u0017?=q\u0017O\u0003t\u001a`\nU\r4.>";
        objectArray[24] = "Wf9;\u001a\u001bK|;g\u0000\u000f[\u007fpv\u0007\u001c]:=z\u0005\u0003Yz:;\u0018\u001cWw;f\u001b\u0007VspV\u0007\u0003Uu0q8\u001cWw;f\u001b\u0007Vs\r|\u0006\u0005";
        objectArray[25] = "(\u001a[@$\"(\u001aL\u001c(-2QL\u0002(85 \u001d]zs";
        objectArray[26] = "\u001c1q\u001e/o\u0000+sB5{\u0010(8S1s\u0016-b\u001e4w\u0003/8U+\u007f\u001d7e\u001e:{\u001e&8\u00dc";
        objectArray[27] = " YR:)Y+VCuHW ]G/";
        objectArray[28] = "'K$\u0018pb|D\"\u0001\u0001D\bxW9]\u000f'K$\u0018pb|D\"\u0001";
        objectArray[29] = "o4[Sa-bp\f\"2.fv8_78\u000fx\u0005E=h6l\u001cA^%kn\u0002\u001eg1rjaS:3l5XG#7\u000fx\u0005E=h6l\u001cA^mv3P\u0018%$q5P\"d0qf\u0001\\2it9a";
        objectArray[30] = "|Lj\u000bf\u000bq\b=z4\u0014pqj\u001e'\u001d|\u000f<G\"B\u001c";
        objectArray[31] = "K\u0002.\tkJ\u0018\u000f'_\u0014\u04edz\u0004cJhCJ\u001f~W,";
        objectArray[32] = "-vU4Ra 2\u0002E\u0007u\"*\tEV&7p\u0014$\u001da*.o\u007f\tf\"+\u0011)Pc}K";
        objectArray[33] = "K5Gq\u001by\u0016{_nt&\u0011'Rm#qOp\n\u0001H-\u001b-G1\u00154As";
        objectArray[34] = "33\u0014\u0001\u0018,c=\u0018Rdyb=3\u0001\u0018ln1-\u0014\r}lAMV\u001e-t \u0006\u0011\u0003s\u000f";
        objectArray[35] = "\u007f9[r\u007f)(tNg\u0005>,xzBOQx}\u001a<?*1z\u001c<\u0005";
        objectArray[36] = "w*\t\u001ao&$'\u0000L\u0010\u020fF E\u001du=/ [^!";
        objectArray[37] = "Z\u000fq\u00033\u000b\n\bg\fI\u02e2d\u00079\u00013Y\\Y{\\7a";
        objectArray[38] = "ej\nuK\u0012}<\u00043%\u0359\u0004;\brYS4 \u0015o\u001d\"";
        objectArray[39] = "yh/\u0016\u0007.<{?\u0011:-+k5MV\u001f\u007f(j\u001a\u0006H7s2I\u0006q#j6*";
        objectArray[40] = "\u0001xFv0P\u0015aB\u0015i\u0004\f|Fy[PH'\u0018\u0015<\u0014J'Lzl\u0017\n'!%qSKqNur\u0013K\u001c\u0011h6R\u001dsAkvRpmEroUIy\\v\f";
        objectArray[41] = "$\u0015vMm\u001fw\u0018\u007f\u001b\u0012\u000e\u0015B6\u0013x\u000exC6\u0015(g$\u0002!\u001f{\n%\u0002'O\u0012";
        objectArray[42] = "\fu\u001dB$$\u0004;A\n\u001b\u04bfa'KCx#\u001a'\u001c\u0001\"I\u000frI\u0019q2\u000f%\u000bC\u001b";
        objectArray[43] = "I\u001d-ZeQ\\\u00190Q\u0017TJ\u001f*CkC]+&DkOA\u001f08x\u001eE\ns\u0000&\\\u0018\u000eK\u0002sPH\u00105T*U\u0017p";
        objectArray[44] = "\"aV\u001e\u0000A2!\u0015EzQ22\u000f_\u0002D26\u000fO\u000b-vf\u0012[\u0000U!+\u0007NzG&8SJC\u0011' \u001b$D\u00103$\u0013\\\u0013]&1i";
        objectArray[45] = "K\u000e\u0018m=\u0014\u0016\u0017B3LA\u001a\u0017\u0013m sHPJ:}$\u0006\u000f\u0014ip\u001d\u0012\u0016\u0010\n";
        objectArray[46] = "][\u007f?X.T\u0004u)$)]5)1U<Y\u0004t\u007fM#";
        objectArray[47] = "m\u001eFf\u0014\b:SSsn*\u001eo='S\u000b,YEp\u001e\u001e9";
        objectArray[48] = "^g\u0007\\sI\u000ei\u000b\u000f\u000f\u001c\u000fi?Xi\u001f\u000fo\bO\u000f\u0013_/\u0014\nv\u001e\u001bxe";
        objectArray[49] = "\u001f\u0014uG.;BZmXAdE\u0006`[\u00163\u001bU97~u^W9Q;fNP";
        objectArray[50] = "GI:\u0004.&C^/\u0004B6(YfS!pSY1\u0011{\u001aF\fd\t(aF[&SB";
        Object[] objectArray2 = objectArray;
        objectArray[51] = "3\u0015niRC`\u0018g?-\u0475\u0002\u0002;6N\u0007;\u0016\"2";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BaseFinder.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                BaseFinder.f[n] = clazz = Class.forName(g[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = BaseFinder.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BaseFinder.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = BaseFinder.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = BaseFinder.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BaseFinder.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BaseFinder.o(clazz3, string2, clazz2)) != null) {
                    BaseFinder.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BaseFinder.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BaseFinder.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BaseFinder.D(1924988879391427L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = BaseFinder.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BaseFinder.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = BaseFinder.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = BaseFinder.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BaseFinder.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BaseFinder.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        BaseFinder.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BaseFinder.D(1924988879391427L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BaseFinder.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BaseFinder.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BaseFinder.D(1924988879391427L, 0L);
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

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'c' || c == '\u00a2' || c == '\u00d4' || c == '\u00ed') {
                field = BaseFinder.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'c' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BaseFinder.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BaseFinder.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/BaseFinder" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BaseFinder.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BaseFinder.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T end(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

