/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.core.setting;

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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting$1;
import org.rusherhack.local.LocalAccess;

public abstract class Setting<T>
implements IFeature,
IHideable,
JsonSerializable {
    public T defaultValue;
    public boolean shouldSerialize;
    public String displayName;
    public Setting<?> parent;
    public boolean hidden;
    public IFeature attachedFeature;
    public BooleanSupplier visibilityTest;
    public boolean shouldHaveCommand;
    public final List<Setting<?>> subSettings;
    public Consumer<T> consumer;
    public T value;
    public String description;
    public final String name;
    private static boolean field185;
    private static final long d;
    private static final String[] e;
    private static final String[] f;
    private static final Map g;
    private static final Object[] r;
    private static final String[] s;

    public abstract T parseValue(String var1, boolean var2);

    public Consumer<T> getConsumer() {
        long l = d ^ 0x53037CF39D97L;
        return this.consumer;
    }

    public void reset(boolean bl) {
        Setting setting;
        long l = d ^ 0x6B1B183852E3L;
        boolean bl2 = bl;
        Setting setting2 = setting = this;
        setting2.setValue(setting2.defaultValue);
        if (bl2) {
            Iterator<Setting<?>> iterator;
            Iterator<Setting<?>> iterator2 = iterator = setting.subSettings.iterator();
            try {
                while (true) {
                    if (iterator2.hasNext()) {
                        iterator.next().reset((5 >> 2) != 0);
                        iterator2 = iterator;
                        continue;
                    }
                    break;
                }
            }
            catch (class_151 class_1512) {
                throw Setting.b(class_1512);
            }
        }
    }

    public Setting(String object, String string, T t) {
        long l = d ^ 0x3797AD41D6C9L;
        Setting setting = object2;
        Object object2 = object;
        Object object3 = object = setting;
        Object object4 = object;
        Object object5 = object;
        object();
        ((Setting)object5).displayName = "";
        ((Setting)object5).description = "";
        ((Setting)object4).hidden = (3 & 4) != 0;
        Object object6 = object;
        ((Setting)object4).subSettings = new ArrayList();
        ((Setting)object4).parent = null;
        ((Setting)object3).attachedFeature = null;
        ((Setting)object3).consumer = null;
        ((Setting)object3).visibilityTest = () -> (4 ^ 5) != 0;
        Object object7 = object;
        Object object8 = object;
        ((Setting)object8).shouldSerialize = (3 >> 1) != 0;
        ((Setting)object8).shouldHaveCommand = (3 >> 1) != 0;
        ((Setting)object7).displayName = object2;
        ((Setting)object7).name = ((String)object2).toLowerCase().replace(RusherhackImpl31.p("b"), RusherhackImpl26.field571("\b"));
        ((Setting)object).description = string;
        ((Setting)object).defaultValue = t;
        ((Setting)object).value = ((Setting)object).defaultValue;
    }

    public Setting<T> onChange(Runnable object) {
        long l = d ^ 0x5073869102FCL;
        Setting setting = object2;
        Object object2 = object;
        object = setting;
        return ((Setting)object).onChange(arg_0 -> Setting.lambda$onChange$1((Runnable)object2, arg_0));
    }

    public void setAttachedFeature(IFeature iFeature) {
        long l = d ^ 0x16116C32EAF2L;
        Setting setting = this;
        setting.attachedFeature = iFeature;
        Object object = this = setting.getSubSettings().iterator();
        try {
            while (true) {
                if (object.hasNext()) {
                    ((Setting)this.next()).setAttachedFeature(iFeature);
                    object = this;
                    continue;
                }
                break;
            }
        }
        catch (class_151 class_1512) {
            throw Setting.b(class_1512);
        }
    }

    @Override
    public boolean reset() {
        long l = d ^ 0x752A4F37A9A9L;
        boolean bl = (3 >> 1) != 0;
        this.reset(bl);
        return bl;
    }

    public Setting<T> setShouldHaveCommand(boolean bl) {
        long l = d ^ 0xC7A83A0D85AL;
        boolean bl2 = bl;
        Setting setting = this;
        setting.shouldHaveCommand = bl2;
        return setting;
    }

    public void setValueObj(Object object) {
        long l = d ^ 0x4EE52BCCF28CL;
        Setting setting = object2;
        Object object2 = object;
        object = setting;
        ((Setting)object).setValue(object2);
    }

    /*
     * WARNING - void declaration
     */
    private boolean string43(JsonElement object) {
        boolean bl;
        block22: {
            boolean bl2;
            Object object2;
            boolean bl3;
            long l;
            block19: {
                block20: {
                    l = d ^ 0x688DE09DFBEDL;
                    bl3 = BooleanSetting.i();
                    Setting setting = object2;
                    object2 = object;
                    object = setting;
                    try {
                        try {
                            bl2 = object2.isJsonArray();
                            if (!bl3) break block19;
                            if (!bl2) {
                            }
                            break block20;
                        }
                        catch (class_151 class_1512) {
                            throw Setting.b(class_1512);
                        }
                        return (2 & 5) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw Setting.b(class_1513);
                    }
                }
                bl2 = false;
            }
            boolean bl4 = bl2;
            object2 = object2.getAsJsonArray().iterator();
            block14: while (true) {
                int n;
                block24: {
                    boolean bl5;
                    Object object3;
                    String string;
                    JsonObject jsonObject;
                    JsonElement jsonElement;
                    block23: {
                        JsonElement jsonElement2;
                        block21: {
                            Object object4 = object2;
                            while (true) {
                                if (!object4.hasNext()) break block14;
                                jsonElement2 = (JsonElement)object2.next();
                                try {
                                    try {
                                        try {
                                            if (!bl3) break block21;
                                            bl = jsonElement2.isJsonObject();
                                            if (!bl3) break block22;
                                        }
                                        catch (class_151 class_1514) {
                                            throw Setting.b(class_1514);
                                        }
                                        if (bl) break;
                                    }
                                    catch (class_151 class_1515) {
                                        throw Setting.b(class_1515);
                                    }
                                    object4 = object2;
                                }
                                catch (class_151 class_1516) {
                                    throw Setting.b(class_1516);
                                }
                            }
                            jsonElement2 = jsonElement;
                        }
                        jsonObject = jsonElement2.getAsJsonObject();
                        try {
                            long unused0 = 0x673A309D7CDD1AB0L ^ l;
                            string = RusherhackImpl31.p("$#''");
                            if (!bl3) break block23;
                            if (!jsonObject.has(string)) continue;
                        }
                        catch (class_151 class_1517) {
                            throw Setting.b(class_1517);
                        }
                        jsonObject = object3;
                        long unused1 = 0x3F89CBC8F8FC1F7AL ^ l;
                        string = RusherhackImpl26.field571(")6*2");
                    }
                    object3 = jsonObject.get(string).getAsString();
                    Iterator<Setting<?>> iterator = ((Setting)object).subSettings.iterator();
                    block16: while (true) {
                        if (!iterator.hasNext()) continue block14;
                        Setting<?> setting = iterator.next();
                        bl5 = setting.getName().equalsIgnoreCase((String)object3);
                        do {
                            if (!bl5) continue block16;
                            bl5 = setting.deserialize(jsonElement);
                        } while (!bl3);
                        break;
                    }
                    try {
                        if (!bl3) break block24;
                        if (!bl5) continue;
                    }
                    catch (class_151 class_1518) {
                        throw Setting.b(class_1518);
                    }
                    n = 4 ^ 5;
                }
                var7_5 = n;
                if (!bl3) break;
            }
            bl = var7_5;
        }
        return bl;
    }

    public List<Setting<?>> getSubSettings() {
        long l = d ^ 0xEF54F50ABB3L;
        return this.subSettings;
    }

    @Override
    public String getDescription() {
        long l = d ^ 0x4F121109AC3DL;
        return this.description;
    }

    public void setParent(Setting<?> setting) {
        long l = d ^ 0x6E0803D3681CL;
        Setting<?> setting2 = setting3;
        Setting<?> setting3 = setting;
        setting = setting2;
        setting.parent = setting3;
    }

    @Override
    public boolean deserialize(JsonElement object) {
        int n;
        block30: {
            int n2;
            block31: {
                int n3;
                Object setting2;
                boolean bl;
                long l;
                block28: {
                    block29: {
                        Object object2;
                        block26: {
                            block27: {
                                boolean bl2;
                                block24: {
                                    l = d ^ 0x335CD541B583L;
                                    bl = BooleanSetting.i();
                                    Setting setting = setting2;
                                    setting2 = object;
                                    object = setting;
                                    try {
                                        block25: {
                                            try {
                                                try {
                                                    try {
                                                        bl2 = setting2.isJsonObject();
                                                        if (!bl) break block24;
                                                        if (!bl2) break block25;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw Setting.b(class_1512);
                                                    }
                                                    object2 = setting2;
                                                    if (bl) {
                                                    }
                                                    break block26;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw Setting.b(class_1513);
                                                }
                                                if (!object2.isJsonNull()) break block27;
                                            }
                                            catch (class_151 class_1514) {
                                                throw Setting.b(class_1514);
                                            }
                                        }
                                        bl2 = false;
                                    }
                                    catch (class_151 class_1515) {
                                        throw Setting.b(class_1515);
                                    }
                                }
                                return bl2;
                            }
                            object2 = setting2;
                        }
                        setting2 = object2.getAsJsonObject();
                        try {
                            try {
                                try {
                                    try {
                                        long unused0 = 0x48E0622AC0B9C650L ^ l;
                                        n3 = setting2.has(RusherhackImpl31.p("4+.?'"));
                                        if (!bl) break block28;
                                        if (n3 == 0) break block29;
                                    }
                                    catch (class_151 class_1516) {
                                        throw Setting.b(class_1516);
                                    }
                                    long unused1 = 0x4F23BED079BAE4AEL ^ l;
                                    n3 = ((Setting)object).deserializeValue(setting2.get(RusherhackImpl26.field571("!&;22")));
                                    if (!bl) break block28;
                                }
                                catch (class_151 class_1517) {
                                    throw Setting.b(class_1517);
                                }
                                if (n3 == 0) break block29;
                            }
                            catch (class_151 class_1518) {
                                throw Setting.b(class_1518);
                            }
                            n3 = 4 ^ 5;
                            break block28;
                        }
                        catch (class_151 class_1519) {
                            throw Setting.b(class_1519);
                        }
                    }
                    n3 = 0;
                }
                n2 = n3;
                try {
                    try {
                        try {
                            long unused2 = 0x14BC733F1B7A6ADBL ^ l;
                            n = setting2.has("name");
                            if (!bl) break block30;
                            if (n == 0) break block31;
                        }
                        catch (class_151 class_15110) {
                            throw Setting.b(class_15110);
                        }
                        long unused3 = 0x453113983AEBF34DL ^ l;
                        n = ((Setting)object).string43(setting2.get("name")) ? 1 : 0;
                        if (!bl) break block30;
                    }
                    catch (class_151 class_15111) {
                        throw Setting.b(class_15111);
                    }
                    if (n != 0) {
                    }
                    break block31;
                }
                catch (class_151 class_15112) {
                    throw Setting.b(class_15112);
                }
                n2 = 3 >> 1;
            }
            n = n2;
        }
        return n != 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    private JsonElement field193() {
        long l = d ^ 0x6FBD8CF8DFACL;
        Setting setting = iterator;
        JsonArray jsonArray = new JsonArray();
        Iterator<Setting<?>> iterator = setting.subSettings.iterator();
        boolean bl = BooleanSetting.i();
        block0: while (true) {
            boolean bl2 = iterator.hasNext();
            while (bl2) {
                Setting setting2 = (Setting)iterator.next();
                bl2 = setting2.shouldSerialize((5 >> 3) != 0);
                if (!bl) continue;
                if (!bl2) continue block0;
                jsonArray.add(setting2.serialize());
                if (!bl) break block0;
                continue block0;
            }
            break;
        }
        return jsonArray;
    }

    public Setting(String string, T object) {
        super(string, "", (Setting)setting2);
        Setting setting = setting2;
        Setting<T> setting2 = object;
        object = setting;
    }

    public String getFullName() {
        Setting setting;
        block5: {
            block6: {
                long l = d ^ 0x7B3ADF010483L;
                boolean bl = BooleanSetting.i();
                try {
                    try {
                        setting = this.parent;
                        if (!bl) break block5;
                        if (setting != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Setting.b(class_1512);
                    }
                    return this.parent.getFullName() + "." + this.name;
                }
                catch (class_151 class_1513) {
                    throw Setting.b(class_1513);
                }
            }
            setting = this;
        }
        return setting.name;
    }

    public AbstractCommand createCommand(AbstractCommand iHideable) {
        Setting setting = iFeature;
        IFeature iFeature = iHideable;
        IHideable iHideable2 = iHideable = setting;
        return new Setting$1((Setting)iHideable2, (AbstractCommand)iFeature, (Setting)iHideable2);
    }

    @Override
    public JsonElement serialize() {
        block5: {
            Setting setting;
            CallSite callSite;
            Setting setting2;
            long l;
            block4: {
                l = d ^ 0x26DCA5D5CB4DL;
                Setting setting3 = setting4;
                Setting setting4 = new JsonObject();
                CallSite callSite2 = Setting.e("\u00c2", (long)-5660279953980194004L, (long)l);
                try {
                    try {
                        long unused0 = 0x79E096A058763AFL ^ l;
                        Setting setting5 = setting4;
                        setting2 = setting5;
                        long unused1 = 0x79C65390623F6714L ^ l;
                        Setting.e("h", (Object)setting5, (Object)Setting.e("\u00c2", ")6*2", (long)-5659319991636792346L, (long)l), (Object)Setting.e("h", (Object)setting3, (long)-5659925516854103117L, (long)l), (long)-5662119520559592974L, (long)l);
                        callSite = RusherhackImpl31.p("4+.?'");
                        setting = setting3;
                        if (callSite2 == false) break block4;
                        Setting.e("h", (Object)setting2, (Object)callSite, (Object)Setting.e("h", (Object)setting, (long)-5660673486079029125L, (long)l), (long)-5665365675393001390L, (long)l);
                        if (Setting.e("h", (Object)Setting.e("\u00e8", (Object)setting, (long)-5660511279235943927L, (long)l), (long)-5658855613813662291L, (long)l) != false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)Setting.e("\u00c2", (Object)class_1512, (long)-5661502013729544955L, (long)l);
                    }
                    setting2 = setting4;
                    long unused2 = 0x292D7BC570FE0584L ^ l;
                    callSite = Setting.e("\u00c2", "name", (long)-5659319991636792346L, (long)l);
                    setting = setting3;
                }
                catch (class_151 class_1513) {
                    throw (Throwable)Setting.e("\u00c2", (Object)class_1513, (long)-5661502013729544955L, (long)l);
                }
            }
            Setting.e("h", (Object)setting2, (Object)callSite, (Object)Setting.e("h", (Object)setting, (long)-5662485886311952096L, (long)l), (long)-5665365675393001390L, (long)l);
        }
        return setting4;
    }

    public void addSubSettings(Setting<?> ... settingArray) {
        int n;
        long l = d ^ 0x4D2BF62B751L;
        Setting<?>[] settingArray2 = settingArray3;
        Setting<?>[] settingArray3 = settingArray;
        settingArray = settingArray2;
        settingArray.subSettings.addAll((Collection)((Object)Setting.e("\u00c2", settingArray3, (long)-3643248113027508216L, (long)l)));
        int n2 = settingArray3.length;
        int n3 = n = 3 ^ 3;
        try {
            while (n3 < n2) {
                int n4 = n++;
                settingArray3[n4].parent = settingArray;
                n3 = n;
            }
        }
        catch (class_151 class_1512) {
            throw Setting.b(class_1512);
        }
    }

    public abstract boolean deserializeValue(JsonElement var1);

    public Setting<T> setVisibility(BooleanSupplier object) {
        long l = d ^ 0x4FB7AA00348FL;
        Setting setting = object2;
        Object object2 = object;
        object = setting;
        ((Setting)object).visibilityTest = object2;
        return object;
    }

    public Setting<T> onChange(Consumer<T> object) {
        long l = d ^ 0x3E737E5CE7BDL;
        Setting setting = object2;
        Object object2 = object;
        object = setting;
        ((Setting)object).consumer = object2;
        return object;
    }

    public T getDefaultValue() {
        long l = d ^ 0x1D6927C9AF36L;
        return this.defaultValue;
    }

    public Setting<T> setDescription(String object) {
        long l = d ^ 0x1B9348EEBD8CL;
        Setting setting = object2;
        Object object2 = object;
        object = setting;
        ((Setting)object).description = object2;
        return object;
    }

    @Override
    public String getName() {
        long l = d ^ 0x6CC1F2ACE703L;
        return this.name;
    }

    public Setting<?> getSubSetting(String string) {
        block5: {
            int n;
            Setting setting;
            long l = d ^ 0x73F1D1E91C89L;
            Setting setting2 = iterator;
            long unused0 = 0x32455953537681F7L ^ l;
            String[] stringArray = string.replace(RusherhackImpl31.p("x"), RusherhackImpl26.field571("y")).split(RusherhackImpl31.p("<enc:3ae14048>"));
            String string2 = stringArray[3 >> 2];
            Iterator<Setting<?>> iterator = setting2.subSettings.iterator();
            boolean bl = BooleanSetting.field331();
            block2: while (true) {
                if (!iterator.hasNext()) break block5;
                setting = (Setting)iterator.next();
                n = setting.getName().equalsIgnoreCase(string2);
                do {
                    if (n == 0) continue block2;
                    n = stringArray.length;
                } while (bl);
                break;
            }
            try {
                if (n > 3 >> 1) {
                    return setting.getSubSetting(string.substring(string2.length() + (3 >> 1)));
                }
            }
            catch (class_151 class_1512) {
                throw Setting.b(class_1512);
            }
            return setting;
        }
        return null;
    }

    public Setting<?> getParent() {
        long l = d ^ 0x646AA8D070AAL;
        return this.parent;
    }

    @Deprecated
    public Setting<T> setChangeAction(Runnable object) {
        long l = d ^ 0x708AA9D2366BL;
        Setting setting = object2;
        Object object2 = object;
        object = setting;
        return ((Setting)object).onChange((Runnable)object2);
    }

    public List<Setting<?>> getAllSubSettings() {
        long l = d ^ 0x10539BA7E995L;
        Setting setting = this;
        ArrayList arrayList = new ArrayList(setting.subSettings);
        Object object = this = setting.subSettings.iterator();
        while (true) {
            if (!object.hasNext()) break;
            Setting setting2 = (Setting)this.next();
            object = this;
            arrayList.addAll((Collection)setting2.getAllSubSettings());
        }
        return arrayList;
    }

    @Override
    public String getReferenceKey() {
        long l = d ^ 0x1F0C7D7DF6EFL;
        Setting setting = stringBuilder;
        StringBuilder stringBuilder = new StringBuilder();
        try {
            if (setting.attachedFeature != null) {
                stringBuilder.append(setting.attachedFeature.getReferenceKey()).append(RusherhackImpl31.p("l"));
            }
        }
        catch (class_151 class_1512) {
            throw Setting.b(class_1512);
        }
        long unused0 = 0x2C7CEB85AB49A022L ^ l;
        return stringBuilder.append(RusherhackImpl26.field571("423#.9 y")).append(setting.getFullName()).toString();
    }

    private static /* synthetic */ void lambda$onChange$1(Runnable object, Object object2) {
        long l = d ^ 0x278B65665D2L;
        Runnable runnable = object;
        object = object2;
        object2 = runnable;
        object2.run();
    }

    @Override
    public String getDisplayName() {
        long l = d ^ 0x104FE6B68143L;
        return this.displayName;
    }

    public T getValue() {
        long l = d ^ 0x71018B40AF67L;
        return this.value;
    }

    @Override
    public boolean isHidden() {
        boolean bl;
        block11: {
            block12: {
                boolean bl2;
                block9: {
                    long l = d ^ 0x66E2F5254304L;
                    boolean bl3 = BooleanSetting.i();
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        bl2 = this.hidden;
                                        if (!bl3) break block9;
                                        if (!bl2) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Setting.b(class_1512);
                                    }
                                    bl = this.visibilityTest.getAsBoolean();
                                    if (!bl3) break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw Setting.b(class_1513);
                                }
                                if (bl) break block12;
                            }
                            catch (class_151 class_1514) {
                                throw Setting.b(class_1514);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1515) {
                        throw Setting.b(class_1515);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    public boolean shouldHaveCommand() {
        long l = d ^ 0x55C3DA2B01CBL;
        return this.shouldHaveCommand;
    }

    public boolean isHiddenByDefault() {
        long l = d ^ 0x739852C9507EL;
        return this.hidden;
    }

    public Setting<T> setHidden(boolean bl) {
        long l = d ^ 0x5249D53EC566L;
        boolean bl2 = bl;
        Setting setting = this;
        setting.hidden = bl2;
        return setting;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void setValue(T object) {
        block9: {
            Consumer<Void> consumer;
            block10: {
                Setting setting;
                Setting setting2;
                boolean bl;
                block8: {
                    long l = d ^ 0x2B8A32643441L;
                    bl = BooleanSetting.field331();
                    var0_1 = var1_2;
                    setting2 = this;
                    try {
                        try {
                            setting = setting2;
                            if (bl) break block8;
                            if (setting.value == var0_1) break block9;
                        }
                        catch (class_151 class_1512) {
                            throw Setting.b(class_1512);
                        }
                        setting = setting2;
                        setting2.value = var0_1;
                    }
                    catch (class_151 class_1513) {
                        throw Setting.b(class_1513);
                    }
                }
                try {
                    try {
                        consumer = setting.consumer;
                        if (bl) break block10;
                        if (consumer == null) break block9;
                    }
                    catch (class_151 class_1514) {
                        throw Setting.b(class_1514);
                    }
                    consumer = setting2.consumer;
                }
                catch (class_151 class_1515) {
                    throw Setting.b(class_1515);
                }
            }
            consumer.accept(var0_1);
        }
    }

    public Setting<T> setShouldSerialize(boolean bl) {
        long l = d ^ 0x57C9253BEEFBL;
        boolean bl2 = bl;
        Setting setting = this;
        setting.shouldSerialize = bl2;
        return setting;
    }

    @Override
    public boolean shouldSerialize(boolean bl) {
        long l = d ^ 0x343DF99E8A85L;
        boolean bl2 = bl;
        Setting setting = this;
        return setting.shouldSerialize;
    }

    public void setDisplayName(String object) {
        long l = d ^ 0x771704159407L;
        Setting setting = object2;
        Object object2 = object;
        object = setting;
        ((Setting)object).displayName = object2;
    }

    public abstract String getDisplayValue();

    public abstract JsonElement serializeValue();

    public static void field206(boolean bl) {
        field185 = bl;
    }

    public static boolean string140() {
        return field185;
    }

    public static boolean string87() {
        boolean bl = Setting.string140();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw Setting.b(class_1512);
        }
        return false;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 b(class_151 class_1512) {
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4D5B;
        if (f[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/core/setting/Setting", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = e[n2].getBytes("ISO-8859-1");
            Setting.f[n2] = Setting.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Setting.a(n, l);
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
            throw new RuntimeException("org/rusherhack/core/setting/Setting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (s[n3] != null) {
            return n3;
        }
        Object object = r[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 24;
            case 1 -> 51;
            case 2 -> 38;
            case 3 -> 21;
            case 4 -> 54;
            case 5 -> 11;
            case 6 -> 6;
            case 7 -> 19;
            case 8 -> 27;
            case 9 -> 63;
            case 10 -> 10;
            case 11 -> 53;
            case 12 -> 36;
            case 13 -> 12;
            case 14 -> 3;
            case 15 -> 1;
            case 16 -> 31;
            case 17 -> 44;
            case 18 -> 26;
            case 19 -> 34;
            case 20 -> 60;
            case 21 -> 55;
            case 22 -> 8;
            case 23 -> 43;
            case 24 -> 48;
            case 25 -> 62;
            case 26 -> 7;
            case 27 -> 52;
            case 28 -> 2;
            case 29 -> 13;
            case 30 -> 42;
            case 31 -> 4;
            case 32 -> 14;
            case 33 -> 28;
            case 34 -> 20;
            case 35 -> 30;
            case 36 -> 58;
            case 37 -> 22;
            case 38 -> 39;
            case 39 -> 5;
            case 40 -> 18;
            case 41 -> 56;
            case 42 -> 23;
            case 43 -> 35;
            case 44 -> 41;
            case 45 -> 50;
            case 46 -> 33;
            case 47 -> 17;
            case 48 -> 9;
            case 49 -> 57;
            case 50 -> 29;
            case 51 -> 32;
            case 52 -> 59;
            case 53 -> 46;
            case 54 -> 45;
            case 55 -> 61;
            case 56 -> 15;
            case 57 -> 0;
            case 58 -> 16;
            case 59 -> 40;
            case 60 -> 47;
            case 61 -> 37;
            case 62 -> 25;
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
        Setting.s[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = r;
        r[0] = "<|v>m\u0007 ftbw\u00130e?sp\u00006 buk\u0006:`v>L\u0017'zx~x";
        objectArray[1] = Boolean.TYPE;
        Setting.s[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        Setting.s[2] = "java/lang/Void";
        objectArray[3] = "4GD,\u0007U8OEgN]$GG,*I8Fln\u0005W2F]";
        objectArray[4] = "N?\u001fQ)\u0006E0\u000e\u001eT\u001eV7\u0007W";
        objectArray[5] = "\u0010\f\\H/\u0019\f\u0016^\u00145\r\u001c\u0015\u0015\u00051\u0005\u001a\u0010OH4\u0001\u000f\u0012\u0015\u03ee";
        objectArray[6] = "\u0017?(!=&\t72nZ'\u0018,?4|!";
        objectArray[7] = "pO)_[^{@8\u0010:PpK<J";
        objectArray[8] = "\u0014A*H`\u0019\u0018I+\u0003)\u0011\u0004A)HM\u0005\u0018@\u0006\u0014u\u0017\u000e";
        objectArray[9] = "(R5F`\u0016$Z4\r)\u001e8R6FM\n$S\u0017\nm\u001c(I";
        objectArray[10] = "\u0017]9xOq\u000bG;$Ue\u001bDp5Rv\u001d\u0001-3Ip\u0011A9x\u007fk\u0017C;7SW\u001d[*?Sc";
        objectArray[11] = "IcI\u001c\u0001\u0014WkSSc\bPv";
        objectArray[12] = "\u000b\"\u0006O!G\u00178\u0004\u0013;S\u0007;O\u0002?[\u0001>\u0015O:_\u0014<O\u00a0";
        objectArray[13] = "\u0017\u0000@b\u0000m\u0017\u0000W>\fb\rKW \fw\n:\u0005y\\";
        objectArray[14] = "RHX]@\u001f'hSRQPZp@UX\u00192";
        objectArray[15] = ";Xz!\u000040Wknm00K_%_-4Wo%";
        objectArray[16] = Integer.TYPE;
        Setting.s[16] = "java/lang/Integer";
        objectArray[17] = "ugSg\nx~hB(w`moKafavjAcV";
        objectArray[18] = "^1Ha \u001aB+J=:\u000eR(\u0001,=\u001dTmI*3\u001bD1Ja\u001b)T\"[: \n";
        objectArray[19] = "\u0013\rbG\u00132\u0018\u0002s\bo+\u0017\u0002uDQ;";
        objectArray[20] = "}\\\u000eQJ\u0014cT\u0014\u001e\u0002\u0014y^\fY\u000b\u000f9\u007f\u0017_\b\u0004vS+E\u0014\u0011{T\u001dB";
        objectArray[21] = "yfGY\u0017\u001agn]\u0016_\u001a}dEQV\u0001=D^VJ\u001a~bC";
        objectArray[22] = "&hF5T\u00018`\\z;\u0006>hI'";
        objectArray[23] = "c\t\\+TS\u0016)W$E\u001cw'\\/AF\u0003";
        objectArray[24] = "d^RS[dzVH\u001c6~bSAQ\u0001xaQ";
        objectArray[25] = "\u0016xN@|\u0003\u0014uG\u0006\u001a\u001cU!\u0017C\u001a\\\u0010}\tY~^\u001dtO?+\u0015\u0010'NMu[Jxv";
        objectArray[26] = "$m\r\u001cKg pD-L0\u007fgKHJ-\u0019qML@n)b\\ON";
        objectArray[27] = "\u0011~/RI@\u0015cfcI\u001dBfi\u0007Y.Eki\u000e%M\u0012k*\\B\u0012\u00125+";
        objectArray[28] = "\u0007C=!L\u0016Z]-:3\n<\u0004z}L\u0014X\u0006wt\nr\u0007\u0002\u007f:U\u0016\u0005\u000fv|3";
        objectArray[29] = "z#)\"h.x\u007fiy\u0011z+)\u0010 st'7v}`v&E)kvp$%(x)hG";
        objectArray[30] = ";o\r\u0013H^f|\u000f\u0012:Wlq#\bxCfk-\u0019XUjqjMYEy4\u0014\u0017HS=\r";
        objectArray[31] = "o\u0004T$\u0012p5\u0015B`+g=\u000b)g\u00166.\u0001Me\u001b?hg\u0013>Ln#\u0001N-NoQ^X;Hm1_KdP\u000e";
        objectArray[32] = "\nGNKY.L]B\u0014?2IPJ@C4O=\fHU)J\f\rM\u0005?5";
        objectArray[33] = "\"4T).@&)\u001d\u00189\u0010x8\u000bt\u0002\u0019a($\u007f'\u0015v#\u0003\u0018{H&+T}\"\t|\"";
        objectArray[34] = "\u0019\u0013\u001cFPY_\t\u0010\u00196MJ\u0005+@R$I\u0015\u001b\u001cW[YV\rB6\u001d\u001eP\f\u001fSD_\n\u0005$";
        objectArray[35] = "I3A\u0010J\u0014M.\b!\u01c2$MzCO\u001dA\u0014;\u0019F&\u001d\u0005%\u0019BF\u001c\u0016z\u0001!";
        objectArray[36] = "&oiq\u0017\u0015\"r @\u0011%*~#;\u001c]\"&;/{\u0014{o)'\u0003\u001c#w=@";
        objectArray[37] = "bCF=\u001e\u0015,_\u0019b\"\u02d1]\u001bN>LV8B\u000fdEm";
        objectArray[38] = "\u0001 \u0013\u000b\u0019\"\u0005=Z:\u001a\u007f@\u001fU^\u0011TU4E:N/\u0004.N^L\"\rh(";
        objectArray[39] = "\u0019rF~b}\u001b\u007fO8\u0004b_%\u0005}~xD ~k~dS4En8iDOE<<fD+G15 \"";
        objectArray[40] = "E&Q'(SA;\u0018\u0016>\u000e\u0003:\u0016\u0016}[A9Qs$\u001a\u001b0j/5\u0004\u001b4\n.&[\u0003W";
        objectArray[41] = "h_MJ,\u001clB\u0004{ M9B\u001b\u001d@\u0015m\u0017\u0018@%L,M\u0011";
        objectArray[42] = "+\u0014\u0017`o\u0003/\t^Ql^j>Q;X^j\u0019M7lH\u0016ZV/aUk\u001cL#>3";
        objectArray[43] = "-\u0003\u0003o;9)\u001eJ^;dk\u0019B?/uq\u0015^^l4(\r^:n9!K";
        objectArray[44] = "w\f\u001cuam*\u001f\u001et\u0013j6,\u0000ruL'\f\u0016~o\u000btVB{(n-\u0017\u0018r\u0013";
        objectArray[45] = "N$\u0014\b\\g\u00145\u0002Lep\u001c+1\n\u0002a\u001d=\u0015\u0001e\"M\u007f\u0016\u0016\u0001 @vPp^$H8\u000f\u0014\\)A~iI\u0014~\u0013$\tH\u0007!\u000bG";
        objectArray[46] = "LcM\u0019WeNnD_1}\u0010\u001a\u0012\u0019\\{<7\u000e\u000b1:Jf\n\u0000U8GoLf";
        objectArray[47] = "\u0004|-B\t!Ro,\tt$\u0011TuB\bM\u0005r(\u0003\r7\u0001lp[tr\u0010nv_\t4\nb)9";
        objectArray[48] = "\n\u0002*`24\u000e\u001fcQ\u01eb\u0004\r\u0011v1,bP\u0002t0^=\u000fJ\u007fj;dN\u0010vQ";
        objectArray[49] = "E0\u000b\t]x\u0018#\t\b/q\u0012.%\u0012me\u00184%\u0013Uw\u000eRQ\u000f\u0016&\u0006oSSV}\u007f";
        objectArray[50] = ",h\u000e@AU.e\u0007\u0006'Uz3YCG1}/KN\\\nxiFY'";
        objectArray[51] = "e\fi<3\fa\u0011 \r3Q#\u0010(l6X9\u000f?\re^?\u001d k8M=\u001cR4g\u00056F7m&_?}";
        objectArray[52] = "hM7\u000fK\\lP~>@\n\u001e\\eXH\u0001UPpB[]>XsUYlhM7\u000fK\\lP~>";
        objectArray[53] = ">)@(NI6*W*\u007fX/3<m\u000eE16\\l\u001d\u001a)U";
        objectArray[54] = "A\u0010U\u0014y\u001cE\r\u001c%\u01c4,F\u0003\tEgJ\u001b\u0010\u000bD\u0015";
        objectArray[55] = "E\u001c\u0006Dep\u0018\u000f\u0004E\u0017w\u0004<\u001aCqP\u0002\u001a\u0005$..F\u0010ZAwo\u001c\u0019a";
        objectArray[56] = "v\u0013A3\ryr\u000e\b\u0002\u0019 1\u000f\u001c~at:YKnQp'\u0010";
        objectArray[57] = "e5%\u001f$,a(l.3q\"%wJ)n5D$L/|*\"y_-}X";
        objectArray[58] = "tL\u0018bn\u000bpQQS|R-@NS?\u0005-\u0003\u001c4`\u0005s\u0002";
        objectArray[59] = "BID\u000b,\u0018\u001fZF\n^\u0011\u0015Wj\u0010\u0005\u0002\u0002JE\u0004^EE\u0013\\\r:GH\u001a\u001ak";
        objectArray[60] = "\u0018k`ViX\u001afi\u0010\u000fQZ+1Mt}L0?SbwJ-5)4\u0001\u001b)>M6\f\u0012oX\u00107\u0005Mm=Iv_DV";
        objectArray[61] = "13G\u000fN\u001e5.\u000e>KRp+\u0017^OBB/\u0015B_TaB\u0017L\u001c\u0016n(D\u0001\u001a_";
        objectArray[62] = "hqTJs;it\u0004\\\fl9`B0140.\u0001Wn4n/>";
        objectArray[63] = "e\u00143>c\u00118\u00071?\u0011\u0016$4/9w>%\f=/\u0011NgO:et\u0017&\u00153^";
        objectArray[64] = "\\aR}S\b^=\u0012&*T\u001dj\u0011,VR\u001b\u0007W$@O\u001e6V!\u0010Ya";
        objectArray[65] = "]t_\u0016D.Yi\u0016'Nw\u0005hd\u001c\u0015&\u001fc\u0000\u001e\u0018/Y";
        objectArray[66] = "<7\u001fO\u001c48*V~\u000bdf;@\u0012+i{'M\u001a\u0011vlF\u001dFIj:#D\u0007\u0013c\u0001\u007f\u001cG\u001e?d&]\u001d\u0017\u0004";
        objectArray[67] = "\t\u007f?kEiOe34#uMH$q_e6<y0M/Se8jD\u0014";
        objectArray[68] = "I!OX4\u007fK,F\u001eRa\u001fd\u0013N9vru\bY?uOu\u0013W0\u001b\u001bc\tJ<&\u001bx\u0007ER O$\bA6\"B-N'";
        objectArray[69] = "?g@\u0007c{tx^_\t\u04b3\u000f.\f\u0005v#k,\u0001\f0E4(\tBo!6%\u0000\u0004\t";
        objectArray[70] = "\u0017~1\u0012&I\u0013cx#4\u0018Qn`B.\u0018V~VN1\u0005*bj\u001b0\u001dF7u\u001d!";
        objectArray[71] = "*T]\tM\u0015+Q\r\u001f2D\u007fNq\u001eBX\u0016\f\u000fJ\\\u001fsUN\u0010U$";
        objectArray[72] = "M%kl9\u0013\u0018:m}]\u0010M9\u001am\u0017\u0018G!>\u007f;\u007f\u0019}jxf\u001a@<0q]";
        objectArray[73] = "7u(u\u000b\u007f3haD\b\"vMw <2`_~8\u001b.lkhDX5tfu9\u001e/x9\u0013";
        objectArray[74] = "-*/uj4)7fDjek#p-wBy>yD=9($r ?4!b";
        objectArray[75] = "Zm%=XdI|&3a=\\})\"\u001dT\n( d^3U(~eamFq'9\u0001lU.?Z";
        objectArray[76] = "k\u0001'\u000e]fo\u001cn?];-\u001df^X27\u0002qaX2+\u001d\u001c\u0005S16\u0002zX@37p%\u0007\b8m\u0015|FR1V";
        objectArray[77] = "*\u0003yQ\u000b*.\u001e0`\u001czp\u000f&\f<wm\u0013+\u0004\u0006hzr{X^t,\u0017\"\u0019\u0004}";
        objectArray[78] = "Dl\u0016\u0006`)@q_7wt\u0005TQKer\u0019pAyap\u0005`WZ\fr\u000b#\u0015Uf!F%\\75h\u001e~NW4{Af-";
        objectArray[79] = "OB\u0000{tAB\u001a\u0016g\u001b]C\"\u0001szGKyF4#^B\u001dD9*\u0018$";
        objectArray[80] = "d^\u0000+_t`CI\u001aH)%qR~N)Y\u0012\u0005~\r{>M\u0005 \fD`^\\yP$aM\u0003a3";
        objectArray[81] = "J^O\u001aOqNC\u0006+L,\u000bt\tAx,\u000bS\u0015MLAL\u0012LTE%N\u001fE\u0012#|\u0006\u0014EG\u0013x\u001b]t";
        objectArray[82] = "SQ\u001eX\r\u0000WLWi\u000e]\u0012fL\f\f0U\u001d\u001d\u0016\u0007TW\u0010\u0014Pa";
        objectArray[83] = "\u0013RZ(K\"ICLlr3@M'kOdRWCiBm\u00141\u001d2\u0015<_W@!\u0017=-";
        objectArray[84] = "R\r}I\u0012!_UkU}(ANm]\u0011A\u0002\u000b8D\u001b%\u0000\u00061\u0002}*\u0002KrT\u001d'Z]n;";
        objectArray[85] = "4ME\u0000h\u0005g\u0000CI\n\u00002C!Ud\u0002%R\u001dSg,2N{\u00037W Y\u001f\u0001:^f?";
        objectArray[86] = "+vmW\u001e\u001a/k$f\u0015L]g?\u0000\u001dG\u0016j-\u0007\u0015\u0013&y<\u0004\u001b*+vmW\u001e\u001a/k$f";
        objectArray[87] = "\u0012\bP\u000f\u001fb\\\u0014\u000fP#{-PX\fM!H\t\u0019VD\u001a";
        objectArray[88] = "W\fQkmb\r\u001dG/T|\u0000\u0014,(i$\u0016\tH*d-Po\u0015+mrR\nLj7{i";
        objectArray[89] = "E\u000fl8sIA\u0012%\td\u0014\u0002\u001f>m~\u000b\u0015 >mb\u0014xD5n\u007f\u000b\u001e\u0019&l~y";
        Object[] objectArray2 = objectArray;
        objectArray[90] = "4M\u000069}0PI\u0007.0cgV{),oS@\u0007j7w^]z,-{\u0001";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Setting.e(l, l2);
            object = r[n];
            try {
                if (!(object instanceof String)) break block2;
                Setting.r[n] = clazz = Class.forName(s[n]);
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
        Field field = Setting.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Setting.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Setting.e(l, l2);
        Object object = r[n];
        if (object instanceof String) {
            String string = s[n];
            int n2 = string.indexOf(8);
            Class clazz = Setting.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Setting.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Setting.c(clazz3, string2, clazz2)) != null) {
                    Setting.r[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Setting.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Setting.r[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Setting.f(526385615395183L, 0L);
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
        Method method = Setting.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Setting.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Setting.e(l, l2);
        Object object = r[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = s[n];
                int n3 = string2.indexOf(8);
                clazz3 = Setting.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Setting.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Setting.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Setting.r[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Setting.f(526385615395183L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Setting.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Setting.r[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Setting.f(526385615395183L, 0L);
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
            if (c == '\u00e8' || c == '\u00d9' || c == '\u00d6' || c == '\u00d4') {
                field = Setting.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Setting.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Setting.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/setting/Setting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Setting.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Setting.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T e(Object... args) {
        return null;
    }
    private static <T> T get(Object... args) {
        return null;
    }
    private static <T> T has(Object... args) {
        return null;
    }
    private static <T> T run(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

