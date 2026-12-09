/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event;

import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public interface IEventBus {
    public void post(Event var1, Runnable var2, Stage var3);

    public void unsubscribe(Object var1);

    public void post(Event var1, Stage var2);

    public void subscribe(Object var1);

    public void post(Event var1, Runnable var2);

    public void post(Event var1);
}

