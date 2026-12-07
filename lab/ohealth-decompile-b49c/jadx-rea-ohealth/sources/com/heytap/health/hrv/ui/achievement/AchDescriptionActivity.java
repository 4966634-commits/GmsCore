package com.heytap.health.hrv.ui.achievement;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.hrv.R$id;
import com.heytap.health.hrv.R$layout;
import com.heytap.health.hrv.R$string;
import com.heytap.health.hrv.ui.achievement.AchDescriptionActivity;
import com.oplus.aiunit.vision.gn;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/hrv/AchDescriptionActivity")
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"Lcom/heytap/health/hrv/ui/achievement/AchDescriptionActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "finish", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AchDescriptionActivity extends BaseActivity {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit pa(AchDescriptionActivity achDescriptionActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1226979943, i, -1, "com.heytap.health.hrv.ui.achievement.AchDescriptionActivity.onCreate.<anonymous>.<anonymous> (AchDescriptionActivity.kt:54)");
            }
            gn.d(achDescriptionActivity, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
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

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        overridePendingTransition(R$anim.lib_base_bottom_to_top_in, R$anim.lib_base_bottom_to_top_out);
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_hrv_detail_description_activity);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.hrv_toolbar);
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle(getString(R$string.health_hrv_achiev_description_enter));
            initToolbar(this, cOUIToolbar, true);
        }
        ComposeView composeView = (ComposeView) findViewById(R$id.compose_view);
        if (composeView != null) {
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1226979943, true, new Function2() { // from class: com.oplus.aiunit.vision.cn
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AchDescriptionActivity.pa(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }
}
