/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.api.feature.window;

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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.ToggleableFeatureCommand;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class Window
extends ElementBase
implements IFeatureConfigurable,
Globals,
IDraggable,
IScrollable,
ITypeable,
ITickable,
IHideable,
IBindable,
JsonSerializable {
    private final double field337;
    private final double field177;
    private double field157;
    private final String invoke42;
    private final double field425;
    private boolean field214;
    @Nullable
    private IGraphic decrypt3;
    private final double field287;
    private boolean field461;
    private String field463;
    private final List<Setting<?>> field450;
    private String field596;
    public double width;
    private boolean field614;
    private double field326;
    public double height;
    private static Setting[] field388;
    private static final long d;
    private static final String[] f;
    private static final String[] g;
    private static final Map i;
    private static final Object[] v;
    private static final String[] w;

    private double string8(double d) {
        float f;
        float f2;
        block4: {
            float f3;
            block5: {
                long l = Window.d ^ 0x13111963EFD6L;
                Setting[] settingArray = Window.field322();
                Window window = this;
                f2 = f3 = RusherHackAPI.getWindowManager().getWindowHandler().getScale();
                try {
                    try {
                        f = 0.0f;
                        if (settingArray != null) break block4;
                        if (!(f2 <= f)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Window.c(class_1512);
                    }
                    return d;
                }
                catch (class_151 class_1513) {
                    throw Window.c(class_1513);
                }
            }
            f2 = Math.round(d * (double)f3);
            f = f3;
        }
        return f2 / f;
    }

    public Window(String object, double d, double d2) {
        Window window = object2;
        Object object2 = object;
        object = window;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = Window.d ^ 0x7B0A86F5D295L;
        int n2 = n;
        Window window = this;
        window.getRootView().mouseReleased(d, d2, n2);
    }

    public void setDescription(String object) {
        long l = d ^ 0x2A3C31612FA8L;
        Window window = object2;
        Object object2 = object;
        object = window;
        ((Window)object).field596 = object2;
    }

    @Override
    public boolean isHovered(double d, double d2) {
        long l = Window.d ^ 0x589F6A72BC24L;
        return (boolean)Window.g("J", (Object)Window.g("\u00aa", (long)6897564092023547507L, (long)l), (long)6896937812293297376L, (long)l).isElementHovered(this, d, d2);
    }

    public IRenderer2D getRenderer() {
        long l = d ^ 0x52F743E82AD0L;
        return RusherHackAPI.getWindowManager().getRenderer();
    }

    @Override
    public boolean reset() {
        long l = d ^ 0x3FD07563003L;
        Window window = this;
        window.setHidden((3 >> 2) != 0);
        window.setX(window.field337);
        window.setY(window.field425);
        window.width = window.field177;
        window.height = window.field287;
        return (2 ^ 3) != 0;
    }

    public void setDisplayName(String object) {
        long l = d ^ 0x3A4E38BCAC20L;
        Window window = object2;
        Object object2 = object;
        object = window;
        ((Window)object).field463 = object2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    @Override
    public boolean deserialize(JsonElement object) {
        boolean bl;
        Object object2;
        Setting[] settingArray;
        long l;
        block38: {
            block39: {
                block36: {
                    block37: {
                        block34: {
                            block35: {
                                block32: {
                                    block33: {
                                        l = d ^ 0x5D97960EBC60L;
                                        settingArray = Window.field322();
                                        Window window = object2;
                                        object2 = object;
                                        object = window;
                                        try {
                                            boolean bl2 = object2.isJsonObject();
                                            if (settingArray != null) return bl2;
                                            if (!bl2) return false;
                                        }
                                        catch (class_151 class_1512) {
                                            throw Window.c(class_1512);
                                        }
                                        object2 = object2.getAsJsonObject();
                                        try {
                                            try {
                                                bl = object2.has("9");
                                                if (settingArray != null) break block32;
                                                if (!bl) break block33;
                                            }
                                            catch (class_151 class_1513) {
                                                throw Window.c(class_1513);
                                            }
                                            ((ElementBase)object).setX(object2.get("e").getAsDouble());
                                        }
                                        catch (class_151 class_1514) {
                                            throw Window.c(class_1514);
                                        }
                                    }
                                    bl = object2.has("8");
                                }
                                try {
                                    try {
                                        if (settingArray != null) break block34;
                                        if (!bl) break block35;
                                    }
                                    catch (class_151 class_1515) {
                                        throw Window.c(class_1515);
                                    }
                                    ((ElementBase)object).setY(object2.get("d").getAsDouble());
                                }
                                catch (class_151 class_1516) {
                                    throw Window.c(class_1516);
                                }
                            }
                            long unused0 = 0x5E02277AEEC7CC2EL ^ l;
                            bl = object2.has("hidden");
                        }
                        try {
                            try {
                                if (settingArray != null) break block36;
                                if (!bl) break block37;
                            }
                            catch (class_151 class_1517) {
                                throw Window.c(class_1517);
                            }
                            long unused1 = 0x2D8C952C350ADD38L ^ l;
                            ((Window)object).setHidden(object2.get("hidden").getAsBoolean());
                        }
                        catch (class_151 class_1518) {
                            throw Window.c(class_1518);
                        }
                    }
                    long unused2 = 0x41C5C2E52297EC55L ^ l;
                    bl = object2.has("focused");
                }
                try {
                    if (settingArray != null) break block38;
                    if (!bl) break block39;
                }
                catch (class_151 class_1519) {
                    throw Window.c(class_1519);
                }
                long unused3 = 0x6C1C0633CCF11535L ^ l;
                boolean bl3 = object2.get("focused").getAsBoolean();
                try {
                    try {
                        ((Window)object).setFocused(bl3);
                        bl = bl3;
                        if (settingArray != null) break block38;
                        if (!bl) break block39;
                    }
                    catch (class_151 class_15110) {
                        throw Window.c(class_15110);
                    }
                    RusherHackAPI.getWindowManager().moveToTop((Window)object);
                }
                catch (class_151 class_15111) {
                    throw Window.c(class_15111);
                }
            }
            long unused4 = 0x5EB2C1522789F33DL ^ l;
            bl = object2.has("settings");
        }
        try {
            if (settingArray != null) return bl;
            if (!bl) return true;
        }
        catch (class_151 class_15112) {
            throw Window.c(class_15112);
        }
        long unused5 = 0x6B2F9508CA07ABFCL ^ l;
        JsonArray jsonArray = object2.get("settings").getAsJsonArray();
        object2 = jsonArray.iterator();
        while (true) {
            Object object3;
            block42: {
                JsonElement jsonElement;
                block40: {
                    block41: {
                        Object object4 = object2;
                        while (object4.hasNext()) {
                            jsonElement = (JsonElement)object2.next();
                            try {
                                try {
                                    try {
                                        if (settingArray != null) break block40;
                                        bl = jsonElement.isJsonObject();
                                        if (settingArray != null) return bl;
                                    }
                                    catch (class_151 class_15113) {
                                        throw Window.c(class_15113);
                                    }
                                    if (bl) break block41;
                                }
                                catch (class_151 class_15114) {
                                    throw Window.c(class_15114);
                                }
                                object4 = object2;
                            }
                            catch (class_151 class_15115) {
                                throw Window.c(class_15115);
                            }
                        }
                        return true;
                    }
                    long unused6 = 0x61FC78B376473F83L ^ l;
                    jsonElement = jsonArray.getAsJsonObject().get("name");
                }
                Object object5 = jsonElement.getAsString();
                object3 = object5 = object.getSetting((String)object5);
                try {
                    if (settingArray != null) break block42;
                    if (object3 == null) continue;
                }
                catch (class_151 class_15116) {
                    throw Window.c(class_15116);
                }
                object3 = object5;
            }
            ((Setting)object3).deserialize((JsonElement)jsonArray);
            if (settingArray != null) return true;
        }
    }

    public IFontRenderer getFontRenderer() {
        long l = d ^ 0x58D6A0462039L;
        return RusherHackAPI.getWindowManager().getFontRenderer();
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        boolean bl;
        block5: {
            block6: {
                long l = Window.d ^ 0x73773C733AE1L;
                Setting[] settingArray = Window.field322();
                int n2 = n;
                Window window = this;
                try {
                    try {
                        bl = window.getRootView().mouseClicked(d, d2, n2);
                        if (settingArray != null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Window.c(class_1512);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw Window.c(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    public boolean isFocused() {
        long l = d ^ 0x7973E6E6674EL;
        return this.field214;
    }

    @Override
    public void onKeybindEvent() {
        long l = d ^ 0x61B3E888B94CL;
        Window window = this;
        window.setHidden((3 ^ 3) != 0);
        RusherHackAPI.schedule(() -> {
            l = d ^ 0x6B29C92DE1FEL;            RusherHackAPI.getWindowManager().moveToTop(this);
        });
    }

    @Override
    public boolean charTyped(char c) {
        long l = d ^ 0x76BC4E9DE0F6L;
        char c2 = c;
        Window window = this;
        return window.getRootView().charTyped(c2);
    }

    @Override
    public String getBindReference() {
        long l = d ^ 0x36DA2FA90B28L;
        long unused0 = 0x53DC8E00852C9799L ^ l;
        Object[] objectArray = new Object[2 ^ 3];
        objectArray[3 ^ 3] = this.getName().toLowerCase().replace("a", Animation.$("B"));
        return Window.g("\u00aa", "feature_window_%s", (Object)objectArray, (long)-1676563580610505253L, (long)l);
    }

    public void onClose() {
        long l = d ^ 0x69D4EC158E41L;
        this.setHidden((4 ^ 5) != 0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void setFocused(boolean bl) {
        block5: {
            Window window;
            block4: {
                long l = d ^ 0x5C9461DEE035L;
                Setting[] settingArray = Window.field322();
                boolean bl2 = bl;
                Window window2 = this;
                try {
                    try {
                        window = window2;
                        if (settingArray != null) break block4;
                        window.field214 = bl2;
                        if (window.field214) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Window.c(class_1512);
                    }
                    window = window2;
                }
                catch (class_151 class_1513) {
                    throw Window.c(class_1513);
                }
            }
            window.getRootView().unfocus();
        }
    }

    public abstract WindowView getRootView();

    @Override
    public void mouseMoved(double d, double d2) {
        long l = Window.d ^ 0x416556F104L;
        try {
            if (this.isDragging()) {
                Window window = this;
                Window window2 = this;
                window.setX(window2.string8(d - window2.field326));
                window.setY(window.string8(d2 - this.field157));
            }
        }
        catch (class_151 class_1512) {
            throw Window.c(class_1512);
        }
    }

    @Override
    public String getReferenceKey() {
        long l = d ^ 0x69DB351C6F45L;
        long unused0 = 0x4E170D756E57D995L ^ l;
        return "feature.window." + IFeatureConfigurable.super.getReferenceKey();
    }

    @Override
    public List<Setting<?>> getSettings() {
        long l = d ^ 0x75CAD573CC0BL;
        return this.field450;
    }

    public Window(String object, double d, double d2, double d3, double d4) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = Window.d ^ 0x16DE4DD215FDL;
                    Window window = object2;
                    Object object2 = object;
                    object = window;
                    Setting[] settingArray = Window.field322();
                    Object object3 = object;
                    Object object4 = object;
                    Object object5 = object;
                    Object object6 = object;
                    Object object7 = object;
                    Object object8 = object2;
                    Object object9 = object;
                    ((Window)object).decrypt3 = null;
                    Object object10 = object;
                    ((Window)object).field450 = new ArrayList();
                    ((Window)object9).field461 = (3 ^ 3) != 0;
                    ((Window)object9).field614 = (3 ^ 3) != 0;
                    ((Window)object).invoke42 = ((String)object8).toLowerCase().replace("=", "\u001e");
                    ((Window)object7).field463 = object8;
                    ((Window)object7).field596 = "";
                    ((Window)object6).width = d3;
                    ((Window)object6).height = d4;
                    ((ElementBase)object5).setX(d);
                    ((ElementBase)object5).setY(d2);
                    ((Window)object4).field337 = d;
                    ((Window)object4).field425 = d2;
                    ((Window)object3).field177 = d3;
                    ((Window)object3).field287 = d4;
                    Setting[] settingArray2 = settingArray;
                    try {
                        try {
                            RusherHackAPI.getBindManager().register((IBindable)object);
                            if (settingArray2 == null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw Window.c(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw Window.c(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @Override
    public JsonElement serialize() {
        long l = d ^ 0x3DDC29D5770FL;
        Window window = window2;
        Window window2 = new JsonObject();
        CallSite callSite = Window.g("\u00aa", (long)-7740177327618308864L, (long)l);
        Window window3 = window2;
        long unused0 = 0x440B9668BB1BBAAAL ^ l;
        long unused1 = 0x6DB7B42A669ABF1EL ^ l;
        Window window4 = window2;
        long unused2 = 0x1C958C4CB967AAF5L ^ l;
        Window.g("J", (Object)window4, (Object)Window.g("\u00aa", "name", (long)-7745189834517142697L, (long)l), (Object)Window.g("J", (Object)window, (long)-7739988663576094354L, (long)l), (long)-7737219228975636227L, (long)l);
        Window.g("J", (Object)window4, (Object)Window.g("\u00aa", "b5n8o2", (long)-7745962754516249034L, (long)l), (Object)Window.g("\u00aa", (boolean)Window.g("J", (Object)window, (long)-7745844884070340931L, (long)l), (long)-7737391600191164831L, (long)l), (long)-7741252080160998057L, (long)l);
        Window.g("J", (Object)window3, (Object)Window.g("\u00aa", " S%I5Y\"", (long)-7745189834517142697L, (long)l), (Object)Window.g("\u00aa", (boolean)Window.g("J", (Object)window, (long)-7744831414792675593L, (long)l), (long)-7737391600191164831L, (long)l), (long)-7741252080160998057L, (long)l);
        Window.g("J", (Object)window3, (Object)Window.g("\u00aa", "e", (long)-7745962754516249034L, (long)l), (Object)Window.g("\u00aa", (double)Window.g("J", (Object)window, (long)-7738288882888824410L, (long)l), (long)-7744620182042318400L, (long)l), (long)-7746024717943682415L, (long)l);
        Window window5 = window;
        Window.g("J", (Object)window3, (Object)Window.g("\u00aa", "8", (long)-7745189834517142697L, (long)l), (Object)Window.g("\u00aa", (double)Window.g("J", (Object)window5, (long)-7740671044267202789L, (long)l), (long)-7744620182042318400L, (long)l), (long)-7746024717943682415L, (long)l);
        if (Window.g("J", (Object)Window.g("\u00e0", (Object)window5, (long)-7744713411029577861L, (long)l), (long)-7739710428052948921L, (long)l) == false) {
            JsonArray jsonArray = new JsonArray();
            CallSite callSite2 = Window.g("J", (Object)Window.g("\u00e0", (Object)window, (long)-7744713411029577861L, (long)l), (long)-7745415886919367162L, (long)l);
            block0: while (true) {
                CallSite callSite3 = Window.g("J", (Object)callSite2, (long)-7739504016525562899L, (long)l);
                while (callSite3 != false) {
                    Setting setting = (Setting)((Object)Window.g("J", (Object)callSite2, (long)-7738968987169899521L, (long)l));
                    callSite3 = setting.shouldSerialize(((3 >> 2) != 0));
                    if (callSite != null) continue;
                    if (callSite3 == false) continue block0;
                    Window.g("J", (Object)jsonArray, (Object)Window.g("J", (Object)setting, (long)-7738832654315959084L, (long)l), (long)-7744950406636958167L, (long)l);
                    if (callSite != null) break block0;
                    continue block0;
                }
                break;
            }
            long unused3 = 0x20E4BB590FA72AEFL ^ l;
            Window.g("J", (Object)window2, (Object)Window.g("\u00aa", "settings", (long)-7745962754516249034L, (long)l), (Object)jsonArray, (long)-7745441132324810911L, (long)l);
        }
        return window2;
    }

    public AbstractCommand createCommand() {
        return new ToggleableFeatureCommand(this);
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        long l = d ^ 0x2E8106D4C8B4L;
        int n4 = n3;
        Window window = this;
        return window.getRootView().keyTyped(n, n2, n4);
    }

    @Override
    public String getDescription() {
        long l = d ^ 0x39C559683597L;
        return this.field596;
    }

    @Override
    public double getHeight() {
        long l = d ^ 0x6A78A0B722D5L;
        return this.height;
    }

    @Nullable
    public IGraphic getIcon() {
        long l = d ^ 0x51C2D4AE5775L;
        return this.decrypt3;
    }

    @Override
    public double getWidth() {
        long l = d ^ 0x7436DCEB973FL;
        return this.width;
    }

    public void setIcon(IGraphic object) {
        long l = d ^ 0x4D53CFF1FB6BL;
        Window window = object2;
        Object object2 = object;
        object = window;
        ((Window)object).decrypt3 = object2;
    }

    @Override
    public String getName() {
        long l = d ^ 0x1A16BACD7EA9L;
        return this.invoke42;
    }

    @Override
    public boolean isDragging() {
        long l = d ^ 0x64F56A07973AL;
        return this.field614;
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        long l = Window.d ^ 0x60EF56732AFEL;
        this.getRootView().mouseScrolled(d, d2, d3);
        return (3 >> 2) != 0;
    }

    public void setHidden(boolean bl) {
        long l = d ^ 0x1A820A5573CAL;
        boolean bl2 = bl;
        Window window = this;
        window.field461 = bl2;
    }

    @Override
    public void tick() {
        long l = d ^ 0x2A301C8FE367L;
        this.getRootView().tick();
    }

    @Override
    public boolean isHidden() {
        long l = d ^ 0x1035BD44DAAEL;
        return this.field461;
    }

    public boolean renderIcon(double d, double d2, double d3, double d4) {
        long l = Window.d ^ 0x4EF6F80E57EFL;
        try {
            if (Window.g("\u00e0", (Object)this, (long)-5443994643574752592L, (long)l) != null) {
                Window.g("J", (Object)this, (long)-5443683952275949716L, (long)l).drawGraphicRectangle(Window.g("\u00e0", (Object)this, (long)-5443994643574752592L, (long)l), d, d2, d3, d4);
                return (4 ^ 5) != 0;
            }
        }
        catch (class_151 class_1512) {
            throw (Throwable)Window.g("\u00aa", (Object)class_1512, (long)-5444062195721017844L, (long)l);
        }
        return false;
    }

    @Override
    public String getDisplayName() {
        long l = d ^ 0x6698AED718E9L;
        return this.field463;
    }

    public void setDragging(boolean bl, double d, double d2) {
        Window window;
        long l = Window.d ^ 0x1794705C69D4L;
        boolean bl2 = bl;
        Window window2 = window = this;
        window.field614 = bl2;
        window2.field326 = d;
        window2.field157 = d2;
    }

    public static void string44(Setting[] settingArray) {
        field388 = settingArray;
    }

    public static Setting[] field322() {
        return field388;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 c(class_151 class_1512) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5B55;
        if (g[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/feature/window/Window", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = f[n2].getBytes("ISO-8859-1");
            Window.g[n2] = Window.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Window.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/feature/window/Window" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (w[n3] != null) {
            return n3;
        }
        Object object = v[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 39;
            case 1 -> 9;
            case 2 -> 43;
            case 3 -> 38;
            case 4 -> 16;
            case 5 -> 50;
            case 6 -> 28;
            case 7 -> 24;
            case 8 -> 15;
            case 9 -> 19;
            case 10 -> 55;
            case 11 -> 13;
            case 12 -> 46;
            case 13 -> 59;
            case 14 -> 33;
            case 15 -> 45;
            case 16 -> 48;
            case 17 -> 56;
            case 18 -> 1;
            case 19 -> 14;
            case 20 -> 29;
            case 21 -> 26;
            case 22 -> 12;
            case 23 -> 32;
            case 24 -> 30;
            case 25 -> 57;
            case 26 -> 51;
            case 27 -> 52;
            case 28 -> 4;
            case 29 -> 34;
            case 30 -> 49;
            case 31 -> 20;
            case 32 -> 61;
            case 33 -> 54;
            case 34 -> 62;
            case 35 -> 23;
            case 36 -> 25;
            case 37 -> 17;
            case 38 -> 22;
            case 39 -> 11;
            case 40 -> 10;
            case 41 -> 36;
            case 42 -> 2;
            case 43 -> 47;
            case 44 -> 58;
            case 45 -> 53;
            case 46 -> 6;
            case 47 -> 0;
            case 48 -> 31;
            case 49 -> 41;
            case 50 -> 18;
            case 51 -> 35;
            case 52 -> 8;
            case 53 -> 5;
            case 54 -> 3;
            case 55 -> 7;
            case 56 -> 21;
            case 57 -> 42;
            case 58 -> 27;
            case 59 -> 40;
            case 60 -> 37;
            case 61 -> 44;
            case 62 -> 60;
            default -> 63;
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
        Window.w[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = v;
        v[0] = "P!\u001cl9-L;\u001e0#9\\8U!'1Z=\u000fl*(V}\u001d'*,J!\u001el<1Q7\u00145e\u000fV=\u001f-<";
        objectArray[1] = Boolean.TYPE;
        Window.w[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        Window.w[2] = "java/lang/Void";
        objectArray[3] = "\rc_E'-\u0001k^\u000en%\u001dc\\E\n1\u0001bw\u0007%/\u000bbF";
        objectArray[4] = "ng\u001a&MKr}\u0018zW_b~SkSWd{\t&^Nh;\ba\u0011Ih{\u0019gH\u0010w|\u0018\u007f\u0011ih{\u0019gHhhp\n";
        objectArray[5] = Character.TYPE;
        Window.w[5] = "java/lang/Character";
        objectArray[6] = "%tOx*\u001d9nM$0\t)m\u000654\u0001/h\\x9\u0018#(Z36\f/t\u00061*\t:nA5v!\rtI&0\u0001)";
        objectArray[7] = "#*W\u0015}w(%FZ\u0000o;\"O\u0013";
        objectArray[8] = "!h\u001ax C\bQ\u0006b\"\u001f\u0012E\u0016ai\u000e\u0015V\u0010$4\b\u000eP\u001cd C)A\u0001~.\u0003\u001d\u001f";
        objectArray[9] = "!L?\n+m=V=V1y-UvG6j+\u0010+A-l'P?\n\n}:J1J>";
        objectArray[10] = "?\u007f2i>\u00193w3\"w\u0011/\u007f1i\u0013\u00053~\u0010%3\u0013?d";
        objectArray[11] = "OAS\u0000::DNBOZ#HB@\u0013";
        objectArray[12] = "7\u001d)1\r7+\u0007+m\u0017#;\u0004`|\u00100=A/q\u0016/9\u001b'p\u0011l\u0019\u0001'r\u001e61\u0000 ";
        objectArray[13] = "g|-e<lyt7*^p~i";
        objectArray[14] = "\u0006\u0005\u0000`\"G\r\n\u0011/HD\u0019\u0006\u001ad";
        objectArray[15] = Double.TYPE;
        Window.w[15] = "java/lang/Double";
        objectArray[16] = "\tM?(]M\u0005E>c\u0014E\u0019M<(pQ\u0005L\u0013tHC\u0013";
        objectArray[17] = "\u0004m\u001c\u000fY\u0018\u000fb\r@5\u001b\u0001`\u000f\u000f\u0019";
        objectArray[18] = "D\u000e\u001f0\u00076X\u0014\u001dl\u001d\"H\u0017V}\u0019*N\u0012\f0\u00143BR\rj\u001c/XR\u0017|\u001f&H\b\u000b0%/J\u0005\u001dl8&X\u000f\u0019y\u0010";
        objectArray[19] = "\u0004}\u001dsU\"\u001au\u0007<2#\u000bn\nf\u0014%";
        objectArray[20] = "]\u001cA8\u0003\\V\u0013PwbR]\u0018T-";
        objectArray[21] = "\u0015qOXjN\tkM\u0004pZ\u0019h\u0006\u0015tR\u001fm\\XyK\u0013-]\u001f6~\u0016fE\u0013vO8b[\u0013";
        objectArray[22] = "_\u001b\u0017uL\u0002C\u0001\u0015)V\u0016S\u0002^8R\u001eU\u0007\u0004u_\u0007YG\".M\u001fU\u001b8:]\u001cq99";
        objectArray[23] = "\u0010+]NC<\u001b$L\u0001?%\u0014$JM\u00015";
        objectArray[24] = "8E>d d$_<8:p4\\w)>x2Y-d3a>\u0019*3!e2Zw\u0003\u0005x9S6=\u001fp9V>/ ";
        objectArray[25] = "nFP\u001fQ\u0000r\\RCK\u0014b_\u0019RO\u001cdZC\u001fB\u0005h\u001aUXM\u0011/}uXM\u0011LUYPD\u0010s";
        objectArray[26] = "\u0006{34:\u001a\u001aa1h \u000e\nbzy'\u001d\f'6s&\u000bG@\u0016s&\u000b\bk8\u007f";
        objectArray[27] = "G=\f[]NL2\u001d\u00140JL.)_\u0002WH2\u0019_";
        objectArray[28] = "\u0016'\u001fH.\u0002\u0016'\b\u0014\"\r\fl\b\n\"\u0018\u000b\u001dZSr";
        objectArray[29] = "\u0004\u0002P~I]\u0018\u0018R\"SI\b\u001b\u00193WA\u000e\u001eC~ZX\u0002^E5UL\u000e\u0002\u00196TF\u001f^~\u0016TF\u001f\"R>_M\u0019\u0015E";
        objectArray[30] = "G{3<y|[a1`chKbzqg`Mg <jyA'&wemM{z[YlFm1`n{\u001aM";
        objectArray[31] = "r\\\u0016PbDnF\u0014\fxP~E_\u001d|Xx@\u0005PqAt\u0000\u0004\u0017>Ft@\u0015\u0011g\u001fJG\u001f\u001a\u007fFUO\u001f\u001a|Tol\u0010\ru";
        objectArray[32] = "@0g8V!i\t{\"T}s\u001dk!\u001flt\u000emdBjo\ba$V!H\u0019|>Xa|G";
        objectArray[33] = Integer.TYPE;
        Window.w[33] = "java/lang/Integer";
        objectArray[34] = " 1}\u000f\r#<+\u007fS\u00177,(4B\u0013?*-n\u000f\u001e&&moHQ\u0013#&wD\u0011\"\u0007\"tE\u00133=\u0001{R\u001a";
        objectArray[35] = Float.TYPE;
        Window.w[35] = "java/lang/Float";
        objectArray[36] = "|:$CTiw55\f7db3";
        objectArray[37] = Long.TYPE;
        Window.w[37] = "java/lang/Long";
        objectArray[38] = "Mg:\u0004X}8G1\u000bI2YI:\u0000Mh-";
        objectArray[39] = "\u001e09I<V\u0002*;\u0015&B\u0012)p\u0004!Q\u0014l8\u0002/W\u00040;I\u0007e\u0014#*\u0012<F2-0\u0001'D\u00040?\u0005\"F";
        objectArray[40] = "q4\u001b>\u0014y+=Humq|0E~\u0011fk_E<U6x0E5\u0007t\u0011fY=\u000e;qo\u001dd\u0011\u000b";
        objectArray[41] = "RQ)\u000eZ^O\u000bzw\u0402n\u0005\u0006pI\\\u0012\r\u0015f\u0010";
        objectArray[42] = "['gyUXU&g?lO[rdn+_2\u007fbi\u000bO^-\u007fi\\1['gyUXU&g?l";
        objectArray[43] = "\u000b\u0005\u0016CU)\u0007\u000f\u000b\u0000*\u007f\b\u001e-\\L| \u000b\u0001TE}\u001fb\u0007V\u0015+\u001c\u0010]_F`e";
        objectArray[44] = "sl2:+Ln6aC/\u001dy(mC9\u0007\u007f3s/k\u001a\u007fd";
        objectArray[45] = "@\u0013\u00139\u000f[X@\u0018&t\fF\u0015#{\u0014XS\u0012_p\u001f\u0002Ay\u001a<L\u0006\u001a\u0019\u0013x\u0015\u0019*";
        objectArray[46] = "NVy'%PH](lE\u0015\u0012I!=8\u0013t\u001e;n&X\u0014\u0017\u007f79h";
        objectArray[47] = "?jZ\u001ebM\"0\tgx\u0006\u00175\u000e\u001ab\u00105R\\\u000b%\u0013`+]\u000b%BY";
        objectArray[48] = "@9Sz|+]c\u0000\u0003\u0261\u001bOz\u0006dyw\u001dg\u00063";
        objectArray[49] = "fR8s+\u0000{\bk\n\u045c0i\u0011mm.\\;\fm:";
        objectArray[50] = "2`\u0013 \na<*\rw:?^gE/Ex/8C7S\u0013cb\u00194Qb<d\u0001\":";
        objectArray[51] = "]XDEID@\u0002\u0017<]\u0019G:\u001c[N*Z\r\u0004<\b\u0005\u0004\u0011\u001b\u0004\u000e\u000eUZ{";
        objectArray[52] = "Dd\u001dM\u001c\u0005Ag^\u0016v\u0014Fez\u001f\u0010\u0017FcM\bv\u001f\u001bt\\\u001e\b\u0011\u0011i\u001fr";
        objectArray[53] = "PmyD`)[f#V\u000b:\u0007q\rFI.\rk\u0003Wi8\u0001qD\u00023+\u000fb=R:lR\r";
        objectArray[54] = "V6EUt;\u0006?\u0002\b\u001b+\u0005b;\r#&\u0016eJR%>\u0000\u000e\u0001P&;\u0002r\n[|)i7F\bxr\t>\u0002QgB";
        objectArray[55] = "z\u000e\u0016Qw\u0012r\u001d\u0000\b\n\u000f7\f\n\u0006v\t1a\u001c\u000ed\u001es\u0003\r\u001fi\u0005K";
        objectArray[56] = "\u001f>`oZO\u0002d3\u0016@\u00049g3zL\u0019y?3*OF\u0000>3*\u001e\u007f";
        objectArray[57] = "ntd#R\u001a`-xc8\u018fP-k.VR),k.\u0007kii?q\b\u000b`-fn8";
        objectArray[58] = "\u001c\u000fB(z{\u0001U\u0011Q\u053cKG\u000f\u0019.j:\u0018\t\u00018";
        objectArray[59] = ".p\u0004dS53*W\u001d\u0466\u0005up_bCt*vGt";
        objectArray[60] = "|m5v5(zfd=Us+mVv-}*\u001cow$i&-wf>}Fyzv,pwakl8\u0010#l{~5!;}ajU)* d>,(* 5\u0007";
        objectArray[61] = "@\u000b7<;jNR+|Q\u051a~R81?\"\u0007S81n\u001b";
        objectArray[62] = "\u001f~{\\AyOw<\u0001.iL*]CIxM<yH.=\u0018\"zR_b\u001e:l9\u001e:Zxh]\u0015p\u0010\u007f\u0005\u0000S8Cve\t\u0017a\\F";
        objectArray[63] = "+}I\u0010\u0004o*eF\u0004n>\u001b \u0013\u001f\u0011yj\u007f\u0015\u0007\u0007\u0012&%O\u0004\u0005cy#W\u0012n";
        objectArray[64] = "JR)Y\u001flO\u0007=X/a@\u0014\rLFj@h1^\u0011rP\u0018(\u001bW5-";
        objectArray[65] = "u9u\u0011R\u000b!!*\u000bo\u0016v,8\u0017(\u0006\u001fq)F\u0001Qfp)FPhu9u\u0011R\u000b!!*\u000bo";
        objectArray[66] = "`L>=\u007f\u007ffGov\u001f\"=@z!E*>Ph7r+ZTz&x96\u0006g&/G3Fk+a+a[k|\u001f\"*Lx,.:;VlL&:b^1,/~;A\u0001";
        objectArray[67] = "\u0013#=\\';C*z\u0001H+@w\u001bC/:Aa?HH\u007f\u0014\u007f<R9 \u0012g*9uzHd(H*|PrC\u00005zO+#\tq#P\u001b";
        objectArray[68] = "?2 W!:`48AJ7eN#W'1Ic?EJv:n;C;)<v-(";
        objectArray[69] = "HHoYk\u0000MK,\u0002\u0001\u0011JI\u001c\u0001g\u0002}X4\nl\u0004JOR\u0005c\u0014AG(\u0005?\fI5";
        objectArray[70] = "\u0019bBV{\u001e\u0012i\u0018D\u0010\u0003X@\u0004Hv%I`\u0012Dlb\u001anCA)\u001b\u001bnC\u0010\u0010";
        objectArray[71] = "{w\u0001Y3;p|[KX(,ku[\u001a<&quZ\".0\u0017VJh?:)N\u0019c A";
        objectArray[72] = "\u00044Cl-[\u0007u\u001dj\u001cD\u00044\"\u0010uD\u0003/\r|'Y\u0003xs)a\u0007\nx\u0013 %^\u0015H";
        objectArray[73] = "\u0007*&<[\u0019\rhqg>\u0003\u0019[|n[\u000f\u0004jXd@\u000f\u0018{t\u0003XZ]oc3E\u0000\u000e\u0016qxT\u0005\u001cz#eTRb\u007fciY\u001c\u000e-~i\u000eb[z$m\u0007\u001bZz$<>";
        objectArray[74] = "V|\u0000\u0012^|S\u007fCI4mT}bLRn^~}DRn]lG-Q>\u0007>XV[|Pe=";
        objectArray[75] = "[\u0014H(\u0012\u001aUMThx\u0007\b\u000fFc\u0019\u0002\u0001\u0015YtxQ\u0005IRr\u0004Z\u000e\u0013@\u0019A\u0007Y\u001a\u0012`@\u0007YK+";
        objectArray[76] = "jS?h[}i\u0012anjvjS_\u0014\u0003bmHqxQ\u007fm\u001f\u000f";
        objectArray[77] = "\u001eUcwly\u0003\u000f0\u000e\u036fI\u0011\u00166ii%C\u000b6>";
        objectArray[78] = "i6\b|\u0013\u001060\u0010jx\u000f3t\tj\u0004ai6\b|\u0013\u001060\u0010jx\u001872\u0010a\u0004Z8`U\u0003EY0q\u0007r\u001a_(gl";
        objectArray[79] = ".(6UV03re,Mm)\u007fiP-i3znRA;.z9";
        objectArray[80] = "L\u0003EyN!B\tX:\"3RZWJX6PSInx2COAcM;E3\u0014bL6\u0012Q\u0014yM>(ZSoE!D\bNo\u0012_AHBb\\3\u0013UB5\"6SYO{NdNY\u0018\u0005K$BTVi\u00199B\u0003(<_gK\u0003H5\u001b>T3";
        objectArray[81] = "\u0013f\u0016K\u0013M\u000e<E2\u0274}HfMM\u0003\f\u0017`U[";
        objectArray[82] = "}<YPh\f`f\n)\u045f<\"hZG*E#hZ\u0016";
        objectArray[83] = "ME\u0016Ci'P\u001fE:izQ\u001c@^seF}\u0013Z/n@\u0001\u0018Qu|+";
        objectArray[84] = "\u0014\u001au;\u001b]\u001aCi{qWG\u0000wc\u0015MX\u0017\u00160\u0011\u0011S\u0011j;\u001aKAz";
        objectArray[85] = "l\u0013~6wUj\u0018/}\u0017\u00117\t\"G.\u0010n\u0001q''T7\u001eA";
        objectArray[86] = ";\u0005F!\u0015T0\u000e\u001c3~Gl\u00192#2O|\u000f\u001f5~Az\u000f\u001c&\u0012\u0013g\u000fKX";
        objectArray[87] = "Wm+I\u001f}\\fq[tn\u0000q_K/}\u0017lp_t<Uii[\u0005cSq\u007f0";
        objectArray[88] = "2\u0004\u001d4yz/^NM\u0558JmP\u001e#;3lP\u001er";
        objectArray[89] = "RHD_\u0002\u001eH\u001cQ\u001er\u001cE\u000fnJ\u000e\u000fI\u0015Z'OKL\f^V\u0010MT\u001a5\u0019\u0012\u0010\u0019\u0019D\u0017K\fYs";
        objectArray[90] = "Qt\n>\n&@e\u0007%2\"Pe\u0018N_zDg\u001f/Ox\u0002~d";
        objectArray[91] = "'p(1w\t:*{H\u00e59(3}/rUz.}x\fP:\"p6`\u0002'\"'H";
        objectArray[92] = "9;2^M0!h9A6o/<xOJi)QnGX~k3\u007fVUeS";
        objectArray[93] = "%9\u0005u_\u00178cV\fHJ8l@mMC\"sW\f\u001eG~xQp\u0015L$j:5H\u001b-8C4H\u001b|\u0001";
        objectArray[94] = "I\u0017!R)\u0012O\u001cp\u0019IA\u0013\u000fd\u007f8R\u001e\n\u001e\u00186R\u0013\\a_\"L\u0014f'OuDJ\u001f&Ou\u0015s";
        objectArray[95] = "\r\t}\\\u0001_\u0003Pa\u001ckUS\u000ec\t\u0007u^\u0013\u007f\u0004\u000fOA\u0004\u001eT\u0007\u0012]PgU\u0007\u0012\fi'\u0001W@\n\u0010&\u0001W\u00113";
        objectArray[96] = "`_FB[ihLP\u001b&t*}E\u0004ZdQ\tL@H,(\bL@\u0019\u0015";
        objectArray[97] = ":TqHp\u001ceRi^\u001b\u0017j\u0014q^p\u0000\u0007\u000e$\t}\ra\n+Rume]+Q{\u000baRpY\u001bP?\bj\\j\u000f9\u0010|7";
        objectArray[98] = ";\u001d|?\u001fz8\\\"9.e;\u001d\u001cCGe<\u00062/\u0015x<QLzS&5Q,s\u0017\u007f*a";
        objectArray[99] = "\rfDrkU\u001cwIiSW\b|lo#Ka>F>=\u000e\u0018?F>l7";
        objectArray[100] = "26\u0000\u0018a`/lSau=(HV\u0004wPi6[\u001eq!60C\b\u001a";
        objectArray[101] = "_5L-\u000f\u000fBo\u001fT\u000fREC\u0014?\tDTasm\u0018\u0003W4\nl\u0018\u0003\u0006\rJ)L\\\tmCm\u0015C9";
        objectArray[102] = "/\b\rGSU2R^>\u01d6ep\\\u000eP\u0011\u001cq\\\u000e\u0001";
        objectArray[103] = "W|\u0018@+PJ&K9\u0195`T<\\A9\\\u000f ]IPYL|D\t0P\b%[9";
        objectArray[104] = ".kd\\`~317%`#4\u0013:Iw#.SbI' q*cI'qHj&\u001dx~(cbDgN";
        objectArray[105] = "5.{\u0007uJ(t(~\u02a1z6n?\u0006gFmr>\u000e\u000e";
        objectArray[106] = "D\u001cQ]pfYF\u0002$j-n^\u0007Kd7DKn\u001dgjL\u001d\u0017\u001cgj\u001d$";
        objectArray[107] = "khIW\u0018fv2\u001a.\u02c5Vd+\u001cI\u001d:66\u001c\u001e";
        objectArray[108] = "}/?Vv\u001fq%\"\u0015\t]x(#DtB~H!Ae\u0019a'~\u0016{^\u0013q3\u0010j\u0016sxwIu&";
        objectArray[109] = "9'\u001a\u0004\tO$}I}\u001d\u0012#EH\u001b\u001e\u0012%r_}\u0016O2cI\u0003\u0018E/ %";
        objectArray[110] = "Y<rA4X\t55\u001c[N\u000bx\f\u0019cE\u0019o}Fe]\u000f\u00046DfX\rx=O<Jf";
        objectArray[111] = "`^\u0004WjF \u0011\u000f\u0017\fW\u007f\u001d\u0004\u0005\fDc\n\u0005\u0017`\u0016~\nRiu\u0016e\u001b\u000b\u00157N#^b";
        objectArray[112] = "\u001cu<+L\u0004\u0001/oR\u01854\u00136i5IXA+ib";
        objectArray[113] = "T\u0018\u0004.\b\u0005IBWW\u01ca5\u000eGU>IW\u000e\\T6";
        objectArray[114] = "%ldUw\u0017&-:SF\u001c%l\u0005)/\b\"w*E}\u0015\" T";
        objectArray[115] = "\u0017y\u0001IGNGpF\u0014(WA:\u007f\u0011\u0010SW*\u000eN\u0016KAAF@\u0014Y\u00118G@\u0014\b(";
        objectArray[116] = "q*;24Fz!a _U&6O0\u0015],.k\"9:r&:%fCs&:t_";
        objectArray[117] = "AO<\u00005\u0017ME!CJABT\u0012\u001f,BHW\b\u0017,G@E7~%S\u0012\u0017'\u0000 PQLM";
        objectArray[118] = "F+\u001b`\u0019\u0011[qH\u0019\t!Bp^v\u0010J\u001dqE\"bCCiKk\t\u001cBr\u001f\u0019";
        objectArray[119] = "\f\u007f\f,\u0012]\u0011%_U\u01f2m\u0003<Y2\u0017\u0001Q!Ye";
        objectArray[120] = "9\r\u000b\u0003\u001dD?\u0006ZH}\u0019d\u0001O\u001f6\u0018b\u0017W\u001f\u0011|j\u0007^\u0015\u0003\u00108\u001a^B}\u0015x\u0016S\f\u0011Ge\u0016\u0004r\u0018\fr\u0005TC\u0000\u001dh\u00114K\u0011@mEMJ\u0011@<|";
        objectArray[121] = "pIS\u0019\bivB\u0002Rh4-E\u0017\u00053:0_\b\f\u0005=JQ\u0017\u0002\u000f/&\u0003\n\u0002XQ#C\u0006\u000f\u0016=q^\u0006Xh81R\u000b\u0016\u0004j,R\\hQ=vVU\u0011P=v\u0007l";
        objectArray[122] = "<\u0014?Yqjl\u001dx\u0004\u001ezo@\u0019FyknV=M\u001e.;H>Woq=P(<tb3G|_ zl]A\u0005c+`\u001c!\f'r\u007f,";
        Object[] objectArray2 = objectArray;
        objectArray[123] = "\t\u000f8\u001c\n>\f\f{G`%\u0001\fh\u007f\u0007\u001c\u0001\n\u0005EX\u007f\u001f\t5X\u0002,fKx\u001b\u0003p\u0006B<B\u001c@";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Window.e(l, l2);
            object = v[n];
            try {
                if (!(object instanceof String)) break block2;
                Window.v[n] = clazz = Class.forName(w[n]);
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
        Field field = Window.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Window.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Window.e(l, l2);
        Object object = v[n];
        if (object instanceof String) {
            String string = w[n];
            int n2 = string.indexOf(8);
            Class clazz = Window.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Window.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Window.c(clazz3, string2, clazz2)) != null) {
                    Window.v[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Window.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Window.v[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Window.f(1440881433141960L, 0L);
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
        Method method = Window.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Window.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Window.e(l, l2);
        Object object = v[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = w[n];
                int n3 = string2.indexOf(8);
                clazz3 = Window.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Window.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Window.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Window.v[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Window.f(1440881433141960L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Window.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Window.v[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Window.f(1440881433141960L, 0L);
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
            if (c == '\u00e0' || c == '\u00f2' || c == 'e' || c == '\u00ed') {
                field = Window.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Window.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'J' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00aa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Window.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/window/Window" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Window.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Window.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

