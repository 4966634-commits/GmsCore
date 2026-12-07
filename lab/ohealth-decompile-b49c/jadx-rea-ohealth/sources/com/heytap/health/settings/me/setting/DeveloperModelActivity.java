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
import com.heytap.health.settings.me.setting.DeveloperModelAdapter;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u1;

/* loaded from: classes11.dex */
public class DeveloperModelActivity extends BaseActivity {
    public static final String k = "DeveloperModelActivity";
    public RecyclerView i;
    public DeveloperModelAdapter j;

    private void initView() {
        setContentView(R$layout.settings_recycleview);
        this.i = (RecyclerView) findViewById(R$id.recycler_view);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.i.setLayoutManager(linearLayoutManager);
        DeveloperModelAdapter developerModelAdapter = new DeveloperModelAdapter(this);
        this.j = developerModelAdapter;
        this.i.setAdapter(developerModelAdapter);
        this.j.setOnItemClickListener(new DeveloperModelAdapter.b() { // from class: com.oplus.aiunit.vision.pp5
            @Override // com.heytap.health.settings.me.setting.DeveloperModelAdapter.b
            public final void a(int i) {
                this.a.pa(i);
            }
        });
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R$string.settings_developer_model);
        initToolbar(this.mToolbar, true);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    /* renamed from: qa, reason: merged with bridge method [inline-methods] */
    public void pa(int i) {
        f2b.c(k, "onClick item : " + i);
        if (i == 0) {
            startActivity(new Intent(this.mContext, (Class<?>) MeasureUnitActivity.class));
            return;
        }
        if (i == 1) {
            startActivity(new Intent(this.mContext, (Class<?>) MapSwitchActivity.class));
        } else if (i == 2) {
            u1.c().a("/operation/MedalDebugActivity").navigation();
        } else {
            if (i != 4) {
                return;
            }
            startActivity(new Intent(this.mContext, (Class<?>) SportDataInsertActivity.class));
        }
    }
}
