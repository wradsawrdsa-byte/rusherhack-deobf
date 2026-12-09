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
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EntitySpeed
extends ToggleableModule {
    private int M;
    private final DecimalFormat method7;
    private final BooleanSetting field228;
    private final NumberSetting<Float> string7;
    private final BooleanSetting string90;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    public EntitySpeed() {
        super("EntitySpeed", "Make entities go faster", ModuleCategory.MOVEMENT);
        long l = a ^ 0x2782689E89CL;
        long unused0 = 0x1A00396A409B6C85L ^ l;
        long unused1 = 0x44C6E3A160A3BDC8L ^ l;
        EntitySpeed module_B6AF48 = this;
        long unused2 = 0x12267073C7D1F85EL ^ l;
        this.string7 = new NumberSetting<Float>("Speed", Float.valueOf(2.0f), Float.valueOf(0.0f), Float.valueOf(10.0f));
        EntitySpeed module_B6AF482 = this;
        long unused3 = 0x776C9FBF406B7604L ^ l;
        long unused4 = 0x64209694F70B7F0FL ^ l;
        module_B6AF48.field228 = new BooleanSetting("TPSSync", "Syncs speed to the server TPS", (3 ^ 3) != 0);
        EntitySpeed module_B6AF483 = this;
        long unused5 = 0x270EDB8C9173BDBAL ^ l;
        long unused6 = 0x5382D19864533D22L ^ l;
        this.string90 = new BooleanSetting("Strict", "Pause when approaching obstacle", (2 & 5) != 0);
        EntitySpeed module_B6AF484 = this;
        long unused7 = 0x5F51D719BDD0866L ^ l;
        this.method7 = new DecimalFormat("#.##");
        this.M = 3 >> 2;
        Setting[] settingArray = new Setting[3];
        settingArray[3 ^ 3] = this.string7;
        settingArray[3 & 5] = this.field228;
        settingArray[2] = this.string90;
        this.registerSettings(settingArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void invoke30(EventPlayerUpdate object) {
        CallSite callSite;
        long l;
        block18: {
            block20: {
                EntitySpeed module_B6AF48;
                Setting[] settingArray;
                block19: {
                    float f;
                    block17: {
                        block16: {
                            Object object2;
                            block15: {
                                l = a ^ 0x58D2CFDC9D7CL;
                                settingArray = ElytraFly.field22();
                                module_B6AF48 = this;
                                object2 = object = EntitySpeed.d("\u00a3", (Object)EntitySpeed.d("p", (Object)Globals.mc, (long)-3106410736734732025L, (long)l), (long)-3105691806464115589L, (long)l);
                                try {
                                    if (settingArray == null) break block15;
                                    if (object2 == null) {
                                        return;
                                    }
                                }
                                catch (class_151 class_1512) {
                                    throw EntitySpeed.a(class_1512);
                                }
                                object2 = module_B6AF48.field228.getValue();
                            }
                            try {
                                if (!((Boolean)object2).booleanValue()) break block16;
                                f = RusherHackAPI.getServerState().getTPS() / 20.0f;
                                break block17;
                            }
                            catch (class_151 class_1513) {
                                throw EntitySpeed.a(class_1513);
                            }
                        }
                        f = 1.0f;
                    }
                    float f2 = f;
                    callSite = EntitySpeed.d("v", (Object)EntitySpeed.d("p", (Object)Globals.mc, (long)-3106410736734732025L, (long)l), (float)EntitySpeed.d("p", (Object)Globals.mc, (long)-3106410736734732025L, (long)l).getScale(), (double)(((Float)module_B6AF48.string7.getValue()).floatValue() / 5.0f * f2), (long)-3105838991845025444L, (long)l);
                    try {
                        try {
                            try {
                                if (settingArray == null) return;
                                if (!((Boolean)module_B6AF48.string90.getValue()).booleanValue()) break block18;
                            }
                            catch (class_151 class_1514) {
                                throw EntitySpeed.a(class_1514);
                            }
                            class_243 class_2432 = ((class_243)((Object)EntitySpeed.d("\u00a3", (Object)object, (long)-3107323630692003998L, (long)l))).method_1031(0.0, 0.4, 0.0);
                            if (((class_3965)((Object)EntitySpeed.d("v", (Object)class_2432, (Object)class_2432.method_1031((double)(callSite[3 & 4] * 10.0), 0.0, (double)(callSite[4 ^ 5] * 10.0)), (Object)class_3959.class_3960.field_17558, (Object)((Object)class_3959.class_242.field_1348), (Object)object, (long)-3106293275298713431L, (long)l))).method_17783() != class_239.class_240.field_1332) break block19;
                        }
                        catch (class_151 class_1515) {
                            throw EntitySpeed.a(class_1515);
                        }
                        module_B6AF48.M = (int)EntitySpeed.f;
                    }
                    catch (class_151 class_1516) {
                        throw EntitySpeed.a(class_1516);
                    }
                }
                try {
                    EntitySpeed module_B6AF482;
                    try {
                        module_B6AF482 = module_B6AF48;
                        if (settingArray == null) break block20;
                        if (module_B6AF482.M <= 0) break block18;
                    }
                    catch (class_151 class_1517) {
                        throw EntitySpeed.a(class_1517);
                    }
                    module_B6AF482 = module_B6AF48;
                }
                catch (class_151 class_1518) {
                    throw EntitySpeed.a(class_1518);
                }
            }
            module_B6AF482.M -= 2 ^ 3;
            return;
        }
        EntitySpeed.d("\u00a3", (Object)object, (Object)new class_243((double)callSite[3 >> 2], ((class_243)((Object)EntitySpeed.d("\u00a3", (Object)object, (long)-3106176155954975314L, (long)l))).field_1351, (double)callSite[3 >> 1]), (long)-3106447095922644310L, (long)l);
    }

    @Override
    public String getMetadata() {
        long l = a ^ 0x2A8D16D369FDL;
        EntitySpeed module_B6AF48 = this;
        return module_B6AF48.method7.format(module_B6AF48.string7.getValue());
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x229DFD3A8AEEL;
        this.M = 5 >> 3;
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1A85;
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
                throw new RuntimeException("org/rusherhack/client/impl/EntitySpeed", exception);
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
            EntitySpeed.c[n2] = EntitySpeed.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntitySpeed.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/EntitySpeed" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 0;
            case 1 -> 27;
            case 2 -> 33;
            case 3 -> 57;
            case 4 -> 32;
            case 5 -> 44;
            case 6 -> 52;
            case 7 -> 18;
            case 8 -> 39;
            case 9 -> 13;
            case 10 -> 63;
            case 11 -> 46;
            case 12 -> 62;
            case 13 -> 31;
            case 14 -> 1;
            case 15 -> 42;
            case 16 -> 38;
            case 17 -> 6;
            case 18 -> 59;
            case 19 -> 3;
            case 20 -> 15;
            case 21 -> 49;
            case 22 -> 12;
            case 23 -> 37;
            case 24 -> 35;
            case 25 -> 47;
            case 26 -> 5;
            case 27 -> 9;
            case 28 -> 25;
            case 29 -> 41;
            case 30 -> 24;
            case 31 -> 16;
            case 32 -> 58;
            case 33 -> 14;
            case 34 -> 17;
            case 35 -> 30;
            case 36 -> 4;
            case 37 -> 28;
            case 38 -> 43;
            case 39 -> 26;
            case 40 -> 48;
            case 41 -> 23;
            case 42 -> 21;
            case 43 -> 34;
            case 44 -> 2;
            case 45 -> 19;
            case 46 -> 20;
            case 47 -> 61;
            case 48 -> 7;
            case 49 -> 54;
            case 50 -> 45;
            case 51 -> 55;
            case 52 -> 29;
            case 53 -> 36;
            case 54 -> 56;
            case 55 -> 60;
            case 56 -> 10;
            case 57 -> 22;
            case 58 -> 50;
            case 59 -> 8;
            case 60 -> 51;
            case 61 -> 11;
            case 62 -> 53;
            default -> 40;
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
        EntitySpeed.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "bna\\\u0010ymwc\u0013zhkfz\\RKg}z\\J";
        objectArray[1] = "Tp[p\u0018v_\u007fJ?yxTtNe";
        objectArray[2] = " 9;`L\n+6*/1\u001281#f";
        objectArray[3] = "B\u0007I|\n\u0012^\u001dK \u0010\u0006N\u001e\u00001\u0017\u0015H[]7\f\u0013D\u001bI|+\u0002Y\u0001G<\u001f";
        objectArray[4] = "s$[-,6o>Yq6\"\u007f=\u0012`2*y8H-7.l:\u0012\u0440";
        objectArray[5] = "JT\u000f|D\u0012VN\r ^\u0006FMF1Y\u0015@\b\u001b7B\u0013LH\u000f|x\u0012HD\r e\u0002QR\u0001<Q";
        objectArray[6] = Integer.TYPE;
        EntitySpeed.i[6] = "java/lang/Integer";
        objectArray[7] = "\b|~2i\u000f\b|ine\u0000\u00127ipe\u0015\u0015F9%1_Bzf}w\u00159+>.";
        objectArray[8] = "50$(yU503tuZ/{3juO(\nc?\"\t";
        objectArray[9] = "P9`,6\u000eP9wp:\u0001Jrwn:\u0014M\u0003&1bC]0uq(8\fh$";
        objectArray[10] = "\u000f\u000bxH2C\u000f\u000bo\u0014>L\u0015@o\n>Y\u00121=Tf\u001d";
        objectArray[11] = "\u0010\u000f&F\u001aV\u0010\u000f1\u001a\u0016Y\nD1\u0004\u0016L\r5`\\D";
        objectArray[12] = "!X\\\u0001 T!XK],[;\u0013KC,N<b\u0019\u001a|";
        objectArray[13] = ",\u0018?\t\u0004?,\u0018(U\b06S(K\b%1\"x\u0016Y";
        objectArray[14] = "\u0000>(c+$\u0000>??'+\u001au?!'>\u001d\u0004kyp";
        objectArray[15] = Void.TYPE;
        EntitySpeed.i[15] = "java/lang/Void";
        objectArray[16] = "\u001f\u0017Q:Y/\u0003\rSfC;\u0013\u000e\u0018wG3\u0015\u000bB:J*\u0019KEmX.\u0015\b\u0018]x?\u0002\u0013Sfx.\u0011\u0011S";
        objectArray[17] = Float.TYPE;
        EntitySpeed.i[17] = "java/lang/Float";
        objectArray[18] = Double.TYPE;
        EntitySpeed.i[18] = "java/lang/Double";
        objectArray[19] = "xs\f\u0003<$s|\u001dLP'}~\u001f\u0003|";
        objectArray[20] = Boolean.TYPE;
        EntitySpeed.i[20] = "java/lang/Boolean";
        objectArray[21] = "\u000f,?\u0011TU\u00136=MNA\u00035v\\JI\u00050,\u0011GP\tp-KOL\u0013p\bSGY\u0005,\rKOL\u0013";
        objectArray[22] = "WN";
        objectArray[23] = "!\u001fC//T=\u0005As5@-\u0006\nb2S+CWd)U'\u0003C/\u001fN!\u0001A`3r+\u0019Ph3F";
        objectArray[24] = "~Fj3-wb\\ho7cr_#~3ktZy3\u0419";
        objectArray[25] = "\u0000TO\nB\u000b\u0000TXVN\u0004\u001a\u001fXHN\u0011\u001dn\b\u001d\u001a[JRWE\\\u00111\u0002\u0002\u0012\u001f";
        objectArray[26] = "jv}m%_vl\u007f1?Kfo4 ;C`jnm>Guh4\u0133";
        objectArray[27] = "C\u0007\\p]Lj>@j_\u0010p*Pi\u0014\u0001w9V,I\u0007l?Zl]LK.GvS\f\u007fp";
        objectArray[28] = "x\u0010.<9\u0017s\u001f?sQ\u0017}\u0010,";
        objectArray[29] = "\\CqM\u001e\u001b@Ys\u0011\u0004\u000fPZ8\u0000\u0000\u0007V_bM\r\u001eZ\u001fQ\u000f\u0003\fR]e";
        objectArray[30] = "SnoW\u0010ZOtm\u000b\nN_w&\u001a\u000eFYr|W\u0003_U2Z\f\u0011GYn@\u0018\u0001D}LA";
        objectArray[31] = "zj(3=\u0019fp*o'\rvsa~#\u0005pv;3.\u001c|6)x.\u0018`j*3\"\u0003qm#xa!z|:q*/tl*z \u001el";
        objectArray[32] = "qb|Z[\u001cmx~\u0006A\b}{5\u0017F\u001b{>n\u0000@\u0005m>M\u0011[\u001aw\u007fu";
        objectArray[33] = "\f)qYIx\u00103s\u0005Sl\u000008\u0014Wd\u00065bYZ}\nup\u0012Zy\u0016)sYVb\u0007.z\u0012\u0015@\f?c\u001b^";
        objectArray[34] = "D\u000fQ3y\u0002m6M){^w\"]*0Op1[omIk7W/y\u0002L&J5wBxx";
        objectArray[35] = "Lp`\u0010)CPjbL3W@i)]7_Fls\u0010:FJ,rJ2ZP,h\\1S@vt\u0010\bUQmkR9WQ";
        objectArray[36] = "b\u0012~8)\u007fe\u0019yt\u0017*>\u0016z(@}dG.D*-?\u0007 \u007f-&8K";
        objectArray[37] = "c<c%\u000e0|\"q8oJ@\u0000W\f\"I[^~+\u0016cfaa5\u0004~";
        objectArray[38] = "^'zIC\u007f\u0006zb\u0011'w\re{\u0012KEY&$E\u001c\u0012^gw\u0016F-Pd$\u0007'";
        objectArray[39] = "iHy?@l=O048i;\ni#T[iM0t\t\ffKn=A|l\u0017x-8";
        objectArray[40] = "\u0019z='\u001b.\u001d&j!w\"\"v?~\b3\u0012<?~\u0019K\u0013\u007f9?\u000f{Y\u007f9.w";
        objectArray[41] = "HHd&Z]\u0016Os0 K\u001fT]!DY\u001f(:q\u001aJ\u001fZ>:OJr";
        objectArray[42] = ")H\u001b&e3jH],\u00192yA\u0002{Ne'\u0016Z\u0017pd(@V&|-sJ";
        objectArray[43] = "S)T\u001e$s\u0007.\u001d\u0015\\v\u0001kD\u00020DU'\u001bTm\u0013\\*C\u001c%cVvU\f\\z\u0014l\u0018\u001aemPfAe";
        objectArray[44] = "~=u\u000eKUl}'Y-By8Ckv-\u007fx$\u000eV\u0012+|mI-";
        objectArray[45] = "b|u5[xf \"37\u00c1Y}wlNp!12hP";
        objectArray[46] = "\u0016lmY?!\u001c0{IF4K-jG*\u0006\u001fi1\u0019F:T0nL7<\u0019)t -#G5fQ+n^/\nK40B={My)XQ:\u001d!(_!0A78&";
        objectArray[47] = "\u0012@Nz{5AB\nfAe\u0019GQl(i IQ|,\u000f\u0013KYjxu\u0018AWpA";
        objectArray[48] = "\t{\u0012\u000fh3R'\u000e\r\u00029\u0002u\u0013O~.\u0015A\u001fH~\"\tu\t4d&P'CL9|\u000b\u007fr]z8SeKJ>2\n\u001a";
        objectArray[49] = "F@j\u0014b\fB\u001c=\u0012\u000e\u0166}\u0017`\u001fl\u0016\u0001B7\u001d";
        objectArray[50] = "yVL\u001dkDhG\u001d\u0013\u0005@yPm\f\u007fB\u007fP@\ncFpwY\u0000hC\u0014E\u0019]i\u001f%IP\u0006c/\u007f\u0010\u001aP~\u0010+\u0014S\u0017\u0005DfME\u0001tB+T_mk\u001eqEL\u0002|\u0011q\\!";
        objectArray[51] = "x\u0004!\t%(rX7\u0019\\6)T\"\u001c\u000bas\u0004\u007fp7*)]*\u00011g0G";
        objectArray[52] = "b%[\t\u0015Wfy\f\u000fy\u03d0Yw[\u0001AJ b\u0004\u0013A";
        objectArray[53] = "\u0014:c\u000b'S\u0011/\u007f\u001fK\u024atc$\u00072J\u0004ix\u0011\"3Dn~\u00192CN2h\tKS\u0013:!\\4XEh(`vZ\u0014/'[qQ\u0013c\u0019_uC\u000f+y\u000br\n\u0004S'^*\u000f\u0010>\u007f\u00032Wt";
        objectArray[54] = "A&K')hEz\u001c!EHz'\u0010>.sGb\u001f1=";
        objectArray[55] = "Q0<.\u0017T\u00057u%oQ\u0003r,2\u0003cW>sd_4^3+,\u0016DTo=<o";
        objectArray[56] = "\u00192'\u000b+}\u000f3u\u0019K/~:!_:2\u00009z^&\u0003Gg\u007f\u0014z}D<~\bK";
        objectArray[57] = "\u0018Q.mwJ\u0013\u0007|dK[\u0019[#9\u001c\fG\u000bzeKU\u001f_\u007fi4^I\rv";
        objectArray[58] = "r^W'S\u0013)ES\"7\u0010yAW p\u0000\u0010N\u0016v\n\u0015/\u001a\u0012?Mnr^W'S\u0013)ES\"7";
        objectArray[59] = "\u0018(\u0001\"iBM\u007f\u0003@xY\b}\u0004<\u0016\u0007K\"\u0003-d\u0003\u0000w\u0003@/ZHi\\>,\u0001Ium";
        objectArray[60] = "T\u0005d= `XL?7\u00104PA46|\u0006\u0001\fj`,Q\u0002\u0003$*h1V\u0004m!\u0010";
        objectArray[61] = "hg\u0011:\u0004@fdB+e\u00117t\u001952Fm\"GY[\u0001:z\u001cfU\u0002ik";
        objectArray[62] = "\u0004|m;w^W~)'M\u001a\u0001xk-\n\nhq},&]\u0012zw\"<d\u0004|m;w^W~)'M";
        objectArray[63] = "\u0015}\u0006\u0014\te\r#@Mu(p'\u0018\u0012\u00045\u000e$C\u0013\u0018\u0004IzFYDzJ!GEu";
        objectArray[64] = "q\u0016&,\u0012\u0007}_}&\"SuRv'Na#\u0010*}\u001e6s\u0012-}Y\t'\u0016d:\"";
        objectArray[65] = "m.\u001dBS\u001cq$\u0001A,\u00ee\fx\u0001\u0013\u0011\u0014t%[HI%";
        objectArray[66] = "+\u0017\f\u0013%N/K[\u0015I\u022d\u0010E\f\u001bqSiPS\tq";
        objectArray[67] = "\u0017pf`BHLkbe&[\u0011lrvx\\\u0011vv\nM\tN6`5\u0019\r\u0007q\u001b";
        objectArray[68] = "(X?\u00167j(\u0000;\u0015]3 da\u0012 g7\u000b\"\u0012fm";
        Object[] objectArray2 = objectArray;
        objectArray[69] = "*6W\u000f\u001f\u00008~WK|T$8f\u0019\u0006E$>f\b\u0015G$DW\r\u0016\u0006/<EMDQI";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EntitySpeed.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                EntitySpeed.g[n] = clazz = Class.forName(i[n]);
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
        Field field = EntitySpeed.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EntitySpeed.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = EntitySpeed.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = EntitySpeed.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntitySpeed.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntitySpeed.o(clazz3, string2, clazz2)) != null) {
                    EntitySpeed.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntitySpeed.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntitySpeed.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntitySpeed.D(104571352231359L, 0L);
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
        Method method = EntitySpeed.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EntitySpeed.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = EntitySpeed.C(l, l2);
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
                clazz3 = EntitySpeed.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntitySpeed.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntitySpeed.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntitySpeed.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntitySpeed.D(104571352231359L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntitySpeed.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntitySpeed.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntitySpeed.D(104571352231359L, 0L);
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
            if (c == 'p' || c == '\u00ee' || c == '\u00f3' || c == '\u00c4') {
                field = EntitySpeed.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'p' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EntitySpeed.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'v' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EntitySpeed.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/EntitySpeed" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EntitySpeed.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntitySpeed.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

