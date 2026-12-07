package com.heytap.health.sleep.description;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.sleep.description.SleepMonitorDescriptionActivity;
import com.oplus.aiunit.vision.qmd;
import com.oplus.aiunit.vision.u7j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0004¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/sleep/description/SleepMonitorDescriptionActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "finish", "", "allowViewSizeControl", "()Z", "qa", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepMonitorDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepMonitorDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepMonitorDescriptionActivity\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,136:1\n1225#2,6:137\n*S KotlinDebug\n*F\n+ 1 SleepMonitorDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepMonitorDescriptionActivity\n*L\n36#1:137,6\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepMonitorDescriptionActivity extends BaseActivity {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit ra(final SleepMonitorDescriptionActivity sleepMonitorDescriptionActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1639514617, i, -1, "com.heytap.health.sleep.description.SleepMonitorDescriptionActivity.onCreate.<anonymous> (SleepMonitorDescriptionActivity.kt:35)");
            }
            boolean zChangedInstance = composer.changedInstance(sleepMonitorDescriptionActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.q7j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SleepMonitorDescriptionActivity.sa(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            u7j.d(sleepMonitorDescriptionActivity, (Function0) objRememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit sa(SleepMonitorDescriptionActivity sleepMonitorDescriptionActivity) {
        sleepMonitorDescriptionActivity.qa();
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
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
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1639514617, true, new Function2() { // from class: com.oplus.aiunit.vision.p7j
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SleepMonitorDescriptionActivity.ra(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    public final void qa() {
        qmd.c().a(Uri.parse("healthap://app/path=113?extra_launch_type=7&jumpUrl=health-guide/index.html?page=devices&steerCode=sleepalignment"), null);
    }
}
