/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.ByteArrayOutputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.DeflaterOutputStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.class_124;
import net.minecraft.class_2583;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.events.client.chat.EventChatCommand;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.objects.PlayerMessage$Whisper;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Spammer;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class RusherCrypt
extends ToggleableModule {
    private static final int invoke74 = 1;
    private final SecureRandom field532;
    private final BooleanSetting decode4;
    private static final String method29;
    private static final byte j = 1;
    private static final int field440;
    private final BooleanSetting L;
    private final BooleanSetting string48;
    private static final int field323;
    private final StringSetting field465;
    private static final int invoke135;
    private final NumberSetting<Integer> field359;
    private final AtomicBoolean string65;
    private final BooleanSetting invoke119;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] k;
    private static final String[] l;

    private String p(String object) {
        Object object2;
        byte by;
        Object object3;
        Object object4;
        long l;
        block12: {
            block13: {
                Object object5;
                byte by2;
                Object object6;
                String string;
                block10: {
                    int n;
                    block11: {
                        l = a ^ 0x3936351A3524L;
                        string = Spammer.i();
                        RusherCrypt module_89004C = object6;
                        object6 = object;
                        object = module_89004C;
                        byte[] byArray = ((String)object6).getBytes(StandardCharsets.UTF_8);
                        object6 = byArray;
                        object4 = RusherCrypt.e("c", (Object)byArray, (long)-4373501344631324906L, (long)l);
                        try {
                            try {
                                by2 = ((CallSite)object4).length;
                                n = ((Object)object6).length;
                                if (string != null) break block10;
                                if (by2 >= n) break block11;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw RusherCrypt.a(illegalArgumentException);
                            }
                            by2 = 3 & 5;
                            break block10;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw RusherCrypt.a(illegalArgumentException);
                        }
                    }
                    by2 = 0;
                    n = 1;
                }
                byte by3 = by2;
                try {
                    object5 = by3 != 0 ? object4 : object6;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw RusherCrypt.a(illegalArgumentException);
                }
                object3 = object5;
                object6 = new byte[12];
                long unused0 = 0x6540C1075A8A395FL ^ l;
                RusherCrypt.e("C", (Object)((RusherCrypt)object).field532, (Object)object6, (long)-4374693589554335087L, (long)l);
                Object object7 = object4 = Cipher.getInstance(PlayerReference.$("<enc:16ae647d>"));
                ((Cipher)object7).init(3 >> 1, (Key)((RusherCrypt)object).invoke133(), (AlgorithmParameterSpec)((Object)((Key)((Object)new GCMParameterSpec((int)128, (byte[])object6)))));
                object4 = RusherCrypt.e("C", (Object)object7, (Object)object3, (long)-4377158068308288145L, (long)l);
                object3 = ByteBuffer.allocate(2 + ((Object)object6).length + ((Object)object4).length);
                try {
                    try {
                        Object object8 = object3;
                        by = by3;
                        object2 = object8;
                        ((ByteBuffer)object8).put((byte)(3 & 5));
                        if (string != null) break block12;
                        if (by == 0) break block13;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw RusherCrypt.a(illegalArgumentException);
                    }
                    by = 5 >> 2;
                    break block12;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw RusherCrypt.a(illegalArgumentException);
                }
            }
            by = 0;
        }
        ((ByteBuffer)object2).put(by);
        RusherCrypt.e("C", (Object)object3, (Object)object6, (long)-4363394584618766078L, (long)l);
        RusherCrypt.e("C", (Object)object3, (Object)object4, (long)-4363394584618766078L, (long)l);
        long unused1 = 0x682B5EB8C83236D3L ^ l;
        return "=RH=" + (String)((Object)RusherCrypt.e("C", (Object)Base64.getUrlEncoder().withoutPadding(), (Object)((ByteBuffer)object3).array(), (long)-4373946905405678746L, (long)l));
    }

// [decompilation] body replaced: obfuscated control flow
    private String field412(String var1_2) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Subscribe
    private void field601(EventAddChat eventAddChat) {
        block21: {
            long l;
            block22: {
                CallSite callSite;
                CallSite callSite2;
                CallSite callSite3;
                Object object;
                CallSite callSite4;
                block19: {
                    CallSite callSite5;
                    block20: {
                        RusherCrypt module_89004C;
                        block18: {
                            Object object2;
                            block17: {
                                l = a ^ 0x4D46134F57F0L;
                                callSite4 = Spammer.i();
                                module_89004C = object;
                                try {
                                    if (RusherCrypt.e("C", (Object)((Boolean)((Object)RusherCrypt.e("C", (Object)RusherCrypt.e("\u00ff", (Object)module_89004C, (long)-6798008583381804157L, (long)l), (long)-6799567108010625197L, (long)l))), (long)-6802829003097257862L, (long)l) == false) {
                                        return;
                                    }
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw (Throwable)RusherCrypt.e("c", (Object)illegalArgumentException, (long)-6803608474132270423L, (long)l);
                                }
                                object = RusherCrypt.e("c", (Object)RusherCrypt.e("C", (Object)RusherCrypt.e("C", (Object)eventAddChat, (long)-6802123025387169785L, (long)l), (long)-6798311515568088107L, (long)l), (long)-6797666494848971290L, (long)l);
                                callSite5 = RusherCrypt.e("C", (Object)object, (Object)RusherCrypt.c("x", (int)19987, (long)(0x55126470D7EF5614L ^ l)), (long)-6797800112402918015L, (long)l);
                                try {
                                    if (callSite5 == -1) {
                                        return;
                                    }
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw (Throwable)RusherCrypt.e("c", (Object)illegalArgumentException, (long)-6803608474132270423L, (long)l);
                                }
                                callSite3 = RusherCrypt.e("c", (Object)object, (3 & 4) != 0, (long)-6797371019024661683L, (long)l);
                                try {
                                    try {
                                        object2 = callSite3 instanceof PlayerMessage$Whisper;
                                        if (callSite4 != null) break block17;
                                        if (!object2) break block18;
                                    }
                                    catch (IllegalArgumentException illegalArgumentException) {
                                        throw (Throwable)RusherCrypt.e("c", (Object)illegalArgumentException, (long)-6803608474132270423L, (long)l);
                                    }
                                    object2 = RusherCrypt.e("C", (Object)((Boolean)((Object)RusherCrypt.e("C", (Object)RusherCrypt.e("\u00ff", (Object)module_89004C, (long)-6799176234181254773L, (long)l), (long)-6799567108010625197L, (long)l))), (long)-6802829003097257862L, (long)l);
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw (Throwable)RusherCrypt.e("c", (Object)illegalArgumentException, (long)-6803608474132270423L, (long)l);
                                }
                            }
                            if (!object2) {
                                return;
                            }
                        }
                        callSite2 = RusherCrypt.e("C", (Object)RusherCrypt.e("C", (Object)object, (int)callSite5, (long)-6803539722617174771L, (long)l), (Object)RusherCrypt.e("c", "F", (long)-6802362578286573580L, (long)l), (int)2, (long)-6802942600821090728L, (long)l)[3 ^ 3];
                        callSite = callSite2 = RusherCrypt.e("C", (Object)module_89004C, (Object)callSite2, (long)-6800423628810075142L, (long)l);
                        try {
                            if (callSite4 != null) break block19;
                            if (callSite != null) break block20;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw (Throwable)RusherCrypt.e("c", (Object)illegalArgumentException, (long)-6803608474132270423L, (long)l);
                        }
                        return;
                    }
                    callSite = RusherCrypt.e("C", (Object)object, (int)(3 ^ 3), (int)callSite5, (long)-6800306650358701218L, (long)l);
                }
                object = RusherCrypt.e("c", (Object)callSite, (long)-6800454393326585531L, (long)l);
                try {
                    try {
                        if (callSite4 != null) break block21;
                        RusherCrypt.e("C", (Object)object, (Object)RusherCrypt.e("C", (Object)RusherCrypt.e("c", (Object)RusherCrypt.e("c", (Object)RusherCrypt.c("x", (int)17584, (long)(0x42CE42380045DCA5L ^ l)), (long)-6803805937964381846L, (long)l), (long)-6800454393326585531L, (long)l), (Object)RusherCrypt.e("\u00fe", (long)-6798507598105876159L, (long)l), (long)-6797213012578941199L, (long)l), (long)-6801588843303165483L, (long)l);
                        RusherCrypt.e("C", (Object)object, (Object)RusherCrypt.e("c", (Object)callSite2, (long)-6800454393326585531L, (long)l), (long)-6801588843303165483L, (long)l);
                        if (!(callSite3 instanceof PlayerMessage$Whisper)) break block22;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw (Throwable)RusherCrypt.e("c", (Object)illegalArgumentException, (long)-6803608474132270423L, (long)l);
                    }
                    RusherCrypt.e("C", (Object)object, (Object)RusherCrypt.e("\u00fe", (long)-6803502390528087654L, (long)l), (long)-6797213012578941199L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw (Throwable)RusherCrypt.e("c", (Object)illegalArgumentException, (long)-6803608474132270423L, (long)l);
                }
            }
            eventAddChat.setChatComponent(object);
        }
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private String field560(String object) {
        String string;
        block6: {
            long l = a ^ 0x103C87F4A27EL;
            String string2 = Spammer.i();
            RusherCrypt module_89004C = object2;
            Object object2 = object;
            object = module_89004C;
            string = (String)((RusherCrypt)object).field465.getValue();
            if (string2 != null) return string;
            try {
                if (!string.isBlank()) break block6;
                return null;
                try {} catch (Throwable throwable) {
                    throw RusherCrypt.a(throwable);
                }
            }
            catch (Throwable throwable) {
                throw RusherCrypt.a(throwable);
            }
        }
        try {
            string = ((RusherCrypt)object).field306((String)object2);
            return string;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static byte[] a(byte[] object) {
        long l = a ^ 0x58C86C961DFFL;
        byte[] byArray = object;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        String string = Spammer.i();
        object = new DeflaterOutputStream(byteArrayOutputStream);
        try {
            RusherCrypt.e("C", (Object)object, (Object)byArray, (long)-1469604012650150311L, (long)l);
        }
        catch (Throwable throwable) {
            Throwable throwable22;
            try {
                ((DeflaterOutputStream)object).close();
                throwable22 = throwable;
                if (string == null) throw throwable22;
            }
            catch (Throwable throwable22) {
                // empty catch block
            }
            Throwable throwable3 = throwable22;
            Throwable throwable4 = throwable;
            throwable22 = throwable4;
            throwable4.addSuppressed(throwable3);
            throw throwable22;
        }
        ((DeflaterOutputStream)object).close();
        return byteArrayOutputStream.toByteArray();
    }

    private String field306(String object) {
        Object object2;
        Cipher cipher;
        Object object3;
        Object object4;
        long l;
        block12: {
            block13: {
                l = a ^ 0x35A96F5C9051L;
                String string = Spammer.i();
                RusherCrypt module_89004C = object4;
                object4 = object;
                object = module_89004C;
                try {
                    long unused0 = 0x55121C9FABFC91B5L ^ l;
                    if (!((String)object4).startsWith("=RH=")) {
                        long unused1 = 0x3FB1F7BA3421A336L ^ l;
                        throw new IllegalArgumentException("Missing prefix");
                    }
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw RusherCrypt.a(illegalArgumentException);
                }
                long unused2 = 0x55121C9FABFC91B5L ^ l;
                byte[] byArray = Base64.getUrlDecoder().decode(((String)object4).substring("=RH=".length()));
                object3 = byArray;
                object4 = byArray;
                try {
                    try {
                        if (string != null) break block12;
                        if (((byte[])object3).length > 14) break block13;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw RusherCrypt.a(illegalArgumentException);
                    }
                    long unused3 = 0x6A5A0F95E63687AL ^ l;
                    throw new IllegalArgumentException("Invalid payload");
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw RusherCrypt.a(illegalArgumentException);
                }
            }
            object3 = object4;
        }
        object4 = RusherCrypt.e("c", (Object)object3, (long)7363622587542211231L, (long)l);
        int n = Byte.toUnsignedInt(((ByteBuffer)object4).get());
        try {
            if (n != (2 ^ 3)) {
                long unused4 = 0x126FA455466049CBL ^ l;
                throw new IllegalArgumentException("Unsupported version: " + n);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw RusherCrypt.a(illegalArgumentException);
        }
        Object object5 = object4;
        n = ((ByteBuffer)object5).get();
        byte[] byArray = new byte[12];
        RusherCrypt.e("C", (Object)object5, (Object)byArray, (long)7352093336255471800L, (long)l);
        Object object6 = object4;
        byte[] byArray2 = new byte[((Buffer)object6).remaining()];
        object4 = byArray2;
        RusherCrypt.e("C", (Object)object6, (Object)byArray2, (long)7352093336255471800L, (long)l);
        long unused5 = 0x4F390A6F5DDE6170L ^ l;
        Cipher cipher2 = cipher = Cipher.getInstance(WindowContentHandlerBase.$("AES/GCM/NoPadding"));
        cipher2.init(2, (Key)((RusherCrypt)object).invoke133(), (AlgorithmParameterSpec)((Object)((Key)((Object)new GCMParameterSpec((int)128, byArray)))));
        object4 = RusherCrypt.e("C", (Object)cipher2, (Object)object4, (long)7364574455919114266L, (long)l);
        try {
            object2 = (n & (2 ^ 3)) != 0 ? RusherCrypt.e("c", (Object)object4, (long)7364757634295618146L, (long)l) : object4;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw RusherCrypt.a(illegalArgumentException);
        }
        Object object7 = object2;
        return new String((byte[])object7, StandardCharsets.UTF_8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void string59(EventChatCommand object) {
        RusherCrypt module_89004C;
        long l;
        block52: {
            int n;
            block53: {
                String string;
                block51: {
                    Object object2;
                    block49: {
                        String string2;
                        int n2;
                        String string3;
                        block50: {
                            int n3;
                            int n4;
                            int n5;
                            int n6;
                            String[] stringArray;
                            block45: {
                                block46: {
                                    int n7;
                                    block44: {
                                        String[] stringArray2;
                                        block42: {
                                            boolean bl;
                                            block41: {
                                                block40: {
                                                    l = a ^ 0x71A3CDAC82A5L;
                                                    string = Spammer.i();
                                                    module_89004C = string4;
                                                    try {
                                                        try {
                                                            bl = (Boolean)module_89004C.decode4.getValue();
                                                            if (string != null) break block40;
                                                            if (!bl) return;
                                                        }
                                                        catch (IllegalArgumentException illegalArgumentException) {
                                                            throw RusherCrypt.a(illegalArgumentException);
                                                        }
                                                        bl = (Boolean)module_89004C.string48.getValue();
                                                    }
                                                    catch (IllegalArgumentException illegalArgumentException) {
                                                        throw RusherCrypt.a(illegalArgumentException);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (string != null) break block41;
                                                        if (!bl) return;
                                                    }
                                                    catch (IllegalArgumentException illegalArgumentException) {
                                                        throw RusherCrypt.a(illegalArgumentException);
                                                    }
                                                    bl = module_89004C.string65.get();
                                                }
                                                catch (IllegalArgumentException illegalArgumentException) {
                                                    throw RusherCrypt.a(illegalArgumentException);
                                                }
                                            }
                                            if (bl) {
                                                return;
                                            }
                                            string3 = ((EventChatCommand)object).getCommand().trim();
                                            stringArray2 = stringArray = string3.split(" ");
                                            try {
                                                try {
                                                    if (string != null) break block42;
                                                    if (stringArray2.length == 0) {
                                                        return;
                                                    }
                                                }
                                                catch (IllegalArgumentException illegalArgumentException) {
                                                    throw RusherCrypt.a(illegalArgumentException);
                                                }
                                            }
                                            catch (IllegalArgumentException illegalArgumentException) {
                                                throw RusherCrypt.a(illegalArgumentException);
                                            }
                                            stringArray2 = stringArray;
                                        }
                                        String string4 = stringArray2[2 & 5].toLowerCase();
                                        try {
                                            n7 = ChatUtils.MESSAGE_COMMANDS.contains(string4);
                                            if (string != null) break block44;
                                            if (n7 == 0) {
                                                return;
                                            }
                                        }
                                        catch (IllegalArgumentException illegalArgumentException) {
                                            throw RusherCrypt.a(illegalArgumentException);
                                        }
                                        n7 = ChatUtils.REPLY_COMMANDS.contains(string4) ? 1 : 0;
                                    }
                                    n6 = n7;
                                    try {
                                        try {
                                            n5 = stringArray.length;
                                            n4 = n6;
                                            if (string != null) break block45;
                                            if (n4 == 0) break block46;
                                        }
                                        catch (IllegalArgumentException illegalArgumentException) {
                                            throw RusherCrypt.a(illegalArgumentException);
                                        }
                                        n4 = 2;
                                        break block45;
                                    }
                                    catch (IllegalArgumentException illegalArgumentException) {
                                        throw RusherCrypt.a(illegalArgumentException);
                                    }
                                }
                                n4 = 3;
                            }
                            if (n5 < n4) {
                                return;
                            }
                            n2 = 0;
                            int n8 = n3 = 5 >> 3;
                            while (true) {
                                int n9;
                                block48: {
                                    block47: {
                                        try {
                                            try {
                                                if (n6 == 0) break block47;
                                                n9 = 5 >> 2;
                                                if (string == null) {
                                                    // empty if block
                                                }
                                                break block48;
                                            }
                                            catch (IllegalArgumentException illegalArgumentException) {
                                                throw RusherCrypt.a(illegalArgumentException);
                                            }
                                        }
                                        catch (IllegalArgumentException illegalArgumentException) {
                                            throw RusherCrypt.a(illegalArgumentException);
                                        }
                                    }
                                    n9 = 2;
                                }
                                if (n8 >= n9) break;
                                int n10 = stringArray[n3].length();
                                n2 += n10 + (3 & 5);
                                n8 = ++n3;
                            }
                            string2 = module_89004C.field412(string3.substring(n2));
                            object2 = string2;
                            try {
                                try {
                                    if (string != null) break block49;
                                    if (object2 != null) break block50;
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw RusherCrypt.a(illegalArgumentException);
                                }
                                ((EventCancellable)object).setCancelled((3 & 5) != 0);
                                return;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw RusherCrypt.a(illegalArgumentException);
                            }
                        }
                        ((EventCancellable)object).setCancelled((5 >> 2) != 0);
                        object2 = string3.substring(3 & 4, n2) + string2;
                    }
                    object = object2;
                    try {
                        try {
                            n = ((String)object2).length();
                            if (string != null) break block51;
                            if (n <= (Integer)module_89004C.field359.getValue()) break block52;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw RusherCrypt.a(illegalArgumentException);
                        }
                        n = ((Boolean)module_89004C.invoke119.getValue()).booleanValue() ? 1 : 0;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw RusherCrypt.a(illegalArgumentException);
                    }
                }
                try {
                    try {
                        if (string != null) break block53;
                        if (n == 0) return;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw RusherCrypt.a(illegalArgumentException);
                    }
                    n = ((String)object).length();
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw RusherCrypt.a(illegalArgumentException);
                }
            }
            long unused0 = 0x19248787AA7788E1L ^ l;
            ChatUtils.print("Encrypted command is too long for chat: " + n + "/" + String.valueOf(module_89004C.field359.getValue()), (class_2583)((Object)((String)((Object)class_2583.field_24360.method_10977(class_124.field_1061)))));
            return;
        }
        RusherCrypt module_89004C2 = module_89004C;
        module_89004C2.string65.set((3 >> 1) != 0);
        RusherCrypt.e("\u00ff", (Object)RusherCrypt.e("\u00ff", (Object)Globals.mc, (long)8426767607845096924L, (long)l), (long)8429985075556997462L, (long)l).begin(object);
        module_89004C2.string65.set((3 & 4) != 0);
    }

    @Override
    public String getMetadata() {
        boolean bl;
        long l;
        block12: {
            block13: {
                l = a ^ 0x2E4485A4D61AL;
                String string = Spammer.i();
                try {
                    try {
                        try {
                            try {
                                bl = (Boolean)this.decode4.getValue();
                                if (string != null) break block12;
                                if (bl) {
                                }
                                break block13;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw RusherCrypt.a(illegalArgumentException);
                            }
                            bl = (Boolean)this.L.getValue();
                            if (string != null) break block12;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw RusherCrypt.a(illegalArgumentException);
                        }
                        if (!bl) break block13;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw RusherCrypt.a(illegalArgumentException);
                    }
                    long unused0 = 0x73360DDCC8C21787L ^ l;
                    return "Encrypt, Decrypt";
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw RusherCrypt.a(illegalArgumentException);
                }
            }
            bl = (Boolean)this.decode4.getValue();
        }
        try {
            if (bl) {
                long unused1 = 0x5C7AAB2C804D8823L ^ l;
                return "Encrypt";
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw RusherCrypt.a(illegalArgumentException);
        }
        long unused2 = 0xDA52ADC54387E19L ^ l;
        return "Decrypt";
    }

    private boolean string7(String object) {
        boolean bl;
        block21: {
            block22: {
                boolean bl2;
                block19: {
                    long l = a ^ 0x3580D8B3ED7CL;
                    String string = Spammer.i();
                    RusherCrypt module_89004C = object2;
                    Object object2 = object;
                    object = module_89004C;
                    try {
                        block20: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        long unused0 = 0x55121CB61C13EC98L ^ l;
                                                        bl2 = ((String)object2).startsWith("=RH=");
                                                        if (string != null) break block19;
                                                        if (!bl2) {
                                                        }
                                                        break block20;
                                                    }
                                                    catch (IllegalArgumentException illegalArgumentException) {
                                                        throw RusherCrypt.a(illegalArgumentException);
                                                    }
                                                    bl2 = ((String)object2).startsWith("[");
                                                    if (string != null) break block19;
                                                }
                                                catch (IllegalArgumentException illegalArgumentException) {
                                                    throw RusherCrypt.a(illegalArgumentException);
                                                }
                                                if (!bl2) {
                                                }
                                                break block20;
                                            }
                                            catch (IllegalArgumentException illegalArgumentException) {
                                                throw RusherCrypt.a(illegalArgumentException);
                                            }
                                            bl2 = ((String)object2).startsWith("#");
                                            if (string != null) break block19;
                                        }
                                        catch (IllegalArgumentException illegalArgumentException) {
                                            throw RusherCrypt.a(illegalArgumentException);
                                        }
                                        if (!bl2) {
                                        }
                                        break block20;
                                    }
                                    catch (IllegalArgumentException illegalArgumentException) {
                                        throw RusherCrypt.a(illegalArgumentException);
                                    }
                                    bl = ((String)object2).startsWith(".");
                                    if (string != null) break block21;
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw RusherCrypt.a(illegalArgumentException);
                                }
                                if (!bl) break block22;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw RusherCrypt.a(illegalArgumentException);
                            }
                        }
                        bl2 = true;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw RusherCrypt.a(illegalArgumentException);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    @Subscribe
    private void method57(EventChatMessage eventChatMessage) {
        EventChatMessage eventChatMessage2;
        block20: {
            Object object;
            block19: {
                Object object2;
                RusherCrypt module_89004C;
                Object object3;
                String string;
                block17: {
                    RusherCrypt module_89004C2;
                    block18: {
                        block21: {
                            block16: {
                                boolean bl;
                                block15: {
                                    long l = a ^ 0x80C75C17589L;
                                    string = Spammer.i();
                                    module_89004C2 = object3;
                                    try {
                                        try {
                                            bl = (Boolean)module_89004C2.decode4.getValue();
                                            if (string != null) break block15;
                                            if (bl) {
                                            }
                                            break block16;
                                        }
                                        catch (IllegalArgumentException illegalArgumentException) {
                                            throw RusherCrypt.a(illegalArgumentException);
                                        }
                                        bl = module_89004C2.string65.get();
                                    }
                                    catch (IllegalArgumentException illegalArgumentException) {
                                        throw RusherCrypt.a(illegalArgumentException);
                                    }
                                }
                                if (!bl) break block21;
                            }
                            return;
                        }
                        object3 = eventChatMessage.getMessage();
                        try {
                            try {
                                module_89004C = module_89004C2;
                                object2 = object3;
                                if (string != null) break block17;
                                if (!module_89004C.string7((String)object2)) break block18;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw RusherCrypt.a(illegalArgumentException);
                            }
                            return;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw RusherCrypt.a(illegalArgumentException);
                        }
                    }
                    module_89004C = module_89004C2;
                    object2 = object3;
                }
                object3 = module_89004C.field412((String)object2);
                try {
                    object = object3;
                    eventChatMessage2 = eventChatMessage;
                    if (string != null) break block19;
                    if (object == null) break block20;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw RusherCrypt.a(illegalArgumentException);
                }
                object = object3;
            }
            eventChatMessage2.setMessage((String)object);
            return;
        }
        eventChatMessage2.setCancelled(true);
    }

    /*
     * Exception decompiling
     */
    private static byte[] e(byte[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: non catch before exception catch block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2354)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public RusherCrypt() {
        super("RusherCrypt", "Encrypt your chat messages so that they can only be viewed by users with the key", ModuleCategory.CHAT);
        long l = a ^ 0x7A5D6A018079L;
        RusherCrypt module_89004C = this;
        long unused0 = 0x492C20E0296BE0E8L ^ l;
        long unused1 = 0x2B04D182D07992FDL ^ l;
        RusherCrypt module_89004C2 = this;
        long unused2 = 0x50D7A7D010271A3CL ^ l;
        long unused3 = 0x53ABCF7712F55A13L ^ l;
        module_89004C.field465 = new StringSetting("Key", "rusherhack");
        RusherCrypt module_89004C3 = this;
        long unused4 = 0x1FA6DBBEBA3886CEL ^ l;
        module_89004C2.decode4 = new BooleanSetting("Encrypt", (2 ^ 3) != 0);
        RusherCrypt module_89004C4 = this;
        long unused5 = 0xEA02C27461B523CL ^ l;
        module_89004C.L = new BooleanSetting("Decrypt", (4 ^ 5) != 0);
        RusherCrypt module_89004C5 = this;
        long unused6 = 0x5298EB8B74EDFEFDL ^ l;
        long unused7 = 0x496B0359BA4C578EL ^ l;
        module_89004C.string48 = new BooleanSetting("Private Messages", "Encrypt and decrypt private messages", (2 ^ 3) != 0);
        RusherCrypt module_89004C6 = this;
        long unused8 = 0x53EBA7D06ECBACC5L ^ l;
        long unused9 = 0x54EF64346653CD97L ^ l;
        module_89004C.invoke119 = new BooleanSetting("Notice", "Show a local warning when encrypted text is too long", (3 & 5) != 0);
        RusherCrypt module_89004C7 = this;
        long unused10 = 0x1DB95C892245FC00L ^ l;
        long unused11 = 0x1F2B5EA35260F541L ^ l;
        module_89004C.field359 = new NumberSetting<Integer>("Max Length", "Maximum encrypted chat length to send", (int)256, (int)64, (int)256);
        RusherCrypt module_89004C8 = this;
        module_89004C.string65 = new AtomicBoolean((3 >> 2) != 0);
        RusherCrypt module_89004C9 = this;
        module_89004C.field532 = new SecureRandom();
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.string48;
        settingArray[3 >> 1] = this.invoke119;
        settingArray[2] = this.field359;
        module_89004C.decode4.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 ^ 3] = this.field465;
        settingArray2[5 >> 2] = this.decode4;
        settingArray2[2] = this.L;
        this.registerSettings(settingArray2);
    }

    private SecretKeySpec invoke133() {
        long l = a ^ 0x3BE8ADA27AA6L;
        RusherCrypt module_89004C = callSite;
        long unused0 = 0x2D9BE59E6A1A0BCL ^ l;
        CallSite callSite = RusherCrypt.e("C", (Object)MessageDigest.getInstance("SHA-256"), (Object)((String)module_89004C.field465.getValue()).getBytes(StandardCharsets.UTF_8), (long)-8290255285896373990L, (long)l);
        long unused1 = 0x23FCD01535B878F0L ^ l;
        return new SecretKeySpec((byte[])callSite, WindowContentHandlerBase.$("AES"));
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static String g(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3982;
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
                throw new RuntimeException("org/rusherhack/client/impl/RusherCrypt", exception);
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
            RusherCrypt.c[n2] = RusherCrypt.g(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherCrypt.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherCrypt" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6E89;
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
                throw new RuntimeException("org/rusherhack/client/impl/RusherCrypt", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RusherCrypt.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = RusherCrypt.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherCrypt" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (RusherCrypt.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 33;
            case 2 -> 34;
            case 3 -> 32;
            case 4 -> 62;
            case 5 -> 8;
            case 6 -> 15;
            case 7 -> 29;
            case 8 -> 22;
            case 9 -> 9;
            case 10 -> 37;
            case 11 -> 7;
            case 12 -> 12;
            case 13 -> 30;
            case 14 -> 52;
            case 15 -> 11;
            case 16 -> 58;
            case 17 -> 48;
            case 18 -> 38;
            case 19 -> 17;
            case 20 -> 57;
            case 21 -> 28;
            case 22 -> 39;
            case 23 -> 53;
            case 24 -> 13;
            case 25 -> 6;
            case 26 -> 55;
            case 27 -> 0;
            case 28 -> 21;
            case 29 -> 36;
            case 30 -> 27;
            case 31 -> 61;
            case 32 -> 20;
            case 33 -> 18;
            case 34 -> 5;
            case 35 -> 46;
            case 36 -> 24;
            case 37 -> 43;
            case 38 -> 40;
            case 39 -> 1;
            case 40 -> 25;
            case 41 -> 31;
            case 42 -> 60;
            case 43 -> 19;
            case 44 -> 56;
            case 45 -> 63;
            case 46 -> 26;
            case 47 -> 50;
            case 48 -> 45;
            case 49 -> 54;
            case 50 -> 14;
            case 51 -> 2;
            case 52 -> 42;
            case 53 -> 3;
            case 54 -> 23;
            case 55 -> 47;
            case 56 -> 59;
            case 57 -> 49;
            case 58 -> 41;
            case 59 -> 44;
            case 60 -> 4;
            case 61 -> 51;
            case 62 -> 16;
            default -> 35;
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
        RusherCrypt.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "=$`fl{>*8E;a2\u0007ca$p%";
        objectArray[1] = "\u000fe";
        objectArray[2] = "\u001a[\u000f\u001dof\u0006A\rAur\u0016BFPqz\u0010G\u001c\u001dt~\u0005EF\u050a";
        objectArray[3] = "\n\b";
        objectArray[4] = "t\u0001";
        objectArray[5] = "\ng8/I=\u0016}:sS)\u0006~qbW!\u0000{+/R%\u0015yq\u0228";
        objectArray[6] = "4=5<+O?2$sVW,5-:";
        objectArray[7] = "5F:\u0006K;6Hb\u0004\r4-T)\u0013K\u0006+F\"\u0003\u0004';d$\u0006\u0017&:S?";
        objectArray[8] = "\u001f\u001awQoz\u001c\u0014/S)u\u0007\bdDoW\u001d\u001asC$`";
        objectArray[9] = "B->*b\r\\%$e\u000e\u0019[)~\u007fh<M/'/)\n";
        objectArray[10] = "\u0006\u007f";
        objectArray[11] = "9WWXyS2XF\u0017\u0015F'S";
        objectArray[12] = Byte.TYPE;
        RusherCrypt.l[12] = "java/lang/Byte";
        objectArray[13] = Integer.TYPE;
        RusherCrypt.l[13] = "java/lang/Integer";
        objectArray[14] = "}%\bf:&c-\u0012)V2d!H3";
        objectArray[15] = "u\u001a";
        objectArray[16] = "WN\u0013[mq^]\u001cJa0\u0013\\\u0015_vqnJ\u0006Hp+vJ\u001cie:^";
        objectArray[17] = "\u001fAUY\u0002\u0012\u0016RZH\u000eS[cJH\u0012Y\u0007";
        objectArray[18] = Boolean.TYPE;
        RusherCrypt.l[18] = "java/lang/Boolean";
        objectArray[19] = "\u0019{\u001a\u001dEp\u0016y\u0019\u000e\u0002w\n4'\u0019\u0012";
        objectArray[20] = "Y;q\u000fj_V9r\u001c-XJtt\u001e!O\u001d\u001bk\t+^Z.o\u0003\u0014MA;j\u000b0IA\tw\u000b'";
        objectArray[21] = Void.TYPE;
        RusherCrypt.l[21] = "java/lang/Void";
        objectArray[22] = "nG'4\u0005/r]%h\u001f;b^ny\u001b3d[44\u0016*h\u001b5sY-h[$u\u0000tV\\.~\u0018-BZ.n\u00124u}!t\u00136dG\u0002{\u0004?";
        objectArray[23] = "\u0018\u0003\u0005P|b\u0013\f\u0014\u001f\u0006f\u0000\r\u0004P0b\u0017";
        objectArray[24] = ",B?)K/0X=uQ; [vdU3&^,)X**\u001e>bX.6B=)Z5.]9i]t\"B?)i6\"I=uk?%U*bW9&";
        objectArray[25] = "<_";
        objectArray[26] = "H~";
        objectArray[27] = "xZz\u001a&]d@xF<ItC3W;Zr\u0006nQ \\~Fz\u001a\u0007Mc\\tZ3";
        objectArray[28] = "!7\u0013@=\"*8\u0002\u000f\\,!3\u0006U";
        objectArray[29] = "'zng\u00025(xmtE245Uc_5,|}BE!(hl";
        objectArray[30] = "*'";
        objectArray[31] = " >";
        objectArray[32] = "R[";
        objectArray[33] = "|; |\n=`!\" \u0010)p\"i1\u0017:vg47\f<z' |+<a )5+-g=.<\u001f";
        objectArray[34] = "\u000boS`S2\u0004mPs\u00145\u0018 vd\u001e4\u0013kw`\u0013%\u000ec";
        objectArray[35] = "T\u0003Du\u000b$J\u000b^:g0M\u0007\u0004 \u0001\u0014P\u0001]p@#";
        objectArray[36] = "Ze";
        objectArray[37] = "aM";
        objectArray[38] = "4\u0007";
        objectArray[39] = "\u001bu";
        objectArray[40] = "\u0014'";
        objectArray[41] = "+^";
        objectArray[42] = "j\u0005jK\u001cmj\u0005}\u0017\u0010bpN}\t\u0010ww?,PI7";
        objectArray[43] = "G]q\u0010OUG]fLCZ]\u0016fRCOZg4\f\u0016";
        objectArray[44] = "\u0013f\u001eJ2j\u000f|\u001c\u0016(~\u001f\u007fW\u0007/m\u0019:\u0015\u000b'x\u0015z\u001eJ\tS\u0013s";
        objectArray[45] = " ]O\u00117uU}D\u001e&:4sO\u0015\"`@";
        objectArray[46] = "7pr,\u007f\u0015+jppe\u0001;i;aa\t=la,l\u00101,`vd\f+,Vjl\u0014\rv|n~";
        objectArray[47] = "[Y\t\\\u0012\u0019GC\u000b\u0000\b\rW@@\u0011\f\u0005QE\u001a\\\u0001\u001c]\u0005\b\u0017\u0001\u0018AY\u000b\\\r\u0003P^\u0002\u0017N![O\u001b\u001e\u0005";
        objectArray[48] = "D\u0012~}sDX\b|!iPH\u000b70nCNNu<fVB\u000e~}H}D\u0007~6s";
        objectArray[49] = "--|(;T17~t!@!45e&S'qhc=U+1|(\u0007T/=~t\u001aD6+rh.";
        objectArray[50] = "y`.\u0007\u0017`ro?Hpbgd?\u0003K";
        objectArray[51] = "\u0002\"o*+%\t-~eG&\u0007/|*k";
        objectArray[52] = "/F\u001dGSB3\\\u001f\u001bIV#_T\nNE%\u001a\t\fUC)Z\u001dGcX/X\u001f\bOd%@\u000e\u0000OP";
        objectArray[53] = "b2\u0012\u0004\rP|:\bKYLx} \u0000EIi'\u0001\u0017lP|#\u0011\u0011pQz6\u0005\b";
        objectArray[54] = "\u0002\u0005";
        objectArray[55] = "7uLJ{^2:xR!R\u001cfHJ,x(`J^!d)f_J8";
        objectArray[56] = "\u001d_";
        objectArray[57] = "^7\u0014PQ\u0011@?\u000e\u001f\u001c\u000bZ5\u0017C\r\u0001Z\"LP\u000b\u000bY?\u0001\u001f>\u0010[;\u000bR=\u000b[:\u0007P\u0011";
        objectArray[58] = "8\u0002in\u001c|M\"ba\r30:qf\u0004zX";
        objectArray[59] = "a\u0011\u0018\u0012\u001d#a\u0011\u000fN\u0011,{Z\u000fP\u00119|+_\r@";
        objectArray[60] = "XNx\u001e7\u0005XNoB;\nB\u0005o\\;\u001fEt;\u0004l";
        objectArray[61] = "bpm\u00032m~jo_(yni$N/jh,o[%vy,~T0}#G|H.lNcdN%tachA%";
        objectArray[62] = "fcBj^0xkX%8$\u007fjgn\u0004";
        objectArray[63] = "'iJS*b;sH\u000f0v+p\u0003\u001e4~-uYS9g!5H\u000b=y<h\u0003\u001e4~-uYS;\u007f)o\u00038.r&on\u00159c\u000bt@\u00109y,";
        objectArray[64] = "d60\t\u001f\nd6'U\u0013\u0005~}'K\u0013\u0010y\fr\u0014F";
        objectArray[65] = "Z\u001fQ/)\u001bF\u0005Ss3\u000fV\u0006\u0018b7\u0007P\u0003B/:\u001e\\Cqm4\fT\u0001E";
        objectArray[66] = "G/\u001b\u0004(XY'\u0001K|D]`$\u000b`AL:\b\u0017OC];\u00196r_H/\u0000";
        objectArray[67] = "wX";
        objectArray[68] = "XT";
        objectArray[69] = "'cx\u001c<z;yz@&n+z1Q\"f-\u007fk\u001c/\u007f!?zD+a<b1Q\"f-\u007fk\u001c-g)e1w8j&e\\Z/{\u0005tlA/h-";
        objectArray[70] = "<1\u0003G-f<1\u0014\u001b!i&z\u0014\u0005!|!\u000bB[u?";
        objectArray[71] = "\u0016*\u0019W5H\n0\u001b\u000b/\\\u001a3P\u001a+T\u001c6\nW&M\u0010v\u001b\u000f\"S\r+P\u001a+T\u001c6\nW$U\u0018,P<1X\u0017,?\u001d#~\u00119\n";
        objectArray[72] = "cN\u0019WA6cN\u000e\u000bM9y\u0005\u000e\u0015M,~t_L\u001an";
        objectArray[73] = "PW9<A3%w23P|Xo!4Y50";
        objectArray[74] = "3PB\n%L/J@V?X?I\u000bG;P9LQ\n6I5\fPP>U/\fJF=\\?VV\n\u0007U=[@V\u001a\\/QDC2";
        objectArray[75] = "H22[\u0000\u007fT(0\u0007\u001akD+{\u0016\u001ecB.![\u0013zNn3\u0010\u0013~R20[\u001feC59\u0010\\GH$ \u0019\u0017IF40\u0012\u001dx^";
        objectArray[76] = "v\u001dw5Zb_$k/X>E0{,\u0013/B#}iN)Y%q)Zb~4l3T\"Jj";
        objectArray[77] = "!Z\u0006nBG\bc\u001at@\u001b\u0012w\nw\u000b\n\u0015d\f2V\f\u000eb\u0000rBG)s\u001dhL\u0007\u001d-";
        objectArray[78] = "W.=<az\u0001d$oy\u0003\u0015x#\u0000ogVefm=d_r_mygVzbdc<\u0000\u0015";
        objectArray[79] = "]8[v\u001cq\r)Y\u0011Zb\n #(Ot\u001a#\u0012mCv\u00015#/E`\u0004aJ\u007fTbc";
        objectArray[80] = "nufX=^i\u007fk[TFccOK>tbshW2@t\u000f-V6Np6h[h@~\u000fyK0\u0017`2pQkA\u000f";
        objectArray[81] = "mbZbrQ#nZ;\u0015^\u007fyw=z^\u007f\u007f3*s@ldC3$\b,\u0005";
        objectArray[82] = "*|Vt!\u0018zoZq@\u0014.jm2$7.}W$-\u0001C(Nu\u007fB;hL%*{";
        objectArray[83] = "b'\u0006Q\u0004*4'\\\u0010a\u019d[s\u0006[\u0018o#4L\f\u0000.";
        objectArray[84] = "nn7'qY{tbv@\u000f{qj#)\u0003B\u007fj3-ewr6>y\b%q?)@";
        objectArray[85] = "ZR\u0002\u001e*\r\u0006U\u0003H[M\u001eQ\\Y[\n\u0001\n\u0006T`V\u0006\u000bP%j[\u0006\u000bSU`]XZ=\u001c5\u000b\u001f_\u0001\u001f7\u0006\bL=";
        objectArray[86] = "\u000f\u0012&=\u0012v\rFq&K\tL\u0016w6r0\\\u0017g!CuP\u0015|7r8[\u001b 4\u00022]EqZ";
        objectArray[87] = "dj-95<2jwxP\u0280];r=kvfgu<=\u0007a`*9!<=g+oP";
        objectArray[88] = "\nI8!\u0017g\u001fH~5g<\u0007\u0018zKV0\u0001Gh;\\6_\u0016\u0006'\u001e;\u0013Ez7\u0003<\u001cyku\u001d'\u0004\u0013j!\u0016=a\u0014{/_2\\\u001dat\t]";
        objectArray[89] = "\u001aCPu\u0018I\u000f\u000b\u00176)\u001ct\u0007\f3\u0012AO[\u000b2D0H\\T7X\u000b\u0014[Ua)";
        objectArray[90] = "z\u0014\fxVF&\u0013\r.'\u0006;\u0019H?]\u001c \u001c3rJ\u001dx\u001dCxLC)s\u000f$\u0018F7HS#\u0019\u0010F";
        objectArray[91] = "\u0018h ]{(Nhz\u001c\u001ez!j#\u001daj\u001ec\u007f\ra\u0013N>c\u0019g,Gbs\u0019\u001e";
        objectArray[92] = "'H\u007f0J\u001d2I9$:K+6 <SCLA+6C\\}\u0004'4XJLA+6C\\}\u0004'4XJL";
        objectArray[93] = "rJj$\u000e\t\u007fGrza\u0017nHqx6@7\u001a+\u0014\u001c\u0016p\u0015zd\u0011\u001bhK";
        objectArray[94] = "n8I^JLjl\u0018HN*({\u0016NL*nk\u001bKZ\u001b+g\u0019PL*:|\u0013\nN\u00173fH\\!";
        objectArray[95] = "{\u0019e6\f\u0019-\u0019?wiOBM7a\u0010Ys\b;c\u000bOBM7a\u0010Ys\b;c\u000bOB";
        objectArray[96] = "U\t!J:,\u0003\t{\u000b_~l]s\u001d&l]\u0018\u007f\u001f=zl]s\u001d&l]\u0018\u007f\u001f=zl";
        objectArray[97] = ".'=F]\u007fu\"1OVCx& `Q*k\u0000;NI$q&:W1zz$%N\f(h,'G1";
        objectArray[98] = "*Qgvj\u001e?K2'[\\1M#r\u001cLXB:'+\u001b5\u00109.<\"*Qgvj\u001e?K2'[";
        objectArray[99] = "O#Vp\u00178\u0002z\u0005,r\t.Pl ri\u0016r^l\u00113\u000e$G";
        objectArray[100] = "I\u000fh\"\u0003\u0014\u0015\bitrS\u000f\t2\u0019NHJS&\"\u0012OK\u0005W";
        objectArray[101] = "Rc\tht \u00027M$q[\u0010d\t\u0010% \u0010`\u001a8Hg\f6N$s;\u000b7\u0018U%&\u000f1\u001ah,<Tgu";
        objectArray[102] = "2\u0018f3\bTl\u000fa+U0n\u001ef!\u000e\\\\J\"qT\n\u000bJw.\u0010U6\u0018e&\u0012\\\u000bJq=\u001bQo\u0014f:\u0003\f\u000b";
        objectArray[103] = "x\u0000\u000fH\ri$\u0007\u000e\u001e|.##W\f\u0011(\u000f\u000eK\u001e|n#X\u000b\u0002G2$Y]s";
        objectArray[104] = "s\u001d\u0016$5 /\u001a\u0017rD\u007f\"\u001cFc$\u001b~\u0017I!*kt\u0011\u0017pD";
        objectArray[105] = "]b[_:{Hc\u001dKJ.[.$S1=_4\u000eXJ}Qm^Dq!Vl\b5!q\b8\u0015\u000f4pN,e";
        objectArray[106] = "ni}\u0015\u0016\u001fbbcP|\u0011ooz\u0003\u0011 n_a\u0015\u001d\u001af\u0004$\u0005\u0010\u0005r5a\t\u0012\u001ed\u0004!\bCGx?}\u000fB\u0011\t";
        objectArray[107] = "fY\u001bV9aaS\u000fMPe{\u000f\u000fB\u00071&YU\u0016Pw!\u0012\u0013G:p+\u0006\b";
        objectArray[108] = "]BTa=!\u0001EU7L{\u001ao\u000f3*yaN\u000fb<#\f\u001c\fk+\u001a";
        objectArray[109] = "h3\u0012@>Dn-\u001d\u0019NT\u0007w\u001b\u001du\t<+\u001c\u001c#x;,C\u0019?Cg+BON";
        objectArray[110] = "5\bA</*2\u0002U'F%$OQ#*\u0017p\u000b\u0000{y@4\\Nt)09QV*F<rCI-,;xWRD";
        objectArray[111] = "\u0004<\u000e6\u0006z\u0000h_ \u0002\u001cVaW!\u0000\u001cPxTb\u0002!Yb\u000f4m";
        objectArray[112] = "<U1(V\n`R0~'OiVs~`_\u0000Q4m\u001dJp@r.C1<U1(V\n`R0~'";
        objectArray[113] = "Bty\u000eSF\u0012gu\u000b2JFbBHVhMux^__+yrRHOHuyL\r%";
        objectArray[114] = "DFtYhLHMj\u001c\u0002PBWtD\u007fS{BxOcIL+sNbUIH\u007fE|\u0010#";
        objectArray[115] = "4\u0016+FarpH/\u001feJqK\u0000\fb'DV0\u0014oJ4F&\u0004e{qJ$\u001fsJ";
        objectArray[116] = "z<\u000eB\u00038!9\u0002K\b\u00048=\u0013d\u000fm?\u001b\bJ\u0017c%=\tSo=.?\u0016JRo<7\u0014Coi>4W@R`$o\u0001/";
        objectArray[117] = "\t\u0000#\u001d<\u0018_\u0000y\\Y\u03880\u001cy_&\\^]gB`";
        objectArray[118] = "#\u0016:*s\u0001q\u00042(z<\u007f\u0016)3qPMGno)\u0004\u001aG2l-M!\u001b5m{<#\u0010)!wX}\u0007.9*<";
        objectArray[119] = "\u0012\u001f\\~$k\\\u0013\\'Cq\u0000\u0017T=?f\u0017#X:?j\u000b\u0017NFzk\u000f\u0019J\u007f?fQ\u0017DF.v\t@Z{'lR\u00165";
        objectArray[120] = "!TaAd!q\u0000%\raZwSa95!cWr\u0011Xf\u007f\u0001&\rc:x\u0000p|";
        objectArray[121] = "E0|\u0005^Z\u00130&D;\u0498|d|\u000fB\u001f\u0004#6XZ^";
        objectArray[122] = "\u0007y\u001fw\bFQyE6m\u020a>-\u001c.Q\u0018G{V7\u0002\u0000";
        objectArray[123] = "K[\u0018\\\bG\t\u001b\u0005\\f@L_\u001a\u001af\u0011Q\u001aF\u0011]MV\u001b\u0010`\u0018UZO\u001d_\u001aWXY}\r\u001bI\u000eJ@\u0004\u0001\u0012X%";
        objectArray[124] = "\u0000<Blu\u0017\u0013rQf\u0014\u0004\u000e~lao\u0017\ndFj\u0014W\u0004=\u0016v/\u000b\u0003<@\u0007wU\fiL{d\u001b\u001fc-";
        objectArray[125] = "q$\u000fh\f\u001bspXsUd#)Pt\u0001d%0S7\u0003Y,*\bal";
        objectArray[126] = "]w;$z \u000bwae\u001f\u0540dp3`nr\u0018qncu\u001b";
        objectArray[127] = "\u0005\u001ca\u001e\u0002k\\D!\u0013>t\u000e\n$3On\u000e\u0001X@T~\u001a\u0001i\u0005X|\u0001\u0017X\u0014Cv[\u0015e\u001dY-\rz";
        objectArray[128] = "F-Q+TG\u0002sUrP\u007f\u0000mQlF\u007fF}\\iPN\u0003q^rF\u007fNzP.E\u000fD|\u000e\u007f+N\u0012w\u000e~[D\u0014)_\u0010F\u0002\u001b/_-O\u0018@y0";
        objectArray[129] = "\u00078\r7\u001bLQ8Wv~\u000f>iR3E\u0006\u00055U2\u0013w\u00022\n7\u000fL^5\u000ba~";
        objectArray[130] = "\u001azWC?7F}V\u0015Nw^y\t\u0004N0A\"S\tulF#\u0005xwb\u001bd\u0002Dt`\u0016s\u0011x";
        objectArray[131] = "8\u001dRF\\~n\u001d\b\u00079\u048d\u0001\u0016\fD^yxOT\u0004S";
        objectArray[132] = "5EA$x\\{BL2AK-GZ0\u0006[D\u0012J=\u007f[4\u0018Lc.55EA$x\\{BL2A";
        objectArray[133] = "G-~\u001epL@'s\u001d\u0019RK+R\u0019}@KWoJg\u0007]'~\f$Y&";
        objectArray[134] = "Qz\u0014y^k\u00070\r*F\u0012\u0007,\nEPvP1O(\u0002uY&v";
        objectArray[135] = "\u001bx)s|\u0002Ej.,\u000e\u001bCWv6o\bBg|\fh\u001b$:\u007f1|YOv)4eg\u0015gps`\u0017\u001fa.\"\u000e";
        objectArray[136] = "\u000ft<u\u001e\rSs=#oMNyx2\u0015WU|\u0003\u007f\u0002V\r}su\u0004\b\\\u00132#\u000f\b]c8%QY3/dqTG\bscp\u00026";
        objectArray[137] = "54\u001aJsac4@\u000b\u0016\u04b8\feEN-+79BO{Z0>\u001dJgal9\u001c\u001c\u0016";
        objectArray[138] = "6}n\t\u0013K`}4Hv\u00ac\u000f,1\rM\u00014p6\f\u001bpdtnBO\u001d6wgUv";
        objectArray[139] = "\u0010?]\t\u0018\u001fDkB\u001d\u0000pRlL&\r\u0016BlT\t\t\u001c)jTU\u0014ID8W\\\u0003pD|TU\u000bMMf\u000f\u0003d";
        objectArray[140] = "Z3*3?Z\nl,<.&(\u001c\u0007^O\u001f\f8\u007fr3OS>pc";
        objectArray[141] = "6<, 1;wlf%K\u001b\u0004[\r\u000b\u0004\u0013\u001eK\u0011\u0007\u000e\u0017\u000fL\rBra+g)>-2$~f";
        objectArray[142] = "\u0014?vSA\u0013Uo<V;\u000e\u0011bjM;J\f<7@\u0000\u0016\u000b=a1GM\u001b{e[@G\u000f`\f\\F\u0012Sl1U\\I\u0005\u0003";
        objectArray[143] = "LXB\\`W\u0005CI\u0004__w\u001d\u0015YdOLA\u0012X2>";
        objectArray[144] = "KWZxl,\u001bFX\u001f-8\t7\u001bu9<\u000e\u0006^y;'\u00187\u001c\u007f-\"L^Ln/E";
        objectArray[145] = "VW\u0010\rKA\u000f\u001b\u000f\r\f*\n\n\u0015\u000bSF8[TT\u000f\u0012o[\u000eT\u000f[T\u0007\tUY*\u0002\u001a\rS[\u0017\u000b\u0000V\u00054";
        objectArray[146] = "[^\u000bM\u000ecVS\u0013\u0013a}G\\\u0010\u00116*\u001e\u000fL}\u001c|Y\u0001\u001b\r\u0011qA_";
        objectArray[147] = "p}5eGe l7\u0002\u0011a2\u001dth\u0012u5,1d\u0010n#\u001dsb\u0006kwt#s\u0004\f";
        objectArray[148] = "\u0013q\u001c!)WOv\u001dwX\u0017S\u007fYf#3NjC\u001ad\u000b\u0010-R!8\f\u0011{#q<T_/N#?]H\u0016";
        objectArray[149] = "vLP\u0017'G\u007f\u0010@\u0017^\u0011u\u001bp\u0015&\u0000c\u001aP\u00133\u0014\u0019\u0018\u0010\u0013!\u0001&\u0011L\u0003!xt\nOP1E}\u0010\u0014\u0006^";
        objectArray[150] = "Bo\u0018S7(\u0012~\u001a4g;\u0006f\u001147+\u0010v\u001b\u0005r'\u0012m\r4";
        objectArray[151] = "L\u0017!\u0002\u000b|\u001e\u0005)\u0000\u0002A\u001a\u00172 \u0012;\u0014\u001c!{R&JA?@\u000e!K\u0017N";
        objectArray[152] = "\u0017Y\u0002m!fAYX,D\u01bd.\r\u0002g=#VJH0%b";
        objectArray[153] = "\u0004Ce'7jTRg@v~F#-/rq\u0004Haywh:\u001d}8i:SMl:\u000e";
        objectArray[154] = "wAp''\u00002Fi<3k \u001d}=.<wC*eBRs\r(\"-P-\u0001((";
        objectArray[155] = "~\u0015pda\u001d>\u0017 1X\t-\u0000*75e|\fr`)^ \u000bs6X\\*\u00074 i\u0019&\u0005/6X";
        objectArray[156] = "S<9vM3@r*|,#Qm;fPO\th:dW~Ld8\u007fAO\th:dW~Ld8\u007fAO";
        objectArray[157] = "K\u007f\"+\u001a5\u001bn LL1\t\u001fj#_.Kt&uZ7u";
        objectArray[158] = "!,90;#}+8fJwp7Lz6ufK;o&}a(awpd\u001drlg3c,7`e(u\u001d";
        objectArray[159] = "\u0018\u0005-[\u000b\fV\u0002 M2\u0004\u000f\u001f\u0015KV\u0018\u0004czOR[\u0007\u0013pI\f\ni";
        objectArray[160] = "\fR7L5\u0011\\C5+v\u0015W[.Mm\u001e]2~FlF\\Bt@2\u00172";
        objectArray[161] = "z\b$}t\t%[+d;u(P fb\u0014%LFy1\u000byL6hwH'7-~3\u0005zZ\u007f}:\u0012C";
        objectArray[162] = "7\u000b\u007fnEEc\u000fc(N>v\fu.I>2\u00020nU\u0005n\u000518$Uj]\u007flI\u0007iThU\u001dP~^n.ITb\u0018eU";
        objectArray[163] = "7yfq $ay<0E\u03f9\u000e(9u~n5t>t(\u001f2saq4$nt`'E";
        objectArray[164] = "(%p_+\u000bv2wGvot#pM-\u0003Ft3\u0013{U\u00113cRz\u0000a>nJ$o(%p_+\u000bv2wGvo";
        objectArray[165] = "\u00197Hi\u0007c\u0014:P7h}\u00055S5?*\\f\u000eY\u0015|\u001bhX)\u0018q\u00036";
        objectArray[166] = "z\u0016\u001f!\u0012v;FU$hIHr!\u0012?XBo \n._^*\\|\ntzV\u0003/\u0005m5";
        objectArray[167] = "\u0001\u001b\u0017\"\u0000d\u0006T\u0017i\u001c\u0006WI\u001b\u0018\u001ec]M\u0001?y:_\u001b\\\"BfX\u001a\nS";
        objectArray[168] = "\u0003r`}'\u001d\u0001,l}-rT.|!0%\u0001~-y\\K\n6w:7\u0012F)w}";
        objectArray[169] = "{;jZ=i-;0\u001bX\u0413B0h\b&n!<7[ ";
        objectArray[170] = "\u001dwORxGMfM5(JGp\\\\=C#&ZU\u007f@S,\\\u000b..\u001dwORxGMfM5";
        objectArray[171] = "]*`V(a\u000b*:\u0017M\u001ed~`\\4$\u001c9*\u000b,e";
        objectArray[172] = "~e`V2U\"ba\u0000C\u000f$n2\u001d\u0004\u0000B>8Rx\u001fyb?S.nso?S-\u001eyia\u0002C";
        objectArray[173] = "pye\rRhq7`^\u0013\u0010,#\u0004\u0004\u0013p7-oA\u0014i,9";
        Object[] objectArray2 = objectArray;
        objectArray[174] = "yG/6JAtJ7h%TiT0aIf9\u0013a\u0006\u0019V;\u0013!=EQ:EP:B\u000e?YkfE\u000fi(";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherCrypt.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherCrypt.k[n] = clazz = Class.forName(RusherCrypt.l[n]);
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
        Field field = RusherCrypt.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherCrypt.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = RusherCrypt.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = RusherCrypt.l[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherCrypt.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherCrypt.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherCrypt.o(clazz3, string2, clazz2)) != null) {
                    RusherCrypt.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherCrypt.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherCrypt.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherCrypt.D(2039276745985881L, 0L);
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
        Method method = RusherCrypt.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherCrypt.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = RusherCrypt.C(l, l2);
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
                String string2 = RusherCrypt.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherCrypt.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherCrypt.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherCrypt.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherCrypt.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherCrypt.D(2039276745985881L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherCrypt.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherCrypt.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherCrypt.D(2039276745985881L, 0L);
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
            if (c == '\u00ff' || c == '\u00d4' || c == '\u00fe' || c == '\u00e7') {
                field = RusherCrypt.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherCrypt.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'C' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'c' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherCrypt.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherCrypt" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherCrypt.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherCrypt.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(RusherCrypt.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T e(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

