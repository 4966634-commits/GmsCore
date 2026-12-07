package com.heytap.health.watch.watchface.business.mine.sharecode.detail;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$menu;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.ShareTaskStage;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.TemplateShareTaskManager;
import com.heytap.health.watch.watchface.business.mine.sharecode.detail.ShareDetailActivity;
import com.oplus.aiunit.vision.ShareTaskSnapshot;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.pdi;
import com.oplus.aiunit.vision.rci;
import com.oplus.aiunit.vision.u1;
import com.platform.account.webview.constant.Constants;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/watch_face/main/ShareDetailActivity")
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001/B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b%\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/detail/ShareDetailActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "initToolbar", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onClick", "(Landroid/view/View;)V", Constants.JS_ACTION_ON_RESUME, "onPause", "onDestroy", "onBackPressed", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "baseActivity", "isStatusBarLight", "(Lcom/heytap/health/base/base/BaseActivity;)Z", "", "ta", "()J", "", "ua", "()Ljava/lang/String;", "sa", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/TemplateShareTaskManager;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/TemplateShareTaskManager;", "taskManager", "Lcom/oplus/aiunit/vision/rci;", "j", "Lcom/oplus/aiunit/vision/rci;", "presenter", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ShareDetailActivity extends BaseActivity implements View.OnClickListener {
    public static final int l = 8;

    @NotNull
    public static final Set<ShareTaskStage> m = SetsKt.setOf((Object[]) new ShareTaskStage[]{ShareTaskStage.PRESIGNED, ShareTaskStage.UPLOADING, ShareTaskStage.CREATING, ShareTaskStage.REVIEWING});

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final TemplateShareTaskManager taskManager = TemplateShareTaskManager.a;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public rci presenter;

    private final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.tb_share_detail);
        setSupportActionBar(cOUIToolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
            supportActionBar.setTitle(getString(R$string.watch_face_share_title));
        }
        cOUIToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gci
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareDetailActivity.qa(this.i, view);
            }
        });
        cOUIToolbar.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        cOUIToolbar.setTitleTextColor(-1);
        Drawable navigationIcon = cOUIToolbar.getNavigationIcon();
        if (navigationIcon != null) {
            navigationIcon.setTint(-1);
        }
    }

    public static final void qa(ShareDetailActivity shareDetailActivity, View view) {
        shareDetailActivity.onBackPressed();
    }

    public static final Unit ra(ShareDetailActivity shareDetailActivity) {
        shareDetailActivity.finish();
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isStatusBarLight(@Nullable BaseActivity baseActivity) {
        return false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        rci rciVar = this.presenter;
        ShareTaskSnapshot shareTaskSnapshotP0 = rciVar != null ? rciVar.p0() : null;
        if (shareTaskSnapshotP0 == null || !m.contains(shareTaskSnapshotP0.getStage())) {
            super.onBackPressed();
            return;
        }
        rci rciVar2 = this.presenter;
        if (rciVar2 != null && rciVar2.O()) {
            finish();
            return;
        }
        rci rciVar3 = this.presenter;
        if (rciVar3 != null) {
            rciVar3.V();
        }
        rci rciVar4 = this.presenter;
        if (rciVar4 != null) {
            String string = getString(R$string.watch_face_share_back_notice);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R$string.watch_face_common_know);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            rci.l0(rciVar4, string, null, string2, new Function0() { // from class: com.oplus.aiunit.vision.fci
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ShareDetailActivity.ra(this.i);
                }
            }, 2, null);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        rci rciVar;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() == R$id.watch_face_share_btn && (rciVar = this.presenter) != null) {
            rciVar.i0();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        long jTa = ta();
        if (jTa <= 0) {
            hnp.g("ShareDetailActivity", "invalid shareId, fallback to 423");
            u1.c().a("/watch_face/main/ShareCodeListActivity").withFlags(268435456).addFlags(67108864).navigation(this);
            finish();
        } else {
            setContentView(R$layout.watch_face_activity_share_detail);
            initToolbar();
            rci rciVar = new rci(this, this.taskManager);
            rciVar.F(jTa, ua(), sa());
            this.presenter = rciVar;
            findViewById(R$id.watch_face_share_btn).setOnClickListener(this);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        getMenuInflater().inflate(R$menu.watch_face_menu_share_detail, menu);
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        rci rciVar = this.presenter;
        if (rciVar != null) {
            rciVar.v0();
        }
        this.presenter = null;
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != R$id.menu_share_code) {
            return super.onOptionsItemSelected(item);
        }
        u1.c().a("/watch_face/main/ShareCodeListActivity").withFlags(268435456).addFlags(67108864).navigation(this);
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        rci rciVar = this.presenter;
        if (rciVar != null) {
            rciVar.Y();
        }
        super.onPause();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        rci rciVar = this.presenter;
        if (rciVar != null) {
            rciVar.Z();
        }
    }

    public final String sa() {
        String stringExtra = getIntent().getStringExtra("extra_preview_path");
        if (stringExtra == null) {
            stringExtra = getIntent().getStringExtra("previewPath");
        }
        return pdi.a.e(this, stringExtra);
    }

    public final long ta() {
        String string;
        Long longOrNull;
        long longExtra = getIntent().getLongExtra("extra_share_id", 0L);
        if (longExtra > 0) {
            return longExtra;
        }
        String stringExtra = getIntent().getStringExtra("shareId");
        if (stringExtra == null || (string = StringsKt.trim((CharSequence) stringExtra).toString()) == null || (longOrNull = StringsKt.toLongOrNull(string)) == null) {
            return 0L;
        }
        return longOrNull.longValue();
    }

    public final String ua() {
        String stringExtra = getIntent().getStringExtra("extra_source");
        if (stringExtra != null) {
            return stringExtra;
        }
        String stringExtra2 = getIntent().getStringExtra("source");
        return stringExtra2 == null ? "" : stringExtra2;
    }
}
