package com.heytap.health.data_migration.ui.activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.data_migration.R$id;
import com.heytap.health.data_migration.R$layout;
import com.heytap.health.data_migration.ui.activity.DataCaptureActivity;
import com.heytap.health.data_migration.ui.view.ScanBoxView;
import com.journeyapps.barcodescanner.CaptureActivity;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import com.platform.account.webview.constant.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0012\u0010\u0004J\u0019\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u0004¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/data_migration/ui/activity/DataCaptureActivity;", "Lcom/journeyapps/barcodescanner/CaptureActivity;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onPause", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "onBackPressed", "e", "Landroid/view/Window;", "window", "f", "(Landroid/view/Window;)V", "c", "k", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DataCaptureActivity extends CaptureActivity implements View.OnClickListener {
    public static final void d(DataCaptureActivity dataCaptureActivity) {
        if (dataCaptureActivity.isFinishing() && dataCaptureActivity.isDestroyed()) {
            return;
        }
        ((ScanBoxView) dataCaptureActivity.findViewById(R$id.scan_view)).d();
    }

    @Override // com.journeyapps.barcodescanner.CaptureActivity
    @NotNull
    public DecoratedBarcodeView a() {
        setContentView(R$layout.data_zxing_capture);
        View viewFindViewById = findViewById(R$id.zxing_barcode_scanner);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type com.journeyapps.barcodescanner.DecoratedBarcodeView");
        return (DecoratedBarcodeView) viewFindViewById;
    }

    public final void c() {
        f2b.c("DataCaptureActivity", "cancel() called");
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.putExtra("intent.data.close", true);
        setResult(0, intent);
        finish();
    }

    public final void e() {
        int iE = oth.e(getApplicationContext());
        int iK = oth.k(iE);
        f2b.c("DataCaptureActivity", "setStatusViewWidth width = " + iE + ", dp = " + iK);
        if (iK > 486) {
            View viewFindViewById = findViewById(R$id.zxing_status_view);
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.width = oth.a(getApplicationContext(), 486.0f);
            viewFindViewById.setLayoutParams(layoutParams);
        }
    }

    public final void f(Window window) {
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1280);
        window.setStatusBarColor(0);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        c();
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        e();
    }

    @Override // com.journeyapps.barcodescanner.CaptureActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Window window = getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        f(window);
        super.onCreate(savedInstanceState);
        findViewById(R$id.btn_close).setOnClickListener(this);
        e();
        f2b.c("DataCaptureActivity", "onCreate");
    }

    @Override // com.journeyapps.barcodescanner.CaptureActivity, android.app.Activity
    public void onPause() throws InterruptedException {
        super.onPause();
        ((ScanBoxView) findViewById(R$id.scan_view)).f();
    }

    @Override // com.journeyapps.barcodescanner.CaptureActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.wv4
            @Override // java.lang.Runnable
            public final void run() {
                DataCaptureActivity.d(this.i);
            }
        }, 100L);
        f2b.c("DataCaptureActivity", Constants.JS_ACTION_ON_RESUME);
    }
}
