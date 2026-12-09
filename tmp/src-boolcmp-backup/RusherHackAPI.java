/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api;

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
import org.rusherhack.client.api.Globals;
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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.ICommandManager;
import org.rusherhack.core.event.IEventBus;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.locale.Language;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RusherHackAPI {
    private static IRusherHack invoke19;
    public static final boolean PLUGINS_ENABLED;
    private static Setting[] field279;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static IWaypointManager getWaypointManager() {
        long l = a ^ 0x6BDED2044780L;
        return invoke19.getWaypointManager();
    }

    public static Colors colors() {
        long l = a ^ 0x47F4836A6FEAL;
        return invoke19.colors();
    }

    public static IRenderer3D getRenderer3D() {
        long l = a ^ 0x60D199769B60L;
        return invoke19.getRenderer3D();
    }

    public static IThemeManager getThemeManager() {
        long l = a ^ 0xE138D990CFEL;
        return invoke19.getThemeManager();
    }

    public static IBindManager getBindManager() {
        long l = a ^ 0x2AF57443CFF0L;
        return invoke19.getBindManager();
    }

    public static IRusherHackRegistry getRegistry() {
        long l = a ^ 0x18A79566C551L;
        return invoke19.getRegistry();
    }

    public static Path getPath() {
        long l = a ^ 0x2CF692F1162L;
        return invoke19.getPath();
    }

    @Deprecated
    public static void sendNotification(NotificationType object, String string, String object2) {
        long l = a ^ 0x6578926D02FL;
        NotificationType notificationType = object;
        object = object2;
        object2 = notificationType;
        CallSite callSite = RusherHackAPI.b("\u00dd", (long)-1918356313636227625L, (long)l);
        RusherHackAPI.b("\u00dd", (long)-1917477810642758223L, (long)l).send(object2, string, object);
        CallSite callSite2 = callSite;
        try {
            if (RusherHackAPI.b("\u00dd", (long)-1909984892360470600L, (long)l) != false) {
                RusherHackAPI.b("\u00dd", (Object)new Setting[5], (long)-1917883291775257927L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw (Throwable)RusherHackAPI.b("\u00dd", (Object)class_1512, (long)-1917681443426798390L, (long)l);
        }
    }

    public static IRelationManager getRelationManager() {
        long l = a ^ 0x5F4EF5C9C07BL;
        return invoke19.getRelationManager();
    }

    public static IFieldRegistry getFieldRegistry() {
        long l = a ^ 0x12641EFBD6A4L;
        return invoke19.getFieldRegistry();
    }

    public static IWindowManager getWindowManager() {
        long l = a ^ 0x6B3F0FF05444L;
        return invoke19.getWindowManager();
    }

    public static Language getLanguage() {
        long l = a ^ 0x650A1CF24B12L;
        return invoke19.getLanguage();
    }

    public static IRotationManager getRotationManager() {
        long l = a ^ 0x2ACF248BF334L;
        return invoke19.getRotationManager();
    }

    public static IChunkProcessor getChunkProcessor() {
        long l = a ^ 0x471509EC8D71L;
        return invoke19.getChunkProcessor();
    }

    public static IServerState getServerState() {
        long l = a ^ 0x3FA069E85DEAL;
        return invoke19.getServerState();
    }

    @Deprecated
    public static void sendNotification(NotificationType object, String object2) {
        block4: {
            boolean bl;
            long l;
            block6: {
                block5: {
                    l = a ^ 0x50C0542B1E31L;
                    NotificationType notificationType = object;
                    object = object2;
                    object2 = notificationType;
                    CallSite callSite = RusherHackAPI.b("\u00dd", (long)3134214585861045193L, (long)l);
                    RusherHackAPI.b("\u00dd", (long)3133826396430539695L, (long)l).send(object2, "", object);
                    CallSite callSite2 = callSite;
                    try {
                        try {
                            if (callSite2 == null) break block4;
                            if (RusherHackAPI.b("\u00dd", (long)3125507263795560870L, (long)l) == false) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw (Throwable)RusherHackAPI.b("\u00dd", (Object)class_1512, (long)3133749378777496276L, (long)l);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)RusherHackAPI.b("\u00dd", (Object)class_1513, (long)3133749378777496276L, (long)l);
                    }
                }
                bl = true;
            }
            RusherHackAPI.b("\u00dd", (boolean)bl, (long)3134471216826276837L, (long)l);
        }
    }

    public static Fonts fonts() {
        long l = a ^ 0x28F7538AE2FAL;
        return invoke19.fonts();
    }

    public static Entities entities() {
        long l = a ^ 0x7197DC44D2A3L;
        return invoke19.entities();
    }

    public static IConfigManager getConfigManager() {
        long l = a ^ 0x1B2AE56FA9D6L;
        return invoke19.getConfigManager();
    }

    public static IRenderer2D getRenderer2D() {
        long l = a ^ 0x2B229E9F8F2L;
        return invoke19.getRenderer2D();
    }

    public static void schedule(Runnable runnable) {
        long l = a ^ 0x4766297D1782L;
        Globals.mc.method_63588(runnable);
    }

    public static String getVersion() {
        long l = a ^ 0x495F26D8C86EL;
        return invoke19.getVersion();
    }

    public static Path getConfigPath() {
        long l = a ^ 0x60EF572FE7B9L;
        long unused0 = 0x2041128FDDC6A918L ^ l;
        return RusherHackAPI.getPath().resolve("config");
    }

    public static IFeatureManager<IModule> getModuleManager() {
        long l = a ^ 0x5FAAD5B743B7L;
        return invoke19.getModuleManager();
    }

    public static IEventBus getEventBus() {
        long l = a ^ 0x1EEC980F52D7L;
        return invoke19.getEventBus();
    }

    public static ICommandManager getCommandManager() {
        long l = a ^ 0x6E18E2A17028L;
        return invoke19.getCommandManager();
    }

    public static ILogger createLogger(String string) {
        long l = a ^ 0x60B3A187FACDL;
        return invoke19.createLogger(string);
    }

    public static INotificationManager getNotificationManager() {
        long l = a ^ 0x21C45C229773L;
        return invoke19.getNotificationManager();
    }

    public static IHudManager getHudManager() {
        long l = a ^ 0x2245F1D22FA6L;
        return invoke19.getHudManager();
    }

    public static IInteractions interactions() {
        long l = a ^ 0x398F05332758L;
        return invoke19.interactions();
    }

    public static void string10(Setting[] settingArray) {
        field279 = settingArray;
    }

    public static Setting[] s() {
        return field279;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x29E0;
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
                throw new RuntimeException("org/rusherhack/client/api/RusherHackAPI", exception);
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
            RusherHackAPI.c[n2] = RusherHackAPI.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherHackAPI.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/RusherHackAPI" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 28;
            case 1 -> 4;
            case 2 -> 1;
            case 3 -> 20;
            case 4 -> 56;
            case 5 -> 8;
            case 6 -> 32;
            case 7 -> 33;
            case 8 -> 5;
            case 9 -> 37;
            case 10 -> 12;
            case 11 -> 52;
            case 12 -> 54;
            case 13 -> 11;
            case 14 -> 53;
            case 15 -> 27;
            case 16 -> 0;
            case 17 -> 24;
            case 18 -> 35;
            case 19 -> 51;
            case 20 -> 30;
            case 21 -> 38;
            case 22 -> 15;
            case 23 -> 58;
            case 24 -> 59;
            case 25 -> 7;
            case 26 -> 21;
            case 27 -> 55;
            case 28 -> 13;
            case 29 -> 19;
            case 30 -> 36;
            case 31 -> 44;
            case 32 -> 49;
            case 33 -> 26;
            case 34 -> 62;
            case 35 -> 31;
            case 36 -> 34;
            case 37 -> 42;
            case 38 -> 43;
            case 39 -> 16;
            case 40 -> 46;
            case 41 -> 22;
            case 42 -> 23;
            case 43 -> 48;
            case 44 -> 45;
            case 45 -> 50;
            case 46 -> 18;
            case 47 -> 47;
            case 48 -> 17;
            case 49 -> 41;
            case 50 -> 25;
            case 51 -> 6;
            case 52 -> 9;
            case 53 -> 60;
            case 54 -> 14;
            case 55 -> 29;
            case 56 -> 10;
            case 57 -> 40;
            case 58 -> 63;
            case 59 -> 2;
            case 60 -> 57;
            case 61 -> 3;
            case 62 -> 39;
            default -> 61;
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
        RusherHackAPI.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "\r\u001eRx:6\u0011\u0004P$ \"\u0001\u0007\u001b5$*\u0007\u0002Ax)3\u000bB|\u0004=0\n\tG\u001e) \t";
        objectArray[1] = "\"Sk&\u000fO>Iiz\u0015[.J\"k\u0012H(\u000fi~\u0018T9\u000fEM\u000b_#UN}\u000e";
        objectArray[2] = " G\u001bb=\u0001<]\u0019>'\u0015,^R/#\u001d*[\bb.\u0004&\u001b.9<\u001c*G4-,\u001f\u000ee5";
        objectArray[3] = "\u001f\u0001qk4\u000b\u0003\u001bs7.\u001f\u0013\u00188&*\u0017\u0015\u001dbk'\u000e\u0019]c,h\n\u0018\u0016{ h7$\u001bs(#3\u0011\u001dw\"#\f";
        objectArray[4] = "u6\u0018[h\u0010i,\u001a\u0007r\u0004y/Q\u0016v\f\u007f*\u000b[{\u0015sj\n\u0001s\tij\u0010\u0017p\u0000y0\f[J\t{=\u001a\u0007W\u0000i7\u001e\u0012\u007f";
        objectArray[5] = "I<@x\u001e,B3Q7c4Q4X~";
        objectArray[6] = "\u000eL3\u0017w?\rBk\u00100=\u0001\u0003\u0015\u0017-9";
        objectArray[7] = "D\u0010l%IRX\nnySFH\t%hWNN\f\u007f%ZWBLxrHSN\u000f%BxO^\f`[IHH\u0007xxTU";
        objectArray[8] = "H{~@\u001e\u0010Ta|\u001c\u0004\u0004Db7\r\u0000\fBgm@\r\u0015N'j\u0017\u001f\u0011Bd7'?\u0000U\u007f|\u001c?\u0011F}|";
        objectArray[9] = "W\u000f+O%\u0011K\u0015)\u0013?\u0005[\u0016b\u0002;\r]\u00138O6\u0014QS?\u0018$\u0010]\u0010b\u00166\u001dH\u0012%\u000f#Jq*-\u0018'\u000bQ\u00138,6\nY\u001a)\u0013";
        objectArray[10] = "BX\u001dgG_^B\u001f;]KNAT*ZXH\u0004\t,A^DD\u001dgfOY^\u0013'R";
        objectArray[11] = Boolean.TYPE;
        RusherHackAPI.f[11] = "java/lang/Boolean";
        objectArray[12] = "lQ-\u000e\u0019FlQ:R\u0015Iv\u001a:L\u0015\\qkh\u0015E";
        objectArray[13] = "\n\u0010\t{\u001d>\u0016\n\u000b'\u0007*\u0006\t@6\u0003\"\u0000\f\u001a{\u000e;\fL\u001d,\u001c?\u0000\u000f@\u001c!$\u0011\u000b\b<\f*\u0011\u000b\u0001;\"*\u000b\u0003\t0\u001d";
        objectArray[14] = "\u0011,n\u0015z\u001a\r6lI`\u000e\u001d5'Xg\u001d\u001bpgT|\u0006\u00187jZ|\u0006\u00110'ug\u001b\u00178`Xi\u001b\u00171goq\u001f\u001b";
        objectArray[15] = Void.TYPE;
        RusherHackAPI.f[15] = "java/lang/Void";
        objectArray[16] = "?\u0000]\u001d;J\u00169A\u00079\u0016\f-Q\u0004r\u0007\u000b>WA/\u0001\u00108[\u0001;J7)F\u001b5\n\u0003w";
        objectArray[17] = "S (C'\bO:*\u001f=\u001c_9a\u000e9\u0014Y<;C4\rU|<\u0014&\tY?a$\u001d\bX\u001f.\u00034\u001aY ";
        objectArray[18] = "GA\u007f y)[[}|c=KX6mg5M]l j,A\u001djke8MA6GY9FW}|n.\u001bw";
        objectArray[19] = "\u000bi-]m%\u0017s/\u0001w1\u0007pd\u0010s9\u0001u>]~ \r59\nl$\u0001vd:M5\bz>\u001ap>)z$\u0012x5\u0016";
        objectArray[20] = "S\u0007\u0007U,AO\u001d\u0005\t6U_\u001eN\u00182]Y\u001b\u0014U?DU[\u0013\u0002-@Y\u0018N2\t]R\u0011\u000f\f\u0013UR\u0014\u0007\u001e,";
        objectArray[21] = "\u0014\u0012sG}\u001e\u0014\u0012d\u001bq\u0011\u000eYd\u0005q\u0004\t(4X ";
        objectArray[22] = "P2u{\u0017p[=d4kiT=bxUy";
        objectArray[23] = "OBa\u001d\u00129SXcA\b-C[(P\f%E^r\u001d\u0001<I\u001eA_\u000f.A\\u";
        objectArray[24] = "\u000e\u0013D\u001b\u0015\u001f\u0012\tFG\u000f\u000b\u0002\n\rV\u000b\u0003\u0004\u000fW\u001b\u0006\u001a\bOPL\u0014\u001e\u0004\f\r|!\u0003\u0004\rGg\u0002\r\b\u0012WG\u001e";
        objectArray[25] = "B>\u001a[\u0002\u0017^$\u0018\u0007\u0018\u0003N'S\u0016\u001c\u000bH\"\t[\u0011\u0012Db\u000e\f\u0003\u0016H!S3\u001f\fY?";
        objectArray[26] = "F,4\u0015\u000e\u0003Z66I\u0014\u0017J5}X\u0010\u001fL0'\u0015\u001d\u0006@p B\u000f\u0002L3}x\u0013\u001aF, ";
        objectArray[27] = "\u0003\u0011O'#3\u001f\u000bM{9'\u000f\b\u0006j>4\tMKf<+\r\rL'\u0018\u0005\u0003\u000eEh?\"!\u0002Fh6#\u001e";
        objectArray[28] = "&Ds\u0000Q\r:^q\\K\u0019*]:ML\n,\u0018rKB\f<Dq\u0000j>,W`[Q\u001d\u0004WzOD\u001d;";
        objectArray[29] = "*e l='6\u007f\"0'3&|i!#; y3l.\",94;<& zi\u000b\u0006<1r5#,&,x)1";
        objectArray[30] = "Tz\u0000eL\u001aH`\u00029V\u000eXcI(Q\u001d^&\u000b$]\u000eWmI\u0007_\u0001\\}\u0006,[";
        objectArray[31] = "\u0019[!^B\\\u0005A#\u0002XH\u0015Bh\u0013\\@\u0013G2^QY\u001f\u00075\tC]\u0013Dh9sF\u0018O/\u0017}H\u0018H!\u0015B";
        objectArray[32] = "\bHY\t\fL\u0014R[U\u0016X\u0004Q\u0010D\u0011K\u0002\u0014KS\u0017U\u0014\u0014nF\u0017K";
        objectArray[33] = "~1\u00151t[u>\u0004~\tNg$\u0006=";
        objectArray[34] = "hp}z%\u0016AIa`'J[]qcl[\\Nw&1]GH{f%\u0016`Yf|+VT\u0007";
        objectArray[35] = "3uN\u001b\u000488z_Te63q[\u000e";
        objectArray[36] = "{\u0003v)\u0018\u0014g\u0019tu\u0002\u0000w\u001a?d\u0006\bq\u001fe)\u000b\u0011}_sn\u0004\u0005:8Sn\u0004\u0005Y\u0010\u007ff\r\u0004f";
        objectArray[37] = "]z\u0007\u001ah%A`\u0005Fr1QcNWv9Wf\u0014\u001a{ [&\u0013Mi$WeNqt$[|\tQi";
        objectArray[38] = "\u001d\u0012\u0016}:9\u0001\b\u0014! -\u0011\u000b_0$%\u0017\u000e\u0005})<\u001bN\u00036&(\u0017\u0012_\u001a\u001a)\u001c\u0004\u0014!->@$";
        objectArray[39] = "gS\u0002,o\u0005{I\u0000pu\u0011kJKar\u0002m\u000f\tmz\u0017aO\u0002,T<gF\u0002go";
        objectArray[40] = "\u0015m\u0003\u001eu\u000b\tw\u0001Bo\u001f\u0019tJSk\u0017\u001fq\u0010\u001ef\u000e\u00131\u0017It\n\u001frJyU\u000b\tw\u0001BO\u001f\u0019t6U`\u0017\tk\u0016I";
        objectArray[41] = "2\u0011{{\f5.\u000by'\u0016!>\b26\u0012)8\rh{\u001f04Mo,\r48\u000e2\u001c,/)\u0002h<\u0011.\u0010\u0002r4\u0019%/";
        objectArray[42] = "\u001fZx\u0001'\u0003\u0003^j\u000fJWz\u001ai\u0005wA\u0001\u001bh\u000f8{A\\\u007fSp\u0000@]u\u001cJ";
        objectArray[43] = "3TK\b]/wDN1P(iC\t1^3~_\u0010[\u0004w7Gr";
        objectArray[44] = "8\u0012Z\u0010]O|\u0002_)QBx3\u0002ORjm\u001f\nFSU\u0004\u0001\u0003M\u0006M?\t\u001bTP/";
        objectArray[45] = "bAD\u0013%\u0018&QA*)\u0015\"l\u001aV'\u0016?A\u0014V'\u001f8o\u0014L/\u00173P}\u001b}\u00183\u0014\rQ$H#*";
        objectArray[46] = "\u0006n\u00149>JB~\u0011\u00002GFHSm;VpxV\u0000d\u001a@?M`%\u0012Ac-";
        objectArray[47] = "-\u0011\u0011\tRxi\u0001\u00140^um:U\\tqw\u0013G]K\u0018z\u0013LZ]\"wDEK1";
        objectArray[48] = "N!iU\rv\n1ll\u0001{\u000e\u0010=\u0003\u000fm\u000e0!l\u0014f\u0011%-\u000e\u000f,\u001e+P";
        objectArray[49] = " }n1\u0010k\"q'fw`\u00190ivI7p9.lI\t)~m2I` 9w2w";
        objectArray[50] = "\rK_\u0014]E\u000fG\u0016C:HYJ`NFFZWM@FFSPc@\\N[[\\)\u000b\u001cT[\u0018YAE\u0004K&";
        objectArray[51] = "(\b9\u001d\u0004?aW9\u000fbb\u0013]8\u001f_th\\9\u0015\u0010N(\u001b.IX5)\u001a$\u0006b";
        objectArray[52] = "{K\u0005$\u0016JyGLsq\u00d9BP\u0001}\u001bL|G\u0001\"\u0017(+Y\u0017$\u0001\u0017z_\u0003bq";
        objectArray[53] = "5\u001als|\u00127\u0016%$\u001b\u001fa\u001bM'g\u0010\f[i'q\u00150\u000eu)tp";
        objectArray[54] = "D4{w}w\u0000$~Nqz\u0004\u0005/(rz\u000228uR\u0017\u0013-}4wrE=z5\u001e";
        objectArray[55] = "\b[#ZPiLK&c\\dH~{\u000eWen]u\u0002HuNA\u001a\u0003\u000f0DMx\u0002\u000bg\u000e0";
        objectArray[56] = "\u0017)\u0018\u000f\u0004!S9\u001d6\n'W#]W\n:+;\u0011\u000e\u0019\"\u0016.PI\\A";
        objectArray[57] = "\u0003\u007f_>\u0017\rGoZ\u0007\u001f\u0017R}\u001aj0\nP{\u000b}tVB\u007f[=\u000fWCu\u0014\u0007\u000e\u0001_kVwHP\u0003mf";
        objectArray[58] = "m\u001d5a\"Wo\u0011|6E\u010dT\\'e|V4\u00187`";
        objectArray[59] = ";@|P!\u001d}CxR@\u0197\u0004D9I=\u0017t\u0007xT1sm\u0014.\u000b0L<\u0012:M@";
        objectArray[60] = "g|3\u0019,e#l6  h'\\mF!d4RcF&j6m\nD-:`tp\u001f=t\"\u0017";
        objectArray[61] = "\u001d$\n$\u0015c\u0001`\b:~j\u001d'\u001a8\u0012XN`GoN\u000f\u001e=\u0000 \u0018rIg\u001f&~f\u001f0G/A7\u0019$\u0001_";
        objectArray[62] = "T\u000e\u0001G_\u0018\u0010\u001e\u0004~]\u001e\u0014\bB\u0017W\u0004\t\u0002^\u0005<\u001b\u000e_@\u0004YF\u000e\u0005R~";
        objectArray[63] = "\u001c\u0002\u001c\u0011kq\u001e\u000eUF\fh%\u0019\u0018Hfw\u001b\u000e\u0018\u0017j\u0013";
        objectArray[64] = "B\u0010\u0007;\u0010W\u0006\u0000\u0002\u0002\u001cZ\u0002!Sf\u001aK\u001f\u001cXG\u001aQ\u0017\u0014Sxs[\u0011\u0006NpJJA\u001bF\u0002";
        objectArray[65] = "\rIGe\u000fZIYB\\\u0003WM}\u001f:\u0000]Ng\u0017:\u0005U\\X~1RJ\r^\u0006fU\u000b\b\"";
        objectArray[66] = "z\u001b\nT\u0016\u0019>\u000b\u000fm\u001e\u001e\"\u0017I\u0016u\u0018-MS\\I@ \u0016Jm";
        objectArray[67] = "\u000f\u0019Uu\u007fyK\tPLstO,\u00016gxT\u0014lwar\u000eH\u0017v`xAr";
        objectArray[68] = "\u001ak\r594\\h\t7X\u055b%oH,%>U,\t1)Z";
        objectArray[69] = "\u0013P6\u001eL\u0019W@3'@\u0014SdfVW\u001eN]sbF\u001fFTb]/GNCiG\u001e\u0013\u0011]i'";
        objectArray[70] = "^\u0016n\u0016wv\u001a\u0006k/{{\u001e67Rru:\u00070Dym\u0019\u001a-/)v\f\u001cfIi|\u0007CW";
        objectArray[71] = "NN8\u0016\b\nSN8C5\u0018FL\rWR\u000fFJ)\\5LV[h\u0017NMWQ'-\u000e\n@\roV\u000f\u000bJBU\u0016H\u001c\u0016\n.\u0017I\u0016Y0";
        objectArray[72] = "\u001f;Z\u0015\u000fj[+_,\u0003g_\n\u0004P\u0005vB7\u0005i\u0005lJ?\u000eVlq_!_I\nm]m\u0011,";
        objectArray[73] = "\f\u007fpe\u0001 Yc~`df]x~k\u001aq08ddY&K9en\u0016\u001c\f\u007fpe\u0001 Yc~`d";
        objectArray[74] = "=\u0001vt;vy\u0011sM7{}2&18\u0016=\u0016&'=*h\n(\"X";
        objectArray[75] = "\n\u0016\u0011,\u000f\u0006N\u0006\u0014\u0015\u0003\u000bJ6Op\t\u000fP\u0011m|\n\u000fY\u0010R\u0015\r\u001dQGX~\u000e\u0007Q\u0003(";
        objectArray[76] = "QK$K&c\u001b\u0012t[\u0018h\r\u0016(&)nQK:A(t\u001b\rD\u001dex]J?\u001cdr\u0012p\u007f[s.Z\u000b~Zya`\u0019+M%c_H-Yc\u0013";
        objectArray[77] = "\u001eGM:|\u0002ZWH\u0003p\u000f^h\u001dep\u001fKC\u0019\u0003{X]V\u0010hb\u0012OMt";
        objectArray[78] = "x\u0007__6\u001by\u0006U\u0010\f\r:\u0007]\u0006w`$\u001a\u000fY5\u0007\u007fK\u000f\u0001\f_?\u0005I\u0006|\u001c~\u0018Eb";
        objectArray[79] = "/M]DS\rk]X}_\u0000o|\t\u001b\\\u0000iK\u001eG|mjC\u0018EH\u0002aW\r\u001e0";
        objectArray[80] = ",p\u000eDU\u0018h`\u000b}Y\u0015l^P\u0011K\u001c}^^\u001b_\u0017}a7\u001fNB!wH\u001d\u000e\u001ek\u001b";
        objectArray[81] = "N\u0019tf\u0002H\n\tq_\u000eE\u000e) %\u001fE\b)16\u001dErLt#QFI\u001352\u0001(";
        objectArray[82] = "\u0007<4?C\rC,1\u0006O\u0000G\u000bmkE\u0000~>koO\u0000AW7aP\u0011\n8=xY\u0001;";
        Object[] objectArray2 = objectArray;
        objectArray[83] = "C\u001bnEhnNC9W\u0019iG~3PiwG\u0012/\u0014ki";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherHackAPI.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherHackAPI.e[n] = clazz = Class.forName(f[n]);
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
        Field field = RusherHackAPI.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherHackAPI.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherHackAPI.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherHackAPI.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherHackAPI.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherHackAPI.a(clazz3, string2, clazz2)) != null) {
                    RusherHackAPI.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherHackAPI.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherHackAPI.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherHackAPI.b(2485639552283408L, 0L);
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
        Method method = RusherHackAPI.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherHackAPI.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherHackAPI.a(l, l2);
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
                clazz3 = RusherHackAPI.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherHackAPI.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherHackAPI.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherHackAPI.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherHackAPI.b(2485639552283408L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherHackAPI.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherHackAPI.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherHackAPI.b(2485639552283408L, 0L);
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
            if (c == '\u00cb' || c == 'V' || c == 'G' || c == '\u00ea') {
                field = RusherHackAPI.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cb' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'V' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'G' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherHackAPI.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherHackAPI.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/RusherHackAPI" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherHackAPI.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherHackAPI.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

