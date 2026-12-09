package com.jagrosh.discordipc.entities;

public enum DiscordBuild {
   CANARY("//canary.discord.com/api"),
   PTB("//ptb.discord.com/api"),
   STABLE("//discord.com/api"),
   ANY;

   private final String endpoint;

   private DiscordBuild(String endpoint) {
      this.endpoint = endpoint;
   }

   private DiscordBuild() {
      this(null);
   }

   public static DiscordBuild from(int index) {
      for (DiscordBuild value : values()) {
         if (value.ordinal() == index) {
            return value;
         }
      }

      return ANY;
   }

   public static DiscordBuild from(String endpoint) {
      for (DiscordBuild value : values()) {
         if (value.endpoint != null && value.endpoint.equals(endpoint)) {
            return value;
         }
      }

      return ANY;
   }
}
