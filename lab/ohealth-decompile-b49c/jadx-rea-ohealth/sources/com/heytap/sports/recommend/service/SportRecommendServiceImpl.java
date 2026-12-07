package com.heytap.sports.recommend.service;

import android.content.Context;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.sport.services.SportRecommendService;
import com.heytap.sports.recommend.repo.RecommendRepo;
import com.heytap.sports.recommend.service.SportRecommendServiceImpl;
import com.heytap.sports.recommend.ui.DataShowKt;
import com.heytap.sports.recommend.ui.UploadSelectedData;
import com.oplus.aiunit.vision.bw2;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i1f;
import com.oplus.aiunit.vision.nl0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Route(path = "/recommend/SportRecommendService")
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003¨\u0006\u0015"}, d2 = {"Lcom/heytap/sports/recommend/service/SportRecommendServiceImpl;", "Lcom/heytap/health/sport/services/SportRecommendService;", "<init>", "()V", "Lcom/heytap/health/base/base/BaseActivity;", "activity", "", "K", "(Lcom/heytap/health/base/base/BaseActivity;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "V3", "(Lcom/heytap/health/base/base/BaseActivity;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "", "Z3", "()Z", "Landroid/content/Context;", "context", "init", "(Landroid/content/Context;)V", "z1", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRecommendServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecommendServiceImpl.kt\ncom/heytap/sports/recommend/service/SportRecommendServiceImpl\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,62:1\n154#2:63\n*S KotlinDebug\n*F\n+ 1 SportRecommendServiceImpl.kt\ncom/heytap/sports/recommend/service/SportRecommendServiceImpl\n*L\n32#1:63\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecommendServiceImpl implements SportRecommendService {
    public static final Unit B3(SportRecommendServiceImpl sportRecommendServiceImpl, BaseActivity baseActivity, int i, Composer composer, int i2) {
        sportRecommendServiceImpl.K(baseActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit e4(SportRecommendServiceImpl sportRecommendServiceImpl, BaseActivity baseActivity, Modifier modifier, int i, Composer composer, int i2) {
        sportRecommendServiceImpl.V3(baseActivity, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.sport.services.SportRecommendService
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public void K(@NotNull final BaseActivity activity, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Composer composerStartRestartGroup = composer.startRestartGroup(1787231008);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(activity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1787231008, i2, -1, "com.heytap.sports.recommend.service.SportRecommendServiceImpl.CreateCompose (SportRecommendServiceImpl.kt:30)");
            }
            float f = 16;
            V3(activity, PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(12), Dp.m4370constructorimpl(f), 0.0f, 8, null), composerStartRestartGroup, ((i2 << 3) & 896) | (i2 & 14));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ujk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportRecommendServiceImpl.B3(this.i, activity, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.heytap.health.sport.services.SportRecommendService
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public void V3(@NotNull final BaseActivity activity, @NotNull final Modifier modifier, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer composerStartRestartGroup = composer.startRestartGroup(1235932189);
        if ((i & 48) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 17) == 16 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1235932189, i2, -1, "com.heytap.sports.recommend.service.SportRecommendServiceImpl.CreateCompose (SportRecommendServiceImpl.kt:35)");
            }
            bw2.v0(modifier, composerStartRestartGroup, (i2 >> 3) & 14, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.vjk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportRecommendServiceImpl.e4(this.i, activity, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.heytap.health.sport.services.SportRecommendService
    public boolean Z3() {
        if (i1f.c() && nl0.f()) {
            return false;
        }
        return euf.a.u();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    @Override // com.heytap.health.sport.services.SportRecommendService
    public void z1() {
        euf eufVar = euf.a;
        if (eufVar.b() && eufVar.m()) {
            boolean zT = eufVar.t();
            f2b.o("SportRecommendServiceImpl", "checkAndResendQuestionnaire isSent: " + zT);
            if (zT) {
                return;
            }
            UploadSelectedData uploadSelectedDataL = eufVar.l();
            if (uploadSelectedDataL.getUserAnsList().isEmpty()) {
                return;
            }
            byte[] bArrT0 = DataShowKt.t0(uploadSelectedDataL);
            f2b.o("SportRecommendServiceImpl", "checkAndResendQuestionnaire sending...");
            new RecommendRepo().b(bArrT0);
        }
    }
}
