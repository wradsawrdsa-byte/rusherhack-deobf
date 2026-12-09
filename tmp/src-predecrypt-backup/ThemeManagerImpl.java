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
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.RusherhackImpl3;
import org.rusherhack.client.impl.ThemeBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl24;
import org.rusherhack.client.impl.GlobalsImpl8;
import org.rusherhack.client.impl.RusherhackImpl39;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RusherhackImpl54;
import org.rusherhack.client.impl.Rusherhack$312;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class ThemeManagerImpl
implements IThemeManager {
    private RusherhackImpl3 j;
    private ITheme string79;
    private ITheme field393;
    private RusherhackImpl24 method51;
    private final ThemeBaseImpl field259;
    private RusherhackImpl54 field516;
    private ITheme field586;
    private final HashMap<ITheme, JsonConfiguration> decode10;
    private final List<GlobalsImpl8> string5;
    private RusherhackImpl39 field201;
    private static int[] field154;
    private static final long b;
    private static final String c;
    private static final Object[] f;
    private static final String[] g;

    public void field192(ITheme object) {
        long l = b ^ 0xC4C6B647AEDL;
        ThemeManagerImpl c_B4FC8B = object2;
        Object object2 = object;
        object = c_B4FC8B;
        ((ThemeManagerImpl)object).string79 = object2;
    }

    public Set<ITheme> P() {
        long l = b ^ 0x73F5C9890A72L;
        return this.decode10.keySet();
    }

    @Subscribe(priority=10)
    private void field508(EventRusherHack$PostInit object) {
        block4: {
            long l = b ^ 0x446374677A7BL;
            int[] nArray = ThemeManagerImpl.field317();
            ThemeManagerImpl c_B4FC8B = entry;
            Object object2 = object = c_B4FC8B.decode10.entrySet().iterator();
            while (true) {
                if (!object2.hasNext()) break;
                Map.Entry entry = (Map.Entry)object.next();
                try {
                    RusherhackImpl49.field381.invoke69().registerConfig((Configuration)entry.getValue(), (ISerializable<?>)((Object)((Configuration)((Object)((ISerializable)entry.getKey())))));
                    if (nArray != null) {
                        object2 = object;
                        continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw ThemeManagerImpl.a(class_1512);
                }
            }
            ThemeManagerImpl c_B4FC8B2 = c_B4FC8B;
            c_B4FC8B2.string5.clear();
            c_B4FC8B2.field322(c_B4FC8B2.field68());
            c_B4FC8B2.field322(c_B4FC8B2.field155());
            c_B4FC8B2.field322(c_B4FC8B2.decode7());
            ThemeManagerImpl c_B4FC8B3 = c_B4FC8B;
            c_B4FC8B2.method51 = new RusherhackImpl24(3);
            c_B4FC8B2.method51.field398(Rusherhack$312.RIGHT);
        }
    }

    @Override
    public ITheme getWindowsTheme() {
        long l = b ^ 0x416A049BC5D4L;
        return this.field586;
    }

    public void field83(ITheme object) {
        long l = b ^ 0x5B3222BA21CEL;
        ThemeManagerImpl c_B4FC8B = object2;
        Object object2 = object;
        object = c_B4FC8B;
        ((ThemeManagerImpl)object).field586 = object2;
    }

    @Override
    public HudHandlerBase getHudHandler() {
        long l = b ^ 0xE0D0E6605A3L;
        return this.string79.getHudHandler();
    }

    public ThemeManagerImpl() {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = b ^ 0x5C2BA24DBD44L;
                    int[] nArray = ThemeManagerImpl.field317();
                    ThemeManagerImpl c_B4FC8B = this;
                    ThemeManagerImpl c_B4FC8B2 = this;
                    ThemeManagerImpl c_B4FC8B3 = this;
                    c_B4FC8B2.field259 = new ThemeBaseImpl();
                    ThemeManagerImpl c_B4FC8B4 = this;
                    c_B4FC8B3.decode10 = new HashMap();
                    c_B4FC8B2.field393 = c_B4FC8B2.field259;
                    c_B4FC8B2.string79 = c_B4FC8B2.field259;
                    c_B4FC8B2.field586 = c_B4FC8B2.field259;
                    ThemeManagerImpl c_B4FC8B5 = this;
                    c_B4FC8B2.string5 = new ArrayList<GlobalsImpl8>();
                    c_B4FC8B.field201 = null;
                    c_B4FC8B.field516 = null;
                    this.j = null;
                    this.method51 = null;
                    this.registerTheme(this.field259);
                    int[] nArray2 = nArray;
                    try {
                        try {
                            RusherhackImpl49.invoke132.subscribe(this);
                            if (nArray2 != null) break block4;
                            if (!Setting.string87()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw ThemeManagerImpl.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw ThemeManagerImpl.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public RusherhackImpl39 field68() {
        RusherhackImpl39 c_A5A566;
        block4: {
            block5: {
                long l = b ^ 0x2D4C8A987B7FL;
                int[] nArray = ThemeManagerImpl.field317();
                try {
                    try {
                        c_A5A566 = this.field201;
                        if (nArray == null) break block4;
                        if (c_A5A566 != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ThemeManagerImpl.a(class_1512);
                    }
                    ThemeManagerImpl c_B4FC8B = this;
                    c_B4FC8B.field201 = new RusherhackImpl39();
                }
                catch (class_151 class_1513) {
                    throw ThemeManagerImpl.a(class_1513);
                }
            }
            c_A5A566 = this.field201;
        }
        return c_A5A566;
    }

    public List<GlobalsImpl8> field127() {
        long l = b ^ 0x5753AD0D3868L;
        return this.string5;
    }

    @Override
    public PanelHandlerBase<?> getClickGuiHandler() {
        long l = b ^ 0x48C344497463L;
        return this.field393.getClickGuiHandler();
    }

    public Configuration field620(ITheme object) {
        long l = b ^ 0x1E6F5D654218L;
        ThemeManagerImpl c_B4FC8B = object2;
        Object object2 = object;
        object = c_B4FC8B;
        return ((ThemeManagerImpl)object).decode10.get(object2);
    }

    public void field389(ITheme object) {
        long l = b ^ 0x2CB52168BE04L;
        ThemeManagerImpl c_B4FC8B = object2;
        Object object2 = object;
        object = c_B4FC8B;
        ((ThemeManagerImpl)object).field393 = object2;
    }

    @Override
    public ITheme getHudTheme() {
        long l = b ^ 0x51753B33C2FAL;
        return this.string79;
    }

    @Override
    public WindowHandlerBase getWindowHandler() {
        long l = b ^ 0x391F4158405BL;
        return this.field586.getWindowHandler();
    }

    public void field322(GlobalsImpl8 object) {
        long l = b ^ 0x274577A5F6AAL;
        ThemeManagerImpl c_B4FC8B = object2;
        Object object2 = object;
        object = c_B4FC8B;
        ((ThemeManagerImpl)object).string5.add((GlobalsImpl8)object2);
        RusherHackAPI.getRegistry().register((IReferenceable)object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public RusherhackImpl3 decode7() {
        RusherhackImpl3 c_0DF0B1;
        block4: {
            block5: {
                long l = b ^ 0x1789F840F80EL;
                int[] nArray = ThemeManagerImpl.field317();
                try {
                    try {
                        c_0DF0B1 = this.j;
                        if (nArray == null) break block4;
                        if (c_0DF0B1 != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ThemeManagerImpl.a(class_1512);
                    }
                    ThemeManagerImpl c_B4FC8B = this;
                    c_B4FC8B.j = new RusherhackImpl3();
                }
                catch (class_151 class_1513) {
                    throw ThemeManagerImpl.a(class_1513);
                }
            }
            c_0DF0B1 = this.j;
        }
        return c_0DF0B1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public RusherhackImpl54 field155() {
        RusherhackImpl54 c_ECFE96;
        block4: {
            block5: {
                long l = b ^ 0x65F64C541408L;
                int[] nArray = ThemeManagerImpl.field317();
                try {
                    try {
                        c_ECFE96 = this.field516;
                        if (nArray == null) break block4;
                        if (c_ECFE96 != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ThemeManagerImpl.a(class_1512);
                    }
                    ThemeManagerImpl c_B4FC8B = this;
                    c_B4FC8B.field516 = new RusherhackImpl54();
                }
                catch (class_151 class_1513) {
                    throw ThemeManagerImpl.a(class_1513);
                }
            }
            c_ECFE96 = this.field516;
        }
        return c_ECFE96;
    }

    @Override
    public ITheme getDefaultTheme() {
        long l = b ^ 0x4E5602B3A4FFL;
        return this.field259;
    }

    @Override
    public ITheme getClickGuiTheme() {
        long l = b ^ 0x4EB5350C0A31L;
        return this.field393;
    }

    @Override
    public void registerTheme(ITheme iTheme) {
        long l = b ^ 0x6A22785977C5L;
        ThemeManagerImpl c_B4FC8B = jsonConfiguration;
        JsonConfiguration jsonConfiguration = JsonConfiguration.createConfiguration(Pair.$(c), iTheme.getName());
        int[] nArray = ThemeManagerImpl.field317();
        try {
            c_B4FC8B.decode10.put(iTheme, jsonConfiguration);
            if (Setting.string140()) {
                ThemeManagerImpl.b("N", (Object)new int[2], (long)-8425881814493484361L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw ThemeManagerImpl.a(class_1512);
        }
    }

    public RusherhackImpl24 b() {
        long l = b ^ 0x716ADB0C3ECDL;
        return this.method51;
    }

    public static void field279(int[] nArray) {
        field154 = nArray;
    }

    public static int[] field317() {
        return field154;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = RusherhackImpl47.a(-5799807000722460184L, -2436610182182279297L, MethodHandles.lookup().lookupClass()).a(93006437406657L);
        long l = b ^ 0x2AC65A4E8CA2L;
        f = new Object[84];
        g = new String[84];
        ThemeManagerImpl.c();
        if (ThemeManagerImpl.field317() == null) {
            ThemeManagerImpl.b("N", (Object)new int[4], (long)8103666528972886480L, (long)l);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00a1\u00a8y\u00b6m\u00cc\u000f\u008e".getBytes("ISO-8859-1"));
                c = ThemeManagerImpl.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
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

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 28;
            case 1 -> 55;
            case 2 -> 20;
            case 3 -> 6;
            case 4 -> 9;
            case 5 -> 16;
            case 6 -> 23;
            case 7 -> 62;
            case 8 -> 54;
            case 9 -> 0;
            case 10 -> 34;
            case 11 -> 13;
            case 12 -> 27;
            case 13 -> 3;
            case 14 -> 14;
            case 15 -> 46;
            case 16 -> 43;
            case 17 -> 58;
            case 18 -> 11;
            case 19 -> 25;
            case 20 -> 48;
            case 21 -> 30;
            case 22 -> 51;
            case 23 -> 45;
            case 24 -> 37;
            case 25 -> 4;
            case 26 -> 21;
            case 27 -> 59;
            case 28 -> 1;
            case 29 -> 44;
            case 30 -> 17;
            case 31 -> 39;
            case 32 -> 8;
            case 33 -> 26;
            case 34 -> 40;
            case 35 -> 41;
            case 36 -> 24;
            case 37 -> 32;
            case 38 -> 31;
            case 39 -> 36;
            case 40 -> 56;
            case 41 -> 50;
            case 42 -> 5;
            case 43 -> 33;
            case 44 -> 38;
            case 45 -> 61;
            case 46 -> 35;
            case 47 -> 63;
            case 48 -> 15;
            case 49 -> 2;
            case 50 -> 57;
            case 51 -> 22;
            case 52 -> 60;
            case 53 -> 18;
            case 54 -> 19;
            case 55 -> 42;
            case 56 -> 12;
            case 57 -> 47;
            case 58 -> 7;
            case 59 -> 10;
            case 60 -> 52;
            case 61 -> 49;
            case 62 -> 53;
            default -> 29;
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
        ThemeManagerImpl.g[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = f;
        f[0] = "NH)n, RR+264BQ`#2<DT:n78QV`\u04e0";
        objectArray[1] = "\u0018TO\u001evN\u0004NMBlZ\u0014M\u0006ShR\u0012H\\\u001emV\u0007J\u0006\u0174";
        objectArray[2] = "\u007fS\rl\u00193a[\u0017#\u007f'fZ6lG";
        objectArray[3] = ")5CPgW7=Y\u001f\u001aG7";
        objectArray[4] = "P.a)\u0015$L4cu\u000f0\\7(d\u000b8Z2r)\u000e<O0(\u037d";
        objectArray[5] = "d+";
        objectArray[6] = "Lx\u0011>%#Lx\u0006b),V3\u0006|)9QBT%y";
        objectArray[7] = "N<\u0012r\u0006VP4\b=dJW)";
        objectArray[8] = "5dF\u007f3/)~D#);9}\u000f2-3?xU\u007f *38T8o.2sL4o\u0013\u000e~D<$";
        objectArray[9] = "8\u001490y\u00113\u001b(\u007f\u0018\u001f8\u0010,%";
        objectArray[10] = "\b\u0019e\u0004\u0007_\u0014\u0003gX\u001dK\u0004\u0000,I\u0019C\u0002\u0005v\u0004\u0014Z\u000eEwC[]\u000e\u0005fE\u0002\u00040\u0002lN\u001a]/\nlN\u0019O\u0015)cY\u0010";
        objectArray[11] = "CQ-\bxe_K/TbqOHdEfyIM>\bc}\\Od\u0218";
        objectArray[12] = "Uf-Ae*I|/\u001d\u007f>Y\u007fd\f{6_z>A~2Jxd\u052b";
        objectArray[13] = "{1F\u0010y?g+DLc+w(\u000f]g#q-U\u0010b'd/\u000f\u0456";
        objectArray[14] = "z(\u001b\u000fk0f2\u0019Sq$v1RBv7pt\u0019W|+at9W|+a\u0018\tR";
        objectArray[15] = Void.TYPE;
        ThemeManagerImpl.g[15] = "java/lang/Void";
        objectArray[16] = "du\f}BPxo\u000e!XDhlE0_Wn)\u00186DQbi\f}c@\u007fs\u0002=W";
        objectArray[17] = Boolean.TYPE;
        ThemeManagerImpl.g[17] = "java/lang/Boolean";
        objectArray[18] = "K#I\u0013G\u000bW9KO]\u001fG:\u0000^Y\u0017A?Z\u0013\u046a";
        objectArray[19] = ".'/n\u0018\u007f2=-2\u0002k\">f#\u0006c$;<n\u000bz({;9\u0019~$8f\t8\u007f2=-2\"k\">\u001a%\rc2!:9";
        objectArray[20] = "\bN\u0003JN9\u0014T\u0001\u0016T-\u0004WJ\u0007S>\u0002\u0012\r\nH)\u0015Z\u0005\u0007Y?Iu6\u0001Z)\u0015Y\n\u0007Y-\u0005P\u0001";
        objectArray[21] = "\rJ$}Ng\u0011P&!Ts\u0001Sm0P{\u0007V7}]b\u000b\u0016\u0011&Oz\u0007J\u000b2_y#h\n";
        objectArray[22] = "\u007f%B\u000eFBc?@R\\Vs<\u000bC[EuyPT][cyuA]E";
        objectArray[23] = "\u0014)\u0003i\u0006_\u001f&\u0012&{G\f!\u001bo";
        objectArray[24] = "=k";
        objectArray[25] = "}z5`W\u001fa`7<M\u000bqc|-J\u0018w&; Q\u000f`n3-@\u0019<A\u001c/H\u000fv";
        objectArray[26] = "5GR\t&|)]PU<h9^\u001bD8`?[A\t5y3\u001bVH:o3R\u001bm'f4vZI2`=@GF `5[";
        objectArray[27] = "#\u0002dXN\u0012?\u0018f\u0004T\u0006/\u001b-\u0015P\u000e)\u001ewX]\u0017%^v\u001f\u0012\u000f9\u0014->I\u0003\u0004\u0011m\u0012P\u0002>2b\u0005Y";
        objectArray[28] = "K5M\r/vW/OQ5bG,\u0004@1jA)^\r<sMi_JssE)OOsSE)OO\u0015bJ#FF/AE4O";
        objectArray[29] = "mRJG\u00043sZP\bg'w\u0017yH^4~";
        objectArray[30] = "9H;XA\u001f%R9\u0004[\u000b5Qr\u0015_\u00033T(XZ\u0007&Vr\u0484";
        objectArray[31] = "}?t\u0015AUa%vI[Aq&=X_Iw#g\u0015ZMb!=\u021a";
        objectArray[32] = "a@nmK2}Zl1Q&mY' U.k\\}mP*~^'\u0150";
        objectArray[33] = "W\u007fXQt\u0000IwB\u001e\u0013\u0001XlOD5\u0007";
        objectArray[34] = ";*#D4^'0!\u0018.J73j\t*B160D/F$4j\u0091";
        objectArray[35] = "\u001168\u001a\u001b{\r,:F\u0001o\u001d/qW\u0005g\u001b*+\u001a\b~\u0017j<[\u0007h\u0017#qw\u0006`\u0018-8A\u001bo\n-0Z";
        objectArray[36] = "5&\u001fHVN)<\u001d\u0014LZ9?V\u0005KI?z\u000b\u0003VR;8\u0011\u001cA\u0015\u0013\u0007\u001d\u0014MZ6=\u0002\u0007FW?";
        objectArray[37] = "'l\u0012?\u001bE!yN_\u0186 {i\u00069\u001b\u001d6m\u0014:";
        objectArray[38] = ")\t\u001d\\?;/\u001cA<\u0201^z\u0015\u001e\u0006v8$\u001e\u0012\u0002";
        objectArray[39] = "'9K\u000e^<y2Q\u0006 tI8\u0011\u0011[;t0D\u0012LX&mN\u000fCe.8M\u0018 ";
        objectArray[40] = "\u000e\u001c*T}.\b\tv4\u03a4KP\u001b~\r0)\u0002\\1[";
        objectArray[41] = "S\u001cu\n<nU\t)j\u04fa\u000b\u0001\u000b}V02\u000b\u000bi\u0010";
        objectArray[42] = "XcC1$|Ku\u001f'\u001a,Vx,7~>V\u0004L8y2Ie\u0002ew;;";
        objectArray[43] = "OF\u0013\u0001gUI\u000e\u001d\u0010\u0005\u0010[\u0016\r\u0007\u007f\nL\u0011vRc\bW\u000e\u0017\u001c>\u0006^|\u001f\nu\tK\u0001\b\ro\u0010&";
        objectArray[44] = "Z\u0001f\u000e{$\u0002G{MF\u0386>[rM!:R\u0007qW7UWYyP+(@^cIF";
        objectArray[45] = "\u000bJ\u0017qSy\r_K\u0011\u024a\u001c\b\u0003\f+\u001as\u001aU\u0014!\"u\u000eB\u0011|_b\tX\b\u0011";
        objectArray[46] = "p41\u007f({v!m\u001f\u02f6\u001ev|1cd&a6j~Ywu<7r$`r&.\u001f";
        objectArray[47] = "e\u0004rN3|dVgP\nrfCQCe|pCq_\nqfFw\u001e:oj\u0006l.";
        objectArray[48] = "%|6_S1#ij?\u0531T{{b\u0006\u001e6)<-P";
        objectArray[49] = "'Q\u001b\u0016\u000fq.\rR\u001f4.,C\u001ed\n.\"B\u0010\u0005Ds,Kb";
        objectArray[50] = "\u0011\u000ePKl\u0010EVALT\u02cdz\u000e]D+\u000b\u0001\u000fNP6i";
        objectArray[51] = "1}\rJh|7hQ*\u0484\u0019kwTT\u007f'+|\u0005D";
        objectArray[52] = "AB+jYBGWw\nRJM[4vE]~Z\"oE'\u001fE\u007f3\u0014EM\u00020e(NDJ-gUYCP4\n";
        objectArray[53] = "'Vs\t\u0002\u00044@/\u001f<T)M\u0001\u000bM;zW!\u0017NZ4\n/\u001e<";
        objectArray[54] = "\u000b\u001fO\u000b\u0011\u007f\u0013\u0011PUa\u01a4aKZ\\\u0006xZ@J\u0019\b@\bG[\u0006\f=\u001f@A\u001fa";
        objectArray[55] = "u8\u0004I~m|dM@E4z!;V5(\u00130\f\u0003\"l(;\u001cF,T";
        objectArray[56] = "x2d)dw&.9n^\u007f>1%x\"y8\\9s'lye0/neB";
        objectArray[57] = "0I,ro\\pB}b\t\u0001dJJaub3U*43\u000bmIws\t";
        objectArray[58] = "['CY\fF]2\u001f9\u03e3#\u0002!XF\u001bM^:^E}";
        objectArray[59] = "\u0014qZ\u0013\u000eLTd\u0019B1KMuJY1IOhANL^HrX#";
        objectArray[60] = "\u0011k\"AG&E33F\u007f\u0519zdiB\u0012=Db!L\u0003";
        objectArray[61] = "\u001e\u0006u\u0018`,\u0018\u0013)xxIA\u0010mIh1\u0004\u0015hA\u0011u\u0013\u0002 \u0001i0\u0016\u0007(x";
        objectArray[62] = "j\u0001,+\u000eYr\u000f3u~\u0567\u0000U9|\u0019^;^)9\u0017f";
        objectArray[63] = "^\n\u0010;\u0018\u001f\u001e\u0001A+~L\u0001\u0004W4%L\u001bx\u0017+E\u0019]\u0011I7\u0018^g";
        objectArray[64] = "s](\u0006~SuHtf\u04ad6)\u001c6\u0006v\nkF3\u0019";
        objectArray[65] = "Ac@'\n>Gv\u001cG\u0019[\u0018e[8\u001d5D~];";
        objectArray[66] = "z;\u0019dR\u001f:.Z5m\u001a+>`j\u000b\u00106 \u0001$V\u001e?R\n%U\u0014\u007fi\u00015\u0010\u001aG";
        objectArray[67] = ",hs;2\u00124fleB\u03f6F<fl%\u0015}7v)+-";
        objectArray[68] = "\u00192m\u0016\u0006m\u0007>-\r6'\u00180u\u0011J0\u000f_y\u000b\n%J.p\u0006Y4u6r\u001aT0\b!u\u0000M]";
        objectArray[69] = "B9yM*dD,%-\u0158\u0001\u001e<mK*<S8\u007fH[";
        objectArray[70] = ".P\u0019J}\brS\u0003\\\u0012>\u000bd&q\u0012\u00001T\u0001B~\\2N\u0017";
        objectArray[71] = "\u0001~xGwPAu)W\u0011\u0001UpE\u0007w\rI~$I*\u0003@\f{_r\u001fJm5\u0002|\u00168";
        objectArray[72] = "\u0018e\u0000Ib\u0005J\"O\u001f^\bHf{\u0014?\fFUM\u0011\u001e\u000eCvT\u001d$gGcRI3^\u0015s\b\u0000^";
        objectArray[73] = "\u0014\u0006`\u001e9I\u0012\u0013<~\u02df,\u0017O{DpC\u0005\u0019cNH";
        objectArray[74] = "\u0015E'T\u0000L\u000f\u0013u\u001a8\u001e\u0018_PL]\u001cuL,@C\u0012HDyCTq";
        objectArray[75] = "xdxr \u0012~q$\u0012\u038cw&c,+m\u0015t$c}";
        objectArray[76] = "d\u001dJ+;\u001b6Z\u0005}\u0007\u00164\u001e:ok90\u0004\u0016vj\u0003Y\u0003\b`b\u00138\u001dDjby";
        objectArray[77] = ">6U\u0019<{lq\u001aO\u0000vn5:Afud6%Ifug$\u001f ?!z-\u0006C>%<,e";
        objectArray[78] = "}q\u0016<\u0001\u0010{dJ\\\u00b4u#`\u000blO\u0019cuH=";
        objectArray[79] = "Ha`\u000b<\u0001X='\u0006@RSn7\u000b-rNe0\u0016/DSj\"\u0016'_)ld\u0012;Z\u0014d1\u0011,9F9;\f#\u0004Nl8\u001b@XK=\"\u000bxH\u0017z/w";
        objectArray[80] = "u\u0003:\u0007h\u0016![+\u0000P\u03a7\u001e\u000e-\u00106WgZu\u00011";
        objectArray[81] = "'CS\u0010~r!V\u000fp\u0196\u0017}\u0002M\u0010v+?XH\u000f\u000f";
        objectArray[82] = "(W\u000eV/wh\\_FI1lY3\u0016/*`WRXr$i%\rN*8cDC\u0013$1\u0011\u001bUK8;pU\bE1I";
        Object[] objectArray2 = objectArray;
        objectArray[83] = ")7ZX8\u0012($NEZ\u0013\"$R\\&\u00045\u0000TA4\b KT\u0016d\u0018>(Y\u00179\u0005O3QK?\u0014#p\u0003@'i&-CE7\u00141*Y\\Z";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ThemeManagerImpl.e(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                ThemeManagerImpl.f[n] = clazz = Class.forName(g[n]);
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
        Field field = ThemeManagerImpl.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ThemeManagerImpl.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ThemeManagerImpl.e(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = ThemeManagerImpl.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ThemeManagerImpl.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ThemeManagerImpl.c(clazz3, string2, clazz2)) != null) {
                    ThemeManagerImpl.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ThemeManagerImpl.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ThemeManagerImpl.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ThemeManagerImpl.f(675888709856641L, 0L);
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
        Method method = ThemeManagerImpl.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ThemeManagerImpl.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ThemeManagerImpl.e(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = ThemeManagerImpl.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ThemeManagerImpl.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ThemeManagerImpl.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ThemeManagerImpl.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ThemeManagerImpl.f(675888709856641L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ThemeManagerImpl.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ThemeManagerImpl.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ThemeManagerImpl.f(675888709856641L, 0L);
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
            if (c == '\u00d6' || c == '\u00e1' || c == 'Q' || c == '\u00d0') {
                field = ThemeManagerImpl.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d6' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e1' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ThemeManagerImpl.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '$' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'N' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ThemeManagerImpl.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ThemeManagerImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ThemeManagerImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
}

