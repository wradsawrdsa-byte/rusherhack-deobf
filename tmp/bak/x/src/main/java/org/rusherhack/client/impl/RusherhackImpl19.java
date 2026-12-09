/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonObject;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.Rusherhack$2;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.api.plugin.IPlugin;
import org.rusherhack.client.impl.RusherhackImpl29;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl19 {
    private final HashSet<RusherhackImpl31> string114;
    private final HashSet<RusherhackImpl31> field453;
    private static final File field307;
    private final HashSet<RusherhackImpl31> field209;
    public static final boolean field591;
    private final HashMap<IPlugin, RusherhackImpl31> H;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static RusherhackImpl31 field311(JsonObject object) {
        CallSite callSite;
        JsonObject jsonObject;
        long l;
        block43: {
            block44: {
                CallSite callSite2;
                block41: {
                    block42: {
                        block39: {
                            block40: {
                                block37: {
                                    block38: {
                                        block35: {
                                            block36: {
                                                block33: {
                                                    block34: {
                                                        block31: {
                                                            block32: {
                                                                l = a ^ 0x21509E70C00EL;
                                                                callSite2 = RusherhackImpl19.b("\u00a5", (long)1236830240178782273L, (long)l);
                                                                JsonObject jsonObject2 = jsonObject = object;
                                                                long unused0 = 0x735E03BF599EA7BCL ^ l;
                                                                object = RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("\u00d9", (Object)jsonObject2, (Object)RusherhackImpl19.b("\u00a5", "Plugin-Class", (long)1237080514163598919L, (long)l), (long)1232938023500742184L, (long)l), (long)1236443695877961859L, (long)l);
                                                                object = new RusherhackImpl31((String)object);
                                                                try {
                                                                    try {
                                                                        long unused1 = 0x74FA320F5FD48DE2L ^ l;
                                                                        callSite = RusherhackImpl19.b("\u00d9", (Object)jsonObject2, (Object)RusherhackImpl19.b("\u00a5", "Jfib", (long)1236567683834232514L, (long)l), (long)1232886548483829965L, (long)l);
                                                                        if (callSite2 == false) break block31;
                                                                        if (callSite == false) break block32;
                                                                    }
                                                                    catch (class_151 class_1512) {
                                                                        throw RusherhackImpl19.b("\u00a5", (Object)class_1512, (long)1234796329810758704L, (long)l);
                                                                    }
                                                                    long unused2 = 0x6BD3F8A245F40DE6L ^ l;
                                                                    RusherhackImpl19.b("\u00d9", (Object)object, (Object)RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("\u00d9", (Object)jsonObject, (Object)RusherhackImpl19.b("\u00a5", "zHYL", (long)1237080514163598919L, (long)l), (long)1232938023500742184L, (long)l), (long)1236443695877961859L, (long)l), (long)1239200013079629582L, (long)l);
                                                                }
                                                                catch (class_151 class_1513) {
                                                                    throw RusherhackImpl19.b("\u00a5", (Object)class_1513, (long)1234796329810758704L, (long)l);
                                                                }
                                                            }
                                                            long unused3 = 0x277D092C4E6647B5L ^ l;
                                                            callSite = RusherhackImpl19.b("\u00d9", (Object)jsonObject, (Object)RusherhackImpl19.b("\u00a5", "Qauwnki", (long)1236567683834232514L, (long)l), (long)1232886548483829965L, (long)l);
                                                        }
                                                        try {
                                                            try {
                                                                if (callSite2 == false) break block33;
                                                                if (callSite == false) break block34;
                                                            }
                                                            catch (class_151 class_1514) {
                                                                throw RusherhackImpl19.b("\u00a5", (Object)class_1514, (long)1234796329810758704L, (long)l);
                                                            }
                                                            long unused4 = 0x35FDB50FAF7A66CFL ^ l;
                                                            RusherhackImpl19.b("\u00d9", (Object)object, (Object)RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("\u00d9", (Object)jsonObject, (Object)RusherhackImpl19.b("\u00a5", "Version", (long)1237080514163598919L, (long)l), (long)1232938023500742184L, (long)l), (long)1236443695877961859L, (long)l), (long)1239096406884253300L, (long)l);
                                                        }
                                                        catch (class_151 class_1515) {
                                                            throw RusherhackImpl19.b("\u00a5", (Object)class_1515, (long)1234796329810758704L, (long)l);
                                                        }
                                                    }
                                                    long unused5 = 0x79C6ACADD209E172L ^ l;
                                                    callSite = RusherhackImpl19.b("\u00d9", (Object)jsonObject, (Object)RusherhackImpl19.b("\u00a5", "Catgumwpnki", (long)1236567683834232514L, (long)l), (long)1232886548483829965L, (long)l);
                                                }
                                                try {
                                                    try {
                                                        if (callSite2 == false) break block35;
                                                        if (callSite == false) break block36;
                                                    }
                                                    catch (class_151 class_1516) {
                                                        throw RusherhackImpl19.b("\u00a5", (Object)class_1516, (long)1234796329810758704L, (long)l);
                                                    }
                                                    long unused6 = 0x4DF60F7441DE1331L ^ l;
                                                    RusherhackImpl19.b("\u00d9", (Object)object, (Object)RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("\u00d9", (Object)jsonObject, (Object)RusherhackImpl19.b("\u00a5", "mQZW[]Y@@[G", (long)1237080514163598919L, (long)l), (long)1232938023500742184L, (long)l), (long)1236443695877961859L, (long)l), (long)1235891837955619525L, (long)l);
                                                }
                                                catch (class_151 class_1517) {
                                                    throw RusherhackImpl19.b("\u00a5", (Object)class_1517, (long)1234796329810758704L, (long)l);
                                                }
                                            }
                                            long unused7 = 0x4F58EA364674D969L ^ l;
                                            callSite = RusherhackImpl19.b("\u00d9", (Object)jsonObject, (Object)RusherhackImpl19.b("\u00a5", "RVK", (long)1236567683834232514L, (long)l), (long)1232886548483829965L, (long)l);
                                        }
                                        try {
                                            try {
                                                if (callSite2 == false) break block37;
                                                if (callSite == false) break block38;
                                            }
                                            catch (class_151 class_1518) {
                                                throw RusherhackImpl19.b("\u00a5", (Object)class_1518, (long)1234796329810758704L, (long)l);
                                            }
                                            long unused8 = 0x30C8EC15C036BB2BL ^ l;
                                            RusherhackImpl19.b("\u00d9", (Object)object, (Object)RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("\u00d9", (Object)jsonObject, (Object)RusherhackImpl19.b("\u00a5", "|fe", (long)1237080514163598919L, (long)l), (long)1232938023500742184L, (long)l), (long)1236443695877961859L, (long)l), (long)1236263287654959892L, (long)l);
                                        }
                                        catch (class_151 class_1519) {
                                            throw RusherhackImpl19.b("\u00a5", (Object)class_1519, (long)1234796329810758704L, (long)l);
                                        }
                                    }
                                    long unused9 = 0x7864582C10232B6DL ^ l;
                                    callSite = RusherhackImpl19.b("\u00d9", (Object)jsonObject, (Object)RusherhackImpl19.b("\u00a5", "Fqslhvt", (long)1236567683834232514L, (long)l), (long)1232886548483829965L, (long)l);
                                }
                                try {
                                    try {
                                        if (callSite2 == false) break block39;
                                        if (callSite == false) break block40;
                                    }
                                    catch (class_151 class_15110) {
                                        throw RusherhackImpl19.b("\u00a5", (Object)class_15110, (long)1234796329810758704L, (long)l);
                                    }
                                    long unused10 = 0x73782E5B0FEA59CCL ^ l;
                                    RusherhackImpl19.b("\u00d9", (Object)object, (Object)((String[])RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("k", (long)1237493091322017939L, (long)l), (Object)RusherhackImpl19.b("\u00d9", (Object)jsonObject, (Object)RusherhackImpl19.b("\u00a5", "hA]\\FFZ", (long)1237080514163598919L, (long)l), (long)1238462795210894989L, (long)l), String[].class, (long)1235789425066219965L, (long)l)), (long)1234289211898351111L, (long)l);
                                }
                                catch (class_151 class_15111) {
                                    throw RusherhackImpl19.b("\u00a5", (Object)class_15111, (long)1234796329810758704L, (long)l);
                                }
                            }
                            long unused11 = 0x7C959E352B1D8E93L ^ l;
                            callSite = RusherhackImpl19.b("\u00d9", (Object)jsonObject, (Object)RusherhackImpl19.b("\u00a5", "Injbgueap*Rbvtmhjt", (long)1236567683834232514L, (long)l), (long)1232886548483829965L, (long)l);
                        }
                        try {
                            try {
                                if (callSite2 == false) break block41;
                                if (callSite == false) break block42;
                            }
                            catch (class_151 class_15112) {
                                throw RusherhackImpl19.b("\u00a5", (Object)class_15112, (long)1234796329810758704L, (long)l);
                            }
                            long unused12 = 0x497BF67DE6726297L ^ l;
                            RusherhackImpl19.b("\u00d9", (Object)object, (Object)((String[])RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("k", (long)1237493091322017939L, (long)l), (Object)RusherhackImpl19.b("\u00d9", (Object)jsonObject, (Object)RusherhackImpl19.b("\u00a5", "Minecraft-Versions", (long)1237080514163598919L, (long)l), (long)1238462795210894989L, (long)l), String[].class, (long)1235789425066219965L, (long)l)), (long)1233067289572598422L, (long)l);
                        }
                        catch (class_151 class_15113) {
                            throw RusherhackImpl19.b("\u00a5", (Object)class_15113, (long)1234796329810758704L, (long)l);
                        }
                    }
                    long unused13 = 0x24CA3C1EDA5FD8ADL ^ l;
                    callSite = RusherhackImpl19.b("\u00d9", (Object)jsonObject, (Object)RusherhackImpl19.b("\u00a5", "Mixin-Configs", (long)1236567683834232514L, (long)l), (long)1232886548483829965L, (long)l);
                }
                try {
                    try {
                        if (callSite2 == false) break block43;
                        if (callSite == false) break block44;
                    }
                    catch (class_151 class_15114) {
                        throw RusherhackImpl19.b("\u00a5", (Object)class_15114, (long)1234796329810758704L, (long)l);
                    }
                    long unused14 = 0xC6355EFC648E35L ^ l;
                    RusherhackImpl19.b("\u00d9", (Object)object, (Object)((String[])RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("k", (long)1237493091322017939L, (long)l), (Object)RusherhackImpl19.b("\u00d9", (Object)jsonObject, (Object)RusherhackImpl19.b("\u00a5", "Mixin-Configs", (long)1237080514163598919L, (long)l), (long)1238462795210894989L, (long)l), String[].class, (long)1235789425066219965L, (long)l)), (long)1235831472126685821L, (long)l);
                }
                catch (class_151 class_15115) {
                    throw RusherhackImpl19.b("\u00a5", (Object)class_15115, (long)1234796329810758704L, (long)l);
                }
            }
            long unused15 = 0x7C0350C8C7D986E6L ^ l;
            callSite = RusherhackImpl19.b("\u00d9", (Object)jsonObject, (Object)RusherhackImpl19.b("\u00a5", "Fgdatw*Sn`bjbvt", (long)1236567683834232514L, (long)l), (long)1232886548483829965L, (long)l);
        }
        try {
            if (callSite != false) {
                long unused16 = 0x4B0BAB8202FD737CL ^ l;
                RusherhackImpl19.b("\u00d9", (Object)object, (Object)((String[])RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("k", (long)1237493091322017939L, (long)l), (Object)RusherhackImpl19.b("\u00d9", (Object)jsonObject, (Object)RusherhackImpl19.b("\u00a5", "Access-Wideners", (long)1237080514163598919L, (long)l), (long)1238462795210894989L, (long)l), String[].class, (long)1235789425066219965L, (long)l)), (long)1233090978607714971L, (long)l);
            }
        }
        catch (class_151 class_15116) {
            throw RusherhackImpl19.b("\u00a5", (Object)class_15116, (long)1234796329810758704L, (long)l);
        }
        return object;
    }

    public Collection<RusherhackImpl31> field116() {
        long l = a ^ 0x464DC6F0D4EBL;
        return RusherhackImpl19.b("h", (Object)this, (long)416674068617850786L, (long)l);
    }

    public Collection<RusherhackImpl31> string154() {
        long l = a ^ 0x47555096297L;
        return RusherhackImpl19.b("h", (Object)this, (long)-5496876360537594783L, (long)l);
    }

    private /* synthetic */ void lambda$load$0(HashMap hashMap, Rusherhack$2 object, ClassLoader object2) {
        long l = a ^ 0xF555BE0A924L;
        RusherhackImpl19 c_5BB6CC = object3;
        Object object3 = object;
        object = c_5BB6CC;
        object3 = RusherhackImpl19.b("\u00d9", (Object)object3, (long)8650813991603758351L, (long)l);
        RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("h", (Object)object, (long)8648912133889004141L, (long)l), (Object)object3, (long)8648165151953103162L, (long)l);
        RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("h", (Object)object, (long)8648080284136501202L, (long)l), (Object)object3, (long)8648165151953103162L, (long)l);
        try {
            CallSite callSite = RusherhackImpl19.b("\u00d9", (Object)object3, (long)8649606181414289301L, (long)l);
            object2 = (IPlugin)((Object)RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("\u00d9", (Object)object2, (Object)RusherhackImpl29.a((String)((Object)callSite)), (long)8647096707499318057L, (long)l), (Object)new Class[3 >> 2], (long)8647612031527310419L, (long)l), (Object)new Object[3 & 4], (long)8651291758812250186L, (long)l));
            RusherhackImpl19.b("\u00d9", (Object)hashMap, (Object)object2, (Object)object3, (long)8647963606430761067L, (long)l);
            return;
        }
        catch (Exception exception) {
            RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("h", (Object)object, (long)8653970285918409647L, (long)l), (Object)object3, (long)8648165151953103162L, (long)l);
            long unused0 = 0x4F9770041756EF71L ^ l;
            Object[] objectArray = new Object[2];
            objectArray[3 ^ 3] = RusherhackImpl19.b("\u00d9", (Object)object3, (long)8650163518512678131L, (long)l);
            objectArray[3 & 5] = exception;
            RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("k", (long)8651053895441665212L, (long)l), (Object)RusherhackImpl19.b("\u00a5", "Bvuku$tpfvsmic'ghvb$whrcnj=$|4z", (long)8647762050903889896L, (long)l), (Object)objectArray, (long)8649887233728092523L, (long)l);
            return;
        }
    }

    public Collection<RusherhackImpl31> invoke33() {
        long l = a ^ 0x76F741CFCA4L;
        return RusherhackImpl19.b("h", (Object)this, (long)3285688352594953775L, (long)l);
    }

    private /* synthetic */ void lambda$load$1(IPlugin iPlugin, RusherhackImpl31 object) {
        Object object2;
        CallSite callSite;
        CallSite callSite2;
        CallSite callSite3;
        long l;
        block5: {
            block4: {
                l = a ^ 0x21D14F8F663L;
                RusherhackImpl19 c_5BB6CC = object3;
                Object object3 = object;
                object = c_5BB6CC;
                try {
                    callSite3 = RusherhackImpl19.b("k", (long)2830999340159800315L, (long)l);
                    callSite2 = RusherhackImpl19.b("\u00d9", (Object)object3, (long)2831779741779205044L, (long)l);
                    callSite = RusherhackImpl19.b("\u00d9", (Object)object3, (long)2832430127267201250L, (long)l);
                    if (RusherhackImpl19.b("\u00d9", (Object)object3, (long)2832282895617164077L, (long)l) != null) break block4;
                    object2 = "";
                    break block5;
                }
                catch (Throwable throwable) {
                    throw RusherhackImpl19.b("\u00a5", (Object)throwable, (long)2832698151077132893L, (long)l);
                }
            }
            long unused0 = 0x3854FC2AEA49D4CCL ^ l;
            long unused1 = 0x12B9EE31767CF0A4L ^ l;
            object2 = " by " + (String)((Object)RusherhackImpl19.b("\u00a5", (Object)RusherhackImpl19.b("\u00a5", "('", (long)2829395864175413423L, (long)l), (Object)RusherhackImpl19.b("\u00d9", (Object)object3, (long)2832282895617164077L, (long)l), (long)2830173464827254211L, (long)l));
        }
        String string = object2;
        CallSite callSite4 = callSite;
        CallSite callSite5 = callSite2;
        long unused2 = 0x4B3E7D9699CE4A47L ^ l;
        RusherhackImpl19.b("\u00d9", (Object)callSite3, (Object)("Loading plugin " + (String)((Object)callSite5) + " " + (String)((Object)callSite4) + string), (long)2829969926704081519L, (long)l);
        try {
            RusherhackImpl19.b("\u00d9", (Object)iPlugin, (long)2828685986421218818L, (long)l);
            RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("h", (Object)object, (long)2829645853607837336L, (long)l), (Object)iPlugin, (Object)object3, (long)2829580377374826284L, (long)l);
            return;
        }
        catch (Throwable throwable) {
            RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("h", (Object)object, (long)2836732679358745832L, (long)l), (Object)object3, (long)2829238214597539453L, (long)l);
            long unused3 = 0x408846C4E83E9021L ^ l;
            Object[] objectArray = new Object[3];
            objectArray[2 & 5] = RusherhackImpl19.b("\u00d9", (Object)object3, (long)2831779741779205044L, (long)l);
            objectArray[3 >> 1] = RusherhackImpl19.b("\u00d9", (Object)object3, (long)2832430127267201250L, (long)l);
            objectArray[2] = throwable;
            RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("k", (long)2830999340159800315L, (long)l), (Object)RusherhackImpl19.b("\u00a5", "Failed to load plugin {0} {1}", (long)2830474303127900202L, (long)l), (Object)objectArray, (long)2832095475288819244L, (long)l);
            return;
        }
    }

    public HashMap<IPlugin, RusherhackImpl31> field105() {
        long l = a ^ 0x283F6842248L;
        return RusherhackImpl19.b("h", (Object)this, (long)-905246101428278605L, (long)l);
    }

    private boolean method34(File object) {
        long l = a ^ 0x17E73874F743L;
        RusherhackImpl19 c_5BB6CC = object2;
        Object object2 = object;
        object = c_5BB6CC;
        long unused0 = 0x2A26FD05CA378DAAL ^ l;
        return (boolean)RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("\u00d9", (Object)object2, (long)2774211709870147937L, (long)l), (Object)RusherhackImpl19.b("\u00a5", "*meu", (long)2766368464186542479L, (long)l), (long)2773920689970743015L, (long)l);
    }

    @Subscribe
    public void string153(EventRusherHack$Unload object) {
        block6: {
            long l = a ^ 0x2F53082D7611L;
            CallSite callSite = RusherhackImpl19.b("\u00a5", (long)-6396254252790860030L, (long)l);
            RusherhackImpl19 c_5BB6CC = object2;
            Object object2 = object;
            object = c_5BB6CC;
            Object object3 = object2 = RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("h", (Object)object, (long)-6397707798114320662L, (long)l), (long)-6398955250413015296L, (long)l), (long)-6397019091346746708L, (long)l);
            try {
                while (true) {
                    try {
                        if (RusherhackImpl19.b("\u00d9", (Object)object3, (long)-6396587256055894707L, (long)l) == false) break;
                        RusherhackImpl19.b("\u00d9", (Object)((IPlugin)((Object)RusherhackImpl19.b("\u00d9", (Object)object2, (long)-6396450422237688433L, (long)l))), (long)-6395137448685451760L, (long)l);
                        if (callSite != false) break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl19.b("\u00a5", (Object)class_1512, (long)-6395693405278684625L, (long)l);
                    }
                    object3 = object2;
                }
            }
            catch (class_151 class_1513) {
                throw RusherhackImpl19.b("\u00a5", (Object)class_1513, (long)-6395693405278684625L, (long)l);
            }
            Object object4 = object;
            RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("h", (Object)object4, (long)-6397707798114320662L, (long)l), (long)-6398770595966026248L, (long)l);
            RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("h", (Object)object4, (long)-6398986401739125416L, (long)l), (long)-6395754369738359136L, (long)l);
        }
    }

    /*
     * Exception decompiling
     */
    public static RusherhackImpl31 field450(File var0) {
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

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public void string81() {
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

    public RusherhackImpl19() {
        long l = a ^ 0x45C804978EL;
        RusherhackImpl19 c_5BB6CC = this;
        this.H = new HashMap();
        RusherhackImpl19 c_5BB6CC2 = this;
        c_5BB6CC.string114 = new HashSet();
        RusherhackImpl19 c_5BB6CC3 = this;
        this.field209 = new HashSet();
        RusherhackImpl19 c_5BB6CC4 = this;
        this.field453 = new HashSet();
        if (RusherhackImpl19.b("k", (long)5092254124813304549L, (long)l) != false) {
            RusherhackImpl19.b("\u00d9", (Object)RusherhackImpl19.b("k", (long)5093008106809416430L, (long)l), (Object)this, (long)5094239052035675487L, (long)l);
        }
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1C52;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl19", exception);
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
            RusherhackImpl19.c[n2] = RusherhackImpl19.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl19.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl19" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 63;
            case 1 -> 10;
            case 2 -> 5;
            case 3 -> 1;
            case 4 -> 4;
            case 5 -> 36;
            case 6 -> 30;
            case 7 -> 42;
            case 8 -> 55;
            case 9 -> 7;
            case 10 -> 62;
            case 11 -> 49;
            case 12 -> 44;
            case 13 -> 32;
            case 14 -> 8;
            case 15 -> 19;
            case 16 -> 16;
            case 17 -> 28;
            case 18 -> 53;
            case 19 -> 51;
            case 20 -> 50;
            case 21 -> 22;
            case 22 -> 26;
            case 23 -> 11;
            case 24 -> 60;
            case 25 -> 47;
            case 26 -> 0;
            case 27 -> 17;
            case 28 -> 45;
            case 29 -> 21;
            case 30 -> 34;
            case 31 -> 14;
            case 32 -> 35;
            case 33 -> 13;
            case 34 -> 24;
            case 35 -> 31;
            case 36 -> 52;
            case 37 -> 41;
            case 38 -> 23;
            case 39 -> 18;
            case 40 -> 12;
            case 41 -> 27;
            case 42 -> 54;
            case 43 -> 25;
            case 44 -> 15;
            case 45 -> 38;
            case 46 -> 56;
            case 47 -> 33;
            case 48 -> 39;
            case 49 -> 43;
            case 50 -> 57;
            case 51 -> 58;
            case 52 -> 3;
            case 53 -> 40;
            case 54 -> 9;
            case 55 -> 61;
            case 56 -> 59;
            case 57 -> 48;
            case 58 -> 37;
            case 59 -> 6;
            case 60 -> 46;
            case 61 -> 20;
            case 62 -> 2;
            default -> 29;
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
        RusherhackImpl19.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "S\u001e0I~eM\u0016*\u0006\u0018qJ\u0017\u0015M$";
        objectArray[1] = "\u0016O\u0017\u000f\u0006T\u001d@\u0006@gZ\u0016K\u0002\u001a";
        objectArray[2] = Boolean.TYPE;
        RusherhackImpl19.f[2] = "java/lang/Boolean";
        objectArray[3] = "mDZA\r\u0017q^X\u001d\u0017\u0003a]\u0013\f\u0010\u0010g\u0018Q\u0000\u0018\u0005kXZA6.mQ";
        objectArray[4] = "`GS,3'kHBcN?xOK*";
        objectArray[5] = "n_F\u0004e7\u001b\u007fM\u000btxzqF\u0000p\"\u000e";
        objectArray[6] = Void.TYPE;
        RusherhackImpl19.f[6] = "java/lang/Void";
        objectArray[7] = "X\r\u001b\r\f[D\u0017\u0019Q\u0016OT\u0014R@\u0012GR\u0011\b\r\u0017CG\u0013R\u03ab";
        objectArray[8] = "d !]7)x:#\u0001-=h9h\u0010)5n<2],1{>h\u0213";
        objectArray[9] = ".D\u0011qy;2^\u0013-c/\"]X<g'$X\u0002qj>(\u0018\u0003+b\"2\u0018?1{;5t\u00036g*$D";
        objectArray[10] = "u\u0005U\u0006\u001bvi\u001fWZ\u0001by\u001c\u001cK\u0006q\u007fY^G\u000eds\u0019U\u0006%l}\u0010WZ";
        objectArray[11] = "E*\u0011_IYN%\u0000\u0010$]N94[\u0016@J%\u0004[";
        objectArray[12] = "{@\u00067jZ\u000e`\r8{\u0015cd\r$O^Qy\t8\u007f^\u001b";
        objectArray[13] = "G,*\bDJ[6(T^^K5cEZVM09\b\u0469";
        objectArray[14] = "e\u001cJg\u0017jn\u0013[(mn}\u0012Kg[jj";
        objectArray[15] = "\u0012}\u0016\u001e\u0005=g]\u001d\u0011\u0014r\u001aE\u000e\u0016\u001d;r";
        objectArray[16] = "@_Vr\u001d^\\ET.\u0007JLF\u001f?\u0003BJCEr\u000e[F\u0003A0\u001aLFC\u001f\u0015?GZJX2";
        objectArray[17] = "\u0013{=6\u000b#\u000fa?j\u00117\u001fbt{\u0015?\u0019g.6\u0018&\u0015'(}\u00172\u0019{t\\\u000b7\u000bD5|\u001c";
        objectArray[18] = "\u000e';Zs|\u0010/!\u0015\u0015h\u0017.\u0000Z-";
        objectArray[19] = "l-y^Akr%c\u0011&jc>nK\u0000l";
        objectArray[20] = Integer.TYPE;
        RusherhackImpl19.f[20] = "java/lang/Integer";
        objectArray[21] = "\u000bk?p)\"\u0015c%?T2\u0015";
        objectArray[22] = "_q{mH\u0015*QpbYZWIceP\u0013?";
        objectArray[23] = "R\t\u0002\t|\u0007^\u0001\u0003B5\u000fB\t\u0001\tQ\u001b^\b Eq\rR\u0012";
        objectArray[24] = "w-n+`v{%o`)~g-m+Mj{,Bwuxm";
        objectArray[25] = "\n&\u0010\u000b\u001c4\u0016<\u0012W\u0006 \u0006?YF\u0002(\u0000:\u0003\u000b\u000f1\fz\u0014J\u0000'\f3Yo\u001d.\u000b\u0017\u0018K\b(\u0002!\u0005D\u001a(\n:";
        objectArray[26] = "U'r \u0011OY/skXGE'q 1SY&";
        objectArray[27] = "O\u00109\u0010dqC\u00188[-y_\u0010:\u0010ImC\u0011\u0004LjsE\u000b=Hf";
        objectArray[28] = "(SXuy\u0005]sSzhJ k@}a\u0003H";
        objectArray[29] = "!0\u001b\\P\u0012-8\u001a\u0017\u0019\u001a10\u0018\\}\u000e-13\u001eR\u0010'1\u0002";
        objectArray[30] = "lCe#azgLtl\fzgQ`";
        objectArray[31] = "1\u000f\u0019p16D/\u0012\u007f y97\u0001x)0Q";
        objectArray[32] = "/.G4}\u0006Z\u000eL;lI'\u0016_<e\u0000O";
        objectArray[33] = "hd\u0010fCgm+ n\u0001k";
        objectArray[34] = "$Jx\u007f~[8Pz#dO(S12`G.Vk\u007feC;T1\u0129";
        objectArray[35] = "#v\b{il=~\u00124!l't\ns(wgU\u0017Y(w:b\u0013\u007f5";
        objectArray[36] = "\u000e0OfPf{\u0015J)`n9\u0019\u001e";
        objectArray[37] = "3Mq\u0014QYFmz\u001b@\u0016;ui\u001cI_S";
        objectArray[38] = "\"\\a.FtW|j!W;*dy&^rB";
        objectArray[39] = "(\tHv 9(\t_*,62B_4,#53\nlui";
        objectArray[40] = "*^\u0001\u001bI$_~\n\u0014Xk\"f\u0019\u0013Q\"J";
        objectArray[41] = "eS*dd\u001byI(8~\u000fiJc)z\u0007oO9dQ";
        objectArray[42] = "B\"y]PuB\"n\u0001\\zXin\u001f\\o_\u0018<F\b";
        objectArray[43] = "i) T' u3\"\b=4e0i\u00199<c53T\u0328";
        objectArray[44] = ">\u0001\r\ted5\u000e\u001cF\bd5\u0013\b$$i0\u0005\t";
        objectArray[45] = "zU\u0001Qy\u0007\u000fu\n^hHbu\nC|]";
        objectArray[46] = "LkJed\fGd[*8\u0005@fYg>NeeRw>\u0012SiHk8";
        objectArray[47] = "o\u001f[:qq\u001a?P5`>{1[>dd\u000f";
        objectArray[48] = "\u0013\u0018k\u0016r]\u001f\u0010j];U\u0003\u0018h\u0016fF\u0002\u0012gU;x\u0003\u0018hjpS\u0014\u0012t";
        objectArray[49] = "z^9U\u0015.qQ(\u001aI'vS*WOlDF?Q";
        objectArray[50] = "g66V}rby\tY#ny\u00044E6z`";
        objectArray[51] = "e`i/3i{hs`gu\u007f/E'mZfmz";
        objectArray[52] = "R\f\u001e;z:L\u0004\u0004t.&HC23$\nV\u0019\u001a#";
        objectArray[53] = "V\"_g\"3]-N(_&O7Lk";
        objectArray[54] = "\u0005\u0014\u001c:\u0017\u0019\u0019\u000e\u001ef\r\r\t\rUw\n\u001e\u000fH\u001eb\u0000\u0002\u001eH>b\u0000\u0002\u001e$\u000eg";
        objectArray[55] = "E7o\rUvG.<Z2\u02d3x&9\u0004I'\u0017p4\u0003\tNE)o\u0005K*\u0019,5\u00072";
        objectArray[56] = "^Io<+(\u0002L5>R\u0273c\u00129`8(\u0003V* ,L_\u0019i7c(\nQ?>R";
        objectArray[57] = "/u\bH\bDg \u0011NB&m1\u0003\b\u0011\\w&\u0004s\u000bEr0\r\u0003\u0000\u0017kLUC@L'(\u0000\u000b\u0016E\u0016";
        objectArray[58] = "-\t \u0007\\Oq\fz\u0005%\u03e1\u0010Rv[OOp\u0016e\u001b[+,Y&\f\u0014Oy\u0011p\u0005%";
        objectArray[59] = "a{m//mli~}TijjE/1k\u0007-i{>bgiz;*\u0006";
        objectArray[60] = "k,U\u00049\bi5\u0006S^\u0409V;\u0004\u001f<U/*\u0015\u0004";
        objectArray[61] = "]CVM\u0003FCO@\u0011m\u0137:CO\u0011\fE^\u001fJK\u000e<P\u0004FO\u000f]\\\u0017\u0011\u0013m";
        objectArray[62] = "\u001e5|P~2D$y\tD6H.z0\u007f#\u001c>xP;0\\*\u001c\ftsKexY<%BT";
        objectArray[63] = "Ro\u0004h\u007f\u0000\u0016|D|\u001b\r\u000fiB]z\u001c\t\u0005\u0002h&\n\reF{f\u001ei<E<z[\u0016hPg `";
        objectArray[64] = "1GT\u001bK!$\u001d\n\u001c%09\u0016S\u001f%gmAPTA2%\u0017Ye";
        objectArray[65] = "I\u0001(~sx\u0010\u001d}?KXr*V\u000e*|C\u001fqg!sL\u0004";
        objectArray[66] = "\u001d\u0011+q#C\u0011\u0002|-AE\u0011/%z-\"K[xypF\u001e\u0013.pA";
        objectArray[67] = " #\u0018g8\n-1\u000b5C\u0005'5\n@\"\u0005+5vv*\u0005*(HurX/N";
        objectArray[68] = "P!b\u001fz\fR81H\u001d\u0464m63\u0004\u007fQ\u0014'\"\u001f";
        objectArray[69] = "G\u001e]/2\u0015RD\u0003(\\\fFSh< oF]\n6=PPF\f4\\";
        objectArray[70] = "`bH\u0006v\u0014<g\u0012\u0004\u000f\u0399]y\u0018^w\u00127iE\u001a2p";
        objectArray[71] = "$D0/\u007fFh\u0000+0\u001b\u0563\u0015Ah6 Ww\t=/&\u001d";
        objectArray[72] = "\u0012\u0003.rs\u0001\u0010\u001a}%\u0014\u01c1/\u0014\u007fiv\\V\u0005nr";
        objectArray[73] = "^\u001cF<|jO\r]^p\u007f[qE=}oS\u0001Nod\u0013\u000e\r\n?\"lZ\u0018Qe\u0019";
        objectArray[74] = "\u001exM\u0006%H\u001ca\u001eQB\u02dd#`\u001c\u0001+\u000bHm\u000e\u0012yp\u001azO\u000ey\u000fNo\u0014TB";
        objectArray[75] = "\u001eD;>R\u0007\u001c\u0010v?\"\u000e\b\u0012=0\"Y\\O,lF\f\u0014\u0019%]";
        objectArray[76] = "\u0017-bHF\u007f\u0017ft]9b\u0006+sVUPRi-\u000e\u0002\u0007\u0011hcK\u0001:\u0014m#S9";
        objectArray[77] = "z\u000e\u001eT\u0007ew\u001c\r\u0006|cl\u0002\u000bA\u0007\u000e%\u001fN\\Gqq\n\u0015\u0006|";
        objectArray[78] = "\u0010\u0006Y11!\b\u001f\u0007;\nv\u000f\u001bw'vc\u0013g\u0001+7s\u0006\u0007E8wgb^\u0002'm~\u0002\u0003C=2&b";
        objectArray[79] = "\u0013\u0001\u000eJ\u001dIE\f\t\ntI\u0011\u0017'J6]\u001b\r'K\u000eO\rkU[IL\u0018\u000b\u0011H\tX|\u000bU\u0001\u0014@\u000eQ\u001e\b\u0006&";
        objectArray[80] = "?Vz)\f\u001dcS +u\u0575\u0002\r,u\u001f\u001dbI?5\u000by>\u0006|\"D\u001dkN*+u";
        objectArray[81] = "+Tm$\u0019%>\u001553!q\"\u0010F,Jz&\u0016g-jy)\u0017v;\\u3\u000bpA_.5\u0015vxPpw\r\n?^w3\u0011;=\u001fr!l";
        objectArray[82] = "Mw\u0012\u007f@F\u0013p\u00024<GAw'tgTVj\b`<\u0013F6\u0004k\\WUv\u0010\u000f";
        objectArray[83] = "\u001c\t\u000bDgX]\u001cTF]IA\u001fl\u0000%XW\u001eL\u00060L-BMAd\u001aU\u0003X\u001ef \u0011C\r\u0017lDD\u000b[\u001e]";
        objectArray[84] = "Y\u0006\u0005(_fBA_{=p2\u0004\b-W8R@\u001bmC\\\tU_zY<MF\u001fn=";
        objectArray[85] = "WID\u0007n\u0001OP\u001a\rUVHTf\u0011-DYs[\r8P@(\u001eO3^BHC\u000e)\u0001\u001a(UF(ZUJW\u0012e[%";
        objectArray[86] = "\u0007{\u0006\r3\u0010\u0012!X\n]\u0012\u0016;h\u0002>\u000e\u0017#\u0018\tl\u0017k6\u000b\u0017!\u000e\u001b=Y\u000e]\u001b\b#\u0014\u0017-\u0010Z:h";
        objectArray[87] = "^aU\by\u001c\\x\u0006_\u001edcsU\u000f`J\u0019f\u000fQg";
        objectArray[88] = ")kF\u0015\u0000 un\u001c\u0017y\u043d\u0014g\bE\u001e?~qA\t\u0012D";
        objectArray[89] = "oO\u001b\u007fX6d@\u0014d91tC\u0014OB8h$\u0001mRd4JLrF:\u000eU\u001fv^17U\u00177C_\u007fG\u0015q]/t\u0015\f\r";
        objectArray[90] = "L9\"2\u0001\u0004\ba1`?\\V47\u0012[QJ&[bU\u0005[9;&FEO]?aX]\tf* \u0000J1";
        objectArray[91] = "\u0016q?[],Sv?W=f(5(\tW.Hq;ICJ\u0013d\u007f^Y*Ww?J=";
        objectArray[92] = " 9*F\"Gz(/\u001f\u0018]y6-&#V\"2.FgEb&J\u001a(\u0006ui.O`P|X";
        objectArray[93] = "k-~{\u0003\ri4-,d\u0519Vj>,\u0005\u000e)>+w_";
        objectArray[94] = "?|D\u0015.\u0005{o\u0004\u0001J\b}k\u0010\u001b1$kp\u001e\u0005'.mm\u0014\u007fq\u000f9|\u001d\u001f5\u001cyhyF6[e-\u0006\u0012#\u0000?\u0016";
        objectArray[95] = "cZshD='I3| ??Q(\u0002\u001f\"6\u0001/dO1?]N2_17J/3@0:0uh\u001d7<P1{]#X";
        objectArray[96] = "u\u00191gyAiQ<qCLt\u0010,\u001c2I}\u001c4l9\u001bd`";
        objectArray[97] = "%\u0013C\\\u0007==\n\u001dV<n3\u0015[A<9gHJ\u001dXl/\u001eC,";
        objectArray[98] = ")\u0005Q\u000b<zeAJ\u0014X\u0535\u0018\u0006Q\u00138#c\\@\u0016a";
        objectArray[99] = ":5lv\u0016\u0004f06to\u03ff\u00079\"&\b\u001bm/kj\u0004`";
        objectArray[100] = "S\u0010#F\u0007\u001d\u001fT8Yc\u0296bJ/P\n\u0005\tG=CX";
        objectArray[101] = "\u0015G>F\u00196\u0000\u001d`Aw\"\u001e\u0001\u001dQ\u001c,y\u001c?\u0006\t>\u0006Jh\u0006KLEKjRF(\u0010\u0003<[w";
        objectArray[102] = "2#.V-}0b+DP*!#\u0006L+0%:,GP<q=zQ>,5a(*!/( #Z*}1\\";
        objectArray[103] = "\u0006Kk\u0012 \u000f\u001a\u0003f\u0004\u001a\u0004\u0003IL\u0004j\u0018j\u000bvW{_\u0015_c\f!d";
        objectArray[104] = "X\u0002\\:EgN\u0019Z8$9I\u0010\u001f4X?O}\t$E#\u000f\u0016\u0015lH55";
        objectArray[105] = "F?+F6.M0$]W)]3$v, AT\"N.(I?\"_j!'0yS2\u007f\u001c%8\u000b%GV7%H37]e<4";
        objectArray[106] = "\u0014\u001b7&\u007feH\u001em$\u0006\u0512)\u0000g~~cC\u0010::;\u0001\u0015K1-7e@\u0003g$\u0006";
        objectArray[107] = "%e^+X'y`\u0004)!\u01c7\u0018>\bwK'xz\u001b7_C$5X \u0010'q}\u000e)!";
        objectArray[108] = "?3^F>\u0013!?H\u001aP\u0002<i\\KPUh4M\u00174\u0000 bD&";
        objectArray[109] = "lyy\u001cPp0|#\u001e)\u040dQb)DQv;rt\u0000\u0014\u0014";
        objectArray[110] = "Ty\u0000u\u001c(Q|@m$~I#\bX\u0018-\u0014{p4N(D\"\u0010p]hPF";
        objectArray[111] = "<6_(9\\\";\u001dw\u0007<@z\u0006%f\u001f$&\u0003\u007fdf";
        objectArray[112] = "M)\u0012\u001d#&\u00178\u0017D\u00190\b2\u0015\u0007\u0019f\u0018u\u0018\u0019y\"\u000b5\f}%mH\"C\u0019p%\u001e+r";
        objectArray[113] = "\b\u0017I|U3\n\u000e\u001a+2\u02935\u000f\u0018{[p^\u0002\nh\t";
        objectArray[114] = "E#\u0001o\u0018UN|Eh\"\u0000\u0005>\u001eq\"V\u0015y\u0013oB\u0012\u00069\u0007\u000bRP\u001ey\u0002eB\u0014B+y7\u0012W\u0015u\u001dbZ\u0001\u001cD";
        objectArray[115] = "6E/NUY:Vx\u00127_:b HPQ0?z\u001c\rRm[/T[[\\";
        objectArray[116] = "Y\u0011(;FX\u0005\u0014r9?\u007fd\nxcG^\u000e\u001a%'\u0002<XA.0\u000eX\r\tx9?";
        objectArray[117] = "1W\u001b\u0000<:3NHW[\u0421\fOJ\u00072ygBX\u0014`\u00021I\u001b\b\"fmLA\n[";
        objectArray[118] = "\u0002\u001cU\\!P^\u0019\u000f^X\u0141?G\u0003\u00002P_\u0003\u0010@&4";
        objectArray[119] = "L\u0019zssR\u0010\u001c q\n\u04ccq\u0002*+rT\u001b\u0012wo76";
        objectArray[120] = "NVh\u0002\u001ed\u000e[m\u000b/\u04515Kn\u000bQ5O^4UV[";
        objectArray[121] = "H\u0017X\u0012\u0014\n\u0001W\u0001\u001d\u001ax\u001eC\u001f;\u000e\u001f\tC\u0019\u001f\u0005xJD^\t\u0010\u0018\u000eW\u001e\u001dtC\u001b\u0013\t\u0007\u0014\u0007\bS\u001dcO\u0012LD\u0007\u0003\u000b\u0001\fPc";
        objectArray[122] = "wPNKy\u0015fAU)w\bsTF) \\$W\rMu\u0014r^<";
        objectArray[123] = "V w\u001f}TT9$H\u001a\u0005ko1J#V\u0013.$\u0015!lZ$wO \u0014\u001b1(M\u001a";
        objectArray[124] = "0sjSBat`*G&lrd>]]\u0001zz3EBqq(*9\u001f}5xlFKhn\"W";
        objectArray[125] = "\u0004XY\u0018L\u001dX]\u0003\u001a5\u01e89C\t@M\u001bSST\u0004\by";
        objectArray[126] = "^_\bZ\u0006\u0007\u0002ZRX\u007f\u0210c\u0004^\u0006\u0015\u0007\u0003@MF\u0001c";
        objectArray[127] = "}eKwUd!`\u0011u,\u012b@>\u001d+Fd z\u000ekR\u0000";
        objectArray[128] = "I[-\u0011m]\u001fV*Q\u0004ROJMQn\u000fLU-\u0015}OX1t\u0016:S\u001dN \u0003a\t&";
        objectArray[129] = "ETjcP\u0000\u0013Ym#9\u0000GBCc{\u0014MXRbX\nKBkfTo\u0011T7r]\u000fUGwf9\u000eVBzdWPQR1\u0018";
        objectArray[130] = "4Ql:>~hT68G\u01ef\tJ<b?xcZa&z\u001a5\u0001j1v~`I<8G";
        Object[] objectArray2 = objectArray;
        objectArray[131] = "O\u00010*&\u001b\u0013\u0004j(_\u023er\u001a`r'\u001d\u0018\n=6b\u007fNQ6!n\u001b\u001b\u0019`(_";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl19.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl19.e[n] = clazz = Class.forName(f[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = RusherhackImpl19.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl19.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl19.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl19.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl19.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl19.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl19.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl19.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl19.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl19.b(97532522930514L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RusherhackImpl19.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl19.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl19.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl19.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl19.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl19.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl19.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl19.b(97532522930514L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl19.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl19.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl19.b(97532522930514L, 0L);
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

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'h' || c == '\u00fd' || c == 'k' || c == 'D') {
                field = RusherhackImpl19.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'h' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'k' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl19.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RusherhackImpl19.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl19" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl19.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl19.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

