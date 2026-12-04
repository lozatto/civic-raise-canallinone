package com.android.tools.r8;
import android.content.IntentFilter;
import com.android.utils.log.JLog;
import com.nwd.can.sdk.data.media.MediaInfo;
import java.util.HashMap; import java.util.Map;
public class GeneratedOutlineSupport {
  public static IntentFilter outline8(String s) { return new IntentFilter(s); }
  public static void outline85(String s, byte b) {}
  public static void outline86(String s, byte b, JLog l) {}
  public static StringBuilder outline43(String s) { return new StringBuilder(s); }
  public static StringBuilder outline44(String s, int i, String s2) { return new StringBuilder(s+i+s2); }
  public static long outline7(MediaInfo m, long a, long b) { return 0L; }
  public static String outline35(String a, String b) { return a+b; }
  public static String outline37(String a, String b, String c, String d, String e) { return a+b+c+d+e; }
  public static String outline39(StringBuilder sb, String s) { return sb.append(s).toString(); }
  public static String outline38(StringBuilder sb, int i, String s) { return sb.append(i).append(s).toString(); }
  public static String outline18(float f1, float f2, StringBuilder sb, String s) { return sb.append(f1 / f2).append(s).toString(); }
  public static String outline26(int a, int b, byte[] arr, int c, boolean d, StringBuilder sb, String s) { return ""; }
  public static String outline21(int a, int b, int c, byte[] arr, int d, boolean e, StringBuilder sb, String s) { return ""; }
  public static int outline1(int a, int b, int c, byte[] arr, int d, boolean e) { return 0; }
  public static String outline27(int a, int b, byte[] arr, int c, boolean d, StringBuilder sb, String s, int e, int f, byte[] arr2, int g, boolean h) { return ""; }
  public static String outline25(int a, int b, StringBuilder sb, String s, int c, int d) { return ""; }
  public static void outline67(Object o, int id, StringBuilder sb, String s) {}
  public static void outline69(com.nwd.can.service.impl.carcase.honda.raise.CanManager o, int id, StringBuilder sb, String s, int id2) {}
  public static void outline96(StringBuilder sb, String s, com.nwd.can.service.impl.carcase.honda.raise.CanManager o, int id, String s2) {}
  public static String outline22(int a, int b, StringBuilder sb) { return ""; }
  public static String outline32(String s, int i) { return s + i; }
  public static HashMap outline48(byte k, Map<Byte,Byte> m, byte v) { m.put(k,v); return new HashMap(); }
  public static HashMap outline47(byte k, Map<Byte,Byte> m, byte v) { m.put(k,v); return new HashMap(); }
}
