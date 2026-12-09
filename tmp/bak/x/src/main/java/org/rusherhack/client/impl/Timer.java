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
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.impl.FieldRegistryImpl;
import org.rusherhack.client.impl.ServerStateImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.field479;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Timer
extends ToggleableModule {
    private final BooleanSetting field521;
    public static float invoke99;
    private final NumberSetting<Float> field210;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public String getMetadata() {
        long l = a ^ 0x4FC3E51FEB3BL;
        return String.valueOf(invoke99);
    }

    @Override
    public boolean isListening() {
        return (2 ^ 3) != 0;
    }

    public Timer() {
        super("Timer", "Speeds up the game", ModuleCategory.WORLD);
        long l = a ^ 0x519B17625BEEL;
        long unused0 = 0x58F9E324E65E054CL ^ l;
        long unused1 = 0x1BC79FAE6E1920F1L ^ l;
        Timer module_ADEFEA = this;
        long unused2 = 0x394B12BCB4E0E2ADL ^ l;
        this.field210 = new NumberSetting<Float>("Speed", Float.valueOf(2.0f), Float.valueOf(0.1f), Float.valueOf(10.0f)).incremental(0.1f);
        Timer module_ADEFEA2 = this;
        long unused3 = 0xED936BB4F61E079L ^ l;
        module_ADEFEA.field521 = new BooleanSetting("TPS Sync", (3 & 4) != 0);
        long unused4 = 0x1652A4C2F936D619L ^ l;
        ((FieldRegistryImpl)((Object)Timer.d("\u00f2", (Object)field479.field381, (long)-8019010732090924238L, (long)l))).registerField(this, "speed", (IFieldRegistry$Accessor)((Object)((String)((Object)((IFieldRegistry$Accessor)() -> {
            long l = a ^ 0x55779EE136A4L;
            return Float.valueOf(invoke99);
        })))));
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = this.field210;
        settingArray[2 ^ 3] = this.field521;
        Timer.d("\u00f2", (Object)this, (Object)settingArray, (long)-8019120460029980239L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe(stage=Stage.PRE)
    private void field85(EventRender2D object) {
        block20: {
            boolean bl;
            String[] stringArray;
            block21: {
                Object object2;
                block19: {
                    long l = a ^ 0x5E93BBD7F3D1L;
                    stringArray = FastBreak.field328();
                    Timer module_ADEFEA = object2;
                    object2 = object;
                    object = module_ADEFEA;
                    try {
                        block18: {
                            try {
                                try {
                                    if (stringArray == null) return;
                                    if (Globals.mc.field_1724 == null) break block18;
                                }
                                catch (class_151 class_1512) {
                                    throw Timer.a(class_1512);
                                }
                                if (Globals.mc.field_1687 != null) break block19;
                            }
                            catch (class_151 class_1513) {
                                throw Timer.a(class_1513);
                            }
                        }
                        invoke99 = 1.0f;
                        return;
                    }
                    catch (class_151 class_1514) {
                        throw Timer.a(class_1514);
                    }
                }
                object2 = new EventTimerSpeed(1.0f);
                try {
                    try {
                        try {
                            try {
                                field479.invoke132.post((Event)object2);
                                if (stringArray == null) return;
                                Object object3 = object2;
                                invoke99 = ((EventTimerSpeed)object3).getSpeed();
                                if (((EventTimerSpeed)object3).shouldOverrideTimer()) break block20;
                            }
                            catch (class_151 class_1515) {
                                throw Timer.a(class_1515);
                            }
                            bl = ((ToggleableModule)object).isToggled();
                            if (stringArray == null) break block21;
                        }
                        catch (class_151 class_1516) {
                            throw Timer.a(class_1516);
                        }
                        if (!bl) break block20;
                    }
                    catch (class_151 class_1517) {
                        throw Timer.a(class_1517);
                    }
                    bl = (Boolean)((Timer)object).field521.getValue();
                }
                catch (class_151 class_1518) {
                    throw Timer.a(class_1518);
                }
            }
            try {
                block22: {
                    try {
                        if (!bl) break block22;
                        invoke99 = ServerStateImpl.field482.getTPS() / 20.0f;
                        if (stringArray != null) break block20;
                    }
                    catch (class_151 class_1519) {
                        throw Timer.a(class_1519);
                    }
                }
                invoke99 *= ((Float)((Timer)object).field210.getValue()).floatValue();
            }
            catch (class_151 class_15110) {
                throw Timer.a(class_15110);
            }
        }
        invoke99 = Math.max(invoke99, 0.01f);
    }

    @Override
    public void onDisable() {
        long l = a ^ 0x687FF0D50D09L;
        invoke99 = 1.0f;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2594;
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
                throw new RuntimeException("org/rusherhack/client/impl/Timer", exception);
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
            Timer.c[n2] = Timer.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Timer.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Timer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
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
            case 0 -> 4;
            case 1 -> 19;
            case 2 -> 24;
            case 3 -> 32;
            case 4 -> 20;
            case 5 -> 14;
            case 6 -> 52;
            case 7 -> 7;
            case 8 -> 50;
            case 9 -> 44;
            case 10 -> 23;
            case 11 -> 57;
            case 12 -> 34;
            case 13 -> 0;
            case 14 -> 51;
            case 15 -> 13;
            case 16 -> 43;
            case 17 -> 63;
            case 18 -> 11;
            case 19 -> 35;
            case 20 -> 10;
            case 21 -> 48;
            case 22 -> 42;
            case 23 -> 55;
            case 24 -> 15;
            case 25 -> 60;
            case 26 -> 12;
            case 27 -> 21;
            case 28 -> 41;
            case 29 -> 31;
            case 30 -> 16;
            case 31 -> 45;
            case 32 -> 5;
            case 33 -> 8;
            case 34 -> 2;
            case 35 -> 39;
            case 36 -> 18;
            case 37 -> 61;
            case 38 -> 22;
            case 39 -> 29;
            case 40 -> 62;
            case 41 -> 46;
            case 42 -> 47;
            case 43 -> 27;
            case 44 -> 3;
            case 45 -> 33;
            case 46 -> 17;
            case 47 -> 38;
            case 48 -> 30;
            case 49 -> 40;
            case 50 -> 9;
            case 51 -> 28;
            case 52 -> 1;
            case 53 -> 25;
            case 54 -> 54;
            case 55 -> 59;
            case 56 -> 36;
            case 57 -> 53;
            case 58 -> 37;
            case 59 -> 6;
            case 60 -> 56;
            case 61 -> 58;
            case 62 -> 49;
            default -> 26;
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
        Timer.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "B:?5?,^ =i%8N#vx!0H&,5$4]$v\u056a";
        objectArray[1] = Float.TYPE;
        Timer.g[1] = "java/lang/Float";
        objectArray[2] = "2TqjJ49[`%7,*\\il";
        objectArray[3] = "|=\\~T\u0019`'^\"N\rp$\u00153J\u0005v!O~O\u0001c#\u0015\u01c0";
        objectArray[4] = "\u001cR|b$Nirwm5\u0001\u0014jdj<H|";
        objectArray[5] = "WH:Bl\u0003KR8\u001ev\u0017[Qs\u000fq\u0004]\u0014.\tj\u0002QT:BP\u0003UX8\u001eM\u0013LN4\u0002y";
        objectArray[6] = "`\u001fI2G\f|\u0005Kn]\u0018l\u0006\u0000\u007fZ\u000bjCKjP\u0017{CkjP\u0017{/[o";
        objectArray[7] = "4W@S'B(MB\u000f=V8N\t\u001e:E>\u000bB\u000b0Y/\u000bS\u0004%Ru`Q\u0018;C";
        objectArray[8] = Void.TYPE;
        Timer.g[8] = "java/lang/Void";
        objectArray[9] = "zV\u000e[8\u0000zV\u0019\u00074\u000f`\u001d\u0019\u00194\u001aglK@d";
        objectArray[10] = "5hX\u001e8f5hOB4i/#O\\4|(R\u001f\u0001e";
        objectArray[11] = "-5{zT(-5l&X'7~l8X20\u000f8`\u000f";
        objectArray[12] = "w\r,z\u0012[k\u0017.&\bO{\u0014e7\u000f\\}Q81\u0014Zq\u0011,z3Kl\u000b\":\u0007";
        objectArray[13] = "br\t'97i}\u0018hX9bv\u001c2";
        objectArray[14] = "v@>y_ljZ<%ExzYw4Ap|\\-yLip\u001c*.^m|_w\u001e~|kD<%~mxF<";
        objectArray[15] = "\u0000tCxb<\u001cnA$x(\fm\n5| \nhPxq9\u0006(A u'\u001bu\n5| \nhPxU?\nhP\u0002y$\ntw&u,\u000b";
        objectArray[16] = "(w:\u0001W\u001e#x+N4\u00136~";
        objectArray[17] = "q\u0014\u0013Feeq\u0014\u0004\u001aijk_\u0004\u0004i\u007fl.Q[0";
        objectArray[18] = "\u001b<0Oz~\u00103!\u0000\u0016}\u001e1#O:";
        objectArray[19] = Boolean.TYPE;
        Timer.g[19] = "java/lang/Boolean";
        objectArray[20] = "\"XEBux>BG\u001eol.A\f\u000fkd(DVBn`=F\f\u0253";
        objectArray[21] = "+\u0011\u0013x!\u000e7\u000b\u0011$;\u001a'\bZ5?\u0012!\r\u0000x2\u000b-M\u001232\u000f1\u0011\u0011x>\u0014 \u0016\u00183}/+\u0004\u0013:6\u001a&\u000f\u0011\u001b<\u001f1\u000f\u0011";
        objectArray[22] = "uHJk|Z~G[$\u0014ZpHH";
        objectArray[23] = "\u0012\u0004e\fzO\u000e\u001egP`[\u001e\u001d,AdS\u0018\u0018v\fiJ\u0014XENgX\u001c\u001aq";
        objectArray[24] = "\rp6\u00031P\u0011j4_+D\u0001i\u007fN,W\u0007,\"H7Q\u000bl6\u0003\u0001J\rn4L-v\u0007v%D-B";
        objectArray[25] = ":B#\u000fNM&X!STY6[jBPQ0^0\u000f\u0463";
        objectArray[26] = "X\u0001\u0005\u001e\u00103D\u001b\u0007B\n'T\u0018LS\u000e/R\u001d\u0016\u001e\u000b+G\u001fL\u0198";
        objectArray[27] = "0\u0013,=I;,\t.aS/<\nepW':\u000f?=Z>6O8jH::\feZ}':\r/A^)6\u0012?aBj\u001e\u0002(vH=0\u0013";
        objectArray[28] = "*o\u001d%\u0017=6u\u001fy\r)&vTh\t! s\u000e%\u00048,3\u000fbK?,s\u001ed\u0012f&r\u0014\u007f\u00000139d\u000b< e\u000eJ\u0006<,r\u0014";
        objectArray[29] = "\u001anR7db\u0006tPk~v\u0016w\u001bzye\u00102@m\u007f{\u00062c|dd\u001cs[";
        objectArray[30] = ":{?O;E&a=\u0013!Q6bv\u0002%Y0g,O(@<'>\u0004(D {=O$_1|4\u0004g}:m-\r,s4}=\u0006&B,";
        objectArray[31] = Double.TYPE;
        Timer.g[31] = "java/lang/Double";
        objectArray[32] = "~\fE3\nMb\u0016Go\u0010Yr\u0015\f~\u0014Qt\u0010V3\u0019HxPDx\u0019Ld\fG3\u0015Wu\u000bNxVu~\u001aWq\u001d";
        objectArray[33] = "\u0001Yt\f.S(`h\u0016,\u000f2tx\u0015g\u001e5g~P:\u0018.ar\u0010.S\tpo\n \u0013=.";
        objectArray[34] = "b\u00116H\\p:\u0018\"p\u01de\f0\t\u007f\u000fB2a\u0001w\u001b";
        objectArray[35] = "d*'}NC;!pzw\u0007?3a\u0004J\u0013:8q5\u0018C2:\u001d:J\u001f'pwx\u0013O9H";
        objectArray[36] = "`\u000e\u0018\u0005dZ8\u0007\f=v&7\u0010\fOrOpU[V\u001f\u0018u\u0000\u0012Pv_0W\u000b=";
        objectArray[37] = "Vl\u0002/\b\u001c\r}\nh4\u000e\bb\u0005<cYV5]P\u000b\u0010Vo\u001c H\r\n0";
        objectArray[38] = "\u0012\u0000}\u0001,\bE\\rC\u0010\u0017O\u001e@\u001at\u0005Ob/MiC_\u0013d\b*\u0004\"";
        objectArray[39] = "7hd^\u001a~`{ ^c ke\u0002o8O?(<J\b=}b9Ec";
        objectArray[40] = "_6I7\u0006\u0005\u0007?]\u000f\u040dy\u000feSr\u0016\u000bM/V}";
        objectArray[41] = "\u0010\t\f.=*J\u000f\u001f&A2@\u0012\u001f1\u0006\")OS><'[\r\u0019;3L\u0010\t\f.=*J\u000f\u001f&A";
        objectArray[42] = "34{.n=h%siR/m:|=\u0005x2g'Q9+i1%.=0s3";
        objectArray[43] = "^{Kh\u0003\u0017\nw\u0017<|FRbB:\u0015JklB*\u0011,YlK%\u001fI\\f\u0019n|";
        objectArray[44] = "M\u0003\u001c?rtJZ\u0014!\u0014\u0422 TO0r/\u001dS\u00168l";
        objectArray[45] = "!8.\tC\u0017&)1\u0004{\u000f)+>N\u0007\u0018>\u001f2I\u0007\u0014\"+$5\u001d\u0019;}$[\u001f\t8~_\u000bF\u0015;|5I\u001fE%D";
        objectArray[46] = "r\bE1Kpj\rN='\u0552\u0012UUn^-.\n^9Y";
        objectArray[47] = "_h9n)\u0019Gm2bE\u01e1?hw`;\rM2-wy}";
        objectArray[48] = "\u0007\u001bMe\u0015&]AZ'e.\u000bHG`\u00199\u001ciGv\u00018f\u0016\u0018b^)\u0017]]!\u0019T_XHi\u00192\u0005^[ae5\u001aYHv\u00062\u001fC\u001d\u001b[i\u0006X\u001eq\u00190VF&";
        objectArray[49] = "`l\u0004XPod1G\u00132\u02acZ5\u0002\u0006O(7hG\u001bL\u0014";
        objectArray[50] = ":4,0oS:t!7T\u0012=,-4\u0013\u0002Tqa;)\u0007&3+>&l:4,0oS:t!7T";
        objectArray[51] = "w\u000b^zP|#\u0007\u0002./9u\u0011N(h)\u001c\u0019Z(]$y\u001cPz\u0016Gw\u000b^zP|#\u0007\u0002./";
        objectArray[52] = "d#\u0002\u0005!\u0006:3WJY\u0016\u0006dA\u001b+F`>G\b#:?\"P\u0007%\\e$C\u000fY";
        objectArray[53] = "\u001a\u0013\u0001u{w\u001c\u0013\u0001|Ka\u001e\u000e#m&c\u001frA$)s\u0018\u0000\u0003n,|s";
        objectArray[54] = "O3r3D\u001e\\`i{#\u0002,drdQRJ>twY.\u0015\"cx_HO$pp#";
        objectArray[55] = "0G\u0001\u001e?r%\u0018\u0019\u0003\u0004p3U{V5w'N\t\u0014\u007fr(%B^fh1W\u0000\u0014cgZ\u001cJ\ry~(^\u0000\bv\u0015";
        objectArray[56] = "l,m:8\u000b?1lqQ=H\u0007HOQ\u0001~<5j8Rc=~";
        objectArray[57] = "4i{CQ`easW4?ix0QQ3io#X4:lo+DDb7rv<\u000f$>l/\u0002^,6xJ";
        objectArray[58] = "6{,\u0018B}ci'\r&{ Z*\u001aI~6jM\u0019Ow)e(\u001cE%b\u0006";
        objectArray[59] = "F~\rX\u0015NF>\u0000_.\u001fLe\u0018Mp\u0018L\u007f\u001c1\u0017@J\u007f\u001aCU\nOpq";
        objectArray[60] = "\u007f\\oB!\u0017oZw\u001f\u001e\u0010{d/G}\n,\u0018tVuM";
        objectArray[61] = "KZ_C\u001b\u000bS_TOw\u03a7+[LT\u0012\u0003OCI_\u001e";
        objectArray[62] = "rSn$\u0006\t*Zz\u001c\u04c7utL|yD\nt\u000e,%";
        Object[] objectArray2 = objectArray;
        objectArray[63] = "rY\u000f\u0011F&tY\u000f\u0018v${_\u000b\u0015\u001a\u0018eU\f\u000b\u00173vd\u0017\u0014\u001b%\u001bT\u001f\u001c\u0004<~Q\u0015NO_";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Timer.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                Timer.f[n] = clazz = Class.forName(g[n]);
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
        Field field = Timer.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Timer.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Timer.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Timer.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Timer.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Timer.o(clazz3, string2, clazz2)) != null) {
                    Timer.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Timer.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Timer.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Timer.D(933012140462309L, 0L);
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
        Method method = Timer.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Timer.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Timer.C(l, l2);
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
                clazz3 = Timer.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Timer.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Timer.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Timer.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Timer.D(933012140462309L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Timer.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Timer.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Timer.D(933012140462309L, 0L);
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
            if (c == 'H' || c == '\u00da' || c == 'Q' || c == '\u00df') {
                field = Timer.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00da' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Timer.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Timer.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Timer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Timer.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Timer.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

