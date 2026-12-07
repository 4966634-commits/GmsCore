package com.heytap.health.sport.services;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.health.base.base.BaseActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/heytap/health/sport/services/SportRecommendService;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "Lcom/heytap/health/base/base/BaseActivity;", "activity", "", "K", "(Lcom/heytap/health/base/base/BaseActivity;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "V3", "(Lcom/heytap/health/base/base/BaseActivity;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "", "Z3", "()Z", "z1", "()V", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public interface SportRecommendService extends IProvider {
    @Composable
    default void K(@NotNull BaseActivity activity, @Nullable Composer composer, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        composer.startReplaceableGroup(-1551385546);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1551385546, i, -1, "com.heytap.health.sport.services.SportRecommendService.CreateCompose (SportRecommendService.kt:9)");
        }
        V3(activity, Modifier.INSTANCE, composer, ((i << 3) & 896) | (i & 14) | 48);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
    }

    @Composable
    void V3(@NotNull BaseActivity baseActivity, @NotNull Modifier modifier, @Nullable Composer composer, int i);

    boolean Z3();

    void z1();
}
