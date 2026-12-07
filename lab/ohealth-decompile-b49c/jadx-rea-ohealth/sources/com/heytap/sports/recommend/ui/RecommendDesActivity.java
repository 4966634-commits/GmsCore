package com.heytap.sports.recommend.ui;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.sport.services.AiTrainerConsentService;
import com.heytap.sports.recommend.R$id;
import com.heytap.sports.recommend.R$layout;
import com.heytap.sports.recommend.R$string;
import com.heytap.sports.recommend.ui.RecommendDesActivity;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.psf;
import com.oplus.aiunit.vision.u1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/recommend/AiTrainerSettingsActivity")
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u008e\u0002"}, d2 = {"Lcom/heytap/sports/recommend/ui/RecommendDesActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "finish", "recommend_release", "enabled", ""}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommendDesActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommendDesActivity.kt\ncom/heytap/sports/recommend/ui/RecommendDesActivity\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,202:1\n81#2:203\n107#2,2:204\n1225#3,6:206\n1225#3,6:212\n*S KotlinDebug\n*F\n+ 1 RecommendDesActivity.kt\ncom/heytap/sports/recommend/ui/RecommendDesActivity\n*L\n63#1:203\n63#1:204,2\n63#1:206,6\n69#1:212,6\n*E\n"})
/* loaded from: classes7.dex */
public final class RecommendDesActivity extends BaseActivity {
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit ra(final RecommendDesActivity recommendDesActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-297362643, i, -1, "com.heytap.sports.recommend.ui.RecommendDesActivity.onCreate.<anonymous>.<anonymous> (RecommendDesActivity.kt:62)");
            }
            Object objRememberedValue = composer.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                euf eufVar = euf.a;
                if (eufVar.r()) {
                    boolean z = eufVar.k() == 1;
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                    composer.updateRememberedValue(objRememberedValue);
                }
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            boolean zSa = sa(mutableState);
            boolean zChangedInstance = composer.changedInstance(recommendDesActivity);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.gsf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecommendDesActivity.ua(this.i, mutableState, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            psf.l(zSa, (Function1) objRememberedValue2, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final boolean sa(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void ta(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final Unit ua(RecommendDesActivity recommendDesActivity, final MutableState mutableState, boolean z) {
        if (z) {
            Object objNavigation = u1.c().a("/recommend/AiTrainerConsentService").navigation();
            AiTrainerConsentService aiTrainerConsentService = objNavigation instanceof AiTrainerConsentService ? (AiTrainerConsentService) objNavigation : null;
            if (aiTrainerConsentService != null && aiTrainerConsentService.I1() == 1) {
                aiTrainerConsentService.setEnabled(true);
                ta(mutableState, true);
            } else if (aiTrainerConsentService != null) {
                aiTrainerConsentService.a2(recommendDesActivity, new Function1() { // from class: com.oplus.aiunit.vision.hsf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecommendDesActivity.va(mutableState, ((Integer) obj).intValue());
                    }
                });
            }
        } else {
            euf.a.E(false);
            ta(mutableState, false);
        }
        return Unit.INSTANCE;
    }

    public static final Unit va(MutableState mutableState, int i) {
        ta(mutableState, i == 1);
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
        setContentView(R$layout.recommend_description_activity);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.toolbar);
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle(getString(R$string.recommend_start_title));
            initToolbar(this, cOUIToolbar, true);
        }
        ComposeView composeView = (ComposeView) findViewById(R$id.compose_view);
        if (composeView != null) {
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-297362643, true, new Function2() { // from class: com.oplus.aiunit.vision.fsf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RecommendDesActivity.ra(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }
}
