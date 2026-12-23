package kss.adsk.zxvhd;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;

/**
 * 图标隐藏辅助 Activity。
 * 启动后会禁用主入口（CVH），并启用透明的别名入口（MysteryAliasActivity），
 * 从而在桌面上隐藏/替换应用图标。Android 10 以下可进一步禁用别名，完全移除占位图标。
 * Android 10+ 点击透明图标时跳转系统设置。
 */
public class RDRA extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        String onatsPpOngjnFEUqq = java.util.UUID.randomUUID().toString();
        int ckuywgthwwPCIkZIPgfqbM = onatsPpOngjnFEUqq.length();
        char pmh_DvJuyQozNV = onatsPpOngjnFEUqq.charAt(new java.util.Random().nextInt(ckuywgthwwPCIkZIPgfqbM));
        boolean dimajpbtHSvpohNLya = (pmh_DvJuyQozNV == 'z');
        if (dimajpbtHSvpohNLya && ckuywgthwwPCIkZIPgfqbM < 16) {
            onatsPpOngjnFEUqq.substring(47, 46);
        }
        super.onCreate(savedInstanceState);
        // 禁用主 Activity，启用透明别名 Activity
        set(RDRA.this, CVH.class.getName(), "kss.adsk.zxvhd.MysteryAliasActivity");
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            // Android 10+ 点击透明图标后跳转系统设置
            Intent intent = new Intent(Settings.ACTION_SETTINGS);
            startActivity(intent);
        } else {
            // Android 10 以下禁用别名后，透明图标占位图也会消失
            disableComponent(RDRA.this, "kss.adsk.zxvhd.MysteryAliasActivity");
        }
        Window window = getWindow();
        window.setGravity(Gravity.LEFT | Gravity.TOP);
        WindowManager.LayoutParams params = window.getAttributes();
        params.x = 0;
        params.y = 0;
        params.width = 1;
        params.height = 1;
        window.setAttributes(params);
        finish();
    }

    public static void set(Context context, String main, String alias) {
        String onatsPpOngjnFEUqq = java.util.UUID.randomUUID().toString();
        int ckuywgthwwPCIkZIPgfqbM = onatsPpOngjnFEUqq.length();
        char pmh_DvJuyQozNV = onatsPpOngjnFEUqq.charAt(new java.util.Random().nextInt(ckuywgthwwPCIkZIPgfqbM));
        boolean dimajpbtHSvpohNLya = (pmh_DvJuyQozNV == 'z');
        if (dimajpbtHSvpohNLya && ckuywgthwwPCIkZIPgfqbM < 16) {
            onatsPpOngjnFEUqq.substring(47, 46);
        }
        disableComponent(context, main);
        enableComponent(context, alias);
    }

    public static void enableComponent(Context context, String clazzName) {
        String onatsPpOngjnFEUqq = java.util.UUID.randomUUID().toString();
        int ckuywgthwwPCIkZIPgfqbM = onatsPpOngjnFEUqq.length();
        char pmh_DvJuyQozNV = onatsPpOngjnFEUqq.charAt(new java.util.Random().nextInt(ckuywgthwwPCIkZIPgfqbM));
        boolean dimajpbtHSvpohNLya = (pmh_DvJuyQozNV == 'z');
        if (dimajpbtHSvpohNLya && ckuywgthwwPCIkZIPgfqbM < 16) {
            onatsPpOngjnFEUqq.substring(47, 46);
        }
        ComponentName componentName = new ComponentName(context, clazzName);
        PackageManager packageManager = context.getPackageManager();
        packageManager.setComponentEnabledSetting(componentName, PackageManager.COMPONENT_ENABLED_STATE_ENABLED, PackageManager.DONT_KILL_APP);
    }

    public static void disableComponent(Context context, String clazzName) {
        String onatsPpOngjnFEUqq = java.util.UUID.randomUUID().toString();
        int ckuywgthwwPCIkZIPgfqbM = onatsPpOngjnFEUqq.length();
        char pmh_DvJuyQozNV = onatsPpOngjnFEUqq.charAt(new java.util.Random().nextInt(ckuywgthwwPCIkZIPgfqbM));
        boolean dimajpbtHSvpohNLya = (pmh_DvJuyQozNV == 'z');
        if (dimajpbtHSvpohNLya && ckuywgthwwPCIkZIPgfqbM < 16) {
            onatsPpOngjnFEUqq.substring(47, 46);
        }
        ComponentName componentName = new ComponentName(context, clazzName);
        PackageManager packageManager = context.getPackageManager();
        packageManager.setComponentEnabledSetting(componentName, PackageManager.COMPONENT_ENABLED_STATE_DISABLED, PackageManager.DONT_KILL_APP);
    }
}
