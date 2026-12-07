package com.heytap.health.home.avatar;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.heytap.health.base.R$drawable;
import com.heytap.health.home.impl.R$id;
import com.heytap.health.home.impl.R$layout;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xyg;

/* loaded from: classes10.dex */
public class AvatarLayout extends FrameLayout implements View.OnClickListener {
    public TextView i;
    public ImageView j;
    public BroadcastReceiver k;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            f2b.c("AvatarLayout", "VersionUpgradeReceiver, receive upgrade action, action:" + action);
            if (!TextUtils.equals("action.upgrade.checked", action)) {
                f2b.o("AvatarLayout", "action not match");
                return;
            }
            int intExtra = intent.getIntExtra("extra_upgrade_type", 1);
            f2b.o("AvatarLayout", "VersionUpgradeReceiver, upgradeType:" + intExtra);
            if (intExtra == 0) {
                AvatarLayout.this.b();
            }
        }
    }

    public AvatarLayout(@NonNull Context context) {
        super(context);
        this.k = new a();
    }

    @SuppressLint({"CheckResult"})
    public final void b() {
        f2b.c("AvatorLayout", "checkMineRedDotStatus");
        getVisibility();
    }

    public void c() {
        String strU = bm.a().u();
        f2b.c("AvatarLayout", "refreshAvatar avatar: " + strU);
        e(strU);
    }

    public final void d() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action.upgrade.checked");
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.k, intentFilter);
    }

    public final void e(String str) {
        f2b.c("AvatarLayout", "showUserAvatar avatarUrl is " + str);
        if (TextUtils.isEmpty(str)) {
            this.j.setImageResource(R$drawable.lib_base_avatar_def);
            return;
        }
        if (!bm.a().isLogin()) {
            f2b.g("AvatarLayout", "User is not login!");
            return;
        }
        xyg xygVar = new xyg();
        int i = R$drawable.lib_base_avatar_def;
        m3a.g(getContext(), str, this.j, xygVar.d0(i).j(i));
    }

    public final void f() {
        e(bm.a().u());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        f2b.o("AvatarLayout", "onAttachedToWindow");
        d();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (getVisibility() != 0) {
            f2b.o("AvatarLayout", "getVisibility() != View.VISIBLE");
        } else {
            u1.c().a("/settings/SettingActivity").navigation(bt.j().l());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f2b.o("AvatarLayout", "onDetachedFromWindow");
        LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.k);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (getVisibility() == 0 && z) {
            b();
        }
    }

    public AvatarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = new a();
        setClipChildren(false);
        View.inflate(getContext(), R$layout.home_avator_dots, this);
        this.i = (TextView) findViewById(R$id.red_dot_red_packet);
        this.j = (ImageView) findViewById(R$id.iv_avator);
        setOnClickListener(this);
        f();
        b();
    }

    public AvatarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = new a();
    }
}
