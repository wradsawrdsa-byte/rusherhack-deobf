/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.setting.Setting;

public class Setting$SettingCommand<T extends Setting<?>>
extends AbstractCommand {
    public final T setting;

    @Override
    public boolean isHidden() {
        return (2 ^ 3) != 0;
    }

    public Setting$SettingCommand(AbstractCommand abstractCommand, T object) {
        Setting$SettingCommand setting$SettingCommand = setting$SettingCommand2;
        Setting$SettingCommand<T> setting$SettingCommand2 = object;
        object = setting$SettingCommand;
        super(abstractCommand, ((Setting)((Object)setting$SettingCommand2)).getFullName().toLowerCase(), ((Setting)((Object)setting$SettingCommand2)).getDescription());
        ((Setting$SettingCommand)object).setting = setting$SettingCommand2;
    }

    public T getSetting() {
        return this.setting;
    }
}

