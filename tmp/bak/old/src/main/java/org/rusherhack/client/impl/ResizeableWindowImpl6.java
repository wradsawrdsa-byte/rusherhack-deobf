/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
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
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.TextComponent$2;
import org.rusherhack.client.impl.ResizeableWindowImpl3;
import org.rusherhack.client.impl.ListItemContent$4;
import org.rusherhack.client.impl.PopupWindow$5;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.local.LocalAccess;

public final class ResizeableWindowImpl6
extends ResizeableWindow {
    private final TabbedView field501;
    private final ArrayList<ListItemContent$4> field466;
    private final ListView<ListItemContent$4> field496;
    private final ListView$Column field606;
    public static ResizeableWindowImpl6 invoke92;
    private static final long c;
    private static final String[] e;
    private static final String[] p;
    private static final Map q;
    private static final long[] r;
    private static final Integer[] s;
    private static final Map t;
    private static final Object[] u;
    private static final String[] D;

    @Override
    public WindowView getRootView() {
        long l = c ^ 0x757EC9CEB8C6L;
        return this.field501;
    }

    public void field472() {
        block4: {
            long l = c ^ 0x1334C1DD3DE6L;
            ResizeableWindowImpl6 c_D41B8A = this;
            boolean bl = ResizeableWindowImpl3.field359();
            c_D41B8A.field466.clear();
            boolean bl2 = bl;
            Object object = this = RusherhackImpl49.field381.invoke26().field37().iterator();
            while (true) {
                if (!object.hasNext()) break;
                File file = (File)this.next();
                try {
                    if (bl2) {
                        object = this;
                        ResizeableWindowImpl6 c_D41B8A2 = c_D41B8A;
                        c_D41B8A.field466.add(new ListItemContent$4(c_D41B8A2, c_D41B8A2, file));
                        continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw ResizeableWindowImpl6.e(class_1512);
                }
            }
            c_D41B8A.field496.resort();
        }
    }

    @Subscribe
    private void string106(EventRusherHack$PostInit object) {
        long l = c ^ 0x3D7FD92FE281L;
        ResizeableWindowImpl6 c_D41B8A = object2;
        Object object2 = object;
        object = c_D41B8A;
        ((ResizeableWindowImpl6)object).field472();
    }

    public ResizeableWindowImpl6() {
        super("Configs", 150.0, 310.0, 140.0, 100.0);
        ComboContent comboContent;
        ResizeableWindowImpl6 c_D41B8A;
        long l = c ^ 0x3062716942B6L;
        ResizeableWindowImpl6 c_D41B8A2 = iScrollable2;
        long unused0 = 0x4340F63654000A3CL ^ l;
        c_D41B8A2.field466 = new ArrayList();
        ResizeableWindowImpl6.o("\u00fe", (ResizeableWindowImpl6)c_D41B8A2, (long)-3812285329005378390L, (long)l);
        try {
            long unused1 = 0x1F763E8520B6379BL ^ l;
            ResizeableWindowImpl6.o("s", (Object)c_D41B8A2, (Object)new VectorGraphic((String)((Object)ResizeableWindowImpl6.o("\u00c6", "rusherhack/graphics/windows/configs_window.svg", (long)-3817078787225313412L, (long)l)), (int)64, (int)64), (long)-3816936569530560270L, (long)l);
            c_D41B8A = c_D41B8A2;
        }
        catch (Exception exception) {
            long unused2 = 0x5E357B2E4CA4A05AL ^ l;
            Object[] objectArray = new Object[2 ^ 3];
            objectArray[2 & 5] = exception;
            ResizeableWindowImpl6.o("s", (Object)ResizeableWindowImpl6.o("$", (long)-3810685499281810517L, (long)l), (Object)ResizeableWindowImpl6.o("\u00c6", "Failed to load icon for Configs window", (long)-3817451185813725908L, (long)l), (Object)objectArray, (long)-3812032703175146503L, (long)l);
            c_D41B8A = c_D41B8A2;
        }
        ResizeableWindowImpl6.o("s", (Object)c_D41B8A, (double)100.0, (long)-3817204935941978933L, (long)l);
        ResizeableWindowImpl6 c_D41B8A3 = c_D41B8A2;
        ResizeableWindowImpl6.o("s", (Object)c_D41B8A3, (double)100.0, (long)-3811630304578236994L, (long)l);
        ResizeableWindowImpl6.o("s", (Object)c_D41B8A3, (boolean)(5 >> 2), (long)-3812134259031463589L, (long)l);
        long unused3 = 0x63A222D0DD50EC98L ^ l;
        ResizeableWindowImpl6 c_D41B8A4 = c_D41B8A2;
        c_D41B8A3.field496 = new ListView((String)((Object)ResizeableWindowImpl6.o("\u00c6", "Profiles", (long)-3817078787225313412L, (long)l)), (Window)c_D41B8A4, ResizeableWindowImpl6.o("\u00fa", (Object)c_D41B8A4, (long)-3811736431007098425L, (long)l));
        long unused4 = 0x2D1F64E41EE8F607L ^ l;
        ResizeableWindowImpl6.o("s", (Object)ResizeableWindowImpl6.o("s", (Object)ResizeableWindowImpl6.o("\u00fa", (Object)c_D41B8A2, (long)-3817599761381177494L, (long)l), (long)-3816819270034711270L, (long)l), (Object)new ContextAction((String)((Object)ResizeableWindowImpl6.o("\u00c6", "Z c", (long)-3817451185813725908L, (long)l)), () -> {
            long l = c ^ 0x4A2E84164D55L;
            RusherHackAPI.getWindowManager().popupWindow(new PopupWindow$5(this));
        }), (long)-3811811806758152472L, (long)l);
        ResizeableWindowImpl6.o("s", (Object)ResizeableWindowImpl6.o("\u00fa", (Object)c_D41B8A2, (long)-3817599761381177494L, (long)l), iScrollable -> {
            block5: {
                long l = c ^ 0x326A059D03B2L;
                boolean bl = ResizeableWindowImpl3.invoke15();
                ResizeableWindowImpl6 c_D41B8A = iScrollable2;
                IScrollable iScrollable2 = iScrollable;
                iScrollable = c_D41B8A;
                try {
                    boolean bl2;
                    try {
                        bl2 = ((ListItemContent$4)iScrollable2).string123();
                        if (!bl && !bl2) {
                        }
                        break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ResizeableWindowImpl6.e(class_1512);
                    }
                    bl2 = ((ListItemContent$4)iScrollable2).invoke4.delete();
                    ((ResizeableWindowImpl6)iScrollable).field472();
                }
                catch (class_151 class_1513) {
                    throw ResizeableWindowImpl6.e(class_1513);
                }
            }
        }, (long)-3811246186400095113L, (long)l);
        long unused5 = 0x2F2A5802B7372406L ^ l;
        c_D41B8A2.field606 = ResizeableWindowImpl6.o("s", (Object)ResizeableWindowImpl6.o("\u00fa", (Object)c_D41B8A2, (long)-3817599761381177494L, (long)l), (Object)ResizeableWindowImpl6.o("\u00c6", "Name", (long)-3817078787225313412L, (long)l), (long)-3812013628774507910L, (long)l);
        ResizeableWindowImpl6 c_D41B8A5 = c_D41B8A2;
        IScrollable iScrollable2 = new TextComponent$2(c_D41B8A5, c_D41B8A5);
        long unused6 = 0x763C0DE1CEF4AA6BL ^ l;
        ResizeableWindowImpl6 c_D41B8A6 = c_D41B8A2;
        ButtonComponent buttonComponent = new ButtonComponent(c_D41B8A6, (String)((Object)ResizeableWindowImpl6.o("\u00c6", "Create", (long)-3817451185813725908L, (long)l)), () -> {
            long l = c ^ 0x1F135A26A9F5L;
            RusherHackAPI.getWindowManager().popupWindow(new PopupWindow$5(this));
        });
        long unused7 = 0x21E9FE87F6214ADL ^ l;
        ResizeableWindowImpl6 c_D41B8A7 = c_D41B8A2;
        ButtonComponent buttonComponent2 = new ButtonComponent(c_D41B8A7, (String)((Object)ResizeableWindowImpl6.o("\u00c6", "Load", (long)-3817078787225313412L, (long)l)), () -> {
            long l = c ^ 0x19B906C9FB89L;
            ResizeableWindowImpl6 c_D41B8A = iScrollable;
            IScrollable iScrollable = (ListItemContent$4)((Object)ResizeableWindowImpl6.o("s", (Object)ResizeableWindowImpl6.o("\u00fa", (Object)c_D41B8A, (long)8230892253323918933L, (long)l), (long)8224716147437548737L, (long)l));
            try {
                if (iScrollable != null) {
                    ResizeableWindowImpl6.o("s", (Object)ResizeableWindowImpl6.o("s", (Object)ResizeableWindowImpl6.o("$", (long)8231322209950869587L, (long)l), (long)8231177674221012787L, (long)l), (Object)ResizeableWindowImpl6.o("s", (Object)iScrollable, (long)8225663360749240088L, (long)l), (boolean)(5 >> 2), (long)8230446227219383204L, (long)l);
                }
            }
            catch (class_151 class_1512) {
                throw ResizeableWindowImpl6.o("\u00c6", (Object)class_1512, (long)8223653783158113603L, (long)l);
            }
        });
        ResizeableWindowImpl6.o("s", (Object)buttonComponent2, iScrollable -> {
            boolean bl;
            block12: {
                block11: {
                    ListItemContent$4 c_6D58C2;
                    boolean bl2;
                    block10: {
                        long l = c ^ 0x398CC304682AL;
                        bl2 = ResizeableWindowImpl3.field359();
                        ResizeableWindowImpl6 c_D41B8A = iScrollable2;
                        IScrollable iScrollable2 = iScrollable;
                        iScrollable = c_D41B8A;
                        try {
                            try {
                                c_6D58C2 = ((ResizeableWindowImpl6)iScrollable).field496.getSelectedItem();
                                if (!bl2) break block10;
                                if (c_6D58C2 != null) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw ResizeableWindowImpl6.e(class_1512);
                            }
                            c_6D58C2 = ((ResizeableWindowImpl6)iScrollable).field496.getSelectedItem();
                        }
                        catch (class_151 class_1513) {
                            throw ResizeableWindowImpl6.e(class_1513);
                        }
                    }
                    try {
                        try {
                            bl = c_6D58C2.string123();
                            if (!bl2) break block12;
                            if (!bl) {
                            }
                            break block11;
                        }
                        catch (class_151 class_1514) {
                            throw ResizeableWindowImpl6.e(class_1514);
                        }
                        return 3 >> 1;
                    }
                    catch (class_151 class_1515) {
                        throw ResizeableWindowImpl6.e(class_1515);
                    }
                }
                bl = false;
            }
            return bl;
        }, (long)-3811453264211135256L, (long)l);
        ComboContent comboContent2 = comboContent = new ComboContent(c_D41B8A2);
        ResizeableWindowImpl6.o("s", (Object)comboContent2, (Object)buttonComponent2, (Object)ResizeableWindowImpl6.o("$", (long)-3810616625195681465L, (long)l), (long)-3811039006035651660L, (long)l);
        ResizeableWindowImpl6.o("s", (Object)comboContent2, (Object)buttonComponent, (Object)ResizeableWindowImpl6.o("$", (long)-3810616625195681465L, (long)l), (long)-3811039006035651660L, (long)l);
        ResizeableWindowImpl6 c_D41B8A8 = c_D41B8A2;
        c_D41B8A2.field501 = new TabbedView((Window)c_D41B8A2, (List<WindowContent>)((Object)ResizeableWindowImpl6.o("\u00c6", (Object)ResizeableWindowImpl6.o("\u00fa", (Object)c_D41B8A2, (long)-3817599761381177494L, (long)l), (Object)iScrollable2, (Object)comboContent, (long)-3817237480417551442L, (long)l)));
        ResizeableWindowImpl6.o("s", (Object)ResizeableWindowImpl6.o("$", (long)-3811210247716158036L, (long)l), (Object)c_D41B8A2, (long)-3811011604805111350L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 e(class_151 class_1512) {
        return class_1512;
    }

    private static String f(byte[] byArray) {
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

    private static String d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x610E;
        if (p[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])q.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl6", exception);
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
            ResizeableWindowImpl6.p[n2] = ResizeableWindowImpl6.f(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return p[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableWindowImpl6.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5947;
        if (s[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = r[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])t.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    t.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl6", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ResizeableWindowImpl6.s[n2] = n3;
        }
        return s[n2];
    }

    private static int e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ResizeableWindowImpl6.e(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int K(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (D[n3] != null) {
            return n3;
        }
        Object object = u[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 5;
            case 1 -> 26;
            case 2 -> 53;
            case 3 -> 54;
            case 4 -> 57;
            case 5 -> 29;
            case 6 -> 30;
            case 7 -> 2;
            case 8 -> 46;
            case 9 -> 37;
            case 10 -> 49;
            case 11 -> 59;
            case 12 -> 41;
            case 13 -> 62;
            case 14 -> 13;
            case 15 -> 25;
            case 16 -> 44;
            case 17 -> 18;
            case 18 -> 31;
            case 19 -> 58;
            case 20 -> 8;
            case 21 -> 1;
            case 22 -> 38;
            case 23 -> 32;
            case 24 -> 22;
            case 25 -> 9;
            case 26 -> 60;
            case 27 -> 33;
            case 28 -> 42;
            case 29 -> 21;
            case 30 -> 35;
            case 31 -> 15;
            case 32 -> 10;
            case 33 -> 3;
            case 34 -> 23;
            case 35 -> 11;
            case 36 -> 16;
            case 37 -> 36;
            case 38 -> 27;
            case 39 -> 48;
            case 40 -> 24;
            case 41 -> 45;
            case 42 -> 4;
            case 43 -> 50;
            case 44 -> 34;
            case 45 -> 7;
            case 46 -> 40;
            case 47 -> 51;
            case 48 -> 28;
            case 49 -> 19;
            case 50 -> 39;
            case 51 -> 63;
            case 52 -> 20;
            case 53 -> 56;
            case 54 -> 55;
            case 55 -> 61;
            case 56 -> 14;
            case 57 -> 12;
            case 58 -> 47;
            case 59 -> 52;
            case 60 -> 17;
            case 61 -> 0;
            case 62 -> 6;
            default -> 43;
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
        ResizeableWindowImpl6.D[n3] = new String(cArray);
        return n3;
    }

    private static void j() {
        Object[] objectArray = u;
        u[0] = "\u001a\t4V\u001e3\u0006\u00136\n\u0004'\u0016\u0010}\u001b\u0000/\u0010\u0015'V\r6\u001cU&\u0011B1\u001c\u00157\u0017\u001bh\u0003\u00126\u000fB\n\u001c\b'.\u0005#\u0002";
        objectArray[1] = Void.TYPE;
        ResizeableWindowImpl6.D[1] = "java/lang/Void";
        objectArray[2] = " BfO~5<Xd\u0013d!,[/\u0002`)*^uOe-?\\/\u0424";
        objectArray[3] = "\u001a\u0014\u0001PDL\u001a\u0014\u0016\fHC\u0000_\u0016\u0012HV\u0007.DK\u0018";
        objectArray[4] = "%\r\u000b\u0007/o;\u0005\u0011H@h=\r\u0004*hi;";
        objectArray[5] = "g9\u001c\u0001p&l6\rN\u0011(g=\t\u0014";
        objectArray[6] = Boolean.TYPE;
        ResizeableWindowImpl6.D[6] = "java/lang/Boolean";
        objectArray[7] = "|)|^\u001fA`3~\u0002\u0005Up05\u0013\u0001]v5o^\u0004Yc75\u02f1";
        objectArray[8] = "FXbgjVXPx(\bJ_M";
        objectArray[9] = "].#,\u0002MC&9ceLR=49CJ";
        objectArray[10] = "\u001c\"\u0012\u001c\u0016\u0012\u00008\u0010@\f\u0006\u0010;[Q\b\u000e\u0016>\u0001\u001c\r\n\u0003<[\u03e1";
        objectArray[11] = "F}d>\u0012$Zgfb\b0Jd-s\f8Law>\u043f";
        objectArray[12] = "\u0005~CzFT\u0019dA&\\@\tg\n7XH\u000fbPzUQ\u0003\"Q=\u001aV\u0003b@;C\u000f\u001ceA#\u001au\u000bnF1Pw\u0003iS";
        objectArray[13] = "wt\u0005~(1kn\u0007\"2%{mL36-}h\u0016~;4q(\u0011))0}kL\u0019\r-vb\r'\u0017%vg\u00055(";
        objectArray[14] = "iwO\u001d\u0010(umMA\n<en\u0006P\u000e4ck\\\u001d\u0003-o+NV\u0003)swM\u001d\u00154haGDL\nokL\\\u0015";
        objectArray[15] = "dUc/1[xOas+OhL*b/GnIp/\"^b\tVt0FnUL` EJwM";
        objectArray[16] = "y\u0018&6Z?r\u00177y''a\u0010>0";
        objectArray[17] = "1~PcUp-dR?Od=g\u0019.Kl;bCcFu7\"B$\tr7bS\"P+=cY9Bk*\"{$Tq\u0017xR dj0xR#S";
        objectArray[18] = ")Qr|\u001a{5Kp \u0000o%H;1\u0004g#Ma|\u0001c6O;\u04de";
        objectArray[19] = "\\A\tu\u0006\u0003@[\u000b)\u001c\u0017PX@8\u001b\u0004V\u001d\u00024\u0013\u0011Z]\tu=:\\T";
        objectArray[20] = "F\u0002}R\u0006o3\"v]\u0017 R,}V\u0013z&";
        objectArray[21] = "\u0011[ms2d\rAo/(p\u001dB$>,x\u001bG~s!a\u0017\u0007\u007f4nf\u0017Gn27?\u001dFd)%\u007f\n\u0007I2-s\u0011je34t\u0010]";
        objectArray[22] = "8\u0004^o\u0012\u0018$\u001e\\3\b\f4\u001d\u0017\"\f\u00042\u0018Mo\u0001\u001d>XL(N\u001a>\u0018].\u0017C4\u0019W5\u0005\u0003#Xn(\u000e\t8\u0001z.\u000e\u00192\u0018M";
        objectArray[23] = "P\u0015<\u0004TnL\u000f>XNz\\\fuIJrZ\t/\u0004GkVI.C\blV\t?EQ5\\\b5^CuKI\u0018EKyP$4DR~Q\u0013\u007fkHxW\b)yO\u007fZ";
        objectArray[24] = "O\u001fDC\u0017;S\u0005F\u001f\r/C\u0006\r\u000e\n<ECF\u001b\u0000 TCf\u001b\u0000 T/V\u001e";
        objectArray[25] = "\u007fK`\u001f3+cQbC)?sR)R-7uWs\u001f .y\u0017rXo)yWc^6pfPbFo\u0012yJsg(;g\u001dD^-+}W";
        objectArray[26] = "Z3:Jf8F)8\u0016|,V*s\u0007x$P/)Ju=\\o;\u0001u9@38Jc$[%2\u0013:\u001fP24\u001eq,W-83}#Q.*";
        objectArray[27] = Double.TYPE;
        ResizeableWindowImpl6.D[27] = "java/lang/Double";
        objectArray[28] = "R\bULzfN\u0012W\u0010`r^\u0011\u001c\u0001gaXT^\rotT\u0014ULD|Z\u001dW\u0010";
        objectArray[29] = "3\tFz,//\u0013D&6;?\u0010\u000f7239\u0015Uz?*5UG1?.)\tDz=51\u0016@::t=\tFz\u0017.9\u0016s18?.\u001eO7;";
        objectArray[30] = "\r\u001dcJXw\u0011\u0007a\u0016Bc\u0001\u0004*\u0007Fk\u0007\u0001pJKr\u000bAv\u0001Df\u0007\u001d*\u0003Xc\u0012\u0007m\u0007\u0004K%\u001de\u0014Bk\u0001";
        objectArray[31] = "Z3\u001f\\5\u001aF)\u001d\u0000/\u000eV*V\u0011+\u0006P/\f\\&\u001f\\o\r\u001bi\u0018\\/\u001c\u001d0AV.\u0016\u0006\"\u0001Ao\u001b\u001d*\u001fZ/\u001d\u001c3Aw4\f\u0006(\u0001v.\u0015\u0002(\u0001P/\f";
        objectArray[32] = "epk?^={xqp\u0016=ari7\u001f&!Ao;\u0014!lpi;";
        objectArray[33] = "B\u0018Co\"\u0011\\\u0010Y j\u0011F\u001aAgc\n\u0006:Z`\u007f\u0011E\u001cG";
        objectArray[34] = "\fe\u000eI}n\u0010\u007f\f\u0015gz\u0000|G\u0004cr\u0006y\u001dInk\n9\u001c\u000e!^\u000fr\u0004\u0002ao!v\u001a\u0002";
        objectArray[35] = "-\u001aL)ms(U|!/\u007f";
        objectArray[36] = "\u001d\n\n8A~\u0001N\u0002RQj\u0004W\n.+x\u0013\u0001\u0017.Gw\u0003^p";
        objectArray[37] = "KDrn&!\u0015\u0005\".F/r\u0007wyy!\nEy(<BHSr-%:\n]#hF";
        objectArray[38] = ".o8P\u0003B%.=Sz\u04bdE.7W\u001c@(j7\\C$";
        objectArray[39] = "\u0015\u001f`\u0000H$NIe\u00043'BL\f\u0004HpSPhB\u0003.\u0010 0TJ(JMtTAw.";
        objectArray[40] = "izFd'*2,C`\\+6(C!\\?>tM'00.+*";
        objectArray[41] = "b ]xo)t.\f?\u0017q`sz#qdayMDyzvq[9){jo1+,h6bX>wum\u001fN(&\u007fpsA8y\u0018";
        objectArray[42] = "j\nd,/A6Q*sKYw[/z1C`\\T*0\u001cwA0l{B41+}zEv]$m%\"";
        objectArray[43] = "6)\u0017:\u001c=u?\u0017e}\u00df\u000bx\u000b)\r=6,\u000el\u001a\f";
        objectArray[44] = "2BA8L\u00022\u0019J;4\u0015aSO^\u000f\b2^C:ICl\u001d3";
        objectArray[45] = "\u00144v\u0010\u0002J\u001bi>\u001ci\u0386+6l\u0018\u000fIFrl\u0013P-";
        objectArray[46] = "\u0013\fHurV\u001c\u001d\u001c~\u0016\u051e,\u0011\u001e2j\u000fA\u0014\u001ati";
        objectArray[47] = "o\u0019`E$_zB}\u001eYlAmP#YY;R*\u00020L`Oq";
        objectArray[48] = ">\u001d\b/IMj\u0018M8x\u0011\u007f\u0016\u000f6\u0004\u0017y{K>\n\u0016{\nKe\u0001\u0015\u0003";
        objectArray[49] = ".J{F\u001aevNhF\u007fa\"UT\u0018\u0019E.Em\u0019\u007f{2Bt@\u0000b2U,y\u0000v~Nm\u0015\u000ff!)";
        objectArray[50] = "Tv4gV7T-?d.&\u0003l\u0000l^:j+-xH\"\u0007o-s\u0017F";
        objectArray[51] = "\u000e9YC\f\n\u0015yH\u0017k\u0011\u00079bU\u0006\u0006\u000b.SS\u0006j\u000f(X\u0013\u0019\u0003\u0018zX\u001ek\u0015\u0006t]S\u0007\u001a\u0016+:";
        objectArray[52] = "_\u001eUy\r;CZ]\u0013\b/A\u007fBw\n)AICR\u001b/X$D/\u00078[IVp\u000b\"=";
        objectArray[53] = "fN\u001f;'\u000f`H\f8G\flE\u001e)*`=J\n3#\ryJ\u0001lG";
        objectArray[54] = "\fy:U9/\u0010=2?(;\u0012\u000f-[>*\u0003\b)[7<\u0007(#?5m\u0001z1\u0002#;\u001e3@@?g\t?,O/8n";
        objectArray[55] = "&0%\u0014c@)!q\u001f\u0007\u0562\u0019.r\u001e:@zr)Pe";
        objectArray[56] = "9}\u007f\u007f\t\u0015g</?i\u0431\u0000=mh\u0015\u0016cc,8U";
        objectArray[57] = "\n+\u0006\u0003\u0006`\u0001j\u0003\u0000\u007f\u0510a<Y\u0010\u001f\u007fQ2[\u0002O\u0006";
        objectArray[58] = "o\u0006mw0&<JgzH:kF]&$-k\\\u001d{#8`^p?#3?:b+y&zVm;&A";
        objectArray[59] = ";;8<c\u0001/=7yZU-.;\u007fZRl9<|j\\n+l\u00056I%1&=kS<6\\z6\t0(0u&VW";
        objectArray[60] = "zByVk\"f\u0006q<h7t3dX|>~xi\u0007l;aHg\u0005~k\u0018\u0018{Lb9g\u001d2Sg[";
        objectArray[61] = "\u001bd;@\u000eGE%k\u0000n\u0478\"b<\r\tXNm,Rn";
        objectArray[62] = "\r1\u0001S\u0001NY4DD0\u001a\\;|\u0018KMM'\u0018^\u0000\u0013\u000eW@HI\u0015T:\u0004HBJ0";
        objectArray[63] = " B\u000f\u007fa^~\u0003_?\u0001\u047f\u0019\u0000[o>Fs[\rj:";
        objectArray[64] = "!22mup\u007fsb-\u0015\u0489\u0018{6||(w&'`k";
        objectArray[65] = "8\r;'^Kl\b~0o\u0011kk},Q\u000bu\u000f;g\u000fH\u0005P=i\u0012\u0006a\u0016v7Qv>\u0010x*\u001f\u0012x[&ioKc\u00166fR\u001ffS!W";
        objectArray[66] = "\u0001?E0\u0000\\Y;V0eX\r jn\u0003c\r=@o\u0019#\u0001!Dj\\\\\u0018!S2e\\\fmHs\tS\u001c2/";
        objectArray[67] = "\"4>)\u00058xji6t}tux5+duab2tl/}55\u0013?cw8M\u000bi\"jy!\u0004y}\r";
        objectArray[68] = "2C\r\u00079$.VD\f\u0007uQPO\rg a^M\u001f7Y;\u0001\u0019\u0000~i5\u0003\u000bP\u0007";
        objectArray[69] = "\b|W\u0002=GKjW]\\\u01885z\u0016\u0001<\u000f\u0005t\u0014\u0013lv\t{T\n8\u001bM{_U\\\tY!J\u00100\u0006I~-";
        objectArray[70] = "\u0014-,,\u007fSGa&!\u0007O\u0010m\u001dw`R}u6&i\b\u0004u<\u007f;4\u0002}m{{X\rm2\u001c";
        objectArray[71] = "9V\u0000!z\riW\u001c?\u0010\u001f:H1(v\f:D\u0006\n}\u0016*4G)m\u0000f\t\u0013,(\u0017W";
        objectArray[72] = "\\lq;]\rS}%09\u010bc/q{W\bRlg{\bi";
        objectArray[73] = "d$\u000e/F=o=\fp7,`!!)Q/j\";!Q*b0\u0004H\u0006z69\u000fu\\$a&~";
        objectArray[74] = "r/\u001d9H\u0006}>I2,\u03aaMn\u000fo\u0016\u0006)a\u001e;\u001d";
        objectArray[75] = "\n\u001b(R45\u0001Z-QM\u008ea\u0001#@#3\u000e\u0007%S ";
        objectArray[76] = "+S/\u0005\u00134u\u0012\u007fEs\u0420\u0012H~\u0003\u0019=kT:\u000b";
        objectArray[77] = "\r?\u001f\u0017Y_\u0002bW\u001b2\u01292=\u0005\u001fT\\_y\u0005\u0014\u000b8";
        Object[] objectArray2 = objectArray;
        objectArray[78] = "\u007f\u0013\u0017L\u0013N}\u001a\\_)\u000b\u0018A\\@I^(O^R\u0019'r\u0010\nMP\u0017|\u0012\u0018\u001d)";
    }

    private static Class L(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ResizeableWindowImpl6.K(l, l2);
            object = u[n];
            try {
                if (!(object instanceof String)) break block2;
                ResizeableWindowImpl6.u[n] = clazz = Class.forName(D[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field s(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field t(Class clazz, String string, Class clazz2) {
        Field field = ResizeableWindowImpl6.s(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ResizeableWindowImpl6.t(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field M(long l, long l2) {
        int n = ResizeableWindowImpl6.K(l, l2);
        Object object = u[n];
        if (object instanceof String) {
            String string = D[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableWindowImpl6.L(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableWindowImpl6.L(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableWindowImpl6.s(clazz3, string2, clazz2)) != null) {
                    ResizeableWindowImpl6.u[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableWindowImpl6.t(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableWindowImpl6.u[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableWindowImpl6.L(384208467935082L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method s(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method t(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ResizeableWindowImpl6.s(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ResizeableWindowImpl6.t(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method N(long l, long l2) {
        int n = ResizeableWindowImpl6.K(l, l2);
        Object object = u[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = D[n];
                int n3 = string2.indexOf(8);
                clazz3 = ResizeableWindowImpl6.L(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableWindowImpl6.L(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableWindowImpl6.s(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableWindowImpl6.u[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableWindowImpl6.L(384208467935082L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableWindowImpl6.t(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableWindowImpl6.u[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableWindowImpl6.L(384208467935082L, 0L);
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

    private static MethodHandle j(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fa' || c == 'L' || c == '$' || c == '\u00fe') {
                field = ResizeableWindowImpl6.M(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findSetter(clazz, string2, clazz2) : (c == '$' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ResizeableWindowImpl6.N(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 's' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object j(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ResizeableWindowImpl6.j(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite o(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl6.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl6.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl6.class, "j", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

