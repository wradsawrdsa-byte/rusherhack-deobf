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
import net.minecraft.class_1664;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$237;
import org.rusherhack.client.impl.method38;
import org.rusherhack.client.impl.string149;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class SkinBlink
extends ToggleableModule {
    private final Map<class_1664, BooleanSetting> field140;
    private final EnumSetting<Rusherhack$237> field473;
    private final NullSetting invoke74;
    private final Timer field206;
    private final NumberSetting<Integer> field403;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    public SkinBlink() {
        super("SkinBlink", "Flash skin layers on and off", ModuleCategory.MISC);
        block3: {
            int n;
            class_1664 class_16642;
            long l = a ^ 0x372A6645329L;
            SkinBlink module_F69270 = class_16642;
            int n2 = RusherhackImpl33.field192();
            long unused1 = 0xE3383AA246815DL ^ l;
            unused1 = 0x4CC3772AE88D0D2EL ^ l;
            SkinBlink module_F692702 = module_F69270;
            long unused2 = 0x31C8DD119C336793L ^ l;
            module_F69270.field473 = new EnumSetting<Rusherhack$237>("Mode", Rusherhack$237.ALL);
            SkinBlink module_F692703 = module_F69270;
            long unused3 = 0x20A1894F507049A2L ^ l;
            module_F692702.field403 = new NumberSetting<Integer>("V_~[k", 3, 3 & 4, (int)f);
            SkinBlink module_F692704 = module_F69270;
            long unused4 = 0x327A54B415D8FBEAL ^ l;
            module_F69270.invoke74 = new NullSetting("Layers");
            SkinBlink module_F692705 = module_F69270;
            module_F69270.field206 = new Timer();
            SkinBlink module_F692706 = module_F69270;
            module_F69270.field140 = new HashMap<class_1664, BooleanSetting>();
            int n3 = n2;
            class_1664[] class_1664Array = class_1664.values();
            int n4 = class_1664Array.length;
            int n5 = n = 3 ^ 3;
            while (n5 < n4) {
                boolean bl;
                String string;
                BooleanSetting booleanSetting;
                BooleanSetting booleanSetting2;
                block5: {
                    block4: {
                        class_16642 = class_1664Array[n];
                        try {
                            BooleanSetting booleanSetting3;
                            if (n3 != 0) break block3;
                            BooleanSetting booleanSetting = booleanSetting3;
                            booleanSetting = booleanSetting3;
                            string = StringUtils.toTitleCase(class_16642.name());
                            if (class_16642.equals(class_1664.field_7559)) break block4;
                        }
                        catch (class_151 class_1512) {
                            throw SkinBlink.a(class_1512);
                        }
                        bl = (4 ^ 5) != 0;
                        break block5;
                    }
                    bl = false;
                }
                booleanSetting2(string, bl);
                BooleanSetting booleanSetting4 = booleanSetting;
                booleanSetting.onChange(object2 -> {
                    long l = a ^ 0x3589D5381DC8L;
                    class_1664 class_16642 = class_16642;
                    class_16642 = object2;
                    object2 = class_16642;
                    try {
                        if (!((Boolean)((Object)class_16642)).booleanValue()) {
                            Globals.mc.field_1690.method_1635((class_1664)object2, (boolean)((class_1664)(3 >> 1)));
                        }
                    }
                    catch (class_151 class_1512) {
                        throw SkinBlink.d("\u00c1", (Object)class_1512, (long)3602806259927783839L, (long)l);
                    }
                });
                Setting[] settingArray = new Setting[3 & 5];
                settingArray[5 >> 3] = booleanSetting4;
                module_F69270.invoke74.addSubSettings(settingArray);
                module_F69270.field140.put(class_16642, booleanSetting4);
                n5 = ++n;
            }
            Setting[] settingArray = new Setting[3];
            settingArray[3 ^ 3] = module_F69270.field473;
            settingArray[3 & 5] = module_F69270.field403;
            settingArray[2] = module_F69270.invoke74;
            module_F69270.registerSettings(settingArray);
        }
    }

    @Override
    public void onDisable() {
        int n;
        long l = a ^ 0x893E05DEA7DL;
        SkinBlink module_F69270 = this;
        class_1664[] class_1664Array = class_1664.values();
        int n2 = class_1664Array.length;
        int n3 = n = 3 ^ 3;
        while (n3 < n2) {
            class_1664 class_16642 = class_1664Array[n];
            Globals.mc.field_1690.method_1635(class_16642, (boolean)((class_1664)(2 ^ 3)));
            n3 = ++n;
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    public void field372(EventUpdate var1_2) {

    }
    static {
        block14: {
            block13: {
                block12: {
                    SkinBlink.a = RusherhackImpl47.a(1765695621605891000L, 347513814030501882L, MethodHandles.lookup().lookupClass()).a(220995946703938L);
                    SkinBlink.g = new Object[68];
                    SkinBlink.i = new String[68];
                    SkinBlink.b();
                    SkinBlink.e = new HashMap<K, V>(13);
                    var5 = SkinBlink.a ^ 124419202913467L;
                    var7_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        v2 = v2;
                        v2[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[5];
                    var12_4 = 0;
                    var11_5 = "\u00aa\u00d5T\u00e2\u000647`\u00f7\u001a\u009d\u0003\u008b\u00f9\u0017tO\u00d0\u00e3\u00e8\u00d9\t\u00c5kl\u00e84\u009f\u00c4\u00cb}\f\u00d1\u0002:\u0098t)\u0018\u00b7$\u00cem\u00dd\u00bb\u00d4\u00fd. \u009de\u009f\u00f2P\u00d8\u008cHcx\u00e5\u0002\u00e1\u00d4\u00017gt\u00aaO\u009e\u00c6^U\u00fe\u0081a\u001c\u00af\u00b9\u00b3\u00cd\u0010\u0001w\u0099\u00d37{\u00ca-\u00d6\u00f5\u0081\u00c0 F\u000br";
                    var13_6 = "\u00aa\u00d5T\u00e2\u000647`\u00f7\u001a\u009d\u0003\u008b\u00f9\u0017tO\u00d0\u00e3\u00e8\u00d9\t\u00c5kl\u00e84\u009f\u00c4\u00cb}\f\u00d1\u0002:\u0098t)\u0018\u00b7$\u00cem\u00dd\u00bb\u00d4\u00fd. \u009de\u009f\u00f2P\u00d8\u008cHcx\u00e5\u0002\u00e1\u00d4\u00017gt\u00aaO\u009e\u00c6^U\u00fe\u0081a\u001c\u00af\u00b9\u00b3\u00cd\u0010\u0001w\u0099\u00d37{\u00ca-\u00d6\u00f5\u0081\u00c0 F\u000br".length();
                    var10_7 = 48;
                    var9_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var9_8;
                        v4 = var11_5.substring(v3, v3 + var10_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = SkinBlink.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            continue;
                        }
                        var11_5 = "\u00e6\u00f2!6\u00f2U\u00a9+1\u00fa\u00e4q+\u0094J\u00c6\u0010tUK\nt6HO\u00c8/\u00b0z\u00d3]}\u00f5";
                        var13_6 = "\u00e6\u00f2!6\u00f2U\u00a9+1\u00fa\u00e4q+\u0094J\u00c6\u0010tUK\nt6HO\u00c8/\u00b0z\u00d3]}\u00f5".length();
                        var10_7 = 16;
                        var9_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var9_8;
                            v4 = var11_5.substring(v6, v6 + var10_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = SkinBlink.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7_1.doFinal(v4.getBytes("ISO-8859-1"));
                switch (v5) {
                    default: {
                        break;                    }
                    case 0:
lbl54:
                    // 1 sources

                    break;                }
            }
            SkinBlink.b = var14_3;
            SkinBlink.c = new String[5];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = -2592382893256993769L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        while (true) { break; }
        SkinBlink.f = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5F05;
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
                throw new RuntimeException("org/rusherhack/client/impl/SkinBlink", exception);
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
            SkinBlink.c[n2] = SkinBlink.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = SkinBlink.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/SkinBlink" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 3;
            case 1 -> 47;
            case 2 -> 55;
            case 3 -> 60;
            case 4 -> 48;
            case 5 -> 45;
            case 6 -> 44;
            case 7 -> 9;
            case 8 -> 38;
            case 9 -> 40;
            case 10 -> 7;
            case 11 -> 25;
            case 12 -> 41;
            case 13 -> 22;
            case 14 -> 34;
            case 15 -> 53;
            case 16 -> 32;
            case 17 -> 28;
            case 18 -> 43;
            case 19 -> 2;
            case 20 -> 37;
            case 21 -> 8;
            case 22 -> 33;
            case 23 -> 16;
            case 24 -> 61;
            case 25 -> 58;
            case 26 -> 63;
            case 27 -> 42;
            case 28 -> 35;
            case 29 -> 14;
            case 30 -> 46;
            case 31 -> 39;
            case 32 -> 13;
            case 33 -> 31;
            case 34 -> 59;
            case 35 -> 17;
            case 36 -> 26;
            case 37 -> 51;
            case 38 -> 0;
            case 39 -> 52;
            case 40 -> 19;
            case 41 -> 49;
            case 42 -> 12;
            case 43 -> 29;
            case 44 -> 62;
            case 45 -> 5;
            case 46 -> 21;
            case 47 -> 18;
            case 48 -> 1;
            case 49 -> 27;
            case 50 -> 10;
            case 51 -> 30;
            case 52 -> 36;
            case 53 -> 20;
            case 54 -> 6;
            case 55 -> 56;
            case 56 -> 23;
            case 57 -> 24;
            case 58 -> 50;
            case 59 -> 11;
            case 60 -> 57;
            case 61 -> 4;
            case 62 -> 54;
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
        SkinBlink.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "fh12w~zr3nmjjqx\u007fjyl4%yq\u007f`t12Vn}n?rb";
        objectArray[1] = "'T$T\u0017_\u000em8N\u0015\u0003\u0014y(M^\u0012\u0013j.\b\u0003\u0014\bl\"H\u0017_/}?R\u0019\u001f\u001b#";
        objectArray[2] = Void.TYPE;
        SkinBlink.i[2] = "java/lang/Void";
        objectArray[3] = "\n-\u0014Ab&\u00167\u0016\u001dx2\u00064]\f|:\u00001\u0007Ay>\u00153]\u031e";
        objectArray[4] = "lj\u0001C\u0014Zrb\u001b\fwNv";
        objectArray[5] = "%JaIi\u000f.Ep\u0006\b\u0001%Nt\\";
        objectArray[6] = ">k4\u0011tG5d%^\u0013E o%\u0015(";
        objectArray[7] = Integer.TYPE;
        SkinBlink.i[7] = "java/lang/Integer";
        objectArray[8] = "k\rl\u0014.\u0013k\r{H\"\u001cqF{V\"\tv7)\fuN";
        objectArray[9] = "?6QS(U49@\u001cUM'>IU";
        objectArray[10] = "\\\u001e\u0015%<\rW\u0011\u0004jP\u000eY\u0013\u0006%|";
        objectArray[11] = Boolean.TYPE;
        SkinBlink.i[11] = "java/lang/Boolean";
        objectArray[12] = "6`r\u0016gM*zpJ}Y:y;[yQ<|a\u0016tH0<s]tL,`p\u0016xW=gy];u6v`Tp{8fp_zJ ";
        objectArray[13] = "PLHGRbLVJ\u001bHv\\U\u0001\nL~ZP[GIzOR\u0001\u0315";
        objectArray[14] = "Z%`\u0006`]F?bZzIV<)K~AP9s\u0006{EE;)\u0569";
        objectArray[15] = "O)\u00156*:S3\u0017j0.C0\\{7=Eu\u0001},;I5\u00156\u0016:M9\u0017j\u000b*T/\u001bv?";
        objectArray[16] = "v$\u0007Q\u001c\u0010j>\u0005\r\u0006\u0004z=N\u001c\u0002\f|8\u0014Q\u000f\u0015px\u0006\u001a\u000f\u0011l$\u0005Q\u0003\n}#\f\u001a@(v2\u0015\u0013\u000b";
        objectArray[17] = "_\u0000qpVAv9mjT\u001dl-}i\u001f\fk>{,B\np8wlVAW)jvX\u0001cw";
        objectArray[18] = "w\u007f9I\u0007\u0018ke;\u0015\u001d\f{fp\u0004\u001a\u001f}#+\u0013\u001c\u0001k#\r\u0013\u0007\u0004vj\u000b\u0013\u001c\u0001k";
        objectArray[19] = "$\f\u001dd\\\u00138\u0016\u001f8F\u0007(\u0015T)A\u0014.P\t/Z\u0012\"\u0010\u001ddl\t$\u0012\u001f+@5.\n\u000e#@\u0001";
        objectArray[20] = "C\"]rC\u0007]*G=\u000b\u0007G _z\u0002\u001c\u0007\u0000D}\u001e\u0007D&Y";
        objectArray[21] = "\nny-|D<Ky-k\u00180Dcfk\u00060Qd\u00179\\g\u0016,";
        objectArray[22] = "\u0014dW?X\u000f\b~UcB\u001b\u0018}\u001erE\b\u001e8S~G\u0017\u001axT?O\u0002\u0018s@eC\u0015\u0015e\u001eRE\u0017\u0016w^uo\u0002\u0018s@eC\u0015\u0015";
        objectArray[23] = "\\E%\t]\u0007@_'UG\u0013P\\lD@\u0000V\u00191B[\u0006ZY%\tj\u001cFZ\u0011B[\u0006ZY%";
        objectArray[24] = "#/\u0011}\u007fV?5\u0013!eB/6X0bQ)s\u00056yW%3\u0011}CV 1%6yW%3\u0011";
        objectArray[25] = "\u001as7Hhm\u0006i5\u0014ry\u0016j~\u0005vq\u0010o$H{h\u001c/%\u0012st\u0006/?\u0004p}\u0016u#HI{\u0007n<\nxy\u0007";
        objectArray[26] = "\fP$^<U\fP3\u00020Z\u0016\u001b3\u001c0O\u0011jaE`";
        objectArray[27] = "_I.i;1_I957>E\u00029+7+Bsivf";
        objectArray[28] = "R\u001eREE-R\u001eE\u0019I\"HUE\u0007I7O$\u0015Z\u001d";
        objectArray[29] = "\u0012.:&j \u000e48zp4\u001e7skt<\u00182)&y%\u0014r\u001adw7\u001c0.";
        objectArray[30] = "B\nC|GH^\u0010A ]\\N\u0013\n1ZOHVQ&\\Q^Vp;XX_";
        objectArray[31] = "\n~\u00114>8\u0001q\u0000{]5\u0014w";
        objectArray[32] = Double.TYPE;
        SkinBlink.i[32] = "java/lang/Double";
        objectArray[33] = "{g-\r\u001aDcb$p\u000f\u0019w_>\u001a=\u0018gx\"\u0016\t\u000e\u001bos\u001f[\u0011t`2\u0001Xu\"z|\u0019\u001cOy4(If";
        objectArray[34] = ")\u001d\u0004$4\u0007iCD2I\u0114\u0013\u001a\u00009\"Y,L\u0000n#";
        objectArray[35] = "(\\\t\u0014'h~\\^\u0015\u001a8~\u001eeDh<p[\u0007\u0010},ob^\rq4*\u0000\n\u0018a+\u0013";
        objectArray[36] = "JY}pL\u007fNAn>r\u007f\u001fXn-5ov\u0000c{LjLZp~\u0014\u0001JY}pL\u007fNAn>r";
        objectArray[37] = "&N\u00063\u001cS!\u0013\u00001g\u000erO\u0012IY\u000fqV\u0010q\u0001\u0001'\u001a\u007f";
        objectArray[38] = "\u007fd\u000f-3Hx9\t/H\u001d#m\u0012;\u001fL\u007f=GWu\u0017;z\rlrJ=x";
        objectArray[39] = "\u001dqZ\u0001\"|\u0005tS|1 \u0001L]\u0018# })F\u0017=t\u001f}S\u0007\"M";
        objectArray[40] = "8\u0016IhxJlIYi\u0002\u00005\u0011Kvgz9\u0019Bu8\u00056\u001c^u\u0002";
        objectArray[41] = "\u001do\u001c\fTTK~\b\bj\u007flK&6ZE\\*SX\fTH.";
        objectArray[42] = "i}>;T\u001e1z;/4\u01b7X 6l\n\fbz%iRg";
        objectArray[43] = "\u00072Rd\u000bA\u00044\u001aiu1*\u001c#1\u001f\tR&\u001a2\u0019A_";
        objectArray[44] = "\u0007\u001bu\u0010+>GE5\u0006V\u01b9=C\u007f\u0005:l\u0002Kp^*";
        objectArray[45] = "[V\u0013\u0010\u0005@\u001b\bS\u0006x\u03c8a\u0003P\\BX\u0019\u0012@XC";
        objectArray[46] = ",&u)hU(>fgVJv?Ep2V}C'im\u0015{y}zhM\u0010";
        objectArray[47] = "\"\u000e^lK5y[\u001e&.-z\u0000A{G!C\u000eAkCG\"\u001dEt\u001f~`\nOw.";
        objectArray[48] = " %\u00103\u007f\u0019wz\u001c3\u0002^'w\u0013x~I0C\u001f\u007f~E,w\t\u0003i\u0014%%\u0016lfU;&r:|\u001b#bHa2Os\u0018";
        objectArray[49] = "/Kq0wy$BisH\"%lp .*.'}ty9}\u0019-2\"$CK|(1z\u007f@u0rE";
        objectArray[50] = "a~5d'(f#3f\\m5~1s'\u00131e#c6/!f1`\\";
        objectArray[51] = "x\nDe\f\fk\u000e\u00043u\u0015w\u0018\u001b2\u0019'!^FdIp'\u0000\u0002/\u000eK ]\u0004-uO`\u0004\u0019dL\rw\u000e\u001aU";
        objectArray[52] = "t%S  z4{\u00136]\u03a1NySj4y7s\n3#";
        objectArray[53] = "\u0004H9K$v\fGb[\u00153\r\u00030[\u0015p\u001eG4]/+P\u0013d'";
        objectArray[54] = "\u0014f\u000b\u0006@{\u0016?[R<lt9Q\u0005@/La_S\f@J`\\\u0013Sx\u0012n\n_<";
        objectArray[55] = "\u0001\tPh01\u0012\r\u0010>I(\u000e\u001b\u000f?%\u001aZYScIt\u001dX\u0006\"s/S\fVX";
        objectArray[56] = "g\u0019NQh#1\u0019\u0019PUd![\"\u0001'w?\u001e@U2g '\u0019H>\u007feEM].`\\\u001cPQ6%>HEA)\u001c";
        objectArray[57] = "\u000exvS\u0004\u001e\u0006w-C5]\u000b#qDmH\u00113\u007fS5\u001d\u001as,T\u000fG\tvt?\n[\n*#\u0006HL\u0000)\u0012";
        objectArray[58] = "\u0019wi&\u001b\u0005B\")l~\tOzo19\u0019&!h<\u001cF\u001fc\u007f6\u001fw\u0019wi&\u001b\u0005B\")l~";
        objectArray[59] = "\u000bq\u001e3\t\u0006\bwV>wR\u001bf\u0006k\f?Yi\u0004lN]\r|\u0014sw\u0000\u0018{\r>NB\u000fq\u000e\u000f";
        objectArray[60] = "8%Ey!k8g\u001bpGi81\u001a|\u0010>gmF\u0010%ifl\u0007l6m&:";
        objectArray[61] = "\u0010\bH\u000fKJ\u0001Y\\\u0010/]\u001bhW\u000eKL7]M\u001f/\u001f\u001b^J\u001d\u0017G\u0015\b\u0006r\u0011F\u0016HYJIH@\u00046";
        objectArray[62] = "\u0005*5A\u000e\u001c\u0006,kLb[ktnF\u001e\u0018S,`\u0010RwU-cP\rO\r#5\u001cb";
        objectArray[63] = "'\rlP\u0012y6\u0011j\u0017yg/`b\u0012Bk\"\fbP\u001cb";
        objectArray[64] = "%l\u0014f\u007f\u00166hT0\u0006\u000f*~K1j=~<\u0010k\u0006W#{Q-=P~}SV9\u0010'`\u001ao{\u0007-c+oxU.x\u001146\u0001~\u0002";
        objectArray[65] = "TY\u000f\u0019\u000eo\u0014\u0007O\u000fs\u0451n\u000bD\u0003\u0019u\u0002\tZX\u0011";
        objectArray[66] = "b:\tND:\"dIX90XgSPI=eaV\u0005FY9f\\O]d?c\t@9";
        Object[] objectArray2 = objectArray;
        objectArray[67] = "@.E\u00009iGsC\u0002B?\u00047U\u001e9RF8W\u0019{0\u0012-G\u0006Bm\u0007*^K{/\u0010 ]z";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = SkinBlink.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                SkinBlink.g[n] = clazz = Class.forName(i[n]);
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
        Field field = SkinBlink.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = SkinBlink.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = SkinBlink.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = SkinBlink.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SkinBlink.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SkinBlink.o(clazz3, string2, clazz2)) != null) {
                    SkinBlink.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SkinBlink.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SkinBlink.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SkinBlink.D(404402715539597L, 0L);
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
        Method method = SkinBlink.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = SkinBlink.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = SkinBlink.C(l, l2);
        Object object = g[n];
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
                clazz3 = SkinBlink.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SkinBlink.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SkinBlink.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        SkinBlink.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SkinBlink.D(404402715539597L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SkinBlink.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SkinBlink.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SkinBlink.D(404402715539597L, 0L);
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
            if (c == 't' || c == '\u00b5' || c == 'l' || c == '\u00aa') {
                field = SkinBlink.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00b5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = SkinBlink.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'e' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = SkinBlink.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/SkinBlink" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(SkinBlink.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SkinBlink.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

