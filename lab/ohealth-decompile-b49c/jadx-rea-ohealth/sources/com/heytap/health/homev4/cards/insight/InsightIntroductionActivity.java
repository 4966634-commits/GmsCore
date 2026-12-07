package com.heytap.health.homev4.cards.insight;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.home.impl.R$layout;
import com.heytap.health.home.impl.R$string;
import com.heytap.health.homev4.cards.insight.InsightIntroductionActivity;
import com.oplus.aiunit.vision.oaa;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xye;
import com.oplus.aiunit.vision.z45;
import com.platform.account.webview.constant.Constants;
import java.time.LocalDate;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/home/InsightIntroductionActivity")
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003R\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/homev4/cards/insight/InsightIntroductionActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "ua", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "Lcom/heytap/health/homev4/cards/insight/InsightIntroductionViewModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "ta", "()Lcom/heytap/health/homev4/cards/insight/InsightIntroductionViewModel;", "viewModel", "Landroidx/compose/ui/platform/ComposeView;", "j", "sa", "()Landroidx/compose/ui/platform/ComposeView;", "contentCompose", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class InsightIntroductionActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.qaa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightIntroductionActivity.wa(this.i);
        }
    });

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy contentCompose = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.raa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightIntroductionActivity.ra(this.i);
        }
    });

    private final void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(w0h.j(R$string.home_insight_card_has_data_title));
        initToolbar(this, cOUIToolbar, true);
        sa().setContent(ComposableLambdaKt.composableLambdaInstance(-351327109, true, new Function2() { // from class: com.oplus.aiunit.vision.paa
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return InsightIntroductionActivity.va(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    public static final ComposeView ra(InsightIntroductionActivity insightIntroductionActivity) {
        return (ComposeView) insightIntroductionActivity.findViewById(com.heytap.health.home.impl.R$id.data_display);
    }

    private final void ua() {
        InsightIntroductionViewModel insightIntroductionViewModelTa = ta();
        LocalDate localDateMinusDays = LocalDate.now().minusDays(6L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        insightIntroductionViewModelTa.s(z45.x(localDateMinusDays), System.currentTimeMillis());
        InsightIntroductionViewModel.u(ta(), null, null, 3, null);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit va(InsightIntroductionActivity insightIntroductionActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-351327109, i, -1, "com.heytap.health.homev4.cards.insight.InsightIntroductionActivity.initView.<anonymous> (InsightIntroductionActivity.kt:49)");
            }
            oaa.x(insightIntroductionActivity.ta(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final InsightIntroductionViewModel wa(InsightIntroductionActivity insightIntroductionActivity) {
        return (InsightIntroductionViewModel) new ViewModelProvider(insightIntroductionActivity).get(InsightIntroductionViewModel.class);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        View decorView;
        super.onCreate(savedInstanceState);
        setContentView(R$layout.home_activity_insight_introduction);
        Window window = getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            ViewTreeLifecycleOwner.set(decorView, this);
            ViewTreeViewModelStoreOwner.set(decorView, this);
            ViewTreeSavedStateRegistryOwner.set(decorView, this);
        }
        initView();
        ua();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ta().v().postValue(Boolean.valueOf(!xye.f()));
    }

    public final ComposeView sa() {
        Object value = this.contentCompose.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ComposeView) value;
    }

    public final InsightIntroductionViewModel ta() {
        return (InsightIntroductionViewModel) this.viewModel.getValue();
    }
}
