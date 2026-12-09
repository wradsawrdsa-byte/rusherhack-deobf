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
import net.minecraft.class_7438;
import net.minecraft.class_7439;
import net.minecraft.class_7827;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.api.utils.objects.PlayerMessage$Whisper;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Spammer;
import org.rusherhack.client.impl.field243;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoReply
extends ToggleableModule {
    private final BooleanSetting invoke103;
    private final StringSetting field109;
    private final BooleanSetting field232;
    private final StringSetting field291;
    private final Timer field211;
    private final BooleanSetting field44;
    private final StringSetting x;
    private final BooleanSetting field372;
    private final StringSetting field594;
    private final BooleanSetting string136;
    private final NumberSetting<Float> field604;
    private final StringSetting method46;
    private final BooleanSetting field636;
    private final BooleanSetting field208;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void invoke84(EventPacket$Receive var1_1) {

    }
    public AutoReply() {
        super("AutoReply", "Automatically reply to messages", ModuleCategory.CHAT);
        long l = a ^ 0xFECA0B1FA5DL;
        AutoReply module_FC9C2F = this;
        long unused0 = 0x44BFCC50D1E14E18L ^ l;
        long unused1 = 0x2726E50BA5459075L ^ l;
        AutoReply module_FC9C2F2 = this;
        long unused2 = 0x780E3BC0C4A75BF3L ^ l;
        long unused3 = 0x110D919E2854F660L ^ l;
        module_FC9C2F.field372 = new BooleanSetting("}~Up[~yz[f", "Trigger reply for global chat messages", 5 >> 3);
        AutoReply module_FC9C2F3 = this;
        long unused4 = 0x32E85E428C31348FL ^ l;
        long unused5 = 0x7DD103CFCB5721B7L ^ l;
        module_FC9C2F2.field636 = new BooleanSetting("wwTfS}Ta", "Trigger response on mention of the player's name", 3 >> 1);
        AutoReply module_FC9C2F4 = this;
        long unused6 = 0x4DFB3F0C2BB60DCBL ^ l;
        long unused7 = 0x58AD4C2429EB7A8BL ^ l;
        module_FC9C2F.field109 = new StringSetting("FH{]u_`nwBf", "Text that must be in the message to trigger a reply", "");
        AutoReply module_FC9C2F5 = this;
        long unused8 = 0x2A7D6E97803CA17AL ^ l;
        long unused9 = 0x392DA48F6E0BE6EL ^ l;
        long unused10 = 0x87BC6777D03FEABL ^ l;
        module_FC9C2F.method46 = new StringSetting("@_bVk", "The response for global chat messages", "Hello [name]");
        AutoReply module_FC9C2F6 = this;
        long unused11 = 0x14BC76584AE3AFFEL ^ l;
        long unused12 = 0x31AD4B1E9B29B95AL ^ l;
        module_FC9C2F.field232 = new BooleanSetting("Whispers", "Trigger reply for whispers", (2 ^ 3) != 0);
        AutoReply module_FC9C2F7 = this;
        long unused13 = 0x908993074DA832CL ^ l;
        long unused14 = 0x4FBDAD1E44784621L ^ l;
        module_FC9C2F.field44 = new BooleanSetting("Friends", "Reply to friends", 3 >> 1);
        AutoReply module_FC9C2F8 = this;
        long unused15 = 0x5AB581C5EFB57B33L ^ l;
        long unused16 = 0x3C274836A1D41B55L ^ l;
        long unused17 = 0x496404AD1E40F13BL ^ l;
        module_FC9C2F.field291 = new StringSetting("Reply", "The response for friends", "/msg [name] I am AFK right now, please message me later").setNameVisible((2 & 5) != 0);
        AutoReply module_FC9C2F9 = this;
        long unused18 = 0x4659321D55016DBL ^ l;
        long unused19 = 0x31A08BE710BF7FE1L ^ l;
        module_FC9C2F.field208 = new BooleanSetting("Enemies", "Reply to enemies", (2 ^ 3) != 0);
        AutoReply module_FC9C2F10 = this;
        long unused20 = 0x6BE3A89714AFDBDEL ^ l;
        long unused21 = 0x663BFA2EA975BA12L ^ l;
        long unused22 = 0x231C4A71265E694BL ^ l;
        module_FC9C2F.x = new StringSetting("@_bVk", "The response for enemies", "/msg [name] kys").setNameVisible((2 & 5) != 0);
        AutoReply module_FC9C2F11 = this;
        long unused23 = 0x792B7F2FC9D51B36L ^ l;
        long unused24 = 0x1E84BD9DA84B200L ^ l;
        module_FC9C2F.string136 = new BooleanSetting("Randoms", "Reply to randoms", 5 >> 2);
        AutoReply module_FC9C2F12 = this;
        long unused25 = 0x17B7EB88601BF932L ^ l;
        long unused26 = 0x2C7F4DC57E671E5L ^ l;
        long unused27 = 0x7CEDFEF55EBD8962L ^ l;
        module_FC9C2F.field594 = new StringSetting("Reply", "The response for random players", "/msg [name] Who are you? Are you relevant enough to be telling me such things?").setNameVisible(5 >> 3);
        AutoReply module_FC9C2F13 = this;
        long unused28 = 0x5F873837F8F36004L ^ l;
        long unused29 = 0x38403F20902CCBC1L ^ l;
        module_FC9C2F.invoke103 = new BooleanSetting("FocusCheck", "Only trigger while not actively tabbed into the game", (3 & 4) != 0);
        AutoReply module_FC9C2F14 = this;
        long unused30 = 0x2A0F1CB3F3D6A845L ^ l;
        long unused31 = 0x6E3D6B3A44995765L ^ l;
        module_FC9C2F.field604 = new NumberSetting<Float>("n`Su]wHV_~[k", "The time to wait in seconds before being able to reply to another message", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(5.0f)).incremental(0.1);
        AutoReply module_FC9C2F15 = this;
        module_FC9C2F.field211 = new Timer();
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.field636;
        settingArray[5 >> 2] = this.field109;
        settingArray[2] = this.method46;
        AutoReply.d("\u00ed", (Object)module_FC9C2F.field372, (Object)settingArray, (long)1204981942835499149L, (long)l);
        Setting[] settingArray2 = new Setting[3 & 5];
        settingArray2[3 & 4] = this.field291;
        AutoReply.d("\u00ed", (Object)this.field44, (Object)settingArray2, (long)1204981942835499149L, (long)l);
        Setting[] settingArray3 = new Setting[2 ^ 3];
        settingArray3[3 & 4] = this.x;
        AutoReply.d("\u00ed", (Object)this.field208, (Object)settingArray3, (long)1204981942835499149L, (long)l);
        Setting[] settingArray4 = new Setting[2 ^ 3];
        settingArray4[3 >> 2] = this.field594;
        AutoReply.d("\u00ed", (Object)this.string136, (Object)settingArray4, (long)1204981942835499149L, (long)l);
        Setting[] settingArray5 = new Setting[3];
        settingArray5[3 >> 2] = this.field44;
        settingArray5[2 ^ 3] = this.field208;
        settingArray5[2] = this.string136;
        AutoReply.d("\u00ed", (Object)this.field232, (Object)settingArray5, (long)1204981942835499149L, (long)l);
        Setting[] settingArray6 = new Setting[4];
        settingArray6[3 >> 2] = this.field372;
        settingArray6[5 >> 2] = this.field232;
        settingArray6[2] = this.invoke103;
        settingArray6[3] = this.field604;
        AutoReply.d("\u00ed", (Object)this, (Object)settingArray6, (long)1198651672734456142L, (long)l);
    }

    private void field23(String object) {
        Object object2;
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x22D4CF6050E0L;
                String string = Spammer.i();
                AutoReply module_FC9C2F = object3;
                Object object3 = object;
                object = module_FC9C2F;
                try {
                    bl = ((String)object3).isBlank();
                    if (string != null) break block5;
                    if (!bl) break block6;
                }
                catch (class_151 class_1512) {
                    throw AutoReply.a(class_1512);
                }
                return;
            }
            bl = ((String)object3).startsWith("=");
        }
        try {
            if (bl) {
                Globals.mc.field_1724.field_3944.method_45730(((String)object3).substring(4 ^ 5));
                object2 = object;
            }
        }
        catch (class_151 class_1513) {
            throw AutoReply.a(class_1513);
        }
        Globals.mc.field_1724.field_3944.method_45729((String)object3);
        object2 = object;
        ((AutoReply)object2).field211.reset();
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1DD7;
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
                throw new RuntimeException("org/rusherhack/client/impl/AutoReply", exception);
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
            AutoReply.c[n2] = AutoReply.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoReply.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/AutoReply" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 38;
            case 1 -> 22;
            case 2 -> 46;
            case 3 -> 29;
            case 4 -> 14;
            case 5 -> 54;
            case 6 -> 16;
            case 7 -> 5;
            case 8 -> 27;
            case 9 -> 3;
            case 10 -> 0;
            case 11 -> 13;
            case 12 -> 39;
            case 13 -> 31;
            case 14 -> 44;
            case 15 -> 51;
            case 16 -> 17;
            case 17 -> 48;
            case 18 -> 12;
            case 19 -> 47;
            case 20 -> 8;
            case 21 -> 41;
            case 22 -> 4;
            case 23 -> 61;
            case 24 -> 55;
            case 25 -> 10;
            case 26 -> 56;
            case 27 -> 59;
            case 28 -> 33;
            case 29 -> 2;
            case 30 -> 25;
            case 31 -> 32;
            case 32 -> 15;
            case 33 -> 28;
            case 34 -> 53;
            case 35 -> 63;
            case 36 -> 1;
            case 37 -> 57;
            case 38 -> 60;
            case 39 -> 24;
            case 40 -> 34;
            case 41 -> 30;
            case 42 -> 19;
            case 43 -> 49;
            case 44 -> 18;
            case 45 -> 20;
            case 46 -> 7;
            case 47 -> 26;
            case 48 -> 35;
            case 49 -> 43;
            case 50 -> 40;
            case 51 -> 23;
            case 52 -> 6;
            case 53 -> 9;
            case 54 -> 58;
            case 55 -> 21;
            case 56 -> 62;
            case 57 -> 36;
            case 58 -> 50;
            case 59 -> 52;
            case 60 -> 45;
            case 61 -> 42;
            case 62 -> 11;
            default -> 37;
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
        AutoReply.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "\u001b&<AN\u0018\u001b&+\u001dB\u0017\u0001m+\u0003B\u0002\u0006\u001c{^\u0013";
        objectArray[1] = "\u000e\u0016Dh\f[\u000e\u0016S4\u0000T\u0014]S*\u0000A\u0013,\u0007rW";
        objectArray[2] = "(b\u007fC#d4x}\u001f9p${6\u000e=x\"~lC8|7|6\u0244";
        objectArray[3] = "@es$\r Kjbkp8Xmk\"";
        objectArray[4] = "\u0001\u001c\r\u0010\u0018 \u001d\u0006\u000fL\u00024\r\u0005D]\u0006<\u000b\u0000\u001e\u0010\u00038\u001e\u0002Dx";
        objectArray[5] = "q]o\u0019VMmGmELY}D&TKJ{\u0001}CMTm\u0001\\^I]l";
        objectArray[6] = "1~\u0019\u0002e*1~\u000e^i%+5\u000e@i0,D[\u001f<";
        objectArray[7] = Void.TYPE;
        AutoReply.g[7] = "java/lang/Void";
        objectArray[8] = "$\u0014?j[\u0019$\u0014(6W\u0016>_((W\u00039.zq\u0007";
        objectArray[9] = Boolean.TYPE;
        AutoReply.g[9] = "java/lang/Boolean";
        objectArray[10] = "OR9@ahSH;\u001c{|CKp\r|oE\u000e=\u0001~pAN:@veCE.\u001azrNSp-|pMA0\nVeCE.\u001azrN";
        objectArray[11] = "\u0001]%dA-\u001dG'8[9\rDl)_1\u000bA6dR(\u0007\u0001\u0005&\\:\u000fC1";
        objectArray[12] = Integer.TYPE;
        AutoReply.g[12] = "java/lang/Integer";
        objectArray[13] = "\u0011`\u0000$KL\rz\u0002xQX\u001dyIiVK\u001b<\u0014oMM\u0017|\u0000${V\u0011~\u0002kWj\u001bf\u0013cW^";
        objectArray[14] = "K\u000e\u0012G5MW\u0014\u0010\u001b/YG\u0017[\n+QA\u0012\u0001G&HMR\u0000\u001d.TWR\u001a\u000b-]G\b\u0006G\u0017TE\u0005\u0010\u001b\n]W\u000f\u0014\u000e\"";
        objectArray[15] = ".F\u001d!\"..F\n}.!4\r\nc.43|^;|~";
        objectArray[16] = "f\\\"\u0006LFf\\5Z@I|\u00175D@\\{fd\u001d\u0017\u001e";
        objectArray[17] = "HAHd\u0010\u0010T[J8\n\u0004DX\u0001)\r\u0017B\u001d\\/\u0016\u0011N]Hd1\u0000SGF$\u0005";
        objectArray[18] = "c\u001a'jW\u000fh\u00156%6\u0001c\u001e2\u007f";
        objectArray[19] = "\u0014aM41E\b{Oh+Q\u0018x\u0004y,B\u001e=Y\u007f7D\u0012}M4\rE\u0016qOh\u0010U\u000fgCt$";
        objectArray[20] = "e:d\t\u0000Jy fU\u001a^i#-D\u001dMofpB\u0006Kc&d\t!Kx!m@!Z~<jI\u0015";
        objectArray[21] = "\u000f\u0012\\;#H\u0013\b^g9\\\u0003\u000b\u0015v=T\u0005\u000eO;0M\tNHl\"I\u0005\r\u0015\\\u0003X\f\u0001O|>S-\u0001Ut6X\u0012";
        objectArray[22] = "N2^TdAR(\\\b~UB+\u0017\u0019z]D.MTwDHn\\\fsZU3\u0017\u0014s@V/K\u00118qW%W\u000eFUB+\\\u000e";
        objectArray[23] = "V:]q-SV:J-!\\LqJ3!IK\u0000\u001bjy\f";
        objectArray[24] = Double.TYPE;
        AutoReply.g[24] = "java/lang/Double";
        objectArray[25] = "lz!0W lz6l[/v16r[:q@b&\b~";
        objectArray[26] = ",\u001dKub\"'\u0012Z:\u000e!)\u0010Xu\"";
        objectArray[27] = "rn<-\u0010Fya-b}By}\u0019)O_}a))";
        objectArray[28] = "S;T{k*O!V'q>_\"\u001d6u6Y'G{x/UgF!p3Ogp=x+i=Z9j";
        objectArray[29] = "Tn}Q\u0002\u001cTnj\r\u000e\u0013N%j\u0013\u000e\u0006IT>K\\M";
        objectArray[30] = "2\u001eRr7p.\u0004P.-d>\u0007\u001b?)l8\u0002Ar$u4Bg)6m8\u001e}=&n\u001c<|";
        objectArray[31] = "\b%?>{m\u0014?=bay\u0004<vsfj\u0002y6\u007f}q\u0001>;q}q\b9vdph\u0002y\u0016\u007f}q\u0001>;q}q\b9";
        objectArray[32] = "h\td@\u0018qc\u0006u\u000fpqm\tf";
        objectArray[33] = Float.TYPE;
        AutoReply.g[33] = "java/lang/Float";
        objectArray[34] = "L\u001e\u0014\bWnP\u0004\u0016TMz@\u0007]EIrF\u0002\u0007\bDkJB\u0015CDoV\u001e\u0016\bHtG\u0019\u001fC\u000bVL\b\u0006J@XB\u0018\u0016AJiZ";
        objectArray[35] = "u!8aH \\\u0018${J|F\f4x\u0001mA\u001f2=\\kZ\u0019>}H }\b#gF`IV";
        objectArray[36] = "\u001fOXw\u001a#\u0003UZ+\u00007\u0013V\u0011:\u0004?\u0015SKw\t&\u0019\u0013Y<\t\"\u0005OZw\u00059\u0014HS<F\u001b\u001fYJ5\r";
        objectArray[37] = "E\u007f8~iJlF$dk\u0016vR4g \u0007qA2\"}\u0001jG>biJMV#xg\ny\b";
        objectArray[38] = "FT\u007fK\u0017s^\u001a&QpfB\u0018G]\u0016eB\u001e\u001c\n\n7M\u000bbT\u001c3Wd";
        objectArray[39] = "\t\u0012pr3d\u0004\u001dt}Pu\u000e\u0017F0:G\u000f\u0007a,6s\u0019{e15uSC 0j bF$t-q\u0010A%u(\u001c";
        objectArray[40] = "$\u0001\u0002A:a/\u001bT9!r3\u0006\u000fU\u0013&rXY9z/>\u000b\u0007A=~=\u0005h";
        objectArray[41] = ")i\"kV7$f&d5 /|\u0011=Q2/\u0000$(G!y16-UvB";
        objectArray[42] = "S+\u0007\u0004&*\fzZ\u0011W\u0520h}\u0000T8n\u0003u\u0019\\'";
        objectArray[43] = "\u00021\b-\u001f\u001c]`U8n\u01da90\u000f-\tBYp\u001f=\u000e";
        objectArray[44] = "dk!K\"\u007f;:|^S\u0103_=8M..d6x\u001db";
        objectArray[45] = "p$u.ii/u(;\u0018\u01b3K/\u007f*si5aq.b";
        objectArray[46] = "AuG\u0017m\u0015\u001e$\u001a\u0002\u001c\u0512z#^\u0011aDA(\u001eA-";
        objectArray[47] = "GZ\u001a\u0016SLXV@\u0007/_DF$\u0002DSDF|\u0004DMR[AVIZX:";
        objectArray[48] = "_2Fc5R\u001f\"VdVJ\r)Ti:2\u0004;_imN\u000ek\u0017aV\fT#Bk.K\u0005 L\u0004";
        objectArray[49] = "{g\u000f\u0006Uyyz\u000b\u0003/s}f\u0002\u0012F\u007fDh\u0002\u0002B\u0019$1\u0017\u0012@ac`\u0014\u001c/";
        objectArray[50] = "ic</A04%$(?7wc,1q+q|$5C-mvMsEriv3-Svs\u0019w3\u0001.dg)%\u00054\u000b";
        objectArray[51] = "\u0011\u0017.Q)T\tYwKNA\u0015[\bG5U\u0011H *tTFE\"T*BB_M";
        objectArray[52] = ",C:\u0019|hrU>\u0003\u0013mkS\u007f\u0007iwpV\u0004Kcg/\u0007z\u0011m+{9>\u0001-tyG`\u0017)n\u0016";
        objectArray[53] = "is~\u0010{M{,8M\u0001Xmp8 8\n2.@\u001d1\u0003d\u007f=\ro\u000fa\u0015";
        objectArray[54] = "e{\n2\u001d^=oX3wdCW;I\u0011Jne\r8I^<d";
        objectArray[55] = "/~0Z(\u001dp/mOY\u00ec\u0014~-\r;Oj ;\t! )}nN4R.|oKY";
        objectArray[56] = "YgI\u0014c\u001f[zM\u0011\u0019\u0001Qe]\u0000^\u00118?\u0010\u001ct\u0010@xA\u001fz\u007fYgI\u0014c\u001f[zM\u0011\u0019";
        objectArray[57] = "=|J\u0006\u0013>8g\u001dSy'\u0004 Y\t\u001b)z~O\r\u0001F";
        objectArray[58] = "\u0013NI\u0015t7MXM\u000f\u001b5Np\u0010\bv3b]\f\u001a\u001bsS\n\u0015\u0018e-E\u000e\u000fw";
        objectArray[59] = ";:;\u0019|\u0000dkf\f\r\u00dd\u000011\u001df\u0000~\u007f?\u0019w";
        objectArray[60] = "\u0005Xr,d\u0012\rAz3\u001d\u0018\u000fS1.x\u0014\u000fD\"'\u001d\u0019\u0000H&xa\u0013P\u0000.Cq\u0019PW2(y\u0000XHK";
        objectArray[61] = "x\u001b\u0003;s<?\u0007S`\u001d\")\u0006Zeq\u0010xG\u00059%G~\u0000\u0004`r9 \u0016\u0000z\u001dz}CGoo}|BB\u0002";
        objectArray[62] = "Vq\u001eUa\u0017\bg\u001aO\u000e\u0012\u0010bZKu6\rw@74\u0013RiOIj\u0005Vs \t>\u0018\u0001dXNo\u001b\u000f\u000b";
        objectArray[63] = "edCI} 9i\u0006\u0006\u0010'd3\u0010\bN d)\u0014tv)?+\u0001Et%\u007f&y";
        objectArray[64] = "G\\N%\f\u0002\u0019JJ?c\u001d\u0006l\u0014.\u0005\u001f}\u0018@6\u000e\u0013\u0005_\u00115\u0000|";
        objectArray[65] = "\u0010[r\u0004\u0015\u0014\u0000\u0005~\u0001\u007f\u0006\u0017\u0017\u0019\u0016\u0005\b\u001c\u0004BP\u0005W\u0018\u0004<\u000e\u0013S\u0002k";
        objectArray[66] = "DJ\u001fJh~\u001b\u001bB_\u0019\u04db\u007fA\u0015Nr~\u0001\u000f\u001bJc";
        objectArray[67] = "#\u001d]\u001d\u0015\u0019|L\u0000\bd\u039e\u0018\u0016W\u0019\u000f\u0019fXY\u001d\u001e";
        objectArray[68] = "V\u0013)\u0013te\u0005\t#\bIbX\u0012a;v7\u0004ws\\ygU\nc\u0002ub?";
        objectArray[69] = "\u0013,FR7M\u00186\u0010*'R\u0015/@}p\fBw,\u0013u\u0002\n*@O*^D";
        objectArray[70] = "C'q\u001at3\u001fx-T\u0015:\u0017g \u000fy\bG'\u007fW\u00155J+.\u0002h%\u0014'+h";
        objectArray[71] = "[4PJlo\u0005\"TP\u0003|\u00183\u0007LxP\u000e(\tRnZ\b5\u0003(9k_,\u0001Vg}[6n\u00163`\f!\u0016Qbc\u0002N";
        objectArray[72] = "lR\r9B,:\f\u00018x=y W0\u001d-\u0002WKc\u001a3|\t]g\u0000\\<]@0\u0017${\fC>x";
        objectArray[73] = "N3,u&\u0005\\3$sBSI2lX{\u0000\u001fh\u0014er\b@=iu,\u0004EW";
        objectArray[74] = "~\u001c\u000erU\u0004!MSg$\u0227E\u0017\u0004vO\u0004;Y\nr^";
        objectArray[75] = "\u0016N\t\u00010!I\u001fT\u0014A\u04e7-E\u0003\u0005*!S\u000b\r\u0001;";
        objectArray[76] = "sJb\u001c\u001a<-\\f\u0006u8$H8\u0017\u001e/IRc\u001dI!2W:\u001d\bB+\u000f?B\u00169.V?\u0003ux3\u000e>\u0011\u000b&%\n$~";
        objectArray[77] = "\u0013\u00117\u001d>\n\u0016\u0014r\u001f\u000f\u0001\u0006\u001a-\u0004s\u0016\u0011.!\u0003s\u001a\r\u001a7\u007fw\u0007\u000e\u001c}G2\u0006QILB6B\u0016\u0018>E7C\u0013u";
        objectArray[78] = "vySd*E)(\u000eq[\u05f1MrY`0E3<Wd!";
        objectArray[79] = "lUXy7n,EH~Tt:N\\bT3n\fLs&4o\rI\u001e";
        objectArray[80] = "\fgd\u000e;>\u0014)=\u0014\\<\f-|\u0018\\~\u001fie\u001a\" \tm\u007fubt\u0014:h\r%%\u00174\u0007\u001cl'\u001e0}\u0004\"~\u0004W";
        objectArray[81] = "mR\u0001B\u0012\u001e2\u0003\\WcSV\u0004\u0018D\u001eOm\u000fX\u0014R";
        objectArray[82] = "\u00027k\u0011\u001f?^:.^r(\u000ec,A58ga1\u0013\r.Vc=S\u0000V\u00027k\u0011\u001f?^:.^r";
        objectArray[83] = "peW0o6/4\n%\u001e\u044bK3N6cgp8\u000ef/";
        objectArray[84] = "!\\\u0010\nfs4\u0013E\u001d\u0005m(\u001e \u001aak9\u0003\u001d\u0011@k#\u000b\u0015\u001a\u007f\u0002+]F\u0013?r}\u0003J\u0012\u0005";
        objectArray[85] = "~m\r\u0013>\u0018u-]_RX\u007fo$\u00077NLr\u0019\u000f8G\u007f\u0013\\^#N}k\u001b\u000f @\u0012\u007f\u001c\u0001/O)t\\Qc#";
        objectArray[86] = "*oWrW\u0004ms\u0007)9\u001a{r\u000e,U(*3Qq\b\u007f,tP)V\u0001rbT39B/7\u0013&KE.6\u0016K";
        objectArray[87] = "IO}v\u0003z\u0015\u0010!8bx\u0011\u001e(h5-AOp\u0004^wIJ\"\u007f\u0019k\u0019\u0011";
        objectArray[88] = "YB3,\u0011Q\u0006\u0013n9`\u0217b\u0014**\u001d\u0000Y\u001fjzQ";
        objectArray[89] = "\u0017Q\t8\\|H\u0000T--(,V\u0017/D\u007f\u001c\u0019\b7LA\u0011\u0012\u00108\u0013q^\r\b0-";
        objectArray[90] = "^8*fzu\u0000..|\u0015`\u0003$hmtm\u001fBv;v7\u00079sbvvd|$uxd\u001c;uvv\u000b";
        objectArray[91] = "ZY^\u0011;\u001a]OP\u0011UK>\u0005D\u00147\b@[R\u0010-g\u0004E\u0000H:\u0019ZS\u0004RU";
        objectArray[92] = "a\u000ba*\u001c,4\u001e:!v|_@#t\u0014?!\u001e5p\u000ePe\u0000g(\u0019.;\u0016c2v";
        objectArray[93] = "\u00168+\u0012\u001a^Mc'E#\u0005M\u0002,\u001cI\u0018X|'\u0006\u001f";
        Object[] objectArray2 = objectArray;
        objectArray[94] = "$\u0015\u00164.IrK\u001a5\u0014X1dP1y_&*\u0010**[%TN<.AJ\u0014\u001a!yV2SK\"w9";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AutoReply.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                AutoReply.f[n] = clazz = Class.forName(g[n]);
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
        Field field = AutoReply.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AutoReply.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = AutoReply.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoReply.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoReply.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoReply.o(clazz3, string2, clazz2)) != null) {
                    AutoReply.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoReply.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoReply.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoReply.D(1303307262578053L, 0L);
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
        Method method = AutoReply.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AutoReply.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = AutoReply.C(l, l2);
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
                clazz3 = AutoReply.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoReply.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoReply.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoReply.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoReply.D(1303307262578053L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoReply.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoReply.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoReply.D(1303307262578053L, 0L);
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
            if (c == 'e' || c == 'w' || c == '\u00e2' || c == 'Y') {
                field = AutoReply.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'e' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'w' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AutoReply.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AutoReply.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AutoReply" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AutoReply.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoReply.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

