/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;

public abstract class AbstractCommand
implements IFeature,
IHideable {
    private final List<AbstractCommand> ր;
    private final List<String> Y;
    private final AbstractCommand ϖ;
    private final String ɐ;
    private final String ȶ;
    private static String[] ɶ;

    public AbstractCommand getParent() {
        return this.ϖ;
    }

    public List<AbstractCommand> getSubCommands() {
        return this.ր;
    }

    @Override
    public String getReferenceKey() {
        return "feature.command." + IFeature.super.getReferenceKey();
    }

    @Override
    public String getDescription() {
        return this.ɐ;
    }

    @Override
    public boolean isHidden() {
        return (2 & 5) != 0;
    }

    public void addAliases(String ... stringArray) {
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        List<String> list = ((AbstractCommand)stringArray).Y;
        List.addAll((Collection)Arrays.asList((Object[])stringArray3));
    }

    @Override
    public String getDisplayName() {
        return StringUtils.toTitleCase(this.ȶ);
    }

    @Override
    public String getName() {
        return this.ȶ;
    }

    public AbstractCommand(AbstractCommand abstractCommand, String object, String string) {
        AbstractCommand abstractCommand2 = object2;
        Object object2 = object;
        object = abstractCommand2;
        String[] stringArray = AbstractCommand.Ƶ();
        Object object3 = object;
        object();
        Object object4 = object;
        ((AbstractCommand)object).Y = new ArrayList<String>();
        Object object5 = object;
        ((AbstractCommand)object4).ր = new ArrayList<AbstractCommand>();
        ((AbstractCommand)object3).ϖ = abstractCommand;
        ((AbstractCommand)object3).ȶ = object2;
        ((AbstractCommand)object).ɐ = string;
        String[] stringArray2 = new String[2 ^ 3];
        stringArray2[2 & 5] = object2;
        AbstractCommand.addAliases(stringArray2);
        Object object6 = object;
        if (object6 != null) {
            Setting.Ǭ(true);
        }
    }

    public void registerSubCommand(AbstractCommand abstractCommand) {
        AbstractCommand abstractCommand2 = abstractCommand3;
        AbstractCommand abstractCommand3 = abstractCommand;
        abstractCommand = abstractCommand2;
        List<AbstractCommand> list = abstractCommand.ր;
        List.add(abstractCommand3);
    }

    @Override
    public String[] getAliases() {
        List<String> list = this.Y;
        return (String[])List.toArray((Object[])new String[5 >> 3]);
    }

    public AbstractCommand(String string, String object) {
        AbstractCommand abstractCommand = object2;
        Object object2 = object;
        object = abstractCommand;
        ((AbstractCommand)object)(null, string, (String)object2);
    }

    public static void Ȥ(String[] stringArray) {
        ɶ = stringArray;
    }

    public static String[] Ƶ() {
        return ɶ;
    }

    static {
        if (AbstractCommand.Ƶ() != null) {
            AbstractCommand.Ȥ(new String[3]);
        }
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

