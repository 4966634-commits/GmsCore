package com.heytap.health.watch.watchface.business.mine.sharecode;

import android.R;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.mine.sharecode.WatchFaceShareActivity;
import com.heytap.health.watchface.utils.BiEventUtil;
import com.oplus.aiunit.vision.ShareImageModel;
import com.oplus.aiunit.vision.hei;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.pdi;
import com.oplus.aiunit.vision.vdi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/watch_face/main/WatchFaceShareActivity")
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000  2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/WatchFaceShareActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initToolbar", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "baseActivity", "configStatusBar", "(Lcom/heytap/health/base/base/BaseActivity;)V", "", "isStatusBarLight", "(Lcom/heytap/health/base/base/BaseActivity;)Z", "finish", "onDestroy", "Lcom/oplus/aiunit/vision/udi;", "model", "qa", "(Lcom/oplus/aiunit/vision/udi;)V", "", "ra", "(Lcom/oplus/aiunit/vision/udi;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/hei;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/hei;", "posterController", "j", "Z", "posterPageShowReported", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatchFaceShareActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchFaceShareActivity.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/WatchFaceShareActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
/* loaded from: classes2.dex */
public final class WatchFaceShareActivity extends BaseActivity {
    public static final int l = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public hei posterController;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean posterPageShowReported;

    private final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.tb_watch_face_share);
        setSupportActionBar(cOUIToolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
            supportActionBar.setTitle(getString(R$string.watch_face_share_title));
        }
        cOUIToolbar.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        cOUIToolbar.setTitleTextColor(-1);
        Drawable navigationIcon = cOUIToolbar.getNavigationIcon();
        if (navigationIcon != null) {
            navigationIcon.setTint(-1);
        }
    }

    public static final void pa(hei heiVar, View view) {
        heiVar.A();
    }

    @Override // com.oplus.aiunit.vision.v31
    public void configStatusBar(@NotNull BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        fitStatusBar(baseActivity, false, false);
        changeStatusBarStyle(baseActivity, ViewCompat.MEASURED_STATE_MASK);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R$anim.lib_base_top_to_bottom_in, R$anim.lib_base_top_to_bottom_out);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isStatusBarLight(@NotNull BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        overridePendingTransition(R$anim.lib_base_bottom_to_top_in, R$anim.lib_base_bottom_to_top_out);
        super.onCreate(savedInstanceState);
        setContentView(R$layout.watch_face_activity_share);
        vdi vdiVar = vdi.a;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        ShareImageModel udiVarA = vdiVar.a(intent);
        if (udiVarA == null || !udiVarA.a()) {
            hnp.g("WatchFaceShareActivity", "share model invalid");
            iin.e(getString(R$string.watch_face_share_image_invalid));
            finish();
            return;
        }
        initToolbar();
        View viewFindViewById = findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        final hei heiVar = new hei(this, viewFindViewById, ra(udiVarA));
        this.posterController = heiVar;
        heiVar.l(udiVarA);
        findViewById(R$id.watch_face_share_btn).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jyo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WatchFaceShareActivity.pa(heiVar, view);
            }
        });
        qa(udiVarA);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        hei heiVar = this.posterController;
        ShareImageModel udiVarP = heiVar != null ? heiVar.getShareModel() : null;
        hei heiVar2 = this.posterController;
        if (heiVar2 != null) {
            heiVar2.x();
        }
        this.posterController = null;
        if (isFinishing()) {
            pdi pdiVar = pdi.a;
            pdiVar.c(udiVarP != null ? udiVarP.getPreviewBitmapPath() : null);
            pdiVar.c(udiVarP != null ? udiVarP.getBlurBitmapPath() : null);
        }
        super.onDestroy();
    }

    public final void qa(ShareImageModel model) {
        if (this.posterPageShowReported) {
            return;
        }
        this.posterPageShowReported = true;
        BiEventUtil.INSTANCE.A(ra(model), model.getWfName());
    }

    public final String ra(ShareImageModel model) {
        String strP = model.getTemplateId();
        if (strP != null) {
            if (StringsKt.isBlank(strP)) {
                strP = null;
            }
            if (strP != null) {
                return strP;
            }
        }
        String stringExtra = getIntent().getStringExtra("watch_face_share_template_id");
        if (stringExtra == null || StringsKt.isBlank(stringExtra)) {
            return null;
        }
        return stringExtra;
    }
}
