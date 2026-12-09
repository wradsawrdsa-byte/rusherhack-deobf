/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.Rusherhack$2;
import org.rusherhack.client.Rusherhack$34;
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.Rusherhack$74;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.LoggerImpl;
import org.rusherhack.client.api.IRusherHack;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.Entities;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.api.system.IChunkProcessor;
import org.rusherhack.client.api.system.IConfigManager;
import org.rusherhack.client.api.system.IFieldRegistry;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.system.IInteractions;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.system.IRusherHackRegistry;
import org.rusherhack.client.api.system.IServerState;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.system.waypoint.IWaypointManager;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.client.impl.RusherhackImpl19;
import org.rusherhack.client.impl.RusherhackImpl29;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.ServerStateImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Colors;
import org.rusherhack.client.impl.CustomFont;
import org.rusherhack.client.impl.Entities;
import org.rusherhack.client.impl.Language;
import org.rusherhack.client.impl.render.Renderer2DImpl;
import org.rusherhack.client.impl.render.Renderer3DImpl;
import org.rusherhack.core.command.ICommandManager;
import org.rusherhack.core.event.IEventBus;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.locale.Language;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.local.LocalAccess;

public final class RusherHackImpl
implements IRusherHack {
    private RusherhackImpl49 field123;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static HashMap<Rusherhack$2, ClassLoader> invoke84() {
        long l = a ^ 0x64316D69B64CL;
        try {
            long unused0 = 0xBCFB36CF5D11B33L ^ l;
            Class<?> clazz = Class.forName(RusherhackImpl29.a("org.rusherhack.launcher.Bootstrap"));
            long unused1 = 0x23784B3D264D9ACL ^ l;
            Class[] classArray = new Class[5 >> 3];
            HashMap hashMap = (HashMap)((Object)RusherHackImpl.b("\u00c7", (Object)RusherHackImpl.b("\u00c7", clazz, (Object)RusherhackImpl29.b("getCorePlugins", clazz, classArray), (Object)classArray, (long)6926683411160897120L, (long)l), null, (Object)new Object[3 >> 2], (long)6934017957413551280L, (long)l));
            HashMap<Rusherhack$2, ClassLoader> hashMap2 = new HashMap<Rusherhack$2, ClassLoader>();
            hashMap.forEach((object2, classLoader) -> {
                long l = a ^ 0x1FC5FA0654BL;
                HashMap hashMap = hashMap2;
                hashMap2 = object2;
                object2 = hashMap;
                long unused0 = 0x26060AE1D7F2BCBBL ^ l;
                File file = new File(hashMap2.get(")&#*").getAsString());
                long unused1 = 0x5B411250F16C48E0L ^ l;
                hashMap2 = RusherhackImpl19.field311(hashMap2.getAsJsonObject("metadata"));
                hashMap2 = new Rusherhack$2(file, (RusherhackImpl31)((Object)hashMap2));
                ((HashMap)object2).put(hashMap2, classLoader);
            });
            return hashMap2;
        }
        catch (Throwable throwable) {
            long unused2 = 0x795B273305F67BA0L ^ l;
            Object[] objectArray = new Object[3 >> 1];
            objectArray[2 & 5] = throwable;
            RusherHackImpl.b("\u00c7", (Object)RusherhackImpl49.field591, (Object)"Failed to run Bootstrap#getCorePlugins", (Object)objectArray, (long)6926830871019972446L, (long)l);
            return null;
        }
    }

    @Override
    public IThemeManager getThemeManager() {
        long l = a ^ 0x2E0D688F7A11L;
        return this.field123.invoke130();
    }

    @Override
    public Entities entities() {
        long l = a ^ 0x252DD4969798L;
        return Entities.string129;
    }

    @Override
    public Colors colors() {
        long l = a ^ 0x5199CFA237C0L;
        return Colors.invoke11;
    }

    @Override
    public IServerState getServerState() {
        long l = a ^ 0x4ACF504994CAL;
        return ServerStateImpl.field482;
    }

    @Override
    public IBindManager getBindManager() {
        long l = a ^ 0x34E5D2061540L;
        return this.field123.invoke113();
    }

    public static void string67(Runnable object) {
        long l = a ^ 0x187869D09E6FL;
        Runnable runnable = object;
        try {
            long unused0 = 0x12E15CFECA2F65E3L ^ l;
            object = Class.forName(RusherhackImpl29.a("org.rusherhack.launcher.Bootstrap"));
            long unused1 = 0x2FC8498497BAB536L ^ l;
            Class[] classArray = new Class[5 >> 2];
            classArray[2 & 5] = Runnable.class;
            Object[] objectArray = new Object[2 ^ 3];
            objectArray[3 >> 2] = runnable;
            RusherHackImpl.b("\u00c7", (Object)RusherHackImpl.b("\u00c7", object, (Object)RusherhackImpl29.b("execMain", object, classArray), (Object)classArray, (long)5189265609802595907L, (long)l), null, (Object)objectArray, (long)5195439630122046611L, (long)l);
            return;
        }
        catch (Throwable throwable) {
            long unused2 = 0x5F2059A12F863E39L ^ l;
            Object[] objectArray = new Object[3 >> 1];
            objectArray[3 ^ 3] = throwable;
            RusherHackImpl.b("\u00c7", (Object)RusherhackImpl49.field591, (Object)"Failed to run Bootstrap#execMain", (Object)objectArray, (long)5188841332086656893L, (long)l);
            return;
        }
    }

    @Override
    public Language getLanguage() {
        block6: {
            Language module_A04050;
            block5: {
                long l = a ^ 0x9C68CADED57L;
                int[] nArray = RusherhackImpl15.invoke43();
                try {
                    try {
                        module_A04050 = Language.invoke15;
                        if (nArray != null) break block5;
                        if (module_A04050 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherHackImpl.a(class_1512);
                    }
                    module_A04050 = Language.invoke15.invoke92.getValue();
                }
                catch (class_151 class_1513) {
                    throw RusherHackImpl.a(class_1513);
                }
            }
            return (Language)((Object)module_A04050);
        }
        return null;
    }

    @Override
    public IWindowManager getWindowManager() {
        long l = a ^ 0x4812F3239D55L;
        return this.field123.invoke15();
    }

    @Override
    public Fonts fonts() {
        long l = a ^ 0x6D8B929C6448L;
        return CustomFont.field620;
    }

    @Override
    public IWaypointManager getWaypointManager() {
        long l = a ^ 0x34CD0FE3C2BCL;
        return this.field123.invoke37();
    }

    @Override
    public IRelationManager getRelationManager() {
        long l = a ^ 0x2A844AE675E7L;
        return this.field123.invoke111();
    }

    @Override
    public IRenderer2D getRenderer2D() {
        long l = a ^ 0x7C7DEE23FC39L;
        return Renderer2DImpl.field276;
    }

    @Override
    public IRenderer3D getRenderer3D() {
        long l = a ^ 0x22576D97FBC5L;
        return Renderer3DImpl.invoke110;
    }

    @Override
    public ILogger createLogger(String object) {
        long l = a ^ 0xA0077B697C8L;
        RusherHackImpl c_A0C98F = object2;
        Object object2 = object;
        object = c_A0C98F;
        return new LoggerImpl((String)object2, RusherhackImpl49.field591, null);
    }

    @Override
    public IFeatureManager<IModule> getModuleManager() {
        long l = a ^ 0x66A90401EB6CL;
        return this.field123.invoke26();
    }

    @Override
    public IRusherHackRegistry getRegistry() {
        long l = a ^ 0x3D57C2DB42DBL;
        return this.field123.invoke16();
    }

    @Override
    public IFieldRegistry getFieldRegistry() {
        long l = a ^ 0x7212B509AEF4L;
        return this.field123.invoke29();
    }

    @Override
    public String getVersion() {
        long l = a ^ 0x5E606E5E5B64L;
        return Rusherhack$74.field61;
    }

    @Override
    public Path getPath() {
        long l = a ^ 0x2238B54CA23FL;
        return RusherhackImpl49.field334.toPath();
    }

    @Override
    public INotificationManager getNotificationManager() {
        long l = a ^ 0x7E5163B56065L;
        return this.field123.invoke135();
    }

    @Override
    public IChunkProcessor getChunkProcessor() {
        long l = a ^ 0x44BCC9FEB17AL;
        return this.field123.invoke50();
    }

    @Override
    public ICommandManager getCommandManager() {
        long l = a ^ 0x4B7E99CD578CL;
        return this.field123.invoke11();
    }

    @Override
    public IConfigManager getConfigManager() {
        long l = a ^ 0x16D29FF29753L;
        return this.field123.invoke69();
    }

    @Override
    public IInteractions interactions() {
        long l = a ^ 0x282A6976295AL;
        return Rusherhack$34.field424;
    }

    @Override
    public IEventBus getEventBus() {
        long l = a ^ 0x635FA092999CL;
        return RusherhackImpl49.invoke132;
    }

    public void string30(RusherhackImpl49 object) {
        long l = a ^ 0x165A9FDD9923L;
        RusherHackImpl c_A0C98F = object2;
        Object object2 = object;
        object = c_A0C98F;
        ((RusherHackImpl)object).field123 = object2;
    }

    @Override
    public IRotationManager getRotationManager() {
        long l = a ^ 0x3954F34923B4L;
        return this.field123.field433();
    }

    @Override
    public IHudManager getHudManager() {
        long l = a ^ 0x19AB356C675FL;
        return this.field123.invoke5();
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x8FC;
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
                throw new RuntimeException("org/rusherhack/client/RusherHackImpl", exception);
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
            RusherHackImpl.c[n2] = RusherHackImpl.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherHackImpl.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/RusherHackImpl" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 39;
            case 1 -> 63;
            case 2 -> 41;
            case 3 -> 8;
            case 4 -> 37;
            case 5 -> 52;
            case 6 -> 30;
            case 7 -> 34;
            case 8 -> 15;
            case 9 -> 22;
            case 10 -> 56;
            case 11 -> 57;
            case 12 -> 17;
            case 13 -> 2;
            case 14 -> 45;
            case 15 -> 0;
            case 16 -> 13;
            case 17 -> 50;
            case 18 -> 11;
            case 19 -> 25;
            case 20 -> 27;
            case 21 -> 53;
            case 22 -> 38;
            case 23 -> 23;
            case 24 -> 42;
            case 25 -> 14;
            case 26 -> 47;
            case 27 -> 49;
            case 28 -> 32;
            case 29 -> 24;
            case 30 -> 43;
            case 31 -> 44;
            case 32 -> 10;
            case 33 -> 9;
            case 34 -> 4;
            case 35 -> 5;
            case 36 -> 21;
            case 37 -> 35;
            case 38 -> 36;
            case 39 -> 51;
            case 40 -> 48;
            case 41 -> 28;
            case 42 -> 6;
            case 43 -> 12;
            case 44 -> 7;
            case 45 -> 3;
            case 46 -> 20;
            case 47 -> 61;
            case 48 -> 60;
            case 49 -> 46;
            case 50 -> 33;
            case 51 -> 55;
            case 52 -> 58;
            case 53 -> 18;
            case 54 -> 29;
            case 55 -> 54;
            case 56 -> 19;
            case 57 -> 40;
            case 58 -> 62;
            case 59 -> 26;
            case 60 -> 16;
            case 61 -> 59;
            case 62 -> 31;
            default -> 1;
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
        RusherHackImpl.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "\u0011.U\u0010;@\r4WL!T\u001d7\u001c]%\\\u001b2F\u0010\u000e";
        objectArray[1] = "^wB1c?Bm@my+Rn\u000b|}#TkQ1\u044e";
        objectArray[2] = "\u0013S5\u0002QB\u000fI7^KV\u001fJ|OO^\u0019O&\u0002JZ\fM|\u048c";
        objectArray[3] = "\u0004$zyn\f\u0018>x%t\u0018\b=34s\u000b\u000exq8{\u001e\u00028zyU5\u00041";
        objectArray[4] = "pn\u0006\u0001\u0001\f{a\u0017N|\u0014hf\u001e\u0007";
        objectArray[5] = "]0Y73E(\u0010R8\"\nI\u001eY3&P=";
        objectArray[6] = Void.TYPE;
        RusherHackImpl.f[6] = "java/lang/Void";
        objectArray[7] = "->}P\u0001|&1l\u001f]u!3nR[>\n:\u007fY@t";
        objectArray[8] = "8|d\u0016J)3suY+'8xq\u0003";
        objectArray[9] = "\nT=/$6\u007ft6 5y\u001ez=+1#j";
        objectArray[10] = "3H%e@\u0019/R'9Z\r?Ql(]\u001e9\u0014.$U\u000b5T%e~\u0003;]'9";
        objectArray[11] = "p\u001fG\u000fY\u0014{\u0010V@4\u0014{\rB";
        objectArray[12] = "\f\u0016)MO\u001cy6\"B^S\u00146\"_JF";
        objectArray[13] = "\fzb\u001e7e\u0012rxQQq\u0015sY\u001ei";
        objectArray[14] = ")c\u001f\u0004AX7k\u0005K\tX-a\u001d\f\u0000Cm@\u0000&\u0000C0w\u0004\u0000\u001d";
        objectArray[15] = "\u0017(\bQ\u0017\u001c\u000b2\n\r\r\b\u001b1A\u001c\n\u001b\u001dt\u0001\u0010\u0011\u0000\u001e3\f\u001e\u0011\u0000\u00174A\u000b\u001c\u0019\u001dt!\u0010\u0011\u0000\u001e3\f\u001e\u0011\u0000\u00174";
        objectArray[16] = "djn03oxpll){hs'}.hn6jq,wjvm0 hlmd{/n%K}l(tl[hn5oy}";
        objectArray[17] = "*\u001d86ew6\u0007:j\u007fc&\u0004q{{k \u0001+6~o5\u0003q\u043f";
        objectArray[18] = "ZO\u001b8|\tFU\u0019df\u001dVVRub\u0015PS\b8g\u0011EQR\u01be";
        objectArray[19] = "f`)y\u000e7zz+%\u0014#jy`4\u0010+l|:y\u0015/y~`\u0570";
        objectArray[20] = "N3-M_RR)/\u0011EFB*d\u0000AND/>MDJQ-d\u02c8";
        objectArray[21] = "\u0011H5>U\u0005\rR7bO\u0011\u001dQ|sK\u0019\u001bT&>N\u001d\u000eV|\u0270";
        objectArray[22] = "\u0010\u001fEiw_\u001c\u0017D\">W\u0000\u001fFiZC\u001c\u001eg%zU\u0010\u0004";
        objectArray[23] = "uuu\u0001vUiow]lAyl<LhI\u007fif\u0001mMjk<\u03a7";
        objectArray[24] = "PN\u0003N\u001a'\\F\u0002\u0005S/@N\u0000N7;\\O+\f\u0018%VO\u001a";
        objectArray[25] = "n\u0003\u000b\u0013\u0014\tr\u0019\tO\u000e\u001db\u001aB^\t\u000ed_\tK\u0003\u0012u_)K\u0003\u0012u3\u0019N";
        objectArray[26] = "[t=9\u0003'^;\r1A+";
        objectArray[27] = "b!U\u0003\u001b$a/\r\u0004\\&mns\u0003A\"";
        objectArray[28] = "ujUZ$GipW\u0006>Sys\u001c\u0017:[\u007fvFZ?_jt\u001c\u008f";
        objectArray[29] = "\r a\u0013o\u0018\u0011:cOu\f\u00019(^q\u0004\u0007<r\u0013t\u0000\u0012>(\u0169";
        objectArray[30] = "\u000b\u0012I#Z'\u0017\bK\u007f@3\u0007\u000b\u0000nD;\u0001\u000eZ#A?\u0014\f\u0000\u0232";
        objectArray[31] = "H:xS\u0012\u001cT z\u000f\b\bD#1\u001e\f\u0000B&kS\t\u0004W$1\u054a";
        objectArray[32] = "2\bFA\u0018T.\u0012D\u001d\u0002@>\u0011\u000f\f\u0006H8\u0014UA\u0003L-\u0016\u000f\u0095";
        objectArray[33] = "P|Y4@\u0003Lf[hZ\u0017\\e\u0010y^\u001fZ`J4\u046b";
        objectArray[34] = "Z\u001e\u0006u\u0007\u0010F\u0004\u0004)\u001d\u0004V\u0007O8\u0019\fP\u0002\u0015u\u001c\bE\u0000O\u04a3";
        objectArray[35] = "+m\u00151\u007f\u00047w\u0017me\u0010't\\|a\u0018!q\u00061d\u001c4s\\\u01ee";
        objectArray[36] = "sK>f2NoQ<:(Z\u007fRw+,RyW-f)VlUw\u0148";
        objectArray[37] = "-Rs*\b>1Hqv\u0012*!K:g\u0016\"'N`*\u0013&2L:v\u001f%&Ef*\u03b1";
        objectArray[38] = "f+ZK^^z1X\u0017DJj2\u0013\u0006@Bl7IKEFy5\u0013\u02e4";
        objectArray[39] = "Nf\u0010I=tR|\u0012\u0015'`B\u007fY\u0004#hDz\u0003I&lQxY\u0015*oEq\u0005I\u0465";
        objectArray[40] = "k79cf\rw-;?|\u0019g.p.x\u0011a+*c}\u0015t)p\u01f1";
        objectArray[41] = "6mMXZ~*wO\u0004@j:t\u0004\u0015Db<q^XAf)s\u0004\u026a";
        objectArray[42] = "*\u0000.#P\t6\u001a,\u007fJ\u001d&\u0019gnN\u0015 \u001c=#K\u00115\u001eg\u016b";
        objectArray[43] = "]aWt \u0016A{U(:\u0002Qx\u001e9>\nW}Dt\u02f6";
        objectArray[44] = "'f[jD.;|Y6^:+\u007f\u0012'Z2-zHj\u010f";
        objectArray[45] = "SnPJ0^OtR\u0016*J_w\u0019\u0007-YY2D\u00016_UrPJ\u0011NHh^\n%";
        objectArray[46] = "mL21\u001a5mL%m\u0016:w\u0007%s\u0016/pvw*F";
        objectArray[47] = "\u000eX\u001f\u00050W\u0012B\u001dY*C\u0002AVH.K\u0004D\f\u0005+O\u0011FV\u0397";
        objectArray[48] = "*L7\u000f.76V5S4#&U~B0+ P$\u000f=2,\u0010#D(6,P7\u000f\u0011-![\u0003D(6,P7";
        objectArray[49] = "aew+\u001ek}\u007fuw\u0004\u007fm|>f\u0000wkyd+\u03a8";
        objectArray[50] = "(\u0000";
        objectArray[51] = "Br_y\u0004vAw\u001b\u007fe\u0233{e^y\u0018o\nz\u001bd\u0005\u000f";
        objectArray[52] = "6\u001ab\u0011M\u001c$\u0006j\u0012+\u02fa[\tk\u0019R\u0000`[~\u0011Ug4\fr\nJ\n%\u0000b\u0013+";
        objectArray[53] = "oRif\u0003YvZia=\u0090\u0013M71WZ.T?1P";
        objectArray[54] = "8MN\u001c(pk_G\u0014Oz:J>\u0000\u0014i-W\u0011\u0014O.9VI\u0003r%*D\u0014{";
        objectArray[55] = "4\u0002\u001a{\u001b\u001c$P\u0000oy\u023cN\u0011\fu\b\f<\u0001^o\u001c";
        objectArray[56] = "jB\b\u001b\txe@\u0010v\u0119\u0012mMN\u0011\u0011knH\n\u0017";
        objectArray[57] = "k$SF1\u0012z,\r\u0007[\u049d\u0000~[\u0007#F>oSYb";
        objectArray[58] = "D\t\b\u0003\u000f;G\fL\u0005n\u016e}\u001bQ]W:\u0019\u000fW\u000bPB";
        objectArray[59] = "7wkx'J4r/~F\u050c\u000e'+ =Z3|*x}3";
        objectArray[60] = "\u0014U\u0013\u001c;$\u0017PW\u001aZ\u0503-Q\u0015Ca,\u001cAK\u0000>]";
        objectArray[61] = "F',~[\u0002E\"hx:\u008f\u007f)'dH\u001a\u0019\u007f/uW{";
        objectArray[62] = "OZ+>p\u001dLX\u007fh\u001eH\\O\u001ahzZ\\3ys/@]Mt{#_1";
        objectArray[63] = "FBanB\u0000B\\tk.\u001b\u001d\\ajCzFP7nB\u0004KX;q.D\u0010[i3\u0011J\u0000\u001aw\t\u0013\bJEjw\u001e\u0000FZ\u0006";
        objectArray[64] = "\u0005XU\u001eBP\u000b]\u0013^/\u050e`V\u0005\\V\u0003^X\u0000\u001a\u0016";
        objectArray[65] = ">Zr\u0015.H=_6\u0013O\u0120\u0007T%\u001e6^;\tp\u001b61";
        objectArray[66] = "I\u001c K5\u0019J\u0019dMT\u02c4p\u0017i\u0015i\u0005I\u0012u\u001dl`";
        objectArray[67] = "w\\xX\u0007\u0010tY<^f\u0545N\nzFW\u0006!_<O\r";
        objectArray[68] = "f\u0007A1N;.\u0002\u0014{r\u0255\u0017\u0010\u0016;I8t\u000eOh\u0000E";
        objectArray[69] = "mD\u000f\u001f*\u0000nAK\u0019K\u0291TL\b\u00117\u0017)D\u0005\u001a.";
        objectArray[70] = "PA\t/\u001eQK\u0010\u0004+ \u04064\u001eSs\u001dS\b\u0005\u0002~\u0019";
        objectArray[71] = "7\u0019\u001dEK\u0006;\u001a\u0011\u0017.PaZ7\u0012E^\u0006IF\u0016A_yJ\u0017\u0015B>:IB\u0019\u0014R~NJ\u0014.";
        objectArray[72] = "(u2;;@+pv=Z\u00ed\u0011p9a%@k t6f9";
        objectArray[73] = "F\u0000\u001d\u0005\u0017y\u0010\u001b\u0017\u001e|;,]\u0012\u0015Bo\u0011V\u0001\u0007\u001f\u0017\u0017\b\u001cK\u0004*\u001c\u001b\u000e\u0016|";
        objectArray[74] = "@3\u0001\u0011\u001cXHqQ\\$\u009f&2\u000fL\u001a\u0011\u001b9\u001c^G";
        objectArray[75] = "\\l\u001d\u001d]\u0015_iY\u001b<\u0474efM\u0006@\u0001\u0014fL\u0019^l";
        objectArray[76] = "6\u0017>w\u0010\\5\u0012zqq\u04cc\u000f\u0006ah@W0\u0003;v\u000f%";
        objectArray[77] = "fR1\u000eG\u001fa\u001b5\u001a5\u0177\u0019\\ \u001fD\u0014`[i\u001bP";
        objectArray[78] = "\u0014-hA>5\u0017(,G_\u050a-$>X`/\u00128c_!";
        objectArray[79] = "qp|~\u0015\u0016ru8xt\u01f3Hr7p\bT!`\u007fp\ro";
        objectArray[80] = "^X|\u001b\u001fLTTj\u001d'\u04e6&Q}S\u001f\u0006T[qE\u0019";
        objectArray[81] = "\fFI*\b\fU\u0007\u0004qjZL\u0003^`j\fX\u0019\u0007bW\u0007K\u000bZ\u001aT\\O\u0016\u0003%ZL\u000e\b9&\u0003\u000fTCUb\u0004\u0007Yy";
        objectArray[82] = " .c|KTr;k{,\u0000#)[~n\u0014)3UoN\u0002%)\u0012>B\u000fp-/5Q\u001d-U|~]\u0016)n.kU\u0011N";
        objectArray[83] = "(\u0004#S\u0013H \t(J}I.`#S\u001d5+\b*O\u0004L \t;\u0015}";
        objectArray[84] = "\u0011*D~\u00035\u001e(\\\u0013\u0013_P|Xy\u001bbR1\\pz \u001f-SrG\"R)Z\u0013";
        objectArray[85] = "P\t1!S2W@55!\u040c/\b</SzWAk!P";
        objectArray[86] = "\u0016\u0015\u0010\r\u0014'D\u0000\u0018\nss\u0015\u0012aO\u001d|F\u0016\\D\u000en\u001bn\u000e\u000fJ{\u001f\u000b]\u001dCsx";
        objectArray[87] = ").&\n7\"})e\u0011T\"{+U\u0018?)\u007f-t\u0019\u0011 j7~\u0019Tvx7'\ri}k%zud2q3r\f0#gh\u0019H4*q;cL*?tW";
        objectArray[88] = ")6s|\u0010Y>.qbn\u001a@tgePN}\u007ftw\r6{!i;\u0016\u000bp2{fn";
        objectArray[89] = "\u000b+\u0006Cw[Ib\u0003EK\u042dvn\u0002\u00015\u001a\u000b,K\u00043";
        objectArray[90] = ":k~[fL9n:]\u0007\u0157\u0003{:U=O3i8\u0001~5";
        objectArray[91] = "\u001b\u0016L6\u000f\n\u0018\u0013\b0n\u04ad\"\u0004H7\u0002\u001eK\u0013\u000bm\u000es";
        objectArray[92] = "tYR\u0010\u001d\u0015w\\\u0016\u0016|\u019aMT\b\u0018\u001d\u0011<S\tH\u0004l";
        objectArray[93] = "\u0005NW\u0019\u0003\u0012QI\u0014\u0002`\u0013]M.\u000f\u0005\u0010:\f\u0006\u0006^\u0005\u0007\u0007\u0015\u0014\u0003}\u0005NW\u0019\u0003\u0012QI\u0014\u0002`";
        Object[] objectArray2 = objectArray;
        objectArray[94] = "$\u0005\u0011\u0010S\u001a(\u0006\u001dB6Zh@v\u0013D\u0013rP\b\u001eL\u001fm<K\\\u0007EyBFT\u000bZ\u0015\u0001\u0004\u001fQNk\f\f\u0013N\"";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherHackImpl.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherHackImpl.e[n] = clazz = Class.forName(f[n]);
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
        Field field = RusherHackImpl.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherHackImpl.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherHackImpl.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherHackImpl.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherHackImpl.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherHackImpl.a(clazz3, string2, clazz2)) != null) {
                    RusherHackImpl.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherHackImpl.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherHackImpl.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherHackImpl.b(607296988892797L, 0L);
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
        Method method = RusherHackImpl.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherHackImpl.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherHackImpl.a(l, l2);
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
                clazz3 = RusherHackImpl.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherHackImpl.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherHackImpl.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherHackImpl.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherHackImpl.b(607296988892797L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherHackImpl.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherHackImpl.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherHackImpl.b(607296988892797L, 0L);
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
            if (c == '\u00e2' || c == 'p' || c == 'a' || c == '\u00cd') {
                field = RusherHackImpl.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherHackImpl.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherHackImpl.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/RusherHackImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherHackImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherHackImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

