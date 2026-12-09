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
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.impl.WindowManagerImpl;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl3;
import org.rusherhack.client.impl.ResizeableWindowImpl3;
import org.rusherhack.client.impl.ThemeManagerImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.field479;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Windows
extends ToggleableModule {
    public static Windows string42;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long f;
    private static final Object[] g;
    private static final String[] i;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onEnable() {
        block4: {
            Windows module_D18B59;
            block5: {
                long l = a ^ 0x72A60B0C910AL;
                module_D18B59 = this;
                Setting[] settingArray = Rusherhack$6.invoke63();
                RusherhackImpl3 c_0DF0B1 = ((ThemeManagerImpl)((Object)Windows.d("H", (Object)field479.field381, (long)-4360356486579229442L, (long)l))).decode7();
                c_0DF0B1.field328(Globals.mc.field_1755);
                Globals.mc.method_1507(c_0DF0B1);
                Setting[] settingArray2 = settingArray;
                try {
                    try {
                        if (settingArray2 == null) break block4;
                        if (ResizeableWindowImpl3.decode5.isHidden()) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Windows.a(class_1512);
                    }
                    ((WindowManagerImpl)((Object)Windows.d("H", (Object)field479.field381, (long)-4363298803971542531L, (long)l))).moveToTop(ResizeableWindowImpl3.decode5);
                }
                catch (class_151 class_1513) {
                    throw Windows.a(class_1513);
                }
            }
            module_D18B59.toggle();
        }
    }

    public Windows() {
        super("Windows", "Opens the rusherhack window manager", ModuleCategory.CLIENT);
        long l = a ^ 0x1A66381B3FBEL;
        Windows module_D18B59 = this;
        long unused0 = 0x6F6D3D43C519A230L ^ l;
        long unused1 = 0x54EEB633EC87599BL ^ l;
        string42 = module_D18B59;
        ((BindManagerBase)((Object)Windows.d("H", (Object)field479.field381, (long)7909902584452264714L, (long)l))).setBind(this, (IKey)((Object)((IBindable)((Object)new KeyboardKey((int)f)))));
        module_D18B59.setNotify((2 & 5) != 0);
    }

    @Override
    public boolean reset() {
        long l = a ^ 0x6A062DF381F2L;
        ((WindowManagerImpl)((Object)Windows.d("H", (Object)field479.field381, (long)-3203631107826474747L, (long)l))).getFeatures().forEach(Window::reset);
        return super.reset();
    }

    @Override
    public boolean isListening() {
        return (4 ^ 5) != 0;
    }

    @Override
    public AbstractCommand createCommand() {
        AbstractCommand abstractCommand;
        block5: {
            long l = a ^ 0x1A3265D61001L;
            Windows module_D18B59 = iterator;
            AbstractCommand abstractCommand2 = super.createCommand();
            Iterator<Window> iterator = ((WindowManagerImpl)((Object)Windows.d("H", (Object)field479.field381, (long)4789888607080493302L, (long)l))).getFeatures().iterator();
            Setting[] settingArray = Rusherhack$6.invoke63();
            while (true) {
                AbstractCommand abstractCommand3;
                AbstractCommand abstractCommand4;
                block6: {
                    if (!iterator.hasNext()) break;
                    abstractCommand = ((Window)iterator.next()).createCommand();
                    try {
                        try {
                            if (settingArray == null) break block5;
                            if (settingArray == null) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw Windows.a(class_1512);
                        }
                        if (abstractCommand == null) continue;
                    }
                    catch (class_151 class_1513) {
                        throw Windows.a(class_1513);
                    }
                    abstractCommand4 = abstractCommand2;
                }
                abstractCommand4.registerSubCommand(abstractCommand3);
                if (settingArray == null) break;
            }
            abstractCommand = abstractCommand2;
        }
        return abstractCommand;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(8477281131650664207L, 8040559917281535994L, MethodHandles.lookup().lookupClass()).a(129906116140971L);
        g = new Object[54];
        i = new String[54];
        Windows.b();
        e = new HashMap(13);
        long l = a ^ 0x53E86503C1CAL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "H\u00f2\u0016B$\u001d\n|\r!\u00f7\u001d\u00ad\u00af\u00b1\u001d\u00ab9G\u0080\u00c7\u00d3\t\u00aa\u0090\u00a9c\u0085dQ\u00c5\u00c9\u00a8\u0094\u0016\u00e3\u00a5\u00bd\u00d0$I\u00c5z\u008da}\u00bdy\"\u00de\u0018\u00b3\u008f\u0081\u00cd\u00d6\u0010D\u0003\f\u00a8d\u00f0\u00eat\u0013j*\u00d4;\f\u008f\u00ce";
        int n2 = "H\u00f2\u0016B$\u001d\n|\r!\u00f7\u001d\u00ad\u00af\u00b1\u001d\u00ab9G\u0080\u00c7\u00d3\t\u00aa\u0090\u00a9c\u0085dQ\u00c5\u00c9\u00a8\u0094\u0016\u00e3\u00a5\u00bd\u00d0$I\u00c5z\u008da}\u00bdy\"\u00de\u0018\u00b3\u008f\u0081\u00cd\u00d6\u0010D\u0003\f\u00a8d\u00f0\u00eat\u0013j*\u00d4;\f\u008f\u00ce".length();
        int n3 = 56;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Windows.a(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        b = stringArray;
        c = new String[2];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n6 = 1;
        while (true) {
            if (n6 >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l2 = 7110305391597879580L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                f = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                break;
            }
            byArray5 = byArray5;
            byArray5[n6] = (byte)(l << n6 * 8 >>> 56);
            ++n6;
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2CA7;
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
                throw new RuntimeException("org/rusherhack/client/impl/Windows", exception);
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
            Windows.c[n2] = Windows.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Windows.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Windows" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 46;
            case 1 -> 35;
            case 2 -> 39;
            case 3 -> 47;
            case 4 -> 58;
            case 5 -> 51;
            case 6 -> 61;
            case 7 -> 43;
            case 8 -> 9;
            case 9 -> 60;
            case 10 -> 41;
            case 11 -> 28;
            case 12 -> 50;
            case 13 -> 16;
            case 14 -> 23;
            case 15 -> 1;
            case 16 -> 15;
            case 17 -> 2;
            case 18 -> 13;
            case 19 -> 48;
            case 20 -> 40;
            case 21 -> 24;
            case 22 -> 30;
            case 23 -> 44;
            case 24 -> 12;
            case 25 -> 49;
            case 26 -> 42;
            case 27 -> 53;
            case 28 -> 10;
            case 29 -> 11;
            case 30 -> 32;
            case 31 -> 27;
            case 32 -> 6;
            case 33 -> 59;
            case 34 -> 33;
            case 35 -> 3;
            case 36 -> 52;
            case 37 -> 62;
            case 38 -> 17;
            case 39 -> 54;
            case 40 -> 7;
            case 41 -> 8;
            case 42 -> 5;
            case 43 -> 57;
            case 44 -> 22;
            case 45 -> 29;
            case 46 -> 25;
            case 47 -> 4;
            case 48 -> 36;
            case 49 -> 18;
            case 50 -> 14;
            case 51 -> 26;
            case 52 -> 56;
            case 53 -> 34;
            case 54 -> 21;
            case 55 -> 20;
            case 56 -> 0;
            case 57 -> 38;
            case 58 -> 63;
            case 59 -> 31;
            case 60 -> 37;
            case 61 -> 45;
            case 62 -> 19;
            default -> 55;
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
        Windows.i[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] = "R}%j+5Ng'61!^dl'5)Xa6j80T!$!84H}'j.)Sk-3w\u0017Ta&+.";
        objectArray[1] = "M+\u0007g\fDQ1\u0005;\u0016PA2N*\u0011CGw\u0003&\u0013\\C7\u0004g?SQ-\u0012(\u001dEa6\r$\u001f_F";
        objectArray[2] = Void.TYPE;
        Windows.i[2] = "java/lang/Void";
        objectArray[3] = "\u0013\fAA\u0019q\u000f\u0016C\u001d\u0003e\u001f\u0015\b\f\u0007m\u0019\u0010RA\u0002i\f\u0012\b\u0236";
        objectArray[4] = "Fw\fX*\u001aoN\u0010B(FuZ\u0000AcWrI\u0006\u0004>QiO\nD*\u001aN^\u0017^$Zz\u0000";
        objectArray[5] = "C\u0016\u0000&\f\u000e]\u001e\u001aik\u000fL\u0005\u00173M\t";
        objectArray[6] = "\u0007)Py>6\f&A6_8\u0007-El";
        objectArray[7] = "^\u0005{~g@B\u001fy\"}TR\u001c23y\\T\u0019h~|XA\u001b2\u01a1";
        objectArray[8] = "?5RYq|4:C\u0016\u0016d0&EZ3u";
        objectArray[9] = "XC\u0003\u0004zDDY\u0001X`PTZJIdXR_\u0010\u0004\u0457";
        objectArray[10] = Boolean.TYPE;
        Windows.i[10] = "java/lang/Boolean";
        objectArray[11] = "Xz2Y.kD`0\u00054\u007fTc{\u00140wRf!Y5sGd{\u042f";
        objectArray[12] = "~X\u0017~<-~X\u0000\"0\"d\u0013\u0000<07cbRe`";
        objectArray[13] = "Gq2_Uj[k0\u0003O~Kh{\u0012KvMm!_FoA-3\u0014Fk]q0_JpLv9\u0014\tRGg \u001dB\\Iw0\u0016HmQ";
        objectArray[14] = "m\u0013Yp$)q\t[,>=a\n\u0010=9.gO\\788,#W02\u0011c\u000f_93.@\u0000M;";
        objectArray[15] = "e1!\\Uyy+#\u0000Omi(h\u0011H~om$\u001bIh$\n\u0004\u001bIhk!*\u0017";
        objectArray[16] = "\u0010 (AU\u0004\f:*\u001dO\u0010\u001c9a\fH\u0003\u001a|-\u0006I\u0015Q9*\u0016\t8476";
        objectArray[17] = "\u0013</\u0004]o\u000f&-XG{\u001f%fICs\u0019 <\u0004Nj\u0015`.ONn\t<-\u0004Bu\u0018;$O\u0001W\u0013*=FJ";
        objectArray[18] = "ME<[\\GQ_>\u0007FSA\\u\u0016B[GY/[G_R[u\u0175";
        objectArray[19] = "\u001b%]_*3\u0007?_\u00030'\u0017<\u0014\u00124/\u00119N_1+\u0004;\u0014\u04d1";
        objectArray[20] = "?1S:O\t#+QfU\u001d3(\u001awQ\u00155-@:\\\f9mRq\\\b%1Q:P\u001346Xq\u0013(?$SxX\u001d2/QYR\u0018%/Q";
        objectArray[21] = "CR\u00113Xm_H\u0013oByOKX~FqIN\u00023Cu\\LX\u010e";
        objectArray[22] = "\u001cSG\u0014\u0013\f\u001cSPH\u001f\u0003\u0006\u0018PV\u001f\u0016\u0001i\u0007\tI";
        objectArray[23] = "VA5=H\bVA\"aD\u0007L\n\"\u007fD\u0012K{r\"\u0015";
        objectArray[24] = "9\u001aH+\u000b&%\u0000Jw\u001125\u0003\u0001f\u0015:3\u0006[+\u0010>&\u0004\u0001\u03d6";
        objectArray[25] = "\u0013\u0002t0z\u001a\u000f\u0018vl`\u000e\u001f\u001b=}d\u0006\u0019\u001eg0a\u0002\f\u001c=\u0364";
        objectArray[26] = "Xh|$']Dr~x=ITq5i9ARto$4X^4\\f:JVvh";
        objectArray[27] = " >VVf\u0011>6L\u0019.\u0011$<T^'\nd\u001cOY;\u0011':R";
        objectArray[28] = "Ax\rjj^AjH\u000e?H\u0015{Mc\u001fU\u001dwXh82AxU7-C\u0004|MbT";
        objectArray[29] = "0zhL\u001eda};Pyxj>9p\u001eAj8T\u0015\u0013!i~8\u0015\u0001d\ry4@\u001dpr!,JE\u001d";
        objectArray[30] = "TK}Ja3A\u000b!M\u001b(P\b\rT}?=\u001d>O&!\u0000\u00185\r`SW\r'R \"D\r}\\\u001bj]\u0018#Xd2E\u0012{5";
        objectArray[31] = "\u001fK?\b,\u0018OC&RM\u055c!\u0016-\n/\n\u0019E%\n3c";
        objectArray[32] = "Y]GE--\u001cY_\u0010T&\rXB\u0007(1\u001al^\u0016\u001f;\u0005RJ\u001a8\\Y]GE--\u001cY_\u0010Te\u0000[G\u0011+=\u0018Q\u001f|";
        objectArray[33] = "!x\"j\u0015Z$r':d\u0010'5\u001ff\u0018\n$8Y>\u000b\u0010sq$n\u001bTqI`a\b\u000f'68y\u0002WJ";
        objectArray[34] = "p<o\u0002D(!=6\\x\u02caJd\"^\b4%2-W\u0012I";
        objectArray[35] = "sMjf\u0002\u0000?\u001b:rp\u0018\"\u0006x\u0000LN>\u0015`eI\u0003qM\u0004";
        objectArray[36] = "`i\u0007;\u001fh1nT'x~0/u6\u0011m )V x,:mGb\u001d-c?\u0000[";
        objectArray[37] = "\u0010!\u0012=.\u001b@)\u000bgO\u0171.-Cg/\u0007W|D43`";
        objectArray[38] = "<fbG'W=?0\u0000\u001eS}l&RbU{\u0001`\u0000pTs\u007f,V @\u0001";
        objectArray[39] = "\n\"\u007fRp6\\%|RM\u02bfg/~\u0002qz\u001d($Dr\u0007^!qX x\u00069{\u0000M";
        objectArray[40] = "8[s\fN?9\u0002!Kw4bF\u0000\u0019\u001c:\u0005^|\u0012\u001b<jZ*AJZ<\\!\u0014\u001a%dD+Lw";
        objectArray[41] = "'\r\u0019\b\u0004y'\u001f\\l[n^\u0006I\u0000Ws\u001eXJ\u0017\u0003-c\bZS\u0001\u0015";
        objectArray[42] = "\u001eL\u0016m].R\u001aFy/0K\f>f_,\"H\u0017p\u0016h_\u0018\u00074\u0014P";
        objectArray[43] = "\u0002\u007f2A@BRw+\u001b!\u04d0<\"aK[H\u0007$<BN9";
        objectArray[44] = "&WCF\u000fK5ZJ\tl\u019dIE\\U\u001dO.VQ\\R";
        objectArray[45] = "\u001eS`Kk\u001b\u001a[eN\u001a\u0018\u0010\\;GMON\fb+t\u0015O\r\"QsO\t\u000e";
        objectArray[46] = "z2'5\u0001o):')h\u03c9\u0016+1fX*(t?%\u0005W";
        objectArray[47] = "P\u001a\u0002\u0004\u0006~\f\u0001\u0017\bl\n%< 30AP\u001a\u0002\u0004\u0006~\f\u0001\u0017\b";
        objectArray[48] = "Su(\u00101g\u0011\"5\n\u000f\u01b4c|s\u000bv4\u000e>$\u0016l";
        objectArray[49] = "XQ\u0012\u0016\u0016dMZ\u0018\u0001(%R^\f\u0017EY\fQ\u000f\u0017E&TI\u0005O(";
        objectArray[50] = ";\nx\u001b[\r?\u0002}\u001e*\u00059\u0014'\u001cF7mU\u007fD*\u000e7V{\u0006P\tm\u0010x{\u0013\u00008\f*\u0004K\u00182TG";
        objectArray[51] = "N\u001c'{N\u001e\fK:ap\u001a~\u0015\"9\r\u001a\u0012O'd\u0000sNB~\u007f\u0019\u001f\u0014G#rp";
        objectArray[52] = "zI\u0014]\u001dK*A\r\u0007|\u03f8DFNP\u001aQ?\u0016FI@";
        Object[] objectArray2 = objectArray;
        objectArray[53] = "?(iE\u001b\u001d:qe]*\u00065\u0013fA\u0015\u0003/~bI\u0010\u0006";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Windows.C(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                Windows.g[n] = clazz = Class.forName(i[n]);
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
        Field field = Windows.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Windows.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Windows.C(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = Windows.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Windows.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Windows.o(clazz3, string2, clazz2)) != null) {
                    Windows.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Windows.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Windows.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Windows.D(431517929986299L, 0L);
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
        Method method = Windows.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Windows.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Windows.C(l, l2);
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
                clazz3 = Windows.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Windows.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Windows.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Windows.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Windows.D(431517929986299L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Windows.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Windows.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Windows.D(431517929986299L, 0L);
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
            if (c == 'z' || c == '\u00a5' || c == '\u00e1' || c == 'r') {
                field = Windows.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'z' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Windows.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'H' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Windows.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Windows" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Windows.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Windows.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

