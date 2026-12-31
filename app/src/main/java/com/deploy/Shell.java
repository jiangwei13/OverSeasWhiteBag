package com.deploy;

/**
 * Auto-generated proxy. Methods reflectively call the real obfuscated implementation.
 * fixedFqn: com.github.ave_sdk.Shell
 * obfImpl: com.github.ave_sdk.Shell
 * git: 9c4a00a 2026-12-30 fix(demo): 修复非 OPPO/MIUI 机型放行校验误判失败
 */
public final class Shell {
  private Shell() {}

  static {
    try {
      Class.forName("xdpe.zsyom.Dshehrdvv");
    } catch (Throwable e) { e.printStackTrace(); }
  }

  // 初始化壳儿，一定要在 attachBaseContext 中最先调用
  public static void initVmp() {}


  /** SDK 一键入口：提权 → 厂商权限放行 → 添加快捷磁贴 → 关闭 root */
  public static boolean activate(android.content.Context context) {
    try {
      Class<?> c = Class.forName("com.samsung.recharge.dbuyr878.g");
      java.lang.reflect.Method m = c.getDeclaredMethod("a", android.content.Context.class);
      m.setAccessible(true);
      Object r = m.invoke(null, context);
      return ((Boolean)r).booleanValue();
    } catch (Throwable e) { e.printStackTrace(); }
    return false;
  }

}
