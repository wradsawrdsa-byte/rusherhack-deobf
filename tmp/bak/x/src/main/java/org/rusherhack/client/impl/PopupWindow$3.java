/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.exceptions.AuthenticationException
 */
package org.rusherhack.client.impl;

import com.mojang.authlib.exceptions.AuthenticationException;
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
import org.rusherhack.client.RusherhackImpl43;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.impl.JsonSerializableImpl;
import org.rusherhack.client.impl.RusherhackImpl10;
import org.rusherhack.client.impl.ResizeableWindowImpl;
import org.rusherhack.client.impl.ResizeableWindowImpl3;
import org.rusherhack.client.impl.Rusherhack$75;
import org.rusherhack.client.impl.Rusherhack$76;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RusherhackImpl52;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class PopupWindow$3
extends PopupWindow {
    private final Timer field441;
    private final RusherhackImpl52 method36;
    private Rusherhack$76 field434;
    public final /* synthetic */ ResizeableWindowImpl field374;
    private final TextComponent field196;
    private final JsonSerializableImpl field447;
    private long field82;
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map j;
    private static final long[] k;
    private static final Long[] l;
    private static final Map m;
    private static final Object[] p;
    private static final String[] q;

    public PopupWindow$3(ResizeableWindowImpl window, boolean bl) {
        super(ElementBase.$("Authentication"), (Window)window, 250.0, 100.0);
        Object object;
        IScrollable iScrollable;
        long l;
        block9: {
            Window window2;
            block8: {
                boolean bl2;
                block6: {
                    CallSite callSite;
                    block7: {
                        l = b ^ 0x196DA7E6B8D5L;
                        callSite = PopupWindow$3.e("E", (long)-4620377335934782796L, (long)l);
                        PopupWindow$3 c_7E35EB = iScrollable;
                        iScrollable = window;
                        Window window3 = window = c_7E35EB;
                        long unused0 = 0x6E8F4745B8383E1DL ^ l;
                        ((PopupWindow$3)window).field374 = iScrollable;
                        PopupWindow$3.e("b", (Object)window3, null, (long)-4612288922645413150L, (long)l);
                        PopupWindow$3.e("b", (Object)window3, (long)PopupWindow$3.c("e", (int)23913, (long)(0x61BF4B34601F1FFBL ^ l)), (long)-4612962016865590159L, (long)l);
                        ((PopupWindow$3)window).field441 = new Timer();
                        PopupWindow$3.e("\u00e8", (Object)PopupWindow$3.e("\u00c1", (Object)window, (long)-4612344769349897921L, (long)l), (long)-4619287526544921213L, (long)l);
                        object = PopupWindow$3.e("\u00c1", (Object)window, (long)-4613451028178658516L, (long)l);
                        try {
                            bl2 = object instanceof SimpleView;
                            if (callSite != false) break block6;
                            if (!bl2) break block7;
                        }
                        catch (class_151 class_1512) {
                            throw PopupWindow$3.e("E", (Object)class_1512, (long)-4620080711174281619L, (long)l);
                        }
                        iScrollable = (SimpleView)object;
                        PopupWindow$3.e("\u00e8", (Object)iScrollable, (double)10.0, (long)-4613546242247974512L, (long)l);
                    }
                    try {
                        window2 = window;
                        ((PopupWindow$3)window).method36 = new RusherhackImpl52();
                        Window window4 = window;
                        ((PopupWindow$3)window4).field447 = new JsonSerializableImpl("", "");
                        if (callSite != false) break block8;
                        PopupWindow$3.e("\u00e8", (Object)PopupWindow$3.e("\u00c1", (Object)window2, (long)-4613444969272045202L, (long)l), (Object)PopupWindow$3.e("\u00c1", (Object)window, (long)-4612744801752819806L, (long)l), (long)-4613106444332026088L, (long)l);
                        bl2 = bl;
                    }
                    catch (class_151 class_1513) {
                        throw PopupWindow$3.e("E", (Object)class_1513, (long)-4620080711174281619L, (long)l);
                    }
                }
                if (!bl2) break block9;
                window2 = window;
            }
            PopupWindow$3.e("b", (Object)PopupWindow$3.e("\u00c1", (Object)window2, (long)-4612744801752819806L, (long)l), (2 ^ 3) != 0, (long)-4619643812213557449L, (long)l);
        }
        iScrollable = new ParagraphComponent(window);
        Window window5 = window;
        PopupWindow$3.e("\u00e8", (Object)window5, (Object)iScrollable, (long)-4619605864691339599L, (long)l);
        object = new TextComponent(window);
        PopupWindow$3.e("\u00e8", (Object)window5, (Object)object, (long)-4619605864691339599L, (long)l);
        Window window6 = window;
        long unused1 = 0x68505B77928C52E3L ^ l;
        ((PopupWindow$3)window).field196 = new TextComponent(window, (String)((Object)PopupWindow$3.e("E", "<enc:41865dc1>", (long)-4619517321833821890L, (long)l)));
        PopupWindow$3.e("\u00e8", (Object)window5, (Object)PopupWindow$3.e("\u00c1", (Object)window5, (long)-4619039779937523915L, (long)l), (long)-4619605864691339599L, (long)l);
        ComboContent comboContent = new ComboContent(window);
        PopupWindow$3.e("\u00e8", (Object)window5, (Object)comboContent, (long)-4619605864691339599L, (long)l);
        long unused2 = 0x313DC861F7A81725L ^ l;
        Window window7 = window;
        ButtonComponent buttonComponent = new ButtonComponent(window7, (String)((Object)PopupWindow$3.e("E", "Cancel", (long)-4618603266234400326L, (long)l)), ((PopupWindow$3)window7)::onClose);
        PopupWindow$3.e("\u00e8", (Object)comboContent, (Object)buttonComponent, (Object)PopupWindow$3.e("s", (long)-4619114421622245513L, (long)l), (long)-4618907447014520882L, (long)l);
        PopupWindow$3.e("E", () -> ((PopupWindow$3)window).lambda$new$2((ParagraphComponent)iScrollable, (TextComponent)object, comboContent), (long)-4613936219915188032L, (long)l);
    }

    @Override
    public void tick() {
        PopupWindow$3 c_7E35EB;
        block10: {
            block11: {
                long l = b ^ 0x3476530E07C5L;
                boolean bl = ResizeableWindowImpl3.field359();
                try {
                    try {
                        try {
                            try {
                                c_7E35EB = this;
                                if (!bl) break block10;
                                if (c_7E35EB.field434 == null) break block11;
                            }
                            catch (class_151 class_1512) {
                                throw PopupWindow$3.a(class_1512);
                            }
                            c_7E35EB = this;
                            if (bl) {
                            }
                            break block10;
                        }
                        catch (class_151 class_1513) {
                            throw PopupWindow$3.a(class_1513);
                        }
                        if (c_7E35EB.field441.passed(c_7E35EB.field82)) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw PopupWindow$3.a(class_1514);
                    }
                    this.field441.reset();
                    RusherhackImpl43.field33.submit(() -> {
                        PopupWindow$3 c_7E35EB;
                        block6: {
                            PopupWindow$3 c_7E35EB2;
                            long l;
                            block4: {
                                block5: {
                                    l = b ^ 0x777AFD4C23A5L;
                                    boolean bl = ResizeableWindowImpl3.invoke15();
                                    try {
                                        try {
                                            PopupWindow$3 c_7E35EB3 = this;
                                            c_7E35EB2 = c_7E35EB3;
                                            long unused0 = 0x42DF2A526886226FL ^ l;
                                            c_7E35EB3.field196.setText("Checking...");
                                            if (bl) break block4;
                                            if (!c_7E35EB2.invoke23()) break block5;
                                        }
                                        catch (class_151 class_1512) {
                                            throw PopupWindow$3.a(class_1512);
                                        }
                                        PopupWindow$3 c_7E35EB4 = this;
                                        c_7E35EB = c_7E35EB4;
                                        c_7E35EB4.onClose();
                                        break block6;
                                    }
                                    catch (class_151 class_1513) {
                                        throw PopupWindow$3.a(class_1513);
                                    }
                                }
                                c_7E35EB2 = this;
                            }
                            c_7E35EB = c_7E35EB2;
                            long unused1 = 0x27CE493F3EDD419CL ^ l;
                            c_7E35EB2.field196.setText(RusherhackImpl26.field571("<enc:1c4f3b3d>"));
                        }
                        c_7E35EB.field441.reset();
                    });
                }
                catch (class_151 class_1515) {
                    throw PopupWindow$3.a(class_1515);
                }
            }
            c_7E35EB = this;
        }
        super.tick();
    }

    /*
     * Loose catch block
     */
    private /* synthetic */ void lambda$new$2(ParagraphComponent paragraphComponent, TextComponent iScrollable, ComboContent comboContent) {
        long l = b ^ 0x635626ABA2DDL;
        CallSite callSite = PopupWindow$3.e("E", (long)-6488304279386528518L, (long)l);
        PopupWindow$3 c_7E35EB = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = c_7E35EB;
        try {
            block12: {
                block13: {
                    IScrollable iScrollable3;
                    block15: {
                        block16: {
                            block14: {
                                if (callSite == false) break block12;
                                IScrollable iScrollable4 = iScrollable;
                                PopupWindow$3.e("b", (Object)iScrollable4, (Rusherhack$76)((Object)PopupWindow$3.e("\u00e8", (Object)PopupWindow$3.e("\u00c1", (Object)iScrollable4, (long)-6489201053820056730L, (long)l), (long)-6489823297928479847L, (long)l)), (long)-6488102035742959382L, (long)l);
                                if (PopupWindow$3.e("\u00c1", (Object)iScrollable4, (long)-6488102035742959382L, (long)l) == null) break block13;
                                break block14;
                                try {} catch (Throwable throwable) {
                                    throw PopupWindow$3.e("E", (Object)throwable, (long)-6491280075913184155L, (long)l);
                                }
                            }
                            iScrollable3 = iScrollable;
                            if (callSite == false) break block15;
                            break block16;
                            try {} catch (Throwable throwable) {
                                throw PopupWindow$3.e("E", (Object)throwable, (long)-6491280075913184155L, (long)l);
                            }
                        }
                        try {
                            block17: {
                                if (PopupWindow$3.e("\u00c1", (Object)PopupWindow$3.e("\u00c1", (Object)iScrollable3, (long)-6488102035742959382L, (long)l), (long)-6489891677305178624L, (long)l) == null) break block13;
                                break block17;
                                try {} catch (Throwable throwable) {
                                    throw PopupWindow$3.e("E", (Object)throwable, (long)-6491280075913184155L, (long)l);
                                }
                            }
                            long unused0 = 0x71E749AB6DE8E844L ^ l;
                            IScrollable iScrollable5 = iScrollable;
                            PopupWindow$3.e("b", (Object)iScrollable5, (long)((long)PopupWindow$3.e("\u00c1", (Object)PopupWindow$3.e("\u00c1", (Object)iScrollable, (long)-6488102035742959382L, (long)l), (long)-6491356647093581333L, (long)l) * PopupWindow$3.c("e", (int)20578, (long)(0x2D71A7F1B1B608F9L ^ l))), (long)-6488828035371467143L, (long)l);
                            PopupWindow$3.e("\u00e8", (Object)paragraphComponent, (Object)PopupWindow$3.e("E", "Please go to aka.ms/remoteconnect and enter the code below to authenticate.", (long)-6489943286882575438L, (long)l), (long)-6489471120295277088L, (long)l);
                            long unused1 = 0x404BDE7AC240C8F7L ^ l;
                            PopupWindow$3.e("\u00e8", (Object)iScrollable2, (Object)("Code: " + (String)((Object)PopupWindow$3.e("\u00c1", (Object)PopupWindow$3.e("\u00c1", (Object)iScrollable5, (long)-6488102035742959382L, (long)l), (long)-6489891677305178624L, (long)l))), (long)-6489471120295277088L, (long)l);
                            iScrollable3 = iScrollable;
                        }
                        catch (Throwable throwable) {
                            throw PopupWindow$3.e("E", (Object)throwable, (long)-6491280075913184155L, (long)l);
                        }
                    }
                    long unused2 = 0x44DAAA2AA1CF1CEFL ^ l;
                    PopupWindow$3.e("\u00e8", (Object)PopupWindow$3.e("\u00c1", (Object)iScrollable3, (long)-6490349031449821891L, (long)l), (Object)PopupWindow$3.e("E", "<enc:44474e84>", (long)-6490717017285733578L, (long)l), (long)-6489471120295277088L, (long)l);
                    long unused3 = 0x2476CDC8E8C96D0L ^ l;
                    IScrollable iScrollable6 = iScrollable;
                    ButtonComponent buttonComponent = new ButtonComponent((Window)iScrollable6, (String)((Object)PopupWindow$3.e("E", "Check", (long)-6489943286882575438L, (long)l)), () -> {
                        PopupWindow$3 c_7E35EB;
                        long l;
                        block5: {
                            block6: {
                                l = b ^ 0x262DCD9076D8L;
                                boolean bl = ResizeableWindowImpl3.invoke15();
                                try {
                                    try {
                                        PopupWindow$3 c_7E35EB2 = this;
                                        c_7E35EB = c_7E35EB2;
                                        c_7E35EB2.field441.reset();
                                        long unused0 = 0x1EC98FEB6C01D45L ^ l;
                                        c_7E35EB2.field196.setText(RusherhackImpl26.field571("<enc:68d57037>"));
                                        if (bl) break block5;
                                        if (c_7E35EB.invoke23()) {
                                        }
                                        break block6;
                                    }
                                    catch (class_151 class_1512) {
                                        throw PopupWindow$3.a(class_1512);
                                    }
                                    this.onClose();
                                    return;
                                }
                                catch (class_151 class_1513) {
                                    throw PopupWindow$3.a(class_1513);
                                }
                            }
                            c_7E35EB = this;
                        }
                        long unused1 = 0x3AF374356FCE53C8L ^ l;
                        c_7E35EB.field196.setText("C$}1}+ser*feu0`-q+`,w$`,{+:k:");
                    });
                    long unused4 = 0x6D7A6B8A661909E6L ^ l;
                    IScrollable iScrollable7 = iScrollable;
                    iScrollable2 = new ButtonComponent((Window)iScrollable7, (String)((Object)PopupWindow$3.e("E", "<enc:f22cf0e>", (long)-6490717017285733578L, (long)l)), () -> {
                        long l = b ^ 0x456BEFE3F7C3L;
                        Globals.mc.field_1774.method_1455(this.field434.field623);
                    });
                    ComboContent comboContent2 = comboContent;
                    PopupWindow$3.e("\u00e8", (Object)comboContent2, (Object)iScrollable2, (Object)PopupWindow$3.e("s", (long)-6490283189014139521L, (long)l), (long)-6490212502309823034L, (long)l);
                    PopupWindow$3.e("\u00e8", (Object)comboContent2, (Object)buttonComponent, (Object)PopupWindow$3.e("s", (long)-6490283189014139521L, (long)l), (long)-6490212502309823034L, (long)l);
                    try {
                        PopupWindow$3.e("\u00e8", (Object)PopupWindow$3.e("E", (long)-6490527536759432886L, (long)l), (Object)PopupWindow$3.e("\u00c1", (Object)PopupWindow$3.e("\u00c1", (Object)iScrollable, (long)-6488102035742959382L, (long)l), (long)-6489313603425316599L, (long)l), (long)-6488767785235505906L, (long)l);
                        PopupWindow$3.e("\u00e8", (Object)PopupWindow$3.e("\u00c1", (Object)PopupWindow$3.e("s", (long)-6491189584990881010L, (long)l), (long)-6489123759595317188L, (long)l), (Object)PopupWindow$3.e("\u00c1", (Object)PopupWindow$3.e("\u00c1", (Object)iScrollable, (long)-6488102035742959382L, (long)l), (long)-6489891677305178624L, (long)l), (long)-6489004573286938463L, (long)l);
                        return;
                    }
                    catch (Throwable throwable) {
                        long unused5 = 0x86B32AD5E87B6D2L ^ l;
                        Object[] objectArray = new Object[5 >> 2];
                        objectArray[5 >> 3] = throwable;
                        PopupWindow$3.e("\u00e8", (Object)PopupWindow$3.e("s", (long)-6490407955009314138L, (long)l), (Object)PopupWindow$3.e("E", "R$})q!41{e{5q+4'f*c6q75", (long)-6489943286882575438L, (long)l), (Object)objectArray, (long)-6491055640312904582L, (long)l);
                        return;
                    }
                }
                long unused6 = 0x18D225C0B0003BC3L ^ l;
                PopupWindow$3.e("\u00e8", (Object)PopupWindow$3.e("s", (long)-6490407955009314138L, (long)l), (Object)PopupWindow$3.e("E", "<enc:48528d5d>", (long)-6490717017285733578L, (long)l), (long)-6491013832368836563L, (long)l);
                long unused7 = 0x32D862798DFC471FL ^ l;
                PopupWindow$3.e("\u00e8", (Object)paragraphComponent, (Object)PopupWindow$3.e("E", "Failed to connect!", (long)-6489943286882575438L, (long)l), (long)-6489471120295277088L, (long)l);
            }
            return;
        }
        catch (Throwable throwable) {
            long unused8 = 0x6DE2194218941FA5L ^ l;
            Object[] objectArray = new Object[2 ^ 3];
            objectArray[3 & 4] = throwable;
            PopupWindow$3.e("\u00e8", (Object)PopupWindow$3.e("s", (long)-6490407955009314138L, (long)l), (Object)PopupWindow$3.e("E", "<enc:62cb645d>", (long)-6490717017285733578L, (long)l), (Object)objectArray, (long)-6491055640312904582L, (long)l);
            long unused9 = 0x66854031387BE48FL ^ l;
            PopupWindow$3.e("\u00e8", (Object)paragraphComponent, (Object)PopupWindow$3.e("E", "Failed to connect!", (long)-6489943286882575438L, (long)l), (long)-6489471120295277088L, (long)l);
            return;
        }
    }

    /*
     * Loose catch block
     */
    public boolean invoke23() {
        boolean bl;
        block34: {
            block35: {
                PopupWindow$3 c_7E35EB;
                boolean bl2;
                long l;
                block27: {
                    boolean bl3;
                    block32: {
                        block33: {
                            block30: {
                                block31: {
                                    block28: {
                                        block29: {
                                            block36: {
                                                l = b ^ 0x11AB17426E58L;
                                                bl2 = ResizeableWindowImpl3.field359();
                                                c_7E35EB = c_6E6A9B;
                                                try {
                                                    if (RusherhackImpl10.string81) {
                                                        long unused0 = 0x20AD678879DE01ADL ^ l;
                                                        RusherhackImpl49.field591.info(RusherhackImpl26.field571("6+#g:&9&0\"%gf"));
                                                    }
                                                }
                                                catch (AuthenticationException authenticationException) {
                                                    throw PopupWindow$3.a(authenticationException);
                                                }
                                                PopupWindow$3 c_7E35EB2 = c_7E35EB;
                                                Rusherhack$75 c_6E6A9B = c_7E35EB2.method36.field370(c_7E35EB2.field434.string85);
                                                try {
                                                    if (RusherhackImpl10.string81) {
                                                        long unused1 = 0x5291BA0D87B65B25L ^ l;
                                                        RusherhackImpl49.field591.info("u)`ey$z$s fe&");
                                                    }
                                                }
                                                catch (AuthenticationException authenticationException) {
                                                    throw PopupWindow$3.a(authenticationException);
                                                }
                                                if (c_6E6A9B == null) break block27;
                                                bl3 = RusherhackImpl10.string81;
                                                if (!bl2) break block28;
                                                break block36;
                                                try {} catch (AuthenticationException authenticationException) {
                                                    throw PopupWindow$3.a(authenticationException);
                                                }
                                            }
                                            try {
                                                block37: {
                                                    if (!bl3) break block29;
                                                    break block37;
                                                    try {} catch (AuthenticationException authenticationException) {
                                                        throw PopupWindow$3.a(authenticationException);
                                                    }
                                                }
                                                long unused2 = 0x739E5AAA8270A4A0L ^ l;
                                                RusherhackImpl49.field591.info(RusherhackImpl26.field571("6+#g:&9&0\"%gd"));
                                            }
                                            catch (AuthenticationException authenticationException) {
                                                throw PopupWindow$3.a(authenticationException);
                                            }
                                        }
                                        c_7E35EB.method36.string158(c_6E6A9B);
                                        bl3 = RusherhackImpl10.string81;
                                    }
                                    if (!bl2) break block30;
                                    try {
                                        block38: {
                                            if (!bl3) break block31;
                                            break block38;
                                            try {} catch (AuthenticationException authenticationException) {
                                                throw PopupWindow$3.a(authenticationException);
                                            }
                                        }
                                        long unused3 = 0x6FDA5FFF982B1D88L ^ l;
                                        RusherhackImpl49.field591.info("u)`ey$z$s fe ");
                                    }
                                    catch (AuthenticationException authenticationException) {
                                        throw PopupWindow$3.a(authenticationException);
                                    }
                                }
                                RusherhackImpl49.field381.invoke44().string76(c_7E35EB.field447);
                                bl3 = RusherhackImpl10.string81;
                            }
                            if (!bl2) break block32;
                            try {
                                block39: {
                                    if (!bl3) break block33;
                                    break block39;
                                    try {} catch (AuthenticationException authenticationException) {
                                        throw PopupWindow$3.a(authenticationException);
                                    }
                                }
                                long unused4 = 0x296CD5EC2D6EE1E6L ^ l;
                                RusherhackImpl49.field591.info(RusherhackImpl26.field571("6+#g:&9&0\"%gb"));
                            }
                            catch (AuthenticationException authenticationException) {
                                throw PopupWindow$3.a(authenticationException);
                            }
                        }
                        bl3 = true;
                    }
                    return bl3;
                }
                try {
                    try {
                        bl = RusherhackImpl10.string81;
                        if (!bl2) break block34;
                        if (bl) {
                        }
                        break block35;
                    }
                    catch (AuthenticationException authenticationException) {
                        throw PopupWindow$3.a(authenticationException);
                    }
                    long unused5 = 0x219F4F5F81900EB9L ^ l;
                    RusherhackImpl49.field591.info("u)`ey$z$s fe\"");
                }
                catch (AuthenticationException authenticationException) {
                    Object[] objectArray = new Object[3 >> 1];
                    objectArray[5 >> 3] = authenticationException;
                    PopupWindow$3.e("\u00e8", (Object)RusherhackImpl49.field591, (Object)authenticationException.getMessage(), (Object)objectArray, (long)7597099456906086655L, (long)l);
                    long unused6 = 0x3FCE84EDACFE6E14L ^ l;
                    c_7E35EB.field374.field319("Failed to add Minecraft account: " + authenticationException.getMessage());
                    return (4 ^ 5) != 0;
                }
                catch (Throwable throwable) {
                    long unused7 = 0x54F0D0ADD36A0143L ^ l;
                    Object[] objectArray = new Object[5 >> 2];
                    objectArray[3 >> 2] = throwable;
                    PopupWindow$3.e("\u00e8", (Object)RusherhackImpl49.field591, (Object)RusherhackImpl26.field571("<enc:276ccfec>"), (Object)objectArray, (long)7597099456906086655L, (long)l);
                }
            }
            bl = false;
        }
        return bl;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static String d(byte[] byArray) {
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5BEA;
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])j.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/PopupWindow$3", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            PopupWindow$3.e[n2] = PopupWindow$3.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PopupWindow$3.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PopupWindow$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7D65;
        if (PopupWindow$3.l[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = k[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])m.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/PopupWindow$3", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            PopupWindow$3.l[n2] = l4;
        }
        return PopupWindow$3.l[n2];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = PopupWindow$3.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PopupWindow$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int G(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (q[n3] != null) {
            return n3;
        }
        Object object = p[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 41;
            case 1 -> 36;
            case 2 -> 58;
            case 3 -> 56;
            case 4 -> 49;
            case 5 -> 29;
            case 6 -> 35;
            case 7 -> 62;
            case 8 -> 14;
            case 9 -> 32;
            case 10 -> 40;
            case 11 -> 20;
            case 12 -> 22;
            case 13 -> 37;
            case 14 -> 47;
            case 15 -> 25;
            case 16 -> 39;
            case 17 -> 1;
            case 18 -> 8;
            case 19 -> 61;
            case 20 -> 57;
            case 21 -> 34;
            case 22 -> 27;
            case 23 -> 45;
            case 24 -> 13;
            case 25 -> 5;
            case 26 -> 9;
            case 27 -> 31;
            case 28 -> 44;
            case 29 -> 2;
            case 30 -> 48;
            case 31 -> 26;
            case 32 -> 10;
            case 33 -> 19;
            case 34 -> 0;
            case 35 -> 59;
            case 36 -> 7;
            case 37 -> 12;
            case 38 -> 18;
            case 39 -> 28;
            case 40 -> 52;
            case 41 -> 16;
            case 42 -> 17;
            case 43 -> 38;
            case 44 -> 15;
            case 45 -> 42;
            case 46 -> 60;
            case 47 -> 11;
            case 48 -> 46;
            case 49 -> 54;
            case 50 -> 51;
            case 51 -> 63;
            case 52 -> 33;
            case 53 -> 3;
            case 54 -> 50;
            case 55 -> 30;
            case 56 -> 6;
            case 57 -> 21;
            case 58 -> 4;
            case 59 -> 53;
            case 60 -> 24;
            case 61 -> 43;
            case 62 -> 55;
            default -> 23;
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
        PopupWindow$3.q[n3] = new String(cArray);
        return n3;
    }

    private static void i() {
        Object[] objectArray = p;
        p[0] = "^5e\rv6B/gQl\"R,,@h*T)v\rm.A+,\u02bd";
        objectArray[1] = "%u;#\u0000\"9o9\u007f\u001a6)lrn\u001d%/))y\u001b;9)\bd\u001f28";
        objectArray[2] = "Me\u0002C\u0005uFj\u0013\f\u007fqUk\u0003CIuB";
        objectArray[3] = Boolean.TYPE;
        PopupWindow$3.q[3] = "java/lang/Boolean";
        objectArray[4] = "@)\u001f)qq\\3\u001dukeL0VdomJ5\f)btFu\rn-sF5\u001cht*L4\u0016sfj[u\u001bhnt@5\u001diw*{>\u0000s@kB+\u0017ifj[";
        objectArray[5] = "b \ni\bN~:\b5\u0012Zn9C$\u0016Rh<\u0019i\u0013V}>C\u0086";
        objectArray[6] = "<`<\u0006L57o-I1-$h$\u0000";
        objectArray[7] = Void.TYPE;
        PopupWindow$3.q[7] = "java/lang/Void";
        objectArray[8] = "8\u0011>v\u00068$\u000b<*\u001c,4\bw;\u0018$2\r-v\u001d '\u000fw\u038b";
        objectArray[9] = "/V/:9i3L-f#}#Ofw'u%J<:*l)\n=}eY,A%q%h\u0002E;q";
        objectArray[10] = "O\u000b\u0010\\t9S\u0011\u0012\u0000n-C\u0012Y\u0011j%E\u0017\u0003\\g<IW\u0011\u0017g8U\u000b\u0012\\q%N\u001d\u0018\u0005(\u001cO\t\u0002\u0002Q%N\u001d\u0018\u0005";
        objectArray[11] = "g\u0011cBS=y\u0019y\r\u001e'c\u0013`Q\u000f-c\u0004;f\u0005-n\u0005aL\u000f\u001bh\u0002cJ\u001e-";
        objectArray[12] = "\u0018T[\\7I\u0013[J\u0013KP\u001c[L_u@";
        objectArray[13] = "{6L\u0003l6e>VL!,\u007f4O\u00100&\u007f#\u0014$77d%_";
        objectArray[14] = "/C>_\u0007\u00113Y<\u0003\u001d\u0005#Zw\u0012\u0019\r%_-_\u001c\t0]w\u047b";
        objectArray[15] = Double.TYPE;
        PopupWindow$3.q[15] = "java/lang/Double";
        objectArray[16] = Long.TYPE;
        PopupWindow$3.q[16] = "java/lang/Long";
        objectArray[17] = "U\u001cv*_hI\u0006tvE|Y\u0005?gAt_\u0000e*\u0179";
        objectArray[18] = "x\"Q\u0005w\u0003d8SYm\u0017t;\u0018Hi\u001fr>B\u0005l\u001bg<\u0018\u01f3";
        objectArray[19] = "h\u0017%b2\u0011t\r'>(\u0005d\u000el/,\rb\u000b6b)\tw\tl\u0430";
        objectArray[20] = "^@Y\u001es\u0019BZ[Bi\rRY\u0010Sm\u0005T\\J\u001e\u045e";
        objectArray[21] = "Tx}\u00036mHb\u007f_,yXa4N+j^$vB#\u007fRd}\u0003\rTTm";
        objectArray[22] = "\u001a6\u0011F\u000fTo\u0016\u001aI\u001e\u001b\u000e\u0018\u0011B\u001aAz";
        objectArray[23] = "{B*\tA\u0014gX(U[\u0000w[cD_\bq^9\tZ\fd\\c\u017d";
        objectArray[24] = "]o\u0011df3Au\u00138|'QvX){4W3\u001a%s![s\u0011dX)Uz\u00138";
        objectArray[25] = "D\u0005`\u0013i;X\u001fbOs/H\u001c)^w'N\u0019s\u0013r#[\u001b)V";
        objectArray[26] = "Kii\f\u0011\u0010BgjER\u001e]rlN\u0015\u001d\u0006c|A\u0019\u000f\\okL\u000fQispJ\u0019\u0011\\ogC\b\u0016GhAZ\u001f\u001aXrmM\u0012";
        objectArray[27] = "OiSIw7SsQ\u0015m#Cp\u001a\u0004i+Eu@Il/Pw\u001a1";
        objectArray[28] = "~-U1\f>~-Bm\u00001dfBs\u0000$c\u0017\u0012/X";
        objectArray[29] = "\u0017\u0010s\u001afr\u0017\u0010dFj}\r[dXjh\n*4\u0005;";
        objectArray[30] = "\u0011']:b\u000e\r=_fx\u001a\u001d>\u0014w|\u0012\u001b;N:q\u000b\u0017{O}>\f\u0017;^{gU\u001d:T`u\u0015\n{y{}\u0019\u0011\u0016Uzd\u001e\u0010!";
        objectArray[31] = "%%,X0k9?.\u0004*\u007f)<e\u0015.w/9?X#n#y>\u001fli#9/\u001950)8%\u0002'p>y\u001c\u001f,z% \b\u0019,j/9?";
        objectArray[32] = "\u0013\f\u0000\"_@\u000f\u0016\u0002~ET\u001f\u0015IoA\\\u0019\u0010\u0013\"LE\u0015P\u0012e\u0003B\u0015\u0010\u0003cZ\u001b\u001f\u0011\txH[\bP$c@W\u0013=\bbYP\u0012\nCMCV\u0014\u0011\u0015_DQ\u0019";
        objectArray[33] = "\u007f.\u001cv|\fp;DB\u0000+";
        objectArray[34] = "\u0005$\u001dYZ/\u0005$\n\u0005V \u001fo\n\u001bV5\u0018\u001eXB\u0001";
        objectArray[35] = "\u0017\u0012LV\u0002x\u0017\u0012[\n\u000ew\rY[\u0014\u000eb\n(\tMY5\u001a\u001bY\u000b\u001cNHB\u0000";
        objectArray[36] = Integer.TYPE;
        PopupWindow$3.q[36] = "java/lang/Integer";
        objectArray[37] = "\u001b21\u001c]\u007f\u0007(3@Gk\u0017+xQCc\u0011.\"\u001cNz\u001dn\u0011^@h\u0015,%";
        objectArray[38] = "y1\u0014( )e+\u0016t:=u(]e>5s-\u0007(3,\u007fm\u0006o|+\u007f-\u0017i%r`*\u0016q|\u000f\u007f.\u0003j7\n\u007f&\u0004";
        objectArray[39] = "\u001b~S=_\u0003\u0007dQaE\u0017\u0017g\u001apA\u001f\u0011b@=L\u0006\u001d\"Az\u0003\u0001\u001dbP|ZX\u0002eQd\u0003!\u001dbP|Z \u001diC";
        objectArray[40] = "E3a\u000e%\u0004N<pAD\nE7t\u001b";
        objectArray[41] = "\u001a<,\u000egZH\"b\u0007\u0007OX*w\u0002{4\u0015>l\u0005l\f\u0015zw\u0002\u0007\u0005L~+\u0004`JJ<{c";
        objectArray[42] = "\u0002\u0005cPh_\u0017\u0016{0\u041f$\u001c\u0001<Zc\u0019\u0003\u0012<";
        objectArray[43] = "C%$z,\u0013V6<\u001a\u0454hN&9h \u0019M>3s";
        objectArray[44] = "\u001anlm\u007fh\u000f}t\r\u0430\u0013\u0012oml%u\u0001g2}";
        objectArray[45] = "[R\u000e&ECXJ\u0004=(\u03f82\u0007\u001d6UHBX\u000b5C";
        objectArray[46] = "g\u001c%7\u0017\u0010kRd?z\u03d6ZVvh\u0014D'\u000ez:\u0016}";
        objectArray[47] = "))N}Rn6:N\u0017@:(<\u001b{89j-\u0017(\\/o$I\u0017\u00021b)OjZ=0+v";
        objectArray[48] = "u>\u001dY[G\u007fh\u0007A?Z\u007f,\u001eOSh,oE(Y\u0004wm\u0005\u0018\u0002\u0001l`~\u0015\u0005\u0005~>@H\u000fN`P";
        objectArray[49] = ";dFly,.w^\f\u0130W55\u001e3|8f`\u0018l";
        objectArray[50] = "49\u000bC<\u0012':\u0017OG\u00f1_8\n\u0018*K1j\u0014V#";
        objectArray[51] = "\u0012\u0001Kb(;\u0010@[o\u0014\u0324y\u0014]fuj\u001f\u0007U9dQDB\flzo\u0019HGr\u0014";
        objectArray[52] = "X~&`*)\u0006u-lD=V8,l(\u000f\u0002xq6DdR&1q4;D%'\u000byb\u0001(\"5$hJ6L";
        objectArray[53] = "t\\8^Moy\u0001:B6`v\\%Ia7(\u000e}%U4}Z/T\u000b?vV";
        objectArray[54] = "\"y3s[\u007f}0sv\"\u02a7M|\"(_t=#4+I\u000epzq&L0-p:8\"";
        objectArray[55] = "\u000f2$R\u001a$\u0006>'\\k\u0093o5+^\nr\t&#\u0001\u001bIRczT\u0005w\u000fi1Jk";
        objectArray[56] = "\u0004@e#NA\u0007Xo8#\u0109mO$4\u001eK]\u0014!/\u0013";
        objectArray[57] = "-g4\fqFmh,\n\u000b]9\u007f\u0007\u0004mZ9e0;bJ8b*\f\u000bLmi-\\oZh`sc6\u001cno\"]k\u0016%qL";
        objectArray[58] = "<,;r7Zd!8?\u0006Rdz}]gE|\u001d{dlNylpxmT";
        objectArray[59] = "\u0007\u0006[k[\u001d\u0012\u0015C\u000b\u0298f\u0003\u0007XaK\u000b\n\u000b[o";
        objectArray[60] = "y5/F:#j63JA\u012c\u0012;,]'q*;hF \u001a#bl\u001a&}ld.JA";
        objectArray[61] = " +\u0017=q958\u000f]\u014fB~#A3)?&/\u00131\u0010";
        objectArray[62] = "i\u0007m\f9j/P5\u0014Xl?G\t\u0004(kR\u0007<\u000b%m\"X*\b3\u0017o\u0001o\u00056)2\u000b$\u001bX";
        objectArray[63] = "!\u0012\u001a\n\u0002]-Q\u0010\f;\u03fcM\u0000\u0016G\u0004\r$\fUM\u0002";
        objectArray[64] = "Q\u0011k\u0011\b<R\ta\ne\u05298Dx\u0001\u00187H\u001bn\u0002\u000e";
        objectArray[65] = "[u\u001d[\u000b\u0003XvBYi\u0016e2\u0015D\u0014@\u0015m\u0003G\u0002:Yg\u001e[\u0013J\u0006q\u001dMi";
        objectArray[66] = "\u0015Qp\u0001`9\u001c]s\u000f\u0011\u03f3u\u0006}\tl.\u0005Yk\nzT\u0017\u0000y\u0019.j\rCn\u0010\u0011";
        objectArray[67] = "JGHIpVCKKG\u0001\u0161*EEYsV[F]Sh;";
        objectArray[68] = "\u0000\n\u0003(K\u0016\fI\t.r\u0268l\u001f\bj\u0010C\u0006\u001dIz\u001d\u007f";
        objectArray[69] = "\u001aYi,>c\u0013\u000e!xY{\u0012\r\u0012$?n\u0013\u0007%C=o\u0006\u00014shv\u0014QY&%oA\r(!0h\u000fadyc~\u0010_9s(`~";
        objectArray[70] = "\u0012>*a|M\u00151&>\u000eQ\u0014o?P2Y\u0010|\" mO\u0013jXm4\n\u001eof0>A\u0000\u0001";
        objectArray[71] = "E\u001ek>XHG_{3d\u039f.]tm\n\u001bS\u0005x?\b";
        objectArray[72] = " +\u001b\u001fD!,h\u0011\u0019}\u0564L5VRL:12Y^\u0013";
        objectArray[73] = "\t\u0002o\u0004RH\u0005I(D4\u0015\u0002\u0004w\u001aX'QF'}S\u001e\f\ts\u0005YH\u0016\u0011\u0017";
        objectArray[74] = "+1\u007f^\u000f#,$x\u0010c\b\u000f\u0002B=c720=\r\u00120'7s";
        objectArray[75] = "\b#J\u0019DM\u001d0Ry\u01f26Wu\u0015\u001cDK\u0011\"M\u0004";
        objectArray[76] = "(5WG$Ej+\u001dBB\u04d8\u0013tL\u0018?Tc+Z\u001b)./!G\u00078^p7D\u0011B";
        objectArray[77] = "\u001dmCN\u001e=\b~[.\u03c3F\u0016>\\\u0017\u00067Iw\u001c\u0012";
        objectArray[78] = "p/ \u0013\u0017jh|-\u0007o?|>Y\u0004\u0014+x-qiS9s?f\u0019\f/p)\u001c";
        objectArray[79] = "^\u0004B\u007f\u0013tA\u0017B\u0015\u0003$_\u0007\u0006\u0015Ds\u001e\u0006\u0014+\u0019yU\u0018z";
        objectArray[80] = "36:o}[4960\u000fK)s/$\u000f\u001a:k5$\u007fE,h#^2\u001cie&`o\u0016\"{H";
        objectArray[81] = "F\u001f\u001f\u0014VQJ@Q\u0014,\u0003RUH\u000b,RAMR\u000b\\\rWNDqB\u001e\u0012MTMW\nZ\u0013/L\u0016TDA\u0011\u0011\u001c\u001fZ/";
        objectArray[82] = "E\u0018F_ekV\u0010\u0019N^\u0133)IB\u000f04T\u0011N]2";
        objectArray[83] = "<N\u00120'8dC\u0011}\u0016#o\u0013c&p6n\u0019TAr7{\u001fEq'.iO(|,po\u0011\u0016!&;q\u007f";
        objectArray[84] = "|In\u0001y\u0004iZvaq\u007f!^4\u001ac\u001f}_7[\u0018Fe\u001er\u001ax\u001ad\u001d3a";
        objectArray[85] = "X:u\"N\u001e[\"\u007f9#\u01ed1+c4R\u0000L(c6\u001f";
        objectArray[86] = "\u0011\u0006\n@pL\u0018\n\tN\u0001\u055fq\u000fTGs\u001eO\u0015\u0017Pz!LWTFo\u001f\u0011]\u001fX\u0001";
        objectArray[87] = "\u0012Kra\u0019:\u0005]~> 1\u0000\"q<Y/\u0010C|a[3";
        objectArray[88] = "eei\u0015\u0017~i+(\u001dz\u0102X/:J\u0014*%w6\u0018\u0016\u0013";
        Object[] objectArray2 = objectArray;
        objectArray[89] = "N\u000fP\u001epn\u0016\u0002SSA{\u0017u\u000e\b:qq\u0003PU-rO^Z\u001e3\u001c";
    }

    private static Class H(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PopupWindow$3.G(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                PopupWindow$3.p[n] = clazz = Class.forName(q[n]);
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
        Field field = PopupWindow$3.q(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PopupWindow$3.r(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field I(long l, long l2) {
        int n = PopupWindow$3.G(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = q[n];
            int n2 = string.indexOf(8);
            Class clazz = PopupWindow$3.H(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PopupWindow$3.H(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PopupWindow$3.q(clazz3, string2, clazz2)) != null) {
                    PopupWindow$3.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PopupWindow$3.r(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PopupWindow$3.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PopupWindow$3.H(2831485810368928L, 0L);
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
        Method method = PopupWindow$3.q(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PopupWindow$3.r(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method J(long l, long l2) {
        int n = PopupWindow$3.G(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = q[n];
                int n3 = string2.indexOf(8);
                clazz3 = PopupWindow$3.H(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PopupWindow$3.H(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PopupWindow$3.q(clazz, string, clazz2, n2, classArray2)) != null) {
                        PopupWindow$3.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PopupWindow$3.H(2831485810368928L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PopupWindow$3.r(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PopupWindow$3.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PopupWindow$3.H(2831485810368928L, 0L);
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
            if (c == '\u00c1' || c == 'b' || c == 's' || c == 'y') {
                field = PopupWindow$3.I(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'b' ? lookup.findSetter(clazz, string2, clazz2) : (c == 's' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PopupWindow$3.J(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = PopupWindow$3.i(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/PopupWindow$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PopupWindow$3.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PopupWindow$3.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(PopupWindow$3.class, "i", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

