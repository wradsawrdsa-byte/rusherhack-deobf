/*
 * Decompiled with CFR 0.152.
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
import net.minecraft.class_310;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.SplitView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.ListView$2;
import org.rusherhack.client.impl.RusherhackImpl14;
import org.rusherhack.client.impl.ListView$4;
import org.rusherhack.client.impl.ListItemContent$5;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ListItemContent$7;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class ResizeableWindow$2
extends ResizeableWindow {
    private final List<ListItemContent$7> field186;
    private final ListView$4 field58;
    private final List<ListItemContent$5> field158;
    private final ListView$2 string17;
    private static final int field148;
    private final WindowView field159;
    public final /* synthetic */ RusherhackImpl14 field204;
    private boolean invoke128;
    private static final int field400;
    private final TextFieldComponent field624;
    private static boolean string149;
    private static final long c;
    private static final String[] e;
    private static final String[] p;
    private static final Map q;
    private static final Object[] r;
    private static final String[] s;

    @Override
    public void onClose() {
        long l = c ^ 0x42474BDD6BB1L;
        RusherHackAPI.getWindowManager().closePopup(this);
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void tick() {

    }
    public ResizeableWindow$2(RusherhackImpl14 iClickable) {
        super(((ListSetting)RusherhackImpl14.field577(iClickable)).getDisplayString(), (float)((class_310)((Object)ResizeableWindow$2.e("s", (long)-5001534345401732666L, (long)l))).method_22683().method_4486() / RusherHackAPI.getThemeManager().getWindowHandler().getScale() / 2.0f - 275.0f, (float)((class_310)((Object)ResizeableWindow$2.e("s", (long)-5001534345401732666L, (long)l))).method_22683().method_4502() / RusherHackAPI.getThemeManager().getWindowHandler().getScale() / 2.0f - 200.0f, 550.0, 400.0);
        block4: {
            boolean bl;
            long l;
            block6: {
                block5: {
                    l = c ^ 0x717F6AA7BCF0L;
                    ResizeableWindow$2 c_1842E9 = iScrollable2;
                    CallSite callSite = ResizeableWindow$2.e("E", (long)-5002232985267114959L, (long)l);
                    c_1842E9.field204 = iClickable;
                    CallSite callSite2 = callSite;
                    ResizeableWindow$2 c_1842E92 = c_1842E9;
                    ResizeableWindow$2.e("\u00db", (Object)c_1842E92, (boolean)(3 >> 1), (long)-5003765240517887356L, (long)l);
                    ResizeableWindow$2 c_1842E93 = c_1842E9;
                    c_1842E92.field186 = ResizeableWindow$2.e("E", new ArrayList(), (long)-5003213659292910041L, (long)l);
                    ResizeableWindow$2 c_1842E94 = c_1842E9;
                    c_1842E93.field158 = ResizeableWindow$2.e("E", new ArrayList(), (long)-5003213659292910041L, (long)l);
                    ResizeableWindow$2 c_1842E95 = c_1842E9;
                    long unused0 = 0x38DC8B7F2C7F2CA2L ^ l;
                    ResizeableWindow$2 c_1842E96 = c_1842E9;
                    c_1842E92.string17 = new ListView$2(c_1842E96, (String)((Object)ResizeableWindow$2.e("E", "<enc:47fa54d>", (long)-5003870497999288467L, (long)l)), c_1842E96, (List)((Object)ResizeableWindow$2.e("\u00cf", (Object)c_1842E96, (long)-5003089481087240109L, (long)l)));
                    ResizeableWindow$2 c_1842E97 = c_1842E9;
                    long unused1 = 0x1B0F1643BAC44DA7L ^ l;
                    ResizeableWindow$2 c_1842E98 = c_1842E9;
                    c_1842E92.field58 = new ListView$4(c_1842E98, (String)((Object)ResizeableWindow$2.e("E", "Usuruqdl", (long)-5003870497999288467L, (long)l)), c_1842E98, (List)((Object)ResizeableWindow$2.e("\u00cf", (Object)c_1842E98, (long)-5003266574755054265L, (long)l)));
                    ResizeableWindow$2 c_1842E99 = c_1842E9;
                    long unused2 = 0x4B29719E827BDFB3L ^ l;
                    c_1842E92.field624 = new TextFieldComponent(c_1842E9, (String)((Object)ResizeableWindow$2.e("E", "Czqmsw", (long)-5003870497999288467L, (long)l)), 100.0);
                    ResizeableWindow$2.e("f", (Object)ResizeableWindow$2.e("f", (Object)ResizeableWindow$2.e("\u00cf", (Object)c_1842E92, (long)-5002847039431453401L, (long)l), (long)-5004866811658011306L, (long)l), object -> {
                        long l = c ^ 0x6DE5D8F6B5BBL;
                        ResizeableWindow$2 c_1842E9 = object2;
                        Object object2 = object;
                        object = c_1842E9;
                        ((ResizeableWindow$2)object).invoke128 = 3 >> 1;
                    }, (long)-5003312254905702278L, (long)l);
                    iClickable = new ComboContent(c_1842E9);
                    ResizeableWindow$2.e("f", (Object)iClickable, (Object)ResizeableWindow$2.e("\u00cf", (Object)c_1842E9, (long)-5002847039431453401L, (long)l), (long)-5002983585783654078L, (long)l);
                    SimpleView simpleView = new SimpleView(c_1842E9, new ArrayList());
                    ResizeableWindow$2.e("f", (Object)simpleView, (Object)ResizeableWindow$2.e("s", (long)-5002351143966233966L, (long)l), (long)-5001663058545901055L, (long)l);
                    ResizeableWindow$2.e("f", (Object)simpleView, (Object)ResizeableWindow$2.e("s", (long)-5004635700700167492L, (long)l), (long)-5005011987578546379L, (long)l);
                    ResizeableWindow$2 c_1842E910 = c_1842E9;
                    IScrollable iScrollable2 = new ButtonComponent(c_1842E910, (String)((Object)ResizeableWindow$2.e("E", "!", (long)-5003870497999288467L, (long)l)), () -> {
                        long l = c ^ 0x2100E2265300L;
                        ((ListItemContent$7)this.string17.getSelectedItem()).onDoubleClick();
                    });
                    ResizeableWindow$2.e("f", (Object)iScrollable2, iScrollable -> {
                        long l = c ^ 0x53461388F044L;
                        ResizeableWindow$2 c_1842E9 = iScrollable2;
                        IScrollable iScrollable2 = iScrollable;
                        iScrollable = c_1842E9;
                        try {
                            if (((ResizeableWindow$2)iScrollable).string17.getSelectedItem() != null) {
                                return (4 ^ 5) != 0;
                            }
                        }
                        catch (class_151 class_1512) {
                            throw ResizeableWindow$2.e(class_1512);
                        }
                        return false;
                    }, (long)-5004290434356974425L, (long)l);
                    ResizeableWindow$2 c_1842E911 = c_1842E9;
                    ButtonComponent buttonComponent = new ButtonComponent(c_1842E911, (String)((Object)ResizeableWindow$2.e("E", "#", (long)-5003870497999288467L, (long)l)), () -> {
                        long l = c ^ 0x5E84A4A81ACCL;
                        ((ListItemContent$5)this.field58.getSelectedItem()).onDoubleClick();
                    });
                    ResizeableWindow$2.e("f", (Object)buttonComponent, iScrollable -> {
                        long l = c ^ 0x45C9A4AF8BCL;
                        ResizeableWindow$2 c_1842E9 = iScrollable2;
                        IScrollable iScrollable2 = iScrollable;
                        iScrollable = c_1842E9;
                        try {
                            if (((ResizeableWindow$2)iScrollable).field58.getSelectedItem() != null) {
                                return (4 ^ 5) != 0;
                            }
                        }
                        catch (class_151 class_1512) {
                            throw ResizeableWindow$2.e(class_1512);
                        }
                        return false;
                    }, (long)-5004290434356974425L, (long)l);
                    SimpleView simpleView2 = simpleView;
                    ResizeableWindow$2.e("f", (Object)simpleView2, (Object)iScrollable2, (long)-5004814720616478551L, (long)l);
                    ResizeableWindow$2.e("f", (Object)simpleView2, (Object)buttonComponent, (long)-5004814720616478551L, (long)l);
                    iScrollable2 = new SimpleView(c_1842E9, new ArrayList());
                    try {
                        try {
                            long unused3 = 0x78113A427A4ED342L ^ l;
                            ResizeableWindow$2 c_1842E912 = c_1842E9;
                            SplitView splitView = new SplitView((String)((Object)ResizeableWindow$2.e("E", "l`syk", (long)-5003870497999288467L, (long)l)), c_1842E912, (WindowView)((Object)ResizeableWindow$2.e("\u00cf", (Object)c_1842E912, (long)-5003604276053115305L, (long)l)), simpleView, 20.0, (WindowView)((Object)ResizeableWindow$2.e("\u00cf", (Object)c_1842E9, (long)-5001389188233646989L, (long)l)));
                            IScrollable iScrollable3 = iScrollable2;
                            ResizeableWindow$2.e("f", (Object)iScrollable3, (Object)iClickable, (long)-5004814720616478551L, (long)l);
                            ResizeableWindow$2.e("f", (Object)iScrollable3, (Object)splitView, (long)-5004814720616478551L, (long)l);
                            ComboContent comboContent = new ComboContent(c_1842E9);
                            ResizeableWindow$2 c_1842E913 = c_1842E9;
                            ResizeableWindow$2.e("f", (Object)comboContent, (Object)ResizeableWindow$2.e("\u00cf", (Object)c_1842E913, (long)-5003604276053115305L, (long)l), (Object)ResizeableWindow$2.e("s", (long)-5002174342101644509L, (long)l), (long)-5003072793258162022L, (long)l);
                            ResizeableWindow$2.e("f", (Object)comboContent, (Object)ResizeableWindow$2.e("\u00cf", (Object)c_1842E913, (long)-5001389188233646989L, (long)l), (Object)ResizeableWindow$2.e("s", (long)-5002705319505330699L, (long)l), (long)-5003072793258162022L, (long)l);
                            ResizeableWindow$2 c_1842E914 = c_1842E9;
                            c_1842E9.field159 = new TabbedView((Window)c_1842E9, (List<WindowContent>)((Object)ResizeableWindow$2.e("E", (Object)iScrollable2, (long)-5002017703343264604L, (long)l)));
                            if (callSite2 == false) break block4;
                            if (ResizeableWindow$2.e("E", (long)-5004029374440132291L, (long)l) == false) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw ResizeableWindow$2.e("E", (Object)class_1512, (long)-5004708032886577901L, (long)l);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw ResizeableWindow$2.e("E", (Object)class_1513, (long)-5004708032886577901L, (long)l);
                    }
                }
                bl = true;
            }
            ResizeableWindow$2.e("E", (boolean)bl, (long)-5004234862282046595L, (long)l);
        }
    }

    @Override
    public WindowView getRootView() {
        long l = c ^ 0x61AFFE383716L;
        return this.field159;
    }

    @Override
    public boolean shouldSerialize(boolean bl) {
        boolean bl2 = bl;
        ResizeableWindow$2 c_1842E9 = this;
        return (3 ^ 3) != 0;
    }

    public static void invoke16(boolean bl) {
        string149 = bl;
    }

    public static boolean invoke19() {
        return string149;
    }

    public static boolean invoke86() {
        boolean bl = ResizeableWindow$2.invoke19();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw ResizeableWindow$2.e(class_1512);
        }
        return false;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7919;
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
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindow$2", exception);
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
            ResizeableWindow$2.p[n2] = ResizeableWindow$2.f(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return p[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableWindow$2.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindow$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int K(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 35;
            case 2 -> 1;
            case 3 -> 45;
            case 4 -> 13;
            case 5 -> 22;
            case 6 -> 48;
            case 7 -> 56;
            case 8 -> 8;
            case 9 -> 15;
            case 10 -> 20;
            case 11 -> 63;
            case 12 -> 4;
            case 13 -> 24;
            case 14 -> 11;
            case 15 -> 33;
            case 16 -> 6;
            case 17 -> 36;
            case 18 -> 40;
            case 19 -> 38;
            case 20 -> 41;
            case 21 -> 61;
            case 22 -> 7;
            case 23 -> 62;
            case 24 -> 29;
            case 25 -> 16;
            case 26 -> 0;
            case 27 -> 12;
            case 28 -> 34;
            case 29 -> 55;
            case 30 -> 32;
            case 31 -> 9;
            case 32 -> 19;
            case 33 -> 5;
            case 34 -> 21;
            case 35 -> 58;
            case 36 -> 46;
            case 37 -> 26;
            case 38 -> 52;
            case 39 -> 50;
            case 40 -> 57;
            case 41 -> 49;
            case 42 -> 39;
            case 43 -> 60;
            case 44 -> 14;
            case 45 -> 23;
            case 46 -> 54;
            case 47 -> 53;
            case 48 -> 18;
            case 49 -> 30;
            case 50 -> 10;
            case 51 -> 47;
            case 52 -> 25;
            case 53 -> 2;
            case 54 -> 51;
            case 55 -> 44;
            case 56 -> 3;
            case 57 -> 42;
            case 58 -> 27;
            case 59 -> 43;
            case 60 -> 37;
            case 61 -> 59;
            case 62 -> 17;
            default -> 28;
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
        ResizeableWindow$2.s[n3] = new String(cArray);
        return n3;
    }

    private static void j() {
        Object[] objectArray = r;
        r[0] = "7p|u&\u0004+j~)<\u0010;i588\u0018=lou=\u001c(n5\u0278";
        objectArray[1] = Boolean.TYPE;
        ResizeableWindow$2.s[1] = "java/lang/Boolean";
        objectArray[2] = "Ho_VA\"HoH\nM-R$H\u0014M8UU\u001aM\u001d";
        objectArray[3] = "\u0013\rY\u001a\u0012y\u000f\u0017[F\bm\u001f\u0014\u0010W\fe\u0019\u0011J\u001a\u0001|\u0015QK]N{\u0015\u0011Z[\u0017\"\n\u0016[CN@\u0015\fJb\ti\u000b";
        objectArray[4] = "Y\n\u001c6vdE\u0010\u001ejlpU\u0013U{hxS\u0016\u000f6ea_V\u000eq*f_\u0016\u001fws?U\u0017\u0015la\u007fBV7qwe\u007f\f\u001euG~X\f\u001evp";
        objectArray[5] = "\\Hl\u001f\u0000c@RnC\u001awPQ%R\u001e\u007fVT\u007f\u001f\u001b{CV%K";
        objectArray[6] = "a\u001dz9g|}\u0007xe}hm\u00043ty`k\u0001i9|d~\u00033\u03a5";
        objectArray[7] = "\u000f?R=Z\u001a\u0013%Pa@\u000e\u0003&\u001bpD\u0006\u0005#A=A\u0002\u0010!\u001b\u02a6";
        objectArray[8] = Void.TYPE;
        ResizeableWindow$2.s[8] = "java/lang/Void";
        objectArray[9] = "\u0010B#^\u0015\u0018\fX!\u0002\u000f\f\u001c[j\u0013\u000b\u0004\u001a^0^\u0006\u001d\u0016\u001e7\t\u0014\u0019\u001a]j90\u0004\u0011T+\u0007*\f\u0011Q#\u0015\u0015";
        objectArray[10] = "ZxK\nc\u0011FbIVy\u0005Va\u0002G}\rPdX\np\u0014\\$JAp\u0010@xI\nf\r[nCS?3\\dHKf";
        objectArray[11] = "vs+\u001dm;ji)Aw/zjbPs'|o8\u001d~>p/\u001eFl&|s\u0004R|%XQ\u0005";
        objectArray[12] = "+Q\u0019\fda7K\u001bP~u'HPAz}!M\n\f\u007fy4OP\u04b4";
        objectArray[13] = "whRs\u001a9i`H<x%n}";
        objectArray[14] = "\t\u0007_z4\r\u0015\u001d]&.\u0019\u0005\u001e\u00167*\u0011\u0003\u001bLz'\b\u000f[M=h\u000f\u000f\u001b\\;1V\u0005\u001aV #\u0016\u0012[[;+\b\t\u001b]:2V2\u0010@ \u0000\u0011\u0003\u0019\\\u0017)\u0015\u0016\u001aV1(\f";
        objectArray[15] = "\u0003{\u0018Xn\u007f\bt\t\u0017\u0013g\u001bs\u0000^";
        objectArray[16] = "o|\u001c\rZBqt\u0006B=C`o\u000b\u0018\u001bE";
        objectArray[17] = "E\u0012\u0019lsSN\u001d\b#\u0012]E\u0016\fy";
        objectArray[18] = "k>!C\u0015iw$#\u001f\u000f}g'h\u000e\u000bua\"2C\u000eqt h\u056c";
        objectArray[19] = "{#{SX\bg9y\u000fB\u001cw:2\u001eE\u000fq\u007fo\u0018^\t}?{Sy\u0018`%u\u0013M";
        objectArray[20] = "\u0004fw\n\u0004w\u001anmEim\u0002kd\b^k\u0001i";
        objectArray[21] = "V_IH\u001ajJEK\u0014\u0000~ZF\u0000\u0005\u0007m\\\u0003]\u0003\u001ckPCIH$vJY}\u0003\u001ckPCI";
        objectArray[22] = "bN(h\u00188~T*4\u0002,nWa%\u0006$hR;h\u000b=d\u0012:/D:dR+)\u001dc{U*1D\u0001dO;\u0010\u0003(z\u0018\f)\u00068`R";
        objectArray[23] = "+\u000b|s\u0011\u00137\u0011~/\u000b\u0007'\u00125>\u000f\u000f!\u0017os\n\u000b4\u00155\u0432";
        objectArray[24] = "(C\f8M\u0004#L\u001dw \u0000#P)<\u0012\u001d'L\u0019<";
        objectArray[25] = "X\u0010\u0002nnQD\n\u00002tET\tK#pMR\f\u0011n}T^L\u00104uHDL\n\"vAT\u0016\u0016nHAO\u0016#)yHS";
        objectArray[26] = "w\u001bO2^/i\u0013U}\u0016/s\u0019M:\u001f439V=\u0003/p\u001fK";
        objectArray[27] = "8:=\f\u007f9$ ?Pe-4#tAa%2&.\fl<>f/K#;>&>Mzb!!?U#\u001f>%*Nh\u001a>--";
        objectArray[28] = "A\u0005Q^GE]\u001fS\u0002]QM\u001c\u0018\u0013YYK\u0019B^T@GYC\u0019\u001bGG\u0019R\u001fB\u001eX\u001eS\u0007\u001bcG\u001aF\u001cPfG\u0012ATcU\\\u0003_\u0013T\\o\u001b_\u0017[]K\u0019B";
        objectArray[29] = "gm_?UpyeEp8ja`L=\u000flbbZ";
        objectArray[30] = "s\u0013\u0010\u0014\u0011Ao\t\u0012H\u000bU\u007f\nYY\u000f]y\u000f\u0003\u0014\u0002DuO\u0002SMCu\u000f\u0013U\u0014\u001a\u007f\u000e\u0019N\u0006ZhO4U\u000eVs\"\u0018T\u0017Qr\u0015";
        objectArray[31] = "gT\u0000G\u000e\u0011{N\u0002\u001b\u0014\u0005kMI\n\u0010\rmH\u0013G\u001d\u0014a\b\u0012\u0000R\u0013aH\u0003\u0006\u000bJkI\t\u001d\u0019\n|\b0\u0000\u0012\u0000gQ$\u0006\u0012\u0010mH\u0013";
        objectArray[32] = "\u0010\"\u001e}UQ\f8\u001c!OE\u001c;W0KM\u001a>\r}FT\u0016~\f:\tS\u0016>\u001d<P\n\u001c?\u0017'BJ\u000b~:<JF\u0010\u0013\u0016=SA\u0011$]\u0012IG\u0017?\u000b\u0000N@\u001a";
        objectArray[33] = "j3S\u00148nv)QH\"zf*\u001aY&r`/@\u0014+kloASdll/PU=5s(QMdLl/PU=Ml$C";
        objectArray[34] = "\u0000{G\u0003l2\u001caE_v&\fb\u000eNr.\ngT\u0003\u007f7\u0006'UD00\u0006gDBii\ffNY{)\u001b'CBs7\u0000gECji-|TYq),fM]q)\ngT";
        objectArray[35] = "w\u001c!V=ai\u0014;\u0019uas\u001e#^|z3-%Rw}~\u001c#R";
        objectArray[36] = "aeH<c3}\u007fJ`y'm|\u0001q}/ky[<x+~{\u0001`t(jr]<\u027c";
        objectArray[37] = "\f@M\u001c\\'\u0010ZO@F3\u0000Y\u0004QB;\u0006\\^\u001cO\"\n\u001c_[\u0000%\n\\N]Y|\u0015[OE\u0000\u0001\n_Z^K\u0004\nW]\u0016o>\nUD_K<\u0017";
        objectArray[38] = "\bEl\u001fh\\\u0014_nCrH\u0004\\%Rv@\u0002Y\u007f\u001f{Y\u000e\u0019L]uK\u0006[x";
        objectArray[39] = "%d+\u0016\n[%d<J\u0006T?/<T\u0006A8^l\tW";
        objectArray[40] = "tGpSl?tDrTV9.C6G\u000e52Y5*h 2N \u00120j3\u001dM\u0017371NsW06%$";
        objectArray[41] = "?|gN\u0017yz\u007fcXg~hazH\u001b\u00048\u007fxI\r:x|y]g";
        objectArray[42] = "{w~\u000eHa#?z\u0005'~'{\u0018VCl'\u0007/^@z8m$R\u001cqJ";
        objectArray[43] = "J}Z6$_M6MaYXE0|5#_I'K<\u0010GI#D=4ETL@7(S\u0010)F$`](qG=\"I\u00161D<6#";
        objectArray[44] = " \u0001t\u000b,{+Ws\nQ\u007f*\u0004\u000f\b#/}\u0005n\t l4h2\t4m,Vr\n5yF";
        objectArray[45] = ">7g\\\u000eHf\u007fcWaWb;\u0003\u0000\u0011DA&2\t\r8o=\"\u001c\u0003Jb*b\u0002a";
        objectArray[46] = "Z9\r1\u000eg\\*E?6Iu\u0010 \fl\u0002Z9\r1\u000eg\\*E?";
        objectArray[47] = "j#&M*^x#|3vo=:|Zk\u0010b*4\u000e\u001bVtz%Cd\td2q3";
        objectArray[48] = "'z\u001e\u0011DI*)GG-\\q]\u001b\u0005G_zZ\u0018\u0019FX\u0017,\u0019\u001dVQ)l\u001a\u001cB;";
        objectArray[49] = "7uaE\u0010`;scB-jztt\u0012Ql|\u0019dF\u0010e>#p\u0016\u001dr\u0006";
        objectArray[50] = "RZ`%\u0012K\u0003RxbnRCFc4\u0012TE+s`S]\u0007\u0011g0^J?";
        objectArray[51] = "\u000eL\u0011KM0\u0003\u001fH\u001d$-S[:Y\u007f>DF\u0015M$,WE\u0017D_&CW\u001e\"M#YL\u0001HF/\u0005Gs";
        objectArray[52] = "\u0017c\u0016?\u0006\u0015\u0002{S~z\u0190{&T-K\u0012\u0019.\u0002\"\ntFz\f<\u0010J\u0006y\r(z";
        objectArray[53] = "tt>\u0005\\Ip.9\u001f-S~7\u0019\u0002@Dr (\u0004@(t+~\u001dKUb*\u007f\u0005-\u0015v.:\u0012\u0013Uu/.x";
        objectArray[54] = "<v!\u00068wyu%\u0010Hekl\u0000\u0017,gml6\u0016\tvku[At3;-`\u000b$4v\u0010";
        objectArray[55] = "\\\u0016\u0004gmI\r\u001e\u001c \u0011ZV\u0001\u0001vpWJg\u0016!l\u0000\u000b\u0007Bzs\n1^@u WSV\u0016za1";
        objectArray[56] = "ZI`ifOHI:\u0017\u01b6~[O5w<\u0013]]h*";
        objectArray[57] = "=\u001bQ_\u0014o(\u0003\u0014\u001eh\u050fQ^\u0013MYh3VEB\u0018\u000e";
        objectArray[58] = "ez\u0006\u0006F\u0014 y\u0002\u00106\u00062`7\u001dR\u0014:z\u0007z\u0007\u00050\"A\u0011\u000b\u00032%|";
        objectArray[59] = "2>Uv:~&\u007fF#U\u0262JlX\u007f>5 gT#5G#d^s'-(h\u0002xU";
        objectArray[60] = "%\u001d5V?\u001f`\u001b3AQ\n~;*A;\tu<)]:\u000e\u0018J(Y*\u0007&\n+X>m";
        objectArray[61] = "?\fc\u000fIM-\f9q\u0564|hXc@\u001e\u001e`\u000el\u0001";
        objectArray[62] = "\u001bn:\u00006S\u0010bf\u000bDE\u0015K:\u0014)C9f&\u0006DP\u0013h6\u0019.[\u001f4=k";
        objectArray[63] = "|z[sFtnz\u0001\r\u0156E.\u007f@5\u0018uhs\fs";
        objectArray[64] = "kY=]~5`UaV\f>yr>_j<\u0002\u0001g\\=9`\t1S|_";
        objectArray[65] = "|\u000f\u00159\u0005Nn\u000fOG\u0428\u007f+[\u0015vR\u001d#\r\u001a74";
        objectArray[66] = "DS_D`(VS\u0005:\u01cc\u0019\u001bVZ\u0004lr\u0017PX\u0003";
        objectArray[67] = "?h\u0006{y\u00122\u007fFe\u001b\u001b2n0m}\u001b\"w\u0016p\u001b\u0001n*Br+]\"}\u0018\n&\u0005:i\u00114f\u0006;}{";
        objectArray[68] = "dL\u0012lt\"vLH\u0012\u019d\u0013;I\u0017,xx7O\u0015+";
        objectArray[69] = "7UV\u000e0\u0015,[\t^\u0001T%\u0003ZT{H2\u0004CYmk5\u001eM40C;[\f_<E9\\1\u0005m@jXZ\tkBme";
        objectArray[70] = "\u0013\u001fe\u0017+~\u0006@k\u0018\u001al\u001bO\u0010A|y\u001aE'&~wN\u00186G\u007ft\rQ[\u001b\u007f`\fIe[|a\u0018#";
        objectArray[71] = "Y\u00058\u000ep\fLZ6\u0001A\u001eQUMX'\u000bP_z?%\u0005\u0004\u0002k^$\u0006GK\u0006Zp\u001dY[<]zN]9;Z$\fW\u0007{Y%\u0018=";
        objectArray[72] = "\u001995Tm%\u000b9o*\u0539\u0014F g\u001b3d\u001ehc\u0010";
        objectArray[73] = "8\u0005S:|\n,U^-DV?H\u0012T/\u000e/\tT4{U0\u0003n";
        objectArray[74] = "^\u0010Eq2\rY\u001a\u0016uPmznoIPR\nKKwjU\u0000\u0018O";
        objectArray[75] = "h}Bxyn>rF6\u001a\u050a\u0003a\u0005vb/bt\u001d3#S";
        objectArray[76] = "\u0002U:`3.\u0000T{u\u000f \u0013U1ys&\u00158!-2/W\u00025}?8o";
        objectArray[77] = "[Ako\u000fiIA1\u0011\u0112X\f\u0015k X:\u0004Cda>ePMz{\u0000%SLn\u0011";
        objectArray[78] = ":y,8bS.)!/Z\t9?W;*\u0015P},<k\u000f2uz3*i";
        objectArray[79] = "vR\f\u0019\n$zT\u000e\u001e7$#S\n]7r\"[\u0018M\t2!Z\f'";
        objectArray[80] = "\"F)[.\"0Fs%\u0127\u0013u\u0012)\u0014yq}D&U\u001f";
        objectArray[81] = "TVAezoAFDh\u001fJajeJE\u0001TVAezoAFDh";
        objectArray[82] = "|V\u0019K(lpP\u001bL\u0015n!Vv\u001e+z|\u0000\u0016Jpev:OH\u007f6+XG\u001epwM";
        objectArray[83] = "fIOk]EaC\u001co?;N6y\u000fZNi\u001cG5]D:\u0018";
        objectArray[84] = "\b9Qm-s\u0004?Sj\u0010\u007fWUUmm)\u00035\u00016r#9dR<.%RhT>)\u0018";
        objectArray[85] = "BB\u0003L}&PBY2\u01d2\u0017JB\u0012U1zA\u0014\u0015T";
        objectArray[86] = "99h\"a@254)\u0013A7>s rL+Xopt\u0011>?a9/LPa2#\"L2id,c*";
        objectArray[87] = "z|\u001cs\u001f$.;\u001e(\"6'=>rD5->$zD0%,\u001b\u0013\u001c:w8[~\u001c9u?a";
        objectArray[88] = "<l&F:\fyj QT\u0011lz\u0017W\u000f\u0002{g8CT\u0010hd:J/\u001a|v3,=\u001ffm,F6\u0013:f^";
        objectArray[89] = "],jrKL\f$r57[]!KmLOQ7wgzP]8~lKO00~{G\b_2\u007f:R4";
        objectArray[90] = "j\u001e\u001ax\u001e\u007f.\u001c\u0004v`uxs\u0019x\u001et+\rRu\u0005~";
        objectArray[91] = "\u00061\bC3\"\u0001z\u001f\u0014N%\t|9I/1\u0002e\u001dK2^\u001cz\bO+0\tj\rBNc\u0001e\u000bGp#\u0002d\u001f-";
        Object[] objectArray2 = objectArray;
        objectArray[92] = "Te\\\u0000.dFe\u0006~\u00efU\u0001p\u000e\u0019t0GjVF";
    }

    private static Class L(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ResizeableWindow$2.K(l, l2);
            object = r[n];
            try {
                if (!(object instanceof String)) break block2;
                ResizeableWindow$2.r[n] = clazz = Class.forName(s[n]);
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
        Field field = ResizeableWindow$2.s(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ResizeableWindow$2.t(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field M(long l, long l2) {
        int n = ResizeableWindow$2.K(l, l2);
        Object object = r[n];
        if (object instanceof String) {
            String string = s[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableWindow$2.L(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableWindow$2.L(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableWindow$2.s(clazz3, string2, clazz2)) != null) {
                    ResizeableWindow$2.r[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableWindow$2.t(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableWindow$2.r[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableWindow$2.L(1238016805271247L, 0L);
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
        Method method = ResizeableWindow$2.s(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ResizeableWindow$2.t(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method N(long l, long l2) {
        int n = ResizeableWindow$2.K(l, l2);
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
                clazz3 = ResizeableWindow$2.L(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableWindow$2.L(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableWindow$2.s(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableWindow$2.r[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableWindow$2.L(1238016805271247L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableWindow$2.t(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableWindow$2.r[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableWindow$2.L(1238016805271247L, 0L);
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
            if (c == '\u00cf' || c == '\u00db' || c == 's' || c == '\u00c5') {
                field = ResizeableWindow$2.M(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cf' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findSetter(clazz, string2, clazz2) : (c == 's' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ResizeableWindow$2.N(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'f' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ResizeableWindow$2.j(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindow$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableWindow$2.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindow$2.class, "j", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

