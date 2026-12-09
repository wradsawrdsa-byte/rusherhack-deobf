/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.view;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.SimpleView$Alignment;
import org.rusherhack.client.api.ui.window.view.SimpleView$VerticalAlignment;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class SimpleView
extends WindowView {
    public double topPadding;
    public double contentPadding;
    public double leftPadding;
    public SimpleView$Alignment horizontalAlignment;
    private double decrypt9;
    public SimpleView$VerticalAlignment verticalAlignment;
    private static Setting[] field257;
    private static final long d;
    private static final Object[] r;
    private static final String[] s;

    public double getContentWidth() {
        double d;
        block5: {
            long l = SimpleView.d ^ 0x330270AF8ECAL;
            SimpleView simpleView = iterator;
            double d2 = 0.0;
            Iterator<? extends WindowContent> iterator = simpleView.contentList.iterator();
            boolean bl = WindowView.invoke24();
            while (true) {
                block6: {
                    if (!iterator.hasNext()) break;
                    WindowContent windowContent = (WindowContent)iterator.next();
                    try {
                        try {
                            d = windowContent.getWidth();
                            if (bl) break block5;
                            if (bl) break block6;
                        }
                        catch (MatchException matchException) {
                            throw SimpleView.a(matchException);
                        }
                        if (!(d > d2)) continue;
                    }
                    catch (MatchException matchException) {
                        throw SimpleView.a(matchException);
                    }
                    double d3 = d2 = windowContent.getWidth();
                }
                if (bl) break;
            }
            d = d2;
        }
        return d;
    }

    public double getLeftOffset() {
        return 0.0;
    }

    public double getTopOffset() {
        return 0.0;
    }

    public void setAlignment(SimpleView$Alignment object) {
        long l = d ^ 0x4439700DCB2DL;
        SimpleView simpleView = object2;
        Object object2 = object;
        object = simpleView;
        ((SimpleView)object).horizontalAlignment = object2;
    }

    public void setViewWidthModifier(double d) {
        long l = SimpleView.d ^ 0x71D99C97656BL;
        this.decrypt9 = d;
    }

    public void setContentPadding(double d) {
        long l = SimpleView.d ^ 0x1B9835A851E3L;
        this.contentPadding = d;
    }

    public SimpleView(String string, Window window, List<? extends WindowContent> object) {
        long l = d ^ 0x7903E5B4CFEFL;
        SimpleView simpleView = object2;
        Object object2 = object;
        Object object3 = object = simpleView;
        Object object4 = object;
        ((SimpleView)object).horizontalAlignment = SimpleView$Alignment.LEFT;
        ((SimpleView)object).verticalAlignment = SimpleView$VerticalAlignment.TOP;
        ((SimpleView)object4).topPadding = 2.0;
        ((SimpleView)object4).leftPadding = 2.0;
        ((SimpleView)object3).contentPadding = 1.0;
        ((SimpleView)object3).decrypt9 = 0.0;
    }

    public double getContentHeight() {
        double d;
        block2: {
            long l = SimpleView.d ^ 0x5BA3CA513C6CL;
            SimpleView simpleView = this;
            double d2 = 0.0;
            boolean bl = WindowView.invoke24();
            Object object = this = simpleView.contentList.iterator();
            while (true) {
                if (!object.hasNext()) break;
                WindowContent windowContent = (WindowContent)this.next();
                d = d2 + (windowContent.getHeight() + simpleView.contentPadding);
                if (!bl) {
                    d2 = d;
                    object = this;
                    continue;
                }
                break block2;
                break;
            }
            d = d2;
        }
        return d;
    }

    public void setTopPadding(double d) {
        long l = SimpleView.d ^ 0x5B3E58AB9142L;
        this.topPadding = d;
    }

    @Override
    public double getViewWidth() {
        long l = d ^ 0x7D25ECDD1031L;
        return super.getViewWidth() + this.decrypt9 - this.leftPadding * 2.0 - this.getLeftOffset();
    }

    public SimpleView(Window window, List<? extends WindowContent> object) {
        long l = d ^ 0x32EFB4159B89L;
        SimpleView simpleView = object2;
        Object object2 = object;
        Object object3 = object = simpleView;
        Object object4 = object;
        ((SimpleView)object).horizontalAlignment = SimpleView$Alignment.LEFT;
        ((SimpleView)object).verticalAlignment = SimpleView$VerticalAlignment.TOP;
        ((SimpleView)object4).topPadding = 2.0;
        ((SimpleView)object4).leftPadding = 2.0;
        ((SimpleView)object3).contentPadding = 1.0;
        ((SimpleView)object3).decrypt9 = 0.0;
    }

    public void setLeftPadding(double d) {
        long l = SimpleView.d ^ 0x51567D7EC79CL;
        this.leftPadding = d;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void renderViewContent(double var1_1, double var3_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Nonsensical loop would be emitted - failure
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:438)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    @Override
    public double getViewHeight() {
        long l = d ^ 0x4F7BDB8557F4L;
        return super.getViewHeight() - this.topPadding * 2.0 - this.getTopOffset();
    }

    public void setVerticalAlignment(SimpleView$VerticalAlignment object) {
        long l = d ^ 0x23C4E967CFE8L;
        SimpleView simpleView = object2;
        Object object2 = object;
        object = simpleView;
        ((SimpleView)object).verticalAlignment = object2;
    }

    public static void field406(Setting[] settingArray) {
        field257 = settingArray;
    }

    public static Setting[] invoke45() {
        return field257;
    }

    static {
        d = RusherhackImpl47.a(4145380047604700825L, -738104238984624796L, MethodHandles.lookup().lookupClass()).a(37863263865920L);
        long l = d ^ 0x2467D7172F7L;
        r = new Object[54];
        s = new String[54];
        SimpleView.c();
        if (SimpleView.invoke45() != null) {
            SimpleView.e("\u00fe", (Object)new Setting[5], (long)-3412844734314130649L, (long)l);
        }
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (s[n3] != null) {
            return n3;
        }
        Object object = r[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 37;
            case 1 -> 57;
            case 2 -> 61;
            case 3 -> 45;
            case 4 -> 14;
            case 5 -> 32;
            case 6 -> 53;
            case 7 -> 35;
            case 8 -> 47;
            case 9 -> 23;
            case 10 -> 25;
            case 11 -> 54;
            case 12 -> 21;
            case 13 -> 10;
            case 14 -> 40;
            case 15 -> 20;
            case 16 -> 18;
            case 17 -> 39;
            case 18 -> 4;
            case 19 -> 0;
            case 20 -> 22;
            case 21 -> 43;
            case 22 -> 58;
            case 23 -> 50;
            case 24 -> 31;
            case 25 -> 48;
            case 26 -> 30;
            case 27 -> 44;
            case 28 -> 15;
            case 29 -> 52;
            case 30 -> 42;
            case 31 -> 46;
            case 32 -> 17;
            case 33 -> 3;
            case 34 -> 29;
            case 35 -> 2;
            case 36 -> 11;
            case 37 -> 41;
            case 38 -> 12;
            case 39 -> 60;
            case 40 -> 5;
            case 41 -> 62;
            case 42 -> 63;
            case 43 -> 59;
            case 44 -> 26;
            case 45 -> 33;
            case 46 -> 24;
            case 47 -> 7;
            case 48 -> 28;
            case 49 -> 56;
            case 50 -> 8;
            case 51 -> 13;
            case 52 -> 19;
            case 53 -> 49;
            case 54 -> 9;
            case 55 -> 6;
            case 56 -> 27;
            case 57 -> 38;
            case 58 -> 34;
            case 59 -> 36;
            case 60 -> 1;
            case 61 -> 55;
            case 62 -> 16;
            default -> 51;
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
        SimpleView.s[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = r;
        r[0] = "\nZHP\u0011S\u0016@J\f\u000bG\u0006C\u0001\u001d\u000fO\u0000F[P\u0002V\f\u0006Z\u0017MQ\fFK\u0011\u0014\b\u0013AJ\tMu\fE_\u0012\u0006p\fMX";
        objectArray[1] = Double.TYPE;
        SimpleView.s[1] = "java/lang/Double";
        objectArray[2] = "w\bm_7\u0019k\u0012o\u0003-\r{\u0011$\u0012)\u0005}\u0014~_$\u001cqT\u007f\u0018k\u001bq\u0014n\u001e2Bn\u0013o\u0006k?q\u0017z\u001d :q\u001f}U\u0004\u0000q\u001dd\u001c \u0002l";
        objectArray[3] = "n\u000bal?\u0017r\u0011c0%\u0003b\u0012(!!\u000bd\u0017rl,\u0012hWs+c\u0015h\u0017b-:Lw\u0010c5c5h\u0017b-:4h\u001cq";
        objectArray[4] = "\\7\\LU2B?F\u00037.E\"";
        objectArray[5] = "\u00147H>4<\b-Jb.(\u0018.\u0001s* \u001e+[>'9\u0012kZyh>\u0012+K\u007f1g\u0018*Ad#'\u000fkxy(-\u00142l\u007f(=\u001e+[";
        objectArray[6] = "\u001aA\u0002S7\u0010\u0004I\u0018\u001cP\u0011\u0015R\u0015Fv\u0017";
        objectArray[7] = "\u001f@\u0005FE^\u0014O\u0014\t$P\u001fD\u0010S";
        objectArray[8] = Boolean.TYPE;
        SimpleView.s[8] = "java/lang/Boolean";
        objectArray[9] = "-9\u0010wl`1#\u0012+vt! Y:r|'%\u0003w\u007fe+e\u000200b+%\u00136i;\u0015\"\u0019=qb\n*\u0019=rp0\t\u0016*{";
        objectArray[10] = Integer.TYPE;
        SimpleView.s[10] = "java/lang/Integer";
        objectArray[11] = "}*\u000f\u0006oCa0\rZuWq3FKq_w6\u001c\u0006|F{v\u001dA3A{6\fGj\u0018E1\u0006LrAQ7\u0006\\xXf\u0010\tFyZw**InS";
        objectArray[12] = Void.TYPE;
        SimpleView.s[12] = "java/lang/Void";
        objectArray[13] = "F\u00185-\u001e\nZ\u00027q\u0004\u001eJ\u0001|`\u0000\u0016L\u0004&-\r\u000f@D'jB\b@\u00046l\u001bQ_\u00037tB,@\u0007\"o\t)@\u000f%':\u001a[\u001e;`\r\u0013h\u0006;d\u0002\u0012L\u0004&";
        objectArray[14] = "x\t\u001ezIRs\u0006\u000f5*_f\u000b\u0000^\u001f]w\u0018\u001cr\bP";
        objectArray[15] = "\u000e`\u0007*jQ'Y\u001b0h\r=M\u000b3#\u001c:^\rv~\u001a!X\u00016jQ\u0006I\u001c,d\u00112\u0017";
        objectArray[16] = "4$T>mt\u001d\u001dH$o(\u0007\tX'$9\u0000\u001a^by?\u001b\u001cR\"mt<\rO8c4\bS";
        objectArray[17] = "\u001bu bC9_\u007f++(;Mm\u001c[WkLw,`M4Y\u0011";
        objectArray[18] = "\u0004R!\u0010^pF\u0005uw\u020b\u0011QPdH\u001c~_Na\u0019 ";
        objectArray[19] = ")6L[\"\u0018ka\u0018<7\u001ep,\u001aZ !\u007f<\u001b]:\u0016\u0016/HP:\u0018-5\u0017E";
        objectArray[20] = "u\u00050\u0005\u0001>7Rdb\u001026=j\u000f\u0000\u0000+\u000fw\u0002\u007f u\u000fm\u0003D:*\u001a\u000b";
        objectArray[21] = "&jH\r\u0019pg{D\r)eqvcTOfxgY=\u0017tz5]ZYf%`#";
        objectArray[22] = "\u001d[@$aPYQKm\nRKC}\u001du\u0002JYL&o]_?";
        objectArray[23] = "\u001b\u0010\u001fm\u0011|YGK\n\u0000pX2Id\u0013ZJ\u0018_g\u0013\u001d[IHl\u000e&A\u0016]\n";
        objectArray[24] = "\tYzk;vJJdfYkXTf\u0019d=DVy&7\u007fVC\u001a";
        objectArray[25] = "\u0006x\u0016#\u0011MBr\u001djz[P`*\u001a\u0005\u001fQz\u001a!\u001f@D\u001c\u0004%\u0016F\\'\u001ez\u0003 ";
        objectArray[26] = "m\u0015nmDk/B:\n\u0457\n-L9l[17\u0013,";
        objectArray[27] = "|pL/Y\u0011>'\u0018H[\u0017;N\u001e$K\u0011%yw7\u0018\u001c%wL-G\t";
        objectArray[28] = "COL-,\u001b\u0000\u001bX&\u0017\u0014\u0004\u001aS!k\u0012\u0002w\u00155w\u0007\u001a\fV&i\nx";
        objectArray[29] = "|\u0004\u0011\f\fn=\u0015\u001d\f<\u0261FY\u0004ZQl*U@LA\u0014";
        objectArray[30] = "\u001c\u001a-j!'KX2{\u0018\u0010j\u007fB0%#F\u001e)gg<W";
        objectArray[31] = "7%jd\f>t6tin%b#L{\u001e9\u000betp\u0003=gi0f\u0013E";
        objectArray[32] = "q[\u0018\u000f/`%J]\u001bRw2GF\u0004;tH\u0014NX8*#I\u001aX-\u0010";
        objectArray[33] = "b& 2O,#7,2\u007f\u013aX{5d\u0012.4wqr\u0002V";
        objectArray[34] = "$^#\u000b~\npOf\u001f\u0003>P`@f:\n\"Ca\u0016n\u001bgW";
        objectArray[35] = "(u\u001cyR\u001a|!\u001a3-\u001cq*Kg@&u*KnW7\u007f*[nK\u0000\u0018wCn\u0014\u0017u3Ie]|gsKeLG},^\u0003RCt*F8H\u001caL\u001dcFL(6\\rJL\u0018|EeT@x>\u001b;L|";
        objectArray[36] = "=Z1Cc\u0018\u007f\re$c\u0014x@kOt\u001dKXkK{\u001coZv$,DmW3O{\u0006rF";
        objectArray[37] = "\u0011\u0011;qtsSFo\u0016n\u007f@\u000bX\u007ff~O\u0011o\u0016u-B\u0011a-orW";
        objectArray[38] = "%}Z\u000e\nfdlV\u000e:grao_Wc_pPQZ`\u001fb\u000eR\\}$xQG:,}{H\u0002Zn#%P>";
        objectArray[39] = "',\u0016%'Rf=\u001a%\u0017Sp0#tzWB-\u0011iw(bs\u0011sv\u0013x,\u0004\u0015'J{5Aue\u0014%-}";
        objectArray[40] = "!&CC}\u0010e,H\n\u0016\u0012w>q\u001bz\u0001zBQEz\u001b{yK\u001ao}";
        objectArray[41] = "W?F<\u0013U\u0015h\u0012[\u0002Y\u0014\u0005\u001a#*Z\u0006\"\u0010'mKW5\u001b:VQ\b }";
        objectArray[42] = "gmCIi\u0012&|OIY\u0003:kT\u0014?\u0014\u0019lS\u0005YSehMB7\u00101|F";
        objectArray[43] = "\u0014V\u001blF\u0018P\\\u0010%-\u001aBN68L\u001aONv*\u0012\u0019ISM0M\f/";
        objectArray[44] = "O~.\u0007\u001b{\r)z`\f\u001aAe([\u0007v\u001c|,\u000be+\r%.\u0002\tv\u0014!~`";
        objectArray[45] = "r\u0013M\u007f\u001e+0D\u0019\u0018\u000f'1+\u0017u\u001f\n \u0014\u0019x\u001cJ2J\u001a~\u0001q(\u0015\u000f\u0018";
        objectArray[46] = "\u001e@H`H\u000bPR\u001756\u0003MBe8P\u0010MXR\u001f_\nLZC%6\\\u0019\u0005T P\bM\u0003\u001e_";
        objectArray[47] = "I\\\t3M:\bM\u00053}/\u001e@\"n\u001c/\u0013@b|B,\u0015]Yf\u001d9s";
        objectArray[48] = "Vb\nZX\u0013\u00145^=F\u0015\u0013eCZ@\u000e\u0000`xYG\u001d\u000fa\\[ZrPt\u000eP[\u0002\u0004eKD";
        objectArray[49] = "Se<wz:\u0012t0wJ/\u0004y\u001c ,<\u0004c+Gqx\f`l)2,\u0018kW";
        objectArray[50] = "\u0002T\u0011\u0018\u007fXU\u0016\u000e\tFTI\u0005\u001f\u0015/W3V\u0017I,\tX\u000bCI93";
        objectArray[51] = "\n\u001b=KF\u001bN\u00116\u0002-\r\\\u0003\u0000rRI]\u00191IH\u0016H\u007f/MA\u0010PD5\u0012Tv";
        objectArray[52] = "k\u001f.;D@)Hz\\UL(2r:FL2\u0005U1[N4\u0005\u0015#\u0005M2\u0018.9ZXT";
        Object[] objectArray2 = objectArray;
        objectArray[53] = "iL6\u007f%<+\u001bb\u0018\u03b5]<Ns'g22Pvv[m4Lt$;/j\u0012l\u0018";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = SimpleView.i(l, l2);
            object = r[n];
            try {
                if (!(object instanceof String)) break block2;
                SimpleView.r[n] = clazz = Class.forName(s[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = SimpleView.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = SimpleView.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = SimpleView.i(l, l2);
        Object object = r[n];
        if (object instanceof String) {
            String string = s[n];
            int n2 = string.indexOf(8);
            Class clazz = SimpleView.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SimpleView.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SimpleView.e(clazz3, string2, clazz2)) != null) {
                    SimpleView.r[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SimpleView.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SimpleView.r[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SimpleView.j(533110453389528L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = SimpleView.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = SimpleView.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = SimpleView.i(l, l2);
        Object object = r[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = s[n];
                int n3 = string2.indexOf(8);
                clazz3 = SimpleView.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SimpleView.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SimpleView.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        SimpleView.r[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SimpleView.j(533110453389528L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SimpleView.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SimpleView.r[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SimpleView.j(533110453389528L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'M' || c == '\u00d0' || c == '\u00d9' || c == 'e') {
                field = SimpleView.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'M' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d0' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = SimpleView.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'k' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fe' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SimpleView.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/view/SimpleView" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(SimpleView.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
}

