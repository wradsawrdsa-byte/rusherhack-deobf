/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.IHudElement;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.impl.TextHudElementImpl;
import org.rusherhack.client.impl.TextHudElementImpl2;
import org.rusherhack.client.impl.ShortListHudElementImpl;
import org.rusherhack.client.impl.TextHudElementImpl3;
import org.rusherhack.client.impl.ListHudElementImpl;
import org.rusherhack.client.impl.TextHudElementImpl4;
import org.rusherhack.client.impl.TextHudElementImpl5;
import org.rusherhack.client.impl.TextHudElementImpl6;
import org.rusherhack.client.impl.ShortListHudElementImpl2;
import org.rusherhack.client.impl.ResizeableHudElementImpl2;
import org.rusherhack.client.impl.TextHudElementImpl7;
import org.rusherhack.client.impl.ShortListHudElementImpl3;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.TextHudElementImpl8;
import org.rusherhack.client.impl.ResizeableHudElementImpl3;
import org.rusherhack.client.impl.TextHudElementImpl9;
import org.rusherhack.client.impl.TextHudElementImpl10;
import org.rusherhack.client.impl.ListHudElementImpl2;
import org.rusherhack.client.impl.TextHudElementImpl11;
import org.rusherhack.client.impl.TextHudElementImpl12;
import org.rusherhack.client.impl.ListHudElementImpl3;
import org.rusherhack.client.impl.TextHudElementImpl13;
import org.rusherhack.client.impl.ResizeableHudElementImpl4;
import org.rusherhack.client.impl.TextHudElementImpl14;
import org.rusherhack.client.impl.ListHudElementImpl4;
import org.rusherhack.client.impl.ResizeableHudElementImpl5;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.TextHudElementImpl15;
import org.rusherhack.client.impl.ResizeableHudElementImpl6;
import org.rusherhack.client.impl.TextHudElementImpl16;
import org.rusherhack.client.impl.ListHudElementImpl5;
import org.rusherhack.client.impl.ShortListHudElementImpl5;
import org.rusherhack.client.impl.ShortListHudElementImpl6;
import org.rusherhack.client.impl.ShortListHudElementImpl7;
import org.rusherhack.client.impl.HUD;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class HudManagerImpl
implements IHudManager,
JsonSerializable {
    private final JsonConfiguration field286;
    private final CopyOnWriteArrayList<HudElement> field66;
    private static boolean invoke98;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    @Override
    public double getScale() {
        long l = a ^ 0x7E808E04983CL;
        return (Double)HUD.field146.getValue();
    }

    @Override
    public Color getSecondaryColor() {
        long l = a ^ 0x5F6EC14D9953L;
        try {
            if (((Boolean)HUD.field294.getValue()).booleanValue()) {
                return RusherhackImpl49.field381.invoke130().getHudTheme().getPrimaryColor();
            }
        }
        catch (class_151 class_1512) {
            throw HudManagerImpl.a(class_1512);
        }
        return HUD.field173.getValue();
    }

    @Override
    public boolean isGlobalColorSynced() {
        long l = a ^ 0x15C095486E46L;
        return (Boolean)HUD.field70.getValue();
    }

    public CopyOnWriteArrayList<HudElement> K() {
        long l = a ^ 0x4C647A44370BL;
        return this.field66;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean field178(JsonElement object) {
        long l = a ^ 0x5E07E23191A6L;
        boolean bl = HudManagerImpl.field296();
        HudManagerImpl c_D0D219 = object2;
        Object object2 = object;
        object = c_D0D219;
        Object object3 = object2 = object2.getAsJsonArray().iterator();
        while (object3.hasNext()) {
            JsonElement jsonElement;
            JsonElement jsonElement2;
            block7: {
                block8: {
                    jsonElement2 = (JsonElement)object2.next();
                    try {
                        try {
                            boolean bl2;
                            try {
                                if (bl) break block7;
                                bl2 = jsonElement2.isJsonObject();
                                if (bl) return bl2;
                            }
                            catch (class_151 class_1512) {
                                throw HudManagerImpl.a(class_1512);
                            }
                            if (bl2) break block8;
                        }
                        catch (class_151 class_1513) {
                            throw HudManagerImpl.a(class_1513);
                        }
                        object3 = object2;
                        continue;
                    }
                    catch (class_151 class_1514) {
                        throw HudManagerImpl.a(class_1514);
                    }
                }
                jsonElement2 = jsonElement;
            }
            jsonElement = jsonElement2.getAsJsonObject();
            long unused0 = 0x3E1EDDB44D54BC4FL ^ l;
            String string = "name".getAsString();
            ((HudManagerImpl)object).getFeature(string).ifPresent(arg_0 -> ((HudManagerImpl)object).lambda$deserialize$0((JsonObject)jsonElement, arg_0));
            object3 = object2;
        }
        return true;
    }

    public <T extends IFeature> T string88(Class<T> clazz) {
        block2: {
            IHudElement iHudElement;
            long l = a ^ 0x2BC754840E0EL;
            HudManagerImpl c_D0D219 = iterator;
            Iterator<HudElement> iterator = c_D0D219.field66.iterator();
            boolean bl = HudManagerImpl.field296();
            block0: while (true) {
                if (!iterator.hasNext()) break block2;
                iHudElement = (IHudElement)iterator.next();
                do {
                    IHudElement iHudElement2;
                    if (iHudElement.getClass() != clazz) continue block0;
                    iHudElement = iHudElement2;
                } while (bl);
                break;
            }
            return (T)iHudElement;
        }
        return null;
    }

    public HudManagerImpl() {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x583620728202L;
                    boolean bl2 = HudManagerImpl.field296();
                    long unused0 = 0x1BCC7D481184E34CL ^ l;
                    this.field286 = JsonConfiguration.createConfiguration(RusherhackImpl25.field83("o c"));
                    this.field66 = new CopyOnWriteArrayList();
                    this.field390();
                    boolean bl3 = bl2;
                    try {
                        try {
                            RusherhackImpl49.field381.invoke69().registerConfig(this.field286, (ISerializable<?>)((Object)((Configuration)((Object)this))));
                            if (!bl3) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw HudManagerImpl.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw HudManagerImpl.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @Override
    public void moveToTop(HudElement jsonSerializable) {
        long l = a ^ 0x4B5B1765F576L;
        HudManagerImpl c_D0D219 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = c_D0D219;
        ((HudManagerImpl)jsonSerializable).field66.remove(jsonSerializable2);
        ((HudManagerImpl)jsonSerializable).field66.add((HudElement)jsonSerializable2);
    }

    @Override
    public Color getModuleToggleColor(boolean bl) {
        long l = a ^ 0x6BBFB9BCF0DAL;
        boolean bl2 = bl;
        HudManagerImpl c_D0D219 = this;
        try {
            if (bl2) {
                return HUD.invoke9.getValue();
            }
        }
        catch (class_151 class_1512) {
            throw HudManagerImpl.a(class_1512);
        }
        return HUD.field161.getValue();
    }

    private void field390() {
        long l = a ^ 0x4C12EA87D7B9L;
        HudManagerImpl c_D0D219 = this;
        this.field618(new TextHudElementImpl11());
        c_D0D219.field618(new TextHudElementImpl7());
        HudManagerImpl c_D0D2192 = this;
        this.field618(new TextHudElementImpl9());
        HudManagerImpl c_D0D2193 = this;
        c_D0D219.field618(new ListHudElementImpl3());
        HudManagerImpl c_D0D2194 = this;
        c_D0D219.field618(new ListHudElementImpl4());
        HudManagerImpl c_D0D2195 = this;
        c_D0D219.field618(new ListHudElementImpl5());
        HudManagerImpl c_D0D2196 = this;
        c_D0D219.field618(new ResizeableHudElementImpl4());
        HudManagerImpl c_D0D2197 = this;
        c_D0D219.field618(new TextHudElementImpl());
        HudManagerImpl c_D0D2198 = this;
        c_D0D219.field618(new ResizeableHudElementImpl5());
        HudManagerImpl c_D0D2199 = this;
        c_D0D219.field618(new TextHudElementImpl8());
        HudManagerImpl c_D0D21910 = this;
        c_D0D219.field618(new ShortListHudElementImpl3());
        HudManagerImpl c_D0D21911 = this;
        c_D0D219.field618(new ShortListHudElementImpl6());
        HudManagerImpl c_D0D21912 = this;
        c_D0D219.field618(new ShortListHudElementImpl2());
        HudManagerImpl c_D0D21913 = this;
        c_D0D219.field618(new ResizeableHudElementImpl2());
        HudManagerImpl c_D0D21914 = this;
        c_D0D219.field618(new ResizeableHudElementImpl6());
        HudManagerImpl c_D0D21915 = this;
        c_D0D219.field618(new TextHudElementImpl16());
        HudManagerImpl c_D0D21916 = this;
        c_D0D219.field618(new ResizeableHudElementImpl3());
        HudManagerImpl c_D0D21917 = this;
        c_D0D219.field618(new ShortListHudElementImpl5());
        HudManagerImpl c_D0D21918 = this;
        c_D0D219.field618(new ListHudElementImpl2());
        HudManagerImpl c_D0D21919 = this;
        c_D0D219.field618(new TextHudElementImpl2());
        HudManagerImpl c_D0D21920 = this;
        c_D0D219.field618(new TextHudElementImpl12());
        HudManagerImpl c_D0D21921 = this;
        c_D0D219.field618(new ShortListHudElementImpl());
        HudManagerImpl c_D0D21922 = this;
        c_D0D219.field618(new ListHudElementImpl());
        HudManagerImpl c_D0D21923 = this;
        c_D0D219.field618(new TextHudElementImpl3());
        HudManagerImpl c_D0D21924 = this;
        c_D0D219.field618(new TextHudElementImpl6());
        HudManagerImpl c_D0D21925 = this;
        c_D0D219.field618(new TextHudElementImpl15());
        HudManagerImpl c_D0D21926 = this;
        c_D0D219.field618(new TextHudElementImpl4());
        HudManagerImpl c_D0D21927 = this;
        c_D0D219.field618(new ShortListHudElementImpl7());
        HudManagerImpl c_D0D21928 = this;
        c_D0D219.field618(new TextHudElementImpl5());
        HudManagerImpl c_D0D21929 = this;
        c_D0D219.field618(new TextHudElementImpl10());
        HudManagerImpl c_D0D21930 = this;
        c_D0D219.field618(new TextHudElementImpl13());
        HudManagerImpl c_D0D21931 = this;
        c_D0D219.field618(new TextHudElementImpl14());
    }

    @Override
    public boolean isThemeColorSynced() {
        long l = a ^ 0x3830C7E64527L;
        return (Boolean)HUD.field294.getValue();
    }

    /*
     * Enabled aggressive block sorting
     */
    public JsonElement method34() {
        long l = a ^ 0x1FFCB597946L;
        HudManagerImpl c_D0D219 = iterator;
        JsonArray jsonArray = new JsonArray();
        Iterator<HudElement> iterator = c_D0D219.field66.iterator();
        boolean bl = HudManagerImpl.field296();
        block0: while (true) {
            boolean bl2 = iterator.hasNext();
            while (bl2) {
                IHudElement iHudElement = (IHudElement)iterator.next();
                bl2 = iHudElement.shouldSerialize((3 ^ 3) != 0);
                if (bl) continue;
                if (!bl2) continue block0;
                jsonArray.add((JsonElement)iHudElement.serialize());
                if (bl) break block0;
                continue block0;
            }
            break;
        }
        return jsonArray;
    }

    public Configuration invoke46() {
        long l = a ^ 0x1B0D50763FD4L;
        return this.field286;
    }

    @Override
    public Optional<HudElement> getFeature(String string) {
        long l = a ^ 0x6DB343E2BC97L;
        HudManagerImpl c_D0D219 = this;
        Iterator<HudElement> iterator = c_D0D219.field66.iterator();
        boolean bl = HudManagerImpl.invoke136();
        block6: while (true) {
            boolean bl2 = iterator.hasNext();
            block7: while (bl2) {
                HudElement hudElement = iterator.next();
                String[] stringArray = hudElement.getAliases();
                int n = stringArray.length;
                int n2 = 3 ^ 3;
                block8: while (true) {
                    int n3;
                    int n4 = n3 = n2;
                    while (true) {
                        block11: {
                            try {
                                if (n4 >= n) continue block6;
                                n2 = stringArray[n3].equalsIgnoreCase(string) ? 1 : 0;
                                if (!bl) continue block8;
                            }
                            catch (class_151 class_1512) {
                                throw HudManagerImpl.a(class_1512);
                            }
                            if (!bl) continue block7;
                            try {
                                try {
                                    if (!bl) continue;
                                    if (n2 != 0) {
                                    }
                                    break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw HudManagerImpl.a(class_1513);
                                }
                                return Optional.of(hudElement);
                            }
                            catch (class_151 class_1514) {
                                throw HudManagerImpl.a(class_1514);
                            }
                        }
                        n4 = ++n3;
                    }
                    break;
                }
            }
            break;
        }
        return Optional.empty();
    }

    @Override
    public Color getBackgroundColor() {
        long l = a ^ 0x77C7C36614F3L;
        return HUD.field72.getValue();
    }

    private /* synthetic */ void lambda$deserialize$0(JsonObject jsonObject, HudElement jsonSerializable) {
        long l = a ^ 0x2B9EE1D4EED7L;
        HudManagerImpl c_D0D219 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = c_D0D219;
        ((HudElement)jsonSerializable2).deserialize((JsonElement)jsonObject);
        ((HudManagerImpl)jsonSerializable).moveToTop((HudElement)jsonSerializable2);
    }

    public void field618(HudElement jsonSerializable) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x4D5EB26B8E32L;
                    HudManagerImpl c_D0D219 = jsonSerializable2;
                    JsonSerializable jsonSerializable2 = jsonSerializable;
                    jsonSerializable = c_D0D219;
                    boolean bl2 = HudManagerImpl.field296();
                    ((HudManagerImpl)jsonSerializable).field66.add((HudElement)jsonSerializable2);
                    RusherhackImpl49.invoke132.subscribe(jsonSerializable2);
                    RusherhackImpl49.field381.invoke16().register((IReferenceable)((Object)jsonSerializable2));
                    boolean bl3 = bl2;
                    try {
                        try {
                            if (Setting.string87()) break block4;
                            if (!bl3) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw HudManagerImpl.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw HudManagerImpl.a(class_1513);
                    }
                }
                bl = true;
            }
            HudManagerImpl.string148(bl);
        }
    }

    @Override
    public Color getPrimaryColor() {
        long l = a ^ 0x4CF119C364A9L;
        try {
            if (((Boolean)HUD.field294.getValue()).booleanValue()) {
                return RusherhackImpl49.field381.invoke130().getHudTheme().getPrimaryColor();
            }
        }
        catch (class_151 class_1512) {
            throw HudManagerImpl.a(class_1512);
        }
        return HUD.field460.getValue();
    }

    public static void string148(boolean bl) {
        invoke98 = bl;
    }

    public static boolean field296() {
        return invoke98;
    }

    public static boolean invoke136() {
        boolean bl = HudManagerImpl.field296();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw HudManagerImpl.a(class_1512);
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(5315668481765361931L, -7547740109376779776L, MethodHandles.lookup().lookupClass()).a(118817272021647L);
        long l = a ^ 0x69BB20882761L;
        e = new Object[98];
        f = new String[98];
        HudManagerImpl.a();
        d = new HashMap(13);
        HudManagerImpl.string148(false);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00aeu\u0016P,\u00fb^o\u0004\u00cb\u00df\u0000\u00e8\u00a5\u00c23\u0010\u0019k\u0013\u00ffU\u00e0M=\u00fe\u00da\u0017\u007fp,h\u0006";
        int n2 = "\u00aeu\u0016P,\u00fb^o\u0004\u00cb\u00df\u0000\u00e8\u00a5\u00c23\u0010\u0019k\u0013\u00ffU\u00e0M=\u00fe\u00da\u0017\u007fp,h\u0006".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = HudManagerImpl.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[2];
                break;
            }
            n3 = string.charAt(n4);
        }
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5D2F;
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
                throw new RuntimeException("org/rusherhack/client/impl/HudManagerImpl", exception);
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
            HudManagerImpl.c[n2] = HudManagerImpl.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = HudManagerImpl.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/HudManagerImpl" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 46;
            case 1 -> 38;
            case 2 -> 39;
            case 3 -> 61;
            case 4 -> 14;
            case 5 -> 52;
            case 6 -> 17;
            case 7 -> 22;
            case 8 -> 43;
            case 9 -> 8;
            case 10 -> 36;
            case 11 -> 42;
            case 12 -> 20;
            case 13 -> 0;
            case 14 -> 48;
            case 15 -> 30;
            case 16 -> 55;
            case 17 -> 31;
            case 18 -> 41;
            case 19 -> 24;
            case 20 -> 2;
            case 21 -> 27;
            case 22 -> 26;
            case 23 -> 18;
            case 24 -> 25;
            case 25 -> 34;
            case 26 -> 29;
            case 27 -> 16;
            case 28 -> 37;
            case 29 -> 50;
            case 30 -> 12;
            case 31 -> 60;
            case 32 -> 28;
            case 33 -> 63;
            case 34 -> 40;
            case 35 -> 10;
            case 36 -> 56;
            case 37 -> 58;
            case 38 -> 3;
            case 39 -> 47;
            case 40 -> 54;
            case 41 -> 35;
            case 42 -> 21;
            case 43 -> 33;
            case 44 -> 53;
            case 45 -> 1;
            case 46 -> 44;
            case 47 -> 5;
            case 48 -> 51;
            case 49 -> 13;
            case 50 -> 32;
            case 51 -> 57;
            case 52 -> 45;
            case 53 -> 9;
            case 54 -> 49;
            case 55 -> 7;
            case 56 -> 62;
            case 57 -> 4;
            case 58 -> 59;
            case 59 -> 15;
            case 60 -> 6;
            case 61 -> 19;
            case 62 -> 11;
            default -> 23;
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
        HudManagerImpl.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "|0n\f\u001b\u001b`*lP\u0001\u000fp)'A\u0005\u0007v,}\f\u0000\u0003c.'\u0505";
        objectArray[1] = "k\u0006a\u0004E\u000ew\u001ccX_\u001ag\u001f(I[\u0012a\u001ar\u0004V\u000bmZ`OV\u000fq\u0006c\u0004_\u000e`ZN_S>h\u0011kOY\u000f";
        objectArray[2] = Void.TYPE;
        HudManagerImpl.f[2] = "java/lang/Void";
        objectArray[3] = "\u0000_\u0002\u0016\\\u0011\fW\u0003]\u0015\u0019\u0010_\u0001\u0016q\r\f^*T^\u0013\u0006^\u001b";
        objectArray[4] = Boolean.TYPE;
        HudManagerImpl.f[4] = "java/lang/Boolean";
        objectArray[5] = "-'WAk\u00013/M\u000e&\u001b)%TR7\u0011)2\u000fc*\u0004>\tOw7\u001d3#`R7\u0015>\nHS1";
        objectArray[6] = "H8bp\u0018\u001bV0x?\u007f\u001aG+ueY\u001c";
        objectArray[7] = "\u000eyu QP\u0002qtk\u0018X\u001eyv |L\u0002xY|D^\u0014";
        objectArray[8] = "\u0016\t(BOf\u001d\u00069\r.h\u0016\r=W";
        objectArray[9] = "\u001e\u0004n(\u0007V\u0002\u001elt\u001dB\u0012\u001d'e\u001aQ\u0014Xzc\u0007J\u0010\u001a`|\u0010\r8%lt\u001cB\u001d\u001fsg\u0017O\u0014";
        objectArray[10] = "\u0010%\"\u00197\u0004\f? E-\u0010\u001c<kT*\u0003\u001ay6R1\u0005\u00169\"\u0019\u0016\u0014\u000b#,Y\"";
        objectArray[11] = "a=Xq|ga=O-ph{vO3p}|\u0007\u001dj ";
        objectArray[12] = "Gy^5~2[c\\id&K`\u0017x`.MeM5m7A%Ztb!Al\u0017Q\u007f(FHVuj.O~Kzx.Ge";
        objectArray[13] = "'\u001cJ\\Ix;\u0006H\u0000Sl+\u0005\u0003\u0011Wd-\u0000Y\\\u0464";
        objectArray[14] = "NvSbfnRlQ>|zBo\u001a/xrDj@b}vQh\u001a\u00b7";
        objectArray[15] = "JH=l6,VR?0,8FQt!(0@T.l-4UVt\u013e";
        objectArray[16] = "N/\u000eBX\u0000E \u001f\r%\u0018V'\u0016D";
        objectArray[17] = "(Z: IC4@8|SW$CsmW_\"F) ZF.\u0006>aUP.OsMTX!A:{IW3A2`";
        objectArray[18] = "\u0003 oDc\u0002\u001f:m\u0018y\u0016\u000f9&\t~\u0005\t|}\u001ex\u001b\u001f|X\u000bx\u0005";
        objectArray[19] = "XXx\u007fEzTPy4\frHX{\u007fhfTYZ3HpXC";
        objectArray[20] = "A:\u0007\u0005_b_2\u001dJ>g_2\u001e\n\u0010{";
        objectArray[21] = "\\oNP>aBgT\u001fvaXmLX\u007fz\u0018MW_ca[kJ";
        objectArray[22] = "8kp\u0004\u000bS$qrX\u0011G4r9I\u0015O2wc\u0004\u0010K'u9\u04d5";
        objectArray[23] = "\u0010.6m\u0002\u001c\f441\u0018\b\u001c7\u007f \u001f\u001b\u001ar\"&\u0004\u001d\u001626m2\u0006\u001004\"\u001e:\u001a(%*\u001e\u000e";
        objectArray[24] = "C7O\u001c 3H8^SL0F:\\\u001c`";
        objectArray[25] = "i[[AA uAY\u001d[4eB\u0012\f_<cGHAR%o\u0007O\nG!oG[Ap:jFN<V!r@R\b";
        objectArray[26] = "\u0012})G3^\u000fhqerS\u0017n";
        objectArray[27] = "go\bAl6{u\n\u001dv\"kvA\fr*ms\u001bAw.xqA\u04cf";
        objectArray[28] = "tYlolShCn3vGx@%\"rO~E\u007fo\u007fVr\u0005~(0RsNf$0oOCn,{";
        objectArray[29] = "jwK\u000f*\tvmIS0\u001dfn\u0002B7\u000e`+IW=\u0012q+iW=\u0012qGYR";
        objectArray[30] = ",\u0010\u0001\u0005o\t0\n\u0003Yu\u001d \tHHq\u0015&\f\u0012\u0005t\u00113\u000eH\u0237";
        objectArray[31] = "/m?8<R3w=d&F#tvu!U%11x:B2y9u+TnV\ns(B2z6u+F\"s=";
        objectArray[32] = "K)iMX\u0017W3k\u0011B\u0003G0 \u0000E\u0010Aug\r^\u0007V=o\u0000O\u0011\n\u0012@\u0002G\u0007@";
        objectArray[33] = "H\u001cr;Q\u000b=<y4@D@$j3I\r(";
        objectArray[34] = "\u0015\u0000gy(j\u001e\u000fv6Bi\n\u0003}}";
        objectArray[35] = Double.TYPE;
        HudManagerImpl.f[35] = "java/lang/Double";
        objectArray[36] = "=I\fA[F!S\u000e\u001dAR1PE\fFA7\u0015\u0018\n]G;U\fAgF?Y\u000e\u001dzV&O\u0002\u0001N";
        objectArray[37] = "_\u000f/Qqe\u0000\u0017'0`\u0018^\u0019|Qj}\b\u0019$H\t'\u0011\n~Slq\u0011Rg0";
        objectArray[38] = "\u0002\u000b\u0013j#L\u001d\u0019I DE\u000f\u0007+9 W\u000f{\u0014?-A\u0003\n\u0015,+\u0016b";
        objectArray[39] = "=}Q\u001a;\u0007beY{\u052cz8*\u0018@~\u0005|pP\u001dC";
        objectArray[40] = "d\u000b\u001eB*Bm\u0015\u0003RNVz\u0002\u001fR4Lm\u0005d\u0004<O=\u000b\u001dZ)Cfh]\\!_gS\nB*\u001c\u0007";
        objectArray[41] = "G\u001f(7c\u0011\u0018\u0007 VXlB\u0006!=j\u0014\u0010Bi+\u001b";
        objectArray[42] = "6ULv\fH}IA6|\u0516\u0007XC'C\u00186\t\\uL)";
        objectArray[43] = "jq\"t7w-cc\u007f\u000e$;}]\u007foq;-l:`,>\u0011d a?7*3>j|W";
        objectArray[44] = "y\\;\u0000\t]|V5\u0019x[+\u001aU\u0002\u001cI+f6\u0019\u001a\u000e%\u001fh\f\u0016UF";
        objectArray[45] = "\u00127J^h2C(\u0018QYl\u001e4f\u001c5_\u0013%C\fYa\t2\u001b\u001a<n\u0013xVa";
        objectArray[46] = "\u0015e\u001f':\u0002FyR~T\u0200{zO~k\u001e\u0003h\\<7";
        objectArray[47] = "OoxYjC\u0014+iC\u0005\u0001\u0011rjLi!\u001covAa\u001b\u0003x\u0017\u00134\u0003J(hWnK\u0017\u0015,\u0019|ALjhC4\u001cq";
        objectArray[48] = "->\u0010\u001b\u007fO~\"]B\u0011\u047bC.Q\u001b+U%1CAa";
        objectArray[49] = "vg|\u0015RC-#m\u000f=\u0001%gr\rY\u001b:p\u0013YO\u0018r~j\u0007Z\u0014)\u001d";
        objectArray[50] = "n'~p0X1?v\u0011\u0144%k>wz9]9z?l";
        objectArray[51] = "l\u0019.yy])\u0016s|E\u0003;\u0004[n\u0007\u00171\u001eU\u007f'\u0001=\u0004\u0012y>\tm\u0012vr~Wjx";
        objectArray[52] = "b\u007fQ\u0004(~=gYe\u01e4\u0003fx]\tl2#w\u0000\fP8m`ZX/|7(\u0007e";
        objectArray[53] = "}\u001dqu%\u0017\u007f\u00187\u000fw\u0005}\u00152nr\fg\n%\u000f!\t:\u0014t>d\u0006g\u0011H4*\u0011=E7ppY`x";
        objectArray[54] = "\u0015,\\7\\EJ4TV\u05488P/U,\u001aGR*\u0013V\u001d]D8\fmJCO{l";
        objectArray[55] = "\u0005JsT6GZJyE\u000b\u0017\u0002\u0013,Fb\u001b;\u001d,Vf}^E1\u00106\u0002\u001a\u001fyM\u000b";
        objectArray[56] = "7\u0000\u001c\u001c~\u001beDT\n\u000f\u0019a\u001aB\tbc1\rGMl\u001ao\u0018K\u0016\u000fX=\u0006\u001eJp\u001cgNCw";
        objectArray[57] = "mp|2FB?44$7S:cEdEXll<:PT7\u000f~hN\u0001kp:2\u0006\\V";
        objectArray[58] = "Rw.\u000f@#_'?[2vZo.D2v_khG\n{\u000fz<5";
        objectArray[59] = "\\7}'*XY=s>[\u01d5c6|5`\f\u001cr&}=1Zh\">;\n\rv)}[";
        objectArray[60] = "\u001b!>LlWD96-\u0520*\u001evw\u0016)UZ,?K\u0014\u0013@(|M/D^#?-";
        objectArray[61] = "\u0007\u0001bcU*Q\u000b}}d(\u0007Gfk\t\u001a\t^qbd#\u000f\u0007<5\u00164_E3\u000f";
        objectArray[62] = ",\u0012Vg|(\u007f\u000e\u001b>\u0012\u01deB\u001a\u00051j,9\bWfp";
        objectArray[63] = "u\u000bp+O9>\u0017}k?\u051eD\u0004clD<+\r}qT";
        objectArray[64] = "\u0001\"rP-\u0000\frc\u0004__\u0002B3\u0018=\u0002\u000f;m\r1Yl/n\u0016eJT\">\u000718";
        objectArray[65] = "fX\u000fO\u000f5cR\u0001V~\u055dYY\u000e]Ea&\u001dT\u0015\u0018\\";
        objectArray[66] = "h*%Gu3:nmQ\u0004*/8fEx,)U Bdp*4\"HazS";
        objectArray[67] = "\u0010\u0002@qG\u0006\u0015\bNh6\u03b4/\u0003Ac\rRPG\u001b+Po";
        objectArray[68] = "\u0019zFI!\u001eJf\u000b\u0010O\u0085wj\u0007Iu\u0004\u0011u\u0015\u0013?";
        objectArray[69] = "w)>\bt\u00162&c\rHF6\ny\u0003.`'*o\u000f4'vy{_uX2#3\u0002H";
        objectArray[70] = "L\b\u001cA\u00042\u001f\u0014Q\u0018j\u014a\"\u0017L\u0018U.Z\u0005_Z\t";
        objectArray[71] = "Qw\u0015\u0007RW\u0014xH\u0002n\t\u0006j`\u0010,\u001d\fp`\u0011\u0014\u000f\u001a\u0016\u0014\u000b\u0011WR,S\u0019P\\k";
        objectArray[72] = "\u001cT0{\r\u0013CL8\u001a\u03acn\u001bWoh\u0015ULId+u";
        objectArray[73] = "21*bb<m)\"\u0003\u007f&r:FdF&tWaf#;2(cceA52uqzzb,~2\u001a";
        objectArray[74] = "\u001c\b\u0016\n\n\u0003\u0011X\u0007^xZ\u001f0\u0010]\u0003V\u0017\u0014j^C^\u0000Q\u0010SF\u0001\u0011hSU\u0017I\u0011S\u0004K\u001c\nq";
        objectArray[75] = "O'v\u0010X\u0002\u0004;{P(\u03ab~zj]\u0015\u0013\u001f1vPU";
        objectArray[76] = "<R \u0016C$'K`I'9WCjA@egUvUV\u0015=SyOW%+OmY'";
        objectArray[77] = "\u0006\u0004\u00172U\bU\u0018Zk;\u01e4h\u0014V2\u0001\u0012\u000e\u000bDhK";
        objectArray[78] = "[\u0007 [\u0018u\u001e\b}^$+\f\u001aUL\u007f8\u001b\u0007zX$.\u001b\u000f{G\u00148\u0007\u001bm7";
        objectArray[79] = "]\u0001G&jL\u0016\u001dJf\u001a\u0101l\t\\{sS\u0014SSe'-";
        objectArray[80] = "\u001eDP15\u000b\bXD'EV\rCP2>z\u001bX^,(p\u001dETV/A\u001dYIf9]\tO9mtBO\u0003F).\n\u0012>";
        objectArray[81] = "_d]*}']nX \u0004 \u000ezA\u001194\u00010^hg!\rk=";
        objectArray[82] = "\u0007Y\u0018 \u0000&@KY+9}FT\u001dxE{@9[\u007fY'CXYu\\-:";
        objectArray[83] = ")A\u0000CQ\bb]\r\u0003!\u02cd\u0018DM\u0011EY|B\u001d\u000f\u0011i";
        objectArray[84] = "\rFG-\u0000UWIYy~W\u0004BF?\u0002@\u0013-B|\u0002@\u0004\u0013\u001f*GUi\u0014B+\fMRC\\ O-";
        objectArray[85] = ":3^a\u0016Vi/\u00138x\u0131T#\u001faBL2<\r;\b";
        objectArray[86] = "\u001cU3{\u0011H\u001e_6qhII@\u0015-\u0018U \u0000b9S\u0014_D8q\u000e)";
        objectArray[87] = "_5D\":6\u0003sVgT&\u0015 ] 9\u0006\b+Z=;0\u0015$H=3+o'N53=_1R!%M_5D\":6\u0003sVgT";
        objectArray[88] = "kW0=\f64O8\\\u0210KeIp\"\u001a09\u000fbg";
        objectArray[89] = "M\"Kl2!\u001e>\u00065\\\u01e7#2\nlf;E-\u00186,";
        objectArray[90] = "46?\u0011-I;,u\\VC;0\u001dV7I?64g1H16EM9E=-4L*CjL";
        objectArray[91] = "0eYoC];%\u0007h)V1b<>SP;n\f(OD-\u001e\u00065\u0015U`/C:HP\\";
        objectArray[92] = "\u007f6JoOt .B\u000e\u029a\t{1Fb\u000b8>>\u001bg7";
        objectArray[93] = ".=\u0014yk=uc\u0013p[n&q;{:h0`\t\u001f=8-5\f&8|/jr";
        objectArray[94] = "\u0002\u0015<\u0003eU]\r4b\u026e(\u0007BuY WC\u0018=\u0004\u001d";
        objectArray[95] = "H$\u000b~X\b\u0017<\u0003\u001fO\u0018\n\fVv\\\b\f/;uZ\u001c\u00112\u000bcF\b\u0007BV\u007f\\O\u0004z[/M\u001bv";
        objectArray[96] = "XH\u00058q1HE\u0016=J\u016a1F\u0012=-3\u0001P\u000e);C[V\u00013:sMJ\u0015%J";
        Object[] objectArray2 = objectArray;
        objectArray[97] = "e)@m\u0011Bcy^9!\\a{Nr]Kv_HoOGc\u0014D5\u0018B`$\u00145XY\f*UfPI5q\u0011wJ&5q@{A\u001dboK8!";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = HudManagerImpl.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                HudManagerImpl.e[n] = clazz = Class.forName(f[n]);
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
        Field field = HudManagerImpl.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = HudManagerImpl.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = HudManagerImpl.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = HudManagerImpl.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HudManagerImpl.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HudManagerImpl.a(clazz3, string2, clazz2)) != null) {
                    HudManagerImpl.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HudManagerImpl.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HudManagerImpl.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HudManagerImpl.b(608033156743854L, 0L);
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
        Method method = HudManagerImpl.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = HudManagerImpl.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = HudManagerImpl.a(l, l2);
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
                clazz3 = HudManagerImpl.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HudManagerImpl.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HudManagerImpl.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        HudManagerImpl.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HudManagerImpl.b(608033156743854L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HudManagerImpl.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HudManagerImpl.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HudManagerImpl.b(608033156743854L, 0L);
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
            if (c == '\u00d3' || c == 'B' || c == 'p' || c == 'I') {
                field = HudManagerImpl.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'B' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = HudManagerImpl.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ea' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = HudManagerImpl.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/HudManagerImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(HudManagerImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HudManagerImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

