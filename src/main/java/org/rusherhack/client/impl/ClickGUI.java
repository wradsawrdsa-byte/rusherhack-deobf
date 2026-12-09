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
import net.minecraft.class_437;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.ModuleCommand$3;
import org.rusherhack.client.impl.GlobalsImpl8;
import org.rusherhack.client.impl.ThemeManagerImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.NumberSetting$3;
import org.rusherhack.client.field479;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ClickGUI
extends ToggleableModule {
    public static ClickGUI method46;
    public static final BooleanSetting field310;
    public static final NumberSetting<Float> field95;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public void onEnable() {
        long l = a ^ 0x6B04BAF83F82L;
        ClickGUI module_653C6C = iReferenceable;
        IReferenceable iReferenceable = ((ThemeManagerImpl)((Object)ClickGUI.d("\u00e1", (Object)field479.field381, (long)-4363118742207654527L, (long)l))).field68();
        ((GlobalsImpl8)iReferenceable).field328(Globals.mc.field_1755);
        Globals.mc.method_1507((class_437)((Object)iReferenceable));
        module_653C6C.toggle();
    }

    public ClickGUI() {
        super("ClickGUI", "Screen to configure modules", ModuleCategory.CLIENT);
        long l = a ^ 0x1A1B08DB7019L;
        ClickGUI module_653C6C = this;
        long unused0 = 0x5CCF7A4BBDAE9168L ^ l;
        long unused1 = 0x7D233F6A752013FBL ^ l;
        String[] stringArray = new String[3];
        long unused2 = 0x1ADE90CF4D916740L ^ l;
        stringArray[3 & 4] = "gui";
        long unused3 = 0x1A36FC5355142923L ^ l;
        stringArray[5 >> 2] = "click";
        long unused4 = 0x25476B91ED9EE392L ^ l;
        stringArray[2] = "menu";
        module_653C6C.addAliases(stringArray);
        ClickGUI module_653C6C2 = this;
        method46 = this;
        ((BindManagerBase)((Object)ClickGUI.d("\u00e1", (Object)field479.field381, (long)-8292732805462716760L, (long)l))).setBind(this, (IKey)((Object)((IBindable)((Object)new KeyboardKey((int)f)))));
        module_653C6C2.setNotify((5 >> 3) != 0);
        Setting[] settingArray = new Setting[2];
        settingArray[3 >> 2] = field95;
        settingArray[4 ^ 5] = field310;
        module_653C6C2.registerSettings(settingArray);
    }

    @Override
    public boolean reset() {
        long l = a ^ 0x73A49C072F7AL;
        ClickGUI module_653C6C = this;
        boolean bl = super.reset();
        ((ThemeManagerImpl)((Object)ClickGUI.d("\u00e1", (Object)field479.field381, (long)-3203451047018101383L, (long)l))).getClickGuiHandler().setDefaultPositions();
        return bl;
    }

    public ModuleCommand invoke96() {
        ClickGUI module_653C6C = this;
        return new ModuleCommand$3(module_653C6C, module_653C6C);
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1E6F;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ClickGUI", exception);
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
            ClickGUI.c[n2] = ClickGUI.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ClickGUI.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ClickGUI" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 15;
            case 1 -> 5;
            case 2 -> 32;
            case 3 -> 38;
            case 4 -> 29;
            case 5 -> 42;
            case 6 -> 13;
            case 7 -> 10;
            case 8 -> 16;
            case 9 -> 45;
            case 10 -> 41;
            case 11 -> 47;
            case 12 -> 9;
            case 13 -> 55;
            case 14 -> 31;
            case 15 -> 40;
            case 16 -> 17;
            case 17 -> 26;
            case 18 -> 57;
            case 19 -> 59;
            case 20 -> 60;
            case 21 -> 28;
            case 22 -> 51;
            case 23 -> 62;
            case 24 -> 20;
            case 25 -> 12;
            case 26 -> 22;
            case 27 -> 35;
            case 28 -> 48;
            case 29 -> 4;
            case 30 -> 30;
            case 31 -> 37;
            case 32 -> 53;
            case 33 -> 61;
            case 34 -> 56;
            case 35 -> 11;
            case 36 -> 58;
            case 37 -> 8;
            case 38 -> 14;
            case 39 -> 33;
            case 40 -> 1;
            case 41 -> 39;
            case 42 -> 52;
            case 43 -> 23;
            case 44 -> 0;
            case 45 -> 19;
            case 46 -> 24;
            case 47 -> 18;
            case 48 -> 50;
            case 49 -> 25;
            case 50 -> 54;
            case 51 -> 34;
            case 52 -> 63;
            case 53 -> 43;
            case 54 -> 21;
            case 55 -> 44;
            case 56 -> 49;
            case 57 -> 6;
            case 58 -> 36;
            case 59 -> 3;
            case 60 -> 2;
            case 61 -> 46;
            case 62 -> 27;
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
        ClickGUI.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "N(.\u001c*`R2,@0tB1gQ4|D4=\u001c1xQ6g\u01b2";
        objectArray[1] = "/\u001a\u001b\u000eI!3\u0000\u0019RS5#\u0003RCW=%\u0006\b\u000eZ$)F\u001aEZ 5\u001a\u0019\u000eX;-\u0005\u001dN_z\r\u0007\u0018UW1\u0003\u0007\u0011MZ:$";
        objectArray[2] = "\u001b\f=\u0017V\u007f\u0007\u0016?KLk\u0017\u0015tZHc\u0011\u0010.\u0017Ez\u001dP/P\nO\u0018\u001b7\\J~<\u001f4]Ho\u0006<;JA";
        objectArray[3] = Void.TYPE;
        ClickGUI.i[3] = "java/lang/Void";
        objectArray[4] = "j('\u0010/vv2%L5bf1n]1j`44\u0010\u0402";
        objectArray[5] = "\u0017|lvG7\u000bfn*]#\u001be%;Y+\u001d`\u007fv\\/\bb%\u04f8";
        objectArray[6] = "2T\u0019\u000ei\u0001.N\u001bRs\u0015>MPCw\u001d8H\n\u000ez\u00044\b\u000bI5\u0004<H\u001bL5$<H\u001bLS\u00153B\u0012Ei6<U\u001b";
        objectArray[7] = "n\u0007%g\u0000sr\u001d';\u001agb\u001el*\u001eod\u001b6g\u001bkq\u0019l\u0277";
        objectArray[8] = "em\u0004\u001cbjyw\u0006@x~itMQ|voq\u0017\u001cqoc1\u0005Wqk\u007fm\u0006\u001c}pnj\u000fW>Kex\u0004^u~hs\u0006\u007f\u007f{\u007fs\u0006";
        objectArray[9] = "Q\u001avaS+M\u0000t=I?]\u0003?,M7[\u0006eaH3N\u0004?\u015c";
        objectArray[10] = "\u0002B~oFc\u0002Bi3Jl\u0018\ti-Jy\u001fx>r\u001c";
        objectArray[11] = "\u0006!\u0015\r\u0002~\u0006!\u0002Q\u000eq\u001cj\u0002O\u000ed\u001b\u001bR\u0012_";
        objectArray[12] = "ra]U\u00075n{_\t\u001d!~x\u0014\u0018\u0019)x}NU\u00140t=}\u0017\u001a\"|\u007fI";
        objectArray[13] = "2s\u0017=mv.i\u0015awb>j^psj8o\u0004=~s4/\u0016v~w(s\u0015=rl9t\u001cv1N2e\u0005\u007fz@<u\u0015tpq$";
        objectArray[14] = "\u0004W1n(F\u0018M322R\bNx#5A\u000e\u000b4)4WEg?.>~\nK7'?A)D%%";
        objectArray[15] = "\u0018\\<XTA\u0004F>\u0004NU\u0014Eu\u0015IF\u0012\u00009\u001fHPYg\u0019\u001fHP\u0016L7\u0013";
        objectArray[16] = "\u001e2`$&z\u0002(bx<n\u0012+)i;}\u0014nec:k_+bszF:%~";
        objectArray[17] = "Ib$xbhUx&$x|E{m5|tC~7xqmO>%3qiSb&x}rBe/3>PIt6:u";
        objectArray[18] = Boolean.TYPE;
        ClickGUI.i[18] = "java/lang/Boolean";
        objectArray[19] = "w\u001e$`9Kk\u0004&<#_{\u0007m-'W}\u00027`*NqB6:\"RkB\n ;Kl.6''Z}\u001e";
        objectArray[20] = "]b\bA(\u001aVm\u0019\u000eU\u0002Ej\u0010G";
        objectArray[21] = "g|>h\f<\u0012\\5g\u001dsoD&`\u0014:\u0007";
        objectArray[22] = "|\u0015S(\tr`\u000fQt\u0013fp\f\u001ae\u0014uvIAr\u0012k`Iyg\u000foF\u0013]j\b";
        objectArray[23] = "nf\n\u0010k\u0007r|\bLq\u0013b\u007fC]v\u0000d:\u001e[m\u0006hz\n\u0010W\u0007lv\bLJ\u0017u`\u0004P~";
        objectArray[24] = "V!fZ\u001c\u007fJ;d\u0006\u0006kZ8/\u0017\u0001x\\}r\u0011\u001a~P=fZ,eV?d\u0015\u0000Y\\'u\u001d\u0000m";
        objectArray[25] = "\u0000C&\u001eK\u001e)z:\u0004IB3n*\u0007\u0002S4},B_U/{ \u0002K\u001e\bj=\u0018E^<4";
        objectArray[26] = "c\u000e+(P\u000e\u007f\u0014)tJ\u001ao\u0017beN\u0012i\u00128(K\u0016|\u0010b\u0106";
        objectArray[27] = "ggTDqXlhE\u000b\u0019XbgV";
        objectArray[28] = Float.TYPE;
        ClickGUI.i[28] = "java/lang/Float";
        objectArray[29] = "[o#i~\u0019P`2&\u0012\u001a^b0i>";
        objectArray[30] = "\u001f\f^\t1n\u0014\u0003OFP`\u001f\bK\u001c";
        objectArray[31] = "e!\u0002\"&<2%Cg\u001c$1>rvr6!&BC{$=>_|z$\\x\u000f%!50=Xea_";
        objectArray[32] = "\u0017qY\u0015g!\u0013*\u0002S\r\u0565,sU\u0011a'SqH\u0007tZ";
        objectArray[33] = "No'\u0004^`\u0013)v\u001bog\u0012m\u0007\u001b\tp\u007fx<\u0011^|\u001a`1\u0019\n\u001c\u0015w$\u0000_~\u0019|?\u0011o&N/p\u0010\u0003c\u0019o0z";
        objectArray[34] = ">\u000bQ\u0018E;(_\fX+/8G{AW5;J=MH>nWMTL8:;\u0007\u0017\u0015i?WB@U)U";
        objectArray[35] = "y\u000b\u001d\u0016\u0015\u0006~\u0018\u0016\u0017iW\u0015\u000b\u001f\u000e\u0018\u0005oV\u000f\u0017\u0019{x\u0006\u0006\u0006\u0017\u0001%\u0016\u001f\u0007i";
        objectArray[36] = "~\u0002\u007f]iC'\\p7\u0451s~\u0002\u007f]iC'\\p";
        objectArray[37] = "6[\u0013+d%o\u0005\u001cA\u012d\u0015<SS `mc\u000f@!";
        objectArray[38] = "nZ\u0018f\u0012\u0016\"S\u0002}/\u0293P\u001eDbDI!\u001aJ>F+j\u0010D9EG/G\u0004y/";
        objectArray[39] = "J`\u00170\u0012~\\4Jp|kL?\u001au\u0000|[\u000b\u0016r\u0000pG?\u0000\u000e\u001cu\u001d<\u0003|M`^k{4M/\u001c:\u0017q\u001ao\\P";
        objectArray[40] = "\u0006\u001dtM\u0005X\u0002F/\u000bo\u04ca=Ev\f\u0001\u001e_\u001de^\u001f#";
        objectArray[41] = "|K\u001d|jd!\u0010\u00041\u001b:-\u001f\u0003!LmsOZM$j*\u0019\u0005< dv\u001b";
        objectArray[42] = "k\u001a\u0006\u0004*c2D\tn\u0433S7B]\u00059om\u0015\u0000\u000bR";
        objectArray[43] = "Uyj3CN]sy2 8 \u0003NM|sUyj3CN]sy2";
        objectArray[44] = "\t'qQ?m\u0015v;OSu\u0002)wX\u0014ek/vGb{\b,xV9\u000b\t'qQ?m\u0015v;OS";
        objectArray[45] = "bd?\u001cb\u001c`y)\t\u001f\u0160Y>{J~\\<ox\u0011fc";
        objectArray[46] = "\u001dQ| nk\u0003\bf8\u0007y\u0017W}+@i~Xc,<k\u000eAg*h\u0007\u001dQ| nk\u0003\bf8\u0007";
        objectArray[47] = "eE_y4\ts\u0011\u00029Z\u000fb\u0019z#;\u000fu\u0018HG7\u0005t\u0019P7 VwK3}kX3\u001f_8<\u0018su";
        objectArray[48] = "p'Q\u000e7\u001er.R\t\u000eL\u001e.Q\u0017\u007f\u001edsA\u000e~`s#H\u001fp\u001a.3Q\u001e\u000e";
        objectArray[49] = "S9pk\u0017F\ng\u007f\u0001\u02f4vY:->\u000e\u001a\ta00";
        objectArray[50] = ").gGs\u0019.4>@\u001f\u001es%aGrb.{0\u001eu\u000ek,p^\u001f";
        objectArray[51] = "\u0004?<\n\u007f\u0001Yd%G\u000eTYz&\\bf\r;~\u0004\u000e\u000e\n`-Y\u007f\n\u0004</;4\u0000\n;,WqWJ{F";
        objectArray[52] = "1k\u0017H5%3v\u0001]H5gp&@)1iC\u0010E\b3l`\tI2Z61\u0012\u001dt5v7\u0014DH";
        objectArray[53] = "&0\u007f:ZWvkb4;@$*]dWW$0\u001dnXQr:mw\\W&VrcY\u0004(:\"8D\nI";
        objectArray[54] = "R \\A\nkV{\u0007\u0007`\u03d8i\"\u000eT\u001ez\u0012&U\u000fX";
        Object[] objectArray2 = objectArray;
        objectArray[55] = "\u001f\u0005_\b\tx\u0012\u0011PJwrDu\u0011L\r&^EL\u0017\u0014k";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ClickGUI.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                ClickGUI.g[n] = clazz = Class.forName(i[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = ClickGUI.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ClickGUI.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ClickGUI.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = ClickGUI.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ClickGUI.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ClickGUI.o(clazz3, string2, clazz2)) != null) {
                    ClickGUI.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ClickGUI.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ClickGUI.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ClickGUI.D(2137586816358032L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ClickGUI.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ClickGUI.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ClickGUI.C(l, l2);
        Object object = g[n];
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
                clazz3 = ClickGUI.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ClickGUI.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ClickGUI.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ClickGUI.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ClickGUI.D(2137586816358032L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ClickGUI.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ClickGUI.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ClickGUI.D(2137586816358032L, 0L);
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

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'g' || c == '\u00e2' || c == '\u00cf' || c == '\u00e0') {
                field = ClickGUI.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'g' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cf' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ClickGUI.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ClickGUI.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ClickGUI" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ClickGUI.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ClickGUI.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

