package com.heytap.health.sleep.disturb.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.disturb.ui.DisturbGuideActivity;

/* loaded from: classes11.dex */
public class DisturbGuideActivity extends BaseActivity {
    public ActivityResultLauncher i = registerForActivityResult(new a(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.gd6
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            DisturbGuideActivity.oa(obj);
        }
    });

    public class a extends ActivityResultContract {
        public a() {
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        @NonNull
        public Intent createIntent(@NonNull Context context, Object obj) {
            return new Intent(context, (Class<?>) DisturbGuideFinishActivity.class);
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        public Object parseResult(int i, @Nullable Intent intent) {
            if (i != -1) {
                return null;
            }
            DisturbGuideActivity.this.finish();
            return null;
        }
    }

    public static /* synthetic */ void oa(Object obj) {
    }

    public static void qa(Context context) {
        context.startActivity(new Intent(context, (Class<?>) DisturbGuideActivity.class));
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.health_sleep_activity_disturb_guide);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.toolbar_disturb_guide);
        cOUIToolbar.setTitle("");
        initToolbar(this, cOUIToolbar, true);
        ((COUIButton) findViewById(R$id.btn_disturb_guide)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hd6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.ra(view);
            }
        });
    }

    public final /* synthetic */ void ra(View view) {
        this.i.launch(-1);
    }
}
