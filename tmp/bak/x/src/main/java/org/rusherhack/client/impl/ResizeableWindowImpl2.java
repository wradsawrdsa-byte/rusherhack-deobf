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
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.ListItemContent$3;
import org.rusherhack.client.impl.ResizeableWindowImpl3;
import org.rusherhack.client.impl.PopupWindow$2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.local.LocalAccess;

public final class ResizeableWindowImpl2
extends ResizeableWindow {
    private final ListView$Column c;
    private final ListView<ListItemContent$3> field87;
    public static ResizeableWindowImpl2 invoke134;
    private final ListView$Column field629;
    private final ListView$Column field268;
    private final TabbedView field419;
    private final ArrayList<ListItemContent$3> string23;
    private static final long e;
    private static final String[] p;
    private static final String[] q;
    private static final Map r;
    private static final long[] s;
    private static final Integer[] t;
    private static final Map u;
    private static final Object[] D;
    private static final String[] E;

    public ResizeableWindowImpl2() {
        super("Waypoints", 460.0, 310.0, 250.0, 100.0);
        ResizeableWindowImpl2 c_49536B;
        long l = e ^ 0x5BAAEB2292CCL;
        ResizeableWindowImpl2 c_49536B2 = iScrollable;
        long unused0 = 0x17B9A6420281BDAAL ^ l;
        c_49536B2.string23 = new ArrayList();
        ResizeableWindowImpl2.o("v", (ResizeableWindowImpl2)c_49536B2, (long)-695140510621729880L, (long)l);
        try {
            long unused1 = 0x4BAAC5F4813061ADL ^ l;
            ResizeableWindowImpl2.o("\u00d9", (Object)c_49536B2, (Object)new VectorGraphic((String)((Object)ResizeableWindowImpl2.o("S", "rusherhack/graphics/windows/waypoints_window.svg", (long)-694361176669016034L, (long)l)), (int)64, (int)64), (long)-693853021257350842L, (long)l);
            c_49536B = c_49536B2;
        }
        catch (Exception exception) {
            long unused2 = 0x466AD935FBE894DFL ^ l;
            Object[] objectArray = new Object[3 & 5];
            objectArray[3 ^ 3] = exception;
            ResizeableWindowImpl2.o("\u00d9", (Object)ResizeableWindowImpl2.o("X", (long)-694745207707665130L, (long)l), (Object)ResizeableWindowImpl2.o("S", "Bfmkac$sk'hhec$pe~thmipt$pmi`hs'mdki", (long)-702478656931956752L, (long)l), (Object)objectArray, (long)-694465816457619257L, (long)l);
            c_49536B = c_49536B2;
        }
        ResizeableWindowImpl2.o("\u00d9", (Object)c_49536B, (double)200.0, (long)-695039154400238935L, (long)l);
        ResizeableWindowImpl2.o("\u00d9", (Object)c_49536B2, (double)100.0, (long)-693652174329242927L, (long)l);
        long unused3 = 0x29A5165D483452B0L ^ l;
        ResizeableWindowImpl2 c_49536B3 = c_49536B2;
        c_49536B2.field87 = new ListView((String)((Object)ResizeableWindowImpl2.o("S", "Waypoints", (long)-694361176669016034L, (long)l)), (Window)c_49536B3, ResizeableWindowImpl2.o("Z", (Object)c_49536B3, (long)-694069495095790448L, (long)l));
        long unused4 = 0x5622A72380EED02AL ^ l;
        ResizeableWindowImpl2.o("\u00d9", (Object)ResizeableWindowImpl2.o("\u00d9", (Object)ResizeableWindowImpl2.o("Z", (Object)c_49536B2, (long)-694470113202626046L, (long)l), (long)-693949095587741303L, (long)l), (Object)new ContextAction((String)((Object)ResizeableWindowImpl2.o("S", "Iap", (long)-702478656931956752L, (long)l)), () -> {
            long l = e ^ 0x754CDF312D86L;
            RusherHackAPI.getWindowManager().popupWindow(new PopupWindow$2(this, null));
        }), (long)-693612767519049582L, (long)l);
        ResizeableWindowImpl2.o("\u00d9", (Object)ResizeableWindowImpl2.o("Z", (Object)c_49536B2, (long)-694470113202626046L, (long)l), c_3AD13A -> {
            long l = e ^ 0x24EBCA7329CL;
            RusherhackImpl49.field381.invoke37().removeWaypoint(c_3AD13A.string131);
        }, (long)-694235197108039830L, (long)l);
        ResizeableWindowImpl2 c_49536B4 = c_49536B2;
        long unused5 = 0x1FA94AA0029DCCDDL ^ l;
        c_49536B4.field629 = ResizeableWindowImpl2.o("\u00d9", (Object)ResizeableWindowImpl2.o("Z", (Object)c_49536B4, (long)-694470113202626046L, (long)l), (Object)ResizeableWindowImpl2.o("S", "Name", (long)-694361176669016034L, (long)l), (long)-693797657604967833L, (long)l);
        long unused6 = 0x164610BBD937FEA4L ^ l;
        c_49536B4.c = ResizeableWindowImpl2.o("\u00d9", (Object)ResizeableWindowImpl2.o("Z", (Object)c_49536B4, (long)-694470113202626046L, (long)l), (Object)ResizeableWindowImpl2.o("S", "Wbvqau", (long)-702478656931956752L, (long)l), (long)-693797657604967833L, (long)l);
        long unused7 = 0x6DCB77CE57614422L ^ l;
        c_49536B4.field268 = ResizeableWindowImpl2.o("\u00d9", (Object)ResizeableWindowImpl2.o("Z", (Object)c_49536B4, (long)-694470113202626046L, (long)l), (Object)ResizeableWindowImpl2.o("S", "Toggled", (long)-694361176669016034L, (long)l), (double)0.75, (long)-695610280058280195L, (long)l);
        long unused8 = 0x38981F7765FC7CB8L ^ l;
        ResizeableWindowImpl2 c_49536B5 = c_49536B2;
        IScrollable iScrollable = new ButtonComponent(c_49536B5, (String)((Object)ResizeableWindowImpl2.o("S", "F`c", (long)-702478656931956752L, (long)l)), () -> {
            long l = e ^ 0x2575D5A34AFL;
            RusherHackAPI.getWindowManager().popupWindow(new PopupWindow$2(this, null));
        });
        ComboContent comboContent = new ComboContent(c_49536B2);
        ResizeableWindowImpl2.o("\u00d9", (Object)comboContent, (Object)iScrollable, (Object)ResizeableWindowImpl2.o("X", (long)-694807838718843242L, (long)l), (long)-695773667347657095L, (long)l);
        ResizeableWindowImpl2 c_49536B6 = c_49536B2;
        c_49536B2.field419 = new TabbedView((Window)c_49536B2, (List<WindowContent>)((Object)ResizeableWindowImpl2.o("S", (Object)ResizeableWindowImpl2.o("Z", (Object)c_49536B2, (long)-694470113202626046L, (long)l), (Object)comboContent, (long)-695720807942039179L, (long)l)));
        ResizeableWindowImpl2.o("\u00d9", (Object)ResizeableWindowImpl2.o("X", (long)-694656552017486944L, (long)l), (Object)c_49536B2, (long)-695534294432586845L, (long)l);
    }

    @Subscribe
    private void string65(EventRusherHack$PostInit object) {
        long l = e ^ 0x5970FD9B4C68L;
        ResizeableWindowImpl2 c_49536B = object2;
        Object object2 = object;
        object = c_49536B;
        ((ResizeableWindowImpl2)object).invoke15();
    }

    public void invoke15() {
        block4: {
            long l = e ^ 0x7B5168964FDBL;
            ResizeableWindowImpl2 c_49536B = this;
            boolean bl = ResizeableWindowImpl3.invoke15();
            c_49536B.string23.clear();
            boolean bl2 = bl;
            Object object = this = RusherhackImpl49.field381.invoke37().getWaypoints().iterator();
            while (true) {
                if (!object.hasNext()) break;
                Waypoint waypoint = (Waypoint)this.next();
                try {
                    if (!bl2) {
                        object = this;
                        ResizeableWindowImpl2 c_49536B2 = c_49536B;
                        c_49536B.string23.add(new ListItemContent$3(c_49536B2, c_49536B2, waypoint));
                        continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw ResizeableWindowImpl2.e(class_1512);
                }
            }
            c_49536B.field87.resort();
        }
    }

    @Override
    public WindowView getRootView() {
        long l = e ^ 0x451526D055FBL;
        return this.field419;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xCF;
        if (q[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])r.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    r.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl2", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = p[n2].getBytes("ISO-8859-1");
            ResizeableWindowImpl2.q[n2] = ResizeableWindowImpl2.f(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return q[n2];
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableWindowImpl2.d(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7A0;
        if (t[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = s[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])u.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    u.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl2", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ResizeableWindowImpl2.t[n2] = n3;
        }
        return t[n2];
    }

    private static int e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ResizeableWindowImpl2.e(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int K(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (E[n3] != null) {
            return n3;
        }
        Object object = D[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 63;
            case 1 -> 11;
            case 2 -> 24;
            case 3 -> 39;
            case 4 -> 54;
            case 5 -> 31;
            case 6 -> 53;
            case 7 -> 12;
            case 8 -> 38;
            case 9 -> 1;
            case 10 -> 56;
            case 11 -> 41;
            case 12 -> 37;
            case 13 -> 10;
            case 14 -> 43;
            case 15 -> 40;
            case 16 -> 22;
            case 17 -> 52;
            case 18 -> 26;
            case 19 -> 49;
            case 20 -> 4;
            case 21 -> 15;
            case 22 -> 47;
            case 23 -> 57;
            case 24 -> 36;
            case 25 -> 42;
            case 26 -> 44;
            case 27 -> 14;
            case 28 -> 7;
            case 29 -> 6;
            case 30 -> 35;
            case 31 -> 28;
            case 32 -> 34;
            case 33 -> 17;
            case 34 -> 27;
            case 35 -> 48;
            case 36 -> 29;
            case 37 -> 51;
            case 38 -> 19;
            case 39 -> 2;
            case 40 -> 25;
            case 41 -> 61;
            case 42 -> 21;
            case 43 -> 18;
            case 44 -> 58;
            case 45 -> 8;
            case 46 -> 46;
            case 47 -> 23;
            case 48 -> 13;
            case 49 -> 55;
            case 50 -> 50;
            case 51 -> 62;
            case 52 -> 5;
            case 53 -> 45;
            case 54 -> 30;
            case 55 -> 59;
            case 56 -> 60;
            case 57 -> 32;
            case 58 -> 33;
            case 59 -> 16;
            case 60 -> 3;
            case 61 -> 9;
            case 62 -> 0;
            default -> 20;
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
        ResizeableWindowImpl2.E[n3] = new String(cArray);
        return n3;
    }

    private static void j() {
        Object[] objectArray = D;
        D[0] = "\u00011\u0012\u0015(#\u001d+\u0010I27\r([X6?\u000b-\u0001\u0015;&\u0007m\u0000Rt!\u0007-\u0011T-x\u0018*\u0010Lt\u001a\u00070\u0001m33\u0019";
        objectArray[1] = Void.TYPE;
        ResizeableWindowImpl2.E[1] = "java/lang/Void";
        objectArray[2] = "Y*rU%RG\"h\u001aJUA*}xbTG";
        objectArray[3] = "\u0003'\u0005$@G\b(\u0014k!I\u0003#\u00101";
        objectArray[4] = Boolean.TYPE;
        ResizeableWindowImpl2.E[4] = "java/lang/Boolean";
        objectArray[5] = "\"&pO\u0002J><r\u0013\u0018^.?9\u0002\u001cV(:cO\u0019R=89\u0572";
        objectArray[6] = ">\u001a?I,a \u0012%\u0006K`1\t(\\mf";
        objectArray[7] = "\u0013S\u0016F\u0004%\r[\f\tf9\nF";
        objectArray[8] = "eVT{\u001d\u0004yLV'\u0007\u0010iO\u001d6\u0003\u0018oJG{\u0006\u001czH\u001d\u0562";
        objectArray[9] = "k\u001e2NTxw\u00040\u0012Nlg\u0007{\u0003Jda\u0002!N\u0479";
        objectArray[10] = "\u00026H\u00017P\u001e,J]-D\u000e/\u0001L)L\b*[\u0001,H\u001d(\u0001\u03fc";
        objectArray[11] = "\u0013>\b1O@\u0013>\u001fmCO\tu\u001fsCZ\u000e\u0004M*\u0013";
        objectArray[12] = "ub\\oQWix^3KCy{\u0015\"OK\u007f~OoBRs>H8PV\u007f}\u0015\btKttT6nCtq\\$Q";
        objectArray[13] = "s!d{' o;f'=4\u007f8-69<y=w{4%u}e04!i!f{\"<r7l\"{\u0002u=g:\"";
        objectArray[14] = "\u000bA\u0010`|[\u0017[\u0012<fO\u0007XY-bG\u0001]\u0003`o^\r\u001d%;}F\u0001A?/mE%c>";
        objectArray[15] = "O\u0015\n\u0002jmS\u000f\b^pyC\fCOwjEI\u0001C\u007f\u007fI\t\n\u0002QTO\u0000";
        objectArray[16] = "\b<s\u0013\u0012t\u00033b\\ol\u00104k\u0015";
        objectArray[17] = "\fi[\u0017IYyIP\u0018X\u0016\u0018G[\u0013\\Ll";
        objectArray[18] = "JlhUZ\u0012Vvj\t@\u0006Fu!\u0018D\u000e@p{UI\u0017L0z\u0012\u0006\u0010Lpk\u0014_IFqa\u000fM\tQ0L\u0014E\u0005J]`\u0015\\\u0002Kj";
        objectArray[19] = "#iIkmJ?sK7w^/p\u0000&sV)uZk~O%5[,1H%uJ*h\u0011/t@1zQ85y,q[#lm*qK)uZ";
        objectArray[20] = "4\u0010V-AK(\nTq[_8\t\u001f`_W>\fE-RN2LDj\u001dI2\fUlD\u00108\r_wVP/Lrl^\\4!^mG[5\u0016\u0015B]]3\rCPZZ>";
        objectArray[21] = "*\u0011\u007f0F;6\u000b}l\\/&\b6}[< M}hQ 1M]hQ 1!mm";
        objectArray[22] = Double.TYPE;
        ResizeableWindowImpl2.E[22] = "java/lang/Double";
        objectArray[23] = "W<X~A\\K&Z\"[H[%\u00113_@] K~RYQ`J9\u001d^Q [?D\u0007N'Z'\u001deQ=K\u0006ZLOj|?_\\U ";
        objectArray[24] = "\u001b\u001f6W_%\u0007\u00054\u000bE1\u0017\u0006\u007f\u001aA9\u0011\u0003%WL \u001dC7\u001cL$\u0001\u001f4WZ9\u001a\t>\u000e\u0003\u0002\u0011\u001e8\u0003H1\u0016\u00014.D>\u0010\u0002&";
        objectArray[25] = "j\u0007w=:qv\u001dua ef\u001e>p'v`[||/cl\u001bw=\u0004kb\u0012ua";
        objectArray[26] = "\u0015\r\u0007g*%\t\u0017\u0005;01\u0019\u0014N*49\u001f\u0011\u0014g9 \u0013Q\u0012,64\u001f\rN.*1\n\u0017\t*v\u0019=\r\u0001909\u0019";
        objectArray[27] = "l\f#y\"rp\u0016!%8f`\u0015j4?ufP'8=jb\u0010 y1ud\u000b)2>s--0%9id=%'$rq\u001b";
        objectArray[28] = ")C\u0006\u007fN67K\u001c0\u00066-A\u0004w\u000f-ma\u001fp\u00136.G\u0002";
        objectArray[29] = "\b\u00134f*7\u0014\t6:0#\u0004\n}+4+\u0002\u000f'f92\u000eO!-6&\u0002\u0013}\f*#\u0010,<,=";
        objectArray[30] = " ush\u00169<oq4\f-,l:%\b%*i`h\u0005<&)g?\u00178*j:1\u00055?h}(\u0010b\u0018fm6\u000b%!s";
        objectArray[31] = "mJ{&;0qPyz!$aS2k%,gVh& (rT2\u04b5";
        objectArray[32] = "H9}`F#T#\u007f<\\7D 4-X?B%n`U&Neo'\u001a!N%~!CxQ\"\u007f9\u001a\u0002F)x+P\u0000N.m";
        objectArray[33] = "-\u0016t)~OsB7U4ZmN0)N\u000e+\u0015/3.\u0007tN8U";
        objectArray[34] = "\u000f5P\"X\u001e\r,G<2\u0013Z'.f\r\b[!\u0013#YFNK\u0015g\b\nGz\u0015?]\u00116";
        objectArray[35] = "\u0011[ !\u0005\u0007\u0013B7?o\bLH7%oZ\u0015\u0019;9\u000fSJB,_";
        objectArray[36] = "+\u0007Hd\u001f\u0007tFNf.\u0003yz\u0015=\\\t}GPi\u0012\u001c\u0017@\u0010pC\u000e*\u0005D>Vd+\u0007Hd\u001f\u0007tFNf.";
        objectArray[37] = "Vj\u001a88wQi[wEdV?*/#qW5\u001dH)j\u0005:\u0001q}h]=a$;3J4\b!'0BSXuyh\\3Q*\"\u007f:";
        objectArray[38] = "\u0003\u0018Cff4\u0003\u000eY>\u0006&\u0013\nHn|<\u0004\r3?9/\u0003\n\u000ezma\u0016`\n8:8\b\u0000\u0003ga/n";
        objectArray[39] = "@#ZbL\u000f\u001ew\u0019\u001e\u0015\u001b\u0017W\u0003z\u0001\u0012\u001d\u001c\u000ew\fO\u0018\"\u0016oA\u0005{r\b#\u0004\u0013\u0007}\u0014o\u0012w\u0014|Xo\u001d\n\u0016}\u0005\"|";
        objectArray[40] = "le0\\\u000fb`t5^}\u007f<\u007f2\u001b\u0010Z8k-\u0002\u001cc-\u001a1]Ay5e>\u0004\u0011oQ#hY\u0018c1*7\u0002\u000f\u0005";
        objectArray[41] = "QO4)\r\u001c\\Ml-|\u000b\u0000PySFR\u001fMon\u0003\u0006QX\u0005";
        objectArray[42] = "VZ(3\u0017XP\n),u\u050ah[=8N]\tY\u007f*E";
        objectArray[43] = "n07=~Vk,45\u0019eC\u0001I\u0011\u0019S|py*pV`sq";
        objectArray[44] = "._Ar\u0014>~[U.x\u051b\u0015\u001c_)E*mL[=\u0019";
        objectArray[45] = "U\u0000\u000b\u000eg \u0005\u0004\u001fR\u000b\u03a7n\u001d\u0015N:i\u001e\u0016\u001dVi";
        objectArray[46] = "\u0003r<eX@\\3:giBCb!j\u0015DE\u000fglXYN~jn\u0000]?";
        objectArray[47] = "|\u007f%\f\u0014Tme3TfN~y\u0006\u000e\u0000jri?\u000ff[\u007f8;\u000b\u001aTct-o_\b/`%\u000fVWtwC";
        objectArray[48] = "\u0003[r#x%\u000fJw!\n-SXHs{:YEqfqB\u0002Yp|;!]\u0018v~\n";
        objectArray[49] = "\u0004W \b,v\u001e\f7\u001dP?fW\"\u001fhpXO:R\"\u0013\fT;W3-\u0014Lv\u001dP";
        objectArray[50] = "\u0019aa*ts\u0014c9.\u0005bLu\u0016=u~%5kjus\u001453?n\u0002";
        objectArray[51] = "J\u001c\u001a\u0017WH\u0014HYk\u001c]\roI\u000f\nL\u001chM\u000f\u0003Z\u0018HGk\u0005V\u001cQYSV\u0001\u001cZ$RZ\f\u0014ED[\u0005W\u0003#";
        objectArray[52] = "e_\u001avd2}_D}\u0005\u0480\u0001YC.y'~V\u001a~o";
        objectArray[53] = "x%\u001dV>\u001c~u\u001cI\\\u0524F)\nV?\u0002/)\u001cLg";
        objectArray[54] = "&\u001c\u0015o\u00121\u007f\u0004\u0001a(<5\u0017\u0002w(;&\u001d]n\u0016#>P\u0017\rCot\u0007\u001fdP3/\u0000e4\u0015m*\u000b\u0005=J6=m";
        objectArray[55] = "ZwR~nE\nsF\"\u0002\u0112a4\u000b}~\r\u0019j_>";
        objectArray[56] = "T\u007f^\u0019\u000e<\u0004{JEb\u0155o>\u0005\u0018\u0007\"\u000f7ZC\u0010D";
        objectArray[57] = "M[x'lr\u0013\u000f;[5f\u001a/!?!o\u0010d,2,2\u0015Z4*axv\u000b&g-k\u000b\t':`\n";
        objectArray[58] = "\u0019d~L2ZF%xN\u0003PIu\u0019\u0010<KHs$Uh\u0005]\u0019\"\u00119IT(\"IlR%";
        objectArray[59] = "\u0010VC36\u001a\u0001LUkD\u0000\u0012P`1\";\u0012MJ08{\u0011@\u0018( \u0007\u001e\\T>DBB\u0010@6$K\u001dKWP";
        objectArray[60] = "rB\u0016\u001czUsP\u001b\u0011GC%Q\u0006\u0015\u0018Z$E\u001c\u0012G\n~\u0010\u000bQ)W!I\u0011m~\u0006~L\u001d\rwY%[{";
        objectArray[61] = "iEg\u00100`9AsL\\\u012eR\u0004\u007fS\"r6\u0006fD<";
        objectArray[62] = "\u0005#K\u0001\u000f\u0002X|\u0012\u001b3\u0017Yc3\u001aT\n4~\u001eAU\u0005_sI\u000fOl\r\"N\u0014U\f\u0004}\u0015\u00033";
        objectArray[63] = "\u0003\b\u0000\u00063uW\nX\u0001S#\u0002\u0013t\b50\u0002\u001fC*>*\u0012o\u0003\u00124*^\f\\S2(o";
        objectArray[64] = "\u0005\u001a(x\u0002k\u0001A#k9d\u0001_\u001bu_g\u000b\\\u0001}_b\u0003N>\u0014\t`\u0001Ryz\br\f_D";
        objectArray[65] = "vqQtRNp!Pk0\u03f8H._k@R6(\u000fj_";
        objectArray[66] = "(-B\u0004=K.}C\u001b_\u01c3\u0016qR\u0011fGq}C\u0014d5";
        objectArray[67] = ")7\u0003\t!qp|CG\u001f\u015a\u00167CCo:'7\u001b\u0016tK";
        objectArray[68] = "4Ehs0A/\u0015}gR\\WDsgj\u0013i\\k* p=Gj/1N%_'eR";
        Object[] objectArray2 = objectArray;
        objectArray[69] = "Z1wpW\u0002\n5c,;\u0017avt,UD\u0005)i!Zz^,p#\u0005\u001e\u00011},;";
    }

    private static Class L(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ResizeableWindowImpl2.K(l, l2);
            object = D[n];
            try {
                if (!(object instanceof String)) break block2;
                ResizeableWindowImpl2.D[n] = clazz = Class.forName(E[n]);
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
        Field field = ResizeableWindowImpl2.s(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ResizeableWindowImpl2.t(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field M(long l, long l2) {
        int n = ResizeableWindowImpl2.K(l, l2);
        Object object = D[n];
        if (object instanceof String) {
            String string = E[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableWindowImpl2.L(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableWindowImpl2.L(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableWindowImpl2.s(clazz3, string2, clazz2)) != null) {
                    ResizeableWindowImpl2.D[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableWindowImpl2.t(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableWindowImpl2.D[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableWindowImpl2.L(225641578419817L, 0L);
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
        Method method = ResizeableWindowImpl2.s(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ResizeableWindowImpl2.t(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method N(long l, long l2) {
        int n = ResizeableWindowImpl2.K(l, l2);
        Object object = D[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = E[n];
                int n3 = string2.indexOf(8);
                clazz3 = ResizeableWindowImpl2.L(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableWindowImpl2.L(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableWindowImpl2.s(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableWindowImpl2.D[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableWindowImpl2.L(225641578419817L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableWindowImpl2.t(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableWindowImpl2.D[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableWindowImpl2.L(225641578419817L, 0L);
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
            if (c == 'Z' || c == '\u00e2' || c == 'X' || c == 'v') {
                field = ResizeableWindowImpl2.M(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Z' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ResizeableWindowImpl2.N(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'S' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ResizeableWindowImpl2.j(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite o(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ResizeableWindowImpl2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl2.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl2.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowImpl2.class, "j", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

