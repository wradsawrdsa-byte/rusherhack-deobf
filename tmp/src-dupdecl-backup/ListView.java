/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.api.ui.window.view;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.ListView$ListItemView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class ListView<T extends ListItemContent>
extends WindowView {
    public T selectedItem;
    public Consumer<T> deleteCallback;
    @Nullable
    public ListView$Column sortColumn;
    public final List<ListView$Column> columns;
    public final ListView$ListItemView itemView;
    public final List<T> items;
    public boolean sortAscending;
    private static final long a = RusherhackImpl47.a(-1649414949659770670L, -3031157499457656740L, MethodHandles.lookup().lookupClass()).a(125178763387063L);
    private static final Object[] i = new Object[45];
    private static final String[] j = new String[45];

    public ListView(String string, Window iScrollable, List<T> list) {
        super(string, (Window)iScrollable2, new ArrayList());
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x730366A4C4D8L;
                    ListView listView = iScrollable2;
                    IScrollable iScrollable2 = iScrollable;
                    iScrollable = listView;
                    boolean bl2 = WindowView.invoke24();
                    IScrollable iScrollable3 = iScrollable;
                    IScrollable iScrollable4 = iScrollable;
                    IScrollable iScrollable5 = iScrollable;
                    ((ListView)iScrollable).columns = new ArrayList<ListView$Column>();
                    ((ListView)iScrollable).sortColumn = null;
                    ((ListView)iScrollable4).sortAscending = (3 >> 1) != 0;
                    ((ListView)iScrollable4).selectedItem = null;
                    ((ListView)iScrollable3).deleteCallback = null;
                    ((ListView)iScrollable3).items = list;
                    IScrollable iScrollable6 = iScrollable;
                    ((ListView)iScrollable).itemView = new ListView$ListItemView((ListView)iScrollable6, (Window)iScrollable2, iScrollable6, ((ListView)iScrollable6).items);
                    ((WindowView)iScrollable).add(((ListView)iScrollable).itemView);
                    boolean bl3 = bl2;
                    try {
                        try {
                            if (Setting.string87()) break block4;
                            if (!bl3) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw ListView.b(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw ListView.b(class_1513);
                    }
                }
                bl = true;
            }
            WindowView.field567(bl);
        }
    }

    public List<ListView$Column> getColumns() {
        long l = a ^ 0x1FD33F4A8094L;
        return this.columns;
    }

    public void setDeleteCallback(Consumer<T> object) {
        long l = a ^ 0x3BFF05322AEL;
        ListView listView = object2;
        Object object2 = object;
        object = listView;
        ((ListView)object).deleteCallback = object2;
    }

    public ListView$Column addColumn(String object, Comparator<T> comparator, double d) {
        long l = a ^ 0x29831CF0C487L;
        ListView listView = object2;
        Object object2 = object;
        object = listView;
        object2 = new ListView$Column((ListView)object, (String)object2, comparator, d);
        Object object3 = object2;
        ((ListView)object).columns.add((ListView$Column)object3);
        return object3;
    }

    @Nullable
    public T getSelectedItem() {
        long l = a ^ 0x129A6458A98DL;
        return this.selectedItem;
    }

    public void resort() {
        ListView listView;
        block11: {
            ListView listView2;
            block12: {
                ListView listView3;
                boolean bl;
                block9: {
                    block10: {
                        long l = a ^ 0x13D5CF73819AL;
                        bl = WindowView.invoke59();
                        listView2 = comparator;
                        try {
                            try {
                                listView3 = listView2;
                                if (!bl) break block9;
                                if (listView3.sortColumn != null) break block10;
                            }
                            catch (class_151 class_1512) {
                                throw ListView.b(class_1512);
                            }
                            return;
                        }
                        catch (class_151 class_1513) {
                            throw ListView.b(class_1513);
                        }
                    }
                    listView3 = listView2;
                }
                listView = listView3;
                Comparator comparator = listView3.sortColumn.getComparator();
                try {
                    try {
                        if (!bl) break block11;
                        if (listView.sortAscending) {
                        }
                        break block12;
                    }
                    catch (class_151 class_1514) {
                        throw ListView.b(class_1514);
                    }
                    listView2.items.sort(comparator);
                    return;
                }
                catch (class_151 class_1515) {
                    throw ListView.b(class_1515);
                }
            }
            listView = listView2;
        }
        listView.items.sort(comparator.reversed());
    }

    public ListView$Column addColumn(String object) {
        long l = a ^ 0x7424CF8A552EL;
        ListView listView = object2;
        Object object2 = object;
        object = listView;
        object2 = new ListView$Column((ListView)object, (String)object2);
        Object object3 = object2;
        ((ListView)object).columns.add((ListView$Column)object3);
        return object3;
    }

    public void sortByColumn(ListView$Column iNamed) {
        INamed iNamed2;
        block12: {
            block8: {
                block9: {
                    int n;
                    block10: {
                        block11: {
                            long l = a ^ 0x17356274D784L;
                            boolean bl = WindowView.invoke24();
                            ListView listView = iNamed3;
                            INamed iNamed3 = iNamed;
                            iNamed = listView;
                            try {
                                try {
                                    try {
                                        try {
                                            iNamed2 = iNamed;
                                            if (bl) break block8;
                                            if (((ListView)iNamed2).sortColumn != iNamed3) break block9;
                                        }
                                        catch (class_151 class_1512) {
                                            throw ListView.b(class_1512);
                                        }
                                        INamed iNamed4 = iNamed;
                                        INamed iNamed5 = iNamed4;
                                        n = ((ListView)iNamed4).sortAscending;
                                        if (bl) break block10;
                                    }
                                    catch (class_151 class_1513) {
                                        throw ListView.b(class_1513);
                                    }
                                    if (n != 0) break block11;
                                }
                                catch (class_151 class_1514) {
                                    throw ListView.b(class_1514);
                                }
                                n = 3 & 5;
                                break block10;
                            }
                            catch (class_151 class_1515) {
                                throw ListView.b(class_1515);
                            }
                        }
                        n = 0;
                    }
                    ((ListView)iNamed5).sortAscending = (n) != 0;
                    iNamed2 = iNamed;
                    break block12;
                }
                iNamed2 = iNamed;
            }
            INamed iNamed6 = iNamed;
            ((ListView)iNamed6).sortColumn = iNamed3;
            ((ListView)iNamed6).sortAscending = (4 ^ 5) != 0;
        }
        ((ListView)iNamed2).resort();
    }

    @Override
    public void renderViewContent(double d, double d2) {
        long l = a ^ 0x74467F955C7EL;
        this.getViewHandler().handleRenderViewContent(ListView.b("\u00f1", (Object)this, (long)2240844601164790032L, (long)l), d, d2);
    }

    @Nullable
    public ListView$Column getSortColumn() {
        long l = a ^ 0x72E8C1F5155EL;
        return this.sortColumn;
    }

    public double getColumnWidth(ListView$Column iNamed) {
        long l = a ^ 0x781E7A400D10L;
        ListView listView = iNamed2;
        INamed iNamed2 = iNamed;
        iNamed = listView;
        return ((ListView$Column)iNamed2).field609 / ((ListView)iNamed).getColumns().stream().mapToDouble(listView$Column -> {
            long l = a ^ 0x767F04F0AEE3L;
            return listView$Column.field609;
        }).sum() * ((WindowView)iNamed).getViewWidth();
    }

    public ListView$ListItemView getItemView() {
        long l = a ^ 0x6E354279275EL;
        return this.itemView;
    }

    public void setSelectedItem(ListItemContent windowContent) {
        long l = a ^ 0x26A1E6085897L;
        ListView listView = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = listView;
        ((ListView)windowContent).selectedItem = windowContent2;
    }

    public ListView$Column addColumn(String object, double d) {
        long l = a ^ 0x6FEC54E8CBF7L;
        ListView listView = object2;
        Object object2 = object;
        object = listView;
        object2 = new ListView$Column((ListView)object, (String)object2, d);
        Object object3 = object2;
        ((ListView)object).columns.add((ListView$Column)object3);
        return object3;
    }

    public boolean isSortAscending() {
        long l = a ^ 0x1B758CB7D82DL;
        return this.sortAscending;
    }

    static {
        ListView.c();
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 55;
            case 2 -> 34;
            case 3 -> 22;
            case 4 -> 7;
            case 5 -> 4;
            case 6 -> 60;
            case 7 -> 43;
            case 8 -> 29;
            case 9 -> 37;
            case 10 -> 58;
            case 11 -> 8;
            case 12 -> 52;
            case 13 -> 26;
            case 14 -> 31;
            case 15 -> 0;
            case 16 -> 3;
            case 17 -> 28;
            case 18 -> 50;
            case 19 -> 57;
            case 20 -> 5;
            case 21 -> 56;
            case 22 -> 51;
            case 23 -> 17;
            case 24 -> 59;
            case 25 -> 38;
            case 26 -> 10;
            case 27 -> 13;
            case 28 -> 46;
            case 29 -> 16;
            case 30 -> 61;
            case 31 -> 6;
            case 32 -> 25;
            case 33 -> 49;
            case 34 -> 20;
            case 35 -> 42;
            case 36 -> 12;
            case 37 -> 32;
            case 38 -> 1;
            case 39 -> 39;
            case 40 -> 44;
            case 41 -> 41;
            case 42 -> 9;
            case 43 -> 18;
            case 44 -> 27;
            case 45 -> 24;
            case 46 -> 40;
            case 47 -> 63;
            case 48 -> 23;
            case 49 -> 47;
            case 50 -> 2;
            case 51 -> 30;
            case 52 -> 48;
            case 53 -> 36;
            case 54 -> 54;
            case 55 -> 62;
            case 56 -> 11;
            case 57 -> 53;
            case 58 -> 33;
            case 59 -> 45;
            case 60 -> 15;
            case 61 -> 35;
            case 62 -> 19;
            default -> 21;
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
        ListView.j[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = i;
        i[0] = "'WI\u0013e\u0007;MKO\u007f\u0013+N\u0000^{\u001b-KZ\u0013v\u0002!\u000b[T9\u0005!KJR`\\>LKJ9>!VZk~\u0017?";
        objectArray[1] = Boolean.TYPE;
        ListView.j[1] = "java/lang/Boolean";
        objectArray[2] = "w\u007f\u001d`WNke\u001f<MZ{fT-IR}c\u000e`DKq#\u000f'\u000bLqc\u001e!R\u0015nd\u001f9\u000bwq~\u000e\u0018L^o)9!INuc";
        objectArray[3] = Double.TYPE;
        ListView.j[3] = "java/lang/Double";
        objectArray[4] = "n~hG!\u001dpvr\bi\u001dj|jO`\u0006*\\qH|\u001dizl";
        objectArray[5] = "\u001dD@`R>\u0001^B<H*\u0011]\t-L\"\u0017XS`A;\u001b\u0018R'\u000e<\u001bXC!We\u0004_B9\u000e\u001c\u001bXC!W\u001d\u001bSP";
        objectArray[6] = " \u001cj>\u0011l<\u0006hb\u000bx,\u0005#s\u000fp*\u0000y>\u0002i&@xyMn&\u0000i\u007f\u00147\u0018\u0007ct\fn\u0019\u0007hg+x!\nau\u0011[.\u001dh";
        objectArray[7] = Void.TYPE;
        ListView.j[7] = "java/lang/Void";
        objectArray[8] = "\u0001\u0017S\u001f:\\\u001d\rQC H\r\u000e\u001aR$@\u000b\u000b@\u001f)Y\u0007KAXf^\u0007\u000bP^?\u0007\u0018\fQFfe\u0007\u0016@g!L\u0019AxX;]'\u0011Q\\\u001e@\u000b\u0012";
        objectArray[9] = "+m\u0010\u00007Q5e\nOUM2x";
        objectArray[10] = "\u001c&,,\u000b\u0015\u0017)=cj\u001b\u001c\"99";
        objectArray[11] = "'}&\u0003\u001f\u0018'}1_\u0013\u0017=61A\u0013\u0002:Gc\u0018C";
        objectArray[12] = ")6h\u0001U=7>rN8'.'\u007f\u0012\u001a<,%";
        objectArray[13] = "\u0010\u007f\u0004Ww\u001d\u000ew\u001e\u0018*\u001c\b{\u0013[w,\u0015k\u0010Z<;\u000el\u0017W4";
        objectArray[14] = ")s\u0003ug97{\u0019::81w\u0014yg\u001f7`\u0010u$";
        objectArray[15] = "q\u000bFst/o\u0003\\<</u\tD{545>_V5/y\u0006UT/4x\u001eY}4";
        objectArray[16] = "\u0014\u000f&>\u001a0\b\u0015$b\u0000$\u0018\u0016os\u0004,\u001e\u00135>\t5\u0012S4yF2\u0012\u0013%\u007f\u001fk\u0018\u0012/d\r+\u000fS\ry\u001b12\t$}+*\u0015\t$~\u001c";
        objectArray[17] = "MTP\u0016\u0003YQNRJ\u0019MAM\u0019[\u001dEGHC\u0016\u0010\\K\bBQ_[KHSW\u0006\u0002AIYL\u0014BV\b`Q\u001fHMQtW\u001fXGHC";
        objectArray[18] = "\u001bDH\u0002!>\u0007^J^;*\u0017]\u0001O<9\u0011\u0018\\I'?\u001dXH\u0002\u0000.\u0000BFB4";
        objectArray[19] = "\u000bI}m#\u0000\fSx\u00145W\u001eKihO\u0007\n\u0016i}0K\u0019M.\u0014";
        objectArray[20] = "^6\u0004$XpS-\u0019|=e\u0003/\u001bbFr\u0002QF\u007fO#\u000b>KdR{n";
        objectArray[21] = "=?\u0013H\u0015qix\u0016Bv$j+*\u0012L#z\"\u0010@G2hG\u0017\u0016L7o8[\u0005\u0017p\u0006";
        objectArray[22] = "c_<X\u001a\u001e?H'Yz\u0006/\\Z\u0006\u0018\u0005+Z F\u0005\u001789";
        objectArray[23] = "\u0006Ae\u0013X\u0017\u0005J>A<C\u0006RR\u001apA\u0012@j\u0010<LWHp\u000fUY\u0002Gj}\r@\tNn\u001eQW\u0012O\u000e";
        objectArray[24] = "p.Q\u007f7p\"z@xKr%-V\"&H!-V+1L-&E\r,t0&\\:K)4r\u000b%w}sw\u0001Fqp42Y<1m&!:|)j5(@<4x&K\u0007)qh%4K:*/L";
        objectArray[25] = "QkDNB[VqA7O\u001dRktVC\u001e?3WMH\r\u0006p\u0012SQ";
        objectArray[26] = "\rU|hJ7Y\u0012yb)\u027e6\u0014|0\u0010t\n\u001d{=\u0010\u000b";
        objectArray[27] = "Se\b&/+\u0007\"\r,L\u017bh$\b~uhT-\u000fsu\u0017";
        objectArray[28] = "!\f}?`\u0017&\u0016xFwJ5\u0015Z=g@)\u0005r c-vPz\u007fs\u0011\u007fWw\u007f";
        objectArray[29] = "<.cw=Wu/ijAFh*Kt$Ql,io&S\u0005fga}Ljk||%)";
        objectArray[30] = "\u000eQy'\u0000\u0006GPs:|\u05397\u0013x;\u0005\u001bMSe)\u0016";
        objectArray[31] = "iKZ@\"\u000bnQ_9!\\{eS]3TaU4\u0007-\\aI\u000eV0^:.";
        objectArray[32] = "!__k\u0002{u\u0018Zaa\u04b8\u001a\u001e_3X8&\u0017X>XG'H\\ \b8k[\u0007ga";
        objectArray[33] = "r\u000fRL)ju\u0015W5/P#\u0011VX(m,\nX_Eog\u0000QXx`|\u000eV5";
        objectArray[34] = "|GS?g_-ZQd\u0000\f.H>fb\u00003Z\u0005;x\n\"$\u0007`i\\=\u0018\u000egd\\B";
        objectArray[35] = "Lf\u0007Z\tZCaP\u0000x\u03fa'$\u000eSA^\u001b-\t^A!";
        objectArray[36] = "+|3l\u0003k,f6\u0015\u0003<!t!x$8!}7|\u00042E\"c\u007fP:\"c-{\u001f";
        objectArray[37] = "\bBb/T\u0000\\\u0005g%7S^F\u0005\u007fZCsS=rSQI:g{\\\u0005OX5/M\u00023";
        objectArray[38] = "\nPQkO\u0003\rJT\u0012H^\u0000HZtX9ZVRtD\u0003\u000bKP/";
        objectArray[39] = "i\u0000\\>[mn\u001aYGL0}\u0019y S*b\u00032~O4c\u0019L7N>~";
        objectArray[40] = "O^\u0011mVw\u001eC\u0013616\rG\u0011bTM\u0018V\u0017eU|\u001b]L71";
        objectArray[41] = "6\u0007\f\u000b9R1\u001d\tr.\u0005<\u000f\t\u000e8\u0004\u0019\u001e\u000f\u0017U\u0002>\u0007\f\u0018(\u0016dS\u0018";
        objectArray[42] = "\u0005]\u001dS\u0007H\u0002G\u0018*\n\u000e\u0006]\b*U\u0011\u0006^\u0014\u0010\u0004\f\u0004\u0005";
        objectArray[43] = "n\u001a({\u0004y:]-qg*8\u001eO+\n:\n\u0003}6\u0007Eo\u0000i3\u0004?/\u001d{ g";
        Object[] objectArray2 = objectArray;
        objectArray[44] = "\u001e/|@6\nO2~\u001bQKG6m&aWRptIlLO(\u0011\u001b>\nZ%nW-Q\u001dL";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListView.i(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                ListView.i[n] = clazz = Class.forName(j[n]);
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
        Field field = ListView.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListView.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ListView.i(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = ListView.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListView.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListView.e(clazz3, string2, clazz2)) != null) {
                    ListView.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListView.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListView.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListView.j(766320687539873L, 0L);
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
        Method method = ListView.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListView.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ListView.i(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListView.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListView.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListView.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListView.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListView.j(766320687539873L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListView.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListView.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListView.j(766320687539873L, 0L);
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
            if (c == '\u00f1' || c == 'q' || c == 'N' || c == '\u00ba') {
                field = ListView.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'q' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'N' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListView.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ff' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListView.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/view/ListView" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListView.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

