package org.rusherhack.core.command.dispatch;

import org.rusherhack.core.command.ICommandSource;

public interface ICommandDispatcher<T> {
   T execute(ICommandSource var1, String var2);

   T dispatch(ICommandSource var1, String var2);
}
