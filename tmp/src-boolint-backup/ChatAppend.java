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
import java.util.Objects;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Spammer;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class ChatAppend
extends ToggleableModule {
    private final StringSetting field287;
    private final BooleanSetting R;
    private final BooleanSetting field262;
    private final BooleanSetting U;
    private final BooleanSetting field568;
    private final BooleanSetting string46;
    private final BooleanSetting method30;
    private final StringSetting string64;
    private final String string2;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    public ChatAppend() {
        super("ChatAppend", "Automatically adds text to your chat messages", ModuleCategory.CHAT);
        long l = a ^ 0x5C766BADE29DL;
        long unused0 = 0xBAC8BD19D1DE305L ^ l;
        long unused1 = 0x46DA800B7ED99B8FL ^ l;
        ChatAppend module_77BB41 = this;
        long unused2 = 0x679173A8DD70D406L ^ l;
        long unused3 = 0x70D440D350AE58C0L ^ l;
        this.string46 = new BooleanSetting("Custom", "Enable the ability to use custom text", (3 & 4) != 0);
        ChatAppend module_77BB412 = this;
        long unused4 = 0x78DE3DD720FC3258L ^ l;
        long unused5 = 0x4F5042135141F32L ^ l;
        module_77BB41.string64 = new StringSetting("Text", "rusherhack");
        ChatAppend module_77BB413 = this;
        long unused6 = 0x627700337C1640EDL ^ l;
        long unused7 = 0x7A92A7B4A8613312L ^ l;
        this.method30 = new BooleanSetting("Random", "Append a random number at the end of your message", (3 & 4) != 0);
        ChatAppend module_77BB414 = this;
        long unused8 = 0x61FEFE9F3FF07E4BL ^ l;
        this.field262 = new BooleanSetting("Prefix", 5 >> 3);
        ChatAppend module_77BB415 = this;
        long unused9 = 0x7EA4C1D670B2C3BCL ^ l;
        this.field568 = new BooleanSetting("Suffix", (4 ^ 5) != 0);
        ChatAppend module_77BB416 = this;
        long unused10 = 0x33404B43F340EC5L ^ l;
        this.R = new BooleanSetting("Between", (3 ^ 3) != 0);
        ChatAppend module_77BB417 = this;
        long unused11 = 0x5A18261B2470C500L ^ l;
        this.U = new BooleanSetting("Separator", (3 & 5) != 0);
        ChatAppend module_77BB418 = this;
        long unused12 = 0x2B3FE0B791DA272BL ^ l;
        StringSetting stringSetting = new StringSetting("Separator text", "|");
        BooleanSetting booleanSetting = this.U;
        Objects.requireNonNull(booleanSetting);
        this.field287 = stringSetting.setVisibility(booleanSetting::getValue);
        long unused13 = 0x6EA42665C20D0E14L ^ l;
        this.string2 = "\u02b3\u1d58\u02e2\u02b0\u1d49\u02b3\u02b0\u1d43\u1d9c\u1d4f";
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[2 & 5] = this.string64;
        this.string46.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[5 >> 2];
        settingArray2[5 >> 3] = this.field287;
        this.U.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[6];
        settingArray3[3 >> 2] = this.string46;
        settingArray3[3 >> 1] = this.method30;
        settingArray3[2] = this.field262;
        settingArray3[3] = this.field568;
        settingArray3[4] = this.R;
        settingArray3[5] = this.U;
        this.registerSettings(settingArray3);
    }

    private String field249() {
        Object object;
        String string;
        block14: {
            block13: {
                int n;
                block12: {
                    ChatAppend module_77BB41;
                    String string2;
                    long l;
                    block10: {
                        Object object2;
                        block11: {
                            l = a ^ 0x6C532F26E3D1L;
                            string2 = Spammer.i();
                            try {
                                try {
                                    object2 = (Boolean)this.string46.getValue();
                                    if (string2 != null) break block10;
                                    if (((Boolean)object2).booleanValue()) {
                                    }
                                    break block11;
                                }
                                catch (class_151 class_1512) {
                                    throw ChatAppend.a(class_1512);
                                }
                                string = (String)this.string64.getValue();
                                module_77BB41 = this;
                            }
                            catch (class_151 class_1513) {
                                throw ChatAppend.a(class_1513);
                            }
                        }
                        object2 = Objects.requireNonNull(this);
                    }
                    long unused0 = 0x4BC0D80EDB4F841CL ^ l;
                    string = "\u02b3\u1d58\u02e2\u02b0\u1d49\u02b3\u02b0\u1d43\u1d9c\u1d4f";
                    module_77BB41 = this;
                    try {
                        try {
                            n = (((Boolean)module_77BB41.method30.getValue()).booleanValue()) ? 1 : 0;
                            if (string2 != null) break block12;
                            if (n != 0) {
                            }
                            break block13;
                        }
                        catch (class_151 class_1514) {
                            throw ChatAppend.a(class_1514);
                        }
                        n = new Random().nextInt((int)10000);
                    }
                    catch (class_151 class_1515) {
                        throw ChatAppend.a(class_1515);
                    }
                }
                object = " " + n;
                break block14;
            }
            object = "";
        }
        return string + (String)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field66(EventChatMessage eventChatMessage) {
        boolean bl;
        String string;
        Object object;
        ChatAppend module_77BB41;
        block20: {
            block21: {
                String string2;
                block18: {
                    block19: {
                        Object object2;
                        block22: {
                            block17: {
                                Boolean bl2;
                                block16: {
                                    String string3;
                                    block14: {
                                        long l = a ^ 0x10153267155CL;
                                        string2 = Spammer.i();
                                        module_77BB41 = object;
                                        try {
                                            try {
                                                string3 = eventChatMessage.getMessage();
                                                if (string2 != null) break block14;
                                                if (string3.startsWith("#")) {
                                                    return;
                                                }
                                            }
                                            catch (class_151 class_1512) {
                                                throw ChatAppend.a(class_1512);
                                            }
                                        }
                                        catch (class_151 class_1513) {
                                            throw ChatAppend.a(class_1513);
                                        }
                                        string3 = eventChatMessage.getMessage();
                                    }
                                    object = string3;
                                    try {
                                        try {
                                            bl2 = (Boolean)module_77BB41.U.getValue();
                                            if (string2 != null) break block16;
                                            if (!bl2.booleanValue()) break block17;
                                        }
                                        catch (class_151 class_1514) {
                                            throw ChatAppend.a(class_1514);
                                        }
                                        bl2 = module_77BB41.field287.getValue();
                                    }
                                    catch (class_151 class_1515) {
                                        throw ChatAppend.a(class_1515);
                                    }
                                }
                                object2 = " " + ((String)((Object)bl2)).trim() + " ";
                                break block22;
                            }
                            object2 = " ";
                        }
                        string = object2;
                        try {
                            bl = (Boolean)module_77BB41.R.getValue();
                            if (string2 != null) break block18;
                            if (!bl) break block19;
                        }
                        catch (class_151 class_1516) {
                            throw ChatAppend.a(class_1516);
                        }
                        String string4 = string;
                        object = ((String)object).replace(" ", string4 + module_77BB41.field249() + string4);
                    }
                    bl = (Boolean)module_77BB41.field262.getValue();
                }
                try {
                    if (string2 != null) break block20;
                    if (!bl) break block21;
                }
                catch (class_151 class_1517) {
                    throw ChatAppend.a(class_1517);
                }
                object = module_77BB41.field249() + string + (String)object;
            }
            bl = (Boolean)module_77BB41.field568.getValue();
        }
        if (bl) {
            object = (String)object + string + module_77BB41.field249();
        }
        eventChatMessage.setMessage((String)object);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x137B;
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
                throw new RuntimeException("org/rusherhack/client/impl/ChatAppend", exception);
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
            ChatAppend.c[n2] = ChatAppend.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ChatAppend.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ChatAppend" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x249D;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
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
                throw new RuntimeException("org/rusherhack/client/impl/ChatAppend", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ChatAppend.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ChatAppend.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ChatAppend" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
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
            case 0 -> 6;
            case 1 -> 13;
            case 2 -> 34;
            case 3 -> 47;
            case 4 -> 41;
            case 5 -> 21;
            case 6 -> 40;
            case 7 -> 11;
            case 8 -> 32;
            case 9 -> 20;
            case 10 -> 1;
            case 11 -> 19;
            case 12 -> 3;
            case 13 -> 61;
            case 14 -> 23;
            case 15 -> 2;
            case 16 -> 54;
            case 17 -> 52;
            case 18 -> 0;
            case 19 -> 59;
            case 20 -> 62;
            case 21 -> 39;
            case 22 -> 43;
            case 23 -> 16;
            case 24 -> 63;
            case 25 -> 35;
            case 26 -> 45;
            case 27 -> 60;
            case 28 -> 33;
            case 29 -> 25;
            case 30 -> 58;
            case 31 -> 12;
            case 32 -> 30;
            case 33 -> 14;
            case 34 -> 28;
            case 35 -> 15;
            case 36 -> 38;
            case 37 -> 42;
            case 38 -> 57;
            case 39 -> 5;
            case 40 -> 7;
            case 41 -> 46;
            case 42 -> 36;
            case 43 -> 18;
            case 44 -> 44;
            case 45 -> 22;
            case 46 -> 56;
            case 47 -> 31;
            case 48 -> 17;
            case 49 -> 37;
            case 50 -> 9;
            case 51 -> 53;
            case 52 -> 8;
            case 53 -> 27;
            case 54 -> 50;
            case 55 -> 4;
            case 56 -> 48;
            case 57 -> 29;
            case 58 -> 55;
            case 59 -> 10;
            case 60 -> 26;
            case 61 -> 24;
            case 62 -> 51;
            default -> 49;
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
        ChatAppend.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "\tM;' 9\u0015W9{:-\u0005Trj=>\u0003\u0011)}; \u0015\u0011\fh;>";
        objectArray[1] = "|\u000e\u0011yKSw\u0001\u000066Kd\u0006\t\u007f";
        objectArray[2] = "zli\u001b\u001e9fvkG\u0004-vu V\u0000%ppz\u001b\r<|0hP\r8`lk\u001b\u0001#qkbPB\u0001zz{Y\t\u000ftjkR\u0003>l";
        objectArray[3] = "y`` =4ezb|' uy)m 3s<tk;5\u007f|` \u001c$bfn`(";
        objectArray[4] = "F\u000b\u001cN>`o2\u0000T<<u&\u0010Ww-r5\u0016\u0012*+i3\u001aR>`N\"\u0007H0 z|";
        objectArray[5] = Void.TYPE;
        ChatAppend.k[5] = "java/lang/Void";
        objectArray[6] = "\u001b,P=zs\u0005$Jr\u001bd\u001b(E('";
        objectArray[7] = "E\u000e5\n3.N\u0001$ER E\n \u001f";
        objectArray[8] = " \\\u001e\tRb<F\u001cUHv,EWDL~*@\r\tIz?BW\u0178";
        objectArray[9] = "+l4D_\u00077v6\u0018E\u0013'u}\tB\u0000!0 \u000fY\u0006-p4Do\u001d+r6\u000bC!!j'\u0003C\u0015";
        objectArray[10] = "&lMS\"t-c\\\u001cNw#a^Sb";
        objectArray[11] = Boolean.TYPE;
        ChatAppend.k[11] = "java/lang/Boolean";
        objectArray[12] = "L\\\u00168\u001a&PF\u0014d\u00002@E_u\u0007!F\u0000\u0002s\u001c'J@\u00168;'QG\u001fq;6WZ\u0018x\u000f";
        objectArray[13] = "H]oCZgVUu\f\u0012gL_mK\u001b|\f~vM\u0018wCRJW\u0004bNU|P";
        objectArray[14] = "5\u0018?P\u0012s)\u0002=\f\bg9\u0001v\u001d\fo?\u0004,P\u0001v3D>\u001b\u0001r/\u0018=P\ri>\u001f4\u001bNK5\u000e-\u0012\u0005";
        objectArray[15] = "k5d,\u0007&B\fx6\u0005zX\u0018h5Nk_\u000bnp\u0013mD\rb0\u0007&c\u001c\u007f*\tfWB";
        objectArray[16] = "\u0005N^B)Y\u0019T\\\u001e3M\tW\u0017\u000f4^\u000f\u0012Z\u00036A\u000bR]B>T\tYI\u00182C\u0004O\u0017/4A\u0007]W\b\u001eT\tYI\u00182C\u0004";
        objectArray[17] = "&Z^\u0017Ws:@\\KMg*C\u0017ZIo,FM\u0017Lk9D\u0017\u0210";
        objectArray[18] = "('\u001d/.x('\ns\"w2l\nm\"b5\u001dX4r";
        objectArray[19] = "3C(wC6-K28?\"7F1{";
        objectArray[20] = Integer.TYPE;
        ChatAppend.k[20] = "java/lang/Integer";
        objectArray[21] = ";\\\u0004p\b\u0014'F\u0006,\u0012\u00007EM=\u0016\b1@\u0017p\u001b\u0011=\u0000\u0006(\u001f\u000f ]M=\u0016\b1@\u0017p\u0019\t5ZM\u001b\f\u0004:Z 6\u001b\u0015\u0019K\u0010-\u001b\u00061";
        objectArray[22] = "<RdJ\u000bv7]u\u0005fr7AANTo3]qN";
        objectArray[23] = "n\t\u0005M`r0\t\u0005$6\u0010fQZHg,'\f\bM\u001a)e\u0004YY&h8V\\$";
        objectArray[24] = "\u000ejDm\n>_4M q%X=u,\u001b\u0017Y-R0\u0017#OQG4\u000fpI0L5\u0010&4m\u0015 \u0013)[(N1LL";
        objectArray[25] = "\rx+\u001f\u0002RP9aF~\u0017\\1'B\u0004\u0000w/<e\u0003\tUHgAC\u0010Uu'\u0018\u0007\u00171u8\u001e\u0003\t\f5aZ\u0004m";
        objectArray[26] = "Y\u001dEh)h\u0000L\u0005uBKg\u0018\fk8k\u001e@\u0019z0";
        objectArray[27] = "\u0019\u0004#9C!HZ*t8<NC\u0017l\\.N?tg\u0005.G\u00024>A)#";
        objectArray[28] = "KJX\u007f&$\u001cJCx_&\u0016S}`$<\u0011NG`#,{\u001eAz$$@\u0013\\q1]KJX\u007f&$\u001cJCx_";
        objectArray[29] = "i=L\u0017\u0016!1=\u001e\u0006{w18B\u0014\u0012{\b6B\u0004\u0016\u001di.Z\u0004\u0010%05WG{";
        objectArray[30] = "'Q\u000bB\u0003\u0015f\fYG~Ss\u0013\u0000G\u0015D\u001e\u0005\u001cS\u0012To\u0019_\u0013\u0007)p\u0013\u0019B\u0003XlPYW~\u0010$\u0004\bSBQyV\r.";
        objectArray[31] = "B\u001cTV#6\u001bM\u0014KH\u0276|\u001e_U$5@_\u0002\u0007!H";
        objectArray[32] = "G|SrS\\V(\u0015gk\u001bCzOc\u0017\fTNCd\u0017\u0000HzU\u0018\u0002\u0004P)Sy\t\u0005O\u007f.$P\u0010LpAa\u000b\u0001\u0013\u0015";
        objectArray[33] = "u\u0006k\u0002\u0007i\u007f\b \u0010mmu\u0004_\u0005\u0016yq\u0017whT8w\u0014gT\u0015e%\u0011\u001a";
        objectArray[34] = "i):A}70xz\\\u0016\u0229W,sBl4.tfSd";
        objectArray[35] = "\u0012&U\u00104WKw\u0015\r_\u024f,-\u0001\u0007!PUz\u0001\u001c&";
        objectArray[36] = "\u001bZw5-.B\u000b7(F\u0212%_>6<-\\\u0007+'4";
        objectArray[37] = "L\u0007(e\u001f]L\u001c}o&{5,LT\u001fRMT)9\u001fI\u0018^";
        objectArray[38] = " #v\"v\u000ex#$3\u001bLv%a!\\\\\u001f~m0fY''v=%2 #v\"v\u000ex#$3\u001b";
        objectArray[39] = "l\u001b2FK\u00145Jr[ \u0218R\u0010fQ^\u0013+GfJY";
        objectArray[40] = "\u0011? <{2\u0017od5@jz:#7,vF{~e)\u000b";
        objectArray[41] = "uMV'\u0005 4\u0010\u0004\"x`6\u0016\\KA&#\u001bDw\u0000{q\u001e9";
        objectArray[42] = "^d\u0003qo\u0019TjHc\u0005\t^f7v~\tZu\u001f\u001b<H\\v\u000f'}\u0015\u000esr'>\u0003Q\u007f\u001dbe\u0012\u000e\u001a";
        objectArray[43] = "kw\u0017X*d2&WEA\u01c7Ur^[;g,*KJ3";
        objectArray[44] = "hI~6rs1\u0018>+\u0019\u04fcVL75cp/\u0014\"$k";
        objectArray[45] = "\u001ag?\u001di\u001c[:m\u0018\u0014[_4*\ro\u007fB!0q-\u001aL1-MlG\u001e4PNe\\^6h\u0017~Q\u001d]";
        objectArray[46] = ">yLJ3P+}JAB\u0010T$\fT.AheQ\u0006+<m'YW?\u0000,z\u000bRB";
        objectArray[47] = "$W'[xg}\u0006gF\u0013p\u001a\u0000*\\m&b\roG.\u0019vP}I,a{\u0015f\n\u0013";
        objectArray[48] = "g\u0005\u0013zNt>TSg%PY\u0000Zy_w XOhW";
        Object[] objectArray2 = objectArray;
        objectArray[49] = "[@Xr]D[O\\*'\u001cZ^JZA\u00067CXg\\KN\u001e\u0006dAzZ@J`\u0016\u0003\u0007\u001eI}'";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ChatAppend.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                ChatAppend.j[n] = clazz = Class.forName(k[n]);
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
        Field field = ChatAppend.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ChatAppend.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ChatAppend.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = ChatAppend.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ChatAppend.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ChatAppend.o(clazz3, string2, clazz2)) != null) {
                    ChatAppend.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ChatAppend.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ChatAppend.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ChatAppend.D(561859275466611L, 0L);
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
        Method method = ChatAppend.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ChatAppend.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ChatAppend.C(l, l2);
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
                clazz3 = ChatAppend.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ChatAppend.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ChatAppend.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ChatAppend.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ChatAppend.D(561859275466611L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ChatAppend.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ChatAppend.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ChatAppend.D(561859275466611L, 0L);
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
            if (c == '\u00fc' || c == '\u00d8' || c == '\u00dc' || c == '\u00a4') {
                field = ChatAppend.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d8' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ChatAppend.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'x' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ChatAppend.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ChatAppend" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ChatAppend.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ChatAppend.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ChatAppend.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

