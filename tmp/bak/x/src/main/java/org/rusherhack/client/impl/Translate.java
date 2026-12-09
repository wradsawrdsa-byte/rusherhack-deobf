/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.security.Key;
import java.util.Base64;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2568;
import net.minecraft.class_2583;
import org.rusherhack.client.RusherhackImpl7;
import org.rusherhack.client.RusherhackImpl43;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.events.client.chat.EventChatCommand;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ModeSetting;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.WebUtils;
import org.rusherhack.client.api.utils.WebUtils$FormBuilder;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.api.utils.objects.PlayerMessage$Whisper;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.Rusherhack$106;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Spammer;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.locale.Language;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class Translate
extends ToggleableModule {
    private boolean field175;
    private final BooleanSetting string160;
    private final BooleanSetting field497;
    private final StringSetting B;
    private final ModeSetting<Language> string78;
    private final ModeSetting<Language> method27;
    private final BooleanSetting field174;
    private final BooleanSetting invoke102;
    private final StringSetting string27;
    private final BooleanSetting field534;
    private final AtomicBoolean field176;
    private final BooleanSetting field347;
    private final BooleanSetting field237;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final Object[] j;
    private static final String[] k;

    @Override
    public String getMetadata() {
        String string;
        String string2;
        Object[] objectArray;
        String string3;
        long l;
        block3: {
            block2: {
                l = a ^ 0x29B75E7A3BE0L;
                try {
                    long unused0 = 0x2F7C962C081B2B10L ^ l;
                    string3 = RenderImpl4.invoke117("PkY8Pk");
                    Object[] objectArray2 = new Object[2];
                    objectArray2[2 & 5] = this.method27.getDisplayValue();
                    Object[] objectArray3 = objectArray2;
                    objectArray = objectArray2;
                    int n = 3 & 5;
                    string2 = this.string78.getDisplayValue();
                    if (!((Boolean)this.invoke102.getValue()).booleanValue()) break block2;
                    long unused1 = 0x626C76C04DE11AD5L ^ l;
                    string = RusherhackImpl25.field83("'}d t!h8.");
                    break block3;
                }
                catch (class_151 class_1512) {
                    throw Translate.a(class_1512);
                }
            }
            string = "";
        }
        objectArray3[n] = string2 + string;
        return Translate.e("\u00e6", string3, (Object)objectArray, (long)2338374518662762457L, (long)l);
    }

    private Rusherhack$106 field98(String object, Language object2) {
        Object object3;
        Object object4;
        long l;
        block4: {
            block5: {
                l = a ^ 0x3A26B4A696D7L;
                String string = Spammer.i();
                Translate module_46A647 = object4;
                object4 = object;
                object = module_46A647;
                long unused0 = 0x1A3DCC4AE63232L ^ l;
                long unused1 = 0x41CF858079E8D358L ^ l;
                long unused2 = 0x221CD60AE8AEDED0L ^ l;
                long unused3 = 0x406A9A78DF72A8B5L ^ l;
                long unused4 = 0x5496B592B5E74C01L ^ l;
                object3 = object4 = WebUtils.sendRequest(WebUtils.newFormPostRequest(URI.create((String)((Translate)object).string27.getValue() + "/translate"), (WebUtils$FormBuilder)((Object)((URI)((Object)WebUtils$FormBuilder.create().add(RusherhackImpl25.field83("v"), (String)object4).add(RenderImpl4.invoke117("<enc:5fd38a68>"), RusherhackImpl25.field83("4r!h")).add(RenderImpl4.invoke117("<enc:33015d51>"), ((Language)object2).getName()).add(RusherhackImpl25.field83("<enc:50242325>"), (String)((Translate)object).B.getValue()))))).build(), (HttpRequest)((Object)WebUtils.ofJson(JsonObject.class)));
                try {
                    try {
                        if (string != null) break block4;
                        if (object3.statusCode() == 200) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Translate.a(class_1512);
                    }
                    long unused5 = 0x57C93BA198505FBBL ^ l;
                    throw new Exception(RenderImpl4.invoke117("<enc:697607a5>"));
                }
                catch (class_151 class_1513) {
                    throw Translate.a(class_1513);
                }
            }
            object3 = object4.body();
        }
        JsonObject jsonObject = (JsonObject)object3;
        long unused6 = 0x18C47783288D3288L ^ l;
        object4 = jsonObject.get(RusherhackImpl25.field83("<enc:3cc8f1c>")).getAsString();
        long unused7 = 0x2D50B656DB94E76CL ^ l;
        long unused8 = 0x37272F9081858833L ^ l;
        object2 = jsonObject.get(RenderImpl4.invoke117("<enc:2bdc94bd>")).getAsJsonObject().get(RusherhackImpl25.field83("9f;` f2b")).getAsString();
        return new Rusherhack$106((String)object4, (String)object2);
    }

    @Subscribe
    private void field417(EventChatMessage object) {
        boolean bl;
        Translate module_46A647;
        long l;
        block33: {
            block34: {
                block31: {
                    String string;
                    block32: {
                        block30: {
                            block28: {
                                block29: {
                                    block35: {
                                        block27: {
                                            boolean bl2;
                                            block26: {
                                                l = a ^ 0x5247C183C5AL;
                                                string = Spammer.i();
                                                module_46A647 = string2;
                                                try {
                                                    try {
                                                        bl2 = (Boolean)module_46A647.field497.getValue();
                                                        if (string != null) break block26;
                                                        if (bl2) {
                                                        }
                                                        break block27;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw Translate.a(class_1512);
                                                    }
                                                    bl2 = module_46A647.field176.get();
                                                }
                                                catch (class_151 class_1513) {
                                                    throw Translate.a(class_1513);
                                                }
                                            }
                                            if (!bl2) break block35;
                                        }
                                        return;
                                    }
                                    String string2 = ((EventChatMessage)object).getMessage();
                                    try {
                                        bl = ((Language)module_46A647.string78.getValue()).equals(module_46A647.method27.getValue());
                                        if (string != null) break block28;
                                        if (!bl) break block29;
                                    }
                                    catch (class_151 class_1514) {
                                        throw Translate.a(class_1514);
                                    }
                                    return;
                                }
                                bl = string2.startsWith(RenderImpl4.invoke117("9"));
                            }
                            try {
                                try {
                                    if (string != null) break block30;
                                    if (!bl) {
                                    }
                                    break block31;
                                }
                                catch (class_151 class_1515) {
                                    throw Translate.a(class_1515);
                                }
                                bl = string2.startsWith(RusherhackImpl25.field83("$"));
                            }
                            catch (class_151 class_1516) {
                                throw Translate.a(class_1516);
                            }
                        }
                        try {
                            try {
                                if (string != null) break block32;
                                if (!bl) {
                                }
                                break block31;
                            }
                            catch (class_151 class_1517) {
                                throw Translate.a(class_1517);
                            }
                            bl = string2.startsWith(RenderImpl4.invoke117("6"));
                        }
                        catch (class_151 class_1518) {
                            throw Translate.a(class_1518);
                        }
                    }
                    try {
                        if (string != null) break block33;
                        if (!bl) break block34;
                    }
                    catch (class_151 class_1519) {
                        throw Translate.a(class_1519);
                    }
                }
                return;
            }
            ((EventCancellable)object).setCancelled(3 >> 1);
            bl = (Boolean)module_46A647.field347.getValue();
        }
        try {
            if (bl) {
                long unused0 = 0x2150DD6EAA20F091L ^ l;
                long unused1 = 0x420ACD7AAB010FC1L ^ l;
                Globals.mc.field_1705.method_1743().method_1812(class_2561.method_43470("Translating \"" + (String)string2 + "\" to " + ((Language)module_46A647.string78.getValue()).getDisplayName()).method_27692(class_124.field_1080));
            }
        }
        catch (class_151 class_15110) {
            throw Translate.a(class_15110);
        }
        object = string2;
        RusherhackImpl43.field33.execute(() -> module_46A647.lambda$onChatSend$2((String)object));
    }

    @Subscribe
    private void field115(EventChatCommand eventChatCommand) {
        String string;
        int n;
        int n2;
        int n3;
        int n4;
        String[] stringArray;
        String string2;
        String string3;
        Translate module_46A647;
        String string4;
        long l;
        block37: {
            block38: {
                int n5;
                block35: {
                    block36: {
                        boolean bl;
                        block33: {
                            block34: {
                                block31: {
                                    block32: {
                                        block30: {
                                            l = a ^ 0x2D575803FFADL;
                                            string4 = Spammer.i();
                                            module_46A647 = string5;
                                            try {
                                                try {
                                                    bl = (Boolean)module_46A647.field497.getValue();
                                                    if (string4 != null) break block30;
                                                    if (bl) {
                                                    }
                                                    break block31;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw Translate.a(class_1512);
                                                }
                                                bl = (Boolean)module_46A647.field534.getValue();
                                            }
                                            catch (class_151 class_1513) {
                                                throw Translate.a(class_1513);
                                            }
                                        }
                                        try {
                                            try {
                                                if (string4 != null) break block32;
                                                if (bl) {
                                                }
                                                break block31;
                                            }
                                            catch (class_151 class_1514) {
                                                throw Translate.a(class_1514);
                                            }
                                            bl = module_46A647.field176.get();
                                        }
                                        catch (class_151 class_1515) {
                                            throw Translate.a(class_1515);
                                        }
                                    }
                                    try {
                                        if (string4 != null) break block33;
                                        if (!bl) break block34;
                                    }
                                    catch (class_151 class_1516) {
                                        throw Translate.a(class_1516);
                                    }
                                }
                                return;
                            }
                            bl = ((Language)module_46A647.string78.getValue()).equals(module_46A647.method27.getValue());
                        }
                        if (bl) {
                            return;
                        }
                        string3 = eventChatCommand.getCommand().trim();
                        string2 = null;
                        stringArray = string3.split(RusherhackImpl25.field83("'"));
                        String string5 = stringArray[3 >> 2].toLowerCase();
                        try {
                            n5 = ChatUtils.MESSAGE_COMMANDS.contains(string5);
                            if (string4 != null) break block35;
                            if (n5 != 0) break block36;
                        }
                        catch (class_151 class_1517) {
                            throw Translate.a(class_1517);
                        }
                        return;
                    }
                    n5 = ChatUtils.REPLY_COMMANDS.contains(string5) ? 1 : 0;
                }
                n4 = n5;
                try {
                    try {
                        n3 = stringArray.length;
                        n2 = n4;
                        if (string4 != null) break block37;
                        if (n2 == 0) break block38;
                    }
                    catch (class_151 class_1518) {
                        throw Translate.a(class_1518);
                    }
                    n2 = 2;
                    break block37;
                }
                catch (class_151 class_1519) {
                    throw Translate.a(class_1519);
                }
            }
            n2 = 3;
        }
        if (n3 < n2) {
            return;
        }
        int n6 = 0;
        int n7 = n = 3 & 4;
        while (true) {
            int n8;
            block40: {
                block39: {
                    try {
                        try {
                            if (n4 == 0) break block39;
                            n8 = 3 & 5;
                            if (string4 == null) {
                                // empty if block
                            }
                            break block40;
                        }
                        catch (class_151 class_15110) {
                            throw Translate.a(class_15110);
                        }
                    }
                    catch (class_151 class_15111) {
                        throw Translate.a(class_15111);
                    }
                }
                n8 = 2;
            }
            if (n7 >= n8) break;
            string = stringArray[n];
            n6 += string.length() + (5 >> 2);
            n7 = ++n;
        }
        String string6 = string3;
        string2 = string6.substring(3 >> 2, n6);
        String string7 = string6.substring(n6);
        if (string4 == null) {
            string3 = string7;
            try {
                eventChatCommand.setCancelled(5 >> 2);
                if (((Boolean)module_46A647.field347.getValue()).booleanValue()) {
                    long unused0 = 0x2E05C0CF0033C5B3L ^ l;
                    long unused1 = 0x6496675270081C75L ^ l;
                    Globals.mc.field_1705.method_1743().method_1812(class_2561.method_43470("Translating \"" + string3 + "\" to " + ((Language)module_46A647.string78.getValue()).getDisplayName()).method_27692(class_124.field_1080));
                }
            }
            catch (class_151 class_15112) {
                throw Translate.a(class_15112);
            }
            string7 = string3;
        }
        String string8 = string7;
        string = string2;
        RusherhackImpl43.field33.execute(() -> {
            long l = a ^ 0x56EC4CF192F3L;
            String string3 = Spammer.i();
            Translate module_46A647 = c_A0B64D2;
            try {
                Rusherhack$106 c_A0B64D;
                block16: {
                    Translate module_46A6472;
                    block14: {
                        block15: {
                            block20: {
                                block19: {
                                    block18: {
                                        block17: {
                                            module_46A6472 = module_46A647;
                                            if (string3 != null) break block14;
                                            if (!((Boolean)module_46A6472.invoke102.getValue()).booleanValue()) break block15;
                                            break block17;
                                            try {} catch (Throwable throwable) {
                                                throw Translate.a(throwable);
                                            }
                                        }
                                        module_46A6472 = module_46A647;
                                        if (string3 != null) break block14;
                                        break block18;
                                        try {} catch (Throwable throwable) {
                                            throw Translate.a(throwable);
                                        }
                                    }
                                    if (((String)module_46A6472.string27.getValue()).isBlank()) break block15;
                                    break block19;
                                    try {} catch (Throwable throwable) {
                                        throw Translate.a(throwable);
                                    }
                                }
                                module_46A6472 = module_46A647;
                                if (string3 != null) break block14;
                                break block20;
                                try {} catch (Throwable throwable) {
                                    throw Translate.a(throwable);
                                }
                            }
                            try {
                                block21: {
                                    if (((String)module_46A6472.B.getValue()).isBlank()) break block15;
                                    break block21;
                                    try {} catch (Throwable throwable) {
                                        throw Translate.a(throwable);
                                    }
                                }
                                Translate module_46A6473 = module_46A647;
                                c_A0B64D = module_46A6473.field98(string8, (Language)((Object)((String)((Object)((Language)module_46A6473.string78.getValue())))));
                                break block16;
                            }
                            catch (Throwable throwable) {
                                throw Translate.a(throwable);
                            }
                        }
                        module_46A6472 = module_46A647;
                    }
                    c_A0B64D = module_46A6472.invoke27(string8, (Language)((Object)((String)((Object)((Language)module_46A647.string78.getValue())))));
                }
                Rusherhack$106 c_A0B64D2 = c_A0B64D;
                StringBuilder stringBuilder = new StringBuilder();
                StringBuilder stringBuilder2 = stringBuilder;
                stringBuilder.append(string);
                stringBuilder2.append(c_A0B64D2.field563);
                RusherHackAPI.schedule(() -> {
                    long l = a ^ 0x205DB04033EEL;
                    Translate module_46A647 = object2;
                    Object object2 = stringBuilder2;
                    Object object3 = stringBuilder2 = module_46A647;
                    ((Translate)object3).field176.set((3 & 5) != 0);
                    Globals.mc.field_1724.field_3944.method_45730(((StringBuilder)object2).toString());
                    ((Translate)object3).field176.set((3 ^ 3) != 0);
                });
                return;
            }
            catch (Throwable throwable) {
                long unused0 = 0x1166325B3D16484DL ^ l;
                Object[] objectArray = new Object[2 ^ 3];
                objectArray[2 & 5] = throwable;
                Translate.e("\u00d1", (Object)module_46A647.getLogger(), (Object)RusherhackImpl25.field83("B'u:uup=n9bus'~<i2'!hus'f;t9f!buj0t&f2b"), (Object)objectArray, (long)-8549258541197744224L, (long)l);
                long unused1 = 0x3CA66F9930529B00L ^ l;
                RusherHackAPI.getNotificationManager().error(RenderImpl4.invoke117("<enc:382d820>"));
                RusherHackAPI.schedule(() -> {
                    long l = a ^ 0x4276E0273CC0L;
                    Translate module_46A647 = object2;
                    Object object2 = string8;
                    Object object3 = string8 = module_46A647;
                    ((Translate)object3).field176.set(3 >> 1);
                    Globals.mc.field_1724.field_3944.method_45730((String)object2);
                    ((Translate)object3).field176.set((3 ^ 3) != 0);
                });
                return;
            }
        });
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Subscribe
    private void field495(EventAddChat eventAddChat) {
        CallSite callSite;
        Object object;
        CallSite callSite2;
        AtomicReference<CallSite> atomicReference;
        Translate module_46A647;
        long l;
        block42: {
            block43: {
                CallSite callSite3;
                CallSite callSite4;
                CallSite callSite5;
                block41: {
                    CallSite callSite6;
                    block39: {
                        block40: {
                            Object object2;
                            block37: {
                                block38: {
                                    block35: {
                                        block36: {
                                            block34: {
                                                CallSite callSite7;
                                                block33: {
                                                    l = a ^ 0x5524B13ABEC3L;
                                                    callSite5 = Translate.e("\u00e6", (long)-6529794647261871026L, (long)l);
                                                    module_46A647 = this;
                                                    try {
                                                        try {
                                                            callSite7 = Translate.e("\u00d1", (Object)((Boolean)((Object)Translate.e("\u00d1", (Object)Translate.e("\u00e9", (Object)module_46A647, (long)-6529150886917088595L, (long)l), (long)-6526716531164553944L, (long)l))), (long)-6531273637637157344L, (long)l);
                                                            if (callSite5 != null) break block33;
                                                            if (callSite7 == false) return;
                                                        }
                                                        catch (class_151 class_1512) {
                                                            throw Translate.e("\u00e6", (Object)class_1512, (long)-6526839129551747434L, (long)l);
                                                        }
                                                        callSite7 = Translate.e("\u00e9", (Object)module_46A647, (long)-6531094530669575955L, (long)l);
                                                    }
                                                    catch (class_151 class_1513) {
                                                        throw Translate.e("\u00e6", (Object)class_1513, (long)-6526839129551747434L, (long)l);
                                                    }
                                                }
                                                if (callSite7 != false) {
                                                    return;
                                                }
                                                atomicReference = new AtomicReference<CallSite>(Translate.e("\u00d1", (Object)eventAddChat, (long)-6533908504917786835L, (long)l));
                                                callSite2 = Translate.e("\u00e6", (Object)Translate.e("\u00d1", (Object)((class_2561)((Object)Translate.e("\u00d1", atomicReference, (long)-6533732824648877349L, (long)l))), (long)-6528443245345651012L, (long)l), (long)-6529576322807125264L, (long)l);
                                                object2 = this = Translate.e("\u00e6", (Object)callSite2, (boolean)(5 >> 2), (long)-6528875684637796836L, (long)l);
                                                try {
                                                    if (callSite5 != null) break block34;
                                                    if (object2 == null) return;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw Translate.e("\u00e6", (Object)class_1514, (long)-6526839129551747434L, (long)l);
                                                }
                                                object2 = this;
                                            }
                                            try {
                                                try {
                                                    if (callSite5 != null) break block35;
                                                    if (Translate.e("\u00d1", (Object)object2, (long)-6526440829736133863L, (long)l) != null) break block36;
                                                    return;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw Translate.e("\u00e6", (Object)class_1515, (long)-6526839129551747434L, (long)l);
                                                }
                                            }
                                            catch (class_151 class_1516) {
                                                throw Translate.e("\u00e6", (Object)class_1516, (long)-6526839129551747434L, (long)l);
                                            }
                                        }
                                        object2 = this;
                                    }
                                    try {
                                        try {
                                            if (callSite5 != null) break block37;
                                            if (!(object2 instanceof PlayerMessage$Whisper)) break block38;
                                        }
                                        catch (class_151 class_1517) {
                                            throw Translate.e("\u00e6", (Object)class_1517, (long)-6526839129551747434L, (long)l);
                                        }
                                        object2 = (PlayerMessage$Whisper)this;
                                        if (callSite5 != null) break block37;
                                    }
                                    catch (class_151 class_1518) {
                                        throw Translate.e("\u00e6", (Object)class_1518, (long)-6526839129551747434L, (long)l);
                                    }
                                    object = object2;
                                    try {
                                        if (Translate.e("\u00d1", (Object)((Boolean)((Object)Translate.e("\u00d1", (Object)Translate.e("\u00e9", (Object)module_46A647, (long)-6530061459911153481L, (long)l), (long)-6526716531164553944L, (long)l))), (long)-6531273637637157344L, (long)l) == false) {
                                            return;
                                        }
                                    }
                                    catch (class_151 class_1519) {
                                        throw Translate.e("\u00e6", (Object)class_1519, (long)-6526839129551747434L, (long)l);
                                    }
                                }
                                object2 = this;
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            callSite6 = Translate.e("\u00d1", (Object)object2, (long)-6526440829736133863L, (long)l);
                                            if (callSite5 != null) break block39;
                                            if (callSite6 == null) break block40;
                                        }
                                        catch (class_151 class_15110) {
                                            throw Translate.e("\u00e6", (Object)class_15110, (long)-6526839129551747434L, (long)l);
                                        }
                                        callSite4 = Translate.e("\u00d1", (Object)this, (long)-6526440829736133863L, (long)l);
                                        callSite3 = Translate.e("\u00d1", (Object)Translate.e("\u00d1", (Object)Translate.e("\u00da", (long)-6521385447701029517L, (long)l), (long)-6532531350510702141L, (long)l), (long)-6523451688216276239L, (long)l);
                                        if (callSite5 != null) break block41;
                                    }
                                    catch (class_151 class_15111) {
                                        throw Translate.e("\u00e6", (Object)class_15111, (long)-6526839129551747434L, (long)l);
                                    }
                                    if (Translate.e("\u00d1", (Object)callSite4, (Object)callSite3, (long)-6528564901121026016L, (long)l) == false) break block40;
                                    return;
                                }
                                catch (class_151 class_15112) {
                                    throw Translate.e("\u00e6", (Object)class_15112, (long)-6526839129551747434L, (long)l);
                                }
                            }
                            catch (class_151 class_15113) {
                                throw Translate.e("\u00e6", (Object)class_15113, (long)-6526839129551747434L, (long)l);
                            }
                        }
                        callSite6 = Translate.e("\u00d1", (Object)this, (long)-6529633314327396008L, (long)l);
                    }
                    callSite3 = callSite6;
                    callSite4 = callSite6;
                }
                object = callSite3;
                try {
                    try {
                        callSite = Translate.e("\u00d1", (Object)callSite4, (long)-6534709576492571087L, (long)l);
                        if (callSite5 != null) break block42;
                        if (callSite > 2) break block43;
                        return;
                    }
                    catch (class_151 class_15114) {
                        throw Translate.e("\u00e6", (Object)class_15114, (long)-6526839129551747434L, (long)l);
                    }
                }
                catch (class_151 class_15115) {
                    throw Translate.e("\u00e6", (Object)class_15115, (long)-6526839129551747434L, (long)l);
                }
            }
            callSite = Translate.e("\u00d1", (Object)((Boolean)((Object)Translate.e("\u00d1", (Object)Translate.e("\u00e9", (Object)module_46A647, (long)-6530735827056995332L, (long)l), (long)-6526716531164553944L, (long)l))), (long)-6531273637637157344L, (long)l);
        }
        try {
            if (callSite == false) {
                Translate.e("\u00d1", (Object)eventAddChat, (boolean)(3 >> 1), (long)-6529181504198387915L, (long)l);
            }
        }
        catch (class_151 class_15116) {
            throw Translate.e("\u00e6", (Object)class_15116, (long)-6526839129551747434L, (long)l);
        }
        Translate.e("\u00d1", (Object)Translate.e("\u00da", (long)-6533844518285283712L, (long)l), () -> module_46A647.lambda$onChatReceive$6((String)object, (String)((Object)callSite2), (PlayerMessage)this, atomicReference), (long)-6528188304657632022L, (long)l);
    }

    /*
     * Loose catch block
     */
    public Translate() {
        super(RusherhackImpl25.field83("S'f;t9f!b"), RenderImpl4.invoke117("Translates messages in chat"), ModuleCategory.CHAT);
        long l = a ^ 0x256F33708CFFL;
        Translate module_46A647 = object2;
        long unused0 = 0x703604C93537DAB0L ^ l;
        long unused1 = 0x4BA54C076583DF03L ^ l;
        Translate module_46A6472 = module_46A647;
        long unused2 = 0x48497B8D368F0570L ^ l;
        long unused3 = 0x17D136537D5E78BEL ^ l;
        module_46A6472.method27 = new ModeSetting(RusherhackImpl25.field83("<enc:2be71a78>"), RenderImpl4.invoke117("<enc:7497471b>"), null, (INamed[])new Language[2 & 5]);
        Translate module_46A6473 = module_46A647;
        Translate module_46A6474 = module_46A647;
        long unused4 = 0x33BA2FA110D80479L ^ l;
        long unused5 = 0x4B0D8E42701F72AEL ^ l;
        module_46A6474.field534 = new BooleanSetting(RusherhackImpl25.field83("<enc:6141c271>"), RenderImpl4.invoke117("<enc:de58d71>"), 5 >> 2);
        Translate module_46A6475 = module_46A647;
        long unused6 = 0x38E6DD5250EB69A9L ^ l;
        long unused7 = 0x6A26EDC3E0511EC8L ^ l;
        module_46A6473.field497 = new BooleanSetting(RusherhackImpl25.field83("T0i1n;`"), RenderImpl4.invoke117("<enc:1ec2726f>"), (3 & 4) != 0);
        Translate module_46A6476 = module_46A647;
        long unused8 = 0xBAFEEBFCB30791DL ^ l;
        module_46A6475.field347 = new BooleanSetting(RusherhackImpl25.field83("<enc:50235133>"), 5 >> 2);
        Translate module_46A6477 = module_46A647;
        long unused9 = 0x69EE3D96A178CBACL ^ l;
        long unused10 = 0x10A1E2CE94E53E66L ^ l;
        module_46A6473.string78 = new ModeSetting(RenderImpl4.invoke117("<enc:3f1e530c>"), RusherhackImpl25.field83("S=buk4i2r4`0'!hut0i1',h uuj0t&f2b&'4t"), null, (INamed[])new Language[5 >> 3]);
        String string = Spammer.i();
        Translate module_46A6478 = module_46A647;
        Translate module_46A6479 = module_46A647;
        long unused11 = 0x4841F6F541708410L ^ l;
        long unused12 = 0x4B2525F338F568B2L ^ l;
        module_46A6479.field237 = new BooleanSetting(RenderImpl4.invoke117("<enc:1e31cf9b>"), RusherhackImpl25.field83("<enc:13ed9738>"), (3 ^ 3) != 0);
        Translate module_46A64710 = module_46A647;
        long unused13 = 0x690833D3B6148E72L ^ l;
        module_46A6478.string160 = new BooleanSetting(RenderImpl4.invoke117("<enc:598de6bf>"), 3 >> 1);
        Translate module_46A64711 = module_46A647;
        long unused14 = 0xD67BA81E9015FE2L ^ l;
        module_46A64710.field174 = new BooleanSetting(RusherhackImpl25.field83("<enc:144658b1>"), (3 & 5) != 0);
        Translate module_46A64712 = module_46A647;
        long unused15 = 0x763080C466803345L ^ l;
        long unused16 = 0x46B306D5A0579FCAL ^ l;
        module_46A6478.invoke102 = new BooleanSetting(RenderImpl4.invoke117("<enc:49b00b5>"), RusherhackImpl25.field83("<enc:7b301349>"), 5 >> 3);
        Translate module_46A64713 = module_46A647;
        long unused17 = 0x81CE7AE5E38A7D2L ^ l;
        long unused18 = 0x1282E478A8F57227L ^ l;
        long unused19 = 0x621976B82DA06DD0L ^ l;
        module_46A6478.string27 = new StringSetting(RenderImpl4.invoke117("M'T"), RusherhackImpl25.field83("<enc:4dbeba8e>"), RenderImpl4.invoke117("<enc:6b1be058>"));
        Translate module_46A64714 = module_46A647;
        long unused20 = 0x2C5FA9D9F3C32BAFL ^ l;
        long unused21 = 0x3A94FD8B258F8D09L ^ l;
        long unused22 = 0x434901736D70A0A3L ^ l;
        module_46A6478.B = new StringSetting(RusherhackImpl25.field83("S:l0i"), RenderImpl4.invoke117("<enc:37d9db26>"), RusherhackImpl25.field83("4e6cd5f3"));
        Translate module_46A64715 = module_46A647;
        module_46A647.field176 = new AtomicBoolean((3 ^ 3) != 0);
        module_46A647.field175 = 3 >> 2;
        Setting[] settingArray = new Setting[2];
        settingArray[3 >> 2] = module_46A647.field347;
        settingArray[3 >> 1] = module_46A647.string78;
        Translate.e("\u00d1", (Object)module_46A647.field497, (Object)settingArray, (long)-7538272317897505566L, (long)l);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[5 >> 3] = module_46A647.string160;
        settingArray2[4 ^ 5] = module_46A647.field174;
        Translate.e("\u00d1", (Object)module_46A647.field237, (Object)settingArray2, (long)-7538272317897505566L, (long)l);
        String string2 = string;
        Setting[] settingArray3 = new Setting[2];
        settingArray3[3 ^ 3] = module_46A647.string27;
        settingArray3[5 >> 2] = module_46A647.B;
        Translate.e("\u00d1", (Object)module_46A647.invoke102, (Object)settingArray3, (long)-7538272317897505566L, (long)l);
        Setting[] settingArray4 = new Setting[5];
        settingArray4[3 >> 2] = module_46A647.method27;
        settingArray4[5 >> 2] = module_46A647.field497;
        settingArray4[2] = module_46A647.field237;
        settingArray4[3] = module_46A647.field534;
        settingArray4[4] = module_46A647.invoke102;
        Translate.e("\u00d1", (Object)module_46A647, (Object)settingArray4, (long)-7536621014793457141L, (long)l);
        try {
            ModeSetting<Language> modeSetting;
            block7: {
                long unused23 = 0x7999C719F281F04AL ^ l;
                JsonObject jsonObject = (JsonObject)WebUtils.sendGetRequest(URI.create(RenderImpl4.invoke117("<enc:4c882ccf>")), (URI)((Object)WebUtils.ofJson(JsonObject.class))).body();
                Iterator iterator = jsonObject.entrySet().iterator();
                while (true) {
                    Object object;
                    block8: {
                        if (!iterator.hasNext()) break;
                        Object object2 = (Map.Entry)iterator.next();
                        object2 = new Language((String)object2.getKey(), ((JsonElement)object2.getValue()).getAsString());
                        modeSetting = module_46A647.method27;
                        if (string2 != null) break block7;
                        try {
                            block9: {
                                object = object2;
                                if (string2 != null) break block8;
                                break block9;
                                try {} catch (Throwable throwable) {
                                    throw Translate.a(throwable);
                                }
                            }
                            Object object3 = object2;
                            modeSetting.addOption((Language)object);
                            module_46A647.string78.addOption((Language)object3);
                            if (!((Language)object3).getLocale().getLanguage().equalsIgnoreCase(Locale.getDefault().getLanguage())) continue;
                        }
                        catch (Throwable throwable) {
                            throw Translate.a(throwable);
                        }
                        Translate module_46A64716 = module_46A647;
                        module_46A64716.method27.setValue((Language)object2);
                        modeSetting = module_46A64716.string78;
                        object = object2;
                    }
                    modeSetting.setValue((Language)object);
                }
                module_46A647.method27.sort(Comparator.comparing(Language::getDisplayName));
                modeSetting = module_46A647.string78;
            }
            modeSetting.sort(Comparator.comparing(Language::getDisplayName));
            return;
        }
        catch (Throwable throwable) {
            long unused24 = 0x2AC1C7D220F17FBBL ^ l;
            Object[] objectArray = new Object[3 >> 1];
            objectArray[3 ^ 3] = throwable;
            Translate.e("\u00d1", (Object)module_46A647.getLogger(), (Object)RusherhackImpl25.field83("<enc:745a951a>"), (Object)objectArray, (long)-7541667746272101972L, (long)l);
            return;
        }
    }

// [decompilation] body replaced: obfuscated control flow
    private /* synthetic */ void lambda$onChatReceive$6(String var1_1, String var2_2, PlayerMessage var3_3, AtomicReference var4_4) {
        block45: {
            block39: {
                var5_5 = Translate.a ^ 63472330583629L;
                var7_6 = Spammer.i();
                v0 = this;
                var1_1 = v0;
                try {
                    block44: {
                        block42: {
                            block43: {
                                block41: {
                                    block40: {
                                        block37: {
                                            block38: {
                                                block36: {
                                                    block34: {
                                                        block35: {
                                                            block49: {
                                                                block48: {
                                                                    block47: {
                                                                        block46: {
                                                                            v1 = var1_1;
                                                                            if (var7_6 != null) break block34;
                                                                            if (!((Boolean)v1.invoke102.getValue()).booleanValue()) break block35;
                                                                            break block46;
                                                                            try {} catch (Throwable v2) {
                                                                                throw Translate.a(v2);
                                                                            }
                                                                        }
                                                                        v1 = var1_1;
                                                                        if (var7_6 != null) break block34;
                                                                        break block47;
                                                                        try {} catch (Throwable v3) {
                                                                            throw Translate.a(v3);
                                                                        }
                                                                    }
                                                                    if (((String)v1.string27.getValue()).isBlank()) break block35;
                                                                    break block48;
                                                                    try {} catch (Throwable v4) {
                                                                        throw Translate.a(v4);
                                                                    }
                                                                }
                                                                v1 = var1_1;
                                                                if (var7_6 != null) break block34;
                                                                break block49;
                                                                try {} catch (Throwable v5) {
                                                                    throw Translate.a(v5);
                                                                }
                                                            }
                                                            try {
                                                                block50: {
                                                                    if (((String)v1.B.getValue()).isBlank()) break block35;
                                                                    break block50;
                                                                    try {} catch (Throwable v6) {
                                                                        throw Translate.a(v6);
                                                                    }
                                                                }
                                                                v7 = var1_1;
                                                                v8 = v7.field98((String)this, (Language)((String)((Language)v7.method27.getValue())));
                                                                break block36;
                                                            }
                                                            catch (Throwable v9) {
                                                                throw Translate.a(v9);
                                                            }
                                                        }
                                                        v1 = var1_1;
                                                    }
                                                    v8 = v1.invoke27((String)this, (Language)((String)((Language)var1_1.method27.getValue())));
                                                }
                                                var8_7 = v8;
                                                v10 = var8_7.invoke116.equalsIgnoreCase(((Language)var1_1.method27.getValue()).getLocale().getLanguage());
                                                if (var7_6 != null) break block37;
                                                try {
                                                    block51: {
                                                        if (!v10) break block38;
                                                        break block51;
                                                        try {} catch (Throwable v11) {
                                                            throw Translate.a(v11);
                                                        }
                                                    }
                                                    if (!((Boolean)var1_1.field174.getValue()).booleanValue()) break block39;
                                                }
                                                catch (Throwable v12) {
                                                    throw Translate.a(v12);
                                                }
                                                return;
                                            }
                                            v10 = this.equalsIgnoreCase(var8_7.field563);
                                        }
                                        if (var7_6 != null) break block40;
                                        try {
                                            block52: {
                                                if (!v10) break block41;
                                                break block52;
                                                try {} catch (Throwable v13) {
                                                    throw Translate.a(v13);
                                                }
                                            }
                                            v10 = (Boolean)var1_1.field174.getValue();
                                        }
                                        catch (Throwable v14) {
                                            throw Translate.a(v14);
                                        }
                                    }
                                    if (v10) {
                                        return;
                                    }
                                    break block39;
                                }
                                var9_9 = Translate.e("\u00d1", (Object)class_2583.field_24360.method_10977(class_124.field_1061), (Object)new class_2568.class_10613(class_2561.method_43470("Translated from: " + var8_7.invoke116).method_27692(class_124.field_1060)), (long)-5340349912150433750L, (long)var5_5);
                                var10_10 = class_2561.method_43470(RenderImpl4.invoke117("<enc:79bcaf78>"));
                                var10_10.method_27696((class_2583)var9_9);
                                v15 = var2_2;
                                v16 = (Boolean)var1_1.string160.getValue();
                                if (var7_6 != null) break block42;
                                try {
                                    block53: {
                                        if (!v16) break block43;
                                        break block53;
                                        try {} catch (Throwable v17) {
                                            throw Translate.a(v17);
                                        }
                                    }
                                    this.method_10852(var10_10);
                                }
                                catch (Throwable v18) {
                                    throw Translate.a(v18);
                                }
                            }
                            try {
                                this.method_27693(var8_7.field563);
                                if (var7_6 != null) break block44;
                                v16 = var3_3 instanceof PlayerMessage$Whisper;
                            }
                            catch (Throwable v19) {
                                throw Translate.a(v19);
                            }
                        }
                        try {
                            if (!v16) {}
                            v20 = this;
                            v20.method_10862(v20.method_10866().method_10977(class_124.field_1076));
                        }
                        catch (Throwable v21) {
                            throw Translate.a(v21);
                        }
lbl241:
                        // 2 sources

                        var4_4.set(this);
                    }
                    v22 = var1_1;
                    break block45;
                }
                catch (Throwable var8_8) {
                    try {
                        v23 = new Object[3 >> 1];
                        v23[3 & 4] = var8_8;
                        Translate.e("\u00d1", (Object)var1_1.getLogger(), (Object)RusherhackImpl25.field83("B'u:uup=n9bus'~<i2'!hus'f;t9f!buj0t&f2b"), (Object)v23, (long)-5340000385670505698L, (long)var5_5);
                        RusherHackAPI.getNotificationManager().error(RenderImpl4.invoke117("<enc:170738c0>"));
                        if (((Boolean)var1_1.field174.getValue()).booleanValue()) {
                            return;
                        }
                    }
                    catch (Throwable v24) {
                        throw Translate.a(v24);
                    }
                }
            }
            v22 = var1_1;
        }
        v22.field175 = true;
        Globals.mc.field_1705.method_1743().method_1812((class_2561)var4_4.get());
        var1_1.field175 = 3 ^ 3;
    }

    private Rusherhack$106 invoke27(String string, Language iNamed) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Translate.a = RusherhackImpl47.a(1103362624924160342L, 6034260387577945645L, MethodHandles.lookup().lookupClass()).a(119171960759928L);
                        Translate.j = new Object[210];
                        Translate.k = new String[210];
                        Translate.b();
                        Translate.e = new HashMap<K, V>(13);
                        var11 = Translate.a ^ 34888379503297L;
                        var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            v2 = v2;
                            v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[55];
                        var18_4 = 0;
                        var17_5 = "\u00db\u00a2*`)\u001e\u00d3W\u00bb\u0094\u00c9I\u0007\"\u00fc\u00b4\u00cc\u00a4\u009b\u00cfx\u008d!\u00e7\u00b7\u00b9\"\u00ceA\u0089\u00d2\u0092f\u00ef\r\u00ec\u0015\u00b1t\u00bb\u00c5\u00fb)m\u00d9\fD\u000f\u00f3\u00a6^[\u00d1\u00bd\u0014\u00b3\u00fa\u0080L\u00b1O\u000b\u00b5-\u00ce1~[\u0083u\u00a8{ ~\u00bb\u0096\u0085\u00d7{\u00a4a\u00b2IofB\u008d\u00fc\u00b3l\u009d\u00be\u0095\u00ec\u00c7M\u009a\u00b6\u00e4g\u001d\u009e\u00e1\u00f4\u0003H3\u009e$`\u00e2i\u0004\u00b1O\u00bf\u001f\u008c\u009299\u00c11]3\u00a5?\u00c3A@\u00e7\u00fd7\u00f8uU2VX\u0006\u00e6m\u00c7;l\u001cr\u0081\u00bd\u0093u_'\u00d8w_d\u0011\r\u0090N\u00ef(B\u009aD\u00de\u008a\u00e9\u0010\u009c\u00b3\u00e3\u0091FB\u00c4\u00c8\u0010W*\u00b5\u00bf\u00f4\u00ca{\u00a9`\u00f8\u00d8\u0085\u0004\n\u00dem\u0018\u009f\u0010/\u00f9\u00aa\u00d0e\"\u00f3\u00e8\u00a5\u00a5s\u0091%\u001b\u00e6\u00e8\u0019\u0001\u008f\u00a8\u00cc\u0002(\u00eb\u00c1\u0016\u00b5=\u00b2\u00e5\u00be\u0019N\u0091\u00d8\u0013kf\u00cd\u000eF\u00f6\u001d\u00d1\u0014o\u00e6\u00ef\u0017\u00few\u00c8mx'\u0016\u00bd\u00de@\u00e4sJ\r i\u0095\u00df\u00eeE\u00f4\fA\u00e2\u0081\u0098\u00eb\u000f\u0092\u0018\f\u0005}ZL\u00bb\u0084\u0099\u009bc\u00fe\u00b1\u00d5\u0083)E\u00fa\u0018\u0017\u00b6\u00dc\f\u0002\u00d5L\u00a6|\u00f7\u0095\u00dc\u00d2\u00f4\u008f?mgp\u0019\u00c47\u0001\u00cc\u0010b\u00e8oxx\u000f\u008e\u00ab\u0087M\u001c,)I\u0015\u00d2 \u0005\u009a\u001d\u0012\u00e6L\u0091\n\u00ebF\u0085\u0002\u00e0\u00a6/\u00d4K@\u00b4^5\u0012\u007f\u00caFz/D\u00e9\u00b3[A \u00d6\u0093\u0013\u0004\u00cfz\u0083\u0011\u00d0m\\\u0092\u007f)x\u0018\u00bd\u00bc\u00dd\u00a7\u00a6\u0085Y\u00e0\u008e7=\u0081\u0088z\u00cd\u0016\u0010\u00f0\u0080\u00b5KsY[[ba\u0098\u001e>>\u0083\u00a2 8<\u00d8\u00ee\u000b\u00b6\u000eD\u001d\u00c1\u0010H\u00d6\u00a5tc\u00cc\u00fd\f\u0094&\u0090%\u00d0}\u00bb\u00aeZ\u00c9\u0096\u00f2\u0002\u0010\u00faL\u00c1\u0007x\u00c5/\u00a7\u0016\u00d8\u00c2\u00af\u00171\u00e9C \u00be\u00da\u0093\u00c5\u0010~Q\u00b3\u00b7\u0017\u00a0\u00eb\u00ae\u00f5a\u0015\u009cc\u00d2P\u00fb\u0005i\u00aa\u00b0C\u00bbZ\u001c]\u00c2B\u0010\u00ba\u00e9\u00c1/x\u00c6O\u00cfA6un<d\u00c2|0\u00b4\u00b6=b\u00d9\u00e9\u00a7\u008d\u008aZ\u0019E\u00b3*]D\u00bf{\u00dev\u00b0\u008e#\u0015]\u00e5\u00f9\u00f8\u00fa\u000e\u00d6\u00b1\u0095\u00c9\u001c\u00db\u00e7Z\u00d1\u00f3\u00e2\u00e9\u00f9\u00f8mW\u00c6tP\u00da\u00a0\u00ef\u00cdc\u0000\t\u00ff\u0082\u00d1\u00b0\u00c7\u00fc\u0090B\u00ba\u009a\u00c5\u00e7>\u00be\u0010m\u001aZ\u0081E\u000e\u00ae0\u0006\u00c2j\u001c\u001b\u00e6\u00a4\u00e2\u00a4Uh\u00af\u001c[nA#\u0001\u00e2&\u0000\u0096\u00daU\u00ce\u009fA\u00aa7\u00be\u00ca\u00c76v\u0080\r\u001f\u000bp<\u0018\u009e\u000b\u00eb4!\u00cdE<\u00a5\u0018\u00d5^\u00a3m~\u00eb\u001b\u0089\u00ac\u000b\u00a4\u00ef\u00fc5l\u00ad\u000e\u00cf\u0092\u008c\u00acz\u00c3J8\u00c44\u00c5\u00b7\u00cf\u00f5T\u00d9Z\t\u00f8\u0018y\u00b4GjD/\u0091^\u00c4\u00d7H\u00cax\u00bbO\u00afq\u00d4,\u0084\b\u00c6\u00d9Bl\u0006\u00cdgbn\u0094\u00968\u00c3HZd\u001d,\"\u00a8&~\u00a2\u0010\u00b4^!\u00ad\u00e0\b\u00d3A\u00bcB\u00bff\u00a7i\u00fa\u0019\u0010\u00ec\u00a0\u00c4\\\u00cd\u00dc\u00b0g{\u0003\u0096O\u0089\u0011\u00e7_0\u0001\u00ff}<S\u00f8\u00df\u00be\u00be\u008b :\u00ebE\u0011\u00bb\u00bc\u0089P\u0015\u0096\u00bf\u00bbj\u0001\u00a1\u008f\u00b7\u00bf\u0097\u00f7R8\u00ef\u00ff\u00f2%\u00af\u00ec(\u00c1U:\u00a1p\u00b2\u008288%\u009e\u00e1\u00fc\u00c80\u00bbr\u0090\u00d6\u00fb\u001ed\u00fb\u00b5\u00d3\u00f9D\u00f3\u0006\\\u00f0\u00b5\u00dd\u00bf\u00da\u00e8\u00b9\u00edC\u00d7\u00db\u000e\u0014L\u00857!\u00ff<\u00f6P\u008e\rmw\u00c1\u00a9\u008b\u00b2&\u00e2\u0015\u00ae\u0091\u00f7 \u00b0\u00ed\u0017\u00cb\u00f4\u00e0=\u00afb\u0000x`\u000e\u008e\u00ee\u0080\u00de\u00b0L\u008eG\u001dB\u009d\u0019Ex\u0080P\\SF8\u00bf{\u00a8\u00b9\u0007\n\u00c2\u00ca^\u00c6\u00a4\u00abm\u0082\u0092\u001d\u00e84w\u0004}\u009d*\u0018\u00e2h\u0094\u00e0\u00f4I\u00e3\u00e8RlL\u00c1\u00a1v\u0099\u00eb\u00ef\u00ed\u00ec\u00cb\u00d0\u00f6\n:j\u0010\u0004So\u0089\b\u00b9(\u00a3\u00de\u00cb\u00ef\u00aez\u00b0#\u001b\u00e4\n;\u00a6\u00f7H\u00c8\u00f4\u009c\u000e$H\u00b1M\u0086\u009f\u0084PG\u00a5Q\u00ee\u00e7\u0098{\u00db\u008e\u00d9W\u001e\u001c \u0099\u00b2\u00e6av\u00da\u00c2\u00c4\u00bc\u00b1\u00b5\u00b4E][\u008c\u00e3\u00a6\u0082\u0015~\u00f0\u00d0\u00be\u0015\t\u0080\u0083\u0003\u0080\u00fa\u00d0\u0010\u00c6\u0017\u00de\u0011\u00b3\u00f1\u00eb\u00ee\u000f\u0003\u00be\u00ab\u00b77y\u00b58sm\u00d1K\u001fB\u00edv\u00e2\f7?\u00e3s\u00ceZ\u0019\u0093\u00eb\u00c1\u00f6XZ\u00a5\u00a0\u00d7b\u00bb2.A\u00c8\u00ac\u00d7\u00ec\u00c4\u00b40\u001a\u0014\u00d7FM\u008c\u00c4;\u0093\u0003\u008b,\u00e88gi\u009e\u00f1H\u00cc,$\u00f0t+\"\u00b2\u00f0KAo\u00ac\u0016K\u001bZ\u009bQ\u001e\u00e0\u00e1\u00fd\n\u00a4?\u0093\u00c30\u008c\u00ff\u00ca\u008c\u0000\u00cb\u0089\u00e0[\u00d6\u00be\u0017\u00d7\u00f6S\u00b9r\u00de\b\u00a2\u00c8\u00d0E\u00dfj'\u00c4q\u0087z\u00ef\u00cf-\u00cej\u00de\u00e6\u00ea\u0013I]O\u0081\u0010NU\u00e4\u00d7\u000e5\u00d8\ng\u00e6\u008e\u00f9\u000f\u001dU\u008c\u0018\u009b_\u001f\u00ec\u008f\rE\u00fc\u0017\u00ef\u008e\u0004\u00d1JQ&\u00f8\u009bHj\u0093\u00d8\u00ceb\u0010\u00a4\ri\u00da\u008d7\r/\u00dbb(\u00a3\u00c4>\u0092\u00a28\u0083m\u0087\u00a2gc\u00de\u0082\u00df n\u009b\u00f7\u0090\u00b2)\u00be\u00ab\u00c2\u00ac\u00cb\u00f2\u00c3\u0091%G\u00b9\u00e6ha\u0082\u00b0\u0016\fi\u0080\u0095n\u0012\f\u00b2{\u00e2\u0017\u00cf\u00c6\u00fd,\u00d1\fs\u008f\u00f3+vW(\u0084N\u00c4\u00ef%i\u00fe\u007f\u0088\u008av\u00d1\u0013\u0089\u00e9\u0093\u009f\\\u0000\u00b2\u0014\u00a4\u00bd\u00ae\u00e8\u00d6\u00ef\u00e1\u00d3\u00ca\u00d4\u0006\u007fH\u00c6\u00cd\u00df\u00e4=\u0002 O\u0019d\u0099V\u0098\u00fc\u009c*\u00ed$/\u00b4r\u00f6R\u00c0\u00c6\u0090\u000e&Z&A\u008drRV\u0094\u00d5\u001f\u00f6(~\u00d0b\u00c3b\n\u00f5\u00b3{\u00cd\u00faD\u00b5g*\u00d0\n\u00aa\u0097\u00ff)9\u00b5\u00bc\u0006\u0086\u00bc\u00cc\u00aeO\u00c7\u009c@srQe\u00b3m@0\u00ce\u00b6\u00bb\u00fc%^\u00f5\u0003\u00fc)\u00c4\u0091\u00c68\u0081\u00b5\u0085\u009a\u00a8\u0080]9\u00cc\u00ae2\u0096\u000fJ\u009a\u00e4\u00adG#Q\u00e6`\u00ef\u0011\u00b6\u0002\u001f\u0005Q\u00d9\u0093\u00ca[\u0083\u0010M\u00f7\u00d6IQ\u00b6:e|\u00ac\u009c\u00d5\u000f^O\b\u0018mZL\u008fD\u0096duEG\u0004a\u0090\u00ec>\u0018\u00f4\u00bc\u00dc\n\u0091\u00ed\u00f4\u00ee \u008a\u00e1\u00e4\u008f\\~\u00d4\u00f2k\u00a2\u00c1\u0011\u0002\u00a3\u00fe\u00e5\u00d7|2\u008a\u00a87\u00a8\u00ecxfR+z\u008f\u00d6X G$\u00c1\u009e\u001cEx\u00fc:et\u00ecZ\u00d1\u00d26K\u00fd\u001a\u009bF\u00ba8\u00fav\u0019F\u00ff}\u00d0\\x\u0018:\u0011\u00f4\u00ff\u00c2\u009aB\u00b7\u00a1r\u00f7\u00c8\u00a2\u00b6\u00ad\u00b5\u0002\u00cb|\u0016E\u00b8\u00b7\u00bc\u0018e\u00bbO@\u00ef\u00d5S\u008f\u001d\u00fdM\u0092Vo8\u0092\u00ce.\u0092b\u00a2\u00b1\u0080&\u0010\u00a5_\u0004_|\u00ab\u00e5h\u009e\u0092\u00a2\u00a1\u0084\u00f4\u00f8\u001d\u0010$h\u0016:\u0085\u00a6[\u00dd\u00b2Uu\u00aa\u00cf..\u0005\u0010\u00ab\u00deo\u00f7\u00cc\u00d9\u00a3G\u00a3\u00fd]\u0096\u001e\u00ed\u001cKP`\u00ca\u0086\u00d1U\u00b7v\u008b\u0006y\u009c\nd\u0011\u00abZs?E\r\u001dhH3\u00cb-\u00d2\u00ce<\u0091CnQ\u0001\"\u00bb\u00f2T\u0090\u00b5vm<\u009a\u00eb\u00db\u0004i\u00f9\u00e9\u008d\u00df\u00c3\u00cf\u00fb\u0011\u00f4G\u0002\u00cb\u00a3\u0088^\u00fa\u00c3\u0012kt\u009bI\fXtE\u00b0q\u00bd\u00ed\u001d\u00baXm*`C\u00cd\u0000\u0000T\u00cc\u00d3A\u00c7\u00c8O\u00d1\u00eey\u00e6\u00b8\u0018k\u0088iz\u00c5\u0093\u00d49\u00abm|\t\u00cb?\u001b\u00c3j\u00e4l?\u009co\u00ac\u00e6\u00cd\u00f1\u00fb\u00c6$K\u00fc\u0093\nVU`\u00b8\u0016\u0091\u0007\u00f4\"K\u00b7\u0093\u0089J\u00d5]2\u00fb\u00fd\u00d7\u00db\u00d1\u00edgC\u0004#\u0096\u00b4O:gW\u00d3\u00d4@y5 \u00d7\u001dY>\u000e\u00ac\u00b8%[N\u008btO)\u0084t\u00b4/b\u00fcG\\\u00dc\u0015\u00f7\u008b\u00fc\u00f3'\u0092jN\u00d7}%\u001cv\u0085\u00a1\u009e\u0002\u0088x\u00fcb\u00d7\u00a3\u00c3Z\u00ea\u00c6d\u0015\u00dd\r5s\u00af\u00d8\u00cb3(\u007fAA'\u009f\u00ab\u001at\u00c2\u00cd\u00bf\u00bb4\u00c6/\u00c4\u008e6d\u0089\\0,c\u00ff\u009eC\u00c8iQ\u00a9\u00a3\u00e3\u00ceH\u00d5\u009e\u00834\u001c(\u00fd\u00ec\f\u0090\u00cb-X{t8\u0001\rH\u00a1\u00ba\u008b-\u0002B6h\u0089\u0002\u00bcE\u0000\u00b1\u000b\u0083\u00f7\u0098d\u0002\u00a8\u00e9TYQ\u00c1&";
                        var19_6 = "\u00db\u00a2*`)\u001e\u00d3W\u00bb\u0094\u00c9I\u0007\"\u00fc\u00b4\u00cc\u00a4\u009b\u00cfx\u008d!\u00e7\u00b7\u00b9\"\u00ceA\u0089\u00d2\u0092f\u00ef\r\u00ec\u0015\u00b1t\u00bb\u00c5\u00fb)m\u00d9\fD\u000f\u00f3\u00a6^[\u00d1\u00bd\u0014\u00b3\u00fa\u0080L\u00b1O\u000b\u00b5-\u00ce1~[\u0083u\u00a8{ ~\u00bb\u0096\u0085\u00d7{\u00a4a\u00b2IofB\u008d\u00fc\u00b3l\u009d\u00be\u0095\u00ec\u00c7M\u009a\u00b6\u00e4g\u001d\u009e\u00e1\u00f4\u0003H3\u009e$`\u00e2i\u0004\u00b1O\u00bf\u001f\u008c\u009299\u00c11]3\u00a5?\u00c3A@\u00e7\u00fd7\u00f8uU2VX\u0006\u00e6m\u00c7;l\u001cr\u0081\u00bd\u0093u_'\u00d8w_d\u0011\r\u0090N\u00ef(B\u009aD\u00de\u008a\u00e9\u0010\u009c\u00b3\u00e3\u0091FB\u00c4\u00c8\u0010W*\u00b5\u00bf\u00f4\u00ca{\u00a9`\u00f8\u00d8\u0085\u0004\n\u00dem\u0018\u009f\u0010/\u00f9\u00aa\u00d0e\"\u00f3\u00e8\u00a5\u00a5s\u0091%\u001b\u00e6\u00e8\u0019\u0001\u008f\u00a8\u00cc\u0002(\u00eb\u00c1\u0016\u00b5=\u00b2\u00e5\u00be\u0019N\u0091\u00d8\u0013kf\u00cd\u000eF\u00f6\u001d\u00d1\u0014o\u00e6\u00ef\u0017\u00few\u00c8mx'\u0016\u00bd\u00de@\u00e4sJ\r i\u0095\u00df\u00eeE\u00f4\fA\u00e2\u0081\u0098\u00eb\u000f\u0092\u0018\f\u0005}ZL\u00bb\u0084\u0099\u009bc\u00fe\u00b1\u00d5\u0083)E\u00fa\u0018\u0017\u00b6\u00dc\f\u0002\u00d5L\u00a6|\u00f7\u0095\u00dc\u00d2\u00f4\u008f?mgp\u0019\u00c47\u0001\u00cc\u0010b\u00e8oxx\u000f\u008e\u00ab\u0087M\u001c,)I\u0015\u00d2 \u0005\u009a\u001d\u0012\u00e6L\u0091\n\u00ebF\u0085\u0002\u00e0\u00a6/\u00d4K@\u00b4^5\u0012\u007f\u00caFz/D\u00e9\u00b3[A \u00d6\u0093\u0013\u0004\u00cfz\u0083\u0011\u00d0m\\\u0092\u007f)x\u0018\u00bd\u00bc\u00dd\u00a7\u00a6\u0085Y\u00e0\u008e7=\u0081\u0088z\u00cd\u0016\u0010\u00f0\u0080\u00b5KsY[[ba\u0098\u001e>>\u0083\u00a2 8<\u00d8\u00ee\u000b\u00b6\u000eD\u001d\u00c1\u0010H\u00d6\u00a5tc\u00cc\u00fd\f\u0094&\u0090%\u00d0}\u00bb\u00aeZ\u00c9\u0096\u00f2\u0002\u0010\u00faL\u00c1\u0007x\u00c5/\u00a7\u0016\u00d8\u00c2\u00af\u00171\u00e9C \u00be\u00da\u0093\u00c5\u0010~Q\u00b3\u00b7\u0017\u00a0\u00eb\u00ae\u00f5a\u0015\u009cc\u00d2P\u00fb\u0005i\u00aa\u00b0C\u00bbZ\u001c]\u00c2B\u0010\u00ba\u00e9\u00c1/x\u00c6O\u00cfA6un<d\u00c2|0\u00b4\u00b6=b\u00d9\u00e9\u00a7\u008d\u008aZ\u0019E\u00b3*]D\u00bf{\u00dev\u00b0\u008e#\u0015]\u00e5\u00f9\u00f8\u00fa\u000e\u00d6\u00b1\u0095\u00c9\u001c\u00db\u00e7Z\u00d1\u00f3\u00e2\u00e9\u00f9\u00f8mW\u00c6tP\u00da\u00a0\u00ef\u00cdc\u0000\t\u00ff\u0082\u00d1\u00b0\u00c7\u00fc\u0090B\u00ba\u009a\u00c5\u00e7>\u00be\u0010m\u001aZ\u0081E\u000e\u00ae0\u0006\u00c2j\u001c\u001b\u00e6\u00a4\u00e2\u00a4Uh\u00af\u001c[nA#\u0001\u00e2&\u0000\u0096\u00daU\u00ce\u009fA\u00aa7\u00be\u00ca\u00c76v\u0080\r\u001f\u000bp<\u0018\u009e\u000b\u00eb4!\u00cdE<\u00a5\u0018\u00d5^\u00a3m~\u00eb\u001b\u0089\u00ac\u000b\u00a4\u00ef\u00fc5l\u00ad\u000e\u00cf\u0092\u008c\u00acz\u00c3J8\u00c44\u00c5\u00b7\u00cf\u00f5T\u00d9Z\t\u00f8\u0018y\u00b4GjD/\u0091^\u00c4\u00d7H\u00cax\u00bbO\u00afq\u00d4,\u0084\b\u00c6\u00d9Bl\u0006\u00cdgbn\u0094\u00968\u00c3HZd\u001d,\"\u00a8&~\u00a2\u0010\u00b4^!\u00ad\u00e0\b\u00d3A\u00bcB\u00bff\u00a7i\u00fa\u0019\u0010\u00ec\u00a0\u00c4\\\u00cd\u00dc\u00b0g{\u0003\u0096O\u0089\u0011\u00e7_0\u0001\u00ff}<S\u00f8\u00df\u00be\u00be\u008b :\u00ebE\u0011\u00bb\u00bc\u0089P\u0015\u0096\u00bf\u00bbj\u0001\u00a1\u008f\u00b7\u00bf\u0097\u00f7R8\u00ef\u00ff\u00f2%\u00af\u00ec(\u00c1U:\u00a1p\u00b2\u008288%\u009e\u00e1\u00fc\u00c80\u00bbr\u0090\u00d6\u00fb\u001ed\u00fb\u00b5\u00d3\u00f9D\u00f3\u0006\\\u00f0\u00b5\u00dd\u00bf\u00da\u00e8\u00b9\u00edC\u00d7\u00db\u000e\u0014L\u00857!\u00ff<\u00f6P\u008e\rmw\u00c1\u00a9\u008b\u00b2&\u00e2\u0015\u00ae\u0091\u00f7 \u00b0\u00ed\u0017\u00cb\u00f4\u00e0=\u00afb\u0000x`\u000e\u008e\u00ee\u0080\u00de\u00b0L\u008eG\u001dB\u009d\u0019Ex\u0080P\\SF8\u00bf{\u00a8\u00b9\u0007\n\u00c2\u00ca^\u00c6\u00a4\u00abm\u0082\u0092\u001d\u00e84w\u0004}\u009d*\u0018\u00e2h\u0094\u00e0\u00f4I\u00e3\u00e8RlL\u00c1\u00a1v\u0099\u00eb\u00ef\u00ed\u00ec\u00cb\u00d0\u00f6\n:j\u0010\u0004So\u0089\b\u00b9(\u00a3\u00de\u00cb\u00ef\u00aez\u00b0#\u001b\u00e4\n;\u00a6\u00f7H\u00c8\u00f4\u009c\u000e$H\u00b1M\u0086\u009f\u0084PG\u00a5Q\u00ee\u00e7\u0098{\u00db\u008e\u00d9W\u001e\u001c \u0099\u00b2\u00e6av\u00da\u00c2\u00c4\u00bc\u00b1\u00b5\u00b4E][\u008c\u00e3\u00a6\u0082\u0015~\u00f0\u00d0\u00be\u0015\t\u0080\u0083\u0003\u0080\u00fa\u00d0\u0010\u00c6\u0017\u00de\u0011\u00b3\u00f1\u00eb\u00ee\u000f\u0003\u00be\u00ab\u00b77y\u00b58sm\u00d1K\u001fB\u00edv\u00e2\f7?\u00e3s\u00ceZ\u0019\u0093\u00eb\u00c1\u00f6XZ\u00a5\u00a0\u00d7b\u00bb2.A\u00c8\u00ac\u00d7\u00ec\u00c4\u00b40\u001a\u0014\u00d7FM\u008c\u00c4;\u0093\u0003\u008b,\u00e88gi\u009e\u00f1H\u00cc,$\u00f0t+\"\u00b2\u00f0KAo\u00ac\u0016K\u001bZ\u009bQ\u001e\u00e0\u00e1\u00fd\n\u00a4?\u0093\u00c30\u008c\u00ff\u00ca\u008c\u0000\u00cb\u0089\u00e0[\u00d6\u00be\u0017\u00d7\u00f6S\u00b9r\u00de\b\u00a2\u00c8\u00d0E\u00dfj'\u00c4q\u0087z\u00ef\u00cf-\u00cej\u00de\u00e6\u00ea\u0013I]O\u0081\u0010NU\u00e4\u00d7\u000e5\u00d8\ng\u00e6\u008e\u00f9\u000f\u001dU\u008c\u0018\u009b_\u001f\u00ec\u008f\rE\u00fc\u0017\u00ef\u008e\u0004\u00d1JQ&\u00f8\u009bHj\u0093\u00d8\u00ceb\u0010\u00a4\ri\u00da\u008d7\r/\u00dbb(\u00a3\u00c4>\u0092\u00a28\u0083m\u0087\u00a2gc\u00de\u0082\u00df n\u009b\u00f7\u0090\u00b2)\u00be\u00ab\u00c2\u00ac\u00cb\u00f2\u00c3\u0091%G\u00b9\u00e6ha\u0082\u00b0\u0016\fi\u0080\u0095n\u0012\f\u00b2{\u00e2\u0017\u00cf\u00c6\u00fd,\u00d1\fs\u008f\u00f3+vW(\u0084N\u00c4\u00ef%i\u00fe\u007f\u0088\u008av\u00d1\u0013\u0089\u00e9\u0093\u009f\\\u0000\u00b2\u0014\u00a4\u00bd\u00ae\u00e8\u00d6\u00ef\u00e1\u00d3\u00ca\u00d4\u0006\u007fH\u00c6\u00cd\u00df\u00e4=\u0002 O\u0019d\u0099V\u0098\u00fc\u009c*\u00ed$/\u00b4r\u00f6R\u00c0\u00c6\u0090\u000e&Z&A\u008drRV\u0094\u00d5\u001f\u00f6(~\u00d0b\u00c3b\n\u00f5\u00b3{\u00cd\u00faD\u00b5g*\u00d0\n\u00aa\u0097\u00ff)9\u00b5\u00bc\u0006\u0086\u00bc\u00cc\u00aeO\u00c7\u009c@srQe\u00b3m@0\u00ce\u00b6\u00bb\u00fc%^\u00f5\u0003\u00fc)\u00c4\u0091\u00c68\u0081\u00b5\u0085\u009a\u00a8\u0080]9\u00cc\u00ae2\u0096\u000fJ\u009a\u00e4\u00adG#Q\u00e6`\u00ef\u0011\u00b6\u0002\u001f\u0005Q\u00d9\u0093\u00ca[\u0083\u0010M\u00f7\u00d6IQ\u00b6:e|\u00ac\u009c\u00d5\u000f^O\b\u0018mZL\u008fD\u0096duEG\u0004a\u0090\u00ec>\u0018\u00f4\u00bc\u00dc\n\u0091\u00ed\u00f4\u00ee \u008a\u00e1\u00e4\u008f\\~\u00d4\u00f2k\u00a2\u00c1\u0011\u0002\u00a3\u00fe\u00e5\u00d7|2\u008a\u00a87\u00a8\u00ecxfR+z\u008f\u00d6X G$\u00c1\u009e\u001cEx\u00fc:et\u00ecZ\u00d1\u00d26K\u00fd\u001a\u009bF\u00ba8\u00fav\u0019F\u00ff}\u00d0\\x\u0018:\u0011\u00f4\u00ff\u00c2\u009aB\u00b7\u00a1r\u00f7\u00c8\u00a2\u00b6\u00ad\u00b5\u0002\u00cb|\u0016E\u00b8\u00b7\u00bc\u0018e\u00bbO@\u00ef\u00d5S\u008f\u001d\u00fdM\u0092Vo8\u0092\u00ce.\u0092b\u00a2\u00b1\u0080&\u0010\u00a5_\u0004_|\u00ab\u00e5h\u009e\u0092\u00a2\u00a1\u0084\u00f4\u00f8\u001d\u0010$h\u0016:\u0085\u00a6[\u00dd\u00b2Uu\u00aa\u00cf..\u0005\u0010\u00ab\u00deo\u00f7\u00cc\u00d9\u00a3G\u00a3\u00fd]\u0096\u001e\u00ed\u001cKP`\u00ca\u0086\u00d1U\u00b7v\u008b\u0006y\u009c\nd\u0011\u00abZs?E\r\u001dhH3\u00cb-\u00d2\u00ce<\u0091CnQ\u0001\"\u00bb\u00f2T\u0090\u00b5vm<\u009a\u00eb\u00db\u0004i\u00f9\u00e9\u008d\u00df\u00c3\u00cf\u00fb\u0011\u00f4G\u0002\u00cb\u00a3\u0088^\u00fa\u00c3\u0012kt\u009bI\fXtE\u00b0q\u00bd\u00ed\u001d\u00baXm*`C\u00cd\u0000\u0000T\u00cc\u00d3A\u00c7\u00c8O\u00d1\u00eey\u00e6\u00b8\u0018k\u0088iz\u00c5\u0093\u00d49\u00abm|\t\u00cb?\u001b\u00c3j\u00e4l?\u009co\u00ac\u00e6\u00cd\u00f1\u00fb\u00c6$K\u00fc\u0093\nVU`\u00b8\u0016\u0091\u0007\u00f4\"K\u00b7\u0093\u0089J\u00d5]2\u00fb\u00fd\u00d7\u00db\u00d1\u00edgC\u0004#\u0096\u00b4O:gW\u00d3\u00d4@y5 \u00d7\u001dY>\u000e\u00ac\u00b8%[N\u008btO)\u0084t\u00b4/b\u00fcG\\\u00dc\u0015\u00f7\u008b\u00fc\u00f3'\u0092jN\u00d7}%\u001cv\u0085\u00a1\u009e\u0002\u0088x\u00fcb\u00d7\u00a3\u00c3Z\u00ea\u00c6d\u0015\u00dd\r5s\u00af\u00d8\u00cb3(\u007fAA'\u009f\u00ab\u001at\u00c2\u00cd\u00bf\u00bb4\u00c6/\u00c4\u008e6d\u0089\\0,c\u00ff\u009eC\u00c8iQ\u00a9\u00a3\u00e3\u00ceH\u00d5\u009e\u00834\u001c(\u00fd\u00ec\f\u0090\u00cb-X{t8\u0001\rH\u00a1\u00ba\u008b-\u0002B6h\u0089\u0002\u00bcE\u0000\u00b1\u000b\u0083\u00f7\u0098d\u0002\u00a8\u00e9TYQ\u00c1&".length();
                        var16_7 = 72;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = Translate.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                continue;
                            }
                            var17_5 = "\u00a77\u000f\u00e6s\u0091\u000e\u00ceT\u0092\u008c\u00054\u00b0\u0017\u00d38:\u001d|\u00f7\u00a4\u008bI\u00125\u00e4\u00d6\u009e\u0087e\u00ad\u001d\u007f\u00cd\u00b0GgAK0\u007f^ce\u008b\u001f\\\u00f4o\u00fa\u00faZ\u00bb\u0015\u00c2\u009f\u00a7]\u009c\u009a\u00ae\u00c0=(Z\u00a5\u00a4\u001e,\u0087\u00f8\u00eb\u00d6\u0096j\u00b2G2?\u0006\u00db(o{A)\u00f34\u00cc\u0004\u00bf\u0089\u0093J\u0092>\u0098U\r\u00ddr\u00d6>\u00a0";
                            var19_6 = "\u00a77\u000f\u00e6s\u0091\u000e\u00ceT\u0092\u008c\u00054\u00b0\u0017\u00d38:\u001d|\u00f7\u00a4\u008bI\u00125\u00e4\u00d6\u009e\u0087e\u00ad\u001d\u007f\u00cd\u00b0GgAK0\u007f^ce\u008b\u001f\\\u00f4o\u00fa\u00faZ\u00bb\u0015\u00c2\u009f\u00a7]\u009c\u009a\u00ae\u00c0=(Z\u00a5\u00a4\u001e,\u0087\u00f8\u00eb\u00d6\u0096j\u00b2G2?\u0006\u00db(o{A)\u00f34\u00cc\u0004\u00bf\u0089\u0093J\u0092>\u0098U\r\u00ddr\u00d6>\u00a0".length();
                            var16_7 = 64;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = Translate.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13_1.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            break;                        }
                        case 0:
lbl54:
                        // 1 sources

                        break;                    }
                }
                Translate.b = var20_3;
                Translate.c = new String[55];
                Translate.i = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "\u00c1\u008aC\u00e8\u00c4\u0098\u0083p\rHj\u0089\u00b3\u001e)E";
                var5_15 = "\u00c1\u008aC\u00e8\u00c4\u0098\u0083p\rHj\u0089\u00b3\u001e)E".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) continue;
                    var4_14 = "\u00c1\u00ab\u000e\u001f^\u00eb\r\u00bf\u00b7vct/\u008cp\u00f2";
                    var5_15 = "\u00c1\u00ab\u000e\u001f^\u00eb\r\u00bf\u00b7vct/\u008cp\u00f2".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    break;                }
                case 0:
lbl107:
                // 1 sources

                break;            }
        }
        Translate.f = var6_12;
        Translate.g = new Integer[4];
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6203;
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
                throw new RuntimeException("org/rusherhack/client/impl/Translate", exception);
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
            Translate.c[n2] = Translate.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Translate.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Translate" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4382;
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
                throw new RuntimeException("org/rusherhack/client/impl/Translate", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Translate.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Translate.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Translate" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 14;
            case 1 -> 31;
            case 2 -> 41;
            case 3 -> 27;
            case 4 -> 8;
            case 5 -> 21;
            case 6 -> 33;
            case 7 -> 43;
            case 8 -> 62;
            case 9 -> 63;
            case 10 -> 30;
            case 11 -> 12;
            case 12 -> 16;
            case 13 -> 51;
            case 14 -> 6;
            case 15 -> 9;
            case 16 -> 46;
            case 17 -> 29;
            case 18 -> 39;
            case 19 -> 18;
            case 20 -> 1;
            case 21 -> 61;
            case 22 -> 11;
            case 23 -> 36;
            case 24 -> 52;
            case 25 -> 53;
            case 26 -> 48;
            case 27 -> 47;
            case 28 -> 37;
            case 29 -> 19;
            case 30 -> 15;
            case 31 -> 25;
            case 32 -> 54;
            case 33 -> 40;
            case 34 -> 50;
            case 35 -> 5;
            case 36 -> 3;
            case 37 -> 7;
            case 38 -> 34;
            case 39 -> 10;
            case 40 -> 57;
            case 41 -> 45;
            case 42 -> 13;
            case 43 -> 38;
            case 44 -> 28;
            case 45 -> 0;
            case 46 -> 23;
            case 47 -> 56;
            case 48 -> 58;
            case 49 -> 42;
            case 50 -> 20;
            case 51 -> 22;
            case 52 -> 44;
            case 53 -> 59;
            case 54 -> 26;
            case 55 -> 2;
            case 56 -> 4;
            case 57 -> 49;
            case 58 -> 32;
            case 59 -> 55;
            case 60 -> 24;
            case 61 -> 60;
            case 62 -> 17;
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
        Translate.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] = "U\u0000r<Rp^\u000fcs/hM\bj:";
        objectArray[1] = "HYW!q5=y\\.`z@aO)i3(";
        objectArray[2] = "V\tw\u001e5zJ\u0013uB/nZ\u0010>S(}\\U|_$nU\u001e>|&a^\u000eqW\"";
        objectArray[3] = "\u0015k)i~d\tq+5dp\u0019r`$`x\u001fw:ie|\nu`\u0559";
        objectArray[4] = "cE\"=]*}M8r\u00100gG!.\u0001:gPz=\u00070dM7r2+fI=?10fH1=\u001d";
        objectArray[5] = "\u0001\u000b\"o,y\u001d\u0011 36m\r\u0012k\"2e\u000b\u00171o?|\u0007W6$*x\u0007\u0017\"o\u0013c\n\u001c\u0016$*x\u0007\u0017\"";
        objectArray[6] = "b, \u0019kv~6\"Eqbn5iTvqhp4Rmwd0 \u0019Jfy*.Y~";
        objectArray[7] = "p[B_S\u001c{TS\u00102\u0012p_WJ";
        objectArray[8] = "*\n?Yy:!\u0005.\u0016\u0003>2\u0004>Y5:%";
        objectArray[9] = Boolean.TYPE;
        Translate.k[9] = "java/lang/Boolean";
        objectArray[10] = "g$p?Xn{>rcBzk=9rEimxdt^oa8p?htg:rpDHm\"cxD|";
        objectArray[11] = "<Z)H3x<Z>\u0014?w&\u0011>\n?b!`lTj";
        objectArray[12] = Integer.TYPE;
        Translate.k[12] = "java/lang/Integer";
        objectArray[13] = "Z,Oo4@Z,X38O@gX-8ZG\u0016\tto\u0018";
        objectArray[14] = "lE\u000en \u0006lE\u00192,\tv\u000e\u0019,,\u001cq\u007fOrx_";
        objectArray[15] = "O.<i9\u0015D!-&U\u0016J#/iy";
        objectArray[16] = "\u0010\u0018Y\u001d+P\f\u0002[A1D\u001c\u0001\u0010P6W\u001aD[E<K\u000bDJJ)@Q/HV7Q<\u000bPP<I\u0013\u000b\\_<";
        objectArray[17] = Void.TYPE;
        Translate.k[17] = "java/lang/Void";
        objectArray[18] = "d\u001a8iw;x\u0000:5m/h\u0003q$i'n\u0006+i\u0151";
        objectArray[19] = "I\u001fO.q\u0018W\u0017Ua<\u0002M\u001dL=-\bM\n\u0017\n'\b@\u000bM ->F\fO&<\b";
        objectArray[20] = "\u0002(H]{&\u001c R\u0012\u001d2\u001b!mY!";
        objectArray[21] = "bD~9\fD~^|e\u0016Pn]7t\u0012XhXm9\u001fAd\u0018lc\u0017]~\u0018Z\u007f\u001fEXBp{\r";
        objectArray[22] = "XfRSu]XfE\u000fyRB-E\u0011yGE\\\u0015L(";
        objectArray[23] = "\t9^h\u001fm\t9I4\u0013b\u0013rI*\u0013w\u0014\u0003\u0019tK";
        objectArray[24] = "\r-K-\u001aS\r-\\q\u0016\\\u0017f\\o\u0016I\u0010\u0017\f0O";
        objectArray[25] = "t\f\nED`h\u0016\b\u0019^tx\u0015C\bZ|~\u0010\u0019E_xk\u0012C\u0242";
        objectArray[26] = "@8:\u000490\\\"8X#$L!sI',J$)\u0004*5Fd8\\.+[9sI',J$)\u0004(-N>so= A>\u001eB*1l%0G*+K";
        objectArray[27] = "\u000e\u000eyB\u0011\u0002\u0005\u0001h\rm\u001b\n\u0001nAS\u000b";
        objectArray[28] = "b\u0017$;\"\"~\r&g86n\u000emv<>h\u000b7;9:}\tm\u0169";
        objectArray[29] = "~\u0017R,\u007f\u000bb\rPpe\u001fr\u000e\u001baa\u0017t\u000bA,l\u000exKrnb\u001cp\tF";
        objectArray[30] = "@c}\u0007+x\\y\u007f[1lLz4J5dJ\u007fn\u00070`_}4[<cKth\u0007\u0140";
        objectArray[31] = "*@\u00035 }_`\b:12>n\u000315hJ";
        objectArray[32] = "<=X%&8<=Oy*7&vOg*\"!\u0007\u001f9{";
        objectArray[33] = "\r(s9W@\u00112qeMT\u00011:tI\\\u00074`9DE\u000btacLY\u0011t{uOP\u0001.g9uY\u0003#qehP\u0011)up@";
        objectArray[34] = "X4%=\t!D.'a\u00135T-lp\u0017=R(6=\u001a$^h'e\u001e:C5lp\u0017=R(6=\u0018<V2lV\r1Y2\u0003w\u001f\u0017_'6";
        objectArray[35] = "I>p2vlW6j};vM<s!*|M+(2,vN6e}\u0019mL2o0\n|E:t66zF";
        objectArray[36] = "9\u0007FCjS%\u001dD\u001fpG5\u001e\u000f\u000ewT3[R\blR?\u001bFCKR$\u001cO\nKC\"\u0001H\u0003\u007f";
        objectArray[37] = "\u0016f\u0003Q+\n\bn\u0019\u001eH\u001e\f#0^q\r\u0005";
        objectArray[38] = "\tSM\u001f\fu jQ\u0005\u000e):~A\u0006E8=mGC\u0018>&kK\u0003\fu\u0001zV\u0019\u000255$";
        objectArray[39] = "\"hQ7J0-}\t\u00036\u0017";
        objectArray[40] = "kR@Mw2gZA\u0006>:{RCMZ.gSh\u000fu0mSY";
        objectArray[41] = "\u001a\b\t4\u0000k\u0004\u0000\u0013{bq\u0013\b\u00130";
        objectArray[42] = "I\u0007\"\u000e aE\u000f#EiiY\u0007!\u000e\r}E\u0006\u0000B-kI\u001c";
        objectArray[43] = "a=\f<#/\u007f5\u0016s^?\u007f";
        objectArray[44] = "r\u001f\u0004H\u0018wl\u0017\u001e\u0007\u007fv}\f\u0013]Yp";
        objectArray[45] = "\u000f\bs\"~_\u0013\u0012q~dK\u0003\u0011:o`C\u0005\u0014`\"mZ\tTrim^\u0015\bq\"aE\u0004\u000fxi\"g\u000f\u001ea`i";
        objectArray[46] = "ig\"O\u001fru} \u0013\u0005fe~k\u0002\u0002uc;)\u000e\n`o{\"O$Kir\"\u0004\u001f";
        objectArray[47] = "*\u0018\\?#Q6\u0002^c9E&\u0001\u0015r=M \u0004O?0T,DNe8H6Dlt3q1\u0003Wb";
        objectArray[48] = "2\u0000\u0006u\u0010P=\u0015^|JJ(O8`JN\n\u0004\u0003dQP+\u0004TVQZ!)\u0011zZR=\u0013";
        objectArray[49] = "w\u0004F\u007f )x\u0011\u001evz3mKxjz7O\u0000Cna)n\u0000";
        objectArray[50] = "GC=\u0006)snz!\u001c+/tn1\u001f`>s}7Z=8h{;\u001a)sOj&\u0000'3{4";
        objectArray[51] = "8\u000bA+~\u000e3\u0004Pd\u0013\u000e3\u0019D";
        objectArray[52] = "qd\fusCm~\u000e)iW}}E8nD{8\u0018>uBwx\fuNFj\u007f\u00045RSjb\u00025f";
        objectArray[53] = "u\u0005a^&pk\r{\u0011Kjr\u0014vMiqp\u0016";
        objectArray[54] = "@f( /m\\|*|5yL\u007fam1qJz; <hF:)k<lZf* 0wKa#ksU@p:b8[N`*i2jV";
        objectArray[55] = "=`\u001de@\u0006!z\u001f9Z\u00121yT(]\u00017<\u0016$U\u0014;|\u001de{?=u";
        objectArray[56] = "\u0018\u0010rA\u00195m0yN\bz\f>rE\f x";
        objectArray[57] = "=\u000bQNG\u0015#\u0003K\u0001\u000f\u00159\tSF\u0006\u000ey,RA\n\u0014>\u0005I";
        objectArray[58] = ">\u000eb_w&5\u0001s\u0010\n>&\u0006zY\u001b?=\u0003p[+";
        objectArray[59] = "?B1iu'?B&5y(%\t&+y=\"xrs.";
        objectArray[60] = ">\u000fI\u001fD\u0007>\u000f^CH\b$D^]H\u001d#5\u000b\u0002\u001d";
        objectArray[61] = "Yt\rQU`Yt\u001a\rYoC?\u001a\u0013YzDNKJ\u0000:";
        objectArray[62] = "<\u0018R}\r&<\u0018E!\u0001)&SE?\u0001<!\"\u0014fVw";
        objectArray[63] = "%Mxk\u001cJ9Wz7\u0006^)T1&\u0002V/Qkk\u000fO#\u0011M0\u001dW/MW$\rT\u000boV";
        objectArray[64] = "\u000b$4KZ\"\u0017>6\u0017@6\u0007=}\u0006D>\u00018'KI'\rx \u001c[#\u0001;},f8\u0010?5\fK6\u0010?<\u000be6\n74\u0000Z";
        objectArray[65] = "=w|<\u0016]!m~`\fI1n5q\bA7ko<\rE\"i5\u0119";
        objectArray[66] = "cQhIO@}Yr\u0006#TzU(\u001c";
        objectArray[67] = "H\"nfP<V*t)<(Q&.3Z\fL wc\u001b;";
        objectArray[68] = " 1Fd\u0006V<+D8\u001cB,(\u000f)\u0018J*-Ud\u0557";
        objectArray[69] = " V*\u00172p%\u0019\u001a\u001fp|";
        objectArray[70] = "]6iiy\u0012A,k5c\u0006Q/ $g\u000eW*zij\u0017[jm(e\u0001[# \rx\b\\\u0007a)m\u000eU1|&\u007f\u000e]*";
        objectArray[71] = "`3Yntfl;X%=np3ZnTzl2";
        objectArray[72] = "\u0007L";
        objectArray[73] = "\u0010Ro\u0005d]\fHmY~I\u001cK&HzA\u001aN|\u0005wX\u0016\u000e}_\u007fD\f\u000e_Nt}\u000bIdX2n\u0010ReicA\u0013DmY";
        objectArray[74] = "m\u001djX]\u001bb\b2Q\u0007\u0001wRTM\u0007\u0005U\u0019mL\u0016\u0006sX^L\u001a\u0019c\u0019n";
        objectArray[75] = " R7,ub/Go%/x:\u001d\t9/|\u0018V08>\u007f>";
        objectArray[76] = "4\u000fl4-Y7\u000143j[;@J4w_";
        objectArray[77] = "'\u0010f0\u001b!(\u0005>9A;=_X%A?\u001f\u0014c!Z!>\u00144\u0013Z+49q?Q#(\u0003c";
        objectArray[78] = "3>s8K\r00+?\f\u000f<qC0\t\u0006*";
        objectArray[79] = "*%";
        objectArray[80] = "b<";
        objectArray[81] = "Ik\u0006tSxUq\u0004(IlErO9MdCw\u0015t@}O7\u0004,DcRjO9MdCw\u0015tBeGmO\u001fWhHm\"2@yk|\u0012)@jC";
        objectArray[82] = "\u0000w+kM\u0001\u0006s##4;:n3yRJYvo}\u0005";
        objectArray[83] = "L\u0011\u001db-\u0011\fF\u0019m\u0010\u0011\u001a\u0004f=|\n\u0011\u0016V>qZFx\r;,\t\u0018\u0001^<l\u000bw";
        objectArray[84] = "\u001b\u0007\u001afaK\u001d\u0003\u0012.\u0018\u018b!]\ndy\u0006Z\u001d]`v";
        objectArray[85] = "\u000319[+\\\u000551\u0013R\u01919o{^8\\\u0003iz\u001b+";
        objectArray[86] = "LyGhHh\u000fbH/y>\u001crbm\u0013\f\u001dbEq\u001f8\u000b\u001eK(\u0001n\u000b`PsD&pu\u0001,\u001a8\t&\u0006l\u0018W";
        objectArray[87] = "m|Qu VlqTt@\u04ca\u000e6Lrp\u0013\u007feU{@\u0015vg\u0004%1Fon4";
        objectArray[88] = "|,j}\u0013F=,,i-Do0\u0012vBDo6Vn@I==gz\u0011U=L";
        objectArray[89] = "%h6\u000369uwbWF'{uhU\u0011p\"(49y9 \"|I)&tv";
        objectArray[90] = "\\\bEk\t$\u001aL\u0005uwuJO6`5a@U8q\u0015wLO\u007fgKaU\u000f\u0005}\bwL3";
        objectArray[91] = "\tY4Q1rO\u001b'\rUl\u001bB&'8k,I3\u00158l\n$0S/*\u0016@zX-+vT$\u0004)pKJ:\f1\u0017\u0007K \u0002/~\u001a\u0018-\rU";
        objectArray[92] = "\u001fl2H[$K3/X#\"\u001230LJ.+=0\\NHK84GMxH5d\u0010#";
        objectArray[93] = "*\u0000\u001e\u0014\u001a|lB\rH~~;?\u001bJ\u0018\u0019'\u0002\u0003@B}lM\u000fP~i;\u0011\u001cJCw%\u0019\u0004-";
        objectArray[94] = "FLFtEw@HN<<\u01b8|\u0013SmZiL\u0010^=\r";
        objectArray[95] = "YucErALbr\u0000K\nSq\f@9\u000f^i1\r/\u001a\u0000\rgDw\u0012Qt4C7\u0010>";
        objectArray[96] = "[\u0004\u0006a\u0011i]\u0000\u000e)h\u0164a_\u0007sX%\u0010\f\u001ezh \u0003\u000f\u001ff\u0012v\u0001\u0017\u0018\u0018Q(\u000f\n\u001f`Rx\u001e\u001bF\u0018";
        objectArray[97] = "\"dHoPl){\u000fga\u00cfIp\u000bnYdv \u0001}[";
        objectArray[98] = "QUF\u000e$b\u0002LO>cn\u0001VQDyu\u0004-\u001dF\"i\u0017\u0013N\\)\"k\u0017UU(/\u001aDL\\\u0018";
        objectArray[99] = "m/O8\u0014Nx8^}-\u0011g+ =_\u0000j3\u001dpI\u00154W";
        objectArray[100] = "(T0m9\u0014xKd9I\nvIn;\u001e]/\u001b4Wv\u0014-\u001ez'&\u000byJ";
        objectArray[101] = "b\u001b\u0000\u001c\u0001\u00144\u0019\u0018\u001b\u007f\u0003\"\u0004\u0003\u0018\u0004ng\u000b\u0014\u001c\u001bS*\u001d\u0001B\u007fP7\u0019\f\u0012OS:I[|";
        objectArray[102] = "\u0010;A\u0015i>\u0004 HL\u0015(\u001b:hI|;=!FQr!\u001b _)$.\u001bw]N*v\u0007=#";
        objectArray[103] = "P!!pm\u0000\u0004~<`\u0015\u0012S}:tR\u0002:'+ys\u0002\n$&)$lP!!pm\u0000\u0004~<`\u0015";
        objectArray[104] = "\u000bP=Gu(^S-\u001b\"\u0010N]\u0015K5p2\u0003\"S,!KSr^\"w2";
        objectArray[105] = "&uEH\u00044ulLxD?}h.B@.,1_\u0011Y'\u001c";
        objectArray[106] = "V25/UZ\u0002h?-mTRvd6\u0001f\u000624lW1\u000eci`\u0013V\u0000;u*mX\u0007;zi\u0006\f]1xQ";
        objectArray[107] = "bsyGfm\u007f tH\u001c\u007fouoPgOtp~-,|)fo\u0013\u007ff\"-\u0013";
        objectArray[108] = "x\":#\u001bX+;3\u0013[N\u0006=.~]b+!<\u0013\u001dQ)jmbNH Z";
        objectArray[109] = "4t]%1\u0000gmT\u0015i\u001chcJu\rAv6Li3\u0012l=\u0007\u0015";
        objectArray[110] = "l@y$wl?Yp\u0014%z,]{hK'.S\"(:t7Z\u0012-p <G*m*m$]\u0012.3vf\u0004c}*\u007fV";
        objectArray[111] = "Gd_\u0010Ni\u00143^\u0015\u001fX\u0010;]\u0014I\u000fDf\u000bN\u001dXGd_\u0010Ni\u00143^\u0015\u001f";
        objectArray[112] = "Hu\u0002:#\u000b\u0003c\t4om\u001cz\f3s\u0000-{<(e\f\u0017sgm}\nA\u007fY+\"\u0015\u0015#gng\u0006A \u0016=~\u000fq";
        objectArray[113] = "D,T<>9\u00175]\fc340VjaH@8_jlxC5\u000f=\u0002";
        objectArray[114] = "{]u3NinBw;*lxF-mF^,\u0007q:*lvT5sQtiX.\n";
        objectArray[115] = "`\u001a(\u00050\r3M)\u0000a<<I;\u0005<P\u000e\u001d\u007fTd\u0003Y\u001b7_aL)K(\u000b5<`\u001a(\u00050\r3M)\u0000a<";
        objectArray[116] = "\u000bF\u001b\u000bZ\u0010\u0015\u0006\u0001\u0000 \u0012\u001f\n;\u0000D\u0000\u001fvY\u001b^\u001d\u0016K\u0014\rKCr";
        objectArray[117] = "#W<49;:Kb7U:5MI0;<%Uy].3aXi37/?[\u0005";
        objectArray[118] = "/\u00185,\u0005\fj\u000fzo\u00052y\u001cw\\]Yq\u001dfk;\u000b\u007f\u0014e-]@i\u001fka;";
        objectArray[119] = "j;Mv\u0011\u00046kVp\u0011x\u009aQ\u0010'\r\u001doiE$\u001dA8Q";
        objectArray[120] = ".\u0016UA+\u00004UCX\u0017\u00174VTBL\u0017.*S\u000e'\u001ccK\u0014S-DR";
        objectArray[121] = "Pc(6\u000f\u001bVg ~v\u03f2j=j3\u001c\u001bP;kv\u000f";
        objectArray[122] = "HZC\u0000@~\u0005VD\u000b8cXM\u00021\u0004wK]\u001a\fIa^\u0003~";
        objectArray[123] = "vuX4h\t\"/R6P\u0007r1\t-<5%rW{nb&s\u0006*;Su$\u0007/jbvuX4h\t\"/R6P";
        objectArray[124] = "3M%p_\u0003=\u00159:!\u0001oX(&M3>\u001ft~\u0019d8\\#q\u001d\u0015kE*AH\\3Zp*\u001c\u00069XH";
        objectArray[125] = "+\u001f?U9[2\u0003aVUZ=\u0005BU3Z-\u0010iQU\u000f(\u00126\u0000$\\1\u001b\u0006";
        objectArray[126] = "NWO<+*\u000fW\t(\u0015=]X\u0012+i*Jl\u001e,i&VX\bPg\u007fH\u000e\b.|$\rFs;-{SX\nh*;Q7";
        objectArray[127] = "s~^BGatoZ\u001bT\u0010%pC?Ak1tP\u0017,*2v\u000fF]y+\u007f?";
        objectArray[128] = "@Rb\u00148w\r^e\u001f@lTN\u0019H0p=\u000b3E&b\r\b>\u0015q\f";
        objectArray[129] = "\u0005\u0003/+%KB^%s\u0014K\u0004Se$hM\u0002>b*)\u001b\u0000E/&.\u0010x";
        objectArray[130] = ">;_l\\Di9JcP<|dB`>\u0005?}QdO\u0007w8H'>W??[sG\u00048\u007fY\u001c";
        objectArray[131] = "!\u0014>\fG,r\r7<\u00140g&$@\u0016&\u001bU7[K>%\u0013hD\u001fb\u001b";
        objectArray[132] = "IfHBp\u0005\u001d<B@H\u000bM\"\u0019[$9\u0019fI\u0002rn\u0019`\u0016\\#_J7\u0017YrnIfHBp\u0005\u001d<B@H";
        objectArray[133] = "&U\u0002P\u0013ToVGS_$qC\u001e\fa_x_yS[O/\u0005\b\u0000BF\u001fK\u0006\nN\u0018{\u0000I\u0006^$#K\u0007\tG\u0019n]\u0012W#";
        objectArray[134] = "7\u001e\\Hw]6\u001bNF;7c^FA374\\W\u0016uFgE^&p\f3NC\u001e0V~VY&\"\u000f2GS_q\brE<";
        objectArray[135] = "~# ?i\u0017}*!2b+,7}5zFGt~leD{wwmhOG";
        objectArray[136] = "()\u0011\u0013H\u000bn5@\u0014\u0016y{:\u001c\u0011\u0014y((\u0016JGD)w\u001d\u0012\u0007y";
        objectArray[137] = "+KP\\'$;\u000b\t\u001b_()H\n\u00063\u001a}\u0004S[_|-Y[\u001f8ruE\u0011a4uxW\u0005\u0018gr8Uj";
        objectArray[138] = "$ap&o~gz\u007fa^:uzP7:<u\u00062, !|;\u007f:5\u007f\u0018m6b=.a>1\"?A";
        objectArray[139] = "-,ex\u001dT{.}\u007fcAy2K\u007f\bGp#\u000fc\u0005\u0017}\"az\u0019I~N";
        objectArray[140] = "x2\u000eih\u001c8bSbq$$aKkuH\u00160\n4(\u0015A6O`\"\u00180eVi\u0012Oy0Tdk\u001c~pV\u000b";
        objectArray[141] = "2\u007f8-0\u0006(<.4\f\u0013#?Cet\u0017~\u007f26m\u001eN8xe|\u0002p~<%b|";
        objectArray[142] = "g<u6\u001e_7yqz\u0000`7xq&\n\f^:q \\\\/ih)lYb|t9S\t'x8'l";
        objectArray[143] = "\u0000\u0016>Z\u0017V\u0003\u001f?W\u001cjP\u0014b9B\u0012RH2H\u0011\u000b[x4A\u0013Z\u0005\tgX\u001aj\u0000\u0016>Z\u0017V\u0003\u001f?W\u001cj";
        objectArray[144] = "r\tY,Ks$\u000bA+5f&\u0017u%PdKQK'\u00055:\u0002R.5";
        objectArray[145] = "=&Rd*w~7\u0002*,\u0017~*\u000by\u001cs`\r\u0013i8l\u0004~\rd0&}.]i>p\u0004~\u0000ret:8_m1(\u0004";
        objectArray[146] = "~6C\nYQr$G\u0013>\u0113\u001c~T\u0011\u000e\u0006m-M\u0018>\u0000d/\u001cFOS}&,";
        objectArray[147] = "\u0019E:\u001b{`\u001fA2S\u0002\u0387#\u0018{\u0010rj]T}]9";
        objectArray[148] = "XV\b)\u0018O\u000fT\u001d&\u00147\b\u0002\u0003\u001e\u0002K\u0000\t\tYFE\u001f\u000e\u000bd\u000bS\nPo`BP\u0011\f\u00177@E\u001e\u0000o";
        objectArray[149] = "AI\u007fR3\"\u0007U.UmP\u0018JzXn*x\u001dk_3l\tNrV\u0003j\u0000L#\br9\u0019E\u0013\rm<\u001e\u0017aKqm\u0019I\u0013";
        objectArray[150] = "vl1\u001fn\u0015$q\"\u0016\rHub>\baz!!bT\rBg$c\u0017dR'}$o";
        objectArray[151] = "n\u0017\u0001^e4=\u000e\bn\"=0\u000e\u0016nc=?_V\u001f0$6oS\u0004g<d\u0005\u001b\n3zT";
        objectArray[152] = "e\u0002EFT-m\nBNd%n\u001fuL\u0002&n\u0019.\u001b\u001c!3__H\u0005(\u0003";
        objectArray[153] = ";K\bc{eh\u001c\tf*Tg\u0018\u001bcw8UL_2,e\u0002LXjr:iH\u0001xse\u0002LYlp?3\u001f\u000emun\u0002";
        objectArray[154] = "\u001d\f;Ze\rW\u00079[\u0005\u0002\u001dZ(\u001bhi]O*W9\u0018\u000eV#g\u007fR\u001d\n!\u00035Y\u001f\u000bA";
        objectArray[155] = "Pd:M}o\u0004>0OEaT kT)S\u0003c5\u0002~\u0004\u0003$`\u0003yuP=i3,<\b\"3Xxf\u0002 \u000b";
        objectArray[156] = "\u001349O]`P/6\bl0B/\u0019^\b\"BS{E\u0012?Kn6S\u0007a/";
        objectArray[157] = "-$\u001b\u001cRA+ \u0013T+X\u0017x\u001a\u000e\u0011\u000fu5\u0019\u0005G1*=\t_\u0015Sg>\u0002\t+";
        objectArray[158] = ".\u0006\u007f%\b\u0007nQ{*5\u0013x\u0013\u0004zY\u001cs\u00014yTL$o";
        objectArray[159] = "mf\u0012;_\u000f-&K)P`;;T\u000f\\\u001c58I\"R\u001c51N\fR\u0006=9E3;Yd:S&I\f7o\u0012%;";
        objectArray[160] = "T!'or\u0019\u00078._5\u0015\u0004\"0%/\u000e\u0001Y|'t\u0012\u0012g/=\u007fYni4e4\u0014P:.n\u007fhT!'or\u0019\u00078._";
        objectArray[161] = "B*\u0004\u000fd\u000b\n4J\u001dbu4\u001d}0\u001cL\u0017=\u0003Fl\u0005\u0014x\u0000\n";
        objectArray[162] = "_\u0003\u0012)\t'Y\u0007\u001aap\u027fe]P,\u001a'_[Qi\t";
        objectArray[163] = ":l\"6B)k2f3%4= R5C$=8}1IOn0y:K\u007fm=)m%$h`z3\\wo x\\";
        objectArray[164] = "\u00188Y\u0018{\u0011\u000b;^N\u0002U\t&G_LI\u000f9O[~O\u00133&\u001dzEE`WNcLuf^L2\u0012\u00045GE\u0002";
        objectArray[165] = "kq|\n\u0019\u0003cy{\u0002)\u000b`lR\u0000R\u001fd\u007fzm\u0013\u001cf +\u001c@\u0005o\u0010";
        objectArray[166] = "\u0011A\\4Vp\u0017ET|/\u0484+\u001f\u001e1Ep\u0011\u0019\u001ftV";
        objectArray[167] = "\u0015S\u00026\t\u0017W\n\u001a9\rmg*+\tvT\u0015\n\u0001*\f\u0016L\u0012\u000e.";
        objectArray[168] = "h\u0001zQC8{\u0002}\u0007:BH>^'uJR.B+\u007fNC)^nVxd\u0014u\u0015\u0005yn\u0004";
        objectArray[169] = ">\u00045DW\u007f8\u0000=\f.\u057f\u0004ZwAD\u007f>\\v\u0004W";
        objectArray[170] = "\f m\u001c\u007f\u0006Xzg\u001eG\b\bd<\u0005+:\\ l\\ym\\&3\u0002,\\\u000fq2\u0007}m";
        objectArray[171] = "*\r'z)qs\t{iHjJS2ix7;\u0000+`H";
        objectArray[172] = "%\b+*N\u0019&X:;\u0017a\u04fc9\u007f=EQ H,$L";
        objectArray[173] = "\u0001mT7caA=\t<zY]>\u00115~5ooPj\"a8i\u0015>)eI:\f7\u00192\u0000o\u000e:`a\u0007/\fU";
        objectArray[174] = "[\u001c\u00035F^\u001d^\u0010i\"@I\u0007\u0011VOBY\f\u0006p\"\u0002K\nB3\u001f\u0003\u0014\u0001\u001as\"KJ\r\u0001k\u001fUT\u0005\u0019\fSTN\u000b\u0007eN\u0007C\u0004}";
        objectArray[175] = "\u007f0\u0010d\u001e(y4\u0018,g\u0494EnRa\r(\u007fhS$\u001e";
        objectArray[176] = "K)\u0007V2g\u001b6S\u0002By\u00154Y\u0000\u0015.Lg\u0005l}gNcM\u001c-x\u001a7";
        objectArray[177] = "Q'\f,\nF\u0001-\u001f.{\u0014M1\ni\u0007\u0014=>Zn\u001dGPb\\r\u0019yVd]w\u0014\u0000\u0005c\u001du{";
        objectArray[178] = "=FeJ$un_lzcxnDr\u0001Ge{^\u000e@`o7\u0002\u007f\u0013yf\u0007\u0000b\u001a~j7\u0003oJ)\u0004";
        objectArray[179] = "\u0014,Ia#^\u0012(A)Z\u011a.wHsj\u0012_$QzZ\u0017L'Pf AN?W\u0018c\u001f@\"P``OQ3\t\u0018";
        objectArray[180] = "`=b$I\u0000ne~n7\b<(TiM\u00067;\u000f/O\fah~|V\u0005Q";
        objectArray[181] = "p4Jz\u0004_,dQ|\u0004#\u0255^\u0017+\u0018FufB(\b\u001a\"^";
        objectArray[182] = "+y0-0*}{(*N?\u007fg\u0016,5(vr+\u000b'5\u007f\u001b`5%`.j3,,P";
        objectArray[183] = "7R\u0015lG81V\u001d$>\u0203\r\u000fTgN2sCR*\u0005";
        objectArray[184] = "P%{l\u001c\u000f\u0016a;rb^Fb\bg9MQ\u007f'sb\u000bSuq \u0013XJ|A";
        objectArray[185] = "?z^>Gm*e\\6#c0p\u0002kt4n'Z\u0007\u001a0`d\u0005|\u001f4;y\u001c";
        objectArray[186] = "l`^>vJ?yW\u000e'B+qQu\u000bT0\u007fOc\u0001R-u542Pf$Dg+YV&Yn,Uf%T>{;";
        objectArray[187] = "Iv\"Df+W68O\u001c)]:\u001fKmF\f4\"Fx{A\"7\u0018\u001c";
        objectArray[188] = "\n\u000f\u001c\r=\u0012\u0017\\\u0011\u0002G\u0011\u001c\f\u0007g{\t\u0005\u0000\u0012Z6\u001f\u0010^v";
        objectArray[189] = "\u0016 _\r=kE!U\u001dM{\u001d9B\u0015,v\u0001_\u0002\u000e3p\u001ebO\u0018&.zaR\u001c+~Jb_L|\u0010";
        objectArray[190] = "F}\u001ba|ZNu\u001ciLEIf\u000bkL\u0007Xw@:=TA~p8 ]Fr@;-\r\u0011\u001c\u0016g'Z\u0010{\u001eo R ";
        objectArray[191] = "^\u001aX_1t\n@R]\tzZ^\tFeH\r\u001dW\u00103\u001f\bRS\u001byoXM\u0007O\tv\u000f\u0013\u0017\u0019b\"U\u0019\u0015!";
        objectArray[192] = "#\u001aqx\u0011{6\u0005spuu,\u0010--\"\"rEtA\u001bi\"\r*yIt1\u0004";
        objectArray[193] = "MA&T9\u0015\u001d^r\u0000I\u000b\u0013\\x\u0002\u001e\\J\u000f%nv\u0015H\u000bl\u001e&\n\u001c_";
        objectArray[194] = "R\u0011 \nv\u0015\u0002T$Fh*\u0017J\u0007\u000b~K\rB\\M|A[\u0011-\u001eeHk";
        objectArray[195] = "\u0012\u007f\u0002\u007f!wG,W>\"\u0005F5\u0014c4\u0005\u00117\u00054rtB.\f\u0004%=\u0017,\u0001}v:W.n";
        objectArray[196] = "r;\n\u0007n3a8\rQ\u0017VR\u00071i@GX\u001a0qQ@D_\u0019Gv}o$JF|m";
        objectArray[197] = "~PD!Ns8\u0012W}*plRt\u007fPsYJAdp{xPWcV\u0016{\u0016@%Jr1\u001dB$*/o\u001dYw\u0016,f\u001cT|*/oA\\(Xis\u0010[v*";
        objectArray[198] = "`]s\u000f\u0003\u0016,[>Dy\u00071\u0019M\u001e\u0002\u00108\fp!\u0010\f!\b\u0001E\u0001\u0003lYp\u0016\u0018\n\\";
        objectArray[199] = "nv\u000eJ)Zm&\u001f[p\"\u04afGZ]\"\u0012k6\tD+";
        objectArray[200] = "K\u000f{1-%\u000bO\"#\"J\tT!.%7\u0016RA!r0\u0014\u0001,}t,\u0010?*{u)\u001dFy|5+r";
        objectArray[201] = "y_x9\u0014\u0003\u007f[pqm\u0101CF`+\u000bH ^</\\";
        objectArray[202] = "gPN*\u0002?gZ\u001fwl1kT;|\t;oN\u001c\u001bV&m\u0018Lj\u0005?d(";
        objectArray[203] = "8I\u0018]}[=MC@d o\u0015D@rw:E\u0015\u0018\u001e\u0019?MK^&Yo\u0010@G";
        objectArray[204] = "\u000e1#7Lk^7sg\u0011\u0014P?\u0016*[uQ>M&OxK6p8QpSQ";
        objectArray[205] = "Gi\u001b&C\u000e_v\u0017=:\u0010Ov\u00159V\"\u001b4J`:OZaEbK\u001cChu";
        objectArray[206] = "bN\u0005\u0013)F1W\f#tQ4[\u001ed{7bN\u0005\u0013)F1W\f#%ObL\u0012\u001dvUi\u0007n";
        objectArray[207] = "F\u0011O\u001fg%DY\n\u0006$T\u0014NT\u000ev.\u001eO^v&o\r\u0011_Lb2CDWv&l\u0001@I\u0007$$DY\nv";
        objectArray[208] = "\\Ly1P\u001aM\u0003r'oBT|w?W\u001e[\u001cb U\u0016";
        Object[] objectArray2 = objectArray;
        objectArray[209] = "\"\u0010Z\u001b\u001bn$\u0014RSb\u049c\u0018N\u0018\u001e\bn\"H\u0019[\u001b";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Translate.C(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                Translate.j[n] = clazz = Class.forName(k[n]);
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
        Field field = Translate.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Translate.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Translate.C(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = Translate.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Translate.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Translate.o(clazz3, string2, clazz2)) != null) {
                    Translate.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Translate.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Translate.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Translate.D(507446247623046L, 0L);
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
        Method method = Translate.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Translate.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Translate.C(l, l2);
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
                clazz3 = Translate.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Translate.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Translate.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Translate.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Translate.D(507446247623046L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Translate.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Translate.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Translate.D(507446247623046L, 0L);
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
            if (c == '\u00e9' || c == '\u00a4' || c == '\u00da' || c == 'u') {
                field = Translate.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00da' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Translate.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Translate.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Translate" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Translate.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Translate.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Translate.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

