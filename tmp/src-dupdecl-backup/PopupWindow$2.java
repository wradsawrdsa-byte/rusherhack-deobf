/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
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
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_310;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.PaddingContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.ComboBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.ResizeableWindowImpl3;
import org.rusherhack.client.impl.ServerStateImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public final class PopupWindow$2
extends PopupWindow {
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map j;
    private static final long[] k;
    private static final Integer[] l;
    private static final Map m;
    private static final Object[] p;
    private static final String[] q;

    /*
     * Loose catch block
     */
    private /* synthetic */ void lambda$new$2(TextFieldComponent iScrollable, TextFieldComponent textFieldComponent, TextFieldComponent textFieldComponent2, TextFieldComponent textFieldComponent3, TextFieldComponent textFieldComponent4, ComboBoxComponent comboBoxComponent) {
        Object object;
        long l;
        block11: {
            block9: {
                boolean bl;
                block8: {
                    l = b ^ 0x7E2841A1CD58L;
                    boolean bl2 = ResizeableWindowImpl3.field359();
                    PopupWindow$2 c_74D8FD = object;
                    object = iScrollable;
                    iScrollable = c_74D8FD;
                    bl = ((TextFieldComponent)object).getValue().isBlank();
                    if (!bl2) break block8;
                    try {
                        block10: {
                            if (bl) break block9;
                            break block10;
                            try {} catch (Throwable throwable) {
                                throw PopupWindow$2.a(throwable);
                            }
                        }
                        bl = textFieldComponent.getValue().isBlank();
                    }
                    catch (Throwable throwable) {
                        throw PopupWindow$2.a(throwable);
                    }
                }
                if (!bl) break block11;
            }
            return;
        }
        try {
            object = new Waypoint(((TextFieldComponent)object).getValue(), textFieldComponent.getValue(), new class_243(Double.parseDouble(textFieldComponent2.getValue()), Double.parseDouble(textFieldComponent3.getValue()), Double.parseDouble(textFieldComponent4.getValue())), Dimension.valueOf(comboBoxComponent.getSelected().toUpperCase()));
            RusherhackImpl49.field381.invoke37().addWaypoint((Waypoint)object);
            RusherhackImpl49.field381.invoke37().field382();
            ((PopupWindow)iScrollable).onClose();
            return;
        }
        catch (Throwable throwable) {
            long unused0 = 0x5AE4468708C96E14L ^ l;
            Object[] objectArray = new Object[2 ^ 3];
            objectArray[3 >> 2] = throwable;
            RusherhackImpl49.field591.error("Failed to add waypoint!", objectArray);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public PopupWindow$2(Window window, @Nullable Waypoint iNamed) {
        super((String)object2, true, 150.0, 120.0);
        block21: {
            boolean bl;
            block23: {
                block22: {
                    TextFieldComponent textFieldComponent;
                    TextFieldComponent textFieldComponent2;
                    TextFieldComponent textFieldComponent3;
                    WindowContent windowContent;
                    TextFieldComponent textFieldComponent4;
                    TextFieldComponent textFieldComponent5;
                    Object object;
                    boolean bl2;
                    long l;
                    block19: {
                        class_310 class_3102;
                        block20: {
                            block18: {
                                block17: {
                                    INamed iNamed2;
                                    block16: {
                                        Window window2;
                                        Object object2;
                                        l = b ^ 0x8926492D55CL;
                                        bl2 = ResizeableWindowImpl3.field359();
                                        PopupWindow$2 c_74D8FD = object;
                                        object = window;
                                        window = c_74D8FD;
                                        if (iNamed != null) {
                                            long unused0 = 0x128038671B3C2E0BL ^ l;
                                            object2 = "Edit " + ((Waypoint)iNamed).getName();
                                            window2 = object;
                                        } else {
                                            long unused1 = 0x77547D1BCD2B9064L ^ l;
                                            object2 = "New Waypoint";
                                            window2 = object;
                                        }
                                        object = new ComboContent(window);
                                        textFieldComponent5 = new TextFieldComponent(window, 100.0);
                                        IScrollable iScrollable2 = object;
                                        iScrollable2 = object;
                                        long unused2 = 0x350E087C8D990E44L ^ l;
                                        ((ComboContent)iScrollable).addContent(new TextComponent(window, "Name: "));
                                        ((ComboContent)iScrollable).addContent(textFieldComponent5);
                                        ((PopupWindow)window).addContent((WindowContent)object);
                                        Window window3 = window;
                                        object = new ComboContent(window3);
                                        textFieldComponent4 = new TextFieldComponent(window, 100.0);
                                        IScrollable iScrollable4 = object;
                                        iScrollable4 = object;
                                        long unused3 = 0x1BEDCF0DD57C9DE0L ^ l;
                                        ((ComboContent)iScrollable3).addContent(new TextComponent(window, "Server: "));
                                        ((ComboContent)iScrollable3).addContent(textFieldComponent4);
                                        ((PopupWindow)window3).addContent((WindowContent)iScrollable3);
                                        object = c -> {
                                            Object object;
                                            boolean bl;
                                            block12: {
                                                long l = b ^ 0x126F110A77A5L;
                                                boolean bl2 = ResizeableWindowImpl3.field359();
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                Object object2;
                                                                char c2;
                                                                try {
                                                                    try {
                                                                        c2 = Character.isDigit(c.charValue());
                                                                        if (!bl2) return c2 != '\u0000';
                                                                        if (c2 != '\u0000') return '\u0001' != '\u0000';
                                                                    }
                                                                    catch (class_151 class_1512) {
                                                                        throw PopupWindow$2.a(class_1512);
                                                                    }
                                                                    c2 = c.charValue();
                                                                    object2 = 46;
                                                                    if (!bl2) return c2 != '\u0000';
                                                                }
                                                                catch (class_151 class_1513) {
                                                                    throw PopupWindow$2.a(class_1513);
                                                                }
                                                                if (c2 == object2) return '\u0001' != '\u0000';
                                                            }
                                                            catch (class_151 class_1514) {
                                                                throw PopupWindow$2.a(class_1514);
                                                            }
                                                            bl = c.charValue();
                                                            object = 45;
                                                            if (!bl2) return bl;
                                                        }
                                                        catch (class_151 class_1515) {
                                                            throw PopupWindow$2.a(class_1515);
                                                        }
                                                        if (bl != object) break block12;
                                                        return '\u0001' != '\u0000';
                                                    }
                                                    catch (class_151 class_1516) {
                                                        throw PopupWindow$2.a(class_1516);
                                                    }
                                                }
                                                catch (class_151 class_1517) {
                                                    throw PopupWindow$2.a(class_1517);
                                                }
                                            }
                                            bl = false;
                                            object = true;
                                            return bl;
                                        };
                                        windowContent = new ComboContent(window);
                                        TextFieldComponent textFieldComponent6 = textFieldComponent3 = new TextFieldComponent(window, 100.0);
                                        textFieldComponent6.setCharacterFilter((Predicate)object);
                                        ComboContent comboContent2 = windowContent;
                                        comboContent2 = windowContent;
                                        long unused4 = 0x7E2A96FE16808D36L ^ l;
                                        comboContent.addContent(new TextComponent(window, "5BM"));
                                        comboContent.addContent(textFieldComponent6);
                                        ((PopupWindow)window).addContent(windowContent);
                                        windowContent = new ComboContent(window);
                                        textFieldComponent2 = new TextFieldComponent(window, 100.0);
                                        textFieldComponent2.setCharacterFilter((Predicate)object);
                                        ComboContent comboContent4 = windowContent;
                                        comboContent4 = windowContent;
                                        long unused5 = 0x67950D7FB2991A80L ^ l;
                                        comboContent3.addContent(new TextComponent(window, "Y: "));
                                        comboContent3.addContent(textFieldComponent2);
                                        ((PopupWindow)window).addContent(comboContent3);
                                        Window window4 = window;
                                        windowContent = new ComboContent(window4);
                                        textFieldComponent = new TextFieldComponent(window, 100.0);
                                        textFieldComponent.setCharacterFilter((Predicate)object);
                                        ComboContent comboContent6 = windowContent;
                                        comboContent6 = windowContent;
                                        long unused6 = 0xD678960039AC2F9L ^ l;
                                        comboContent5.addContent(new TextComponent(window, "7BM"));
                                        comboContent5.addContent(textFieldComponent);
                                        ((PopupWindow)window4).addContent(comboContent5);
                                        object = new ComboContent(window);
                                        String[] stringArray = new String[3];
                                        long unused7 = 0x2A9EBD195ACD9627L ^ l;
                                        stringArray[3 & 4] = "ijCnQsTpB";
                                        long unused8 = 0x53820B2C75FD4499L ^ l;
                                        stringArray[5 >> 2] = "Nether";
                                        long unused9 = 0x78898EFF287C1DB9L ^ l;
                                        stringArray[2] = "crB";
                                        windowContent = new ComboBoxComponent(window, stringArray);
                                        try {
                                            iNamed2 = iNamed;
                                            Object object4 = object;
                                            object4 = object;
                                            long unused10 = 0x38C4F6FC469116A8L ^ l;
                                            ((ComboContent)object3).addContent(new TextComponent(window, Version.$("Dimension: ")));
                                            ((ComboContent)object3).addContent(windowContent);
                                            ((PopupWindow)window).addContent((WindowContent)object);
                                            Window window6 = window;
                                            window6 = window;
                                            ((PopupWindow)window6).addContent(new PaddingContent(window6, 5.0, 8.0));
                                            if (!bl2) break block16;
                                            if (iNamed2 == null) break block17;
                                        }
                                        catch (class_151 class_1512) {
                                            throw PopupWindow$2.a(class_1512);
                                        }
                                        iNamed2 = iNamed;
                                    }
                                    Object object5 = object = ((Waypoint)iNamed2).getPos();
                                    INamed iNamed3 = iNamed;
                                    textFieldComponent5.setValue(((Waypoint)iNamed3).getName());
                                    textFieldComponent4.setValue(((Waypoint)iNamed3).getServer());
                                    textFieldComponent3.setValue(String.valueOf(MathUtils.round(((class_243)object).field_1352, 2)));
                                    textFieldComponent2.setValue(String.valueOf(MathUtils.round(((class_243)object5).field_1351, 2)));
                                    textFieldComponent.setValue(String.valueOf(MathUtils.round(((class_243)object5).field_1350, 2)));
                                    ((ComboBoxComponent)windowContent).setSelected(((Waypoint)iNamed).getDimension().name());
                                    long unused11 = 0x6D15938A68ECD3C5L ^ l;
                                    Window window7 = window;
                                    INamed iNamed4 = iNamed = new ButtonComponent(window7, MathUtils.$("Confirm Edit"), () -> ((PopupWindow$2)window7).lambda$new$1(textFieldComponent5, textFieldComponent4, (Waypoint)iNamed, textFieldComponent3, textFieldComponent2, textFieldComponent, (ComboBoxComponent)windowContent));
                                    ((ButtonComponent)iNamed4).setWidth(100.0);
                                    ((ButtonComponent)iNamed4).setHeight(14.0);
                                    ((PopupWindow)window).addContent((WindowContent)((Object)iNamed4));
                                    return;
                                }
                                try {
                                    try {
                                        class_3102 = Globals.mc;
                                        if (!bl2) break block18;
                                        if (class_3102.field_1724 == null) break block19;
                                    }
                                    catch (class_151 class_1513) {
                                        throw PopupWindow$2.a(class_1513);
                                    }
                                    class_3102 = Globals.mc;
                                }
                                catch (class_151 class_1514) {
                                    throw PopupWindow$2.a(class_1514);
                                }
                            }
                            try {
                                try {
                                    if (!bl2) break block20;
                                    if (class_3102.field_1687 == null) break block19;
                                }
                                catch (class_151 class_1515) {
                                    throw PopupWindow$2.a(class_1515);
                                }
                                class_3102 = Globals.mc;
                            }
                            catch (class_151 class_1516) {
                                throw PopupWindow$2.a(class_1516);
                            }
                        }
                        Object object6 = object = class_3102.field_1724.method_24515();
                        textFieldComponent4.setValue(ServerStateImpl.field482.getServerIP());
                        textFieldComponent3.setValue(String.valueOf(((class_2382)object).method_10263()));
                        textFieldComponent2.setValue(String.valueOf(((class_2382)object6).method_10264()));
                        textFieldComponent.setValue(String.valueOf(((class_2382)object6).method_10260()));
                        ((ComboBoxComponent)windowContent).setSelected(Dimension.getLoaded().name());
                    }
                    long unused12 = 0x47CBC76E6859114BL ^ l;
                    Window window8 = window;
                    object = new ButtonComponent(window8, Version.$("Add"), () -> ((PopupWindow$2)window8).lambda$new$2(textFieldComponent5, textFieldComponent4, textFieldComponent3, textFieldComponent2, textFieldComponent, (ComboBoxComponent)windowContent));
                    try {
                        try {
                            ((ButtonComponent)object).setPredicate(buttonComponent -> {
                                boolean bl;
                                block10: {
                                    block11: {
                                        long l = b ^ 0x276F48441EB4L;
                                        boolean bl2 = ResizeableWindowImpl3.invoke15();
                                        TextFieldComponent textFieldComponent3 = textFieldComponent5;
                                        textFieldComponent5 = textFieldComponent4;
                                        textFieldComponent4 = textFieldComponent3;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        bl = textFieldComponent4.getValue().isBlank();
                                                        if (bl2) break block10;
                                                        if (!bl) {
                                                        }
                                                        break block11;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw PopupWindow$2.a(class_1512);
                                                    }
                                                    bl = textFieldComponent5.getValue().isBlank();
                                                    if (bl2) break block10;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw PopupWindow$2.a(class_1513);
                                                }
                                                if (!bl) {
                                                }
                                                break block11;
                                            }
                                            catch (class_151 class_1514) {
                                                throw PopupWindow$2.a(class_1514);
                                            }
                                            return (3 & 5) != '\u0000';
                                        }
                                        catch (class_151 class_1515) {
                                            throw PopupWindow$2.a(class_1515);
                                        }
                                    }
                                    bl = false;
                                }
                                return bl;
                            });
                            Object object7 = object;
                            ((ButtonComponent)object7).setHeight(14.0);
                            ((ButtonComponent)object7).setWidth(100.0);
                            ((PopupWindow)window).addContent((WindowContent)object7);
                            if (bl2) break block21;
                            if (!Setting.string87()) break block22;
                        }
                        catch (class_151 class_1517) {
                            throw PopupWindow$2.a(class_1517);
                        }
                        bl = false;
                        break block23;
                    }
                    catch (class_151 class_1518) {
                        throw PopupWindow$2.a(class_1518);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    /*
     * Loose catch block
     */
    private /* synthetic */ void lambda$new$1(TextFieldComponent textFieldComponent, TextFieldComponent textFieldComponent2, Waypoint jsonSerializable, TextFieldComponent textFieldComponent3, TextFieldComponent textFieldComponent4, TextFieldComponent textFieldComponent5, ComboBoxComponent comboBoxComponent) {
        block11: {
            block9: {
                boolean bl;
                block8: {
                    long l = b ^ 0x2F1CBE46DA2DL;
                    boolean bl2 = ResizeableWindowImpl3.field359();
                    PopupWindow$2 c_74D8FD = iNamed;
                    INamed iNamed = jsonSerializable;
                    jsonSerializable = c_74D8FD;
                    bl = textFieldComponent.getValue().isBlank();
                    if (!bl2) break block8;
                    try {
                        block10: {
                            if (bl) break block9;
                            break block10;
                            try {} catch (Throwable throwable) {
                                throw PopupWindow$2.a(throwable);
                            }
                        }
                        bl = textFieldComponent2.getValue().isBlank();
                    }
                    catch (Throwable throwable) {
                        throw PopupWindow$2.a(throwable);
                    }
                }
                if (!bl) break block11;
            }
            return;
        }
        try {
            INamed iNamed = iNamed;
            ((Waypoint)iNamed).setName(textFieldComponent.getValue());
            ((Waypoint)iNamed).setServer(textFieldComponent2.getValue());
            INamed iNamed2 = iNamed;
            ((Waypoint)iNamed).setPos(new class_243(Double.parseDouble(textFieldComponent3.getValue()), Double.parseDouble(textFieldComponent4.getValue()), Double.parseDouble(textFieldComponent5.getValue())));
            ((Waypoint)iNamed).setDimension(Dimension.valueOf(comboBoxComponent.getSelected()));
            RusherhackImpl49.field381.invoke37().field382();
            ((PopupWindow)jsonSerializable).onClose();
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Throwable a(Throwable throwable) {
        return throwable;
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x669B;
        if (e[n2] == null) {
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
                throw new RuntimeException("org/rusherhack/client/impl/PopupWindow$2", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            PopupWindow$2.e[n2] = PopupWindow$2.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PopupWindow$2.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/PopupWindow$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2DE3;
        if (PopupWindow$2.l[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = k[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])m.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/PopupWindow$2", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PopupWindow$2.l[n2] = n3;
        }
        return PopupWindow$2.l[n2];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = PopupWindow$2.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PopupWindow$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int G(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (q[n3] != null) {
            return n3;
        }
        Object object = p[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 0;
            case 1 -> 1;
            case 2 -> 23;
            case 3 -> 60;
            case 4 -> 21;
            case 5 -> 34;
            case 6 -> 52;
            case 7 -> 32;
            case 8 -> 48;
            case 9 -> 24;
            case 10 -> 19;
            case 11 -> 44;
            case 12 -> 4;
            case 13 -> 33;
            case 14 -> 2;
            case 15 -> 51;
            case 16 -> 36;
            case 17 -> 40;
            case 18 -> 55;
            case 19 -> 10;
            case 20 -> 11;
            case 21 -> 7;
            case 22 -> 37;
            case 23 -> 41;
            case 24 -> 63;
            case 25 -> 14;
            case 26 -> 39;
            case 27 -> 28;
            case 28 -> 13;
            case 29 -> 59;
            case 30 -> 30;
            case 31 -> 45;
            case 32 -> 49;
            case 33 -> 54;
            case 34 -> 3;
            case 35 -> 26;
            case 36 -> 53;
            case 37 -> 47;
            case 38 -> 20;
            case 39 -> 58;
            case 40 -> 12;
            case 41 -> 57;
            case 42 -> 56;
            case 43 -> 38;
            case 44 -> 43;
            case 45 -> 6;
            case 46 -> 5;
            case 47 -> 35;
            case 48 -> 17;
            case 49 -> 22;
            case 50 -> 9;
            case 51 -> 31;
            case 52 -> 62;
            case 53 -> 61;
            case 54 -> 27;
            case 55 -> 16;
            case 56 -> 8;
            case 57 -> 50;
            case 58 -> 29;
            case 59 -> 15;
            case 60 -> 25;
            case 61 -> 46;
            case 62 -> 42;
            default -> 18;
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
        PopupWindow$2.q[n3] = new String(cArray);
        return n3;
    }

    private static void i() {
        Object[] objectArray = p;
        p[0] = "-\fW*p61\u0016Uvj\"!\u0015\u001egn*'\u0010D*c3+PEm,4+\u0010Tkum!\u0011^pg-6PSko3-\u0010Ujvm\u0016\u001bHpD*'\u0012TGm.2\u0011^al7";
        objectArray[1] = "\u001bZKl6I\u0010UZ#KQ\u0003RSj";
        objectArray[2] = "[\u0003\u00071I\u001fG\u0019\u0005mS\u000bW\u001aN|W\u0003Q\u001f\u00141R\u0007D\u001dN\u03cc";
        objectArray[3] = Boolean.TYPE;
        PopupWindow$2.q[3] = "java/lang/Boolean";
        objectArray[4] = "Q\u001f\u001c1XAM\u0005\u001emBU]\u0006U|F][\u0003\u000f1CYN\u0001U\u03a1";
        objectArray[5] = "\u0010>\rE\u000f;\u001b1\u001c\nu?\b0\fEC;\u001f";
        objectArray[6] = "L\ft*XZP\u0016vvBN@\u0015=gFFF\u0010g*K_JP`}Y[F\u0013=sKVS\u0011zj^\u0001t\u001fjtEFM\n";
        objectArray[7] = Void.TYPE;
        PopupWindow$2.q[7] = "java/lang/Void";
        objectArray[8] = "O\re\u001eXsS\u0017gBBgC\u0014,SFoE\u0011v\u001eKvIQwDCjSQmR@cC\u000bq\u001enoM\u001alCCiN";
        objectArray[9] = "b\u001a)S<3b\u001a>\u000f0<xQ>\u00110)\u007f oIb";
        objectArray[10] = "wie0\u000b;ksgl\u0011/{p,}\u0015'}uv0\u0010#hw,\u0529";
        objectArray[11] = "c\u001f#\r\u0001\u001ch\u00102Bk\u001f|\u001c9\t";
        objectArray[12] = Double.TYPE;
        PopupWindow$2.q[12] = "java/lang/Double";
        objectArray[13] = "<p3AF, j1\u001d\\80iz\fX06l AU):,!\u0006\u001a.:l0\u0000Cw0m:\u001bQ7',7\u0000Y)<l1\u0001@w\u0010m9\r[\u001b<z\u0017\u0000Y)<l1\u0001@";
        objectArray[14] = "ZvEs[MFlG/AYVo\f>EQPjVs\u0476";
        objectArray[15] = "{[\u001c\"ArgA\u001e~[fwBUo_nqG\u000f\"Rw}\u0007\u001diRsa[\u001e\"DnzM\u0014{\u001dW{Y\u000e|dnzM\u0014{";
        objectArray[16] = "|?\u0014\b-a`%\u0016T7up&]E0fvc\u001fI8sz#\u0014\b\u0016X|*";
        objectArray[17] = "q\u007f\u000b\b N\u0004_\u0000\u00071\u0001eQ\u000b\f5[\u0011";
        objectArray[18] = "cS:\u0019\\/\u007fI8EF;oJsTA(i\u000f(CG6\u007f\u000f\u0010VZ2YU4[]";
        objectArray[19] = "V\u000e}\u000b\u0014MJ\u0014\u007fW\u000eYZ\u00174F\tJ\\RvJ\u0001_P\u0012}\u000b*W^\u001b\u007fW";
        objectArray[20] = "\u0006X\u000b4\u0006j\u0006X\u001ch\ne\u001c\u0013\u001cv\np\u001bbH.]";
        objectArray[21] = "\u0017+2%nm\u0017+%ybb\r`%gbw\n\u0011t80<";
        objectArray[22] = "B$8ecT^>:9y@N=q(}HH8+epQDx*\"?VD8;$f\u000fN91?tOYx\u001c$|CB\u00150%eDC\"";
        objectArray[23] = "},\u0007\u0017p\u0001a6\u0005Kj\u0015q5NZn\u001dw0\u0014\u0017c\u0004{p\u0015P,\u0003{0\u0004VuZq1\u000eMg\u001afp7Pl\u0010})#Vl\u0000w0\u0014";
        objectArray[24] = Integer.TYPE;
        PopupWindow$2.q[24] = "java/lang/Integer";
        objectArray[25] = "\b>\\\u001ey\u0002\b>KBu\r\u0012uK\\u\u0018\u0015\u0004\u001b\u0001$";
        objectArray[26] = "`s^yM\u0004`sI%A\u000bz8I;A\u001e}I\u001cd\u0018";
        objectArray[27] = "i\\\u001bc\nTuF\u0019?\u0010@eER.\u0014Hc@\bc\u0019Qo\u0000\t$VVo@\u0018\"\u000f\u000feA\u00129\u001dOr\u0000\u001f\"\u0015Qi@\u0019#\f\u000fD[\b9\u0017OEA\u0011=\u0017Oc@\b";
        objectArray[28] = "8\u00161T\u0019w$\f3\b\u0003c4\u000fx\u0019\u0007k2\n\"T\u0002o'\bx\u0245";
        objectArray[29] = "*\u0011zF\u0016m6\u000bx\u001a\fy&\b3\u000b\u000bj Mn\r\u0010l,\rzF7}1\u0017t\u0006\u0003";
        objectArray[30] = "|\b%i/*b\u0000?&g*x\n'an189!me6u\b'm";
        objectArray[31] = "(D\u0012\u0001:V4^\u0010] B$][L'Q\"\u0018\u0000[!O4\u0018#J:P.Y\u001b";
        objectArray[32] = "[P;pt%GJ9,n1WIr=j9QL(pg ]\f\u001b2i2UN/";
        objectArray[33] = "Z'f\u000b\" Q(wDO$Q4q\tx)B";
        objectArray[34] = Character.TYPE;
        PopupWindow$2.q[34] = "java/lang/Character";
        objectArray[35] = "\u001b_5~e5\u0010P$1\u0004;\u001b[ k";
        objectArray[36] = "9e\u0018%tj><\u000e~\u001d!h\u007f&&x7\u0005:\u000b7w*zd\u0000-xZ8;\u0000,&4cz^(\u001d";
        objectArray[37] = "\\@S 2>\bB\u0003:\u0003.\u0000\u000221g8\u0006\u0002\u00040\u0003l\u0006\u0006\u0003,|2\r\u001c\f\\>m\r\u001dR2e,S\u0019i";
        objectArray[38] = "\rb{7\u0018.Z={<((\u0010L}bI5kg#lX)\u000f{ec\u0017IQin7\u00137\n~\u007fo(";
        objectArray[39] = "/Go2w\u0002|FhUh\u000e?g:1z\u000eC\u00008-m\u0013<^37bc";
        objectArray[40] = "K\u0002/Qs\u0012F\u0014fD\u0010IK\u0015~I|{\u001cU#\u0017-,K\u000e|Bu]AV{\u0010\u0010";
        objectArray[41] = "\u007f?[\u0006Hr!4A\t8s/0^\u0001\u007fcF4\u001b\bCo#1_\u0001V\r\u007f?[\u0006Hr!4A\t8";
        objectArray[42] = "\u0010:~\t\u0004f\u0017chRm9A ]\u000e\u0017(A&\u0006Z\u0006.F,y\u0004\r4I\\";
        objectArray[43] = ";sN.:!zlOzV\u03bb\u0002'\u001b7l+||\f&4\u0010";
        objectArray[44] = "tI\u0004\u0011\u0010;s\u0010\u0012Jyd%S:\u0012\u001cfH\u0016\u0017\u0003\u0013{7H\u001c\u0019\u001c\u000b";
        objectArray[45] = "D\\6u\u0000\u0018\u001fC2+?MEO*{h\u001a\u001a\u0012q\u0017^ATR0-X\u001dA]";
        objectArray[46] = "Dg\n\u0011\"F\u0013)\u0012SS^Hk\u0015\u000fS\u0014KzJ[!\u0015\u0016'Bc3\u001cKm\u0011\u00066XBxsS7H\u0016.\u0001Rj\u0015\u001e\u0016";
        objectArray[47] = "\u001e\t&E[:\u000f\u000b6Yf\u01e5}\f=I\\:\u0003W*X\u0004\u0001@\u000e4X]o\u001bOj\\f";
        objectArray[48] = "Bl\u001aN$#\u00183\u0000EB$\u001df\u0006M\u0015sG6[!r.\u00102ZSssM:";
        objectArray[49] = "\n_)\rI;\t\n>O*$\u0005\u001d\u000f\u0005G3\t\n>\u0003G_\f[i\u0007R.\u000f\u0019m\u0005*bP\u00014DD9\u0011_0\u007f";
        objectArray[50] = "*8cF:(}gcM\n$,3~\"c+17\u0004\u001b5.<:`\u0007s!sZ";
        objectArray[51] = "Cf&\u00071v@31ERiL$\u0007\u0014>nAXh\u0011>+\u0019*iLc#!e`\u00151)O>!K5\u0012";
        objectArray[52] = "\u0007BARbH]\u001d[Y\u0004OXH]QS\u0018\u0002\u0018\u0003=4EU\u001c\u0001O5\u0018\b\u0014";
        objectArray[53] = "S=\bkr`Ye\u000f9\u0017tS&\n`{F\u0007bP9,\u0011^b\u000e|ut[&\u0007i\u0017";
        objectArray[54] = "<f~\u0014~w-dn\bC\u0397_ce\u0018yw!8r\t!L";
        objectArray[55] = "NV,wd[ZOpvYM*\u0017|q3\u0011UIwk<a\u0013Eoc)\u001eMNulY";
        objectArray[56] = "m4(l31jm>7Zn<.\ba!\u0001o5(i<h5j2bZ";
        objectArray[57] = "5cXr*wfb_\u0015!{%C\rq'{Y$\u000fm0f&z\u0004w?\u0016d%\u0004vax?dZrZ";
        objectArray[58] = "&\b\u0001E/b3IT\u0014\u0010\u0395O]Y\u001c-bpH\u0018I|";
        objectArray[59] = "\u0013\u00020sM;M\t*|=%Q#,p['*S!k\u0007\u007fT\b6z_D";
        objectArray[60] = "\u0019\u001f\u007fRYv\f^*\u0003f\u01bfp\u001c'\nV,\u001eR&\u0001\u0000I";
        objectArray[61] = "imvV\u0011;9/xMwnk\u007f\u0002[\u0011{ju5<\u0019u}~v\u0003Kb;jI\u0001Ogd('Z\u000e9`\u0013";
        objectArray[62] = "J\u0003hJ\n$@[o\u0018o0J\u0018jA\u0003\u0002\u001e\\0\u0018WUG\\n]\r0B\u0018gHo";
        objectArray[63] = "\u00017. f\u000eZ(*~Y[\u0000$2.\u000e\f^sjB4^P65|9H\u0019#";
        objectArray[64] = "h\u000eC\nO5&\u000fH\\*2;^yS[#0S@F*g1JLS\u001a`h\\\u0017:\u0017c7Q\u001dTL\"iU&";
        objectArray[65] = "yD\u0000=G)~\u001d\u0016f.v(^46Kt#Y\u00190H\u0019x]\n%Wu}A\u001cm.";
        objectArray[66] = "m0qPk{xq$\u0001T\u0568\u0004`m\b%/9`,\u0012m";
        objectArray[67] = "EH:e~$B\u0011,>\u0017o\u0014R\u001ahl\u0014GI:`q}\u001d\u0016 k\u0017)AN!4yr\u0000\u0010%\u000f";
        objectArray[68] = "AD\u007fsM?B\u0011h1. N\u0006AlO4C\u0006\u00011J7\u001aBs0\u0017j\u0012z<9N8\u0018\u0014gx\u0010<#";
        objectArray[69] = "8[BiCUg\u0004Cer\u0440[\u0000G:\u001c\u001a%_\u0018;\u0010";
        objectArray[70] = "\u001d\u0013g&0s\u0018\u000fqnIaI\bh9\u000eq U~,#o_\u000bu6,\u001f\u001d\u0013g&0s\u0018\u000fqnI";
        objectArray[71] = "\u0012'<\u000bw\u001eHx&\u0000\u0011\u0019M- \bFN\u0017}|d!\u0013@y|\u0016 N\u001dq";
        objectArray[72] = "S*\u007fr5]\r!e}E^\r\u001c\u007f`(X!(|uE\u001b\u00019mh:E\n#b\u0018";
        objectArray[73] = "}\u000f\u0003g\u0005+7L\r/w:F\u000e\u0002$O+!G\u0003 \tS}UY'\u000f44T]aw";
        objectArray[74] = "pSdxr\u0014w\nr#\u001b_!IPs~I*N}u}$qJn`bHtVx(\u001b\u0019tU\u007f)uB5\u000b{\u0012";
        objectArray[75] = "z} \\\b!,a1\fr'j},\u001crs{\u007f!\u0016\r-pe.f\u0019#){0\u001a\brh8K[J*s<%\u0000\u000btw\u0007";
        objectArray[76] = "\u001emvMtx\u001bq`\u0005\r{Nn@XdxN~\u0004\u0002rfQkh\u0007np\u0019\u0012";
        objectArray[77] = "Rm=(cxWq+`\u001ar\u0006w\"Z#\u007f\u0017x?%}t\rwO";
        objectArray[78] = "\u007f\u001a~C/~m\u0004o\u0016\u0012oz\u0012XHtz{\u0018o/|tl\u0013,\u0010.c*\u0007\u0013\u0012*fuE}Ik8q~";
        objectArray[79] = "k\u0013ROFJ<]J\r7\u0004\u0000[@E]X\u007f\u0005K_R(9\tSWGWg\u0002IX7";
        objectArray[80] = "q[Zkkj?ZQ=\u000e\u03cdNZ\u0007;m? \u0001Fei\u0004";
        objectArray[81] = "a'T?bC2&SXiOq\u0012\b1hKf%\u0005\"\\Ci%\u0005\"\u0012F7g\u0010 cEuc\u0012X/\u001am:S6t[3>h";
        objectArray[82] = "RG\u00140Ir\r\u0018\u0015<xc\\\u0003r3\u0002r\\\u0005h\u0006x5Z\u0007C.\u0007kQ\u001dL^";
        objectArray[83] = "\u0003#i@\u0005xC33Wl<Z0)C #N 6Cl}X28^\u0013#S(7.\\ _sj\\]}\u0002{R";
        objectArray[84] = "\u0003WHz<HWU\u0018`\rL_\u0015)kiNY\u0015\u001fj\r\u001aY\u0011\u0018vrDR\u000b\u0017\u0006";
        objectArray[85] = "{J+[\u001c0|\u0013=\u0000u{*P\b\\\u000f~*VS\b\u001ex-\\,V\u0015b\",n\t\u0015c|B5HKgG";
        objectArray[86] = "\u0013\",\u0005H^N6#\u0002%F\u001dK|\u0016]AIp'\tY\u001f";
        objectArray[87] = "nIz\nP\u0011/V{^<\u0131W\u001d/\u0013\u0006\u001b)F8\u0002^ ";
        objectArray[88] = "V*\u0010O\bW\b!\n@xV\u0006%\u0015H?Foq\fIA\u0010\u001dpQ\u0014I(V*\u0010O\bW\b!\n@x";
        objectArray[89] = "r;CCRk`%R\u0016ot}\u0014JH\u0014~\u001bb\u0016O\f(u9W\u0011\b\u0013";
        Object[] objectArray2 = objectArray;
        objectArray[90] = "E\u0011\u0000pB~OI\u0007\"'jE\n\u0002{KX\u0011NX\"\u001b\u000fHN\u0006gEjM\n\u000fr'";
    }

    private static Class H(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PopupWindow$2.G(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                PopupWindow$2.p[n] = clazz = Class.forName(q[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field q(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field r(Class clazz, String string, Class clazz2) {
        Field field = PopupWindow$2.q(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PopupWindow$2.r(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field I(long l, long l2) {
        int n = PopupWindow$2.G(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = q[n];
            int n2 = string.indexOf(8);
            Class clazz = PopupWindow$2.H(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PopupWindow$2.H(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PopupWindow$2.q(clazz3, string2, clazz2)) != null) {
                    PopupWindow$2.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PopupWindow$2.r(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PopupWindow$2.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PopupWindow$2.H(2486509845808150L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method q(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method r(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = PopupWindow$2.q(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PopupWindow$2.r(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method J(long l, long l2) {
        int n = PopupWindow$2.G(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = q[n];
                int n3 = string2.indexOf(8);
                clazz3 = PopupWindow$2.H(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PopupWindow$2.H(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PopupWindow$2.q(clazz, string, clazz2, n2, classArray2)) != null) {
                        PopupWindow$2.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PopupWindow$2.H(2486509845808150L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PopupWindow$2.r(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PopupWindow$2.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PopupWindow$2.H(2486509845808150L, 0L);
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

    private static MethodHandle i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'm' || c == '\u00e4' || c == '\u00de' || c == '\u00c3') {
                field = PopupWindow$2.I(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'm' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PopupWindow$2.J(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PopupWindow$2.i(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PopupWindow$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PopupWindow$2.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PopupWindow$2.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(PopupWindow$2.class, "i", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T i(Object... args) { return null; }
}

