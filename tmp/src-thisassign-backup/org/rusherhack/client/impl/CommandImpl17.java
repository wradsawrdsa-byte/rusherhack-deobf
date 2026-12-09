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
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.impl.Rusherhack$130;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CommandImpl17
extends Command {
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    private void field80() {
        long l = b ^ 0x16BD2690430L;
        CommandImpl17 c_E8E748 = this;
        Object object = this = RusherhackImpl49.field381.invoke5().K().iterator();
        try {
            while (true) {
                if (object.hasNext()) {
                    ((IFeature)this.next()).reset();
                    object = this;
                    continue;
                }
                break;
            }
        }
        catch (class_151 class_1512) {
            throw CommandImpl17.a(class_1512);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @CommandExecutor
    @CommandExecutor$Argument(value={"feature", "setting"})
    private String q(IFeature iFeature, Optional<String> optional) {
        boolean bl;
        long l;
        block15: {
            block16: {
                block18: {
                    Setting<?> setting;
                    Setting<?> setting2;
                    block19: {
                        block20: {
                            IFeature iFeature2;
                            String string;
                            block17: {
                                l = b ^ 0x6E889AEC7BA0L;
                                string = Rusherhack$130.field273();
                                CommandImpl17 c_E8E748 = iFeature3;
                                IFeature iFeature3 = iFeature;
                                iFeature = c_E8E748;
                                try {
                                    try {
                                        try {
                                            try {
                                                bl = optional.isPresent();
                                                if (string == null) break block15;
                                                if (!bl) break block16;
                                            }
                                            catch (class_151 class_1512) {
                                                throw CommandImpl17.a(class_1512);
                                            }
                                            iFeature2 = iFeature3;
                                            if (string == null) break block17;
                                        }
                                        catch (class_151 class_1513) {
                                            throw CommandImpl17.a(class_1513);
                                        }
                                        if (!(iFeature2 instanceof IFeatureConfigurable)) break block18;
                                    }
                                    catch (class_151 class_1514) {
                                        throw CommandImpl17.a(class_1514);
                                    }
                                    iFeature2 = iFeature3;
                                }
                                catch (class_151 class_1515) {
                                    throw CommandImpl17.a(class_1515);
                                }
                            }
                            setting = setting2 = ((IFeatureConfigurable)iFeature2).getSetting(optional.get());
                            try {
                                try {
                                    if (string == null) break block19;
                                    if (setting != null) break block20;
                                }
                                catch (class_151 class_1516) {
                                    throw CommandImpl17.a(class_1516);
                                }
                                long unused0 = 0x3E470373EC720302L ^ l;
                                Object[] objectArray = new Object[5 >> 2];
                                objectArray[2 & 5] = optional.get();
                                return CommandImpl17.b("z", "Could not find setting \"%s\"", (Object)objectArray, (long)-2709358453800493853L, (long)l);
                            }
                            catch (class_151 class_1517) {
                                throw CommandImpl17.a(class_1517);
                            }
                        }
                        setting = setting2;
                    }
                    setting.reset((2 ^ 3) != 0);
                    long unused1 = 0x79AD450D85B32853L ^ l;
                    Object[] objectArray = new Object[2];
                    objectArray[3 >> 2] = setting2.getName();
                    objectArray[3 & 5] = iFeature3.getName();
                    return CommandImpl17.b("z", "<enc:cd14c09>", (Object)objectArray, (long)-2709358453800493853L, (long)l);
                }
                long unused2 = 0x54B368BB08D3ED10L ^ l;
                Object[] objectArray = new Object[4 ^ 5];
                objectArray[3 ^ 3] = iFeature3.getName();
                return CommandImpl17.b("z", "%s is not configurable", (Object)objectArray, (long)-2709358453800493853L, (long)l);
            }
            bl = iFeature3.reset();
        }
        try {
            if (bl) {
                long unused3 = 0x1215973E748EE372L ^ l;
                Object[] objectArray = new Object[3 & 5];
                objectArray[2 & 5] = iFeature3.getName();
                return CommandImpl17.b("z", "Reset %s", (Object)objectArray, (long)-2709358453800493853L, (long)l);
            }
        }
        catch (class_151 class_1518) {
            throw CommandImpl17.a(class_1518);
        }
        long unused4 = 0x7F9FBCC9BDBBA4EBL ^ l;
        Object[] objectArray = new Object[2 ^ 3];
        objectArray[3 & 4] = iFeature3.getName();
        return CommandImpl17.b("z", WindowContentHandlerBase.$("Could not reset %s"), (Object)objectArray, (long)-2709358453800493853L, (long)l);
    }

    @CommandExecutor(subCommand={"all"})
    private String field503() {
        long l = b ^ 0x31EFE49416E2L;
        long unused0 = 0x389F3173BD258D02L ^ l;
        this.field277();
        CommandImpl17 c_E8E748 = this;
        c_E8E748.field80();
        c_E8E748.invoke20();
        return BlockReference.$("Reset all settings");
    }

    @CommandExecutor(subCommand={"modules"})
    private String field277() {
        long l = b ^ 0x231C809AC8E7L;
        CommandImpl17 c_E8E748 = this;
        Object object = this = RusherhackImpl49.field381.invoke26().field530().iterator();
        try {
            while (true) {
                if (object.hasNext()) {
                    ((IModule)this.next()).reset();
                    object = this;
                    continue;
                }
                break;
            }
        }
        catch (class_151 class_1512) {
            throw CommandImpl17.a(class_1512);
        }
        long unused0 = 0x2B0957858F6A37E1L ^ l;
        return "Reset all modules";
    }

    public CommandImpl17() {
        super("reset", "Reset a feature's settings to their defaults");
        long l = b ^ 0x4036CCAA676L;
        CommandImpl17 c_E8E748 = this;
        long unused0 = 0x41A09AE905A8A434L ^ l;
        long unused1 = 0x784C0E4B8405F3A1L ^ l;
        String[] stringArray = new String[4 ^ 5];
        long unused2 = 0x2286C75841D87411L ^ l;
        stringArray[2 & 5] = "default";
        c_E8E748.addAliases(stringArray);
    }

    private void invoke20() {
        long l = b ^ 0x59DF8A6BF51CL;
        CommandImpl17 c_E8E748 = this;
        Object object = this = RusherhackImpl49.field381.invoke15().getFeatures().iterator();
        try {
            while (true) {
                if (object.hasNext()) {
                    ((IFeature)this.next()).reset();
                    object = this;
                    continue;
                }
                break;
            }
        }
        catch (class_151 class_1512) {
            throw CommandImpl17.a(class_1512);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String b(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7244;
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/CommandImpl17", exception);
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
            CommandImpl17.d[n2] = CommandImpl17.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandImpl17.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl17" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 56;
            case 1 -> 32;
            case 2 -> 12;
            case 3 -> 23;
            case 4 -> 18;
            case 5 -> 24;
            case 6 -> 61;
            case 7 -> 41;
            case 8 -> 36;
            case 9 -> 26;
            case 10 -> 55;
            case 11 -> 11;
            case 12 -> 44;
            case 13 -> 10;
            case 14 -> 3;
            case 15 -> 9;
            case 16 -> 33;
            case 17 -> 20;
            case 18 -> 58;
            case 19 -> 47;
            case 20 -> 19;
            case 21 -> 57;
            case 22 -> 6;
            case 23 -> 37;
            case 24 -> 35;
            case 25 -> 31;
            case 26 -> 52;
            case 27 -> 29;
            case 28 -> 40;
            case 29 -> 51;
            case 30 -> 62;
            case 31 -> 38;
            case 32 -> 4;
            case 33 -> 28;
            case 34 -> 1;
            case 35 -> 34;
            case 36 -> 15;
            case 37 -> 27;
            case 38 -> 60;
            case 39 -> 39;
            case 40 -> 14;
            case 41 -> 50;
            case 42 -> 63;
            case 43 -> 5;
            case 44 -> 46;
            case 45 -> 54;
            case 46 -> 16;
            case 47 -> 0;
            case 48 -> 30;
            case 49 -> 45;
            case 50 -> 49;
            case 51 -> 13;
            case 52 -> 21;
            case 53 -> 53;
            case 54 -> 25;
            case 55 -> 7;
            case 56 -> 17;
            case 57 -> 8;
            case 58 -> 2;
            case 59 -> 42;
            case 60 -> 48;
            case 61 -> 59;
            case 62 -> 43;
            default -> 22;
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
        CommandImpl17.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "\u0005bIO\u0007\u0000\u0019xK\u0013\u001d\u0014\t{\u0000\u0002\u0019\u001c\u000f~ZO\u001c\u0018\u001a|\u0000\u0543";
        objectArray[1] = Void.TYPE;
        CommandImpl17.i[1] = "java/lang/Void";
        objectArray[2] = "\r\u001fvGT1\u0011\u0005t\u001bN%\u0001\u0006?\nJ-\u0007\u0003eGG4\u000bCw\fG0\u0017\u001ftGE+\u000f\u0000p\u0007Bj\u0003\u001fvGd(\r\u000ez;C\"\u0007\u001ft\u0007E!";
        objectArray[3] = "5o\u000f\u000eJD>`\u001eA7\\-g\u0017\b";
        objectArray[4] = "'(aRF\\'(v\u000eJS=cv\u0010JF:\u0012$I\u001a";
        objectArray[5] = "U\u00151\u0016\fKK\u001d+YkJZ\u0006&\u0003ML";
        objectArray[6] = "dez\u0002sYojkM\u0012Wdao\u0017";
        objectArray[7] = "\u0014\u0018q\u0002T}\b\u0002s^Ni\u0018\u00018OJa\u001e\u0004b\u0002Oe\u000b\u00068\u01dd";
        objectArray[8] = "yG\u007fu:frHn:]~vThvxo";
        objectArray[9] = " l *X7<v\"vB#,uigF+*p3*\u0475";
        objectArray[10] = Boolean.TYPE;
        CommandImpl17.i[10] = "java/lang/Boolean";
        objectArray[11] = "\u00194l:\u0000A\u0005.nf\u001aU\u0015-%w\u001dF\u0013hmq\u0013@\u00034n:;r\u0013'\u007fa\u0000Q";
        objectArray[12] = "{Q\fi\u0012agK\u000e5\buwHE$\u000ffq\r\b(\ryuM\u000fi!vgW\u0019&\u0003`WL\u0006*\u0001zp";
        objectArray[13] = "\u001b`\u0012|]\u001fn@\u0019sLP\u0013X\ntE\u0019{";
        objectArray[14] = "\f\u0005%fLK\u0012\r?)\u0001Q\b\u0007&u\u0010[\b\u0010}D\rN\u001f+=P\u0010W\u0012\u0001\u0012u\u0010_\u001f(:t\u0016";
        objectArray[15] = "\f5]&N\u0012\u0010/_zT\u0006\u0000,\u0014kP\u000e\u0006)N&U\n\u0013+\u0014\u052f";
        objectArray[16] = "dS1}5BxI3!/VhJx0+^nO\"}.Z{Mx\u02d2";
        objectArray[17] = "zB7\u001fs\u001cdJ-P\u0011\u0000cW";
        objectArray[18] = "J-o@\u0012jV7m\u001c\b~F4&\r\u000fm@qn\u000b\u0001kP-m@)Y@>|\u001b\u0012zf0f\b\txP-i\f\fz";
        objectArray[19] = "`T7\u0004Rz|N5XHnlM~ILfjH$\u0004A\u007ff\b%C\u000exfH4EW!XO>NOxLI>^Ea{n1DDcjT\u0012KSj";
        objectArray[20] = "2Nn(\u0010\u007f.Tlt\nk>W'e\rx8\u0012zc\u0016~4Rn(1o)H`h\u0005";
        objectArray[21] = "\bHc/4\u001d\u0014Ras.\t\u0004Q*b*\u0001\u0002Tp//\u0005\u0017V*\u00bb";
        objectArray[22] = "*GR\u0016[S6]PJAG&^\u001b[FT \u001b\\V]C7ST[LUk|{YDC!";
        objectArray[23] = "*'3\u0016#>4/)YB;4/*\u0019l'";
        objectArray[24] = "\u001b0yq\u0014@n\u0010r~\u0005\u000f\u000f\u001eyu\u0001U{";
        objectArray[25] = ">*\u0010\t\u0017\u001e*xD1Eyc(\u0018\rU\u0015!*HZ,Bg{HH@\u0000e+\u001f1";
        objectArray[26] = "0\\P$c0$Q\u0000`SJY\u001d\u0017;8m0\u0016R11\t";
        objectArray[27] = "#ko\u0006@\u001879;>\u016e\u007f8ng\u0002\u0001\u0011;+b>";
        objectArray[28] = "y+\tQ/\u001fi|\fZV\u022b\u0017(USh\u0017~.LM1u";
        objectArray[29] = "T\u0000\u0010r\u001e$\u000f\u000bK3/1m[\u00117\u0011\u007f\u0004]\b)H\u001dW\u0005\fpMtQ\u001c\u0012)/";
        objectArray[30] = "?\u0005Vq{!3TW`\u001859\u0019mgd&5\u0003Y\n\">-[Tc$'3\u00026g'6jUP5v$%e";
        objectArray[31] = "\u0014\u0016\u000eqT\nQ\u0007J-9\tB\u0016\n\u0017\u0005\u0015R\u001c\u000bvCWT\u0002v";
        objectArray[32] = "u\u000b+\u007f#`9H{%Q6$\u0005\b(8%4\u0003+>Qd0I!.8au\b%E";
        objectArray[33] = "VG\u0005\rf\u001b\bB\u000b\u000eV\u013bh\u0006\u0017\u0000lXQJTP6*";
        objectArray[34] = "\u001c(\u0003t_|\u0019mBp4t]<IzHr[Q\bcLsL4Mr\b/!";
        objectArray[35] = "\u007fEAXJPqSAJ6Ckr\u0006WMOvV|\u0005ZFo\u001bE\u0006DL,*";
        objectArray[36] = "ve@eM\u000e(`Nf}\u00ebHqP>\u0006\u000fqe]nB?";
        objectArray[37] = ">nwM\u0014\t<?(\u0019{\u0004)>0\u001f\u0007\u0002/Sq\u0006\u0003\u0003864\u0017G_U";
        objectArray[38] = "\u001cnd$\u0002@\u0012xd6~]\u001e}Yz\u0004O\t|8<FI\u0017\u0001";
        objectArray[39] = "\u001bFC\u0016{2^W\u0007J\u00167IM}\u001df+ \tW\u0014if\u0019\nI\u001e*W";
        objectArray[40] = "44(&Uznqi};;f5~<;~g*lq\u0002}y /@";
        objectArray[41] = "vw\u001d\u000eZ&!'\u0010S`t\u001a-EK^:s+\\U\u0007X sX\f\u00021&jFU`";
        objectArray[42] = "a5DdXHjpNm<@,$Zf@F*I\u001b\u007fDG=,^n\u0000\u001bP";
        objectArray[43] = "jahX~p80z\u0017Nlj%i\u001aN)k:{Ww*u08f3.kb~\b0kn^";
        objectArray[44] = "4&BzyK:&\u000fd\u0013\u001ch4z}r\u001c\u007f5H\u0019\"\u0011t*\nhi\rh43d+\u00198\"]gn\u001c\u0004";
        objectArray[45] = "Q\tZM9\\Q\u0006BAU\u0483;\u000f\u0001\u001fnYW\rP@:6";
        objectArray[46] = "n53I5\u0018<d!\u0006\u0005\u0011nv\u0019\u001e`\u0013\u00030;\u000e;\u001cj6\"\u0010b~";
        objectArray[47] = "\u001e\u0007\rI\"7O\u001e\u0002\u0001] \u001d\u001c&Y8\"pZ\u0004Ic-\u0019\\\u001dW:O";
        objectArray[48] = "\u000e\f\u00164\u0001u\u001a^B\f\u0107\u0012\u0015\t\u001e0@|\u0016L\u001b\f";
        objectArray[49] = ";t-.w\u0007/&y\u0016\u0218`g-0(.\ta4.qL";
        objectArray[50] = "\u0010\u0010O$\\#\u001cAN5?\"\u0016\u000bB#?g\u0017\u0014Pn\u0006d\t\u001e\u0013_";
        objectArray[51] = "-,\u000fB:7s)\u0001A\n\u0164\u0013;\u0002Dejy;\r\\i\u0006";
        objectArray[52] = "<|C\u0003\u0011\u0017:e]Zs\u0010ab_T\u000f~<|C\u0003\u0011\u0017:e]Zs\u001e9dVP\u0019\u0011gc@=I\u001a\u007f&XTO\u0003a\u007f:";
        Object[] objectArray2 = objectArray;
        objectArray[53] = "*\u0011\u0002\u0005L\\t\u0014\f\u0006|\u03a5\u0014R\u001f\u0005\u001c]%\f\u001a\u000b\u001f";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandImpl17.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandImpl17.h[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = CommandImpl17.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandImpl17.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = CommandImpl17.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandImpl17.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandImpl17.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandImpl17.g(clazz3, string2, clazz2)) != null) {
                    CommandImpl17.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandImpl17.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandImpl17.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandImpl17.n(484821337700037L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = CommandImpl17.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandImpl17.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = CommandImpl17.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = CommandImpl17.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandImpl17.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandImpl17.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandImpl17.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandImpl17.n(484821337700037L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandImpl17.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandImpl17.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandImpl17.n(484821337700037L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a4' || c == '\u00c6' || c == '\u00e6' || c == '\u00fe') {
                field = CommandImpl17.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandImpl17.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'P' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CommandImpl17.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl17" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandImpl17.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandImpl17.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
    static <T> T d(Object... args) { return null; }
}

