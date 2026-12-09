/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.api.ui;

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
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ElementHandlerBase<T extends ElementBase>
implements Globals,
IRenderable2D,
IDraggable,
IScrollable,
ITypeable,
ITickable,
JsonSerializable {
    private final boolean field557;
    public boolean positionsInitialized;
    private static String[] invoke116;
    private static final long a;
    private static final String[] g;
    private static final String[] h;
    private static final Map i;
    private static final Object[] n;
    private static final String[] o;

// [decompilation] body replaced: obfuscated control flow
    public boolean consumeMouseScroll(double var1_1, double var3_2, double var5_3) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Override
    public void render(RenderContext renderContext, double d, double d2) {
        block4: {
            boolean bl;
            long l;
            block6: {
                block5: {
                    l = a ^ 0x6111E83258BEL;
                    ElementHandlerBase elementHandlerBase = this;
                    CallSite callSite = ElementHandlerBase.d("L", (long)-6246578231116949190L, (long)l);
                    CallSite callSite2 = ElementHandlerBase.d("\u00a4", (Object)renderContext, (long)-6250504221377467614L, (long)l);
                    CallSite callSite3 = ElementHandlerBase.d("\u00a4", (Object)elementHandlerBase, (long)-6250290390175494567L, (long)l);
                    ElementHandlerBase.d("\u00a4", (Object)callSite2, (long)-6249336047166766140L, (long)l);
                    ElementHandlerBase.d("\u00a4", (Object)callSite2, (float)0.0f, (float)0.0f, (long)-6249086617060540075L, (long)l);
                    CallSite callSite4 = callSite3;
                    ElementHandlerBase.d("\u00a4", (Object)callSite2, (float)callSite4, (float)callSite4, (long)-6248940926474146861L, (long)l);
                    ElementHandlerBase.d("\u00a4", (Object)elementHandlerBase, (Object)renderContext, (double)(d /= (double)callSite3), (double)(d2 /= (double)callSite3), (long)-6247490998884241634L, (long)l);
                    ElementHandlerBase.d("\u00a4", (Object)callSite2, (long)-6247661950242537138L, (long)l);
                    CallSite callSite5 = callSite;
                    try {
                        try {
                            if (callSite5 != null) break block4;
                            if (ElementHandlerBase.d("L", (long)-6250700418694825900L, (long)l) == false) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)ElementHandlerBase.d("L", (Object)class_1512, (long)-6242655808373196519L, (long)l);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)ElementHandlerBase.d("L", (Object)class_1513, (long)-6242655808373196519L, (long)l);
                    }
                }
                bl = true;
            }
            ElementHandlerBase.d("L", (boolean)bl, (long)-6242898347113756156L, (long)l);
        }
    }

    public float getScale() {
        long l = a ^ 0x3AC3CCEE9AEBL;
        try {
            if (this.field557) {
                return 1.0f;
            }
        }
        catch (class_151 class_1512) {
            throw ElementHandlerBase.b(class_1512);
        }
        return 2.0f / (float)Globals.mc.method_22683().method_4495();
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        ElementHandlerBase elementHandlerBase;
        long l = a ^ 0x58755EA0288CL;
        ElementHandlerBase elementHandlerBase2 = elementHandlerBase = this;
        float f = elementHandlerBase2.getScale();
        return elementHandlerBase2.consumeMouseClick(d /= (double)f, d2 /= (double)f, n);
    }

    public boolean consumeElementMouseScroll(T object, double d, double d2, double d3) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x3E93639E246DL;
                String string = ElementBase.decrypt8();
                ElementHandlerBase elementHandlerBase = elementHandlerBase2;
                ElementHandlerBase<T> elementHandlerBase2 = object;
                object = elementHandlerBase;
                try {
                    try {
                        bl = elementHandlerBase2 instanceof IScrollable;
                        if (string == null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ElementHandlerBase.b(class_1512);
                    }
                    return ((IScrollable)elementHandlerBase2).mouseScrolled(d, d2, d3);
                }
                catch (class_151 class_1513) {
                    throw ElementHandlerBase.b(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    private /* synthetic */ void lambda$deserialize$0(JsonObject jsonObject, ElementBase object) {
        block5: {
            long l = a ^ 0x72C4C420272CL;
            String string = ElementBase.decrypt8();
            ElementHandlerBase elementHandlerBase = object2;
            Object object2 = object;
            object = elementHandlerBase;
            try {
                boolean bl;
                try {
                    bl = object2 instanceof JsonSerializable;
                    if (string != null && bl) {
                    }
                    break block5;
                }
                catch (class_151 class_1512) {
                    throw ElementHandlerBase.b(class_1512);
                }
                bl = ((JsonSerializable)object2).deserialize(jsonObject);
                ((ElementHandlerBase)object).moveElementToTop((ElementBase)object2);
            }
            catch (class_151 class_1513) {
                throw ElementHandlerBase.b(class_1513);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean deserialize(JsonElement object) {
        boolean bl;
        block12: {
            long l = a ^ 0x1EF81729A401L;
            String string = ElementBase.decrypt8();
            ElementHandlerBase elementHandlerBase = object2;
            Object object2 = object;
            object = elementHandlerBase;
            Object object3 = object2 = object2.getAsJsonArray().iterator();
            while (object3.hasNext()) {
                String string2;
                JsonObject jsonObject;
                JsonElement jsonElement;
                block14: {
                    block15: {
                        JsonElement jsonElement2;
                        block11: {
                            block13: {
                                jsonElement2 = (JsonElement)object2.next();
                                try {
                                    try {
                                        try {
                                            if (string == null) break block11;
                                            bl = jsonElement2.isJsonObject();
                                            if (string == null) break block12;
                                        }
                                        catch (class_151 class_1512) {
                                            throw ElementHandlerBase.b(class_1512);
                                        }
                                        if (bl) break block13;
                                    }
                                    catch (class_151 class_1513) {
                                        throw ElementHandlerBase.b(class_1513);
                                    }
                                    object3 = object2;
                                    continue;
                                }
                                catch (class_151 class_1514) {
                                    throw ElementHandlerBase.b(class_1514);
                                }
                            }
                            jsonElement2 = jsonElement;
                        }
                        jsonElement = jsonElement2.getAsJsonObject();
                        jsonObject = jsonElement;
                        try {
                            try {
                                long unused0 = 0x411490F2EFB45E02L ^ l;
                                string2 = "jfib";
                                if (string == null) break block14;
                                if (jsonObject.has(string2)) break block15;
                            }
                            catch (class_151 class_1515) {
                                throw ElementHandlerBase.b(class_1515);
                            }
                            object3 = object2;
                            continue;
                        }
                        catch (class_151 class_1516) {
                            throw ElementHandlerBase.b(class_1516);
                        }
                    }
                    jsonObject = jsonElement;
                    long unused1 = 0x84DFA84B3A95065L ^ l;
                    string2 = "name";
                }
                String string3 = jsonObject.get(string2).getAsString();
                ((ElementHandlerBase)object).getElement(string3).ifPresentOrElse(arg_0 -> ((ElementHandlerBase)object).lambda$deserialize$0((JsonObject)jsonElement, arg_0), (Runnable)((Object)((Consumer)((Object)((Runnable)() -> {})))));
                object3 = object2;
            }
            ((ElementHandlerBase)object).positionsInitialized = 2 ^ 3;
            bl = (3 >> 1) != 0;
        }
        return bl;
    }

    public boolean isElementHovered(T object, double d, double d2) {
        double d3;
        block32: {
            block33: {
                double d4;
                double d5;
                double d6;
                double d7;
                String string;
                block31: {
                    ElementHandlerBase<T> elementHandlerBase;
                    block29: {
                        block30: {
                            double d8;
                            block34: {
                                ElementHandlerBase<T> elementHandlerBase2;
                                block27: {
                                    block28: {
                                        long l = a ^ 0x5D76D434F6D0L;
                                        string = ElementBase.decrypt8();
                                        ElementHandlerBase elementHandlerBase3 = elementHandlerBase4;
                                        ElementHandlerBase<T> elementHandlerBase4 = object;
                                        object = elementHandlerBase3;
                                        ElementHandlerBase<T> elementHandlerBase5 = elementHandlerBase4;
                                        elementHandlerBase2 = elementHandlerBase5;
                                        d7 = ((ElementBase)((Object)elementHandlerBase5)).getX();
                                        d6 = ((ElementBase)((Object)elementHandlerBase5)).getY();
                                        try {
                                            if (string == null) break block27;
                                            if (!(elementHandlerBase2 instanceof ScaledElementBase)) break block28;
                                        }
                                        catch (class_151 class_1512) {
                                            throw ElementHandlerBase.b(class_1512);
                                        }
                                        ScaledElementBase scaledElementBase = (ScaledElementBase)((Object)elementHandlerBase4);
                                        d8 = scaledElementBase.getScaledWidth();
                                        break block34;
                                    }
                                    elementHandlerBase2 = elementHandlerBase4;
                                }
                                d8 = ((ElementBase)((Object)elementHandlerBase2)).getWidth();
                            }
                            d5 = d8;
                            try {
                                try {
                                    elementHandlerBase = elementHandlerBase4;
                                    if (string == null) break block29;
                                    if (elementHandlerBase instanceof ScaledElementBase) {
                                    }
                                    break block30;
                                }
                                catch (class_151 class_1513) {
                                    throw ElementHandlerBase.b(class_1513);
                                }
                                d4 = ((ScaledElementBase)((Object)elementHandlerBase4)).getScaledHeight();
                                break block31;
                            }
                            catch (class_151 class_1514) {
                                throw ElementHandlerBase.b(class_1514);
                            }
                        }
                        elementHandlerBase = elementHandlerBase4;
                    }
                    d4 = ((ElementBase)((Object)elementHandlerBase)).getHeight();
                }
                double d9 = d4;
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                d3 = d == d7 ? 0 : (d > d7 ? 1 : -1);
                                                if (string == null) break block32;
                                                if (d3 < 0) break block33;
                                            }
                                            catch (class_151 class_1515) {
                                                throw ElementHandlerBase.b(class_1515);
                                            }
                                            double d10 = d - (d7 + d5);
                                            d3 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                                            if (string == null) break block32;
                                        }
                                        catch (class_151 class_1516) {
                                            throw ElementHandlerBase.b(class_1516);
                                        }
                                        if (d3 > 0) break block33;
                                    }
                                    catch (class_151 class_1517) {
                                        throw ElementHandlerBase.b(class_1517);
                                    }
                                    d3 = d2 == d6 ? 0 : (d2 > d6 ? 1 : -1);
                                    if (string == null) break block32;
                                }
                                catch (class_151 class_1518) {
                                    throw ElementHandlerBase.b(class_1518);
                                }
                                if (d3 < 0) break block33;
                            }
                            catch (class_151 class_1519) {
                                throw ElementHandlerBase.b(class_1519);
                            }
                            double d11 = d2 - (d6 + d9);
                            d3 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                            if (string == null) break block32;
                        }
                        catch (class_151 class_15110) {
                            throw ElementHandlerBase.b(class_15110);
                        }
                        if (d3 <= 0) {
                        }
                        break block33;
                    }
                    catch (class_151 class_15111) {
                        throw ElementHandlerBase.b(class_15111);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_15112) {
                    throw ElementHandlerBase.b(class_15112);
                }
            }
            d3 = 0.0;
        }
        try {
            if (!Setting.string87()) {
                ElementBase.string142("OAO35");
            }
        }
        catch (class_151 class_15113) {
            throw ElementHandlerBase.b(class_15113);
        }
        return (boolean)d3;
    }

    public abstract void moveElementToTop(T var1);

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void renderElement(T object, RenderContext renderContext, double d, double d2) {
        block5: {
            long l;
            block4: {
                l = a ^ 0x4C2A47C75A00L;
                CallSite callSite = ElementHandlerBase.d("L", (long)-6056885156400915580L, (long)l);
                var0_1 = var1_2;
                ElementHandlerBase elementHandlerBase = this;
                try {
                    try {
                        v0 = var0_1;
                        if (callSite == null) break block4;
                        if (!(v0 instanceof IRenderable2D)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)ElementHandlerBase.d("L", (Object)class_1512, (long)-6060846030376141913L, (long)l);
                    }
                    v0 = var0_1;
                }
                catch (class_151 class_1513) {
                    throw (Throwable)ElementHandlerBase.d("L", (Object)class_1513, (long)-6060846030376141913L, (long)l);
                }
            }
            IRenderable2D iRenderable2D = (IRenderable2D)v0;
            CallSite callSite = ElementHandlerBase.d("\u00a4", (Object)var2_4, (long)-6052958032268990052L, (long)l);
            ElementHandlerBase.d("\u00a4", (Object)callSite, (long)-6054024538161561222L, (long)l);
            ElementHandlerBase.d("\u00a4", (Object)callSite, (float)((float)ElementHandlerBase.d("\u00a4", (Object)var0_1, (long)-6054885338994466992L, (long)l)), (float)((float)ElementHandlerBase.d("\u00a4", (Object)var0_1, (long)-6056431044738648088L, (long)l)), (long)-6054836883861502997L, (long)l);
            iRenderable2D.render(var2_4, var3_5, var5_6);
            ElementHandlerBase.d("\u00a4", (Object)callSite, (long)-6055663964499164176L, (long)l);
            return;
        }
    }

    public boolean consumeElementCharTyped(T object, char c) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x1AB211D9DD48L;
                String string = ElementBase.decrypt8();
                ElementHandlerBase elementHandlerBase = elementHandlerBase2;
                ElementHandlerBase<T> elementHandlerBase2 = object;
                object = elementHandlerBase;
                try {
                    try {
                        bl = elementHandlerBase2 instanceof ITypeable;
                        if (string == null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ElementHandlerBase.b(class_1512);
                    }
                    return ((ITypeable)elementHandlerBase2).charTyped(c);
                }
                catch (class_151 class_1513) {
                    throw ElementHandlerBase.b(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        ElementHandlerBase elementHandlerBase;
        long l = a ^ 0x4BED34A03893L;
        ElementHandlerBase elementHandlerBase2 = elementHandlerBase = this;
        float f = elementHandlerBase2.getScale();
        return elementHandlerBase2.consumeMouseScroll(d /= (double)f, d2 /= (double)f, d3);
    }

    public boolean isEnabled(T object) {
        boolean bl;
        block22: {
            block23: {
                String string;
                block20: {
                    block21: {
                        long l = a ^ 0x2506D1B358A3L;
                        string = ElementBase.decrypt8();
                        ElementHandlerBase elementHandlerBase = elementHandlerBase2;
                        ElementHandlerBase<T> elementHandlerBase2 = object;
                        object = elementHandlerBase;
                        try {
                            try {
                                try {
                                    try {
                                        bl = elementHandlerBase2 instanceof IToggleable;
                                        if (string == null) break block20;
                                        if (bl) {
                                        }
                                        break block21;
                                    }
                                    catch (class_151 class_1512) {
                                        throw ElementHandlerBase.b(class_1512);
                                    }
                                    bl = ((IToggleable)((Object)elementHandlerBase2)).isToggled();
                                    if (string == null) break block20;
                                }
                                catch (class_151 class_1513) {
                                    throw ElementHandlerBase.b(class_1513);
                                }
                                if (!bl) {
                                }
                                break block21;
                            }
                            catch (class_151 class_1514) {
                                throw ElementHandlerBase.b(class_1514);
                            }
                            return (3 & 4) != 0;
                        }
                        catch (class_151 class_1515) {
                            throw ElementHandlerBase.b(class_1515);
                        }
                    }
                    bl = elementHandlerBase2 instanceof IHideable;
                }
                try {
                    try {
                        try {
                            try {
                                if (string == null) break block22;
                                if (bl) {
                                }
                                break block23;
                            }
                            catch (class_151 class_1516) {
                                throw ElementHandlerBase.b(class_1516);
                            }
                            bl = ((IHideable)((Object)elementHandlerBase2)).isHidden();
                            if (string == null) break block22;
                        }
                        catch (class_151 class_1517) {
                            throw ElementHandlerBase.b(class_1517);
                        }
                        if (bl) {
                        }
                        break block23;
                    }
                    catch (class_151 class_1518) {
                        throw ElementHandlerBase.b(class_1518);
                    }
                    return (5 >> 3) != 0;
                }
                catch (class_151 class_1519) {
                    throw ElementHandlerBase.b(class_1519);
                }
            }
            bl = true;
        }
        return bl;
    }

    @Override
    public void mouseMoved(double d, double d2) {
        ElementHandlerBase elementHandlerBase;
        long l = a ^ 0x2B430785E369L;
        ElementHandlerBase elementHandlerBase2 = elementHandlerBase = this;
        float f = elementHandlerBase2.getScale();
        elementHandlerBase2.consumeMouseMove(d /= (double)f, d2 /= (double)f);
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public boolean keyTyped(int var1_1, int var2_2, int var3_3) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Override
    public JsonElement serialize() {
        long l = a ^ 0x5D46ABCC107CL;
        ElementHandlerBase elementHandlerBase = jsonSerializable;
        JsonArray jsonArray = new JsonArray();
        Iterator<T> iterator = elementHandlerBase.getElements().iterator();
        String string = ElementBase.decrypt8();
        block2: while (true) {
            boolean bl = iterator.hasNext();
            while (bl) {
                Object object;
                block4: {
                    object = (ElementBase)iterator.next();
                    try {
                        if (string == null) break block4;
                        if (!(object instanceof JsonSerializable)) continue block2;
                    }
                    catch (class_151 class_1512) {
                        throw ElementHandlerBase.b(class_1512);
                    }
                    object = jsonSerializable;
                }
                JsonSerializable jsonSerializable = (JsonSerializable)object;
                bl = jsonSerializable.shouldSerialize((5 >> 3) != 0);
                if (string == null) continue;
                if (!bl) continue block2;
                jsonArray.add((JsonElement)jsonSerializable.serialize());
                if (string == null) break block2;
                continue block2;
            }
            break;
        }
        return jsonArray;
    }

    public boolean consumeElementMouseRelease(T object, double d, double d2, int n) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x5EB8DB534DAL;
                String string = ElementBase.decrypt8();
                ElementHandlerBase elementHandlerBase = elementHandlerBase2;
                ElementHandlerBase<T> elementHandlerBase2 = object;
                object = elementHandlerBase;
                try {
                    try {
                        bl = elementHandlerBase2 instanceof IClickable;
                        if (string == null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ElementHandlerBase.b(class_1512);
                    }
                    ((IClickable)elementHandlerBase2).mouseReleased(d, d2, n);
                }
                catch (class_151 class_1513) {
                    throw ElementHandlerBase.b(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    public boolean consumeElementMouseMove(T object, double d, double d2) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x7359C08F7C42L;
                String string = ElementBase.decrypt8();
                ElementHandlerBase elementHandlerBase = elementHandlerBase2;
                ElementHandlerBase<T> elementHandlerBase2 = object;
                object = elementHandlerBase;
                try {
                    try {
                        bl = elementHandlerBase2 instanceof IDraggable;
                        if (string == null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ElementHandlerBase.b(class_1512);
                    }
                    ((IDraggable)elementHandlerBase2).mouseMoved(d, d2);
                }
                catch (class_151 class_1513) {
                    throw ElementHandlerBase.b(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

// [decompilation] body replaced: obfuscated control flow
    public boolean consumeMouseClick(double var1_1, double var3_2, int var5_3) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public void consumeMouseMove(double var1_1, double var3_2) {
        var5_3 = ElementHandlerBase.a ^ 73065654739737L;
        var9_4 = this;
        var8_5 = ElementHandlerBase.d("\u00a4", (Object)ElementHandlerBase.d("\u00a4", (Object)var9_4, (long)-7860660175654618197L, (long)var5_3), (long)-7855692314874484589L, (long)var5_3);
        var7_6 = ElementHandlerBase.d("L", (long)-7860873360337460579L, (long)var5_3);
        do lbl1000:
        // 3 sources

        {
            block10: {
                block11: {
                    v0 = var8_5;
                    while (ElementHandlerBase.d("\u00a4", (Object)v0, (long)-7860993444224737489L, (long)var5_3) != false) {
                        try {
                            try {
                                v1 /* !! */  = ElementHandlerBase.d("\u00a4", (Object)var9_4, (Object)this, (long)-7859342855169025591L, (long)var5_3);
                                if (var7_6 == null) break block10;
                                if (v1 /* !! */  != false) break block11;
                            }
                            catch (class_151 v2) {
                                throw (Throwable)ElementHandlerBase.d("L", (Object)v2, (long)-7855822581105573186L, (long)var5_3);
                            }
                            v0 = var8_5;
                        }
                        catch (class_151 v3) {
                            throw (Throwable)ElementHandlerBase.d("L", (Object)v3, (long)-7855822581105573186L, (long)var5_3);
                        }
                    }
                    return;
                }
                v1 /* !! */  = (CallSite)(this instanceof IDraggable);
            }
            try {
                if (var7_6 == null) continue;
                if (v1 /* !! */  == false) {}
            }
            catch (class_151 v4) {
                throw (Throwable)ElementHandlerBase.d("L", (Object)v4, (long)-7855822581105573186L, (long)var5_3);
            }
            v1 /* !! */  = ElementHandlerBase.d("\u00a4", (Object)var9_4, (Object)this, (double)var1_1, (double)var3_2, (long)-7862511664008919839L, (long)var5_3);
        } while (v1 /* !! */  == false);
        try {
            if (var7_6 == null) return;
            return;
        }
        catch (class_151 v5) {
            throw (Throwable)ElementHandlerBase.d("L", (Object)v5, (long)-7855822581105573186L, (long)var5_3);
        }
    }

    public void consumeMouseRelease(double d, double d2, int n) {
        long l = a ^ 0x293185D42CF5L;
        ElementHandlerBase elementHandlerBase = elementBase;
        CallSite callSite = ElementHandlerBase.d("\u00a4", (Object)ElementHandlerBase.d("\u00a4", (Object)elementHandlerBase, (long)-2520546338400455609L, (long)l), (long)-2515662574459902081L, (long)l);
        CallSite callSite2 = ElementHandlerBase.d("L", (long)-2520614937320985231L, (long)l);
        while (ElementHandlerBase.d("\u00a4", (Object)callSite, (long)-2520802622131269437L, (long)l) != false) {
            Object object;
            block3: {
                ElementBase elementBase = (ElementBase)((Object)ElementHandlerBase.d("\u00a4", (Object)callSite, (long)-2521199077591986475L, (long)l));
                try {
                    object = elementBase instanceof IClickable;
                    if (callSite2 == null) break block3;
                    if (!object) continue;
                }
                catch (class_151 class_1512) {
                    throw (Throwable)ElementHandlerBase.d("L", (Object)class_1512, (long)-2515566337791324846L, (long)l);
                }
                IClickable unused0 = (IClickable)((Object)elementBase);
                object = ElementHandlerBase.d("\u00a4", (Object)elementHandlerBase, (Object)elementBase, (double)d, (double)d2, (int)n, (long)-2517951272417778859L, (long)l);
            }
            if (!object || callSite2 == null) continue;
            return;
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public boolean isHovered(double var1_1, double var3_2) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public Optional<T> getElement(String var1_1) {
        block2: {
            var2_2 = ElementHandlerBase.a ^ 93583829773706L;
            var6_3 = this;
            var5_4 = var6_3.getElements().iterator();
            var4_5 = ElementBase.decrypt8();
            block0: while (true) {
lbl14:
                // 2 sources

                if (!var5_4.hasNext()) break block2;
                v0 /* !! */  = var5_4.next();
                do {
                    block3: {
                        v1 = this instanceof INamed;
                        if (var4_5 == null) break block3;
                        if (!v1) {}
                        v1 = ((INamed)this).getName().equalsIgnoreCase(var1_1);
                    }
                    if (!v1) continue block0;
                    v0 /* !! */  = Optional.of(this);
                } while (var4_5 == null);
                break;
            }
            return v0 /* !! */ ;
        }
        return Optional.empty();
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public boolean charTyped(char var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public boolean consumeElementMouseClick(T object, double d, double d2, int n) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x2472FF1ECA98L;
                String string = ElementBase.decrypt8();
                ElementHandlerBase elementHandlerBase = elementHandlerBase2;
                ElementHandlerBase<T> elementHandlerBase2 = object;
                object = elementHandlerBase;
                try {
                    try {
                        bl = elementHandlerBase2 instanceof IClickable;
                        if (string == null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ElementHandlerBase.b(class_1512);
                    }
                    return ((IClickable)elementHandlerBase2).mouseClicked(d, d2, n);
                }
                catch (class_151 class_1513) {
                    throw ElementHandlerBase.b(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    public boolean consumeElementKeyTyped(T object, int n, int n2, int n3) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0xD02E3A9D24BL;
                String string = ElementBase.decrypt8();
                ElementHandlerBase elementHandlerBase = elementHandlerBase2;
                ElementHandlerBase<T> elementHandlerBase2 = object;
                object = elementHandlerBase;
                try {
                    try {
                        bl = elementHandlerBase2 instanceof ITypeable;
                        if (string == null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ElementHandlerBase.b(class_1512);
                    }
                    return ((ITypeable)elementHandlerBase2).keyTyped(n, n2, n3);
                }
                catch (class_151 class_1513) {
                    throw ElementHandlerBase.b(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    public abstract void initialize();

    public void renderElements(RenderContext renderContext, double d, double d2) {
        CallSite callSite;
        CallSite callSite2;
        long l;
        block14: {
            l = a ^ 0x5D28380588A9L;
            CallSite callSite3 = ElementHandlerBase.d("L", (long)8743894841561303341L, (long)l);
            ElementHandlerBase elementHandlerBase = this;
            callSite2 = elementHandlerBase.getRenderer();
            CallSite callSite4 = callSite2.isBuilding();
            try {
                if (callSite4 == false) {
                    callSite2.begin(ElementHandlerBase.d("\u00a4", (Object)renderContext, (long)8739304686256462138L, (long)l), elementHandlerBase.getFontRenderer());
                }
            }
            catch (class_151 class_1512) {
                throw (Throwable)ElementHandlerBase.d("L", (Object)class_1512, (long)8739971371055261966L, (long)l);
            }
            Object object = this = ElementHandlerBase.d("\u00a4", (Object)ElementHandlerBase.d("\u00a4", (Object)elementHandlerBase, (long)8744104178632822811L, (long)l), (long)8740051112901673763L, (long)l);
            while (ElementHandlerBase.d("\u00a4", (Object)object, (long)8743803853929952415L, (long)l) != false) {
                ElementBase elementBase;
                ElementHandlerBase elementHandlerBase2;
                block13: {
                    ElementBase elementBase2;
                    block15: {
                        elementBase2 = (ElementBase)((Object)ElementHandlerBase.d("\u00a4", (Object)this, (long)8745588958144490121L, (long)l));
                        try {
                            try {
                                try {
                                    elementHandlerBase2 = elementHandlerBase;
                                    elementBase = elementBase2;
                                    if (callSite3 == null) break block13;
                                    callSite = ElementHandlerBase.d("\u00a4", (Object)elementHandlerBase2, (Object)elementBase, (long)8745460561170772601L, (long)l);
                                    if (callSite3 == null) break block14;
                                }
                                catch (class_151 class_1513) {
                                    throw (Throwable)ElementHandlerBase.d("L", (Object)class_1513, (long)8739971371055261966L, (long)l);
                                }
                                if (callSite != false) break block15;
                            }
                            catch (class_151 class_1514) {
                                throw (Throwable)ElementHandlerBase.d("L", (Object)class_1514, (long)8739971371055261966L, (long)l);
                            }
                            object = this;
                            continue;
                        }
                        catch (class_151 class_1515) {
                            throw (Throwable)ElementHandlerBase.d("L", (Object)class_1515, (long)8739971371055261966L, (long)l);
                        }
                    }
                    elementHandlerBase2 = elementHandlerBase;
                    elementBase = elementBase2;
                }
                ElementHandlerBase.d("\u00a4", (Object)elementHandlerBase2, (Object)elementBase, (Object)renderContext, (double)d, (double)d2, (long)8743410022616421111L, (long)l);
                object = this;
            }
            callSite = callSite4;
        }
        try {
            if (callSite == false) {
                callSite2.end();
            }
        }
        catch (class_151 class_1516) {
            throw (Throwable)ElementHandlerBase.d("L", (Object)class_1516, (long)8739971371055261966L, (long)l);
        }
    }

    @Override
    public void tick() {
        long l = a ^ 0x1327E5CF10AL;
        ElementHandlerBase elementHandlerBase = elementBase2;
        Iterator<T> iterator = elementHandlerBase.getElements().iterator();
        String string = ElementBase.decrypt8();
        block6: while (true) {
            ElementBase elementBase;
            block9: {
                boolean bl;
                block8: {
                    Iterator<T> iterator2 = iterator;
                    while (true) {
                        if (!iterator2.hasNext()) break block6;
                        ElementBase elementBase2 = (ElementBase)iterator.next();
                        try {
                            try {
                                bl = elementHandlerBase.isEnabled((ElementBase)elementBase2);
                                if (string == null) break block8;
                                if (bl) break;
                            }
                            catch (class_151 class_1512) {
                                throw ElementHandlerBase.b(class_1512);
                            }
                            iterator2 = iterator;
                        }
                        catch (class_151 class_1513) {
                            throw ElementHandlerBase.b(class_1513);
                        }
                    }
                    try {
                        elementBase = elementBase2;
                        if (string == null) break block9;
                        bl = elementBase instanceof ITickable;
                    }
                    catch (class_151 class_1514) {
                        throw ElementHandlerBase.b(class_1514);
                    }
                }
                if (!bl) continue;
                elementBase = elementBase2;
            }
            ((ITickable)((Object)elementBase)).tick();
            if (string == null) break;
        }
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        ElementHandlerBase elementHandlerBase;
        long l = a ^ 0x5008E426C0F8L;
        ElementHandlerBase elementHandlerBase2 = elementHandlerBase = this;
        float f = elementHandlerBase2.getScale();
        elementHandlerBase2.consumeMouseRelease(d /= (double)f, d2 /= (double)f, n);
    }

    @Override
    public boolean shouldSerialize(boolean bl) {
        long l = a ^ 0x69E8D32C0142L;
        boolean bl2 = bl;
        ElementHandlerBase elementHandlerBase = this;
        return elementHandlerBase.positionsInitialized;
    }

    public abstract void setDefaultPositions();

    public ElementHandlerBase(boolean bl) {
        ElementHandlerBase elementHandlerBase;
        long l = a ^ 0xE414990DEAFL;
        boolean bl2 = bl;
        ElementHandlerBase elementHandlerBase2 = elementHandlerBase = this;
        elementHandlerBase2.positionsInitialized = (3 >> 2) != 0;
        elementHandlerBase2.field557 = bl2;
    }

    public abstract List<T> getElements();

    public static void string152(String[] stringArray) {
        invoke116 = stringArray;
    }

    public static String[] invoke2() {
        return invoke116;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-8146349946877630030L, -1942525102147002264L, MethodHandles.lookup().lookupClass()).a(168819392490092L);
        long l = a ^ 0x25E3FA1248CCL;
        n = new Object[128];
        o = new String[128];
        ElementHandlerBase.b();
        i = new HashMap(13);
        ElementHandlerBase.d("L", null, (long)-5102036464410766934L, (long)l);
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
        String string = "\u00b9\u0012\u00d8a\u0088\u00b0\u00a7k\n\u0001i\u00a8;$\u0090\u00ec\u0010\u0080(\u001ak$\u00d5v\u00b7(t[\u00aa~\u0098-e";
        int n2 = "\u00b9\u0012\u00d8a\u0088\u00b0\u00a7k\n\u0001i\u00a8;$\u0090\u00ec\u0010\u0080(\u001ak$\u00d5v\u00b7(t[\u00aa~\u0098-e".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ElementHandlerBase.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                g = stringArray;
                h = new String[2];
                break;
            }
            n3 = string.charAt(n4);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1C6C;
        if (h[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/api/ui/ElementHandlerBase", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = g[n2].getBytes("ISO-8859-1");
            ElementHandlerBase.h[n2] = ElementHandlerBase.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ElementHandlerBase.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/ui/ElementHandlerBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (o[n3] != null) {
            return n3;
        }
        Object object = ElementHandlerBase.n[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 61;
            case 1 -> 4;
            case 2 -> 10;
            case 3 -> 36;
            case 4 -> 1;
            case 5 -> 16;
            case 6 -> 51;
            case 7 -> 21;
            case 8 -> 8;
            case 9 -> 6;
            case 10 -> 45;
            case 11 -> 20;
            case 12 -> 62;
            case 13 -> 42;
            case 14 -> 3;
            case 15 -> 40;
            case 16 -> 23;
            case 17 -> 34;
            case 18 -> 47;
            case 19 -> 48;
            case 20 -> 11;
            case 21 -> 28;
            case 22 -> 37;
            case 23 -> 0;
            case 24 -> 53;
            case 25 -> 5;
            case 26 -> 12;
            case 27 -> 7;
            case 28 -> 30;
            case 29 -> 50;
            case 30 -> 46;
            case 31 -> 35;
            case 32 -> 25;
            case 33 -> 22;
            case 34 -> 33;
            case 35 -> 32;
            case 36 -> 31;
            case 37 -> 57;
            case 38 -> 49;
            case 39 -> 41;
            case 40 -> 24;
            case 41 -> 43;
            case 42 -> 38;
            case 43 -> 55;
            case 44 -> 58;
            case 45 -> 26;
            case 46 -> 27;
            case 47 -> 52;
            case 48 -> 19;
            case 49 -> 17;
            case 50 -> 54;
            case 51 -> 63;
            case 52 -> 59;
            case 53 -> 60;
            case 54 -> 29;
            case 55 -> 9;
            case 56 -> 56;
            case 57 -> 15;
            case 58 -> 44;
            case 59 -> 18;
            case 60 -> 14;
            case 61 -> 13;
            case 62 -> 39;
            default -> 2;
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
        ElementHandlerBase.o[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = n;
        n[0] = "32x\u0010\u001f\u0016/(zL\u0005\u0002?+1]\u0001\n9.k\u0010\f\u00135njWC&0%r[\u0003\u0017\u0014!qZ\u0001\u0006.\u0002~M\b";
        objectArray[1] = Float.TYPE;
        ElementHandlerBase.o[1] = "java/lang/Float";
        objectArray[2] = Double.TYPE;
        ElementHandlerBase.o[2] = "java/lang/Double";
        objectArray[3] = Boolean.TYPE;
        ElementHandlerBase.o[3] = "java/lang/Boolean";
        objectArray[4] = "%'%\u001fj>;/?P\b\"<2\u001a\n!9.2<\f";
        objectArray[5] = "\u0016 rE\u0015c\u001d/c\ntm\u0016$gP";
        objectArray[6] = "f8d\u0019\u0001vx0~Vcj\u007f-";
        objectArray[7] = Integer.TYPE;
        ElementHandlerBase.o[7] = "java/lang/Integer";
        objectArray[8] = "8\u0003iX!.$\u0019k\u0004;:4\u001a \u0015?22\u001fzX2+>_{\u001f}\u001e;\u0014c\u0013=/\u0015\u0010}\u0013";
        objectArray[9] = Void.TYPE;
        ElementHandlerBase.o[9] = "java/lang/Void";
        objectArray[10] = "+/Hk\tG+/_7\u0005H1d_)\u0005]6\u0015\rpU";
        objectArray[11] = "Xt\u0013T\u001biS{\u0002\u001bfq@|\u000bR";
        objectArray[12] = "]\u0001R\rT<A\u001bPQN(Q\u0018\u001b@I;W]\\MR,@\u0015T@C:\u001c:aZV,S\u0011YF";
        objectArray[13] = "l^>\u0006p\tpD<Zj\u001d`GwKm\u000ef\u00020Fv\u0019qJ8Kg\u000f-e\u001dZc\u001bdM;Dg";
        objectArray[14] = "\u00036o`':\u001f,m<=.\u000f/&-:=\tja !*\u001e\"i-0<B\r[-' \u0000(i,9*";
        objectArray[15] = "\u007f\u001e*\u0019\u0000\u0014c\u0004(E\u001a\u0000s\u0007cT\u001d\u0013uB$Y\u0006\u0004b\n,T\u0017\u0012>%\u000e[\u001b\u0002{\r/[\u0017";
        objectArray[16] = Character.TYPE;
        ElementHandlerBase.o[16] = "java/lang/Character";
        objectArray[17] = ">+lb\t] #v-n\\18{wHZ";
        objectArray[18] = "\u0016&e;ZM\u0016&rgVB\fmryVW\u000b\u001c %\u0003\u0015";
        objectArray[19] = "\u0003,\u0015Y4O\u0003,\u0002\u00058@\u0019g\u0002\u001b8U\u001e\u0016RFi";
        objectArray[20] = "J9[\u0014k-V#YHq9F \u0012Yu1@%H\u0014x(Le{Vv:D'O";
        objectArray[21] = ";-,\u0013g+'7.O}?74e^y711?\u0013t.=q9X{:1-etG;:;.Ot<8:yy";
        objectArray[22] = "\u00140n!F;\b*l}\\/\u0018)'lX'\u001e,}!U>\u0012l{jZ*\u001e0'Ff+\u0015&l}Q<I\u0006";
        objectArray[23] = "7Odu\u0019 7Os)\u0015/-\u0004s7\u0015:*u#hF";
        objectArray[24] = "72\u001eLF{+(\u001c\u0010\\o;+W\u0001Xg=.\rLU~1n\u000b\u0007Zj=2W\u0004[`,n0$[`,\u0012\u001c\fPk*%\u000b";
        objectArray[25] = "P7K<;xL-I`!l\\.\u0002q%dZ+X<(}Vk^w'iZ7\u0002@,c[ ^Q&cK Tf";
        objectArray[26] = "a)M*E`}3Ov_tm0\u0004gXgkuCjCp|=KgRf \u0012~mT~o9Fa";
        objectArray[27] = ";h\u001fnY09vV\rR+&s\u0000sKm2I\f!P4";
        objectArray[28] = "\u001f\u001f\u0013\u0003\u000f`\u0003\u0005\u0011_\u0015t\u0013\u0006ZN\u0012g\u0015C\u0007H\ta\u0019\u0003\u0013\u0003.p\u0004\u0019\u001dC\u001a";
        objectArray[29] = "\u0005N\u001e2^[\u0007PWQU@\u0018U\u0001/L\u0006\f";
        objectArray[30] = "ti8iVU\u0001I3fG\u001a|Q aNS\u0014";
        objectArray[31] = "~]\u0000m'[bG\u00021=OrDI :\\t\u0001\u000e-!KcI\u0006 0]?f)\"8Ku";
        objectArray[32] = "\u000b]S5\u001c-\u0015UIz}(\u0015UJ:S4";
        objectArray[33] = "\u0013*\u001676W\u001f\"\u0017|\u007f_\u0003*\u00157\u001bK\u001f+>u4U\u0015+\u000f";
        objectArray[34] = "y}X\u0000$JegZ\\>^ud\u0011M9Ms!V@\"Zdi^M3L8FwG2ZwmSK";
        objectArray[35] = "nT6rc.rN4.y:bM\u007f?~)d\b82e>s@0?t(/o\u00053v<mC0>}>";
        objectArray[36] = "e>`so2y$b/u&i')>r5obf3t*k8n2siK\"n0|3c#i";
        objectArray[37] = "50/[:\u000b98.\u0010s\u0003%0,[\u0017\u001791\u0003\u0007/\u0005/";
        objectArray[38] = "<]](t\b0U\\c=\u0000,]^(Y\u00140\\\u007fdy\u0002<F";
        objectArray[39] = "\u0002\u0016Wo\u000fq\u001c\u001eM Gq\u0006\u0014UgNjF4N`Rq\u0005\u0012S";
        objectArray[40] = "=\u0003Lt\u000eV6\f];rO9\f[wL_";
        objectArray[41] = "J\u007f~^8(Ve|\u0002\"<Ff7\u0013&4@cm^+-L#k\u0015$9@\u007f748<R@v\u0014/";
        objectArray[42] = "`|M-\u000eZ|fOq\u0014Nle\u0004`\u0013]j Yf\u000eFnbCy\u0019\u0001F]Oq\u0015NcgPb\u001eCj";
        objectArray[43] = "\u0014s/\bg'\bi-T}3\u0018jfEy;\u001eo<\bt\"\u0012/=O;\u0001\u0018`$Cq\u0017\u0017d%C{&9`;C";
        objectArray[44] = ">d\u00007F|\"~\u0002k\\h2}Iz[{48\u000ew@l#p\u0006zQz\u007f_/vBl#w\u0005uQ";
        objectArray[45] = "/j/\u00101<{vy\u0010W0/rI\u000513/t~\u0012W1\"1,W1:!~ah";
        objectArray[46] = "\u0011:l\u0002uTM&8A\u0011\u052e,u+\u0004j\u0000\u0015unC.1\u0012##\u0006wN\u0017t/\u001b\u0011";
        objectArray[47] = "\u0011#\u0014oo\u0013\u000e8\u0004t\n\u001c\u0005>jvu\u0005\u0004)\rr2D\fRTz{\r\u000f-Q-w\u0010i";
        objectArray[48] = "mx4!s\\f{{lLPnwjxLU>bj/#Eb&g\u001e,\u0002j}o},Gx&\u000b %K{~t%rGf\u0018";
        objectArray[49] = "B7&V`3I-\u007f\u000f\u001a7X58_{3Y\\/\u0002`9\u00133?^$4\"";
        objectArray[50] = "Y3\u001b\"\u0012\u0010\u001an\r\"y\t\u0004\"\u001a\u0018D\u001d\u0002)\u0016v\u0006\r]0w";
        objectArray[51] = ".KH\u0005Zy3@PV7y2HS[[Y?UOVSc B.\u0005\u0006y;]Q\u000f[:-/\u0014\u000eLk P\u001eS\u000f}R";
        objectArray[52] = "\b.\\&%`\fi\u001d.^h\u0000-e0\u001c|\n7k!<j\u0006-,2\"n\\=C.3:\u0004Q";
        objectArray[53] = "_<l={1B7tn\u00161N\"knr+Q5\n<f5Y#p`'*RX";
        objectArray[54] = "\u00150+5>\u000eM;8W*\n\u0015%'2, \u00173?:'\u001169',,&\u0017?14AP\u0003`&3$\f\u001f4eWx\u0016K4;:|SN$Zn:U\u0019?7j\u007fP\t^g8&\u0014\u00120%(y\rsdk,(\u001f\fn6o>m";
        objectArray[55] = "mL\u0003\n,xd\b\u0018\u0016Glc\b\u0001\u0001\u001cb~\u0012\u001e\b*e\u0004L\u0001T-hiHDQ=\t=\u000eB\u0006&d9KG\u0016G0\u007fM\u0010\r*4:H\u0000l}8\u007f\u001c\b\u0013we<\nz";
        objectArray[56] = "U\u0019mX\u007f\u001d\u0001\u0005;X\u0019\u0011U\u0001\u001fG\u007f\u0002b\u00107Lt\u0004U\u0007Q@!\u0017]\u00192@d\u0005\u0006}";
        objectArray[57] = "\u0000Y~\n\u0005.XRmh\u0011*\u0000Lr\r\u0017\u0000\u0002Zj\u0005\u001c1-Wf\u0012&<\u001eZchG=XKk\r\u001b!\f\b\u000f\u0002\u0015'\fR?\u0017\u001e*\u001975Y\u0001$\u0014H?\u0004B2f";
        objectArray[58] = "h\u0010\u0011G?%+M\u0007GT&(\u001e\u0007\u0014( .s\u0016F&(?I\u0014E1(T";
        objectArray[59] = "\u0006\t]RtF^\u0002N0a%_W\u001cU3C\u0003\u0001LZ\u000b\u001aPWI\bmF\u0006\u0007F0";
        objectArray[60] = "\u001dH\u001a\u0013n?\u0002QU\u0004\u0011/\u001dT\u0017\u0019\u0011'\u001c]\u0010\u0017l8\u0005\u0012\u0007h";
        objectArray[61] = "cF\u000b\u0013d';M\u0018qc#~I\u0006\u0010|\"~i\u001c\u0010g%lL\u001b\u0003v(\u0005\u0012K\nr6z\u0018\u0016Id";
        objectArray[62] = "\b\f\u0001\u007fpQ\u0006\u000e@3\u001a\u01cfjS\u00004sY\u0015Y]we+T\u0000@7|TQWL*\u001a";
        objectArray[63] = "[c,ZG$P`c\u0017x/So\u0013[\u00113Mel^F?P\u0003";
        objectArray[64] = "wIR\u0019[\rrEW\u00194YyS\u0013N\u007fX\u007fE\u000bNX<'UPIUQ#\u0010UY4\u0005e\u0016\u0002BY\u0001 \u0013\u0012#\tSyW\tMKC&Nh\u0019\u0005Gw\\\u0017\u0013X\u0004a.";
        objectArray[65] = "\u0016b\u001cfo\u0018\t{Sq\u0010\u0002\u001d\u0006Vmo\u001f\b|\n,p\u0014sc\tlk\u001a\u000e|\u0010#|e";
        objectArray[66] = "yUN\"T,'M\u000f+%7$[j4]9%*\u000b*B-(DI:\u001d4I\u0017Y\"\\5'UI}ETtEQ<D:6U\u000e%%nxQ_7Zd%\u0012IE";
        objectArray[67] = "\u0016\u0014\u00068a;N\u001f\u0015Z\u0553X\u0014E\u0019(#\"\n\u0001M<\u001ef\u0019\u000b\u000f<acN\u0007\u0012Z";
        objectArray[68] = "|\\n\u001dv\u001d$W}\u007fb\u0019|Ib\u001ad;}Od\u0012S\u0013~_v\u0004d~#I'\u0015h\u0013'\f\"\u0005\tGa\nu\u001edC$\u000fe\u007f4\u0011}K~\u0011v\u0001\"R\u001fA`\u000fbT`D7\u0003\u007f2";
        objectArray[69] = ":a.}\u0014Abj=\u001f\u0480\"f>$v\u0019]lcg`";
        objectArray[70] = "\u0013)V\u0003\u0003W\u000f6\u0017\fn\u0000kt^\u001f\u0015\u001dRt\u001bXQ,T2]\u001e_\u0015Tw\u001aZn";
        objectArray[71] = "!5\".P\by>1L@\u0006;\u00008%K\u0006GbnsR\u00137:5&\u0011k";
        objectArray[72] = "I\rUj,&\nPCjG \u0014\u0015E\u0011;)\u000f\u0007E7=DH\u0001^)&*\n\u0011\u00010G\u007f\u001cRH0wyN\u0002CP";
        objectArray[73] = "\b0J\b\u0012'\u00062\u000bDx\u0386joKC\u0011/\u0015e\u0016\u0000\u0007]";
        objectArray[74] = "\u001a\u0000r\u001bO\u007fB\u000bayJq\u001a\u0002n\u0003}x\u0011\u000bn\u001fL\u001cA\u001e=\u0005Ty\u001d\u0002iF0|\u0017\bj\u0003[w\rQ3y\tgD\u0004b\u0014\r\"A\u0014\u0003@K$\u0016\u000fnD\u000e!\u0006n=\u0010Ad\u001a\u00118GMy|";
        objectArray[75] = "]\u0011D\u0013\u0001\u0003V\u000b\u001dJ{\u0010Z\u0001Oz\u001a\u0011D\u0018\u001f\u0002\u001bXD\u0013\"";
        objectArray[76] = ":i\t9EP-g\u0012!%\u0004<i\u000f%I6m)^\u007f%\\>r\u0016#K\u001e.-\u000fB";
        objectArray[77] = "zH\"\u000bp6gT:\b\u001c?sJ\u0003\ry=\u001e\t<\u001ega'\tyY#P";
        objectArray[78] = "\u001c\u00128n4v\u0018UyfOp\u0002/3d)V\u0013\u000f%h3\u0011C\\3j=nI\u0001p|O";
        objectArray[79] = "8\u0016v:\u0005U`\u001deX\u0011Q8\u0003z=\u0017s9\u0005|5!]$\u001fc<z\u000f%@m9\u0017\u000b`E}XCMf\u0012f5G\bc\u0002\u0007a\u0001\u000e4\u0019jeD\u000b$x=i\u0001_,\u000774BI^";
        objectArray[80] = "\u001by\u0015ln&\u001a0\u0015gS%\u0011i\bcSgG?\u0011v#?\u001cjR\u000ejcE}\u0014~28\u0010>lm7!\u0013m\u0006p>3\b\u0000";
        objectArray[81] = "5T&z3\u0015m_5\u0018'\u00115A*}!34G,u\u0007\u00122Q4\u0018u\rkP6uqHn@W!7N9[:%rK):jw+\u000f2T(gt\u0016S\u0000fc%\u0004,\n; 3v";
        objectArray[82] = "\u0000\\'.^?\u0004\u001bf&%7\b_\u001e8g#\u0002E\u001e9_1\u0014#/2[$\u0000E0)K?e";
        objectArray[83] = "<\u0017\u0003n847\u0014L#\u00073)=A0c>3\u0011SQ=c)\u001eN.7>j\b<";
        objectArray[84] = "hV'I(w(\u0007uJIv>B`\u001a\ft'RwwphaUz\u001at-dE\u001bN2+3^vJw.#?%\u001e8k?@ I4vY";
        objectArray[85] = "n\u0014-rz\"z\ru&\u0010{o\f-%|I8Jsr+\u001ei\f+9p/~\u00020!\u0010";
        objectArray[86] = "\u001b\u001cB$#<\u001aUB/\u001e8\u0000\f]=z-\u0006\b;\u007f#{\u0007\u001dK'x.De\u0002{!9\u0002\u0015Z tzz\u0006_9w)\u0010\u001bV+lD";
        objectArray[87] = "-\b%\u0006;Fq\u0014qE_L}\u0004KzfX(\u0012z\u0017b\u001d-\u0002\u001b";
        objectArray[88] = "~GlBswa^#U\fku{gTwg}_ZCAn`N\u001dCij`\u0013,\u0000la{#f\ttoj\u001f|P6e\u001b\u001dtHtld\u0018#Di\n";
        objectArray[89] = "~-\u00198\u0012]&&\nZ\u0006Y~8\u0015?\u0000s|.\r7\u000bB]$\u0015!\u0000du'\u00053\u0016S\u0018~\u0018d\u0011Z}\"\u00040R>!8P0\fS%}U m\u0007c{\u0002;\u0000\u0003&~\u0012ZPQ\u007f:\t4\u0012A #h`\\Eq1\u0017j\u0001\u0006gC";
        objectArray[90] = "\t?\b\u000e\u0019\u001e\bv\b\u0005$\u001e\u0015=\u0011)M\u001a\u0012'\u0001lE\u001f\u0011$L\u0014DV\u0011/q";
        objectArray[91] = "J\u0013q\u0011jm\u0012\u0018bs~iJ\u0006}\u0016xCH\u0010e\u001esri\u001a}\bxKK\u0003ms(~\u0012\u0001d\u0016tbFB\u0000Jn6F\u001cmN+3V}9\b-dM\u0010=M(t,G1\b||SMlKj\u000e";
        objectArray[92] = "OAq7kr\u0013]%t\u000fx\u001fM\u0010*ck\u00121v07}\u0013\\ru2mr";
        objectArray[93] = "mg~J';zgv\r\u001es\u0016?v\u000een/?3I!_)yu\u000f/f)<2K\u001e";
        objectArray[94] = "k^\u001b3O\u00153U\bQ[\u0011kK\u00174];i]\u000f<V\nN]\u001b\rA\u000e`\\jl@HqT\u000f0\\\u001c20W>W\u000fl^\u0015.\b\u0016\r\r\u00056I\u0017cO\u0015iPv0_\r(Q\u0018rOR10L<K\u0003#OFa\b\u0015Q";
        objectArray[95] = "i1\u001eZ)~e;\u0006PO`y}#\u0001&kym8\u0007.`t}xS47~`\u0015Wq2n\u0001";
        objectArray[96] = "yc5\u0013,\u0002\u007f1e\u0018LJ8gw\u0003+O9\n2\u00123H9pnS,CB";
        objectArray[97] = "0hIV\u001aBhcZ4\u000eF0}EQ\bd1{CY F(k8\r\u001e\u0019<gU\t[\u001c,\u0006\u0001O]K7k\u0005\nX[V8QE\u001dG)=\u0006I\u0000!";
        objectArray[98] = "f\u0019gk\rugPg`0u`\u0018[`Lwf\u0010\u001ehIte]fi\u0000tn`";
        objectArray[99] = "FJD9vW\u001eAW[bSF_H>dyDIP6oHeCH doK^R?m4\u001dT\u000b'mQAH_d\t\r[\u001c_:d\t\u001e\u0019O[0O\u0018NT64\n\u001d^5br\fJEXf7\tZ$\u000fjr]R[\u000571K ";
        objectArray[100] = "y\u0010F~&)!\u001bU\u001c5'd\u0013M}0.~\fZ\u001c<5o\u0013L{8r.\u001b7&h1v\fH,5r`~";
        objectArray[101] = "\u0004\u0012r4\u0018j\u0000U3<cb\f\u0011K\"8q\u001b\fd6c2\u0018\u0017yhZ2]P=Y";
        objectArray[102] = "+T'W`.uLf^\u0011={B%l`.vG_Z~<qNoOu1d+e\u0001j?iTo\\))\u001b";
        objectArray[103] = "{M,6A\u001f{\t,<{\u000f~6\"(\u0016\u0014h\u001aEo\u0000Vo\u0017(kES\u007fv|-C\u0004d\u001bxhF\u0014\u0005Lt-\u0012\u001czF)n\u0004n";
        objectArray[104] = "YN{^HaSD8G)8DhdPE4Y(?\rR0MW5P\u0011&?";
        objectArray[105] = "%B-\u0018\u0006s}I>z\u0018k\u000eJ5\u0010\u001d}/,a\nGl'I=\u0016\u0013/C\u0016m\u0001\u0010b<\u001c0B\u0006\u0010";
        objectArray[106] = "\r9eUG2\r|\"\u0011vfK=vJ\rJ]&xT\u001b@[;r.IrH;.\u0017I7\u000f\u007f\u001f\u0014Gp[2`\u001e\u001a3M@";
        objectArray[107] = "L*G\u0005\b#N)P\u0005c\u007fJaIjXiXkN\u0010\u0004(G`5";
        objectArray[108] = "\u0007o74N\u001e\u0018t'/+\u0019\u0003s3!W\u001f\u0005\u001e\"sY\u0017\u0014$ pN\u0017\u007f";
        objectArray[109] = "QS6.* W\u0001f%Jp\u0003AR%'n\u000b]w$J*[Ac-5 \u0006\u0002u_";
        objectArray[110] = "\u0002\u0007Z}YVZ\fI\u001fCR\u001a\u0004f{KP\t\u000fWCAi\u0003\u0011+\"V\u000b\u0018\rN~J_[i\u0015vWM\u0002\u0016\u0010![Pd";
        objectArray[111] = ",A.wg4x]xw\u0001-,C~b{W!Ntf{<*T-?\u0001n:\u001dxnlj\u007f\u0018h\u000f8,yOsb<i|_\u00121h&9Cm4?*$%";
        objectArray[112] = "ynz$/I!eiF?GcMo+5Gy|\u000by)Pd12yl\u0017 \u0000n\"!Q`}q;nF\u001f";
        objectArray[113] = "UQq{\u001b\nWRf{pPW\u0011Ey\u0000L>P2o\u0019BAZo,\u000f0";
        objectArray[114] = "Ot+W\u0002\u001aC~3]d\u0004_8\u0016\f\r\u000f_(\u0012\u0006\b\u0017RDt\u001c\\\u0001S)pYY\u00112";
        objectArray[115] = "\u000fC\n$F^S_^g\"\u03f72\fM\"Y\n\u000b\f\be\u001d;";
        objectArray[116] = "\\@CI?>\u0004KP+/0FcVF%0\\RI+|>V\u0014YI?c@\u00142";
        objectArray[117] = "\u000e|<leCR`h/\u0001I^pB}`ISp\u0002)z\u001eYmo-?\u001bI\f";
        objectArray[118] = "1;\"3y\r,0:`\u0014\u001a $)su\u001f)>6d\u0014M= >rn\u0011|?5\t.G666v$\u001au D";
        objectArray[119] = "\b\fIxX\u0002\u0014\u001d\u001d 4\u0002\u001c\f vM\u0017\nA\u0019v\bPNpE6D\u0000\n\u0017Aq\u0005\bq";
        objectArray[120] = "~\u0002`P/u{\u000eeP@!p\u0018!\u0007\u001a)s\b3\u0011-(\u0017\\!R*%zXdW:D.\u001eb\u0000!)*[g\u0010@yx\u0002#\u000b.;h]:j~-f\u001d<\u0015{zj\u0000Z";
        objectArray[121] = "1{~;@\u0014mg*x$\u001eaw\u0011G\u001d\n4a!*\u0019O1q@";
        objectArray[122] = "Mgz\u0015 \u0001Qv.ML\u000e]`\u0013\u001b5\u0014O**\u001bpS\u000b\u001b)\u00157\u0007Fd#Ht\u00114";
        objectArray[123] = "dI\u001e\u0010\u0012_<B\rr\u0016QxF\u0006\u0016\fNo'\n\r\u001dQy@\u000eJ\\Y\u0002";
        objectArray[124] = "}6;/\u001fB%=(M\u001aL}4'7-Ev='+\u001cZ\u001b8!+\t[p3;rP!\"#r'\u0001L&fw7`\u0018`` ,\r\u001c%e0M^Hj ,2[\u001ff=J";
        objectArray[125] = "\u0001_EnMF\u001c\\Kn#B\u001d\u007fM~LG\u000bO*+\u0012X\u000fQU!O\u001b\u0019#";
        objectArray[126] = "7l\u0017D>Wg1\u000fE\u0000W1S\u0004N`\u00020o\u0010W8V";
        Object[] objectArray2 = objectArray;
        objectArray[127] = "\u0012L\u0006-\u0017vMZ\u0003>);\u0012H\u001fD\u0017.\u0002[\u001a;\u0012y\u000eF|";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ElementHandlerBase.e(l, l2);
            object = ElementHandlerBase.n[n];
            try {
                if (!(object instanceof String)) break block2;
                ElementHandlerBase.n[n] = clazz = Class.forName(o[n]);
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
        Field field = ElementHandlerBase.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ElementHandlerBase.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ElementHandlerBase.e(l, l2);
        Object object = ElementHandlerBase.n[n];
        if (object instanceof String) {
            String string = o[n];
            int n2 = string.indexOf(8);
            Class clazz = ElementHandlerBase.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ElementHandlerBase.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ElementHandlerBase.c(clazz3, string2, clazz2)) != null) {
                    ElementHandlerBase.n[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ElementHandlerBase.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ElementHandlerBase.n[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ElementHandlerBase.f(400344662860054L, 0L);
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
        Method method = ElementHandlerBase.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ElementHandlerBase.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ElementHandlerBase.e(l, l2);
        Object object = ElementHandlerBase.n[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = o[n];
                int n3 = string2.indexOf(8);
                clazz3 = ElementHandlerBase.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ElementHandlerBase.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ElementHandlerBase.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ElementHandlerBase.n[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ElementHandlerBase.f(400344662860054L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ElementHandlerBase.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ElementHandlerBase.n[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ElementHandlerBase.f(400344662860054L, 0L);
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
            if (c == '\u00cc' || c == '\u00f3' || c == '\u00ec' || c == 'w') {
                field = ElementHandlerBase.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ec' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ElementHandlerBase.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ElementHandlerBase.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/ElementHandlerBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ElementHandlerBase.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ElementHandlerBase.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T d(Object... args) {
        return null;
    }
    private static <T> T end(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

