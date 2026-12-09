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
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_634;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.ResizeableHudElementImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class TextHudElementImpl16
extends TextHudElement {
    private final BooleanSetting field53;
    private final BooleanSetting invoke94;
    private static final long e;
    private static final String[] f;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] u;

    public TextHudElementImpl16() {
        super("Name");
        long l = e ^ 0x7B982E980D2BL;
        long unused0 = 0x630D82E53602023L ^ l;
        TextHudElementImpl16 c_E00C38 = this;
        long unused1 = 0x47A6E8D11C14CCE1L ^ l;
        long unused2 = 0x55FA3E03C1258E76L ^ l;
        this.field53 = new BooleanSetting("Detect Proxy", "Show the name of the proxy account", (2 & 5) != 0);
        TextHudElementImpl16 c_E00C382 = this;
        long unused3 = 0x8C15ACF6A102553L ^ l;
        BooleanSetting booleanSetting = new BooleanSetting("Show both", 3 >> 2);
        BooleanSetting booleanSetting2 = this.field53;
        Objects.requireNonNull(booleanSetting2);
        c_E00C38.invoke94 = booleanSetting.setVisibility(booleanSetting2::getValue);
        TextHudElementImpl16 c_E00C383 = this;
        long unused4 = 0x2CE749520428B880L ^ l;
        c_E00C383.setDescription("Show the player name");
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[2 & 5] = this.invoke94;
        c_E00C383.field53.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3 & 5];
        settingArray2[3 ^ 3] = this.field53;
        TextHudElementImpl16.e("\u00f0", (Object)this, (Object)settingArray2, (long)-7866709470495749796L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String getText() {
        boolean bl;
        String string;
        long l;
        block14: {
            class_634 class_6342;
            Setting[] settingArray;
            TextHudElementImpl16 c_E00C38;
            block13: {
                l = e ^ 0x4B641BC2984L;
                c_E00C38 = string2;
                String string2 = Globals.mc.method_1548().method_1676();
                settingArray = ResizeableHudElementImpl3.invoke62();
                try {
                    try {
                        try {
                            if ((Boolean)c_E00C38.field53.getValue() == false) return string2;
                            class_6342 = Globals.mc.method_1562();
                            if (settingArray != null) break block13;
                        }
                        catch (class_151 class_1512) {
                            throw TextHudElementImpl16.b(class_1512);
                        }
                        if (class_6342 == null) return string2;
                    }
                    catch (class_151 class_1513) {
                        throw TextHudElementImpl16.b(class_1513);
                    }
                    class_6342 = Globals.mc.method_1562();
                }
                catch (class_151 class_1514) {
                    throw TextHudElementImpl16.b(class_1514);
                }
            }
            string = class_6342.method_2879().name();
            try {
                try {
                    bl = string2.equals(string);
                    if (settingArray != null) break block14;
                    if (bl) {
                        return string2;
                    }
                }
                catch (class_151 class_1515) {
                    throw TextHudElementImpl16.b(class_1515);
                }
            }
            catch (class_151 class_1516) {
                throw TextHudElementImpl16.b(class_1516);
            }
            bl = (Boolean)c_E00C38.invoke94.getValue();
        }
        try {
            if (!bl) return string + "*";
            long unused0 = 0x4D53CF5F5F7E14EDL ^ l;
            Object[] objectArray = new Object[2];
            objectArray[2 & 5] = string2;
            objectArray[3 & 5] = string;
            return TextHudElementImpl16.e("S", "%s (%s)", (Object)objectArray, (long)-5297026168808688316L, (long)l);
        }
        catch (class_151 class_1517) {
            throw TextHudElementImpl16.b(class_1517);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 b(class_151 class_1512) {
        return class_1512;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1CAB;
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
                throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl16", exception);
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
            TextHudElementImpl16.o[n2] = TextHudElementImpl16.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElementImpl16.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl16" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 18;
            case 1 -> 8;
            case 2 -> 32;
            case 3 -> 23;
            case 4 -> 62;
            case 5 -> 16;
            case 6 -> 52;
            case 7 -> 25;
            case 8 -> 38;
            case 9 -> 54;
            case 10 -> 41;
            case 11 -> 49;
            case 12 -> 14;
            case 13 -> 9;
            case 14 -> 36;
            case 15 -> 5;
            case 16 -> 0;
            case 17 -> 11;
            case 18 -> 29;
            case 19 -> 51;
            case 20 -> 46;
            case 21 -> 15;
            case 22 -> 58;
            case 23 -> 34;
            case 24 -> 3;
            case 25 -> 28;
            case 26 -> 17;
            case 27 -> 12;
            case 28 -> 27;
            case 29 -> 59;
            case 30 -> 39;
            case 31 -> 60;
            case 32 -> 40;
            case 33 -> 6;
            case 34 -> 42;
            case 35 -> 20;
            case 36 -> 45;
            case 37 -> 1;
            case 38 -> 7;
            case 39 -> 43;
            case 40 -> 21;
            case 41 -> 13;
            case 42 -> 26;
            case 43 -> 35;
            case 44 -> 19;
            case 45 -> 10;
            case 46 -> 22;
            case 47 -> 55;
            case 48 -> 37;
            case 49 -> 4;
            case 50 -> 33;
            case 51 -> 2;
            case 52 -> 48;
            case 53 -> 50;
            case 54 -> 57;
            case 55 -> 24;
            case 56 -> 56;
            case 57 -> 31;
            case 58 -> 53;
            case 59 -> 47;
            case 60 -> 61;
            case 61 -> 44;
            case 62 -> 30;
            default -> 63;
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
        TextHudElementImpl16.u[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = q;
        q[0] = "gco\u0010EB{ymL_Vkz&]XEm?{[CCa\u007fo\u0010dR|eaPP";
        objectArray[1] = "}\u001a\u0017\u0010%\u0004T#\u000b\n'XN7\u001b\tlII$\u001dL1OR\"\u0011\f%\u0004u3\f\u0016+DAm";
        objectArray[2] = Void.TYPE;
        TextHudElementImpl16.u[2] = "java/lang/Void";
        objectArray[3] = "lzzF10rr`\tP'l~oSl";
        objectArray[4] = "|>+JvIw1:\u0005\u0017G|:>_";
        objectArray[5] = "l~\rqE6pd\u000f-_\"`gD<[*fb\u001eqV3j\"\u0018:Y'f~D\rR-gi\u0018\u001cX-wi\u0012+";
        objectArray[6] = "c4';\u00106h;6tm.{<?=";
        objectArray[7] = "><]M\t}53L\u0002e~;1NMI";
        objectArray[8] = Boolean.TYPE;
        TextHudElementImpl16.u[8] = "java/lang/Boolean";
        objectArray[9] = "R\u001dV wTN\u0007T|m@^\u0004\u001fmiHX\u0001E lLM\u0003\u001f\u027b";
        objectArray[10] = "B!&y\u0015\u0006^;$%\u000f\u0012N8o4\b\u0001H}22\u0013\u0007D=&y%\u001cB?$6\t H'5>\t\u0014";
        objectArray[11] = "k,<P+Iw6>\f1]g5u\u001d5Ua0/P8Lmp.\n0Pwp\u0012\u0010)Ip\u001c.\u00175Xa,";
        objectArray[12] = "GBS\u001b\u0013\u0007[XQG\t\u0013K[\u001aV\r\u001bM^@\u001b\u0000\u0002A\u001eRP\u0000\u0006]BQ\u001b\t\u0007L\u001e|@\u00057DUYP\u000f\u0006";
        objectArray[13] = "Z.O&M-D&Ui\u0005-^,M.\f6\u001e\rV(\u000f=Q!j2\u0013(\\&\\5";
        objectArray[14] = "\u0017&\u0005R\u0003<\u000b<\u0007\u000e\u0019(\u001b?L\u001f\u001e;\u001dz\u0004\u0019\u0010=\r&\u0007R8\u000f\u001d5\u0016\t\u0003,;;\f\u001a\u0018.\r&\u0003\u001e\u001d,";
        objectArray[15] = ">8A8I$\u0017\u0001]\"Kx\r\u0015M!\u0000i\n\u0006Kd]o\u0011\u0000G$I$6\u0011Z>Gd\u0002O";
        objectArray[16] = ";ZHV~b;Z_\nrm!\u0011_\u0014rx&`\u000fI#";
        objectArray[17] = "7\u0001\u000e}Mu7\u0001\u0019!Az-J\u0019?Ao*;L`\u0014";
        objectArray[18] = "R\fuo\u0005A[\u0002v&FOD\u0017p-\u0001L\u001f$y,\r~C\f~(\u0004K";
        objectArray[19] = "D9n_\u0007CD9y\u0003\u000bL^ry\u001d\u000bYY\u0003)CZ";
        objectArray[20] = "I\u000ehnV^I\u000e\u007f2ZQSE\u007f,ZDT4-u\n";
        objectArray[21] = "\u0006q\"\u000b2OsQ)\u0004#\u0000\u0012_\"\u000f'Zf";
        objectArray[22] = "\u0000mV^z^\u001cwT\u0002`J\ft\u001f\u0013dB\nqE^i[\u00061v\u001cgI\u000esB";
        objectArray[23] = "}6/!\u0003>a,-}\u0019*q/fl\u001d\"w*<!\u0018&b(f\u042a";
        objectArray[24] = "&\u0016>a^=\u000f/\"{\\a\u0015;2x\u0017p\u0012(4=Jv\t.8}^=.?%gP}\u001aa";
        objectArray[25] = "M9$+\u0014rLh-9)nJy/>E\\\u001e8qc)aVis!Xd\u001a~&Y";
        objectArray[26] = "y@\u0019<Vr|\f\u000ei.f~M\u0015gBT)\u0001J1.ha\f\u0012gDloJ\u0015\u0000";
        objectArray[27] = "e\u0011nA.\u001dd@gS\u0013\u0001bQeT\u007f36\u00109\u0003\u0013\bjJh\f\"\u0019>F{3";
        objectArray[28] = "#\u001b\u0010\fbV\"_Fa`\\#y\u0006\u000bR]3^\u001a\u0007fKOB\u0012[bK0I\u0017\u000e90u\u0018\u0016PmA&_\u001c[\t";
        objectArray[29] = "\u0011{:+b\u000b\u00179+!\u0019IF<)%c^m\"2\u0002dWOEo\u007f(IM%-$|V+~oucUK<4!|3";
        objectArray[30] = "th-x\u0010\u0000-r#`o\\O(x~\u0014\u001a0(\u007fw\bpsp{b\u0005\u000fswr~o";
        objectArray[31] = "V\u0011\u0002Sq2WUT>u9Fv\u0000Zg9:\u0013R\u000f`2ZQ\t[\u007fT";
        objectArray[32] = "I@t\u000bOUM\u0006a\r~\u0010\u001d\u001cv]9\u0000tF4RO\u0002JEwB\u0004nI@t\u000bOUM\u0006a\r~";
        objectArray[33] = "0\u001aF}\u001047\u0013Ti*\u00a0\u000eHHiEfs\u0014XtJ";
        objectArray[34] = "CQ\u0010\u001bw\u001b\u001f\u0005F\u001a\u0007SsW\u0012\r|\u0015\fW\u0015\u0004`\u007fO\u000f\u0011\u0011m\u0000O\b\u0018\r\u0007";
        objectArray[35] = "]\u0010x\t\u0015[\u0014F9Ni^\u0000\u000bNX\u0012N\u0017\u0016zI\bB\u000bw>Q\u000e^\u0007\b>V\u0007BmM8XXA\u001c\u001e\u007fRS%";
        objectArray[36] = "\u000e\u0004\u007fn=c\n\n9iZo\f\u0013/\tfm\u0002\r(vfj\u000b\u0011B";
        objectArray[37] = "8m-\u001f\u0018\u0005?d?\u000b\"\u0001\u0006m!\rM\u0011>q-\u001e\u001ekkn6\u001bXSwb%H\"";
        objectArray[38] = "a\tZ%.'a\u000eS9D5$\u0010T:?XfV\f$\"8$\rX;Dfb\u000f\f2ze!\u001fG^";
        objectArray[39] = "#\u000f.=!U'I;;\u0010\u0004yP5ky\b@^5{}n \b37|P#K#|\u0010";
        objectArray[40] = "R?\n\"tB\u000e/\u0017-HD\u0000/+,3^\u00072\u0011,4Nmb\u0014p,\\R*\u0004\"t?R?\n\"tB\u000e/\u0017-H";
        objectArray[41] = "i\u000b'-(\u0003n\u000259\u0012\u0401WY)9}Q*\u00059$r";
        objectArray[42] = "R\u0007\rZs\u0012\u0019\u0016\b_\u001c\u0010\u000e\u0013\u0016\u001f`\u0007\u0019'\u001a\u0018`\u000b\u0005\u0013\fd|\u0003Y\u0017\f\u001bw\u0006\fLw^&\u0007R\u0018\u0006\ra\rY|";
        objectArray[43] = "P0f.U*Adj=j~Q)a$\u0006L\u0005k>}j'X2z)\u0015'_;fC";
        objectArray[44] = "AVCT?~AQJHUo\u001aHAF)\u0001AVCT?~AQJHUl\u000fXY]hf\u001eI]/ie\u001aINPib\u0013U$";
        objectArray[45] = "m\u001fS\rQ|<Y\tVh`h`\\\u000f\u0003w>\u0019]^\ne";
        Object[] objectArray2 = objectArray;
        objectArray[46] = "WO\u000f\u0005fA[\u0001\f\u0012\u001a\u02b18\u0010\u0014SqHG\u001b\u0011\u0006*3";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElementImpl16.S(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElementImpl16.q[n] = clazz = Class.forName(u[n]);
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
        Field field = TextHudElementImpl16.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElementImpl16.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = TextHudElementImpl16.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElementImpl16.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElementImpl16.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElementImpl16.w(clazz3, string2, clazz2)) != null) {
                    TextHudElementImpl16.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElementImpl16.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElementImpl16.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElementImpl16.T(313908670838974L, 0L);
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
        Method method = TextHudElementImpl16.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElementImpl16.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = TextHudElementImpl16.S(l, l2);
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
                clazz3 = TextHudElementImpl16.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElementImpl16.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElementImpl16.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElementImpl16.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElementImpl16.T(313908670838974L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElementImpl16.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElementImpl16.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElementImpl16.T(313908670838974L, 0L);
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
            if (c == '\u00d8' || c == 'G' || c == '\u00dc' || c == '\u00c6') {
                field = TextHudElementImpl16.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'G' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElementImpl16.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'S' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TextHudElementImpl16.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl16" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElementImpl16.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementImpl16.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

