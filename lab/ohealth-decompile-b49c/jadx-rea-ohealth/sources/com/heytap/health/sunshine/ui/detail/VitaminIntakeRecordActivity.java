package com.heytap.health.sunshine.ui.detail;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.sunshine.R$id;
import com.heytap.health.sunshine.R$layout;
import com.heytap.health.sunshine.R$string;
import com.heytap.health.sunshine.bean.VitaminIntakeRecord;
import com.heytap.health.sunshine.ui.detail.VitaminIntakeRecordActivity;
import com.oplus.aiunit.vision.woo;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sunshine/VitaminIntakeRecordActivity")
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/sunshine/ui/detail/VitaminIntakeRecordActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "qa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "allowViewSizeControl", "()Z", "Landroidx/compose/ui/platform/ComposeView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/compose/ui/platform/ComposeView;", "composeView", "", "Lcom/heytap/health/sunshine/bean/VitaminIntakeRecord;", "j", "Ljava/util/List;", "records", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class VitaminIntakeRecordActivity extends BaseActivity {
    public static final int l = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public ComposeView composeView;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public List<VitaminIntakeRecord> records = CollectionsKt.emptyList();

    private final void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(R$string.health_sunshine_vitamin_manual_detail_title);
        initToolbar(this, cOUIToolbar, true);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.lib_base_vitamin_content_container);
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setId(View.generateViewId());
        this.composeView = composeView;
        if (linearLayout != null) {
            linearLayout.addView(composeView, new LinearLayout.LayoutParams(-1, -1));
        }
        ComposeView composeView2 = this.composeView;
        if (composeView2 != null) {
            composeView2.setContent(ComposableLambdaKt.composableLambdaInstance(774171353, true, new Function2() { // from class: com.oplus.aiunit.vision.moo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VitaminIntakeRecordActivity.sa(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    private final void qa() {
        List<VitaminIntakeRecord> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("extra_records");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = CollectionsKt.emptyList();
        }
        this.records = parcelableArrayListExtra;
        ComposeView composeView = this.composeView;
        if (composeView != null) {
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1547002243, true, new Function2() { // from class: com.oplus.aiunit.vision.loo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VitaminIntakeRecordActivity.ra(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit ra(VitaminIntakeRecordActivity vitaminIntakeRecordActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1547002243, i, -1, "com.heytap.health.sunshine.ui.detail.VitaminIntakeRecordActivity.initData.<anonymous> (VitaminIntakeRecordActivity.kt:97)");
            }
            woo.o(vitaminIntakeRecordActivity.records, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit sa(VitaminIntakeRecordActivity vitaminIntakeRecordActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(774171353, i, -1, "com.heytap.health.sunshine.ui.detail.VitaminIntakeRecordActivity.initView.<anonymous> (VitaminIntakeRecordActivity.kt:90)");
            }
            woo.o(vitaminIntakeRecordActivity.records, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_sunshine_vitamin_intake_record_activity);
        initView();
        qa();
    }
}
