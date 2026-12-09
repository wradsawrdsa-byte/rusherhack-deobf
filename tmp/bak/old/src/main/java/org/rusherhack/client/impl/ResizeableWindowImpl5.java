/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.PrintStream;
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
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.CheckBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.ComboBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ScrollableView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.PopupWindowImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ResizeableWindowImpl5
extends ResizeableWindow {
    private final List<WindowContent> field100;
    private final ScrollableView field340;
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
        long l = c ^ 0x72001454851AL;
        return this.field340;
    }

    public ResizeableWindowImpl5(String object, double d, double d2) {
        block5: {
            boolean bl;
            long l;
            block7: {
                block6: {
                    l = c ^ 0x61EE4AC4B373L;
                    ResizeableWindowImpl5 c_C2F359 = arrayList;
                    ArrayList arrayList = object;
                    Object object2 = object = c_C2F359;
                    Object object3 = object;
                    ((ResizeableWindowImpl5)object2).field100 = new ArrayList<WindowContent>();
                    Object object4 = object;
                    Object object5 = object;
                    ((ResizeableWindowImpl5)object3).field340 = new ScrollableView((Window)object5, (List<? extends WindowContent>)((Object)ResizeableWindowImpl5.o("\u00ef", (Object)object5, (long)505782896321576129L, (long)l)));
                    long unused0 = 0x70B5BF8F91201FCL ^ l;
                    long unused1 = 0x2977CAFBD8201830L ^ l;
                    ResizeableWindowImpl5.o("\u00c0", (Object)ResizeableWindowImpl5.o("\u00ef", (Object)object2, (long)506318743904473205L, (long)l), (Object)ResizeableWindowImpl5.o("\u00d1", (Object)new ContextAction((String)((Object)ResizeableWindowImpl5.o("\u00d1", "Scroll Up", (long)506922156474011191L, (long)l)), () -> {
                        long l = c ^ 0xADAF52680C2L;
                        this.field340.getScrollbar().setScrollOffset(0.0);
                    }), (Object)new ContextAction((String)((Object)ResizeableWindowImpl5.o("\u00d1", "Scroll Down", (long)506445015030819486L, (long)l)), () -> {
                        long l = c ^ 0x60187676DA88L;
                        this.field340.getScrollbar().scroll(100.0, 3 >> 2);
                    }), (long)506755015754155967L, (long)l), (long)505546513236827988L, (long)l);
                    long unused2 = 0x37BA39C895B31A66L ^ l;
                    arrayList = new ArrayList();
                    ResizeableWindowImpl5.o("\u00c0", arrayList, (Object)new ContextAction((String)((Object)ResizeableWindowImpl5.o("\u00d1", "Test1", (long)506922156474011191L, (long)l)), () -> {
                        long l = c ^ 0x12226F80670BL;
                        long unused0 = 0x4DC0B370BC0C3F74L ^ l;
                        System.out.println("Test");
                    }), (long)506805258044820894L, (long)l);
                    CallSite callSite = ResizeableWindowImpl5.o("\u00d1", (long)506954398165142873L, (long)l);
                    long unused3 = 0x506CA8A9D7F8EC7DL ^ l;
                    ResizeableWindowImpl5.o("\u00c0", arrayList, (Object)new ContextAction((String)((Object)ResizeableWindowImpl5.o("\u00d1", "Test2", (long)506445015030819486L, (long)l)), () -> {
                        long l = c ^ 0x1F052EBC4301L;
                        long unused0 = 0x21C13BB3A7EB1A76L ^ l;
                        System.out.println("Test");
                    }), (long)506805258044820894L, (long)l);
                    long unused4 = 0x66821E5D4692D8B2L ^ l;
                    ResizeableWindowImpl5.o("\u00c0", (Object)ResizeableWindowImpl5.o("\u00ef", (Object)object, (long)505782896321576129L, (long)l), (Object)new ButtonComponent((Window)object, (String)((Object)ResizeableWindowImpl5.o("\u00d1", "Test", (long)506922156474011191L, (long)l)), 100.0, 20.0, () -> {
                        long l = c ^ 0x335C81A11EB3L;
                        long unused0 = 0x59783E0481881704L ^ l;
                        System.out.println("Test is a cool test");
                    }), (long)506805258044820894L, (long)l);
                    long unused5 = 0x3AADA3D52E774CCCL ^ l;
                    ResizeableWindowImpl5.o("\u00c0", (Object)ResizeableWindowImpl5.o("\u00ef", (Object)object, (long)505782896321576129L, (long)l), (Object)new CheckBoxComponent((Window)object, (String)((Object)ResizeableWindowImpl5.o("\u00d1", "Checkbox", (long)506445015030819486L, (long)l)), (2 & 5) != 0), (long)506805258044820894L, (long)l);
                    CallSite callSite2 = ResizeableWindowImpl5.o("\u00ef", (Object)object, (long)505782896321576129L, (long)l);
                    String[] stringArray = new String[8];
                    long unused6 = 0x17E6CDF3E80E8E3L ^ l;
                    stringArray[5 >> 3] = ResizeableWindowImpl5.o("\u00d1", "Test1", (long)506922156474011191L, (long)l);
                    long unused7 = 0x65A1C3CF082C680FL ^ l;
                    stringArray[3 & 5] = ResizeableWindowImpl5.o("\u00d1", "Test2", (long)506445015030819486L, (long)l);
                    long unused8 = 0x5A5D5F05FE534706L ^ l;
                    stringArray[2] = ResizeableWindowImpl5.o("\u00d1", "Test3", (long)506922156474011191L, (long)l);
                    long unused9 = 0x53440F7F0730DB4DL ^ l;
                    stringArray[3] = ResizeableWindowImpl5.o("\u00d1", "Test4", (long)506445015030819486L, (long)l);
                    long unused10 = 0x146F16D743D1100EL ^ l;
                    stringArray[4] = ResizeableWindowImpl5.o("\u00d1", "Test5", (long)506922156474011191L, (long)l);
                    long unused11 = 0x74E2178B781E5285L ^ l;
                    stringArray[5] = ResizeableWindowImpl5.o("\u00d1", "Test6", (long)506445015030819486L, (long)l);
                    long unused12 = 0x27EB350205930F61L ^ l;
                    stringArray[6] = ResizeableWindowImpl5.o("\u00d1", "Test7", (long)506922156474011191L, (long)l);
                    long unused13 = 0x2DD309CC662CD39DL ^ l;
                    stringArray[7] = ResizeableWindowImpl5.o("\u00d1", "Test8", (long)506445015030819486L, (long)l);
                    CallSite callSite3 = ResizeableWindowImpl5.o("\u00f9", (long)505922044027438304L, (long)l);
                    ResizeableWindowImpl5.o("\u00d1", (Object)callSite3, (long)507202130540570524L, (long)l);
                    ResizeableWindowImpl5.o("\u00c0", (Object)callSite2, (Object)new ComboBoxComponent((Window)object, stringArray, ((PrintStream)((Object)callSite3))::println), (long)506805258044820894L, (long)l);
                    long unused14 = 0x477527C242CF19F1L ^ l;
                    ResizeableWindowImpl5.o("\u00c0", (Object)ResizeableWindowImpl5.o("\u00ef", (Object)object, (long)505782896321576129L, (long)l), (Object)new TextFieldComponent((Window)object, (String)((Object)ResizeableWindowImpl5.o("\u00d1", "Username", (long)506922156474011191L, (long)l)), 100.0, (3 ^ 3) != 0), (long)506805258044820894L, (long)l);
                    ComboContent comboContent = new ComboContent((Window)object);
                    long unused15 = 0x31FCFECE91EA1521L ^ l;
                    TextFieldComponent textFieldComponent = new TextFieldComponent((Window)object, (String)((Object)ResizeableWindowImpl5.o("\u00d1", "Password", (long)506445015030819486L, (long)l)), 100.0, (3 & 5) != 0);
                    long unused16 = 0x7A232EAD633AA3F2L ^ l;
                    ButtonComponent buttonComponent = new ButtonComponent((Window)object, (String)((Object)ResizeableWindowImpl5.o("\u00d1", "Login", (long)506922156474011191L, (long)l)), () -> {
                        long l = c ^ 0x31AA62E71DF2L;
                        RusherHackAPI.getWindowManager().popupWindow(new PopupWindowImpl());
                    });
                    ComboContent comboContent2 = comboContent;
                    ResizeableWindowImpl5.o("\u00c0", (Object)comboContent2, (Object)textFieldComponent, (long)507131294431564769L, (long)l);
                    ResizeableWindowImpl5.o("\u00c0", (Object)comboContent2, (Object)buttonComponent, (Object)ResizeableWindowImpl5.o("\u00f9", (long)506194251406463674L, (long)l), (long)506676491637675358L, (long)l);
                    ResizeableWindowImpl5.o("\u00c0", (Object)ResizeableWindowImpl5.o("\u00ef", (Object)object, (long)505782896321576129L, (long)l), (Object)comboContent, (long)506805258044820894L, (long)l);
                    int n = 3 ^ 3;
                    CallSite callSite4 = callSite;
                    int n2 = n;
                    while (true) {
                        TextComponent textComponent;
                        if (n2 >= 25) break;
                        TextComponent textComponent2 = textComponent = new TextComponent((Window)object);
                        ResizeableWindowImpl5.o("\u00c0", (Object)textComponent2, arrayList, (long)505546513236827988L, (long)l);
                        long unused17 = 0x27FBDCD6CA4F16A9L ^ l;
                        ResizeableWindowImpl5.o("\u00c0", (Object)textComponent2, (Object)("Hello window! " + n), (long)506037409667088631L, (long)l);
                        ResizeableWindowImpl5.o("\u00c0", (Object)ResizeableWindowImpl5.o("\u00ef", (Object)object, (long)505782896321576129L, (long)l), (Object)textComponent, (long)506805258044820894L, (long)l);
                        n2 = ++n;
                    }
                    try {
                        try {
                            if (callSite4 != false) break block5;
                            if (ResizeableWindowImpl5.o("\u00d1", (long)506433702030041038L, (long)l) == false) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw ResizeableWindowImpl5.o("\u00d1", (Object)class_1512, (long)507064940636275906L, (long)l);
                        }
                        bl = false;
                        break block7;
                    }
                    catch (class_151 class_1513) {
                        throw ResizeableWindowImpl5.o("\u00d1", (Object)class_1513, (long)507064940636275906L, (long)l);
                    }
                }
                bl = true;
            }
            ResizeableWindowImpl5.o("\u00d1", (boolean)bl, (long)506234466893402428L, (long)l);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2467;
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
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl5", exception);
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
            ResizeableWindowImpl5.p[n2] = ResizeableWindowImpl5.f(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return p[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableWindowImpl5.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1C53;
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
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl5", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ResizeableWindowImpl5.s[n2] = n3;
        }
        return s[n2];
    }

    private static int e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ResizeableWindowImpl5.e(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl5" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 59;
            case 1 -> 16;
            case 2 -> 40;
            case 3 -> 44;
            case 4 -> 3;
            case 5 -> 58;
            case 6 -> 7;
            case 7 -> 14;
            case 8 -> 11;
            case 9 -> 1;
            case 10 -> 48;
            case 11 -> 15;
            case 12 -> 0;
            case 13 -> 26;
            case 14 -> 47;
            case 15 -> 45;
            case 16 -> 37;
            case 17 -> 8;
            case 18 -> 46;
            case 19 -> 32;
            case 20 -> 60;
            case 21 -> 22;
            case 22 -> 36;
            case 23 -> 43;
            case 24 -> 63;
            case 25 -> 2;
            case 26 -> 33;
            case 27 -> 39;
            case 28 -> 13;
            case 29 -> 17;
            case 30 -> 28;
            case 31 -> 55;
            case 32 -> 61;
            case 33 -> 5;
            case 34 -> 53;
            case 35 -> 42;
            case 36 -> 62;
            case 37 -> 38;
            case 38 -> 50;
            case 39 -> 25;
            case 40 -> 51;
            case 41 -> 18;
            case 42 -> 27;
            case 43 -> 29;
            case 44 -> 24;
            case 45 -> 30;
            case 46 -> 19;
            case 47 -> 31;
            case 48 -> 20;
            case 49 -> 34;
            case 50 -> 41;
            case 51 -> 4;
            case 52 -> 6;
            case 53 -> 57;
            case 54 -> 52;
            case 55 -> 9;
            case 56 -> 35;
            case 57 -> 56;
            case 58 -> 21;
            case 59 -> 54;
            case 60 -> 10;
            case 61 -> 12;
            case 62 -> 49;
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
        ResizeableWindowImpl5.D[n3] = new String(cArray);
        return n3;
    }

    private static void j() {
        Object[] objectArray = u;
        u[0] = "~<)Z_rb&+\u0006Efr%`\u0017Ant :ZLwx`;\u0000Dkb`\u0007\u0000HjD:'\u0018^";
        objectArray[1] = ":g\u0011\u0002D\u00041h\u0000M9\u001c\"o\t\u0004";
        objectArray[2] = "\u000e37\u0013\u0004D\u000b|\u0011\u0000CC\u0010\u00015\u0000OL\t";
        objectArray[3] = Void.TYPE;
        ResizeableWindowImpl5.D[3] = "java/lang/Void";
        objectArray[4] = "IR{E+\u001aB]j\nV\u000fPGhI";
        objectArray[5] = "\u0001PV\\[p\u001dJT\u0000Ad\rI\u001f\u0011El\u000bLE\\Hu\u0007\fD\u0006@i\u001d\f^\u0010C`\rVB\\zf\u001cM]\u001eKd\u001c";
        objectArray[6] = Double.TYPE;
        ResizeableWindowImpl5.D[6] = "java/lang/Double";
        objectArray[7] = "xu=M#Ydo?\u00119Mtlt\u0000=Eri.M8Agkt\u0441";
        objectArray[8] = "uO\u0017\u000e\u0001>iU\u0015R\u001b*yV^C\u001f\"\u007fS\u0004\u000e\u0012;s\u0013\u0005I]<sS\u0014O\u0004elT\u0015W]\u0018yO\u001fL\u001f*xQ\u0015v\u001a.m";
        objectArray[9] = Boolean.TYPE;
        ResizeableWindowImpl5.D[9] = "java/lang/Boolean";
        objectArray[10] = "j\nzM\u0002Mj\nm\u0011\u000eBpAm\u000f\u000eWw0?V^";
        objectArray[11] = "6\u001fd\u001dwq*\u0005fAme:\u0006-Pim<\u0003w\u001dli)\u0001-\u013b";
        objectArray[12] = "\u0000d@}\u007fD\u001elZ2\u001eS\u0000`Uh\"";
        objectArray[13] = "p]y\u0012Qx{Rh]0vpYl\u0007";
        objectArray[14] = "n\t:k3\u0013r\u001387)\u0007b\u0010s&-\u000fd\u0015)k \u0016hU(,o\u0011h\u00159*6Hb\u001431$\buU\u001e*,\u0004n82+5\u0003o\u000f";
        objectArray[15] = "E.|\u0007'LY4~[=XI75J9PO2o\u00074ICrn@{NC2\u007fF\"\u0017I3u]0W^rL@;]E+XF;MO2o";
        objectArray[16] = "z\u0003\f;\u000e!d\u000b\u0016tl=c\u0016";
        objectArray[17] = "h.B^qit4@\u0002k}d7\u000b\u0013oub2Q^blnrP\u0019-kn2A\u001ft2d3K\u0004frsrf\u001fn~h\u001fJ\u001ewyi(\u00011m\u007fo3W#jxb";
        objectArray[18] = ")Q~^\u0004\u000f5K|\u0002\u001e\u001b%H7\u0013\u001a\u0013#Mm^\u0017\n/\rl\u0004\u001f\u00165\rv\u0012\u001c\u001f%Wj^&\u0016'Z|\u0002?\u00146Vm";
        objectArray[19] = "(\u0019m\u001bE\u007f4\u0003oG_k$\u0000$VXx\"EyPC~.\u0005m\u001bdo3\u001fc[P";
        objectArray[20] = "\u0007?hPc\u0003\u001b%j\fy\u0017\u000b&!\u001d}\u001f\r#{Pp\u0006\u0001cz\u0017?\u0001\u0001#k\u0011fX\u000b\"a\nt\u0018\u001ccl\u0011|\u0006\u0007#j\u0010eX<(w\nR\u0019\u0005=`\u0010t\u0018\u001c";
        objectArray[21] = "u FV!\\i:D\n;Hy9\u000f\u001b?@\u007f<UV2Ys|R\u0001 ]\u007f?\u000f1\u0004@t6N\u000f\u001eHt3F\u001d!";
        objectArray[22] = "9QQj\u0005\u0018%KS6\u001f\f5H\u0018'\u001b\u00043MBj\u0016\u001d?\rP!\u0016\u0019#QSj\u0000\u00048GY3Y:?MR+\u0000";
        objectArray[23] = "2\u0019_\"\r\u001c.\u0003]~\u0017\b>\u0000\u0016o\u0013\u00008\u0005L\"\u001e\u00194Ejy\f\u00018\u0019pm\u001c\u0002\u001c;q";
        objectArray[24] = "qW} \u001d^-\u0005)fqZLY$#\r] \u0016u1\u00187s[`&\u001b[<\nr3q";
        objectArray[25] = "\u0010N\u000b[\u001eSMI\u0007\u001apW K\u001f_\u0013O@\u0007X\u0014\u00142";
        objectArray[26] = "p\u000fg\u0013<X<\\|[\u0007\u0013-\u001b|\u0003}\u0004\u0006\u0005g$z\r$b0\u0000h\u0006q\bl\u0003xP@Sc\rhX*\u000f`\u001d>i";
        objectArray[27] = "TY/W\u000f[GT(\u0017}[Q_\r\f\u001bNPU:k\u0014B\\\r7\u0000\u0012RV\bFQ\u0017\\\f\u000e+V\u0000\u000eM3";
        objectArray[28] = "LE\u001c\u000eb_I\u000b\n^\t_H{R\u0000fW\u0017\u0011\u000e\u0003v\u0001&J\u0001\rf\tL\u0016\u0002\u001d08LE\u001c\u000eb_I\u000b\n^\t";
        objectArray[29] = "Ap?#rTR}8c\u0000TDv\u001dxfAE|*\u001fiMI$'to]C!Vu|FJff/yFK\u001alun\f\u0015wkb<M(";
        objectArray[30] = "\u0015a(p\u001ar\n u@D\u000eM(|0\u000bn\u0019)z:h7Mzg#\bcL|m@";
        objectArray[31] = "W\u0006\u0000 \u0011\u0001RH\u0016pz\u000fQT\u007f}\u0018\tR\t\u0015!\u001b\u0019\u00048A2C\u0005@X\ru\b\u0002=";
        objectArray[32] = "\\\u001da\b\u001c\u0014\n\u0005 U#E7Xb\\S\nW\fcZYi\u000eX0G@\tZY6M#";
        objectArray[33] = "\u000fiHdr~\u001eo\t8\u000e\u03c5c;Ocmc\u0003w\b(j\u001e";
        objectArray[34] = "i0o\u0014l(3'r\u0015Q-*(oQ53Pp0F!60$1@+Uj#g\u001cl8m45]Q";
        objectArray[35] = "\u0012e(\fr/\u0014ea\u0010\u0017,De\n\u0018m0M}\u0016\u001dy,DeQOxjQd3\u000bunO\u0019k\u0019yf\u0014tl\u000e+')";
        objectArray[36] = "Us<9e#\u000fv<8\u0019I~@\u0007\u0007\u0019yCt%')#Ft$";
        objectArray[37] = "#\u000b))#\b?\u0007+\"[\u0002)\r7!\u0004\u001b(\u0019-&[\u0014\"\u001b8&0E3K4Ya\u0010 Dw4f\u0007r\u0005J";
        objectArray[38] = "CK(%x\t\u001f\u0019|c\u0014\u0312~G3?$]N\u0017v4*";
        objectArray[39] = "\u0003\u0007W/cv\u0012\u0001\u0016s\u001f\u01f2oUP(|k\u000f\u0019\u0017c{\u0016U\u0001@ \"{R\u0016\u0012a\u001f";
        objectArray[40] = "\u0005b\u001a}-3XyJ+S,Bnt{*-\u0006/\t!=0\u0007";
        objectArray[41] = "EP\u0007V\t\r\u0013Z[C5\u000eG\u0017;RS\rM\u0014!ZS\bE\u0006\u001e3X\u001fI\u001b\u001cAD\u0013K\u0010d";
        objectArray[42] = "\u0017D0\u0005\u0012\u0007G@=\u000fu\u0015\u0017\u0002\u0002S\u0005\u0012zGgU\u0005\r\u001a\u0013fS\u000fn@\u00140\u000fH\u0003G\u0003bNu";
        objectArray[43] = "\u001a;\t\u0005\u0003!J~\u0002\u000b>~J82^DvC \u0003\\D\u0011\u001c8\u0010J[i\u001a8YV>";
        objectArray[44] = "ZWv@:\u001a\\W?\\_\u0019\nQh[;b]D2G\"\u0000\u0019I6Y_\\\u001f\u0012lB?\u0010XYk?e\b\u000f\u001a2Rb\u001f][\u000f";
        objectArray[45] = "Q\u000bbDW:W\u001bhA&*U\u0007H\u001d@-U\u000b\u007f?K7E{iDY=S\u001cl\nOm8Ai\u0014\u0017lUF~FVQ";
        Object[] objectArray2 = objectArray;
        objectArray[46] = "^O9()E\u0002\u001dmnE\u0164c\u0014c-)G\u0004\u0011-;y";
    }

    private static Class L(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ResizeableWindowImpl5.K(l, l2);
            object = u[n];
            try {
                if (!(object instanceof String)) break block2;
                ResizeableWindowImpl5.u[n] = clazz = Class.forName(D[n]);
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
        Field field = ResizeableWindowImpl5.s(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ResizeableWindowImpl5.t(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field M(long l, long l2) {
        int n = ResizeableWindowImpl5.K(l, l2);
        Object object = u[n];
        if (object instanceof String) {
            String string = D[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableWindowImpl5.L(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableWindowImpl5.L(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableWindowImpl5.s(clazz3, string2, clazz2)) != null) {
                    ResizeableWindowImpl5.u[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableWindowImpl5.t(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableWindowImpl5.u[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableWindowImpl5.L(968929916749345L, 0L);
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
        Method method = ResizeableWindowImpl5.s(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ResizeableWindowImpl5.t(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method N(long l, long l2) {
        int n = ResizeableWindowImpl5.K(l, l2);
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
                clazz3 = ResizeableWindowImpl5.L(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableWindowImpl5.L(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableWindowImpl5.s(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableWindowImpl5.u[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableWindowImpl5.L(968929916749345L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableWindowImpl5.t(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableWindowImpl5.u[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableWindowImpl5.L(968929916749345L, 0L);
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
            if (c == '\u00ef' || c == '\u00d8' || c == '\u00f9' || c == 's') {
                field = ResizeableWindowImpl5.M(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ef' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d8' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ResizeableWindowImpl5.N(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ResizeableWindowImpl5.j(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite o(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl5.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl5.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl5.class, "j", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

