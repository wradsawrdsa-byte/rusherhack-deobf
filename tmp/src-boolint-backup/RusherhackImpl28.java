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
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.PanelItemBaseImpl;
import org.rusherhack.client.impl.ResizeableWindow$2;
import org.rusherhack.client.impl.RusherhackImpl30;
import org.rusherhack.client.impl.RusherhackImpl41;
import org.rusherhack.client.impl.RusherhackImpl46;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u0501<org.rusherhack.core.setting.StringSetting>, not org.rusherhack.client.impl.RusherhackImpl41 - discarding signature.
 */
public final class RusherhackImpl28
extends RusherhackImpl41 {
    private String field77;
    private boolean field514;
    private static final long j = RusherhackImpl47.a(-833090894837273532L, -8516682446110108072L, MethodHandles.lookup().lookupClass()).a(119496347753938L);
    private static final Object[] l = new Object[40];
    private static final String[] m = new String[40];

    @Override
    public String string103() {
        RusherhackImpl28 c_7CE98F;
        block4: {
            block5: {
                long l = j ^ 0x5CC6B7A21899L;
                boolean bl = ResizeableWindow$2.invoke86();
                try {
                    try {
                        c_7CE98F = this;
                        if (!bl) break block4;
                        if (!c_7CE98F.field514) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl28.a(class_1512);
                    }
                    return "";
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl28.a(class_1513);
                }
            }
            c_7CE98F = this;
        }
        return ((StringSetting)c_7CE98F.field144).getDisplayValue();
    }

    @Override
    public boolean charTyped(char c) {
        boolean bl;
        block5: {
            RusherhackImpl28 c_7CE98F;
            char c2;
            block6: {
                long l = j ^ 0x59595BC4631L;
                boolean bl2 = ResizeableWindow$2.invoke86();
                c2 = c;
                c_7CE98F = this;
                try {
                    try {
                        bl = c_7CE98F.field514;
                        if (!bl2) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl28.a(class_1512);
                    }
                    c_7CE98F.field77 = c_7CE98F.field77 + c2;
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl28.a(class_1513);
                }
            }
            bl = super.charTyped(c2);
        }
        return bl;
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public boolean keyTyped(int var1_2, int var2_4, int var3_5) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public String field365() {
        long l = j ^ 0xEB7B375D73BL;
        return this.field77;
    }

    @Override
    public boolean field461() {
        return (3 & 4) != 0;
    }

    public RusherhackImpl28(PanelBase<?> panelBase, PanelItemBaseImpl c_007646, StringSetting c_A80DA6) {
        long l = j ^ 0x42328D2AA3C1L;
        RusherhackImpl28 c_7CE98F = c_A80DA62;
        RusherhackImpl41<Object> c_A80DA62 = c_A80DA6;
        RusherhackImpl41<Object> c_A80DA63 = c_A80DA6 = c_7CE98F;
        c_A80DA6(panelBase, c_007646, c_A80DA62);
        ((RusherhackImpl28)c_A80DA63).field514 = (3 ^ 3) != 0;
        ((RusherhackImpl28)c_A80DA63).field77 = "";
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        long l = j ^ 0x393A51C0EC14L;
        RusherhackImpl28 c_7CE98F = object2;
        Object object2 = object;
        Object object3 = object = c_7CE98F;
        ((PanelItemBase)object3).getPanel().getRenderer();
        ((PanelItemBase)object3).getPanel().getFontRenderer();
        ((RusherhackImpl30)object3).field149 = ((RusherhackImpl46)object3).field581(d, d2);
        super.render((RenderContext)object2, d, d2);
    }

    public boolean field490() {
        long l = j ^ 0x3B28D2B0E0B6L;
        return this.field514;
    }

    private void field139() {
        long l = j ^ 0x4815BD1EDB97L;
        ((StringSetting)this.field144).setValue(this.field77);
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        RusherhackImpl28 c_7CE98F;
        int n2;
        block22: {
            RusherhackImpl28 c_7CE98F2;
            block25: {
                RusherhackImpl28 c_7CE98F3;
                block24: {
                    boolean bl;
                    block18: {
                        boolean bl2;
                        block19: {
                            block23: {
                                int n3;
                                block20: {
                                    block21: {
                                        long l = j ^ 0x5EE7529C26L;
                                        bl2 = ResizeableWindow$2.invoke19();
                                        n2 = n;
                                        c_7CE98F2 = this;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        bl = c_7CE98F2.field339(d, d2);
                                                        if (bl2) break block18;
                                                        if (!bl) break block19;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw RusherhackImpl28.a(class_1512);
                                                    }
                                                    RusherhackImpl28 c_7CE98F4 = c_7CE98F2;
                                                    RusherhackImpl28 c_7CE98F5 = c_7CE98F4;
                                                    n3 = c_7CE98F4.field514;
                                                    if (bl2) break block20;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw RusherhackImpl28.a(class_1513);
                                                }
                                                if (n3 != 0) break block21;
                                            }
                                            catch (class_151 class_1514) {
                                                throw RusherhackImpl28.a(class_1514);
                                            }
                                            n3 = 3 & 5;
                                            break block20;
                                        }
                                        catch (class_151 class_1515) {
                                            throw RusherhackImpl28.a(class_1515);
                                        }
                                    }
                                    n3 = 0;
                                }
                                try {
                                    try {
                                        c_7CE98F5.field514 = n3;
                                        c_7CE98F = c_7CE98F2;
                                        if (bl2) break block22;
                                        if (c_7CE98F.field514) {
                                        }
                                        break block23;
                                    }
                                    catch (class_151 class_1516) {
                                        throw RusherhackImpl28.a(class_1516);
                                    }
                                    c_7CE98F2.field77 = (String)((StringSetting)c_7CE98F2.field144).getValue();
                                    c_7CE98F = c_7CE98F2;
                                    break block22;
                                }
                                catch (class_151 class_1517) {
                                    throw RusherhackImpl28.a(class_1517);
                                }
                            }
                            RusherhackImpl28 c_7CE98F6 = c_7CE98F2;
                            c_7CE98F = c_7CE98F6;
                            c_7CE98F6.field139();
                            break block22;
                        }
                        try {
                            c_7CE98F3 = c_7CE98F2;
                            if (bl2) break block24;
                            bl = c_7CE98F3.field514;
                        }
                        catch (class_151 class_1518) {
                            throw RusherhackImpl28.a(class_1518);
                        }
                    }
                    try {
                        if (bl) {
                            c_7CE98F3 = c_7CE98F2;
                            c_7CE98F2.field514 = (5 >> 3) != 0;
                        }
                        break block25;
                    }
                    catch (class_151 class_1519) {
                        throw RusherhackImpl28.a(class_1519);
                    }
                }
                c_7CE98F3.field139();
            }
            c_7CE98F = c_7CE98F2;
        }
        return super.mouseClicked(d, d2, n2);
    }

    @Override
    public String string124() {
        block13: {
            StringSetting stringSetting;
            block12: {
                boolean bl;
                block10: {
                    boolean bl2;
                    block11: {
                        long l = j ^ 0x2E6F5817DA74L;
                        bl2 = ResizeableWindow$2.invoke86();
                        try {
                            try {
                                bl = this.field514;
                                if (!bl2) break block10;
                                if (bl) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw RusherhackImpl28.a(class_1512);
                            }
                            return this.field77 + "_";
                        }
                        catch (class_151 class_1513) {
                            throw RusherhackImpl28.a(class_1513);
                        }
                    }
                    try {
                        stringSetting = (StringSetting)this.field144;
                        if (!bl2) break block12;
                        bl = stringSetting.isNameVisible();
                    }
                    catch (class_151 class_1514) {
                        throw RusherhackImpl28.a(class_1514);
                    }
                }
                try {
                    if (bl) {
                        stringSetting = (StringSetting)this.field144;
                    }
                    break block13;
                }
                catch (class_151 class_1515) {
                    throw RusherhackImpl28.a(class_1515);
                }
            }
            return stringSetting.getDisplayName();
        }
        return "";
    }

    static {
        RusherhackImpl28.j();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int G(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (m[n3] != null) {
            return n3;
        }
        Object object = RusherhackImpl28.l[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 33;
            case 1 -> 0;
            case 2 -> 1;
            case 3 -> 42;
            case 4 -> 56;
            case 5 -> 41;
            case 6 -> 2;
            case 7 -> 37;
            case 8 -> 26;
            case 9 -> 11;
            case 10 -> 10;
            case 11 -> 30;
            case 12 -> 46;
            case 13 -> 4;
            case 14 -> 48;
            case 15 -> 60;
            case 16 -> 9;
            case 17 -> 3;
            case 18 -> 54;
            case 19 -> 29;
            case 20 -> 31;
            case 21 -> 5;
            case 22 -> 20;
            case 23 -> 57;
            case 24 -> 32;
            case 25 -> 21;
            case 26 -> 63;
            case 27 -> 43;
            case 28 -> 6;
            case 29 -> 36;
            case 30 -> 8;
            case 31 -> 52;
            case 32 -> 49;
            case 33 -> 34;
            case 34 -> 58;
            case 35 -> 16;
            case 36 -> 18;
            case 37 -> 15;
            case 38 -> 38;
            case 39 -> 35;
            case 40 -> 14;
            case 41 -> 17;
            case 42 -> 62;
            case 43 -> 23;
            case 44 -> 28;
            case 45 -> 13;
            case 46 -> 12;
            case 47 -> 50;
            case 48 -> 40;
            case 49 -> 7;
            case 50 -> 27;
            case 51 -> 24;
            case 52 -> 39;
            case 53 -> 25;
            case 54 -> 45;
            case 55 -> 55;
            case 56 -> 53;
            case 57 -> 19;
            case 58 -> 44;
            case 59 -> 47;
            case 60 -> 51;
            case 61 -> 59;
            case 62 -> 61;
            default -> 22;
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
        RusherhackImpl28.m[n3] = new String(cArray);
        return n3;
    }

    private static void j() {
        Object[] objectArray = l;
        l[0] = "`\"vr1I|8t.+]l;??/Uj>er*Q\u007f<?\u027f";
        objectArray[1] = Boolean.TYPE;
        RusherhackImpl28.m[1] = "java/lang/Boolean";
        objectArray[2] = "-y\u0019\u0018%\u001d1c\u001bD?\t!`PU;\u0001'e\n\u0018>\u00052gP\u04d2";
        objectArray[3] = "<f\u0007\u0005Z\u0004<f\u0010YV\u000b&-\u0010GV\u001e!\\B\u001e\u0006";
        objectArray[4] = ";\u0004\u0011}\u000790\u000b\u00002z!#\f\t{";
        objectArray[5] = "\u001d\u0013\rf\u00007\u0001\t\u000f:\u001a#\u0011\nD+\u001e+\u0017\u000f\u001ef\u001b/\u0002\rD\u0549";
        objectArray[6] = "@2\u0011Q$\u0015\\(\u0013\r>\u0001L+X\u001c9\u0012Jn\u0005\u001a\"\u0014F.\u0011Q\u0005\u0005[4\u001f\u00111";
        objectArray[7] = "3BXTdz/XZ\b~n?[\u0011\u0019y}9\u001eL\u001fb{5^XTE{.YQ\u001dEj(DV\u0014q";
        objectArray[8] = Void.TYPE;
        RusherhackImpl28.m[8] = "java/lang/Void";
        objectArray[9] = Integer.TYPE;
        RusherhackImpl28.m[9] = "java/lang/Integer";
        objectArray[10] = "B\u0006_\u0019=GI\tNV\\IB\u0002J\f";
        objectArray[11] = "))KV\fO53I\n\u0016[%0\u0002\u001b\u0012S#5XV\u0017W67\u0002\u0125";
        objectArray[12] = Double.TYPE;
        RusherhackImpl28.m[12] = "java/lang/Double";
        objectArray[13] = "Nga0-,R}cl78B~(}30D{r064Qy(D";
        objectArray[14] = "g\u001735\"t{\r1i8`k\u000ezx<hm\u000b 51qaK!r~qi\u000b1w~Qi\u000b1w\u0019um\b\u0016z#d";
        objectArray[15] = "n\u007fed\bereg8\u0012qbf,)\u0016ydcvd\u001b`h#w#T``cg&T@`cg&8qrh";
        objectArray[16] = ";\fBR4\u001a'\u0016@\u000e.\u000e7\u0015\u000b\u001f*\u00061\u0010QR/\u0002$\u0012\u000b\u025e";
        objectArray[17] = "H\u0003=\u001b\u0016tT\u0019?G\f`D\u001atV\bhB\u001f.\u001b\u0005qN_(P\neB\u0003tS\u000boS_\u0013s\u000boS#?[\u0000dU\u0014(";
        objectArray[18] = "\u000e\u0012\u0013R3?\u0012\b\u0011\u000e)+\u0002\u000bZ\u001f-#\u0004\u000e\u0000R :\bN\u0006\u0019/.\u0004\u0012Z5\u0013/\u000f\u0004\u0011\u000e$8S$";
        objectArray[19] = "\\c(K%\u001f^p9;\u0406aFah[x\u0019]p#;";
        objectArray[20] = "d\u000e@g\u0013\n/\u000bJ,~\u014d]_\u001c1\u0010Mg\u0018^=\u00042";
        objectArray[21] = "\u001fsg5W\u000eVjjw*\u01f4$)3tHF_$7<G";
        objectArray[22] = "@u[}9@\u000bp\u0014=^\u053dq,\u0018}b^\u001a$\u0015d`:An\u00138:QIc\n:^\u0004\u001fg\u001byfS\u0018&\u0001\u0004";
        objectArray[23] = "#_RDhzy\u0010\u000b\u001b\u001av\u007fScJ|tv/RMf(sD\u0004A&\u007f\u0012";
        objectArray[24] = "a}(@i\u001alc3G\u0017\u01ea\u000b\"/Qf\u00183u(\u0010|";
        objectArray[25] = "O4\u0004\u0016\u0004GB0L\u0019>S\u001e!`\u001dZA\u001e]\u0001IAA\u00131\u0002MPQs";
        objectArray[26] = "]\u001bFs\u0016.\u001bXUq-\u033cbWDx\u0011'\t_Ia\u0013CR\u0015O=I(Z\u0018V?->\t]VcU%\u0018\u00166";
        objectArray[27] = "e&s_dgh\";P^s43\u0005\\%d=&8{7y4Or\u0003.d$~uS \u007fY";
        objectArray[28] = "\u0018Er=)\u000fF[$)N\u0012HW\u0003!5\u0005AB>\u001e'\u0019XFO{p\r]V~| \u0003F+";
        objectArray[29] = "n\\k\fp20B=\u0018\u0017!(t?\u0014z\u001e2I7\u001bs-SO=Kw\"+T,\u0000\u0017";
        objectArray[30] = "=-~\u00137\u0018:}p\bJR{yu\u00170H`|\u000eU$Rwn6\u0002#\u0013m\u00130\u00051X{+g\u0002pB\u0006(0\u001b2T7/`\u0015))";
        objectArray[31] = "Lc\b\ng}\u0012}^\u001e\u0000t\u001cqk\u001edr\u001c\r\u000eIpw\f<\t\u0019~lq3\u000e\u001bnpKtL\u0017z\u000f";
        objectArray[32] = "\u0011\u0015\u000f\u001d`;\u0016E\u0001\u0006\u001dnGM\u0010\u0019}\n\u0014E\u0004\u0014`2CBE\u000e\u001d";
        objectArray[33] = "q<\b$nUvl\u0006?\u0013\u00051O\u001d$o\u0015J\u007f\u0013fs\u00062d\u0002-\u0013";
        objectArray[34] = "&iy\u000b\u0004 mls@iq\u001f<rL\u0019%b`lM\u0016\u0018%jcATeytbNi";
        objectArray[35] = "MF\u0018Ag\u0002\u001bJX\u0016\u0006\u0006IT*\u0017`\u0015~E\u0002\u001ck\u0013IRd\u001b:U@S\u001eN<\u0015\u001a(";
        objectArray[36] = "dsF\u0005d42\u007f\u0006R\u00050`a`Yc3`gWN\u00054rpKTfos}\u00054";
        objectArray[37] = ".CtWs),Pe'\u0174W4A4G.//P\u007f'";
        objectArray[38] = "&*\u0011im&m/\u001b\"\u0000\u010e\u001f~H#xc.y\u0018-c";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "r\u0017*\u0016,\u001d9\u0012 ]A\u0485K\u0005&\u0016!G3\u001e7]";
    }

    private static Class H(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl28.G(l, l2);
            object = RusherhackImpl28.l[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl28.l[n] = clazz = Class.forName(m[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field q(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field r(Class clazz, String string, Class clazz2) {
        Field field = RusherhackImpl28.q(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl28.r(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field I(long l, long l2) {
        int n = RusherhackImpl28.G(l, l2);
        Object object = RusherhackImpl28.l[n];
        if (object instanceof String) {
            String string = m[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl28.H(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl28.H(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl28.q(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl28.l[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl28.r(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl28.l[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl28.H(727599252885818L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method q(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method r(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RusherhackImpl28.q(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl28.r(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method J(long l, long l2) {
        int n = RusherhackImpl28.G(l, l2);
        Object object = RusherhackImpl28.l[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = m[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl28.H(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl28.H(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl28.q(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl28.l[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl28.H(727599252885818L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl28.r(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl28.l[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl28.H(727599252885818L, 0L);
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

    private static MethodHandle i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'S' || c == '\u00c2' || c == 'B' || c == 'z') {
                field = RusherhackImpl28.I(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'S' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'B' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl28.J(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RusherhackImpl28.i(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl28" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl28.class, "i", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T i(Object... args) { return null; }
}

