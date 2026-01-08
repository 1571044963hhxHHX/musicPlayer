package com.example.musicplayer;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends BaseActivity {

    private LinearLayout navHome, navCommunity, navMine;
    private ImageView iconHome, iconCommunity, iconMine;
    private TextView textHome, textCommunity, textMine;
    private int currentTab = 0; // 0:首页, 1:社区, 2:我的

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnStart = findViewById(R.id.btn_start);
        btnStart.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BroadcastActivity.class);
            startActivity(intent);
        });

        initBottomNavigation();
    }

    /**
     * 初始化底部导航栏
     */
    private void initBottomNavigation() {
        // 获取导航栏视图
        navHome = findViewById(R.id.nav_home);
        navCommunity = findViewById(R.id.nav_community);
        navMine = findViewById(R.id.nav_mine);

        // 获取图标和文字视图
        iconHome = findViewById(R.id.icon_home);
        iconCommunity = findViewById(R.id.icon_community);
        iconMine = findViewById(R.id.icon_mine);

        textHome = findViewById(R.id.text_home);
        textCommunity = findViewById(R.id.text_community);
        textMine = findViewById(R.id.text_mine);

        // 设置点击监听
        navHome.setOnClickListener(v -> switchTab(0));
        navCommunity.setOnClickListener(v -> switchTab(1));
        navMine.setOnClickListener(v -> switchTab(2));

        // 默认选中首页
        switchTab(0);
    }

    /**
     * 切换底部导航栏标签
     */
    private void switchTab(int position) {
        currentTab = position;
        
        // 重置所有标签为未选中状态
        resetTabs();
        
        // 设置选中标签
        switch (position) {
            case 0: // 首页
                iconHome.setColorFilter(Color.parseColor("#FF6200EE"));
                textHome.setTextColor(Color.parseColor("#FF6200EE"));
                // TODO: 切换到首页内容
                break;
            case 1: // 社区
                iconCommunity.setColorFilter(Color.parseColor("#FF6200EE"));
                textCommunity.setTextColor(Color.parseColor("#FF6200EE"));
                // TODO: 切换到社区内容
                break;
            case 2: // 我的
                iconMine.setColorFilter(Color.parseColor("#FF6200EE"));
                textMine.setTextColor(Color.parseColor("#FF6200EE"));
                // TODO: 切换到我的内容
                break;
        }
    }

    /**
     * 重置所有标签为未选中状态
     */
    private void resetTabs() {
        // 首页
        iconHome.setColorFilter(Color.parseColor("#999999"));
        textHome.setTextColor(Color.parseColor("#999999"));
        
        // 社区
        iconCommunity.setColorFilter(Color.parseColor("#999999"));
        textCommunity.setTextColor(Color.parseColor("#999999"));
        
        // 我的
        iconMine.setColorFilter(Color.parseColor("#999999"));
        textMine.setTextColor(Color.parseColor("#999999"));
    }
}
