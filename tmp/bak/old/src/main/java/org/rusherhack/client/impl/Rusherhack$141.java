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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1799;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.Rusherhack$102;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$261;
import org.rusherhack.client.impl.ExtraChest;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$141
extends Rusherhack$102 {
    public final /* synthetic */ ExtraChest field52;
    private static final long a = RusherhackImpl47.a(-4320557885625325733L, -5166172262409268267L, MethodHandles.lookup().lookupClass()).a(228795670467502L);
    private static final long c;
    private static final Object[] f;
    private static final String[] g;

    @Override
    public void field539(class_1703 object) {
        Object object2;
        long l;
        block8: {
            block6: {
                l = a ^ 0x7BF228F02A91L;
                CallSite callSite = Rusherhack$141.b("p", (long)-694062776943797794L, (long)l);
                Rusherhack$141 c_D00430 = object2;
                object2 = object;
                object = c_D00430;
                try {
                    block7: {
                        try {
                            try {
                                if (callSite == false) break block6;
                                if (Rusherhack$141.b("p", (Object)object2, (long)-695387637649025430L, (long)l) != false) break block7;
                            }
                            catch (class_151 class_1512) {
                                throw Rusherhack$141.b("p", (Object)class_1512, (long)-694014112279185286L, (long)l);
                            }
                            if (Rusherhack$141.b("p", (long)-694461939537625464L, (long)l) == false) break block8;
                        }
                        catch (class_151 class_1513) {
                            throw Rusherhack$141.b("p", (Object)class_1513, (long)-694014112279185286L, (long)l);
                        }
                    }
                    Rusherhack$141.b("g", (Object)Rusherhack$141.b("t", (Object)object, (long)-696396403146643476L, (long)l), (Rusherhack$261)((Object)Rusherhack$141.b("R", (long)-693685180044285231L, (long)l)), (long)-694977914155465009L, (long)l);
                }
                catch (class_151 class_1514) {
                    throw Rusherhack$141.b("p", (Object)class_1514, (long)-694014112279185286L, (long)l);
                }
            }
            return;
        }
        boolean bl = 4 ^ 5;
        Rusherhack$141.b("p", (arg_0, arg_1) -> ((Rusherhack$141)object).lambda$tick$0((class_1703)object2, arg_0, arg_1), (boolean)bl, (2 & 5) != 0, (boolean)bl, (3 ^ 3) != 0, (long)-695641858719274759L, (long)l);
    }

    private /* synthetic */ Boolean lambda$tick$0(class_1703 object, Integer n, class_1799 class_17992) {
        int n2;
        block19: {
            long l;
            block20: {
                int n3;
                block17: {
                    block18: {
                        block15: {
                            block16: {
                                l = a ^ 0x7440E422AA3FL;
                                n3 = RusherhackImpl33.field535();
                                Rusherhack$141 c_D00430 = object2;
                                Object object2 = object;
                                object = c_D00430;
                                try {
                                    try {
                                        Object object3 = object;
                                        n2 = ((Rusherhack$102)object3).field427.ticksPassed((Integer)((Rusherhack$141)object3).field52.string159.getValue());
                                        if (n3 == 0) break block15;
                                        if (n2 == 0) {
                                        }
                                        break block16;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Rusherhack$141.a(class_1512);
                                    }
                                    return 5 >> 2;
                                }
                                catch (class_151 class_1513) {
                                    throw Rusherhack$141.a(class_1513);
                                }
                            }
                            n2 = Rusherhack$141.b("\u00fa", (Object)object, (Object)class_17992, (long)8571613674723950168L, (long)l);
                        }
                        try {
                            try {
                                if (n3 == 0) break block17;
                                if (n2 == 0) {
                                }
                                break block18;
                            }
                            catch (class_151 class_1514) {
                                throw Rusherhack$141.a(class_1514);
                            }
                            return 3 >> 2;
                        }
                        catch (class_151 class_1515) {
                            throw Rusherhack$141.a(class_1515);
                        }
                    }
                    n2 = Rusherhack$141.b("\u00fa", (Object)((class_1703)object2).method_7611(5 >> 3), (Object)class_17992, (long)8572105569779623642L, (long)l);
                }
                try {
                    try {
                        if (n3 == 0) break block19;
                        if (n2 == 0) {
                        }
                        break block20;
                    }
                    catch (class_151 class_1516) {
                        throw Rusherhack$141.a(class_1516);
                    }
                    return 3 >> 2;
                }
                catch (class_151 class_1517) {
                    throw Rusherhack$141.a(class_1517);
                }
            }
            Rusherhack$141.b("\u00fa", (Object)Globals.mc.field_1761, (int)((class_1703)object2).field_7763, (int)(n + ((class_1703)object2).field_7761.size() - (int)c), (int)(2 & 5), (Object)((Object)class_1713.field_7794), (Object)Rusherhack$141.b("t", (Object)Globals.mc, (long)8571650209919213362L, (long)l), (long)8570660757600496292L, (long)l);
            n2 = 5 >> 3;
            ((Rusherhack$102)object).field427.reset();
        }
        return n2 != 0;
    }

    public Rusherhack$141(ExtraChest eventListener) {
        super((ExtraChest)eventListener2, Rusherhack$261.FILL, ((ExtraChest)c_D00430).field218, ((ExtraChest)c_D00430).string52, ((ExtraChest)c_D00430).L, ((ExtraChest)c_D00430).string159);
        long l = a ^ 0x3AF71A08DE90L;
        Rusherhack$141 c_D00430 = eventListener2;
        EventListener eventListener2 = eventListener;
        eventListener = c_D00430;
        ((Rusherhack$141)eventListener).field52 = eventListener2;
        EventListener eventListener3 = eventListener2;
        EventListener eventListener4 = eventListener2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        f = new Object[60];
        g = new String[60];
        Rusherhack$141.b();
        long l = a ^ 0x2557EE3451FL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -2036050474686872998L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                c = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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
            case 0 -> 41;
            case 1 -> 13;
            case 2 -> 44;
            case 3 -> 45;
            case 4 -> 40;
            case 5 -> 11;
            case 6 -> 52;
            case 7 -> 24;
            case 8 -> 17;
            case 9 -> 47;
            case 10 -> 38;
            case 11 -> 10;
            case 12 -> 1;
            case 13 -> 54;
            case 14 -> 30;
            case 15 -> 48;
            case 16 -> 60;
            case 17 -> 57;
            case 18 -> 26;
            case 19 -> 4;
            case 20 -> 27;
            case 21 -> 56;
            case 22 -> 42;
            case 23 -> 6;
            case 24 -> 36;
            case 25 -> 23;
            case 26 -> 18;
            case 27 -> 32;
            case 28 -> 39;
            case 29 -> 9;
            case 30 -> 62;
            case 31 -> 20;
            case 32 -> 0;
            case 33 -> 31;
            case 34 -> 16;
            case 35 -> 28;
            case 36 -> 12;
            case 37 -> 51;
            case 38 -> 21;
            case 39 -> 25;
            case 40 -> 43;
            case 41 -> 19;
            case 42 -> 8;
            case 43 -> 58;
            case 44 -> 5;
            case 45 -> 14;
            case 46 -> 50;
            case 47 -> 33;
            case 48 -> 55;
            case 49 -> 61;
            case 50 -> 35;
            case 51 -> 37;
            case 52 -> 22;
            case 53 -> 29;
            case 54 -> 49;
            case 55 -> 15;
            case 56 -> 63;
            case 57 -> 2;
            case 58 -> 3;
            case 59 -> 34;
            case 60 -> 59;
            case 61 -> 46;
            case 62 -> 53;
            default -> 7;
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
        Rusherhack$141.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "g\n-\r2&{\u0010/Q(2k\u0013d@,:m\u0016>\r)>x\u0014d\u04a2";
        objectArray[1] = "FUf6bZZOdjxNJL/{\u007f]L\tr}d[@If6\\FZSR}d[@If";
        objectArray[2] = "(V\u001f\u0002\u0018p4L\u001d^\u0002d$OVO\u0005w\"\n\u000bI\u001eq.J\u001f\u0002$p*F\u001d^9`3P\u0011B\r";
        objectArray[3] = "cpj\u007f2\f\u007fjh#(\u0018oi#2,\u0010ily\u007f)\u0014|n#\u027d";
        objectArray[4] = "46O\n?T(,MV%@8/\u0006G\"S>j[A9U2*O\n\bO.){A9U2*O";
        objectArray[5] = "Z/j\u0014K3F5hHQ'V6#YU/P3y\u0014P+E1#\u01c7";
        objectArray[6] = "\u0005\f\u000f\u00184P\u0019\u0016\rD.D\t\u0015FU*L\u000f\u0010\u001c\u0018/H\u001a\u0012F\u00e7";
        objectArray[7] = "t\u0006Bsm\u0015h\u001c@/w\u0001x\u001f\u000b>p\u0012~ZP)v\fhZq4r\u0005i";
        objectArray[8] = "=U\u0018;LO=U\u000fg@@'\u001e\u000fy@U o]\"\u0018\u001f";
        objectArray[9] = Boolean.TYPE;
        Rusherhack$141.g[9] = "java/lang/Boolean";
        objectArray[10] = Integer.TYPE;
        Rusherhack$141.g[10] = "java/lang/Integer";
        objectArray[11] = "&8M\u00163q&8ZJ?~<sZT?k;\u0002\b\ro";
        objectArray[12] = "cu3\t!0\u007fo1U;$olzD?,ii \t:(|kz\u035b";
        objectArray[13] = "q\\J\u000f\u0019\u0004q\\]S\u0015\u000bk\u0017]M\u0015\u001elf\u000f\u0016D^";
        objectArray[14] = "\u00180Eo\u0012\u0018\u00180R3\u001e\u0017\u0002{R-\u001e\u0002\u0005\n\u0002pO";
        objectArray[15] = "t[l\u0001(.t[{]$!n\u0010{C$4ia/\u001bs";
        objectArray[16] = "]\u001ecT\u0017zA\u0004a\b\rnQ\u0007*\u0019\n}WBw\u001f\u0011{[\u0002cT6jF\u0018m\u0014\u0002";
        objectArray[17] = "Wqd\u0013GY\\~u\\&WWuq\u0006";
        objectArray[18] = "*\r`#}S!\u0002ql\u0011P/\u0000s#=";
        objectArray[19] = "xc\u0013DN\u0006xc\u0004\u0018B\tb(\u0004\u0006B\u001ceYUY\u0014^";
        objectArray[20] = "\u001cor)YF\u001coeuUI\u0006$ekU\\\u0001U04\u0002";
        objectArray[21] = ")1^R_a\">O\u001d8c75OV\u0003";
        objectArray[22] = "`v\u0003JCc`v\u0014\u0016Olz=\u0014\bOy}LFS\u001d?";
        objectArray[23] = "#\u0003\u0014>;z#\u0003\u0003b7u9H\u0003|7`>9Q'g ";
        objectArray[24] = "7gl\u0012f57g{Nj:-,{Pj/*])\n>k";
        objectArray[25] = Void.TYPE;
        Rusherhack$141.g[25] = "java/lang/Void";
        objectArray[26] = "e\")l4Zy8+0.Ni;`!*Fo>:l'_c~\t.)Mk<=";
        objectArray[27] = "k<\u000e\u0013\u001c\u0001w&\fO\u0006\u0015g%G^\u0002\u001da \u001d\u0013\u000f\u0004m`\u001cI\u0007\u0018w`*R\u0000\u0000e'\u0007X\u001c!p'\u0005N";
        objectArray[28] = "l\u0007BD[ep\u001d@\u0018Aq`\u001e\u000b\tEyf\u001bQDH`j[P\u001e@|p[l\u0004_um\u0001J\u0018PEw\u001cI\u0019";
        objectArray[29] = "bX$Q-\u001c|P>\u001ee\u001cfZ&Yl\u0007&{;vv\u0007kM;_m";
        objectArray[30] = "k\u0010\u0013ot^6I\u0013=\u0016\u00c8W\u001d\u0013%t\u000e*QT9";
        objectArray[31] = "\u000fe('\u00102U\").r\u04523fggIgT8:n\u001c";
        objectArray[32] = "\u0015`tk\b\u0013O'ubj\u0463)cuwP\u0003\u00113wj\u001a}\u0017.;+\u001a\u0013Sd=}j";
        objectArray[33] = "\u007f^7oZE$P5i%G/\u0002oyr\u0016qQ0\u0015\u001b[?\u0011pqX\u0019.\u0001";
        objectArray[34] = ".T\u0018dy\u007fb\u0013\u0004\u0006\u0339\u0002$]\tkw}{\u0007T|";
        objectArray[35] = "E\u00010Y~v\u0012B;D\u001ew\u0015\u00152PI KBj<w|\u0011\u001c&\rli\u0015\u0013";
        objectArray[36] = "\u000bDA_TT\u0000SHN.W\fWr\\JE\f+G\n\u0015[\u001eJ\u0016\rECa";
        objectArray[37] = ")\u0011$\u001a%vvKy\r\u0014GRd\u0000w.8sMu\bqb.Z";
        objectArray[38] = "u&A4wP\"eJ)\u0017Q%2C=@\u0006{a\u001eQ{M4<Diu_?$";
        objectArray[39] = "\u0010\u001aJfDn\f\u0016Pt6+\u001d\u0003_\f\b\"\r\u000fIhK`\u001c\u001f2";
        objectArray[40] = "\u001a0\u000b\"A\u0016\u0010#D3*\u001b\u0011=$!N\u0007\u001aAD:[\u0004\f%\u0007xJ\u0014w";
        objectArray[41] = "+\u0004\u0002J`6<\f\r\u001c\u0001b(\u001e]\u0017mPz\\\rH\u0001:5\u0007\u0007\u000e9j7\u001aMp?w{[M\u001e{=}\r=";
        objectArray[42] = "rFnT\u00008,\u001bg\u0001;%\"\u0003:\u0013;?$\u00198\u0005[.!\u00141o";
        objectArray[43] = "\u001f\u0001(\u000f6\u001b\u001bPd\u0004\u000e\u0018\u001a\tn%h\u0002\u0010\bj\u0003t\r}\rt\r7\u0007@\u0013l\u000ft|C\u001e(]~\u0012\u0007T.\u000b\u000eB\rP/\u0014`\u0006GVyd0\fCWf\ntFE\u0001\u0016Z~BD\u001ex\u001e4D\u0012nv\u000fo\u0013\u0017\u000eg\nb\u001a}";
        objectArray[44] = "\u0006~?Bvk\u001cz:D\u0012{\u001cO$Zns\u0006b.F\\g\u0003`C\r#&\u001d{/V-$\u001b\u0004}L,#\u0017j9\u0006*ug";
        objectArray[45] = "\u0011T\u001c.!Z]\u0013\u0000L\u021a'\\RR2\u007f^B\u0012\u000b";
        objectArray[46] = "G}:\u001c\u000f!\u000b:&~\u054f\\N*3FV\"\u001980\u001d";
        objectArray[47] = "ST)\u001b\u001eH\r\t N%S\u000f\u0001s[}F\u0015\u0011}L%\u0011\u001c\u001bn[AR^\n~ \u001b_PS`N_\u0015V\u0005\u0010";
        objectArray[48] = "; \u001b&\u001a\u001bfy\u001btx\u001d\u0007\"]s@Mw}HvEt8cM%A\u0004gvH x";
        objectArray[49] = "$\u001a& =\u0011.Psc@\u04b0\u0014V:#>\u0006p\u0015x2.}";
        objectArray[50] = "C`I\f7'K\u007fX\u0000T;AfL\b\u0013+(<A[m5Fx\u000b];EC`I\f7'K\u007fX\u0000T";
        objectArray[51] = "(%;W\b\bs+9Qw\nxycA [&*>-\u001b\u000fa~u\u0013\u0007\u0003{l";
        objectArray[52] = "\u000ewG\n3\u0000UyE\fL\tR:\u001b\u0017 ;\u0000xBILRM7\u0005\u000b(\u0011\u000f&\u0015p\"\n\u0000|\u001aA5\u0002\u000f*{";
        objectArray[53] = "\u000eX\u0017K\u0017,\u0000J\u001cStq\u000fV\u0007O\u0018CX\u001b_\u0016t*\u0010[\u0019S\u0010iRJ\t(Jf\u0013T\u001cL\t$\u0002Dg\u0016\u0006e\u001cQ\u0003UDt\f*\bC\fz\u0019\u0013\u0004Y\u0018dbE\u0019N\b*\u001fWW\u0019\u0006\u0014\u0002A\u0006G\u001et\u0013D\u000bNt";
        objectArray[54] = "QXx\u0011HG]Bl\u000f3\u0010_^d\u0013dA\u0001\u0002<\u007f\\\u0015F]{FP\u000fRC";
        objectArray[55] = " #!D\u0013\u0003\u007fy|S\";T\\A\u0013\u0013\u001cw#>LIA`";
        objectArray[56] = "_\u0010\u0007d1\u001f\u0013W\u001b\u0006Jb\u0012\u0016Ixo\u001b\fV\u0010";
        objectArray[57] = "776{a|n/fp\u000b\"=^6rm\"61a1f?";
        objectArray[58] = ".\u0013h:5!*B$1\r'7=0/` 0\u001b, @#4\u0000'Q36rE&?w|t\u0013V";
        Object[] objectArray2 = objectArray;
        objectArray[59] = "9\"\f[^\tue\u00109\u0196t2&FY\u0000Hj'GI";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$141.e(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$141.f[n] = clazz = Class.forName(g[n]);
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
        Field field = Rusherhack$141.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$141.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$141.e(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$141.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$141.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$141.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$141.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$141.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$141.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$141.f(1238747842756684L, 0L);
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
        Method method = Rusherhack$141.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$141.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$141.e(l, l2);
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
                clazz3 = Rusherhack$141.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$141.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$141.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$141.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$141.f(1238747842756684L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$141.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$141.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$141.f(1238747842756684L, 0L);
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
            if (c == 't' || c == 'g' || c == 'R' || c == '\u00a3') {
                field = Rusherhack$141.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'g' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'R' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$141.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fa' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'p' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$141.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$141" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$141.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

