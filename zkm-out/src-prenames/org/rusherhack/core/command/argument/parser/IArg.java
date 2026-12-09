package org.rusherhack.core.command.argument.parser;

import java.util.ArrayList;
import java.util.List;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public interface IArg<T> {
   List<String> EMPTY_SUGGESTIONS = new ArrayList<>();

   T parse(CommandProcessingSink var1, String var2);

   default boolean captureRemaining() {
      int var10000 = 3 & 4;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   default List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      return EMPTY_SUGGESTIONS;
   }
}
