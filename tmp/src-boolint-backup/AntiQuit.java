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
import net.minecraft.class_410;
import net.minecraft.class_433;
import net.minecraft.class_437;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.gui.IMixinPauseScreen;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.Rusherhack$132;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AntiQuit
extends ToggleableModule {
    private boolean field61;
    private final BooleanSetting field552;
    private final BooleanSetting field285;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    public AntiQuit() {
        super("AntiQuit", "Prevents accidental disconnects and game closes", ModuleCategory.MISC);
        long l = a ^ 0x4D39D287B55CL;
        long unused0 = 0x2CD4E868ACA3D392L ^ l;
        long unused1 = 0x4118C8DF4263D5CEL ^ l;
        AntiQuit module_90E2E9 = this;
        long unused2 = 0xFE6F13222881C33L ^ l;
        this.field552 = new BooleanSetting("Disconnect", 3 >> 1);
        AntiQuit module_90E2E92 = this;
        long unused3 = 0x43DD8C00051338AFL ^ l;
        this.field285 = new BooleanSetting("GameClose", (2 ^ 3) != 0);
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = this.field552;
        settingArray[3 & 5] = this.field285;
        this.registerSettings(settingArray);
    }

    private /* synthetic */ void lambda$onQuitRequest$1(class_437 class_4372, boolean bl) {
        block4: {
            block5: {
                long l = a ^ 0xD06FFF7DDCFL;
                int n = RusherhackImpl33.field192();
                boolean bl2 = bl;
                AntiQuit module_90E2E9 = this;
                try {
                    try {
                        if (n != 0) break block4;
                        if (!bl2) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw AntiQuit.a(class_1512);
                    }
                    AntiQuit module_90E2E92 = module_90E2E9;
                    module_90E2E92.field61 = (3 & 5) != 0;
                    Globals.mc.close();
                    module_90E2E92.field61 = (3 ^ 3) != 0;
                    return;
                }
                catch (class_151 class_1513) {
                    throw AntiQuit.a(class_1513);
                }
            }
            Globals.mc.method_1507(class_4372);
        }
    }

    private /* synthetic */ void lambda$onQuitRequest$0(class_433 object, boolean bl) {
        block5: {
            block6: {
                long l = a ^ 0x18FC1E745E46L;
                int n = RusherhackImpl33.field192();
                AntiQuit module_90E2E9 = object2;
                Object object2 = object;
                object = module_90E2E9;
                try {
                    try {
                        if (n != 0) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw AntiQuit.a(class_1512);
                    }
                    ((AntiQuit)object).field61 = 5 >> 2;
                    ((IMixinPauseScreen)object2).disconnect();
                    ((AntiQuit)object).field61 = 3 ^ 3;
                    return;
                }
                catch (class_151 class_1513) {
                    throw AntiQuit.a(class_1513);
                }
            }
            Globals.mc.method_1507((class_437)object2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(stage=Stage.PRE)
    private void string100(EventQuit eventQuit) {
        Object object;
        int n;
        AntiQuit module_90E2E9;
        long l;
        block15: {
            l = a ^ 0xE05C8E7761AL;
            int n2 = RusherhackImpl33.field535();
            module_90E2E9 = object;
            try {
                n = (module_90E2E9.field61) ? 1 : 0;
                if (n2 == 0) break block15;
                if (n != 0) {
                    return;
                }
            }
            catch (class_151 class_1512) {
                throw AntiQuit.a(class_1512);
            }
            n = Rusherhack$132.v[eventQuit.getReason().ordinal()];
        }
        switch (n) {
            case 1: {
                try {
                    try {
                        if (!((Boolean)module_90E2E9.field552.getValue()).booleanValue()) {
                            return;
                        }
                    }
                    catch (class_151 class_1513) {
                        throw AntiQuit.a(class_1513);
                    }
                }
                catch (class_151 class_1514) {
                    throw AntiQuit.a(class_1514);
                }
            }
            eventQuit.setCancelled((5 >> 2) != 0);
            object = (class_433)Globals.mc.field_1755;
            long unused0 = 0x431BC564D4689043L ^ l;
            long unused1 = 0x2C5FFEDE6C64DD53L ^ l;
            Globals.mc.method_1507(new class_410(arg_0 -> module_90E2E9.lambda$onQuitRequest$0((class_433)object, arg_0), class_2561.method_43470("[rusherhack] AntiQuit"), (class_2561)class_2561.method_43470("Are you sure you want to disconnect?")));
            return;
            case 2: {
                try {
                    if (!((Boolean)module_90E2E9.field285.getValue()).booleanValue()) {
                        return;
                    }
                    break;
                }
                catch (class_151 class_1515) {
                    throw AntiQuit.a(class_1515);
                }
            }
            default: {
                return;
            }
        }
        eventQuit.setCancelled((3 & 5) != 0);
        object = Globals.mc.field_1755;
        long unused2 = 0x6A575429205169A3L ^ l;
        long unused3 = 0x798333368DC3CA98L ^ l;
        Globals.mc.method_1507(new class_410(arg_0 -> module_90E2E9.lambda$onQuitRequest$1((class_437)object, arg_0), class_2561.method_43470("[rusherhack] AntiQuit"), (class_2561)class_2561.method_43470("Are you sure you want to quit the game?")));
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5C84;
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
                throw new RuntimeException("org/rusherhack/client/impl/AntiQuit", exception);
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
            AntiQuit.c[n2] = AntiQuit.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AntiQuit.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AntiQuit" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 58;
            case 1 -> 55;
            case 2 -> 14;
            case 3 -> 20;
            case 4 -> 30;
            case 5 -> 23;
            case 6 -> 28;
            case 7 -> 42;
            case 8 -> 7;
            case 9 -> 46;
            case 10 -> 47;
            case 11 -> 62;
            case 12 -> 11;
            case 13 -> 29;
            case 14 -> 31;
            case 15 -> 63;
            case 16 -> 49;
            case 17 -> 57;
            case 18 -> 1;
            case 19 -> 53;
            case 20 -> 17;
            case 21 -> 60;
            case 22 -> 48;
            case 23 -> 5;
            case 24 -> 41;
            case 25 -> 4;
            case 26 -> 2;
            case 27 -> 13;
            case 28 -> 35;
            case 29 -> 34;
            case 30 -> 32;
            case 31 -> 25;
            case 32 -> 24;
            case 33 -> 52;
            case 34 -> 59;
            case 35 -> 45;
            case 36 -> 6;
            case 37 -> 27;
            case 38 -> 15;
            case 39 -> 8;
            case 40 -> 51;
            case 41 -> 16;
            case 42 -> 12;
            case 43 -> 21;
            case 44 -> 19;
            case 45 -> 39;
            case 46 -> 40;
            case 47 -> 43;
            case 48 -> 18;
            case 49 -> 3;
            case 50 -> 50;
            case 51 -> 36;
            case 52 -> 26;
            case 53 -> 33;
            case 54 -> 61;
            case 55 -> 38;
            case 56 -> 44;
            case 57 -> 22;
            case 58 -> 37;
            case 59 -> 0;
            case 60 -> 54;
            case 61 -> 56;
            case 62 -> 10;
            default -> 9;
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
        AntiQuit.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "\u0003yT6\u001eQ\u001fcVj\u0004E\u000f`\u001d{\u0003V\t%Rv\u0005I\r\u007fZw\u0002\n-eZu\rP\u0005d]";
        objectArray[1] = "zr\b\u0019]Cq}\u0019V [bz\u0010\u001f";
        objectArray[2] = "\u000b/4nGI\u0017562]]\u00076}#YU\u00013'nTL\rs!%[X\u0001/}\u0012PR\u00008!\u0003ZR\u00108+4";
        objectArray[3] = "yQWf**r^F)F)|\\Dfj";
        objectArray[4] = Boolean.TYPE;
        AntiQuit.g[4] = "java/lang/Boolean";
        objectArray[5] = "8)?\u0014b\u000e$3=Hx\u001a40vY|\u001225,\u0014q\u000b>u>_q\u000f\")=\u0014}\u00143.4_>68?-Vu86/=]\u007f\t.";
        objectArray[6] = "5RD\"_k)HF~E\u007f9K\roAw?NW\"Ln3\u000eEiLj/RF\"@q>UOi\u0003S5DV`H";
        objectArray[7] = "\u0002q`u\u00122+H|o\u0010n1\\ll[\u007f6Oj)\u0006y-Ifi\u00122\nX{s\u001cr>\u0006";
        objectArray[8] = Void.TYPE;
        AntiQuit.g[8] = "java/lang/Void";
        objectArray[9] = "ndNDhlr~L\u0018rxb}\u0007\tvpdx]Dstqz\u0007\u0012";
        objectArray[10] = "\"\u001d5l1\u0001>\u000770+\u0015.\u0004|!,\u0006(A!'7\u0000$\u00015l\u0001\u001b\"\u00037#-'(\u001b&+-\u0013";
        objectArray[11] = "K\u0015Pl)\u0019W\u000fR03\rG\f\u0019!7\u0005A\tCl:\u001cMIR4>\u0002P\u0014\u0019!7\u0005A\tCl\u001e\u001aA\tC\u0013.\u0005P";
        objectArray[12] = ",TAK6]0NC\u0017,I M\b\u0006(A&HRK%X*\bC\u0013!F7U\b\u0006(A&HRK\u0001^&HR41A7\u0002t\u0000%[,H";
        objectArray[13] = "5\u007fEQ!\u00005\u007fR\r-\u000f/4R\u0013-\u001a(E\u0000J}";
        objectArray[14] = "a\u0017F\u007ff\u0005}\rD#|\u0011m\u000e\u000f2x\u0019k\u000bU\u007f}\u001d~\t\u000f\u032d";
        objectArray[15] = Integer.TYPE;
        AntiQuit.g[15] = "java/lang/Integer";
        objectArray[16] = "\u007fJ\u0004P!\fcP\u0006\f;\u0018sSM\u001d?\u0010uV\u0017P:\u0014`TM\u0127";
        objectArray[17] = "\u0002v";
        objectArray[18] = "\u0017\u0011XZW\u000e\u000b\u000bZ\u0006M\u001a\u001b\b\u0011\u0017J\t\u001dML\u0011Q\u000f\u0011\rXZv\u001e\f\u0017V\u001aB";
        objectArray[19] = "\u0015\u000fZK~\t\u001e\u0000K\u0004\u001f\u0007\u0015\u000bO^";
        objectArray[20] = "\u0012x\r\u0003a\t\u0012x\u001a_m\u0006\b3\u001aAm\u0013\u000fBK\u0018:Q";
        objectArray[21] = "jB\f5AGjB\u001biMHp\t\u001bwM]wxM)\u0019\u001e";
        objectArray[22] = "\u0014<aJ\u001d3\u0014<v\u0016\u0011<\u000ewv\b\u0011)\t\u0006&U@";
        objectArray[23] = "{\u00018\u001cH\t{\u0001/@D\u0006aJ/^D\u0013f;x\u0001\u0012";
        objectArray[24] = "bYX:b5~CZfx!n@\u0011w\u007f2h\u0005Zbu.y\u0005Km`%#nIq~4NJQwu,aJ]xu";
        objectArray[25] = "\u0007x \u0018Iz\u001bb\"DSn\u000baiUWf\rd3\u0018Z\u007f\u0001$\u0000ZTm\tf4";
        objectArray[26] = "Z&\u0007\u0000\nkF<\u0005\\\u0010\u007fV?NM\u0014wP:\u0014\u0000\u0019n\\z\u0001M\u001b{F'\u000f\\\u000b0R!\t\u00001S\\,\t@(\u007f@'\u0005}\u001blP1\u000e";
        objectArray[27] = "p\u0010]\u0015\u001dF/CIUe\u0015-Vz\t\f\u0001'L T\u000b\u0014$A@\u000e\u001a\u0013-*";
        objectArray[28] = "p{\u001f?\u0011jj5\u0000_@\f/>Rb\b`qiU4l5,8S;\u0000k{?\u0005_";
        objectArray[29] = "\u001b~\\0s\u0019N{\u001d:\n@%7A<rOWmO7{)\u0014gG#l[NiL*\n";
        objectArray[30] = "y/_\";Q?3S!B\u001f@x\bf\u007fW,&_a)3y{\u000eg&_',\t1B";
        objectArray[31] = "Hm:;\u0019.\u0017o8r \u04deyz22\u001fo\u0013|$;Q\u0013";
        objectArray[32] = "'\nH~|\u001a,HIl\u0012\bM]@klN?Z\b~*";
        objectArray[33] = "+ya>b7'p:(\t9+a6?o3'q!X7j.\u007f:*4opw]";
        objectArray[34] = "'Gk+@f7\u001bw,<1!\\O!X#! }(U:6N/,\u00058L";
        objectArray[35] = "E\u001eA|]u\u001b__yde\u0016DGk#u\u007f\u001bUkXa@[\u0007`\u0018\u001bE\u001eA|]u\u001b__yd";
        objectArray[36] = "f;rH-7&{i\u0004A\u001d\u001bXIy}`*2n\u0016= 1~";
        objectArray[37] = "p\u000e<;\u0011S*\u001f;2zT:\f39\u0013W@\t\"fEO*\u000f4o\u000b3";
        objectArray[38] = "K6\u0002d+<\u00144\u0000-\u0012\u01d1z!\nm-}\u0010'\u001cdc\u0001";
        objectArray[39] = "7hGmc\u001b>=Ge\u0007\u00127}Upk f:\t(?wc;\t*c\u001b=l\u000e|\u0007\u001a?=Q'h\u000ekb\n\u0017";
        objectArray[40] = "~p9\u001fZ\u0002 1'\u001ac\u0006#)&\b\n\n\u001a'&\u0018\u000el\u007f!/Y\u0019S?s$\u0019c";
        objectArray[41] = ">6E3|9<\u007fO8G-4aL8GxobR25{j<ZU";
        objectArray[42] = "}\u0012AU\f\u0018}_\u0012\u00101Y,B\u001a\u0016MN;v\u0016\u0011MB'B\u0000m\f\u001c|F@]ZL|N{S\u000eG$J\tP\u000b\u0019,-";
        objectArray[43] = "auQ8\u0003/4p\u00102z\u04cb_2\u00114\bo5w\\l\u0007";
        objectArray[44] = "\rgC,K/\u000f.I'p5\u000e+Q-\u001c\u0007Zj\tup>\u0012iLu\u001b?\r,PJNo\u00072V8MjY:1";
        objectArray[45] = "&;F,\u001a\u001f-f\\.%_$!l>CO$9C:I$r2Jk_\u001b2`A+%\u001av9B0W\u0019sgJW";
        objectArray[46] = ">I\u0002*\u000ey<\u0000\b!5h1\u0014\u0014 b?oDML[wn\u0004O'Zh+\u0018";
        objectArray[47] = "-c5tz)xft~\u0003\u0278\u0013$uxqiya8 ~";
        objectArray[48] = "uud\n\u001di+s/\r~w~\u0011:C\ft.n8\n\u0006\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[49] = "N&Ff\u000f5\u001b#\u0007lv\u00f3peU`J\u007fO%\u0007k\n";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AntiQuit.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                AntiQuit.f[n] = clazz = Class.forName(g[n]);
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
        Field field = AntiQuit.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AntiQuit.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AntiQuit.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = AntiQuit.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AntiQuit.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AntiQuit.o(clazz3, string2, clazz2)) != null) {
                    AntiQuit.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AntiQuit.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AntiQuit.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AntiQuit.D(1369069317274379L, 0L);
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
        Method method = AntiQuit.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AntiQuit.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AntiQuit.C(l, l2);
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
                clazz3 = AntiQuit.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AntiQuit.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AntiQuit.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AntiQuit.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AntiQuit.D(1369069317274379L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AntiQuit.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AntiQuit.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AntiQuit.D(1369069317274379L, 0L);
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
            if (c == 'v' || c == '\u00dd' || c == 'H' || c == 'W') {
                field = AntiQuit.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'v' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AntiQuit.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'x' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'A' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AntiQuit.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AntiQuit" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AntiQuit.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AntiQuit.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

