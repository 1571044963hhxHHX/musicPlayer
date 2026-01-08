package com.example.musicplayer;

import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;

import androidx.appcompat.app.AppCompatActivity;

public class BaseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(android.os.Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupStatusBar();
    }

    /**
     * 全局设置状态栏和导航栏样式 - 白色背景，深色图标
     */
    protected void setupStatusBar() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN);
            
            View decorView = window.getDecorView();
             int flags = View.SYSTEM_UI_FLAG_VISIBLE;

            // 设置状态栏图标为深色（适用于白色/浅色背景）
             if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                 flags |= View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
             }

            // // 设置导航栏图标为深色（适用于白色/浅色背景）
             if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                 flags |= View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
             }
            
            decorView.setSystemUiVisibility(flags);
            // 设置状态栏背景色为白色
            window.setStatusBarColor(Color.WHITE);
            // 设置导航栏（底部返回按钮区域）背景色为白色
            window.setNavigationBarColor(Color.WHITE);
        }
    }
}

