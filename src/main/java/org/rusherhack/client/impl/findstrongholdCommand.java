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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1672;
import net.minecraft.class_243;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.oeaCommand;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class findstrongholdCommand
extends Command {
    private class_243 string124;
    private class_243 field62;
    private class_243 l;
    private class_243 method33;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    @Subscribe
    private void field343(EventEntity$Remove object) {
        block12: {
            class_243 class_2432;
            block13: {
                block14: {
                    class_1297 class_12972;
                    Object object2;
                    String string;
                    long l;
                    block11: {
                        class_1297 class_12973;
                        l = b ^ 0x8299F71A34EL;
                        string = oeaCommand.field301();
                        findstrongholdCommand c_FBB3FC = object2;
                        object2 = object;
                        object = c_FBB3FC;
                        class_12972 = class_12973 = ((EventEntity)object2).getEntity();
                        try {
                            try {
                                if (string == null) break block11;
                                if (!(class_12972 instanceof class_1672)) break block12;
                            }
                            catch (class_151 class_1512) {
                                throw findstrongholdCommand.a(class_1512);
                            }
                            class_12972 = class_12973;
                        }
                        catch (class_151 class_1513) {
                            throw findstrongholdCommand.a(class_1513);
                        }
                    }
                    object2 = (class_1672)class_12972;
                    try {
                        try {
                            class_2432 = ((findstrongholdCommand)object).l;
                            if (string == null) break block13;
                            if (class_2432 != null) break block14;
                        }
                        catch (class_151 class_1514) {
                            throw findstrongholdCommand.a(class_1514);
                        }
                        long unused0 = 0x705ED729C364F09FL ^ l;
                        Object object3 = object;
                        ((findstrongholdCommand)object3).l = new class_243(((class_1297)object2).method_23317(), ((class_1297)object2).method_23318(), ((class_1297)object2).method_23321());
                        ChatUtils.print(ContextAction.$("First eye of ender set, please go further away and throw another one."));
                        return;
                    }
                    catch (class_151 class_1515) {
                        throw findstrongholdCommand.a(class_1515);
                    }
                }
                class_2432 = ((findstrongholdCommand)object).method33;
            }
            try {
                if (class_2432 == null) {
                    Object object4 = object;
                    ((findstrongholdCommand)object4).method33 = new class_243(((class_1297)object2).method_23317(), ((class_1297)object2).method_23318(), ((class_1297)object2).method_23321());
                }
            }
            catch (class_151 class_1516) {
                throw findstrongholdCommand.a(class_1516);
            }
        }
    }

// [decompilation] body replaced: obfuscated control flow
    @Subscribe
    private void field33(EventUpdate var1_1) {

    }
    public findstrongholdCommand() {
        super("findstronghold", "Triangulate where the coords to a stronghold can be");
        long l = b ^ 0x3438A7358D34L;
        findstrongholdCommand c_FBB3FC = this;
        long unused0 = 0x3DCA0778FF9BC821L ^ l;
        long unused1 = 0x7328418941EE45C5L ^ l;
        String[] stringArray = new String[3];
        long unused2 = 0x287CE11C8A51F3DCL ^ l;
        stringArray[5 >> 3] = "triangulate";
        long unused3 = 0x297CEFC4E67DE1BCL ^ l;
        stringArray[3 >> 1] = "stronghold";
        long unused4 = 0x1BD2A2E70E41814CL ^ l;
        stringArray[2] = "endportal";
        c_FBB3FC.addAliases(stringArray);
    }

// [decompilation] body replaced: obfuscated control flow
    @CommandExecutor
    private String string58() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Subscribe
    private void string53(EventEntity$Add object) {
        block12: {
            class_243 class_2432;
            long l;
            block13: {
                block14: {
                    class_1297 class_12972;
                    Object object2;
                    String string;
                    block11: {
                        class_1297 class_12973;
                        l = b ^ 0x69C142A63BA6L;
                        string = oeaCommand.field301();
                        findstrongholdCommand c_FBB3FC = object2;
                        object2 = object;
                        object = c_FBB3FC;
                        class_12972 = class_12973 = ((EventEntity)object2).getEntity();
                        try {
                            try {
                                if (string == null) break block11;
                                if (!(class_12972 instanceof class_1672)) break block12;
                            }
                            catch (class_151 class_1512) {
                                throw findstrongholdCommand.a(class_1512);
                            }
                            class_12972 = class_12973;
                        }
                        catch (class_151 class_1513) {
                            throw findstrongholdCommand.a(class_1513);
                        }
                    }
                    object2 = (class_1672)class_12972;
                    try {
                        try {
                            class_2432 = ((findstrongholdCommand)object).string124;
                            if (string == null) break block13;
                            if (class_2432 != null) break block14;
                        }
                        catch (class_151 class_1514) {
                            throw findstrongholdCommand.a(class_1514);
                        }
                        Object object3 = object;
                        ((findstrongholdCommand)object3).string124 = new class_243(((class_1297)object2).method_23317(), ((class_1297)object2).method_23318(), ((class_1297)object2).method_23321());
                        return;
                    }
                    catch (class_151 class_1515) {
                        throw findstrongholdCommand.a(class_1515);
                    }
                }
                class_2432 = ((findstrongholdCommand)object).field62;
            }
            try {
                if (class_2432 == null) {
                    long unused0 = 0x54FD2DC5E227804EL ^ l;
                    Object object4 = object;
                    ((findstrongholdCommand)object4).field62 = new class_243(((class_1297)object2).method_23317(), ((class_1297)object2).method_23318(), ((class_1297)object2).method_23321());
                    ChatUtils.print(PlayerMessage.$("8-\\r \\u001B$H6\\t(\\u001CoFo"));
                }
            }
            catch (class_151 class_1516) {
                throw findstrongholdCommand.a(class_1516);
            }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x561A;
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
                throw new RuntimeException("org/rusherhack/client/impl/findstrongholdCommand", exception);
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
            findstrongholdCommand.d[n2] = findstrongholdCommand.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = findstrongholdCommand.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/findstrongholdCommand" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 12;
            case 1 -> 43;
            case 2 -> 1;
            case 3 -> 41;
            case 4 -> 53;
            case 5 -> 34;
            case 6 -> 36;
            case 7 -> 2;
            case 8 -> 59;
            case 9 -> 6;
            case 10 -> 5;
            case 11 -> 31;
            case 12 -> 47;
            case 13 -> 49;
            case 14 -> 11;
            case 15 -> 63;
            case 16 -> 44;
            case 17 -> 18;
            case 18 -> 17;
            case 19 -> 8;
            case 20 -> 38;
            case 21 -> 27;
            case 22 -> 7;
            case 23 -> 30;
            case 24 -> 15;
            case 25 -> 16;
            case 26 -> 61;
            case 27 -> 54;
            case 28 -> 29;
            case 29 -> 23;
            case 30 -> 33;
            case 31 -> 40;
            case 32 -> 45;
            case 33 -> 57;
            case 34 -> 3;
            case 35 -> 24;
            case 36 -> 10;
            case 37 -> 50;
            case 38 -> 35;
            case 39 -> 55;
            case 40 -> 26;
            case 41 -> 0;
            case 42 -> 28;
            case 43 -> 9;
            case 44 -> 46;
            case 45 -> 37;
            case 46 -> 19;
            case 47 -> 56;
            case 48 -> 42;
            case 49 -> 4;
            case 50 -> 13;
            case 51 -> 62;
            case 52 -> 60;
            case 53 -> 58;
            case 54 -> 21;
            case 55 -> 22;
            case 56 -> 14;
            case 57 -> 48;
            case 58 -> 39;
            case 59 -> 25;
            case 60 -> 51;
            case 61 -> 20;
            case 62 -> 52;
            default -> 32;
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
        findstrongholdCommand.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "7u>RN\u0001+o<\u000eT\u0015;lw\u001fP\u001d=i-R]\u00041)<\nY\u001a,tw\u000bS\u00064cw9J\u00116s\u001c\u0012H\u001d,~";
        objectArray[1] = "&%2\u0011\u0014U&%%M\u0018Z<n%S\u0018O;\u001fw\r@\u000b";
        objectArray[2] = "\u001e\u001f\u007f\u0011n=\u0002\u0005}Mt)\u0012\u00066\\p!\u0014\u0003l\u0011u%\u0001\u00016\u026d";
        objectArray[3] = "i!s+j~i!dwfqsjdifdt\u001b514";
        objectArray[4] = "WZCiNrK@A5Tf[C\n$Pn]FPi]wQ\u0006Q3UkK\u0006K%Vb[\\WilkYQA5qbK[E Y";
        objectArray[5] = "@,\fb,+K#\u001d-Q3X$\u0014d";
        objectArray[6] = "N\u0012\u00146\u000f[N\u0012\u0003j\u0003TTY\u0003t\u0003AS(Q.U\u0000";
        objectArray[7] = Double.TYPE;
        findstrongholdCommand.i[7] = "java/lang/Double";
        objectArray[8] = "k6%-Ehk62qIgq}2oIrv\f`6\u0019";
        objectArray[9] = "\u001bw\u0015b\u0000\u001e\u0007m\u0017>\u001a\n\u0017n\\/\u001e\u0002\u0011k\u0006b\u0013\u001b\u001d+\u00078\u001b\u0007\u0007+1$\u0013\u001f!q\u001b \u0001";
        objectArray[10] = Void.TYPE;
        findstrongholdCommand.i[10] = "java/lang/Void";
        objectArray[11] = "3O\u001ekmU/U\u001c7wA?VW&sI9S\rkvM,QW\u017d";
        objectArray[12] = "A\u001e \u000b\u0012\u0016]\u0004\"W\b\u0002M\u0007iF\u000f\u0011KB$J\r\u000eO\u0002#\u000b!\u0001]\u00185D\u0003\u0017m\u0003*H\u0001\rJ";
        objectArray[13] = "\u0015V)dT\u0001`v\"kEN\u001dn1lL\u0007u";
        objectArray[14] = "\u0019N3\\T\"\u0005T1\u0000N6\u0015Wz\u0011J>\u0013R \\G'\u001f\u0012!\u001b\b \u001fR0\u001dQy\u0015S:\u0006C/\u0002\u0012\u0017\u001dH#\u0013D 3E#\u001fS:";
        objectArray[15] = "(\n\u0004\u00057\u0006#\u0005\u0015JP\u00046\u000e\u0015\u0001k";
        objectArray[16] = Integer.TYPE;
        findstrongholdCommand.i[16] = "java/lang/Integer";
        objectArray[17] = "c4Uc<=h;D,V>|7Og";
        objectArray[18] = Boolean.TYPE;
        findstrongholdCommand.i[18] = "java/lang/Boolean";
        objectArray[19] = "$\u0007iT\u0011b8\u001dk\b\u000bv(\u001e \u0019\fe.[k\f\u0006y?[K\f\u0006y?7{\t";
        objectArray[20] = "\\`I\"VkWoXm7e\\d\\7";
        objectArray[21] = "p[\u001c\u0018\tS\u0005{\u0017\u0017\u0018\u001cdu\u001c\u001c\u001cF\u0010";
        objectArray[22] = "\u0012\u001eE+\u0014p\u000e\u0004Gw\u000ed\u001e\u0007\ff\nl\u0018\u0002V+\u0439";
        objectArray[23] = "^<\u007f#h3B&}\u007fr'R%6nu4T`mys*B`Uln.d:qai";
        objectArray[24] = "j&";
        objectArray[25] = "d\"";
        objectArray[26] = "}\u0012";
        objectArray[27] = "\u0019XaqO>\u0019Xv-C1\u0003\u0013v3C$\u0004b&n\u0012";
        objectArray[28] = "|Lj>\u0005A|L}b\tNf\u0007}|\t[av)$^";
        objectArray[29] = "Mvw\r\u001dqMv`Q\u0011~W=`O\u0011kPL5\u0010H";
        objectArray[30] = "-'\bD')1=\n\u0018==!>A\t95';\u001bD4,+{(\u0006:>#9\u001c";
        objectArray[31] = "]\rX\n~bQHMf*6O~R\u001a$'B3K\u0004|<IYZ\u001a8[";
        objectArray[32] = "e^7\u001b\u0004\u0005uQ'I>\u0001eK#\u0019y\u0011\fE>\u000eDC7Q<\u0018D\u007fe^7\u001b\u0004\u0005uQ'I>";
        objectArray[33] = "1`\u0002Wq1#d\u001b@\u0011v p\u0012Ekl7wiC h#\"\f\u0017ip`\u001aV@q|lw\u0012\u0014wf]";
        objectArray[34] = "E\u001a)N!H\u0016\u0011,D\u001a\u0017FF3RM@\u0018\u0011k>x\u000bFKkGu\u001dX\u001a";
        objectArray[35] = "\u0003:4:\u0012u\u0019c:2b(\u0013@!\u0017bt\u0003t9oR)\u000fi+Q\t)\n=/=\u0013xRkH";
        objectArray[36] = "\u001e\u00125\u0012D(V\b>\u0003ty$T%S\u001e<]^;QMU\u001f\u001dn\u0000\u001d,\u0015\u0003lSt";
        objectArray[37] = "r-%\u0015E\u0014%9iS8\u001cKo%\u001f_\u000f/8o\u0013Yuv fIB\u0011!jjO8";
        objectArray[38] = "*jEJw\u000bya@@LT)6_V\u001b\u0003vk\u0004:/\u0005t1GZ(\u00064?";
        objectArray[39] = "\fMn>\u0003q\u0016\u0014`6s,\u001c0t;\u0012+\u0006\r\u007fUN&\u0015\u0000,e\u0013*\b\u0012\u0012>\u0013/\\\u0016~$Bw\nq";
        objectArray[40] = "+se;3B9w|,S\u0003!rs((\u0015=hd/S\u0013vlpz6G?t3Bl\u0010'x?/(D!b\u000e";
        objectArray[41] = "\u00167r}\u0002\u0004Bpmdz\u02ef&0q!\u0010\t_:o#C`";
        objectArray[42] = ">YpYt\u001f5\u0010|DD\u0014e\u0005jN\u0013C?U6\"y\u0011v\u00190\u0012$\u001dk\u000b";
        objectArray[43] = "`\u000edH8?e\u001bnP\u0000\u051b\u000e\u0005xGy=2\u0017|^n";
        objectArray[44] = "\u007fW\u001f/\u0004qm\tE5y&yS\u00114\u001d$lZ;/\u0005 jL\u0017\"\u0005,wQz(F!,\tK$\u0018s(7\u001bv\u0015q.\u0006\u0017(Gu\u0010VE%Es!Z\u001bwAM";
        objectArray[45] = "a_\u001e\u000e[[6KRH&^X\u001a]K]\n=\u0011\u0014G@";
        objectArray[46] = "I{\"\\NaB2.A~j\u0012'8K)=Hwf'Co\u0001;b\u0017\u001ec\u001c)";
        objectArray[47] = "7\u0005ra#S`\u0011>'^\u04a0\u000e@1$%\u0002kKx(8";
        objectArray[48] = "k=W3*3fpQu\u0016c7-s+wc ,AO';0.^+k7k+:pxj*pW4,l0A";
        objectArray[49] = "N\u00009dL\u0011[\u000f\u007f6%E'WueO\u0000^]kg\u001ci\u001c\u001e>6L\u0010\u0016\u0000<e%";
        objectArray[50] = "2(\u0010G7wd \u001b\u0012N(c,\u001aE\"\u001a4kA\u001bqM3;\bSp}n7\u0015AN";
        objectArray[51] = "-\u001f6y\u0010R{\u0017=,i\r|\u001b<{\u0005?+\\g&Ph,\f.mWXq\u00003\u007fi";
        objectArray[52] = "X8[0\u001fh\u000f,\u0017vb\u027da}\u0018u\u00199\u0004vQy\u0004";
        objectArray[53] = "9|UG\u001dPnh\u0019\u0001`\u0139\u00009\u0016\u0002\u001b\u0001e2_\u000e\u0006";
        objectArray[54] = "CYy,\u000bn\u0018]y8m(\u0007A\"(mk\u000f\u0019.=\u0014a\u0011\u001b}TR>\u001dQu9\u0016j\u001bKD";
        objectArray[55] = "t\u001e\u0006oVf~\u0000\u0004<?q(\u0016ZlC\u001ft\u001e\u0006oVf~\u0000\u0004<?r0\u001eO|\u000f!$\u001e[\u0005\u0004mv\u0006V|\u000estU?";
        objectArray[56] = "vd'H\u001ar{ .\u0004ql~\u001a)I\u000fy.+zB\ns";
        Object[] objectArray2 = objectArray;
        objectArray[57] = "j'\u0014\u0015Q5</\u001f@(j;#\u001e\u0017DXldEI\u0018\u000fk4\f\u0001\u0016?68\u0011\u0013(";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = findstrongholdCommand.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                findstrongholdCommand.h[n] = clazz = Class.forName(i[n]);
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
        Field field = findstrongholdCommand.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = findstrongholdCommand.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = findstrongholdCommand.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = findstrongholdCommand.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = findstrongholdCommand.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = findstrongholdCommand.g(clazz3, string2, clazz2)) != null) {
                    findstrongholdCommand.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = findstrongholdCommand.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        findstrongholdCommand.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = findstrongholdCommand.n(1449020911419149L, 0L);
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
        Method method = findstrongholdCommand.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = findstrongholdCommand.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = findstrongholdCommand.m(l, l2);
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
                clazz3 = findstrongholdCommand.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = findstrongholdCommand.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = findstrongholdCommand.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        findstrongholdCommand.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = findstrongholdCommand.n(1449020911419149L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = findstrongholdCommand.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        findstrongholdCommand.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = findstrongholdCommand.n(1449020911419149L, 0L);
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
            if (c == '\u00e3' || c == '\u00fe' || c == '\u00e5' || c == '\u00da') {
                field = findstrongholdCommand.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = findstrongholdCommand.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = findstrongholdCommand.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/findstrongholdCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(findstrongholdCommand.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(findstrongholdCommand.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

