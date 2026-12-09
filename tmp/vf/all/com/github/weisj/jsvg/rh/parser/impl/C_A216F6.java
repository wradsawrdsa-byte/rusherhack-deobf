package com.github.weisj.jsvg.rh.parser.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class C_A216F6 {
   @NotNull
   private final String rawUrl;
   @Nullable
   private final String url;
   @Nullable
   private final String fragment;

   public C_A216F6(@NotNull String rawUrl, @Nullable String url, @Nullable String fragment) {
      this.rawUrl = rawUrl;
      this.url = url;
      this.fragment = fragment;
   }

   @Nullable
   public static C_A216F6 parse(@Nullable String value, Url$RequireFragment requireFragment) {
      if (value == null) {
         return null;
      } else {
         String urlString = value;
         if (value.startsWith("url(")) {
            if (!value.endsWith(")")) {
               return null;
            }

            urlString = ParserUtil.removeWhiteSpace(value.substring(4, value.length() - 1));
         }

         String[] split = urlString.split("#", 2);
         if (split.length == 0) {
            return null;
         } else if (requireFragment == Url$RequireFragment.YES && split.length != 2) {
            return null;
         } else {
            String url = nullIfEmpty(split[0]);
            String fragment = nullIfEmpty(split.length == 2 ? split[1] : null);
            return url == null && fragment == null ? null : new C_A216F6(urlString, url, fragment);
         }
      }
   }

   @Nullable
   private static String nullIfEmpty(@Nullable String s) {
      return s != null && !s.isEmpty() ? s : null;
   }

   @NotNull
   public String rawUrl() {
      return this.rawUrl;
   }

   @Nullable
   public String url() {
      return this.url;
   }

   @Nullable
   public String fragment() {
      return this.fragment;
   }
}
