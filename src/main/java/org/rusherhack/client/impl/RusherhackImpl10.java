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
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_320;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.impl.JsonSerializableImpl;
import org.rusherhack.client.impl.Rusherhack$17;
import org.rusherhack.client.impl.ResizeableWindowImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RusherhackImpl52;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl10 {
    private final Rusherhack$17 method7;
    public static final boolean string81;
    private final ExecutorService field626;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    private class_320 string112(JsonSerializableImpl c_089153) {
        long l = a ^ 0x5ECBBA791767L;
        RusherhackImpl10 c_338860 = object;
        JsonSerializableImpl c_0891532 = c_089153;
        Object object = c_0891532.field181;
        try {
            if (c_0891532.field473.isEmpty()) {
                long unused0 = 0x4B5EC1CADCCB9DCEL ^ l;
                RusherhackImpl49.field591.info("Logged in with offline account: " + (String)object);
                Object object2 = object;
                return new class_320((String)object2, (UUID)((Object)RusherhackImpl10.b("\u00cd", (Object)((String)object2).getBytes(), (long)-1465239328808550739L, (long)l)), "", Optional.empty(), Optional.empty());
            }
        }
        catch (class_151 class_1512) {
            throw RusherhackImpl10.a(class_1512);
        }
        object = new RusherhackImpl52();
        ((RusherhackImpl52)object).field33(c_089153);
        ((RusherhackImpl52)object).invoke102();
        long unused1 = 0x1BFD882F912B635CL ^ l;
        RusherhackImpl49.field591.info("Logged in with Microsoft: " + ((RusherhackImpl52)object).field206().name());
        return new class_320(((RusherhackImpl52)object).field206().name(), ((RusherhackImpl52)object).field206().id(), ((RusherhackImpl52)object).string40(), Optional.empty(), Optional.empty());
    }

    public boolean field301(JsonSerializableImpl c_089153) {
        return false;
    }

    public List<JsonSerializableImpl> method51() {
        long l = a ^ 0x21A60C59752DL;
        return this.method7.field273();
    }

    public void string117(JsonSerializableImpl object) {
        long l = a ^ 0x42F007D4AFA0L;
        RusherhackImpl10 c_338860 = object2;
        Object object2 = object;
        object = c_338860;
        ((RusherhackImpl10)object).method7.field273().remove(object2);
        ResizeableWindowImpl.string30.decrypt7();
    }

    public void string76(JsonSerializableImpl object) {
        long l = a ^ 0x1F633C64EE66L;
        RusherhackImpl10 c_338860 = object2;
        Object object2 = object;
        object = c_338860;
        ((RusherhackImpl10)object).method7.field60((JsonSerializable)object2);
        ResizeableWindowImpl.string30.decrypt7();
    }

    public Future<Boolean> string16(JsonSerializableImpl object) {
        long l = a ^ 0x7938D388F2F3L;
        RusherhackImpl10 c_338860 = object2;
        Object object2 = object;
        object = c_338860;
        return ((RusherhackImpl10)object).field626.submit(() -> ((RusherhackImpl10)object).lambda$login$0((JsonSerializableImpl)object2));
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public RusherhackImpl10() {
        long l = a ^ 0x373E9F476B81L;
        RusherhackImpl10 c_338860 = this;
        this.method7 = new Rusherhack$17();
        c_338860.field626 = Executors.newSingleThreadExecutor();
        RusherhackImpl10 c_3388602 = this;
        RusherhackImpl49.field381.invoke69().registerConfig(c_3388602.method7, (ISerializable<?>)((Object)((Configuration)((Object)((ISerializable)c_3388602.method7)))));
    }

    private /* synthetic */ Boolean lambda$login$0(JsonSerializableImpl object) {
        long l = a ^ 0x6AC212A2B01BL;
        RusherhackImpl10 c_338860 = object2;
        Object object2 = object;
        object = c_338860;
        return ((RusherhackImpl10)object).field301((JsonSerializableImpl)object2);
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5588;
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
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl10", exception);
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
            RusherhackImpl10.c[n2] = RusherhackImpl10.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl10.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl10" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 50;
            case 1 -> 59;
            case 2 -> 52;
            case 3 -> 36;
            case 4 -> 1;
            case 5 -> 61;
            case 6 -> 18;
            case 7 -> 20;
            case 8 -> 42;
            case 9 -> 0;
            case 10 -> 29;
            case 11 -> 25;
            case 12 -> 35;
            case 13 -> 24;
            case 14 -> 55;
            case 15 -> 28;
            case 16 -> 54;
            case 17 -> 10;
            case 18 -> 21;
            case 19 -> 43;
            case 20 -> 30;
            case 21 -> 37;
            case 22 -> 38;
            case 23 -> 57;
            case 24 -> 39;
            case 25 -> 17;
            case 26 -> 40;
            case 27 -> 53;
            case 28 -> 22;
            case 29 -> 23;
            case 30 -> 44;
            case 31 -> 33;
            case 32 -> 5;
            case 33 -> 31;
            case 34 -> 26;
            case 35 -> 62;
            case 36 -> 2;
            case 37 -> 13;
            case 38 -> 34;
            case 39 -> 56;
            case 40 -> 60;
            case 41 -> 16;
            case 42 -> 3;
            case 43 -> 12;
            case 44 -> 49;
            case 45 -> 8;
            case 46 -> 19;
            case 47 -> 51;
            case 48 -> 27;
            case 49 -> 46;
            case 50 -> 48;
            case 51 -> 47;
            case 52 -> 6;
            case 53 -> 14;
            case 54 -> 15;
            case 55 -> 32;
            case 56 -> 7;
            case 57 -> 58;
            case 58 -> 63;
            case 59 -> 11;
            case 60 -> 4;
            case 61 -> 41;
            case 62 -> 9;
            default -> 45;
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
        RusherhackImpl10.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "\n?\u001d#~\u0000\u0016%\u001f\u007fd\u0014\u0006&Tn`\u001c\u0000#\u000e#e\u0018\u0015!T\u028d";
        objectArray[1] = "\fKphL\u0005\u0012Cj'.\u0019\u0015^";
        objectArray[2] = "|Y\u00125\u0016@`C\u0010i\fTp@[x\b\\vE\u00015\rXcG[\u01c3";
        objectArray[3] = "\u001ftu\t:7\u0003nwU #\u0013m<D$+\u0015hf\t!/\u0000j<\u04b2";
        objectArray[4] = "\u001e\u001f\u0015!XD\u0015\u0010\u0004n%Q\u0007\n\u0006-";
        objectArray[5] = "\u007f( V\"rt'1\u0019_jg 8P";
        objectArray[6] = "|\n\u0004\u0004\u000eh`\u0010\u0006X\u0014|p\u0013MI\u0010tv\u0016\u0017\u0004\u001dmzV\u0016^\u0015q`V\fH\u0016xp\f\u0010\u0004,qr\u0001\u0006X5sc\r\u0017";
        objectArray[7] = Boolean.TYPE;
        RusherhackImpl10.f[7] = "java/lang/Boolean";
        objectArray[8] = "y]\u000eg`EeG\f;zQuDG*}Bs\u0001\n&\u007f]wA\rgwHuJ\u0019={_x\\G\n}]{N\u0007-WHuJ\u0019={_x";
        objectArray[9] = "\u0007ke^`E\u0007kr\u0002lJ\u001d r\u001cl_\u001aQ\"A=";
        objectArray[10] = "Wuv$o&Wuaxc)M>afc<JO182";
        objectArray[11] = "w$\f\u0002\u000fDk>\u000e^\u0015P{=EO\u0011X}8\u001f\u0002\u0014\\h:E\u0450";
        objectArray[12] = "\u0018B_8'I\u0013MNw]M\u0000L^8kI\u0017";
        objectArray[13] = "w\u0016s6E\u0016k\fqj_\u0002{\u000f:{[\n}\n`6\u0468";
        objectArray[14] = "\u0001 &omU\u001d:$3wA\r9o\"sI\u000b<5ovM\u001e>o\u00ba";
        objectArray[15] = "\u0012w\n\u0007\ri\u000em\b[\u0017}\u001enCJ\u0010n\u0018+\u0001F\u0018{\u0014k\n\u00073s\u001ab\b[";
        objectArray[16] = "M!WtoDQ;U(uPA8\u001e9qXG=Dt|AK}Q9~TQ _(n\u001fA?Y?sE\f\u001a}3eXL\u001eY4xRP2V.";
        objectArray[17] = "+BOQ.k+BX\r\"d1\tX\u0013\"q6x\u000eJq2";
        objectArray[18] = Void.TYPE;
        RusherhackImpl10.f[18] = "java/lang/Void";
        objectArray[19] = "a\\\tD~)}F\u000b\u0018d=mE@\tc.k\u0000\u001d\u000fx(g@\tD_9zZ\u0007\u0004k";
        objectArray[20] = "$k#},z+~{Lp{6s";
        objectArray[21] = "+`<\u007f$\n7z>#>\u001e'yu2:\u0016!|/\u007f?\u00124~u:";
        objectArray[22] = ",Ph?K(%^kv\b&:Km}O%aRl\u007fC$=^ce\b\u0012<ZwPV.\u001cZwgO$*";
        objectArray[23] = "\u0004\u001fBfEr\u0001Prn\u0007~";
        objectArray[24] = "dP.](\u000bm^-\u0014k\u0005rK+\u001f,\u0006)F$\u0014!\u0016fL*\u001fk=`X'\u0001$\u0017nS\u0002\u00061\fbQ7\u001a&\u0005sV,\u001d\u0016\u0001uI*\u0010 ";
        objectArray[25] = "\r%T<\u000b\u0003\r%C`\u0007\f\u0017nC~\u0007\u0019\u0010\u001f\u0015&T";
        objectArray[26] = "$\u001e\u0015x\n\f:\u0016\u000f7`\u0018:\u001a";
        objectArray[27] = "c+w\u0018f&\u007f1uD|2o2>U{!iw|Ys4e7w\u0018]\u001fc>";
        objectArray[28] = "B>_\u0003{{7\u001eT\fj4V\u0010_\u0007nn\"";
        objectArray[29] = "X^r\\-.DDp\u00007:TG;\u001132RBa\\>+^\u0002v\u001d1=^K;105QEr\u0007-:CEz\u001c";
        objectArray[30] = "lO|B?\u0016pU~\u001e%\u0002`V5\u000f!\nfSoB$\u000esQ5\u0136";
        objectArray[31] = "%P{~\tD%Pl\"\u0005K?\u001bl<\u0005^8j8eS\u0019";
        objectArray[32] = "\u0017\u000eV=t\u0003\u0014\u0000\u000e:3\u0001\u0018Ap=.\u0005";
        objectArray[33] = "IX\f\u000f$\u0004IX\u001bS(\u000bS\u0013\u001bM(\u001eTbO\u0014\u007fT";
        objectArray[34] = "8]u\u0006yV8]bZuY\"\u0016bDuL%g6\u0010!\f";
        objectArray[35] = "90f-%kL\u0010m\"4$-\u001ef)0~Y";
        objectArray[36] = "\n\u0016\u001c>62\u0014\u001e\u0006qM\u0012)3";
        objectArray[37] = "5\nvB\u001d\u0014)\u0010t\u001e\u0007\u00009\u0013?\u000f\u0003\b?\u0016eB\u000e\u00113VV\u0000\u0000\u0003;\u0014b";
        objectArray[38] = "\u0004{\u0007~S/\u0018a\u0005\"I;\bbN3N(\u000e'\u00135S3\ne\t*Dt!z\u000f>r?\u0019`\u0001<H \nk\f5";
        objectArray[39] = "\tq6\u0007g(\u0002~'H\u0006&\tu#\u0012";
        objectArray[40] = "\u0000As.51\u001eIiax+\u0004Cp=i!\u0004T+\nc!\tUq i7";
        objectArray[41] = ",B;\u0013\u007f\u00162J!\\2\f(@8\u0000#\u0006(Wc7)\u0006%V9\u001d#0#Q;\u001b2\u0006";
        objectArray[42] = "\\\u000b\u00040j\b@\u0011\u0006lp\u001cP\u0012M}w\u000fVW\u0010{j\u0014R\u0015\nd}Sz*\u0006lq\u001c_\u0010\u0019\u007fz\u0011V";
        objectArray[43] = "#ZFb+5=R\\-f/'XEqw%'O\u001e@d,%ZRo`";
        objectArray[44] = "k\f\u0019]E(u\u0004\u0003\u0012\b2o\u000e\u001aN\u00198o\u0019Az\u001e)t\u001f\n";
        objectArray[45] = "/d_/f>&j\\f%09\u007fZmb3bLSln\u0001>dThg4";
        objectArray[46] = "\u00037";
        objectArray[47] = "}'\u00198I\u0018c/\u0003w(\u001dc/\u00007\u0006\u0001";
        objectArray[48] = "\u001c}";
        objectArray[49] = "R\u0013\u000fcB\u000bY\u001c\u001e,.\bW\u001e\u001cc\u0002";
        objectArray[50] = "s\t\u001c\f\u000f\u001ewKN\u0001a\u01c9\u001eMUV\bS$\u0010RY^n";
        objectArray[51] = "CGyS\u0001kCL?\u000fdoz\u0011k\u0012\u0019w\u001fNa\u000b\u0018\u0006JLy\u0010\u0015c\u0015F`\u0011d";
        objectArray[52] = "H\n\u0001jH\u0016K\b@\u0000\u00c3q\r\u001f@oW\u001aM\rGk6\u001a\u0005\u0001@kHA\u001dA\u0005\u0000";
        objectArray[53] = "W]\u0001^\u0006b\u0010\\Y\u00059~k\u0005E\u0004PoQXB\u000b\u0006RPF\r]\u0004h\rA\u0002\u000b9";
        objectArray[54] = "deTZplji\u0016B\u000e\u01d8[,\u001c\tg*aq\u001b\u00061";
        objectArray[55] = "mP{\u00066f)H4GD\u007fkZ.Z8\u0004jN/V;ez\u000f-\u0001DygB+K;;\u007f\b.;";
        objectArray[56] = "_fa#O9D:5a~;N:gB#\u001ck\u0011px\u001b\u0017V#gd~-[6us\u0015>\u001c94\u001f\u0006dLc;{\u001d8\u0018!\n";
        objectArray[57] = ",u\u0001\n<*}pF\u0011]1+4\"\u000e4;+2!\r6+/,?\u0003;#)%\u0000j6z73\n\u001a3t9!z\u0001,:\u007f#\u0004Z4z:H";
        objectArray[58] = "q\u001c(\nhee\u001e;\u0004\u0007ddY9\u001c\u0007y<L\"\u0002km>_,m";
        objectArray[59] = "OK\u000e\u0016\u000fmO\u0015\u000bLb\u01f5#\u0015\u0013\u001a\\\u007fO\u0012\u0016\u0011\u0018\u0011HY\u0003O\to\u0013AC\nb";
        objectArray[60] = "7\u0002\u0012VP43@@[>\u053dZ@CP\u0000*6GF[DD";
        objectArray[61] = "6r9<F\u000bgw~''\u001013\u001f'J\u0011\u00157#\u0007J\u0011\".)1'\u00050+?.B\u0011<\u007f&\\L\u001a,v)\"\u0017\u0002l3B";
        objectArray[62] = "y'I_60#-\r\u0001\rc&-\u0015\\Z4yqN0b7>#\u0017Oti9=";
        objectArray[63] = "4}Hd+\u0015ex\u000f\u007fJ\u00148>Tg'>$-Zx'(%-IM2\u0014\u0005-Iz+\u001e3@S94\u0017o8Hd&\u0007^ I=+\bb?\u000f}(u0,Wy8\u0010$ \u0003`J";
        objectArray[64] = " @\u0007VM)l\u0006[\\ 8xG\u000fwG%\u007fX\r<C:|]\u000eUD|,Kb\u0001@//W\u000e\u0006E$k9";
        objectArray[65] = "2)HY4\u0005nn\u0004\u000e\u000e\u0297V(\f\u0007g\u0003lu\u000b\b1>=b\u0004\u000ee@fzDK\u000e";
        objectArray[66] = ",1+|\u0018\u0019}4lgy\u0002+p\nq\u0001\u001e<p1z\u00162!j,q\t\u0005Fh.w\u0002G6knq\u0017y-} %\u0012\u0007ve``y";
        objectArray[67] = "\u0004dwMuCX#;\u001aO\u02c1`5:Sv\u0013\u001en\"\u00133x";
        objectArray[68] = "1?T\r\"\u00005}\u0006\u0000L\u00aa\\\u007f\u0017W/\u000e'q\u001b\u00157p71\u0015^'\u000el)U\u001bL";
        objectArray[69] = "5~\u0002\u0004M:5 \u0007^ \u039dY \u001f\b\u001e(5'\u001a\u0003ZF";
        objectArray[70] = "K\u0015<mRr]K;s4qCw,rT\rAO/c_qDT(?4";
        objectArray[71] = "_D\b\u0017hGN\u001f\u0006\u001dR[GD\u001cK\u0015K.\u001d\u0001JlKB\u001a\u0004A(%_D\b\u0017hGN\u001f\u0006\u001dR";
        objectArray[72] = "*,rRfWvk>\u0005\\\u01ecNrt\u00002Vu.3Le";
        objectArray[73] = "63=xw$>|od\r:=r3aa\bl2n63_63=xw$>|od\r";
        objectArray[74] = "\u0002L\u0002kUb_K\r=h9ByWz\u0014)9\tRnV6U\u000eWe\u0012X";
        objectArray[75] = "F>\u0007<\u0013\u0012F5A`v\u0170\u007fb\u0019p\u0004\u0018\u0013>\u0007r\n";
        objectArray[76] = "l5-CY\u001212\"\u0015dF07xC\u0018(l5-CY\u001212\"\u0015dO/ub\u0012[S27a*_Pg$ \u0010\u0002Whr\u001d";
        objectArray[77] = "e\u0016ly\u0003=6\u0014k$z*7So~\u0016\u0018f\u00130 EO\"\u0016d%K+9J0gz";
        objectArray[78] = "\f{\u0010OBQ\u0001uN\u0003\u007f\u03f6=.HBN\u0003R#F\u001c\u0002";
        objectArray[79] = "QfRj\\b\f;\u00053;j\u0005=[tV\u0010\u0012bW;[i\u000e4^x;-\b4\u0002dW*\r?F\n";
        objectArray[80] = "g)J\rO%8#S\f>/:8p\u001dE;>+Xp\u00058g-\bJX?h{5";
        objectArray[81] = "*2Ay<lp8\u0005'\u00074y)\u0019qk\u0006-hE&\u0007n-6\u0019ou=/1D\u0016";
        objectArray[82] = "(\u0018Y\n+u&\u0014\u001b\u0012U\u0419\u0017Q\u0011Y<3-\f\u0016Vj";
        objectArray[83] = "k0\u0014\u000b\u0016\u0005k;RWs\u042cRi\u0019\u0005\u0010\u0016)g\u0015G\bhmo\bU\n\u001a>m\u000f\bs";
        objectArray[84] = "P3O\u001f)vAsRKK-_$Otp4\t#\u0015N-3\u0006u(\u001f:<\u0000!VD\"|EJ";
        objectArray[85] = "_RH<Q#\u0002UGjlt\u001dW\u00111\u0017X\u000bL\u001f/\u0001R\rQ\u0015UWaTCEo\nf[\u0015xh\fuZD\u0014o\t~\u001e*";
        objectArray[86] = "A\u0002:K\u001eS[WdMb\u000fV\t1sY\u0011\u000f\u0005aI\u0004\u0016\u0000S\\";
        objectArray[87] = "K1oE;\u0007F?1\t\u0006\u02cczd*\u0011l\u0005\u0010(lMfh";
        objectArray[88] = "P}nbGL]s0.z\u050fap+4\u0011A[ak)E";
        objectArray[89] = "k+\fr\u0016e1!H,-=80TzA\u000flp\u0004\"-5ovP,@:5.L\u001d";
        objectArray[90] = "\u0006J\u00000\u000bC\u0006AFln\u02a1?\u0013\r>\rPD\u001d\u0001|\u0015.\u0002L\u00130\u0000B\u0005I\u0018tn";
        objectArray[91] = "X?i\u001a$j\\};\u0017J\u04985+)\u0000sqKp1@6\u001a";
        objectArray[92] = "\\uV `>\\~\u0010|\u0005\u052behI.8!\u0007,Qay";
        objectArray[93] = "+\u0014\u0016K\r\bv\u0013\u0019\u001d0]}\u0010lSL_klV^YM|\u0007E\u0019V\f\u0010";
        objectArray[94] = "6? $\u0002S,j~\"~\b$Q>%\u0015Uy5%yA\u0017H";
        objectArray[95] = "A5LR66O9\u000eJH\u04df~&M_3?\u001a$\u0016Rv";
        objectArray[96] = ")l=ovk+g<4Oj1&7,O<3l9kua4coV(\u007fs#hi4b1 P=>wr7.f&77\\";
        objectArray[97] = "[\u00014\u0019'BQ\u0011f\u0013LKM\u0017V\u0019*BD\u0005Q\u00186@I\u0004@\b!F]\u0014j\u0002LV@X0\n.\u0012X\u0017qx";
        objectArray[98] = "\"*y\bnZ\"v#XQGto\u001e\u00186Pti:\u0013Q\u0013a#/_kNf,ybjP)z{X7W&,FY)\u0018p.|\u0004.\u0017&\u0013";
        objectArray[99] = "H0@\u000e7B\u00195\u0007\u0015VYOqf\u0015;X\"2\u0002\r6[Pa\u0000\nk\"I|KW=\\\u0012d\u000b\u0012V";
        objectArray[100] = "dZY,\u0006EgX\u0018F\u0226\"a\u001fO&\u001fP<B\u0018\u007fx";
        objectArray[101] = "\u0007_Ua<GVZ\u0012z]\\\u0000\u001ev{:I\f\u0006CB0V5\u000bO{\u0018N\u000b\u000bAl''\u000b\u0018Ch0B\r\u001aPe]L\u001c\u0012\u0017j#\u0017\u0004RR\u0001";
        objectArray[102] = "\u001f!3\u001a_jL#4G&}Md0\u001dJO\u0019&oD&#X(9G\u001c~_'oz";
        objectArray[103] = "\u001e\u0000in\"P\u001aB;cL\u01c4s\u00016bt\\I\u001bc<r ";
        objectArray[104] = "U\u0001lUZ=[\r.M$\u041bjH$\u0006M{P\u0015#\t\u001b";
        objectArray[105] = "7,o\n\u0007Yo%}\u0010;\u0019\nty]R\b0)~R\u00045171\u0004\u0006\u000fl0>R;";
        objectArray[106] = "\t\u001c&t\"Y\u001a\u0014\"aC\u0004\u001ad\u007fl{\u000eJY%f?P";
        objectArray[107] = "mw=57\u000bn7; \t\u001edu6)e,55k\u007f8{o480s\u0000g{j,\t\u0015em+<l\u0001i92Nm\u0005brh>nEdgV";
        Object[] objectArray2 = objectArray;
        objectArray[108] = "In\u0007\"Y:\u0005([(4*\u0015x\u00033H=\u0002\\\u0005.Z1\u0017\u0017\u00011Y4\u0014~\u0006w\t\"xk\u0006*Oi\u0016-\u00199\rP\u0013f\u0012q_.H~R44";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl10.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl10.e[n] = clazz = Class.forName(f[n]);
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
        Field field = RusherhackImpl10.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl10.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl10.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl10.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl10.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl10.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl10.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl10.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl10.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl10.b(2748722083557983L, 0L);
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
        Method method = RusherhackImpl10.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl10.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl10.a(l, l2);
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
                clazz3 = RusherhackImpl10.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl10.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl10.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl10.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl10.b(2748722083557983L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl10.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl10.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl10.b(2748722083557983L, 0L);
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
            if (c == '\u00f4' || c == '\u00f6' || c == '\u00fd' || c == 'h') {
                field = RusherhackImpl10.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl10.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'I' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl10.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl10" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl10.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl10.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

