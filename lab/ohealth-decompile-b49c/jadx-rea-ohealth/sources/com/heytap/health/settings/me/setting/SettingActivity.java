package com.heytap.health.settings.me.setting;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.me.setting.SettingAdapter;
import com.oplus.aiunit.vision.c6l;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u6i;
import com.oplus.aiunit.vision.w6i;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class SettingActivity extends BaseActivity implements w6i {
    public static final String m = "SettingActivity";
    public u6i i;
    public RecyclerView j;
    public SettingAdapter k;
    public List<a> l = new ArrayList();

    private void initView() {
        this.j = (RecyclerView) findViewById(R$id.recycler_view);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.j.setLayoutManager(linearLayoutManager);
        SettingAdapter settingAdapter = new SettingAdapter(this, this.l);
        this.k = settingAdapter;
        this.j.setAdapter(settingAdapter);
        this.k.setOnItemClickListener(new SettingAdapter.b() { // from class: com.oplus.aiunit.vision.e6i
            @Override // com.heytap.health.settings.me.setting.SettingAdapter.b
            public final void a(int i) {
                this.a.qa(i);
            }
        });
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R$string.settings_settings);
        initToolbar(this.mToolbar, true);
    }

    private void pa() {
        b bVar = new b(this, this);
        this.i = bVar;
        bVar.start();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.settings_recycleview);
        initView();
        pa();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.i.destroy();
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.i.pause();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.i.resume();
    }

    /* renamed from: ra, reason: merged with bridge method [inline-methods] */
    public void qa(int i) {
        f2b.c(m, "onClick item : " + i);
        switch (this.l.get(i).a()) {
            case 1:
                startActivity(c6l.a(this.mContext));
                break;
            case 2:
                startActivity(c6l.b(this.mContext));
                break;
            case 3:
                startActivity(new Intent(this.mContext, (Class<?>) PrivacyDataSettingActivity.class));
                break;
            case 4:
                startActivity(new Intent(this.mContext, (Class<?>) DeveloperModelActivity.class));
                break;
            case 5:
                this.i.e();
                break;
            case 6:
                dxg.f("50104");
                startActivity(new Intent(this.mContext, (Class<?>) CacheActivity.class));
                break;
        }
    }

    @Override // com.oplus.aiunit.vision.w6i
    public void u9(a aVar) {
        this.k.x(aVar);
    }

    @Override // com.oplus.aiunit.vision.w6i
    public void v(List<a> list) {
        this.k.y(list);
    }
}
