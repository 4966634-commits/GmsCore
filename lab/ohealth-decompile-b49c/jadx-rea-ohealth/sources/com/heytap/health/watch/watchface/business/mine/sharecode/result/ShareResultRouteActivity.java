package com.heytap.health.watch.watchface.business.mine.sharecode.result;

import android.R;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$style;
import com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity;
import com.heytap.health.watchface.business.mine.sharecode.result.ShareResultRoutePresenter;
import com.oplus.aiunit.vision.uei;
import com.oplus.aiunit.vision.vei;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/watch_face/main/ShareResultRouteActivity")
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 \u001d2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001\u001eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u0005¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/result/ShareResultRouteActivity;", "Lcom/heytap/health/watch/watchface/base/BaseWatchFaceSyncActivity;", "Lcom/oplus/aiunit/vision/vei;", "Lcom/oplus/aiunit/vision/uei;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "ya", "()Z", "d3", "Landroid/view/View;", "wa", "()Landroid/view/View;", CmcdData.STREAM_TYPE_LIVE, CmcdData.STREAMING_FORMAT_HLS, "z6", "Aa", "()Lcom/oplus/aiunit/vision/uei;", "b3", "w2", "X0", "f1", "c", "h3", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ShareResultRouteActivity extends BaseWatchFaceSyncActivity<vei, uei> implements vei {
    public static final int p = 8;

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    @NotNull
    /* renamed from: Aa, reason: merged with bridge method [inline-methods] */
    public uei sa() {
        return new ShareResultRoutePresenter();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.oplus.aiunit.vision.gp9
    public void X0() {
        b3();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.oplus.aiunit.vision.gp9
    public void b3() {
        S5();
        ((uei) this.k).P();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.oplus.aiunit.vision.gp9
    public void c() {
        b3();
    }

    @Override // com.oplus.aiunit.vision.gp9
    public boolean d3() {
        return false;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.oplus.aiunit.vision.gp9
    public void f1() {
        b3();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void h() {
    }

    @Override // com.oplus.aiunit.vision.vei
    public void h3() {
        finish();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void l() {
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        setTheme(R$style.watch_face_router);
        super.onCreate(savedInstanceState);
        getWindow().setBackgroundDrawableResource(R.color.transparent);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.oplus.aiunit.vision.gp9
    public void w2() {
        b3();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    @NotNull
    public View wa() {
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(0);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    public boolean ya() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.gp9
    public void z6(@Nullable Bundle savedInstanceState) {
        View viewFindViewById = findViewById(R$id.v_page_select);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(0);
        }
        View viewFindViewById2 = findViewById(R$id.device_page_layout);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackgroundColor(0);
        }
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.heytap.health.watch.watchface.business.mine.sharecode.result.ShareResultRouteActivity$initNormalView$1
            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
            }
        });
    }
}
