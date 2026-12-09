/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.api.feature.module;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.logging.ILoggable;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class Module
implements IModule,
EventListener,
ILoggable,
Globals {
    private final String invoke76;
    private final List<String> field348;
    private boolean field555;
    private boolean field364;
    private final List<Setting<?>> field575;
    public final ILogger logger;
    private boolean h;
    private final ModuleCategory Y;
    private String field605;
    private String field528;
    private boolean field561;
    private static Setting[] invoke34;
    private static final long d;
    private static final String[] fb;
    private static final String[] gb;
    private static final Map hb;
    private static final Object[] vb;
    private static final String[] wb;

    @Override
    public boolean isListening() {
        long l = d ^ 0x277C6730E3DEL;
        return this.field364;
    }

    public void setListening(boolean bl) {
        long l = d ^ 0x661370F6DA3EL;
        boolean bl2 = bl;
        Module module = this;
        module.field364 = bl2;
    }

    @Override
    public String getName() {
        long l = d ^ 0x2573F07BC3E7L;
        return this.invoke76;
    }

    public AbstractCommand createCommand() {
        return new ModuleCommand(this);
    }

    @Override
    public boolean isDrawn() {
        boolean bl;
        block10: {
            block11: {
                long l = d ^ 0x264AB1B99DDAL;
                Setting[] settingArray = Module.field406();
                try {
                    try {
                        try {
                            try {
                                bl = this.isHidden();
                                if (settingArray == null) break block10;
                                if (!bl) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw Module.b(class_1512);
                            }
                            bl = this.field561;
                            if (settingArray == null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw Module.b(class_1513);
                        }
                        if (bl) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw Module.b(class_1514);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1515) {
                    throw Module.b(class_1515);
                }
            }
            bl = false;
        }
        return bl;
    }

    public Module(String string, String string2, ModuleCategory iReferenceable) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = d ^ 0x64ABC0A1D9C7L;
                    Module module = iReferenceable2;
                    IReferenceable iReferenceable2 = iReferenceable;
                    iReferenceable = module;
                    Setting[] settingArray = Module.field406();
                    IReferenceable iReferenceable3 = iReferenceable;
                    IReferenceable iReferenceable4 = iReferenceable;
                    IReferenceable iReferenceable5 = iReferenceable;
                    ((Module)iReferenceable5).field348 = new ArrayList<String>();
                    ((Module)iReferenceable).h = 5 >> 3;
                    ((Module)iReferenceable).field561 = 3 >> 1;
                    ((Module)iReferenceable4).field555 = ((Module)iReferenceable).field561;
                    ((Module)iReferenceable4).field364 = (4 ^ 5) != 0;
                    IReferenceable iReferenceable6 = iReferenceable;
                    ((Module)iReferenceable3).field575 = new ArrayList();
                    ((Module)iReferenceable3).invoke76 = ((Module)iReferenceable3).field605 = string;
                    Setting[] settingArray2 = settingArray;
                    try {
                        try {
                            IReferenceable iReferenceable7 = iReferenceable;
                            IReferenceable iReferenceable8 = iReferenceable;
                            ((Module)iReferenceable8).field528 = string2;
                            ((Module)iReferenceable8).Y = iReferenceable2;
                            ((Module)iReferenceable7).logger = RusherHackAPI.createLogger(((Module)iReferenceable7).invoke76);
                            String[] stringArray = new String[5 >> 2];
                            stringArray[3 & 4] = ((Module)iReferenceable).invoke76;
                            Module.g("K", (Object)iReferenceable7, (Object)stringArray, (long)-8711546653457500928L, (long)l);
                            if (settingArray2 != null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw Module.b(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw Module.b(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @Override
    public String getReferenceKey() {
        long l = d ^ 0x56BE7FAAD20BL;
        long unused0 = 0x54E4664178929FE9L ^ l;
        return "feature.module." + IModule.super.getReferenceKey();
    }

    public Module(String string, ModuleCategory iReferenceable) {
        super(string, "", (ModuleCategory)iReferenceable2);
        Module module = iReferenceable2;
        IReferenceable iReferenceable2 = iReferenceable;
        iReferenceable = module;
    }

    @Override
    public void setDrawn(boolean bl) {
        long l = d ^ 0x1E737FCBE51AL;
        boolean bl2 = bl;
        Module module = this;
        module.field561 = bl2;
    }

    @Override
    public ModuleCategory getCategory() {
        long l = d ^ 0x10CB035101EFL;
        return this.Y;
    }

    public void sendNotification(NotificationType notificationType, class_2561 class_25612, int n) {
        long l = d ^ 0x2600401176E5L;
        int n2 = n;
        Module module = this;
        try {
            if (Module.g("K", (Object)module, (long)2900077109467966141L, (long)l) != false) {
                RusherHackAPI.getNotificationManager().send(((Object)notificationType), Module.g("K", (Object)module, (long)2892192635037523324L, (long)l), class_25612, n2);
            }
        }
        catch (class_151 class_1512) {
            throw (Throwable)Module.g("\u00c5", (Object)class_1512, (long)2891791557806932445L, (long)l);
        }
    }

    public void sendNotification(NotificationType notificationType, class_2561 object) {
        long l = d ^ 0x434866B07374L;
        Module module = object2;
        Object object2 = object;
        object = module;
        try {
            if (((Module)object).shouldNotify()) {
                RusherHackAPI.getNotificationManager().send(notificationType, ((Module)object).getName(), (class_2561)((Object)((NotificationType)((Object)((String)((Object)((class_2561)object2)))))));
            }
        }
        catch (class_151 class_1512) {
            throw Module.b(class_1512);
        }
    }

    @Override
    public void sendNotification(NotificationType notificationType, String string, int n) {
        long l = d ^ 0x236B2CB527D2L;
        int n2 = n;
        Module module = this;
        try {
            if (Module.g("K", (Object)module, (long)8721257715645561738L, (long)l) != false) {
                RusherHackAPI.getNotificationManager().send(((Object)notificationType), Module.g("K", (Object)module, (long)8724638560324275275L, (long)l), string, n2);
            }
        }
        catch (class_151 class_1512) {
            throw (Throwable)Module.g("\u00c5", (Object)class_1512, (long)8725355335426642154L, (long)l);
        }
    }

    public void addAliases(String ... stringArray) {
        long l = d ^ 0x77B6D9B59882L;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        stringArray.field348.addAll((Collection)((Object)Module.g("\u00c5", (Object)stringArray3, (long)-4161159868908872463L, (long)l)));
    }

    @Override
    public String getDisplayName() {
        long l = d ^ 0x59FDE461A5A7L;
        return this.field605;
    }

    @Override
    public JsonElement serialize() {
        Module module;
        long l = d ^ 0x75AEAC8A4588L;
        Module module2 = module3;
        Module module3 = new JsonObject();
        CallSite callSite = Module.g("\u00c5", (long)1965902407045840552L, (long)l);
        long unused0 = 0x19AD27FD4813ED64L ^ l;
        long unused1 = 0x302E50934BFD6F9CL ^ l;
        Module module4 = module3;
        long unused2 = 0x150146C890C64C6EL ^ l;
        Module.g("K", (Object)module4, (Object)Module.g("\u00c5", "name", (long)1969811634356316045L, (long)l), (Object)Module.g("\u00d4", (Object)module2, (long)1968978000051103144L, (long)l), (long)1966595930465675099L, (long)l);
        Module.g("K", (Object)module4, (Object)Module.g("\u00c5", "KMNHA", (long)1967675411334364919L, (long)l), (Object)Module.g("\u00c5", (boolean)Module.g("\u00d4", (Object)module2, (long)1969225725125669793L, (long)l), (long)1967453701489166220L, (long)l), (long)1969121299374968599L, (long)l);
        Module module5 = module2;
        Module.g("K", (Object)module4, (Object)Module.g("\u00c5", "notifications", (long)1969811634356316045L, (long)l), (Object)Module.g("\u00c5", (boolean)Module.g("\u00d4", (Object)module5, (long)1967928164799681617L, (long)l), (long)1967453701489166220L, (long)l), (long)1969121299374968599L, (long)l);
        if (Module.g("K", (Object)Module.g("\u00d4", (Object)module5, (long)1969413703410412769L, (long)l), (long)1970086910359820380L, (long)l) == false) {
            JsonArray jsonArray = new JsonArray();
            CallSite callSite2 = Module.g("K", (Object)Module.g("\u00d4", (Object)module2, (long)1969413703410412769L, (long)l), (long)1967960111062063268L, (long)l);
            block2: while (true) {
                CallSite callSite3 = Module.g("K", (Object)callSite2, (long)1970266690537862099L, (long)l);
                while (callSite3 != false) {
                    Setting setting = (Setting)((Object)Module.g("K", (Object)callSite2, (long)1970039418232627659L, (long)l));
                    callSite3 = setting.shouldSerialize((3 & 4) != 0);
                    if (callSite == null) continue;
                    if (callSite3 == false) continue block2;
                    Module.g("K", (Object)jsonArray, (Object)Module.g("K", (Object)setting, (long)1966226995093821344L, (long)l), (long)1964015134161297631L, (long)l);
                    if (callSite == null) break block2;
                    continue block2;
                }
                break;
            }
            long unused3 = 0x3626F6BE333EB50L ^ l;
            Module.g("K", (Object)module3, (Object)Module.g("\u00c5", "settings", (long)1967675411334364919L, (long)l), (Object)jsonArray, (long)1968047534540438975L, (long)l);
        }
        try {
            module = module3;
            if (Module.g("\u00c5", (long)1967345569653665767L, (long)l) != false) {
                Module.g("\u00c5", (Object)new Setting[2], (long)1968878780987230875L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw (Throwable)Module.g("\u00c5", (Object)class_1512, (long)1967200812435600048L, (long)l);
        }
        return module;
    }

    @Override
    public boolean deserialize(JsonElement object) {
        boolean bl;
        block53: {
            block54: {
                Object object2;
                Setting[] settingArray;
                long l;
                block51: {
                    block52: {
                        Module module;
                        block57: {
                            boolean bl2;
                            block47: {
                                block48: {
                                    int n;
                                    block49: {
                                        block50: {
                                            block45: {
                                                block46: {
                                                    Module module2;
                                                    block43: {
                                                        block44: {
                                                            boolean bl3;
                                                            block41: {
                                                                l = d ^ 0x15500D66463EL;
                                                                settingArray = Module.field406();
                                                                Module module3 = object2;
                                                                object2 = object;
                                                                object = module3;
                                                                try {
                                                                    block42: {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    bl3 = object2.isJsonObject();
                                                                                    if (settingArray == null) break block41;
                                                                                    if (!bl3) break block42;
                                                                                }
                                                                                catch (class_151 class_1512) {
                                                                                    throw Module.b(class_1512);
                                                                                }
                                                                                module2 = object2;
                                                                                if (settingArray != null) {
                                                                                }
                                                                                break block43;
                                                                            }
                                                                            catch (class_151 class_1513) {
                                                                                throw Module.b(class_1513);
                                                                            }
                                                                            if (!module2.isJsonNull()) break block44;
                                                                        }
                                                                        catch (class_151 class_1514) {
                                                                            throw Module.b(class_1514);
                                                                        }
                                                                    }
                                                                    bl3 = false;
                                                                }
                                                                catch (class_151 class_1515) {
                                                                    throw Module.b(class_1515);
                                                                }
                                                            }
                                                            return bl3;
                                                        }
                                                        module2 = object2;
                                                    }
                                                    object2 = module2.getAsJsonObject();
                                                    try {
                                                        try {
                                                            long unused0 = 0x742A07259941F586L ^ l;
                                                            bl2 = "name";
                                                            if (settingArray == null) break block45;
                                                            if (!bl2) {
                                                            }
                                                            break block46;
                                                        }
                                                        catch (class_151 class_1516) {
                                                            throw Module.b(class_1516);
                                                        }
                                                        return (3 >> 2) != 0;
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw Module.b(class_1517);
                                                    }
                                                }
                                                long unused1 = 0x5CB6F4B85BA6D094L ^ l;
                                                bl2 = object2.has("hidden");
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (settingArray == null) break block47;
                                                            if (!bl2) break block48;
                                                        }
                                                        catch (class_151 class_1518) {
                                                            throw Module.b(class_1518);
                                                        }
                                                        Object object3 = object;
                                                        long unused2 = 0x6F1DC61097D6E3A4L ^ l;
                                                        n = object2.get("hidden").getAsBoolean();
                                                        if (settingArray == null) break block49;
                                                    }
                                                    catch (class_151 class_1519) {
                                                        throw Module.b(class_1519);
                                                    }
                                                    if (n != 0) break block50;
                                                }
                                                catch (class_151 class_15110) {
                                                    throw Module.b(class_15110);
                                                }
                                                n = 4 ^ 5;
                                                break block49;
                                            }
                                            catch (class_151 class_15111) {
                                                throw Module.b(class_15111);
                                            }
                                        }
                                        n = 0;
                                    }
                                    ((Module)object3).field561 = (n) != 0;
                                    module = object2;
                                    break block57;
                                }
                                long unused3 = 0x680E3DB0172F789FL ^ l;
                                bl2 = object2.has("drawn");
                            }
                            try {
                                if (bl2) {
                                    long unused4 = 0x1956CF34ECB5E3E1L ^ l;
                                    ((Module)object).field561 = object2.get("drawn").getAsBoolean();
                                }
                            }
                            catch (class_151 class_15112) {
                                throw Module.b(class_15112);
                            }
                            module = object2;
                        }
                        try {
                            try {
                                long unused5 = 0x2459C6AFF1B8EFFL ^ l;
                                bl = module.has("notifications");
                                if (settingArray == null) break block51;
                                if (!bl) break block52;
                            }
                            catch (class_151 class_15113) {
                                throw Module.b(class_15113);
                            }
                            long unused6 = 0x7A4635B995D113ECL ^ l;
                            ((Module)object).field555 = object2.get("notifications").getAsBoolean();
                        }
                        catch (class_151 class_15114) {
                            throw Module.b(class_15114);
                        }
                    }
                    long unused7 = 0x29719912CF9FE5C6L ^ l;
                    bl = object2.has("settings");
                }
                try {
                    if (settingArray == null) break block53;
                    if (!bl) break block54;
                }
                catch (class_151 class_15115) {
                    throw Module.b(class_15115);
                }
                long unused8 = 0x584A99A58795EA74L ^ l;
                object2 = object2.get("settings").getAsJsonArray().iterator();
                block36: while (true) {
                    Object object4;
                    JsonElement jsonElement;
                    block56: {
                        JsonElement jsonElement2;
                        block55: {
                            Object object5 = object2;
                            while (true) {
                                if (!object5.hasNext()) break block36;
                                jsonElement2 = (JsonElement)object2.next();
                                try {
                                    try {
                                        try {
                                            if (settingArray == null) break block55;
                                            bl = jsonElement2.isJsonObject();
                                            if (settingArray == null) break block53;
                                        }
                                        catch (class_151 class_15116) {
                                            throw Module.b(class_15116);
                                        }
                                        if (bl) break;
                                    }
                                    catch (class_151 class_15117) {
                                        throw Module.b(class_15117);
                                    }
                                    object5 = object2;
                                }
                                catch (class_151 class_15118) {
                                    throw Module.b(class_15118);
                                }
                            }
                            long unused9 = 0x4149308A7E71D5AL ^ l;
                            jsonElement2 = jsonElement.getAsJsonObject().get("name");
                        }
                        Object object6 = jsonElement2.getAsString();
                        object4 = object6 = object.getSetting((String)object6);
                        try {
                            if (settingArray == null) break block56;
                            if (object4 == null) continue;
                        }
                        catch (class_151 class_15119) {
                            throw Module.b(class_15119);
                        }
                        object4 = object6;
                    }
                    ((Setting)object4).deserialize(jsonElement);
                    if (settingArray == null) break;
                }
            }
            bl = true;
        }
        return bl;
    }

    @Deprecated(forRemoval=true)
    public void setNotifications(boolean bl) {
        long l = d ^ 0x3CDBB09177B8L;
        boolean bl2 = bl;
        Module module = this;
        module.setNotify(bl2);
    }

    @Override
    public void sendNotification(NotificationType notificationType, String object) {
        long l = d ^ 0x7D61B2F70C57L;
        Module module = object2;
        Object object2 = object;
        object = module;
        try {
            if (Module.g("K", (Object)object, (long)5948551033666015247L, (long)l) != false) {
                RusherHackAPI.getNotificationManager().send(((Object)notificationType), Module.g("K", (Object)object, (long)5949671278201792462L, (long)l), object2);
            }
        }
        catch (class_151 class_1512) {
            throw (Throwable)Module.g("\u00c5", (Object)class_1512, (long)5950361733014502255L, (long)l);
        }
    }

    @Override
    public ILogger getLogger() {
        long l = d ^ 0x84A487792A4L;
        return this.logger;
    }

    @Override
    public String getDescription() {
        long l = d ^ 0x6A013DE88D9L;
        return this.field528;
    }

    @Override
    public boolean isHidden() {
        long l = d ^ 0x2F50F7F267E0L;
        return this.h;
    }

    @Override
    public List<Setting<?>> getSettings() {
        long l = d ^ 0x4AAF9FC57145L;
        return this.field575;
    }

    public boolean shouldNotify() {
        long l = d ^ 0x38A30CB93BB6L;
        return this.field555;
    }

    public void setDescription(String object) {
        long l = d ^ 0x4D5FCACC63FFL;
        Module module = object2;
        Object object2 = object;
        object = module;
        ((Module)object).field528 = object2;
    }

    @Override
    public void registerSettings(Setting<?> ... settingArray) {
        Setting<?>[] settingArray2 = settingArray3;
        Setting<?>[] settingArray3 = settingArray;
        settingArray = settingArray2;
        IModule.super.registerSettings(settingArray3);
    }

    public void setHidden(boolean bl) {
        long l = d ^ 0x7E4958FAF5CL;
        boolean bl2 = bl;
        Module module = this;
        module.h = bl2;
    }

    @Deprecated(forRemoval=true)
    public boolean areNotificationsEnabled() {
        long l = d ^ 0x169C5328AC46L;
        return this.shouldNotify();
    }

    public void setNotify(boolean bl) {
        long l = d ^ 0x6B09458E485EL;
        boolean bl2 = bl;
        Module module = this;
        module.field555 = bl2;
    }

    @Override
    public String[] getAliases() {
        long l = d ^ 0xCF629F5E646L;
        return (String[])Module.g("K", this.field348, (Object)new String[3 ^ 3], (long)-5150246511640650055L, (long)l);
    }

    public void setDisplayName(String object) {
        long l = d ^ 0x62F21CDAFFCAL;
        Module module = object2;
        Object object2 = object;
        object = module;
        ((Module)object).field605 = object2;
        String[] stringArray = new String[3 & 5];
        stringArray[3 >> 2] = object2;
        Module.g("K", (Object)object, (Object)stringArray, (long)-6838900611856526579L, (long)l);
    }

    public static void field71(Setting[] settingArray) {
        invoke34 = settingArray;
    }

    public static Setting[] field406() {
        return invoke34;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static String d(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x774D;
        if (gb[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])hb.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    hb.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/feature/module/Module", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = fb[n2].getBytes("ISO-8859-1");
            Module.gb[n2] = Module.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return gb[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Module.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/feature/module/Module" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (wb[n3] != null) {
            return n3;
        }
        Object object = vb[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 15;
            case 1 -> 33;
            case 2 -> 28;
            case 3 -> 58;
            case 4 -> 38;
            case 5 -> 9;
            case 6 -> 0;
            case 7 -> 48;
            case 8 -> 10;
            case 9 -> 20;
            case 10 -> 42;
            case 11 -> 34;
            case 12 -> 56;
            case 13 -> 23;
            case 14 -> 7;
            case 15 -> 46;
            case 16 -> 1;
            case 17 -> 59;
            case 18 -> 14;
            case 19 -> 31;
            case 20 -> 25;
            case 21 -> 26;
            case 22 -> 35;
            case 23 -> 3;
            case 24 -> 57;
            case 25 -> 39;
            case 26 -> 30;
            case 27 -> 43;
            case 28 -> 55;
            case 29 -> 62;
            case 30 -> 63;
            case 31 -> 18;
            case 32 -> 16;
            case 33 -> 21;
            case 34 -> 29;
            case 35 -> 49;
            case 36 -> 5;
            case 37 -> 37;
            case 38 -> 11;
            case 39 -> 60;
            case 40 -> 44;
            case 41 -> 53;
            case 42 -> 54;
            case 43 -> 32;
            case 44 -> 47;
            case 45 -> 22;
            case 46 -> 8;
            case 47 -> 45;
            case 48 -> 27;
            case 49 -> 4;
            case 50 -> 6;
            case 51 -> 24;
            case 52 -> 17;
            case 53 -> 52;
            case 54 -> 2;
            case 55 -> 50;
            case 56 -> 13;
            case 57 -> 19;
            case 58 -> 36;
            case 59 -> 41;
            case 60 -> 51;
            case 61 -> 61;
            case 62 -> 12;
            default -> 40;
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
        Module.wb[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = vb;
        vb[0] = "j\u0018*&x\u000ev\u0002(zb\u001af\u0001ckf\u0012`\u00049&k\u000blD+mk\u000fp\u0018(&g\u0014a\u001f!m$6j\u000e8do";
        objectArray[1] = Boolean.TYPE;
        Module.wb[1] = "java/lang/Boolean";
        objectArray[2] = "\u007f25KK\u0018t=$\u00046\u0000g:-M";
        objectArray[3] = "\\+}6N6@1\u007fjT\"P24{P*V7n6]3ZwHmO+V+Ry_(r\tS";
        objectArray[4] = "{yLv\f/gcN*\u0016;w`\u0005;\u00123qe_v\u001f*}%X!\r.qf\u0005\u001105`bM1\u001d;`bD63;zjL=\f";
        objectArray[5] = "lU8wT+lU/+X$v\u001e/5X1qo}l\b";
        objectArray[6] = "\u0018W\u0004:v%\u0004M\u0006fl1\u0014NMwk\"\u0012\u000b\r{p9\u0011L\u0000up9\u0018KMZk$\u001eC\nwe$\u001eJ\r@} \u0012";
        objectArray[7] = "u\u0017B \fFu\u0017U|\u0000Io\\Ub\u0000\\h-\u0004;W\u001e";
        objectArray[8] = Void.TYPE;
        Module.wb[8] = "java/lang/Void";
        objectArray[9] = "\u001c~k\u001bSNi^`\u0014B\u0001\u0014Fs\u0013KH|";
        objectArray[10] = "\u0000\u000bu{&\u0001\f\u0003t0o\t\u0010\u000bv{\u000b\u001d\f\n]9$\u0003\u0006\nl";
        objectArray[11] = ";%$#GS'?&\u007f]G7<mnZT1y%hTR!%&#|`167xGC\u00178-k\\A!%\"oYC";
        objectArray[12] = "\u0014\u0002jh]\r\b\u0018h4G\u0019\u0018\u001b#%@\n\u001e^~#[\f\u0012\u001ejh|\u001d\u000f\u0004d(H";
        objectArray[13] = "\u001eF\u000eU^\b\u0002\\\f\tD\u001c\u0012_G\u0018@\u0014\u0014Z\u001dUM\r\u0018\u001a\u000f\u001eM\t\u0004F\fUO\u0012\u001cY\b\u0015HS\u0010F\u000eUn\u0011\u001eW\u0002)I\u001b\u0014F\f\u0015O\u0018";
        objectArray[14] = "\u0005]dqF{\u0019Gf-\\o\tD-<Xg\u000fAwqU~\u0003\u0001v+]b\u0019\u0001l=^k\t[pqdb\u000bVf-yk\u0019\\b8Q";
        objectArray[15] = "H;s\u0015\u001a]V3iZ}\\G(d\u0000[Z";
        objectArray[16] = "S\u0014\b\u000e\nrX\u001b\u0019Ak|S\u0010\u001d\u001b";
        objectArray[17] = "V\u0011ik\u007f]Z\u0019h 6UF\u0011jkRAZ\u0010E7jSL";
        objectArray[18] = "u\u001e_3DWy\u0016^x\r_e\u001e\\3iKy\u001f}\u007fI]u\u0005";
        objectArray[19] = "m&\u0006@h\u0007D\u001f\u001aZj[^\u000b\nY!JY\u0018\f\u001c|LB\u001e\u0000\\h\u0007e\u000f\u001dFfGQQ";
        objectArray[20] = "Zm\tY58Fw\u000b\u0005/,Vt@\u0014(?P1\u0002\u0018 *\\q\tY\u000e\u0001Zx\t\u00125";
        objectArray[21] = "\u0001_\u0000<Q6\u001fW\u001as3*\u0018J";
        objectArray[22] = "[.(12\u0006E&2~]\u0001C.'#";
        objectArray[23] = "{(V\u001bMp\u000e\b]\u0014\\?o\u0006V\u001fXe\u001b";
        objectArray[24] = "_\u001cP\u0005\u0002fA\u0014JJo|Y\u0011C\u0007XzZ\u0013";
        objectArray[25] = "_[VxJ=*{]w[rKuV|_(?";
        objectArray[26] = "uJVv:^\u0000j]y+\u0011adVr/K\u0015";
        objectArray[27] = "*v]\u0010r>!yL_\u001e=/{N\u00102";
        objectArray[28] = "]of~[\u007ftVzdY#nBjg\u00122iQl\"O4rW`b[\u007fUF}xU?a\u0018";
        objectArray[29] = "*(.%\ti62,y\u0013}&1gh\u0017u 4=%\u001al,t/n\u001ah0(,%\u0016s!/%nUQ*><g\u001e_$.,l\u0014n<";
        objectArray[30] = Integer.TYPE;
        Module.wb[30] = "java/lang/Integer";
        objectArray[31] = "?Va\u0006|Ae\u0017~GF\u00119J\u0018E*\u0012']y\u0005~\u00122&&C\"\u0004,K{B$\u0007U";
        objectArray[32] = "\u007f\u0016\u0016 v\b%\u0003\u0017N)^<\"B++3y\u001e\u00160{T%\u0006H1F";
        objectArray[33] = "\u0011</R\u001d\u0016VnoTwCF+\u0014\n\u000bME69\u0004\u000bML1\u0017\u0004\u0011ED:(mLFF'j\u001d\b\u0014F.R";
        objectArray[34] = "{{e/l&<)%)\u0006w;}qlkX&\u007fw}|\u001cxj%n;{$r{o\u0006p1pw`>\u007f=,u\u0010";
        objectArray[35] = "\u0004\u000efbOmN\u0018o-*,5Hg/T=R\u0014\u007fqU\u0000\f\u000b l\u0017gP\u0013~m*";
        objectArray[36] = ">g4UEEdr5;\u049d~8+9ZEGxjsV";
        objectArray[37] = "C\u0014\bNte\u0003@\b[\u000fk\u0011\u0004+GM\u007f\u001b\u001e%Vmi\u0017\u0004bP2:\u0000B\u0002BaoAx";
        objectArray[38] = "K1\u0003-z\u001cYbVl@\u0015K`=h:AY1Z4\"\u001fX\f\u0002=*\u000e\\mBi*\u001b'2\u00045<\u0005Jo\u00053?|";
        objectArray[39] = "\u0012 M*J>@gPrr<\u00037P\"\u000e:\u0005ZC+\b:\u00116I+M,\u007f";
        objectArray[40] = "&\u0004\u0010 qftC\rxIl'\u0012>%-\u0005$\u0006Fq-dwG\u0016:I<uN\u0016qp|4\u0004\u001aA";
        objectArray[41] = "%\u001d\u001d%xZn\u001c\u000b\u007fC\u01d1\u0015^O*\"\u0005,\u001e\u000e`.5+^\u0015f:Xv_\u0013eC";
        objectArray[42] = "\b\u00199'/\tR\f8Iu2\f\rm'dKK\u0006a;\u001f\tQ\u0002j2fNZ\u000evI";
        objectArray[43] = "j:ufK\u0010.huos\u001b<6t\u0016O\u0019j:j.\u001c\u000e8=\u0018/\t]/m\u007fs\u0011\u0003.P!lN\u001el7}t\u0010\u001fQ3cy\u0018\u001d3?b*C`oi|j\n\r2hzis";
        objectArray[44] = "x\ns!p\u001c3\u000be{K\u0572HI!.*Cq\t`d&s";
        objectArray[45] = "\u0015\rOUsY^\fY\u000fH\u03ed%N\u001dZ)\u0006\u001c\u000e\\\u0010%6";
        objectArray[46] = "OH\u0013Y\u0015\u0006_\n\u0006Y+BD\u0016\u0011\u000flR-KRRJ\f\u0014\u000b\u0013\u0018F<OH\u0013Y\u0015\u0006_\n\u0006Y+";
        objectArray[47] = ":i\u007f)\u001fR~;\u007f 'Yle~Y\u001b[:i`aHLhn\u0012`]\u001f\u007f>u<EA~\u0003.'\u0016Cxch#]O\u0001`i6L_clhe\u0017\"?:v%^Ob;p&'";
        objectArray[48] = "QX*SA\u001b\u000bM+=\u0015G\u0001EzGqL\u001eJxMIC\u0012\u0016z";
        objectArray[49] = "J\u0002&\u0002&8\nV&\u0017]8\u000e,7\u0017;\u001e\u001f\f!\u001b!YLP|\u0011m`\f\u00116\u001d]";
        objectArray[50] = "S\u0013_nB}A@\n/xtSB9h\u001feRT\u001dcx$E\u0013\u001f/\u001fx]M\u001e\u0012Ag\u0002P\\u\u001d\u007f\\Qa,AyCW\fq@\u007f@.";
        objectArray[51] = "\u0007b|\u0003x%\tyhD\u0004u\u0012^y\u0002x\u001c\bzs\u001b9,\ng$D\u0004q\u0013}yAg#T`!y";
        objectArray[52] = "\u007fpK1HR%eJ_\u04caiyxK!E\u000e%`\u0015 ";
        objectArray[53] = "`8(l\u001f' l(yd)2(\u000be&=82\u000bd\u001e/.T(n\u001d:emr/\u0002{_";
        objectArray[54] = "Z\u0017eH\u001el\u0011\u0016s\u0012%o\u0007\u0016d\rDj\u000e\f{\u001a%<\u0006\u0007{\fD|R\u0007nw\u001c=Z\f9N\\|\u0010\u0000\t";
        objectArray[55] = "p\nSNK\u001f0^S[0\u001f4$B[V82\u0002]<\t@\u007f\u0007\t\u0005I\u00015\u000b9";
        objectArray[56] = "ht%\u0003+\u00052a$m\u03f5>4>u\u0017$G/=\"\u0012\u001b";
        objectArray[57] = "+Tx\u0015Z\u0011qAy{;*wF)\u0014\u0006N-[ \u0007";
        objectArray[58] = "jv 1'\u001781=i\u001f\b`E=*v\u0005\u0007m';}I7o:l\"tfl,2\"Ddq{m\u001f";
        objectArray[59] = "v\u0001\u001bHd\u0015,\u0014\u001a&4.pM\u0016Gd\u00170\f\\K";
        objectArray[60] = "H9b\u0004N-\u00038t^u9\u00159oR\u0011#\n.\u000e\u0004\u0019(\n8oDM(\u001fC";
        objectArray[61] = "ZpU2Z\u001f\u001a$U'!\u0011\b`v;z\u0002\u001f}Y/!G\u001f!A}F\u001b\u0007\u007f@@";
        objectArray[62] = "\u0013VcpkTICb\u001e \u0002Pb9b:\u0001]$g k\u000e\u001c\u001d'a!\u0002,\u001agz'\u0016AGf|$o";
        objectArray[63] = "bA$\u00019|8T%o\u03a8Gd\r)\u000e9~$Lc\u0002";
        objectArray[64] = "\u0005X~flbQ]bt\u0001dWXXw}w[Bl\u001a8q\u0007Z>}diY[\u0003*{g\u0005\u001flazq_$";
        objectArray[65] = "I_ !*\u0007\u0007_`-W\u0015xVev)\u0004\u001f\n}((9A\u0015\"5j^\u001d\r|4W";
        objectArray[66] = "j\tWE\u0006\u001c`\t\u0012Sh\u0016n\u0019Q\"\u0002\u0014h\u0017G^\u0003\u000el\u0006-";
        objectArray[67] = "\u0016s3\u001cB_L2,]x\u0007\u0000n0\t\u0004\u0001\u0006\u0003#\u0000\u0002\u0001\u0012o)\u0000G\u0017|";
        objectArray[68] = "l}\u000emc\u001b'|\u00187X\u000f<`\u001f64/1}\u0003;<\u0015.jbkfD=7[+'\u000e1\u0007[lh\u0015l>\u001b-\"\u0019\\";
        objectArray[69] = ">+]Q3|ll@\t\u000b~(\u001c_HwnSh\u0004\u0000j/j(EJf\u001f";
        objectArray[70] = "~ja:D\u0002tj$,*\u000e~q]0Z\u0012\u00173%mK^.sd'Gn";
        objectArray[71] = "\u0019+2'zuC>3I&#]4u(#*G+bIu\"L+t(5vL>\u000fpt~Gi6054KY";
        objectArray[72] = "f\u0005OYZP<\u0010N7\u000b\u0010\u0019\u0016\u001e[\u0007\rYNL\u0007\u000b[`\u000e\rM\u0007k";
        objectArray[73] = "ZxI\u0005 \u001d\u0000mHk\u04f3&\\4D\n \u001f\u001cu\u000e\u0006";
        objectArray[74] = "\bZQ\u0007_,ROPi\u0560\u0017ZR\u000b\bWt\b\u0015\u0016P";
        objectArray[75] = "\u0004=X\u000bs\u007f^(Ye\u03d9DV5\u0002\u0004{'\u0004r\u001f\\";
        objectArray[76] = "\u001cn\u000eyuAF{\u000f\u0017,\u0016OUWv,\u0001Ng3)>\u0003_{_l:@^\u001c\r.!\u0006ZqP/'\u0005#";
        objectArray[77] = "O) \u0012c>\u0015<!|(h\n:t\u00182w\u001d[\"\u00109w\u000b:bD9bp";
        objectArray[78] = "$9\u007f\u001eP\u000b6j*_j\u0004%xA[\u0010V69&\u0007\b\b7\u0004~\u000e\u0000\u00193e>Z\u0000\fH";
        objectArray[79] = "Lo&S|C\b=&ZDH\u001ac'#xJLo9\u001b+]\u001ehK\u001a>\u000e\t8,F&P\b\u0005rYyMJb.A'Lw;rG8J\u001afsA;3";
        objectArray[80] = "1pG=sokeFS84i\u007f\u001e?\u00053rc\u0014\"Cm02\u001bcz-qx\u0017S";
        objectArray[81] = "lcb(Qw6vcF\u0529Ljkb8\\+6s<9";
        objectArray[82] = "58:\u0002V\u001bo-;l\u0161 irj\u0016YYrq=\u0013f\u001e3.{\u0015\u000bC2(xl";
        objectArray[83] = "?\u0007Am]H-T\u0014,gH:A\u007f(\u001d\u0015-\u0007\u0018t\u0005K,:F/WIc\u0003\u0006n\u001dES";
        objectArray[84] = "+\n\u0001}'\fk^\u0001h\\\u0002y\u001a\"t\u0016\ns\u0002\u0006f:m-X[nlTm\u0019\u0011b\\";
        objectArray[85] = "\u001a\u00068Bf|@\u00139,\u0399G\u001c\u000e8Rk @\u0016fS";
        objectArray[86] = "^>\u0001Hsy\u001al\u0001AKr\b2\u00008wp^>\u001e\u0000$g\f9l\u000114\u001bi\u000b])j\u001aTPFzh\u001c4\u0016B1dejU\\7p\b7TZ4\t";
        Object[] objectArray2 = objectArray;
        objectArray[87] = "\u0002\rJc?^\u0010^\u001f\"\u0005W\u0002\\,ebF\u0003J\bn\u0005\u0007\u0014\r\n\"b[\fS\u000b\u001fg\u0004\u0011\u000bJ%wF\u0004\u000bt!<Z\u0012I\u0019|=\\\u00110";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Module.e(l, l2);
            object = vb[n];
            try {
                if (!(object instanceof String)) break block2;
                Module.vb[n] = clazz = Class.forName(wb[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = Module.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Module.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Module.e(l, l2);
        Object object = vb[n];
        if (object instanceof String) {
            String string = wb[n];
            int n2 = string.indexOf(8);
            Class clazz = Module.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Module.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Module.c(clazz3, string2, clazz2)) != null) {
                    Module.vb[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Module.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Module.vb[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Module.f(1177411396068160L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Module.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Module.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Module.e(l, l2);
        Object object = vb[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = wb[n];
                int n3 = string2.indexOf(8);
                clazz3 = Module.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Module.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Module.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Module.vb[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Module.f(1177411396068160L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Module.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Module.vb[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Module.f(1177411396068160L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d4' || c == 'h' || c == '\u00fa' || c == '\u00cb') {
                field = Module.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fa' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Module.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'K' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Module.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/module/Module" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Module.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Module.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T g(Object... args) {
        return null;
    }
    private static <T> T get(Object... args) {
        return null;
    }
    private static <T> T has(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

