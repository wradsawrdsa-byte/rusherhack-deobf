package com.jagrosh.discordipc.impl;

public class ExtendedLong {
   public static int hashCode(long value) {
      return (int)(value ^ value >>> 32);
   }
}
