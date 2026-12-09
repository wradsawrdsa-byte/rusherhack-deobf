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
import net.minecraft.class_7439;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.ListHudElementImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$248;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class TextHudElementImpl6
extends TextHudElement {
    private final EnumSetting<Rusherhack$248> field274;
    private static final Timer method52;
    private static final long e;
    private static final String[] f;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] u;

    /*
     * Exception decompiling
     */
    private String field75(long var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public TextHudElementImpl6() {
        super("OnlineTime", (3 ^ 3) != 0);
        long l = e ^ 0x4B49CEC3D44BL;
        TextHudElementImpl6 c_600418 = this;
        long unused0 = 0x33FF2932B1393647L ^ l;
        long unused1 = 0x2906772D09A2EDA0L ^ l;
        TextHudElementImpl6 c_6004182 = this;
        long unused2 = 0x29CD40C4BCC08202L ^ l;
        c_6004182.field274 = new EnumSetting<Rusherhack$248>(EnchantReference.$("w-C/P6"), Rusherhack$248.LONG);
        c_600418.setDescription(ElementBase.$("The time the player has been logged into the server in this session. Useful for determining how much time you have left online before 2b2t kicks you"));
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[2 & 5] = this.field274;
        TextHudElementImpl6.e("\u00ff", (Object)c_600418, (Object)settingArray, (long)6729319317061540220L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Subscribe
    private void field325(EventPacket$Receive object) {
        Object object2;
        Object object3;
        long l;
        block6: {
            l = e ^ 0x2140CF75978AL;
            String[] stringArray = ListHudElementImpl.field419();
            TextHudElementImpl6 c_600418 = object3;
            object3 = object;
            object = c_600418;
            object2 = object3 = ((EventPacket)object3).getPacket();
            try {
                try {
                    if (stringArray != null) break block6;
                    if (!(object2 instanceof class_7439)) return;
                }
                catch (MatchException matchException) {
                    throw TextHudElementImpl6.a(matchException);
                }
                object2 = object3;
            }
            catch (MatchException matchException) {
                throw TextHudElementImpl6.a(matchException);
            }
        }
        object3 = ((class_7439)object2).comp_763().getString();
        try {
            long unused0 = 0x6870E94B49B6C2CAL ^ l;
            if (!((String)object3).equalsIgnoreCase("Connected to the server.")) return;
            method52.reset();
            return;
        }
        catch (MatchException matchException) {
            throw TextHudElementImpl6.a(matchException);
        }
    }

    @Subscribe(stage=Stage.PRE)
    private void field140(EventLoadWorld object) {
        long l = e ^ 0x6B5FBE72A8F4L;
        TextHudElementImpl6 c_600418 = object2;
        Object object2 = object;
        object = c_600418;
        try {
            if (Globals.mc.field_1724 == null) {
                method52.reset();
            }
        }
        catch (MatchException matchException) {
            throw TextHudElementImpl6.a(matchException);
        }
    }

    @Override
    public String getText() {
        String string;
        long l;
        block3: {
            block2: {
                l = e ^ 0x3C40FEB13F54L;
                try {
                    if (Globals.mc.field_1724 == null) break block2;
                    string = this.field75(method52.getTime());
                    break block3;
                }
                catch (MatchException matchException) {
                    throw TextHudElementImpl6.a(matchException);
                }
            }
            long unused0 = 0x42EC278E25B9B8A3L ^ l;
            string = EnchantReference.$("UNKNOWN");
        }
        long unused1 = 0x64C9583CFB4EE7ACL ^ l;
        return "Online for " + string;
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    private static String e(byte[] byArray) {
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x63FE;
        if (o[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])p.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl6", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = f[n2].getBytes("ISO-8859-1");
            TextHudElementImpl6.o[n2] = TextHudElementImpl6.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElementImpl6.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (u[n3] != null) {
            return n3;
        }
        Object object = q[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 21;
            case 1 -> 12;
            case 2 -> 14;
            case 3 -> 40;
            case 4 -> 39;
            case 5 -> 43;
            case 6 -> 0;
            case 7 -> 5;
            case 8 -> 8;
            case 9 -> 10;
            case 10 -> 49;
            case 11 -> 15;
            case 12 -> 60;
            case 13 -> 19;
            case 14 -> 7;
            case 15 -> 32;
            case 16 -> 54;
            case 17 -> 31;
            case 18 -> 50;
            case 19 -> 47;
            case 20 -> 48;
            case 21 -> 41;
            case 22 -> 27;
            case 23 -> 3;
            case 24 -> 37;
            case 25 -> 28;
            case 26 -> 25;
            case 27 -> 30;
            case 28 -> 63;
            case 29 -> 24;
            case 30 -> 36;
            case 31 -> 61;
            case 32 -> 22;
            case 33 -> 1;
            case 34 -> 33;
            case 35 -> 46;
            case 36 -> 42;
            case 37 -> 62;
            case 38 -> 35;
            case 39 -> 18;
            case 40 -> 57;
            case 41 -> 45;
            case 42 -> 44;
            case 43 -> 29;
            case 44 -> 13;
            case 45 -> 53;
            case 46 -> 17;
            case 47 -> 52;
            case 48 -> 51;
            case 49 -> 59;
            case 50 -> 2;
            case 51 -> 23;
            case 52 -> 58;
            case 53 -> 4;
            case 54 -> 34;
            case 55 -> 6;
            case 56 -> 38;
            case 57 -> 20;
            case 58 -> 11;
            case 59 -> 55;
            case 60 -> 9;
            case 61 -> 26;
            case 62 -> 56;
            default -> 16;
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
        TextHudElementImpl6.u[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = q;
        q[0] = "\u00147}UGL\u00147j\tKC\u000e|j\u0017KV\t\r:J\u001a";
        objectArray[1] = ".(\u0012i !.(\u00055,.4c\u0005+,;3\u0012Qs{";
        objectArray[2] = "KZD-\u0003BW@Fq\u0019VGC\r`\u001d^AFW-\u0018ZTD\r\u0117";
        objectArray[3] = "-8V`\u0013*1\"T<\t>!!\u001f-\u000e-'dD:\b31de'\f:0";
        objectArray[4] = "i\u0010l!oOb\u001f}n\fBw\u0012r\u00059@f\u0001n).M";
        objectArray[5] = "\u000bq=Z\u0019`\u0017k?\u0006\u0003t\u0007ht\u0017\u0007|\u0001m.Z\ne\r-\u001d\u0018\u0004w\u0005o)";
        objectArray[6] = Void.TYPE;
        TextHudElementImpl6.u[6] = "java/lang/Void";
        objectArray[7] = "^\b\u0016\u0000U;@\u0000\fO\u0018!Z\n\u0015\u0013\t+Z\u001dN5\u0012#Q<\u000e\b\u000f";
        objectArray[8] = Long.TYPE;
        TextHudElementImpl6.u[8] = "java/lang/Long";
        objectArray[9] = "$K$qDe8Q&-^q(Rm<Yb.\u00170:Bd\"W$qs~>T\u0010:Bd\"W$";
        objectArray[10] = "-#WbZ\u001f19U>@\u000b!:\u001e/G\u0018'\u007fC)\\\u001e+?Wb{\u000f6%Y\"O";
        objectArray[11] = "e+`NQ^n$q\u00010Pe/u[";
        objectArray[12] = "I?\u0018\u000e}jU%\u001aRg~E&QCcvC#\u000b\u000efrV!Q\u00fb";
        objectArray[13] = Integer.TYPE;
        TextHudElementImpl6.u[13] = "java/lang/Integer";
        objectArray[14] = "Udp[#CI~r\u00079WY}9\u0016=__xc[8[Jz9\u04ab";
        objectArray[15] = "l\u0012\u007f\u00199\u0013\u00192t\u0016(\\d*g\u0011!\u0015\f";
        objectArray[16] = "|\u001aFww&w\u0015W8\n>d\u0012^q";
        objectArray[17] = "j&\u0001~),\u001f\u0006\nq8c~\b\u0001z<9\n";
        objectArray[18] = "\u0017\u0016R\\\f[\u001c\u0019C\u0013nX\u0013\u0010";
        objectArray[19] = ",\u001fLm`g0\u0005N1zs \u0006\u0005 ~{&\u0003_msb*C^*<W/\bF&|f\u0001\fX&";
        objectArray[20] = ",zQ9\\L0`SeFX c\u0018tBP&fB9OI*&PrOM6zS9MV.eWyJ\u0017\"zQ9kW `WyZk&nSeKW m";
        objectArray[21] = " o/#i)<u-\u007fs=,vfnw5*s<#z,&3.hz(:o-#s)+3\u0000x\u007f\u0019#x%hu(";
        objectArray[22] = "`\new^+|\u0010g+D?l\u0013,:C,jVd<M*z\ngwe\u0018j\u0019v,^;L\u0017l?E9z\nc;@;";
        objectArray[23] = "u\u0013m28b\\*q(:>F>a+q/A-gn,)Z+k.8b}:v46\"Id";
        objectArray[24] = "4\u0015}\u0014%\f4\u0015jH)\u0003.^jV)\u0016)/>\u000e{\\";
        objectArray[25] = "+Tn*@\u001f+TyvL\u00101\u001fyhL\u00056n(1\u001bG";
        objectArray[26] = Boolean.TYPE;
        TextHudElementImpl6.u[26] = "java/lang/Boolean";
        objectArray[27] = "pj5\u001b^Wlp7GDC|s|V@Kzv&\u001bMRv67CILkk|[IVhw ^\u0002gi}<A|C|s7A";
        objectArray[28] = "kI {EDkI7'IKq\u000279I^vsf`\u0011\u001b";
        objectArray[29] = "1\u000eh]\u0012=6F`Zt\u0216\u000b\bi\u0000\u0005%7[}\u001e\u000e";
        objectArray[30] = "\u00007\u001f2g.[fD6\u001d=\u0007o\\Y\"h[\nDnz+[m\u0015pog`";
        objectArray[31] = "Jbh\u0003}H\u0014a*y-\u0013\u001e`>.zMI8R@\u007fI\b<l\u0007=K\u001c";
        objectArray[32] = "\b\u0003cwG0NDhu'0ZD]{C\"Z8<t\u0018fMGgqV#7";
        objectArray[33] = "CDaO\u000b\u0017\u0013Q=\u00110\u0002\tDa\u0011Y\u0001s\u00198\r\b\f\f\u0018f\u0013\u000ee";
        objectArray[34] = "42%ZQs \"/\u0011,f'-/\u0007WJ16!\u0019A@7++cFi=i;\u001bRy7\"F\u0002F`\"3v\u001cGu:P";
        objectArray[35] = ">\u001d\u0001}}$f\u000f\ry\u000fae8\u0012/h{n\u0018\u007fyrx~\u0002NzpwbcB9jacRA;e}\u0002";
        objectArray[36] = "Z.\u0013\u0019\u0000\u0011P$\fMqOV\"3A\u001aCV\"kJ\u0000RYeQX\tCD^";
        objectArray[37] = "\u000657R8\u001a^';VJ_]\u000e(\u000f.BAKt\u0016/_[zw\u0014 C:v4\u000e6B\u000bu6\u0001*#";
        objectArray[38] = "^\u0019u\u001c4VYQ}\u001bR\u0133d\u001cdB.LU\u001ffM2-\u000eCz\u001e/U\u001aSpUR";
        objectArray[39] = "D\u0010\\XTE\u0003C\u0005\u0004m\u0015\u0013\\d_\b\u0017~\u001dE[\u0011\u001bO\u001eGT\rz";
        objectArray[40] = "\u0018/ko`T\u0016|mi_\u0016\u001b#0m#\u0001\f\u0017<j#\r\u0010#*\u00160\u000f\f1#.9\u0012\u0015pQ*\"\u0000K3lg5\u000f\u0017L";
        objectArray[41] = "h\u001a#\u001ff\u00040\b/\u001b\u0014A3$:[nFTY Ch\\eZ\"Lt=i\u00198Zu\fj\u001b7F\u0014";
        objectArray[42] = ",P,/o\rk\u0003usVH{\u001b%5V\u000ek\fu6kC|\u0003)I";
        objectArray[43] = "4\u001c\u0005G4p T\u0016\u0013L3YG\u001aOub!S\nE>\u001f3O\u001b\u00151g'_\u0011^L";
        objectArray[44] = "z<a\u0016 _*)=H\u001bi\r\u0016O.+A+h;\\{Tw6";
        objectArray[45] = "+l\u0001*r\u0003s~\r.\u0000FpW\u001eu}Fzi\u007f.}_ksN-\u007fPw\u0012BneFv#AljZ\u0017";
        objectArray[46] = "?v\u0007\\,<8=\u0018LH=<03[3-+-\u0007J)!7L\u0015T+\u007f,4\u0001D!4Qp\u0002Zu9l=\u0015U)F";
        objectArray[47] = "\u0013Y=\u0016pS\u0014\u00115\u0011\u0016\u0538)[aIp\u0011\u0016\u001c2\u0010,";
        objectArray[48] = "P)%^\u001b]\b;)Zi$+\n\u0001<iX\u0012)b\u0015P\u0000\u0000%f";
        objectArray[49] = "l\u001ak='\u00174\bg9Uk\u0011 QE\u000ec\u001b#SH\u000e.l\u001ak='\u00174\bg9";
        objectArray[50] = "A{;J8FF33M^T{x=@c\u0006\u001e1o\u001fe=@)fLeX\t{9J^";
        objectArray[51] = "o\u0005Z\"'w7\u0017V&U\u000b\u0012=yG\u0018\u0015SGZel<j\u001fHih";
        objectArray[52] = ",/5Dh<8#*@\u0006\u03a9Ez,\u0003g2ys>@mV";
        objectArray[53] = "0)'B8Q$9-\tEG=1!\u00129)0)'B8Q$9-\tEC'(=\u0018\u007f[d6'{/K9r9\u0003;[39D";
        objectArray[54] = "O\t+ZCh\u0014\u000b9S/<\u001fu{L\u0015#JO%OW";
        objectArray[55] = "u&8q\u0001p$1#6bjw<' %z\u001ee'(\u001eu/f%'\u0002\u0014u&8q\u0001p$1#6b";
        objectArray[56] = "C[X?\u0019B\u0012EMs\"JNGd>XDET?(@F\u001aFG<PLQ;";
        Object[] objectArray2 = objectArray;
        objectArray[57] = "Htj\rV\u007f\u001ah}\u0014(b$ro\u0010\u00113\\f\u007f\u001aZNNznJU6Zjd\u0001(";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElementImpl6.S(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElementImpl6.q[n] = clazz = Class.forName(u[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field w(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field x(Class clazz, String string, Class clazz2) {
        Field field = TextHudElementImpl6.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElementImpl6.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = TextHudElementImpl6.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElementImpl6.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElementImpl6.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElementImpl6.w(clazz3, string2, clazz2)) != null) {
                    TextHudElementImpl6.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElementImpl6.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElementImpl6.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElementImpl6.T(776357637822821L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method w(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method x(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = TextHudElementImpl6.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElementImpl6.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = TextHudElementImpl6.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = u[n];
                int n3 = string2.indexOf(8);
                clazz3 = TextHudElementImpl6.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElementImpl6.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElementImpl6.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElementImpl6.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElementImpl6.T(776357637822821L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElementImpl6.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElementImpl6.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElementImpl6.T(776357637822821L, 0L);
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

    private static MethodHandle l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d8' || c == '\u00d0' || c == 'f' || c == 'h') {
                field = TextHudElementImpl6.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElementImpl6.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TextHudElementImpl6.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElementImpl6.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementImpl6.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T e(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T l(Object... args) { return null; }
}

