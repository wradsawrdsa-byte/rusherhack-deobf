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
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$214;
import org.rusherhack.client.impl.Rusherhack$261;
import org.rusherhack.client.impl.ExtraChest;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public abstract class Rusherhack$102
implements EventListener {
    public final Timer field427;
    public final /* synthetic */ ExtraChest field216;
    private final ListSetting<class_1792> string99;
    private final NumberSetting<Integer> field117;
    private final EnumSetting<Rusherhack$214> field624;
    private final ListSetting<class_1792> field34;
    private final Rusherhack$261 field406;
    private static final long b = RusherhackImpl47.a(-7269238372624523398L, 8352237031862628817L, MethodHandles.lookup().lookupClass()).a(157322333985705L);
    private static final Object[] d = new Object[66];
    private static final String[] e = new String[66];

    private boolean field620() {
        long l = b ^ 0x3F6616975740L;
        return this.field216.field339.equals((Object)this.field406);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field328(EventUpdate object) {
        block14: {
            block13: {
                int n;
                block12: {
                    block10: {
                        long l = b ^ 0x48BAEC91CB78L;
                        Rusherhack$102 c_900602 = object2;
                        Object object2 = object;
                        object = c_900602;
                        object2 = ContainerUtils.getContainerMenu();
                        n = RusherhackImpl33.field535();
                        try {
                            ExtraChest module_8EDE0D;
                            block11: {
                                try {
                                    try {
                                        module_8EDE0D = ((Rusherhack$102)object).field216;
                                        if (n == 0) break block10;
                                        if (!module_8EDE0D.field386(Globals.mc.field_1755)) break block11;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Rusherhack$102.b(class_1512);
                                    }
                                    if (object2 != null) break block12;
                                }
                                catch (class_151 class_1513) {
                                    throw Rusherhack$102.b(class_1513);
                                }
                            }
                            module_8EDE0D = ((Rusherhack$102)object).field216;
                        }
                        catch (class_151 class_1514) {
                            throw Rusherhack$102.b(class_1514);
                        }
                    }
                    module_8EDE0D.field339 = Rusherhack$261.OFF;
                    return;
                }
                try {
                    Object object3;
                    try {
                        Object object4 = object;
                        object3 = object4;
                        ((Rusherhack$102)object4).field539((class_1703)object2);
                        if (n == 0) break block13;
                        if (!((Rusherhack$102)object3).field427.ticksPassed((Integer)((Rusherhack$102)object).field117.getValue())) break block14;
                    }
                    catch (class_151 class_1515) {
                        throw Rusherhack$102.b(class_1515);
                    }
                    object3 = object;
                }
                catch (class_151 class_1516) {
                    throw Rusherhack$102.b(class_1516);
                }
            }
            ((Rusherhack$102)object3).field216.field339 = Rusherhack$261.OFF;
        }
    }

    @Override
    public boolean isListening() {
        boolean bl;
        block14: {
            block15: {
                boolean bl2;
                block16: {
                    long l = b ^ 0x609CDCCBC0E9L;
                    int n = RusherhackImpl33.field192();
                    try {
                        block17: {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                bl = this.field216.isListening();
                                                if (n != 0) break block14;
                                                if (bl) {
                                                }
                                                break block15;
                                            }
                                            catch (class_151 class_1512) {
                                                throw Rusherhack$102.b(class_1512);
                                            }
                                            bl2 = ((Rusherhack$261)((Object)this.field216.field25.getValue())).equals((Object)this.field406);
                                            if (n != 0) break block16;
                                        }
                                        catch (class_151 class_1513) {
                                            throw Rusherhack$102.b(class_1513);
                                        }
                                        if (!bl2) {
                                        }
                                        break block17;
                                    }
                                    catch (class_151 class_1514) {
                                        throw Rusherhack$102.b(class_1514);
                                    }
                                    bl = this.field620();
                                    if (n != 0) break block14;
                                }
                                catch (class_151 class_1515) {
                                    throw Rusherhack$102.b(class_1515);
                                }
                                if (!bl) break block15;
                            }
                            catch (class_151 class_1516) {
                                throw Rusherhack$102.b(class_1516);
                            }
                        }
                        bl2 = true;
                    }
                    catch (class_151 class_1517) {
                        throw Rusherhack$102.b(class_1517);
                    }
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    public abstract void field539(class_1703 var1);

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public Rusherhack$102(ExtraChest module_8EDE0D, Rusherhack$261 enum_B10162, EnumSetting enumSetting, ListSetting listSetting, ListSetting listSetting2, NumberSetting object) {
        Rusherhack$102 c_900602 = object2;
        Object object2 = object;
        Object object3 = object = c_900602;
        Object object4 = object;
        ((Rusherhack$102)object).field216 = module_8EDE0D;
        object();
        Object object5 = object;
        ((Rusherhack$102)object).field427 = new Timer();
        ((Rusherhack$102)object).field406 = enum_B10162;
        ((Rusherhack$102)object4).field624 = enumSetting;
        ((Rusherhack$102)object4).field34 = listSetting;
        ((Rusherhack$102)object3).string99 = listSetting2;
        ((Rusherhack$102)object3).field117 = object2;
    }

    public boolean invoke87(class_1799 object) {
        int n;
        block78: {
            block79: {
                int n2;
                int n3;
                int n4;
                block76: {
                    block77: {
                        int n5;
                        Object object3;
                        block74: {
                            block75: {
                                block69: {
                                    block70: {
                                        block71: {
                                            Object object2;
                                            block73: {
                                                block72: {
                                                    block67: {
                                                        block68: {
                                                            long l = b ^ 0x7B8BF950D575L;
                                                            n4 = RusherhackImpl33.field192();
                                                            Rusherhack$102 c_900602 = object3;
                                                            object3 = object;
                                                            object = c_900602;
                                                            try {
                                                                try {
                                                                    n5 = ((class_1799)object3).method_7960();
                                                                    if (n4 != 0) break block67;
                                                                    if (n5 != 0) {
                                                                    }
                                                                    break block68;
                                                                }
                                                                catch (class_151 class_1512) {
                                                                    throw Rusherhack$102.b(class_1512);
                                                                }
                                                                return (3 & 4) != 0;
                                                            }
                                                            catch (class_151 class_1513) {
                                                                throw Rusherhack$102.b(class_1513);
                                                            }
                                                        }
                                                        n5 = ((Rusherhack$102)object).field620();
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    if (n4 != 0) break block69;
                                                                                                    if (n5 != 0) {
                                                                                                    }
                                                                                                    break block70;
                                                                                                }
                                                                                                catch (class_151 class_1514) {
                                                                                                    throw Rusherhack$102.b(class_1514);
                                                                                                }
                                                                                                n5 = ((Boolean)((Rusherhack$102)object).field216.field480.getValue()).booleanValue();
                                                                                                if (n4 != 0) break block71;
                                                                                            }
                                                                                            catch (class_151 class_1515) {
                                                                                                throw Rusherhack$102.b(class_1515);
                                                                                            }
                                                                                            if (n5 != 0) {
                                                                                            }
                                                                                            break block72;
                                                                                        }
                                                                                        catch (class_151 class_1516) {
                                                                                            throw Rusherhack$102.b(class_1516);
                                                                                        }
                                                                                        n5 = ((Boolean)((Rusherhack$102)object).field216.field346.getValue()).booleanValue() ? 1 : 0;
                                                                                        if (n4 != 0) break block71;
                                                                                    }
                                                                                    catch (class_151 class_1517) {
                                                                                        throw Rusherhack$102.b(class_1517);
                                                                                    }
                                                                                    if (n5 != 0) {
                                                                                    }
                                                                                    break block72;
                                                                                }
                                                                                catch (class_151 class_1518) {
                                                                                    throw Rusherhack$102.b(class_1518);
                                                                                }
                                                                                object2 = ((Rusherhack$102)object).field216.field164;
                                                                                if (n4 != 0) break block73;
                                                                            }
                                                                            catch (class_151 class_1519) {
                                                                                throw Rusherhack$102.b(class_1519);
                                                                            }
                                                                            if (object2 != null) {
                                                                            }
                                                                            break block72;
                                                                        }
                                                                        catch (class_151 class_15110) {
                                                                            throw Rusherhack$102.b(class_15110);
                                                                        }
                                                                        n5 = ((Rusherhack$102)object).field216.field164.method_1882().isBlank() ? 1 : 0;
                                                                        if (n4 != 0) break block71;
                                                                    }
                                                                    catch (class_151 class_15111) {
                                                                        throw Rusherhack$102.b(class_15111);
                                                                    }
                                                                    if (n5 == 0) {
                                                                    }
                                                                    break block72;
                                                                }
                                                                catch (class_151 class_15112) {
                                                                    throw Rusherhack$102.b(class_15112);
                                                                }
                                                                n5 = ((Rusherhack$102)object).field216.field521((class_1799)object3) ? 1 : 0;
                                                                if (n4 != 0) break block71;
                                                            }
                                                            catch (class_151 class_15113) {
                                                                throw Rusherhack$102.b(class_15113);
                                                            }
                                                            if (n5 == 0) {
                                                            }
                                                            break block72;
                                                        }
                                                        catch (class_151 class_15114) {
                                                            throw Rusherhack$102.b(class_15114);
                                                        }
                                                        return (3 ^ 3) != 0;
                                                    }
                                                    catch (class_151 class_15115) {
                                                        throw Rusherhack$102.b(class_15115);
                                                    }
                                                }
                                                object2 = ((Rusherhack$102)object).field216.field162.getValue();
                                            }
                                            n5 = ((Boolean)object2).booleanValue() ? 1 : 0;
                                        }
                                        try {
                                            try {
                                                if (n4 != 0) break block69;
                                                if (n5 == 0) {
                                                }
                                                break block70;
                                            }
                                            catch (class_151 class_15116) {
                                                throw Rusherhack$102.b(class_15116);
                                            }
                                            return (3 & 5) != 0;
                                        }
                                        catch (class_151 class_15117) {
                                            throw Rusherhack$102.b(class_15117);
                                        }
                                    }
                                    n5 = ((Rusherhack$214)((Object)((Rusherhack$102)object).field624.getValue())).equals((Object)Rusherhack$214.BLACKLIST);
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (n4 != 0) break block74;
                                                if (n5 != 0) {
                                                }
                                                break block75;
                                            }
                                            catch (class_151 class_15118) {
                                                throw Rusherhack$102.b(class_15118);
                                            }
                                            n5 = ((Rusherhack$102)object).field34.contains(((class_1799)object3).method_7909());
                                            if (n4 != 0) break block74;
                                        }
                                        catch (class_151 class_15119) {
                                            throw Rusherhack$102.b(class_15119);
                                        }
                                        if (n5 == 0) break block75;
                                    }
                                    catch (class_151 class_15120) {
                                        throw Rusherhack$102.b(class_15120);
                                    }
                                    n5 = 3 >> 1;
                                    break block74;
                                }
                                catch (class_151 class_15121) {
                                    throw Rusherhack$102.b(class_15121);
                                }
                            }
                            n5 = 0;
                        }
                        n3 = n5;
                        try {
                            try {
                                try {
                                    try {
                                        n2 = ((Rusherhack$214)((Object)((Rusherhack$102)object).field624.getValue())).equals((Object)Rusherhack$214.WHITELIST);
                                        if (n4 != 0) break block76;
                                        if (n2 != 0) {
                                        }
                                        break block77;
                                    }
                                    catch (class_151 class_15122) {
                                        throw Rusherhack$102.b(class_15122);
                                    }
                                    n2 = ((Rusherhack$102)object).string99.contains(((class_1799)object3).method_7909());
                                    if (n4 != 0) break block76;
                                }
                                catch (class_151 class_15123) {
                                    throw Rusherhack$102.b(class_15123);
                                }
                                if (n2 != 0) break block77;
                            }
                            catch (class_151 class_15124) {
                                throw Rusherhack$102.b(class_15124);
                            }
                            n2 = 3 >> 1;
                            break block76;
                        }
                        catch (class_151 class_15125) {
                            throw Rusherhack$102.b(class_15125);
                        }
                    }
                    n2 = 0;
                }
                int n6 = n2;
                try {
                    try {
                        try {
                            try {
                                n = n3;
                                if (n4 != 0) break block78;
                                if (n != 0) break block79;
                            }
                            catch (class_151 class_15126) {
                                throw Rusherhack$102.b(class_15126);
                            }
                            n = n6;
                            if (n4 != 0) break block78;
                        }
                        catch (class_151 class_15127) {
                            throw Rusherhack$102.b(class_15127);
                        }
                        if (n == 0) {
                        }
                        break block79;
                    }
                    catch (class_151 class_15128) {
                        throw Rusherhack$102.b(class_15128);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_15129) {
                    throw Rusherhack$102.b(class_15129);
                }
            }
            n = 0;
        }
        return n != 0;
    }

    static {
        Rusherhack$102.a();
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 24;
            case 1 -> 55;
            case 2 -> 45;
            case 3 -> 34;
            case 4 -> 25;
            case 5 -> 18;
            case 6 -> 46;
            case 7 -> 50;
            case 8 -> 3;
            case 9 -> 9;
            case 10 -> 47;
            case 11 -> 53;
            case 12 -> 33;
            case 13 -> 2;
            case 14 -> 5;
            case 15 -> 14;
            case 16 -> 32;
            case 17 -> 11;
            case 18 -> 1;
            case 19 -> 51;
            case 20 -> 31;
            case 21 -> 39;
            case 22 -> 54;
            case 23 -> 35;
            case 24 -> 42;
            case 25 -> 43;
            case 26 -> 8;
            case 27 -> 37;
            case 28 -> 15;
            case 29 -> 6;
            case 30 -> 62;
            case 31 -> 13;
            case 32 -> 23;
            case 33 -> 10;
            case 34 -> 56;
            case 35 -> 20;
            case 36 -> 41;
            case 37 -> 30;
            case 38 -> 29;
            case 39 -> 60;
            case 40 -> 52;
            case 41 -> 7;
            case 42 -> 57;
            case 43 -> 63;
            case 44 -> 22;
            case 45 -> 21;
            case 46 -> 48;
            case 47 -> 19;
            case 48 -> 38;
            case 49 -> 12;
            case 50 -> 40;
            case 51 -> 44;
            case 52 -> 49;
            case 53 -> 4;
            case 54 -> 27;
            case 55 -> 36;
            case 56 -> 61;
            case 57 -> 58;
            case 58 -> 0;
            case 59 -> 16;
            case 60 -> 28;
            case 61 -> 17;
            case 62 -> 59;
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
        Rusherhack$102.e[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = d;
        d[0] = "\u0006\u0010\fTc\u001b\u001a\n\u000e\by\u000f\n\tE\u0019}\u0007\f\f\u001fTx\u0003\u0019\u000eE\u04fb";
        objectArray[1] = ";R*\u001d\u00111'H(A\u000b%7KcP\u000f-1N9\u001d\n)$Lc\u021f";
        objectArray[2] = "_g`I,rThq\u0006M|_cu\\";
        objectArray[3] = Boolean.TYPE;
        Rusherhack$102.e[3] = "java/lang/Boolean";
        objectArray[4] = "\u0015>Gb[o\t$E>A{\u0019'\u000e/Es\u001f\"Tb@w\n \u000e\u009d";
        objectArray[5] = "rnc{\u0001bnta'\u001bv~w*6\u001f~xrp{\u0012gt2b0\u0012chna{\u001exyih0]Cr{c9\u0016v\u007fpa\u0018\u001cshpa";
        objectArray[6] = "166\u0002l\u0010-,4^v\u0004=/\u007fOq\u0017;j\"Ij\u00117*6\u0002M\u0000*08By";
        objectArray[7] = "\u0004n3kT\u0006\u0018t17N\u0012\bwz&I\u0001\u000e2' R\u0007\u0002r3kc\u001d\u001eq\u0007 R\u0007\u0002r3";
        objectArray[8] = "S[hjIJOAj6S^_B!'WVYG{jRRLE!\u0338";
        objectArray[9] = Integer.TYPE;
        Rusherhack$102.e[9] = "java/lang/Integer";
        objectArray[10] = "/\u0003&vkB/\u00031*gM5H14gX29cm7";
        objectArray[11] = "\u0011Jt\u001c\u0012j\rPv@\b~\u001dS=Q\u000fm\u001b\u0016`W\u0014k\u0017Vt\u001c,v\rL@W\u0014k\u0017Vt";
        objectArray[12] = "H=}\u001c:DT'\u007f@ PD$4Q'CBaiW<EN!}\u001c\n^H#\u007fS&bB;n[&V";
        objectArray[13] = "\u001aL%x\u00169\u001aL2$\u001a6\u0000\u00072:\u001a#\u0007vbbI";
        objectArray[14] = "3VBU\u001f23VU\t\u0013=)\u001dU\u0017\u0013(.l\u0007LKb";
        objectArray[15] = "o|\u001dz+ods\f5Gljq\u000ezk";
        objectArray[16] = "(\u0006\u0019FP\u00044\u001c\u001b\u001aJ\u0010$\u001fP\u000bN\u0018\"\u001a\nFK\u001c7\u0018P\u00b8";
        objectArray[17] = "\u0017+-,&U\u001c$<c[M\u000f#5*";
        objectArray[18] = "!\u0019\u001fQZ@!\u0019\b\rVO;R\b\u0013VZ<#ZH\u000e\u001b";
        objectArray[19] = "2'qpH\u0001.=s,R\u0015>>8=U\u00068{c*S\u0018.{B7W\u0011/";
        objectArray[20] = "}\u001c{\u0002}pa\u0006y^gdq\u00052Oclw\u0000h\u0002nu{@iXfia@_Caqs\u0007rI}Pf\u0007p_";
        objectArray[21] = "Mj?ftmMj(:xbW!($xwPPz\u007f)7";
        objectArray[22] = "\u0004|l6b\u0006\u000fs}y\u0005\u0004\u001ax}2>";
        objectArray[23] = " _w\rA\r<EuQ[\u0019,F>@\\\n*\u0003cFG\f&Cw\r}\r\"OuQ`\u001d;YyMT";
        objectArray[24] = "!\u00001\u0002G}!\u0000&^Kr;K&@Kg<:v\u001d\u001a";
        objectArray[25] = "?.w,#\u0010?.`p/\u001f%e`n/\n\"\u001471y";
        objectArray[26] = "8(x]E\r$2z\u0001_\u0019411\u0010[\u001124k]V\b>tX\u001fX\u001a66l";
        objectArray[27] = Void.TYPE;
        Rusherhack$102.e[27] = "java/lang/Void";
        objectArray[28] = "_VK\u0002(c\u001c\t\u0014\rO\u00d8dX[\u00075c\t\u0007P\u0002%";
        objectArray[29] = "\u001cAD\u001a+-@VTt\u01cdVMA^\u001f+(\u001fGD\r";
        objectArray[30] = "{j(`pO85wo\u0017\u0424@7+-o\u00122`1 n";
        objectArray[31] = "ZB\u0016DIm\u0006GPH&8Z\u0003eI@+^\u001eHC\\\u0012Z\u0019S.HiK\u0000T\u0017O5\u000f\u001e.";
        objectArray[32] = "\u0001\u001d~3G:]\nn]\u034aAY\\f:T|_[c&";
        objectArray[33] = "N\u0017={t\t\u0005\u0006(/\u0019\u0002\u000e\";le\u000e\u0013\u0007<x\u0019YN\fk~s]\u0004Vd\u0017";
        objectArray[34] = "^qIDPI\u0007.[\u00030\u001f\u000f=wQT\r\u000fA\u0010BVM\u00100[WZNb";
        objectArray[35] = "(\u0003#:\u000byt\u00143T\u0411\u0002y\u00039?\u000b|+\u0005#-";
        objectArray[36] = "#B\u00028\u0005y\u007fU\u0012V\u00b9\u0002\u007f\u0001\u001f3\u0015n?@E-";
        objectArray[37] = "D2\u001b'4\rH{\u00075J\u01a5y}\u0018!2D\u0007<\u0007+,u";
        objectArray[38] = "+\u001a\u0007L\u000f\u0010w\r\u0017\"\u01ebk{\u0003\u0001G\u0012Q(\u0003\u0007C";
        objectArray[39] = "!\u0000\u0014>?eb_K1Xj\u001a\u000eNzd:z\n\r{c\u0000%\u000bM\u007fb`!HLxX";
        objectArray[40] = "wty<Pqv,/f? \u007fi\u0016i[<t\u0015vmP9(k7rZ'\u0019";
        objectArray[41] = "fa\u000eA_wqzS\u001aefhbP\u0014\fjQlP\u0004\b\f5>^H\ff1t\u0004Ge";
        objectArray[42] = "AL!n$\tHZ\u007fn^)ob[O\u001a\"pw\u0010f9RIQzo/\fI";
        objectArray[43] = "nR\bzFthU\rf'$.\u0012\u0007y\\In\u0015\b U8%\u0000\u0004#'sl\u0005_tMw&_P\u001d";
        objectArray[44] = "\u0005)I\u0000@\u001aFv\u0016\u000f'\u012e>wI\u0005UAPvQ\u0000L";
        objectArray[45] = "-\nD\"Qi.K@o/x#\u001a\u001d2x/}JD^Or{LD2F-%\t";
        objectArray[46] = "P\u001dLWfM\u0013B\u0013X\u0001\u0548k\u0016\u0017@0A\u0001\u0012]\u001a?(";
        objectArray[47] = "a\bM6s1>\u0003H&\u001679\u001eI%w:%x\f6pa,\tG#|b^B\u000e&'54FD|(\\";
        objectArray[48] = "#*cp\u0015L\u007f=s\u001e\u03a77\"2$%Z[+mz`g\ry<,w\r\t3f#\u001e";
        objectArray[49] = "Fs\u000bR\u0006KB/^Oy\u0013B>\u0001L\u0015!\u0010sY\u001ay\u001dL|\u0010Y\u0005\u001d\u0010y\\+";
        objectArray[50] = "x\u00060\u0014k\u0012/\u001c=\u0015S\u001cu\u000ec\u0017\u000b\to\u001em\u0000S^y\nx]-\u001ff\u0000fli[~Ti\u0006m\u0011$[\u0000";
        objectArray[51] = "oE\u0010QTx,\u001aO^3\u0578TIOOV\u007f8\t\u000e\u0015H";
        objectArray[52] = "\u00198d50U\u0015qx'N\u04e0$wg36\u001cZ6x9(-";
        objectArray[53] = ":fjhG\u001afqz\u0006\u03b3akfpmG\u001f9`j\u007f";
        objectArray[54] = "g8\u0016\nt)cdC\u0017\u000bqcu\u001c\u0014gC18BK\u000b.5cM\u001aa*\u007f9Bs";
        objectArray[55] = "\r\u0011{\f\f\u001b\u0004\u0007%\fv\u001c\u001e\u000b#\n\rq^\f,S\u0004\u0000\u0015\u0019 PvK\\\u001c{\u0007\u001cO\u0016Ftn";
        objectArray[56] = "\u0011q/X)\u001b\u0017v*DHaf\u0002I\u0006u@O-t\u0000rES";
        objectArray[57] = "m76\u0007v!.hi\b\u0011\u01b4Vg*\u0004\u007f6-;=\u0014";
        objectArray[58] = "\u0017a\u0013D\u0010!Da\u0015@\u007f~Kx\u000bF\u0013L\u001f4[\u001b\u007fq]i\u000f\u001f\u0013cTh\u000f!";
        objectArray[59] = "1\u0014\u001ag%q8\u0002Dg_D\u001b2wH\u001bZ\u0000/+o8*9\tAf.t9";
        objectArray[60] = "Tm{kV\u0003[e!e5\u001c^\u0007sw\b\u0005Kxp6\fH";
        objectArray[61] = "U?$p|AG6%pBLD\u000e-}$N?~r~sDUz8$|-";
        objectArray[62] = "G(4\u0017?6\u001b?$y\u04f7MOe \u00002pK9u\u001dMw\u001d>{\u0010'sWdty";
        objectArray[63] = ")R@\\kkj\r\u001fS\f\u04cc\u0012\r\u001e]st+\nB\u0019m\u000ep\tJ\u0011~b\"^\u0011G\f";
        objectArray[64] = "J,A}UK\ts\u001er2\u03c0q$\u001cfUOL\"\u001bcI";
        Object[] objectArray2 = objectArray;
        objectArray[65] = "\u0005:\u001e,\u00077FeA#`\u0443>4\u000e)\u001a7Sk\u0005,\n";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$102.a(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$102.d[n] = clazz = Class.forName(e[n]);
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
        Field field = Rusherhack$102.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$102.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$102.a(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$102.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$102.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$102.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$102.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$102.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$102.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$102.b(179545358932818L, 0L);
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
        Method method = Rusherhack$102.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$102.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$102.a(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$102.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$102.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$102.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$102.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$102.b(179545358932818L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$102.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$102.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$102.b(179545358932818L, 0L);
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
            if (c == '\u00b5' || c == '\u00e0' || c == 'M' || c == '\u00ea') {
                field = Rusherhack$102.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00b5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$102.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'e' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'N' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$102.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$102" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$102.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

