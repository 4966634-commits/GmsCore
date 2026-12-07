package com.heytap.health.sleep.ui;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.health_base.R$string;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.ui.SleepCalibrationGuideTwo;
import com.oplus.aiunit.vision.b4e;
import com.oplus.aiunit.vision.pqc;
import com.platform.account.webview.constant.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/sleep/ui/SleepCalibrationGuideTwo;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "finish", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "hasPermission", "Lcom/coui/appcompat/button/COUIButton;", "j", "Lcom/coui/appcompat/button/COUIButton;", "button", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepCalibrationGuideTwo extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    public boolean hasPermission;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public COUIButton button;

    private final void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.mToolbar);
        cOUIToolbar.setTitle("");
        initToolbar(this, cOUIToolbar, true);
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.btn_calibration_guide_finish);
        this.button = cOUIButton;
        Intrinsics.checkNotNull(cOUIButton);
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mvi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepCalibrationGuideTwo.pa(this.i, view);
            }
        });
    }

    public static final void pa(SleepCalibrationGuideTwo sleepCalibrationGuideTwo, View view) {
        if (sleepCalibrationGuideTwo.hasPermission) {
            pqc.a().a("moduleid", 2).b();
            sleepCalibrationGuideTwo.finish();
        } else {
            pqc.a().a("moduleid", 1).b();
            b4e.e(sleepCalibrationGuideTwo);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        if (this.hasPermission) {
            setResult(-1);
        }
        super.finish();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_sleep_act_calibration_guide_two);
        initView();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        boolean zG = b4e.g();
        this.hasPermission = zG;
        if (zG) {
            COUIButton cOUIButton = this.button;
            Intrinsics.checkNotNull(cOUIButton);
            cOUIButton.setText(R$string.health_base_finish);
        } else {
            COUIButton cOUIButton2 = this.button;
            Intrinsics.checkNotNull(cOUIButton2);
            cOUIButton2.setText(R$string.health_base_go_to_authorize);
        }
    }
}
