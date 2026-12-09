/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 */
package org.rusherhack.core.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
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
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.ListSetting$1;
import org.rusherhack.core.setting.ListSetting$2;
import org.rusherhack.core.setting.ListSetting$3;
import org.rusherhack.core.setting.ListSetting$4;
import org.rusherhack.core.setting.ListSetting$5;
import org.rusherhack.core.setting.ListSetting$6;
import org.rusherhack.core.setting.ListSetting$ListHolder;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ListSetting<T>
extends Setting<ListSetting$ListHolder<T>>
implements Iterable<T> {
    private final boolean string42;
    private static String[] invoke136;
    private static final long c;
    private static final String[] h;
    private static final String[] i;
    private static final Map j;
    private static final Object[] t;
    private static final String[] u;

    public AbstractCommand createClearCommand(AbstractCommand iHideable) {
        long l = c ^ 0x51669A737CB4L;
        ListSetting listSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = listSetting;
        long unused0 = 0x12B621D364019956L ^ l;
        long unused1 = 0x42103B45B02EFEBL ^ l;
        return new ListSetting$6((ListSetting)iHideable, (AbstractCommand)iFeature, "clear", "Clears the list");
    }

    public Collection<T> getList() {
        long l = c ^ 0x5DEBF3D69A44L;
        return ((ListSetting$ListHolder)this.getValue()).field539;
    }

    @Override
    public ListSetting<T> setDescription(String object) {
        ListSetting listSetting = object2;
        Object object2 = object;
        object = listSetting;
        return (ListSetting)super.setDescription((String)object2);
    }

    public ListSetting(String string, T ... TArray) {
        super(string, "", (Collection<T>)new ArrayList<T>(List.of(TArray3)));
        T[] TArray2 = TArray3;
        T[] TArray3 = TArray;
        TArray = TArray2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public AbstractCommand createCommand(AbstractCommand abstractCommand) {
        AbstractCommand abstractCommand2;
        block20: {
            ListSetting listSetting;
            block21: {
                boolean bl;
                block18: {
                    block19: {
                        block16: {
                            block17: {
                                ListSetting listSetting2;
                                long l = c ^ 0x18EED4A3263AL;
                                bl = BooleanSetting.i();
                                listSetting = this;
                                if (listSetting.string42) {
                                    ListSetting listSetting3 = listSetting;
                                    listSetting2 = listSetting;
                                } else {
                                    ListSetting listSetting4 = listSetting;
                                    listSetting2 = listSetting;
                                }
                                abstractCommand2 = abstractCommand = listSetting2.createAddCommand((AbstractCommand)this);
                                try {
                                    try {
                                        if (!bl) break block16;
                                        if (abstractCommand2 == null) break block17;
                                    }
                                    catch (class_151 class_1512) {
                                        throw ListSetting.a(class_1512);
                                    }
                                    ((AbstractCommand)this).registerSubCommand(abstractCommand);
                                }
                                catch (class_151 class_1513) {
                                    throw ListSetting.a(class_1513);
                                }
                            }
                            abstractCommand2 = abstractCommand = listSetting.createRemoveCommand((AbstractCommand)this);
                        }
                        try {
                            try {
                                if (!bl) break block18;
                                if (abstractCommand2 == null) break block19;
                            }
                            catch (class_151 class_1514) {
                                throw ListSetting.a(class_1514);
                            }
                            ((AbstractCommand)this).registerSubCommand(abstractCommand);
                        }
                        catch (class_151 class_1515) {
                            throw ListSetting.a(class_1515);
                        }
                    }
                    abstractCommand2 = abstractCommand = listSetting.createListCommand((AbstractCommand)this);
                }
                try {
                    try {
                        if (!bl) break block20;
                        if (abstractCommand2 == null) break block21;
                    }
                    catch (class_151 class_1516) {
                        throw ListSetting.a(class_1516);
                    }
                    ((AbstractCommand)this).registerSubCommand(abstractCommand);
                }
                catch (class_151 class_1517) {
                    throw ListSetting.a(class_1517);
                }
            }
            abstractCommand2 = abstractCommand = listSetting.createClearCommand((AbstractCommand)this);
        }
        try {
            if (abstractCommand2 == null) return this;
            ((AbstractCommand)this).registerSubCommand(abstractCommand);
            return this;
        }
        catch (class_151 class_1518) {
            throw ListSetting.a(class_1518);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean add(T object) {
        boolean bl;
        block8: {
            boolean bl2;
            block9: {
                Consumer<ListSetting$ListHolder> consumer;
                ListSetting listSetting;
                block10: {
                    long l = c ^ 0x37D96AFFE771L;
                    boolean bl3 = BooleanSetting.i();
                    Object var0_1 = listSetting;

                    listSetting = this;
                    bl = bl2 = listSetting.getList().add(var0_1);
                    try {
                        try {
                            try {
                                try {
                                    if (!bl3) break block8;
                                    if (!bl) break block9;
                                }
                                catch (class_151 class_1512) {
                                    throw ListSetting.a(class_1512);
                                }
                                consumer = listSetting.consumer;
                                if (!bl3) break block10;
                            }
                            catch (class_151 class_1513) {
                                throw ListSetting.a(class_1513);
                            }
                            if (consumer == null) break block9;
                        }
                        catch (class_151 class_1514) {
                            throw ListSetting.a(class_1514);
                        }
                        consumer = listSetting.consumer;
                    }
                    catch (class_151 class_1515) {
                        throw ListSetting.a(class_1515);
                    }
                }
                consumer.accept((ListSetting$ListHolder)listSetting.getValue());
            }
            bl = bl2;
        }
        return bl;
    }

    public AbstractCommand createRemoveCommand(AbstractCommand iHideable) {
        IFeature iFeature;
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = c ^ 0x54C04045F185L;
                    ListSetting listSetting = iFeature2;
                    IFeature iFeature2 = iHideable;
                    iHideable = listSetting;
                    boolean bl2 = BooleanSetting.i();
                    long unused0 = 0x6E5E0E307D81B1CCL ^ l;
                    long unused1 = 0x4625569B7C535AF8L ^ l;
                    iFeature2 = new ListSetting$4((ListSetting)iHideable, (AbstractCommand)iFeature2, "=*\" 9*", "Removes from the list");
                    String[] stringArray = new String[3];
                    long unused2 = 0xBD3D14725F85423L ^ l;
                    stringArray[3 & 4] = "=\"";
                    long unused3 = 0x46744F90BC24C500L ^ l;
                    stringArray[3 & 5] = "delete";
                    long unused4 = 0x57AC9518A3E7EC63L ^ l;
                    stringArray[2] = "+*#";
                    iFeature2.addAliases(stringArray);
                    boolean bl3 = bl2;
                    try {
                        try {
                            iFeature = iFeature2;
                            if (bl3) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw ListSetting.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw ListSetting.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
        return iFeature;
    }

    @Override
    public ListSetting<T> setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        ListSetting listSetting = this;
        return (ListSetting)super.setShouldSerialize(bl2);
    }

    public boolean contains(T object) {
        long l = c ^ 0xF2F3D9E8042L;
        ListSetting listSetting = listSetting2;
        ListSetting<T> listSetting2 = object;
        object = listSetting;
        return ((ListSetting)object).getList().contains(listSetting2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean removeAll(T ... TArray) {
        boolean bl;
        block8: {
            boolean bl2;
            block9: {
                Consumer<ListSetting$ListHolder> consumer;
                block10: {
                    long l = c ^ 0x11E181AC5865L;
                    boolean bl3 = BooleanSetting.field331();
                    T[] TArray2 = TArray3;
                    T[] TArray3 = TArray;
                    TArray = TArray2;
                    bl = bl2 = TArray.getList().removeAll((Collection)((Object)ListSetting.f("\u00c5", TArray3, (long)7826449900198687355L, (long)l)));
                    try {
                        try {
                            try {
                                try {
                                    if (bl3) break block8;
                                    if (!bl) break block9;
                                }
                                catch (class_151 class_1512) {
                                    throw ListSetting.a(class_1512);
                                }
                                consumer = TArray.consumer;
                                if (bl3) break block10;
                            }
                            catch (class_151 class_1513) {
                                throw ListSetting.a(class_1513);
                            }
                            if (consumer == null) break block9;
                        }
                        catch (class_151 class_1514) {
                            throw ListSetting.a(class_1514);
                        }
                        consumer = TArray.consumer;
                    }
                    catch (class_151 class_1515) {
                        throw ListSetting.a(class_1515);
                    }
                }
                consumer.accept((ListSetting$ListHolder)TArray.getValue());
            }
            bl = bl2;
        }
        return bl;
    }

    public abstract JsonElement serializeElement(T var1);

    public ListSetting(String string, String string2, boolean bl, Collection<T> iterable) {
        super(string, string2, new ListSetting$ListHolder(new AtomicBoolean((4 ^ 5) != 0), iterable2));
        block4: {
            boolean bl2;
            block6: {
                block5: {
                    long l = c ^ 0x68BDBC60CFA2L;
                    ListSetting listSetting = iterable2;
                    Iterable<T> iterable2 = iterable;
                    iterable = listSetting;
                    boolean bl3 = BooleanSetting.i();
                    ((ListSetting)iterable).string42 = bl;
                    Iterable<Object> iterable3 = iterable;
                    ((Setting)((Object)iterable)).defaultValue = new ListSetting$ListHolder(new AtomicBoolean((2 ^ 3) != 0), List.copyOf((Collection)iterable2));
                    boolean bl4 = bl3;
                    try {
                        try {
                            if (!Setting.string140()) break block4;
                            if (!bl4) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw ListSetting.a(class_1512);
                        }
                        bl2 = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw ListSetting.a(class_1513);
                    }
                }
                bl2 = true;
            }
            BooleanSetting.string76(bl2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean addAll(T ... TArray) {
        boolean bl;
        block8: {
            boolean bl2;
            block9: {
                Consumer<ListSetting$ListHolder> consumer;
                block10: {
                    long l = c ^ 0x44F0CE37E279L;
                    boolean bl3 = BooleanSetting.field331();
                    T[] TArray2 = TArray3;
                    T[] TArray3 = TArray;
                    TArray = TArray2;
                    bl = bl2 = TArray.getList().addAll((Collection)((Object)ListSetting.f("\u00c5", TArray3, (long)-2989977120498759577L, (long)l)));
                    try {
                        try {
                            try {
                                try {
                                    if (bl3) break block8;
                                    if (!bl) break block9;
                                }
                                catch (class_151 class_1512) {
                                    throw ListSetting.a(class_1512);
                                }
                                consumer = TArray.consumer;
                                if (bl3) break block10;
                            }
                            catch (class_151 class_1513) {
                                throw ListSetting.a(class_1513);
                            }
                            if (consumer == null) break block9;
                        }
                        catch (class_151 class_1514) {
                            throw ListSetting.a(class_1514);
                        }
                        consumer = TArray.consumer;
                    }
                    catch (class_151 class_1515) {
                        throw ListSetting.a(class_1515);
                    }
                }
                consumer.accept((ListSetting$ListHolder)TArray.getValue());
            }
            bl = bl2;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public ListSetting$ListHolder<T> parseValue(String object, boolean bl) {
        ArrayList<T> arrayList;
        block18: {
            int n;
            Object object2;
            boolean bl2;
            block16: {
                int n2;
                block17: {
                    block15: {
                        long l = c ^ 0x2D5D454415C0L;
                        bl2 = BooleanSetting.field331();
                        ListSetting listSetting = object2;
                        object2 = object;
                        object = listSetting;
                        try {
                            try {
                                n2 = ((String)object2).startsWith("\u0014");
                                if (bl2) break block15;
                                if (n2 == 0) break block16;
                            }
                            catch (class_151 class_1512) {
                                throw ListSetting.a(class_1512);
                            }
                            n2 = ((String)object2).endsWith("4") ? 1 : 0;
                        }
                        catch (class_151 class_1513) {
                            throw ListSetting.a(class_1513);
                        }
                    }
                    try {
                        try {
                            if (bl2) break block17;
                            if (n2 == 0) break block16;
                        }
                        catch (class_151 class_1514) {
                            throw ListSetting.a(class_1514);
                        }
                        n2 = 3 & 5;
                    }
                    catch (class_151 class_1515) {
                        throw ListSetting.a(class_1515);
                    }
                }
                object2 = ((String)object2).substring(n2, ((String)object2).length() - (3 & 5));
            }
            arrayList = new ArrayList<T>();
            object2 = ((String)object2).split("c");
            int n3 = ((String[])object2).length;
            int n4 = n = 3 & 4;
            while (n4 < n3) {
                block19: {
                    String string = object2[n];
                    if (bl2) break block18;
                    T t = ((ListSetting)object).parseElement(string);
                    try {
                        try {
                            if (t == null && !bl2) break block19;
                        }
                        catch (class_151 class_1516) {
                            throw ListSetting.a(class_1516);
                        }
                        arrayList.add(t);
                    }
                    catch (class_151 class_1517) {
                        throw ListSetting.a(class_1517);
                    }
                }
                n4 = ++n;
            }
            if (bl) {
                Object object3 = object2 = arrayList.iterator();
                while (object3.hasNext()) {
                    Object object4 = object2;
                    object3 = object4;
                    Object e = object4.next();
                    ((ListSetting)object).add(e);
                }
            }
        }
        return new ListSetting$ListHolder(((ListSetting$ListHolder)((Setting)object).getValue()).field595, arrayList);
    }

    public ListSetting(String string, String string2, T ... TArray) {
        super(string, string2, (Collection<T>)new ArrayList<T>(List.of(TArray3)));
        T[] TArray2 = TArray3;
        T[] TArray3 = TArray;
        TArray = TArray2;
    }

    @Override
    public JsonElement serializeValue() {
        long l = c ^ 0x12B98B433BBCL;
        ListSetting listSetting = this;
        JsonObject jsonObject = new JsonObject();
        long unused0 = 0x2D117CB2A80F273CL ^ l;
        ListSetting.f("X", (Object)jsonObject, (Object)ListSetting.f("\u00c5", "toggled", (long)1107199308523530672L, (long)l), (Object)ListSetting.f("\u00c5", (boolean)ListSetting.f("X", (Object)ListSetting.f("\u00cc", (Object)((ListSetting$ListHolder)((Object)ListSetting.f("X", (Object)listSetting, (long)1107035677135032192L, (long)l))), (long)1106748929257967013L, (long)l), (long)1107129887756721327L, (long)l), (long)1100835155051350426L, (long)l), (long)1102697153080836568L, (long)l);
        JsonArray jsonArray = new JsonArray();
        Object object = this = ListSetting.f("X", (Object)ListSetting.f("X", (Object)listSetting, (long)1106650901161993819L, (long)l), (long)1099143682500083028L, (long)l);
        while (ListSetting.f("X", (Object)object, (long)1099243450237222951L, (long)l) != false) {
            CallSite callSite = ListSetting.f("X", (Object)this, (long)1098944347346519854L, (long)l);
            callSite = ListSetting.f("X", (Object)listSetting, (Object)callSite, (long)1100514147222295554L, (long)l);
            try {
                if (callSite == null) {
                    object = this;
                    continue;
                }
            }
            catch (class_151 class_1512) {
                throw (Throwable)ListSetting.f("\u00c5", (Object)class_1512, (long)1105649495812582105L, (long)l);
            }
            ListSetting.f("X", (Object)jsonArray, (Object)callSite, (long)1106890955157777950L, (long)l);
            object = this;
        }
        JsonObject jsonObject2 = jsonObject;
        long unused1 = 0x5B5DBB241F7C5CA9L ^ l;
        ListSetting.f("X", (Object)jsonObject2, (Object)ListSetting.f("\u00c5", "#&<;", (long)1105719314933878870L, (long)l), (Object)jsonArray, (long)1106507587262645056L, (long)l);
        return jsonObject2;
    }

    public String[] getElementAttributes(T object) {
        long l = c ^ 0x3C8D92390321L;
        ListSetting listSetting = listSetting2;
        ListSetting<T> listSetting2 = object;
        object = listSetting;
        try {
            if (listSetting2 == null) {
                String[] stringArray = new String[4 ^ 5];
                long unused0 = 0x38F2582FD65A5D4CL ^ l;
                stringArray[5 >> 3] = "Name";
                return stringArray;
            }
        }
        catch (class_151 class_1512) {
            throw ListSetting.a(class_1512);
        }
        String[] stringArray = new String[1];
        stringArray[2 & 5] = ((ListSetting)object).getElementDisplayName((ListSetting)listSetting2);
        return stringArray;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean remove(T object) {
        boolean bl;
        block8: {
            boolean bl2;
            block9: {
                Consumer<ListSetting$ListHolder> consumer;
                ListSetting listSetting;
                block10: {
                    long l = c ^ 0x4DC082CBF642L;
                    boolean bl3 = BooleanSetting.field331();
                    Object var0_1 = listSetting;

                    listSetting = this;
                    bl = bl2 = listSetting.getList().remove(var0_1);
                    try {
                        try {
                            try {
                                try {
                                    if (bl3) break block8;
                                    if (!bl) break block9;
                                }
                                catch (class_151 class_1512) {
                                    throw ListSetting.a(class_1512);
                                }
                                consumer = listSetting.consumer;
                                if (bl3) break block10;
                            }
                            catch (class_151 class_1513) {
                                throw ListSetting.a(class_1513);
                            }
                            if (consumer == null) break block9;
                        }
                        catch (class_151 class_1514) {
                            throw ListSetting.a(class_1514);
                        }
                        consumer = listSetting.consumer;
                    }
                    catch (class_151 class_1515) {
                        throw ListSetting.a(class_1515);
                    }
                }
                consumer.accept((ListSetting$ListHolder)listSetting.getValue());
            }
            bl = bl2;
        }
        return bl;
    }

    @Override
    public ListSetting<T> onChange(Consumer<ListSetting$ListHolder<T>> object) {
        ListSetting listSetting = object2;
        Object object2 = object;
        object = listSetting;
        return (ListSetting)super.onChange(object2);
    }

    public ListSetting(String string, String string2, boolean bl, T ... TArray) {
        super(string, string2, bl, (Collection<T>)new ArrayList<T>(List.of(TArray3)));
        T[] TArray2 = TArray3;
        T[] TArray3 = TArray;
        TArray = TArray2;
    }

    public AbstractCommand createListCommand(AbstractCommand iHideable) {
        long l = c ^ 0x647A53FE53EBL;
        ListSetting listSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = listSetting;
        long unused0 = 0x609E47C0B27A4A27L ^ l;
        long unused1 = 0x1D39E094FF785453L ^ l;
        return new ListSetting$5((ListSetting)iHideable, (AbstractCommand)iFeature, "list", "Lists the elements of the list");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void clear() {
        block5: {
            Consumer<ListSetting$ListHolder> consumer;
            block4: {
                long l = c ^ 0x5C8286B405EDL;
                boolean bl = BooleanSetting.field331();
                try {
                    try {
                        ListSetting listSetting = this;
                        listSetting.getList().clear();
                        consumer = listSetting.consumer;
                        if (bl) break block4;
                        if (consumer == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ListSetting.a(class_1512);
                    }
                    consumer = this.consumer;
                }
                catch (class_151 class_1513) {
                    throw ListSetting.a(class_1513);
                }
            }
            consumer.accept((ListSetting$ListHolder)this.getValue());
        }
    }

    public String getDisplayString() {
        ListSetting listSetting;
        block5: {
            block6: {
                long l = c ^ 0x6459F8C87912L;
                boolean bl = BooleanSetting.field331();
                try {
                    try {
                        listSetting = this;
                        if (bl) break block5;
                        if (listSetting.attachedFeature != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ListSetting.a(class_1512);
                    }
                    return this.attachedFeature.getDisplayName() + " " + this.getDisplayName();
                }
                catch (class_151 class_1513) {
                    throw ListSetting.a(class_1513);
                }
            }
            listSetting = this;
        }
        return listSetting.getDisplayName();
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public boolean deserializeValue(JsonElement var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Override
    public ListSetting<T> setHidden(boolean bl) {
        boolean bl2 = bl;
        ListSetting listSetting = this;
        return (ListSetting)super.setHidden(bl2);
    }

    @Override
    public ListSetting<T> onChange(Runnable object) {
        ListSetting listSetting = object2;
        Object object2 = object;
        object = listSetting;
        return (ListSetting)super.onChange((Runnable)object2);
    }

    public AbstractCommand createAddCommand(AbstractCommand iHideable) {
        long l = c ^ 0x6DA85AC48007L;
        ListSetting listSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = listSetting;
        long unused0 = 0x57F97D94BB01F22EL ^ l;
        long unused1 = 0x57CAF5B412E9E70EL ^ l;
        return new ListSetting$3((ListSetting)iHideable, (AbstractCommand)iFeature, ".++", "Adds to the list");
    }

    @Override
    public String getDisplayValue() {
        long l = c ^ 0x3249B00A6809L;
        return ((ListSetting$ListHolder)this.getValue()).field595.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void reset(boolean bl) {
        Iterator<Setting<?>> iterator;
        ListSetting listSetting;
        block7: {
            long l = c ^ 0x3926CFD41C23L;
            boolean bl2 = bl;
            ListSetting listSetting2 = this;
            boolean bl3 = BooleanSetting.i();
            ListSetting listSetting3 = listSetting2;
            listSetting3.setToggled(((ListSetting$ListHolder)listSetting3.getDefaultValue()).field595.get());
            boolean bl4 = bl3;
            try {
                try {
                    ListSetting listSetting4 = listSetting2;
                    listSetting = listSetting4;
                    listSetting4.getList().clear();
                    if (!bl4) break block7;
                    listSetting.getList().addAll(((ListSetting$ListHolder)listSetting2.getDefaultValue()).list());
                    if (!bl2) return;
                }
                catch (class_151 class_1512) {
                    throw ListSetting.a(class_1512);
                }
                listSetting = listSetting2;
            }
            catch (class_151 class_1513) {
                throw ListSetting.a(class_1513);
            }
        }
        Iterator<Setting<?>> iterator2 = iterator = listSetting.subSettings.iterator();
        try {
            while (iterator2.hasNext()) {
                iterator.next().reset((4 ^ 5) != 0);
                iterator2 = iterator;
            }
            return;
        }
        catch (class_151 class_1514) {
            throw ListSetting.a(class_1514);
        }
    }

    public Collection<T> getPossibleElements() {
        return null;
    }

    public abstract String getElementDisplayName(T var1);

    public ListSetting(String string, String string2, Collection<T> iterable) {
        super(string, string2, 5 >> 3, (Collection<T>)iterable2);
        ListSetting listSetting = iterable2;
        Iterable<T> iterable2 = iterable;
        iterable = listSetting;
    }

    public void setToggled(boolean bl) {
        long l = c ^ 0x7B28CFC7570AL;
        boolean bl2 = bl;
        ListSetting listSetting = this;
        ((ListSetting$ListHolder)listSetting.getValue()).field595.set(bl2);
    }

    public boolean isToggleable() {
        long l = c ^ 0x278D516CC09DL;
        return this.string42;
    }

    public abstract T parseElement(String var1);

    @Override
    public Iterator<T> iterator() {
        long l = c ^ 0x5E13C4B58BC4L;
        return this.getList().iterator();
    }

    public boolean isToggled() {
        boolean bl;
        block11: {
            block12: {
                boolean bl2;
                block9: {
                    long l = c ^ 0x4A16CC7DF0C0L;
                    boolean bl3 = BooleanSetting.i();
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        bl2 = this.string42;
                                        if (!bl3) break block9;
                                        if (bl2) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw ListSetting.a(class_1512);
                                    }
                                    bl = ((ListSetting$ListHolder)this.getValue()).field595.get();
                                    if (!bl3) break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw ListSetting.a(class_1513);
                                }
                                if (!bl) break block12;
                            }
                            catch (class_151 class_1514) {
                                throw ListSetting.a(class_1514);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1515) {
                        throw ListSetting.a(class_1515);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public ListSetting<T> setVisibility(BooleanSupplier object) {
        ListSetting listSetting = object2;
        Object object2 = object;
        object = listSetting;
        return (ListSetting)super.setVisibility((BooleanSupplier)object2);
    }

    public abstract T deserializeElement(JsonElement var1);

    public static void invoke4(String[] stringArray) {
        invoke136 = stringArray;
    }

    public static String[] decode4() {
        return invoke136;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String b(byte[] byArray) {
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7C63;
        if (i[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])j.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/core/setting/ListSetting", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = h[n2].getBytes("ISO-8859-1");
            ListSetting.i[n2] = ListSetting.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListSetting.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/setting/ListSetting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (u[n3] != null) {
            return n3;
        }
        Object object = t[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 29;
            case 1 -> 32;
            case 2 -> 11;
            case 3 -> 27;
            case 4 -> 21;
            case 5 -> 45;
            case 6 -> 0;
            case 7 -> 41;
            case 8 -> 37;
            case 9 -> 59;
            case 10 -> 6;
            case 11 -> 8;
            case 12 -> 19;
            case 13 -> 17;
            case 14 -> 20;
            case 15 -> 57;
            case 16 -> 46;
            case 17 -> 30;
            case 18 -> 35;
            case 19 -> 58;
            case 20 -> 3;
            case 21 -> 50;
            case 22 -> 36;
            case 23 -> 48;
            case 24 -> 26;
            case 25 -> 53;
            case 26 -> 7;
            case 27 -> 18;
            case 28 -> 15;
            case 29 -> 62;
            case 30 -> 9;
            case 31 -> 60;
            case 32 -> 39;
            case 33 -> 61;
            case 34 -> 16;
            case 35 -> 49;
            case 36 -> 24;
            case 37 -> 43;
            case 38 -> 52;
            case 39 -> 33;
            case 40 -> 40;
            case 41 -> 34;
            case 42 -> 23;
            case 43 -> 63;
            case 44 -> 44;
            case 45 -> 1;
            case 46 -> 51;
            case 47 -> 28;
            case 48 -> 12;
            case 49 -> 2;
            case 50 -> 31;
            case 51 -> 38;
            case 52 -> 55;
            case 53 -> 14;
            case 54 -> 5;
            case 55 -> 42;
            case 56 -> 10;
            case 57 -> 4;
            case 58 -> 13;
            case 59 -> 47;
            case 60 -> 25;
            case 61 -> 22;
            case 62 -> 56;
            default -> 54;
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
        ListSetting.u[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = t;
        t[0] = "\r~?{\u001bp\u0013v%4Vj\t|<hG`\tkg{Aj\nv*4tq\br ywj\bs,{[";
        objectArray[1] = "yo&\u0016l\\r`7Y\u0011Dag>\u0010";
        objectArray[2] = "FL\u0014\u000e2,ZV\u0016R(8JU]C/+L\u0010\u0000E4-@P\u0014\u000e\u0013<]J\u001aN'";
        objectArray[3] = "^YNO*CUV_\u0000KM^][Z";
        objectArray[4] = "M a\f=fQ:cP'rA9(A aG|uG;gK<a\f\u0003zQ&UG;gK<a\u0006\u0003zQ&NM#wG ";
        objectArray[5] = "WE-]goK_/\u0001}{[\\d\u0010zh]\u00199\u0016anQY-]YsKC\u0019\u0016anQY-";
        objectArray[6] = "\u0011&b4+zd\u0006i;:5\u0019\u001ez<3|q";
        objectArray[7] = Void.TYPE;
        ListSetting.u[7] = "java/lang/Void";
        objectArray[8] = Boolean.TYPE;
        ListSetting.u[8] = "java/lang/Boolean";
        objectArray[9] = "<67\u0007@v ,5[Zb0/~J]q6j3F_n2*4\u0007sa 0\"HQw\u0010+=DSm7";
        objectArray[10] = "-5\u0012\u001ap%1/\u0010Fj1!,[Wm\"'i\u0006Qv$+)\u0012\u001a@?-+\u0010Ul\u0003'3\u0001]l7";
        objectArray[11] = "f=4\fX\u0003f=#PT\f|v#NT\u0019{\u0007q\u0017\u0004";
        objectArray[12] = "z\u001eX$0\u001dv\u0016Yoy\u0015j\u001e[$\u001d\u0001v\u001ftx%\u0013`";
        objectArray[13] = "aTb\u0000a\"m\\cK(*qTa\u0000L>mUJBc gU{";
        objectArray[14] = "W>jf\u0019\u0017\\1{)u\u0014R3yfY";
        objectArray[15] = "\rQ\u0010N\u001fr\u0011K\u0012\u0012\u0005f\u0001HY\u0003\u0001n\u0007M\u0003N\fw\u000b\r\u0002\tCp\u000bM\u0013\u000f\u001a)5J\u0019\u0004\u0002p4J\u0012\u0017%f\fG\u001b\u0005\u001fE\u0003P\u0012";
        objectArray[16] = "KFI/'\u0013UNS`@\u0012DU^:f\u0014";
        objectArray[17] = "Z%\u001c&T=V-\u001dm\u001d5J%\u001f&y!V$>jY7Z>";
        objectArray[18] = "\u000f9m\u001f+K\u00111wPFQ\t4~\u001dqW\n6";
        objectArray[19] = "yGO\u00050se]MY*gu^\u0006H-ts\u001bKD/kw[L\u0005#tq@EN,r8f\\Y+hqvI[6sdP";
        objectArray[20] = "sQ\u0005\u0016\u0002/mY\u001fYJ/wS\u0007\u001eC47s\u001c\u0019_/tU\u0001";
        objectArray[21] = "K\u000f\u001f7\u0002ZU\u0007\u0005xm]S\u000f\u0010%";
        objectArray[22] = "5\"$|?t@\u0002/s.;!\f$x*aU";
        objectArray[23] = "a=k\br,\u007f5qG\u00100x(";
        objectArray[24] = "! ?\u0006KVT\u00004\tZ\u0019)\u0018'\u000eSPA";
        objectArray[25] = "9eT}\u0018D5mU6QL)eW}5X5di!\u0016F3~P%\u001a";
        objectArray[26] = "{x\u0019\u0002vggb\u001b^lswaPOk`q$\u0017Bpwfl\u001fOaa:C0Miwp";
        objectArray[27] = "I8F&?5U\"Dz%!E!\u000fk\"2CdGm,4S8D&\u0004\u0006C+U}?%";
        objectArray[28] = "8}6@x\u007fM]=Oi00E.H`yX";
        objectArray[29] = "W|\u0018A8\u000fIt\u0002\u000eW\bO|\u0017l\u007f\tI";
        objectArray[30] = Integer.TYPE;
        ListSetting.u[30] = "java/lang/Integer";
        objectArray[31] = "5\u0003/\u0001\f@+\u000b5ND@1\u0001-\tM[q 6\u000fNP>\f\n\u0015RE3\u000b<\u0012";
        objectArray[32] = "\"#\u000eEZ\\),\u001f\n&E&,\u0019F\u0018U";
        objectArray[33] = "\bV6B!c]\u0001o\u001bQ{IXk\u0007Q9[\u00003\u000b2l\fYj{3~XZa\u0014>rC\f\n";
        objectArray[34] = "\u0017\u001c\u001d0_\u0011\u001b\u0018DJFB\n}\u001d/\u0001V\u0015\u0014\\4YMv@\u0019)\u0000\u0017\u0019\u000fG-Y/";
        objectArray[35] = "\u0005(\u0016\u0011\t6\u0004:U\u001bkg[5\u0010]\u000eaFS\u0006K\u0005bG5\u000bP\u0006u";
        objectArray[36] = "s1# *ir#`*H?'$7l,/\u0014#:l%Spq;.*lvz's";
        objectArray[37] = "\u001enA (R\u0019m\u0018(SX\u0011='bhTB3\u0018dcH\u001fQ\u001a=oH\u001e8[&7S}";
        objectArray[38] = "\bV\u001a[Q\u0012\u0004J\u0001\n1B\u0013q\u0018\u0001UN\u0001]\u007f[T\u001f\u0011X\u0016\u001aOG\n;";
        objectArray[39] = "v'5Ju7c~vK\u001e8q,GL%4\"\"xJ.(\u007f@z\u0013\"(~);\bz3\u001d";
        objectArray[40] = "c\f\f\u00113!a\r\u000fHT+>:SB2#5qVHe<1A\u000f@:\"XJN\u0014n+5HO\u00177L";
        objectArray[41] = "yGz\u0004\u0000W'\u0019*T;X%JF^Y\u000f5\u001a+\u000fCJ2&{VX\fqI4\b\\UI";
        objectArray[42] = "r7\u0017sy_ybG~DL~w`~?[wb]Y-F~\u000b\u0015ux\u001ach@\"!C\u0013";
        objectArray[43] = "\u0017\b\"V!\u0012\u0016\u001aa\\CGC\u000f\u0001\u000e'UCse\\&\u0017LLcW:J.";
        objectArray[44] = "4\ty`8\u00175\u001b:jZB`\u000eH<4Dp\u0016x\u000f3Ip\u001f\u0004kaH2\u0010;mjTor";
        objectArray[45] = "\u001d\u0007sp\u001fq\u0011\u0003*\n\u0012\"\u0000fsoA6\u001f\u000f2t\u0019-|";
        objectArray[46] = "SdG\u001bI?Xa\u0000\u00105r:>UM\f.Yk\u0002\u0014U^\u0003m\u0003HE=V:Z\u00115";
        objectArray[47] = "}\n@JsW(]\u0019\u0013\u0003Y\"\f\u0007,bH$`E\u0019?\r4\u0003\u0010NfTD]\u0019OzW-\u001c\u0002\u0017a4";
        objectArray[48] = "\u000b'i\u0012/W\u001e~*\u0013DK\r%|P)1Z{~\u0011&\u000e\\pbLD\f\u0005|bM-M\u001e$y.";
        objectArray[49] = "-?\b!8a8fK Sn*43y7\u0007-?\b!8a8fK S:#d\u0003~:{8<\u0018\u001d";
        objectArray[50] = "VFQ,\u0015\u000b\u0003\u0011\bue\u0013\u0012F\u0016i\u001f\t\tCmq[\u000f\u0001M\u0001e^R\u0017,\t+\u0002\u0006\u000e@\u001d._\u0010o\u0015\u0007)\\\u0018\f@Pp\u0005h";
        objectArray[51] = "g<\u001a'x\u0019reY&\u0013\u0014k=\u0014rr\u0019w[R v@ndT+j\u001d\ff\r'j\u001ce'\u0016\u007fq\u007f";
        objectArray[52] = "\\'?\u001e\u001e\u0017Z j\u0015g\fZ4VH\rY\u000f(5\u001dZ\u0000VXg\u0013Y\u0019\n56\t\u001c\u001e6eo\u0012Z]Y*1\u0016\u0003e";
        objectArray[53] = "\u001f\u001fB~1bMR^eNy\fNAk2\u007f\n#Q2/v\u000e\\\u000bk\u007fdp";
        objectArray[54] = "U=u\u001fq<W<vF\u0016>\u0003<\u000eDm-n+-W*:\b>t\u0014+Q";
        objectArray[55] = "m\u0006kZ_7$\u00137\u0011d\u0569V\r6\u0016\u001e0h\u00012O";
        objectArray[56] = "Y;:!/a[:9xHebyud(0\u0001?ckp\f]6z{to\u001b u#H";
        objectArray[57] = "\u0006S\u0003\u001fm7\u001aY\fJ\u0013yj\u0007W\u0019*%\tR\u0000@sUST\u0001\u001cc6\u0006\u0003XE\u0013";
        objectArray[58] = "{$\u0015Q5\\&%UZD\u0289D)@\t=V-h[Q&5";
        objectArray[59] = "Bl9\u001bz\\C~z\u0011\u0018\u0182{*!\u0016a\u0005\u0012k:NzfF.'\u0017 \t\tp#N\u0018";
        objectArray[60] = "f<?\fk\u000ed=<U\f\u00180=L[w\b' xJm\u0004;A9\\0Z-\"l\u000bi\u0003]z}\t6\u00040x|\noc";
        objectArray[61] = "\u0016B~t\u000bg_W\"?0fLS>\u0005[e_\u0014)cN<\u001c\u0015B";
        objectArray[62] = "g\u0005\u0012|=ce\u0004\u0011%Ze&\u0015D:7T1\u001dJ87E;\u001dH/<b\\FV7!s0\u001cL7\"\u000eb\u0003\\='b8\u0019\\>Z";
        objectArray[63] = "\u0016d#Cw\n\u0017v`I\u0015\u0531/\";NlSFc \u0016w0";
        objectArray[64] = "~Lw!}\"\u007f^4+\u001fb*Lgl\u001f%\"\u000bssvd9Sh\u0010\"!$\n2\u007fm\u007f S\n";
        objectArray[65] = "\u0012]U#uK\u0010\\Vz\u0012^@Z\u0011tLOM]\u0007\u0019+L\u0015\u0019\u001az~\u001bL@j$w\u001aPC\u0003elBK Qs.W\u0012E\u0018fr\u001c)";
        objectArray[66] = "\u001a\rIM\u0016\u0003\u001b\u001f\nGt\u03e2#KQ@\rZJ\nJ\u0018\u00169";
        objectArray[67] = "RK|\u0006\u001aXT\u0011n\u001b\u007f@RDl\u000b8P;\u001dtZ\u0006]R\\o\u0002\u001d>RK|\u0006\u001aXT\u0011n\u001b\u007f";
        objectArray[68] = "o\f\u0018\u0013\u0013-m\r\u001bJt/9\rjM\u0019%9\u0017[e\u0015;,\u0015NX2)1\u001c'\u0013O%k\u0013\u0018\u0015D96q\u001eCHy$\u0012K\u0014\u0011 T";
        objectArray[69] = "0i:\u0006\u0000B2h9_gCfohF\u0006FouwQ*KfqhZ\u001b/:v;@[Bkl~Gg\u00150q:^X\u0013;mg<";
        objectArray[70] = "o`N.\u0011%ig\u001b%h8hcn:*,byn;\u0012>t\u001f\u001e+Tnu|K|\r7\u0005/F}\u0003lcq\u0018-SW";
        objectArray[71] = "=M\u0002esd?L\u0001<\u0014qoJF2YmkUP9h\t?Z\u0001fdjj\rX?\u00143=U\u0002=+56I__";
        objectArray[72] = "-&RNv\u0000x6S\u001b\nX;\u0012\u000b\u0004v1.:\u0004\u0016fX/lQ\u0007\n^|/\u0016\u0000p\f13\r\u007f";
        objectArray[73] = "-\tGA\u0005i/\bD\u0018b\u007f{\b$\u001c\rkr\u0019\u0014{_a*\r\u001b\u0012\u001ezr\u0016xF[g+L\u0017\t\u0005crt";
        objectArray[74] = "\f\u0016U&giYA\f\u007f\u0017nX\u001a\u0006cw\nQB\u000eqvfEGSg\u0017";
        objectArray[75] = "{x\u00046yu2mX}B\u04d2@y_5~{&l\u0006v\u007f";
        objectArray[76] = "By\u0006W2\u0003W EVY\u001fD{\u0013\u00154,Mzt\u0000>\u0017\u0015u\u0012\u0015gT\u0014\u001eI\u000ee\u001cJw\b\u0015=\u0007)";
        objectArray[77] = "X0\n\u001d\u0006w\rgSDvo\u001d3LX\rK\u0000&V$O~]cFG\u001a)\u0004:6\u0019\u0013(\u00189_X\bp\u0003Z";
        objectArray[78] = "@K;f]G\u0012\u0006'}\"VH\u000f3]L=D\u00100&I[QIs'\"R\u0013\u000e>eX\u0000^\u0012%\u001a";
        objectArray[79] = "\u001b\"j[xP\u0019#i\u0002\u001fFM%4\b{\\R2\u0018\u0005rXM9)a%\u0006E`7^#\rY=UP}\u0003\\c8\u0001gF[_";
        objectArray[80] = "s\u001f\u0001!Fpq\u001e\u0002x!f%\u001e`zZ|\"\u0003Zz]lH\u0006ZiFm.\u0007\u0000rC\u001ds\u001f\u0001!Fpq\u001e\u0002x!";
        objectArray[81] = "?{\bm,E=z\u000b4K\u00f5\u0004dI>-CkiE%{(9?TjsGvaP3K";
        objectArray[82] = "\u0017\r2Nd\u0000\u001b\tk4zY-\u0010uU`QvUe\b?N\u0015\u00002Qf>";
        objectArray[83] = "fv?1I~;w\u007f:8\u0362Y{jiAt0:q1Z\u0017d\u007flh\u0000x+!h18";
        objectArray[84] = "\u001bltL^PAvtO#FHxdL_Q_Lx]h[@rlQO<\u001bltL^PAvtO#\u0001\u001ct8\u000fLNBpa7";
        objectArray[85] = "P0V\u001bPeEi\u0015\u001a;h_:M];>\u00024\u0019\u001fTq\\0@'";
        objectArray[86] = "<\u0015-\u001c\u0000v>\u0014.Eg\u01a5\u0007Uw\u001a\u001exn\u0014lB\u0005";
        objectArray[87] = "7V-gkU6Dnm\t\u0006rQ9=i\u0002bc=?u\u0012t@P7wTgI03s\rg";
        objectArray[88] = "I2.?\n\u0013\u0013k~-t\nNr3QNWF=-nH\\Z`O";
        objectArray[89] = "BY\u0003:B*\u001c\u0007Sjy-\u000eUE8\u0005+\b8Ua\u0018\"\fG\u000f8H0r";
        objectArray[90] = "|(a\nb2~)bS\u0005$*)\u0005Pb\"#9\u0005]\u007f>.1?Bh_z0bIf6;+:R\u0005d:jdWhf;i=0";
        objectArray[91] = "\u001cQ\u0017\u001e-\u0002\t\bT\u001fF\u0005\u000b[\u001fK:\u0003\r6\u000f\u0012'\n\tIUKw\u0018w";
        objectArray[92] = "\"\r\n\u001d\u0016h \f\tDqb\u007f;UN\u0017jtpXL\u001fkb\u0016UW\u001c|\u0019KH\u0018KbtII\u001b\u0012\u0005";
        objectArray[93] = "xz%\u0019\r9\"#u\u000bs&{1\u0002\u001a\u0003:\u0012w!K\n%{6:\u0013\u0011F";
        objectArray[94] = "\u0016#Kqv6\u0014\"H(\u00110W3\u001d7|\u0010I3\u001d1Z<H;\u001d-}[\u0013%\u00050l7I?\u00053\u0011eV/\u000f6}?L/\fK";
        objectArray[95] = "\u0018\r\u000b\u001cO\u007f\u0015\u0016\b\u000b4p\u001e\r\b\nH\u0019O]\u0000MV&IV\u001c\u00104$L\u0005XJ[k\u0012\u0001\u0001r";
        objectArray[96] = "d]\u0001nM\nf\\\u00027*\u000e3L>n\u0011\u0002`B\u0001h\u001a\u001e= \u00031\u0016\u001e<IB*N\u0005_";
        objectArray[97] = "N\u0005fLTuI\u0006?D/wQWz]SqW:j\u0004NxSE0]\u001ej-";
        objectArray[98] = "\u001e\f\r\"xI\u001c\r\u000e{\u001fO_\u001c[drmI\u001dy\u007fzAL\u0017^\u0018!_T\nOt{ET\t2&dU^\f^|~U]q";
        objectArray[99] = "\u0007\u0003U_N_\u0006\u0011\u0016U,\nS\u0004d\u000fW\u001dZ\u0011Y(E\u0000Sx\u0011\u0004\u0010\\N\u001bDSI\u0005>";
        objectArray[100] = "fT<\u001afW<N<\u0019\u001bR4C\u0004\u0005zR#B6ayE1I&\u000etI*\u001fM\\\"Xe\u0017\"\u0013|\\</";
        objectArray[101] = "B[j\u001d\fxNGqLl&OJF[&.ERbI\nI\u001fS3Y\u000f ^HkBl";
        objectArray[102] = "G]\u0017M0QAZBFIL@^~\u001b#\u001f\u0014R\u001dNtFM\"O@w_\u0011O\u001eZ2X-";
        objectArray[103] = "\u001eH|Cc|CI<H\u0012t!E)\u001bkvH\u00042Cp\u0015";
        objectArray[104] = "=^\f-@\u001b?_\u000ft'\rk_svK\u001akE3*BJ\u007f@ZkY\u0012d#\bj\u0018LaN\nk\u001b\u0015\u0006";
        objectArray[105] = "t4'`\u0001%v5$9f#+$q fuv*%b\t:(.|Z";
        objectArray[106] = "'\u0010$iH#!\u0017qb11$\u0014M?[mt\u001f.j\f4-opc\r(.\u00061xU3M";
        objectArray[107] = "\u001b5?]\u001f%J/zZ#'G+HZi/M3lHEH\u00172=X@!V)eC#";
        objectArray[108] = "\u0000R9\u007fQ\u0004\u0001@zu3EDC\u001f#OBXO+53Q\u0005P81I\u0003HL#";
        objectArray[109] = "^\b\u000b3\u007fA\\\t\bj\u0018G\u001f\u0018]uuh\u0004\u000eHB\u007fI\u0000\u001cRe\u0018\u0012\u001e\u0004OttH\u0004\u0004L\t&W\u0014\u000eIe|M\u0014\r4";
        Object[] objectArray2 = objectArray;
        objectArray[110] = "\u000f\u0007zs\u0003\u0019\t\u0000/xz\u0002\t\u0014Kf\u001d\u0013\b\u0002omzR\u000fD*l\u0019\u0007X\u001ds\u001c\u0013\u0000\b\u0018vz\u0015Z\u001a\u0005\u0013!C\bX@|n\u001d\f\u0001x";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListSetting.a(l, l2);
            object = t[n];
            try {
                if (!(object instanceof String)) break block2;
                ListSetting.t[n] = clazz = Class.forName(u[n]);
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
        Field field = ListSetting.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListSetting.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ListSetting.a(l, l2);
        Object object = t[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = ListSetting.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListSetting.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListSetting.a(clazz3, string2, clazz2)) != null) {
                    ListSetting.t[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListSetting.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListSetting.t[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListSetting.b(213323652958267L, 0L);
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
        Method method = ListSetting.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListSetting.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ListSetting.a(l, l2);
        Object object = t[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = u[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListSetting.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListSetting.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListSetting.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListSetting.t[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListSetting.b(213323652958267L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListSetting.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListSetting.t[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListSetting.b(213323652958267L, 0L);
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
            if (c == '\u00cc' || c == 'G' || c == 'a' || c == '\u00d2') {
                field = ListSetting.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'G' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListSetting.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'X' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListSetting.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/setting/ListSetting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListSetting.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListSetting.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
    static <T> T f(Object... args) { return null; }
}

