package com.heytap.health.data_migration.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.data_migration.R$color;
import com.heytap.health.data_migration.R$layout;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u00012\u00020\u0002:\u0001\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/data_migration/ui/activity/DataMigrationActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "initToolbar", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "pa", "oa", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DataMigrationActivity extends BaseActivity implements View.OnClickListener {
    private final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setIsTitleCenterStyle(false);
        this.mToolbar.setTitle(" ");
        initToolbar(this.mToolbar, true);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void oa() {
        f2b.c("DataMigrationActivity", "startReceiverActivity");
        startActivity(new Intent(this, (Class<?>) ReceiverActivity.class));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        Integer numValueOf = v != null ? Integer.valueOf(v.getId()) : null;
        int i = com.heytap.health.data_migration.R$id.container_new_device;
        if (numValueOf != null && numValueOf.intValue() == i) {
            oa();
            return;
        }
        int i2 = com.heytap.health.data_migration.R$id.container_old_device;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            pa();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        changeFullScreenState(true);
        super.onCreate(savedInstanceState);
        changeStatusBarStyle(this, getColor(R$color.data_page_bg_F3F4F6));
        setContentView(R$layout.activity_data_migration_main);
        initToolbar();
        findViewById(com.heytap.health.data_migration.R$id.container_new_device).setOnClickListener(this);
        findViewById(com.heytap.health.data_migration.R$id.container_old_device).setOnClickListener(this);
    }

    public final void pa() {
        f2b.c("DataMigrationActivity", "startSenderActivity");
        startActivity(new Intent(this, (Class<?>) SenderActivity.class));
    }
}
