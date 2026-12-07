package com.oplus.aiunit.vision;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.LiveData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "sportMode", "Landroidx/lifecycle/LiveData;", "Lcom/oplus/aiunit/vision/n1l;", "liveData", "", "b", "(ILandroidx/lifecycle/LiveData;Landroidx/compose/runtime/Composer;I)V", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEmptySpaceCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmptySpaceCard.kt\ncom/heytap/sports/home/compose/EmptySpaceCardKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,49:1\n154#2:50\n154#2:51\n*S KotlinDebug\n*F\n+ 1 EmptySpaceCard.kt\ncom/heytap/sports/home/compose/EmptySpaceCardKt\n*L\n37#1:50\n45#1:51\n*E\n"})
/* loaded from: classes7.dex */
public final class fw6 {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void b(final int i, @Nullable final LiveData<SportsHomeRecordData> liveData, @Nullable Composer composer, final int i2) {
        int i3;
        State stateObserveAsState;
        Composer composerStartRestartGroup = composer.startRestartGroup(2138996493);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(liveData) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2138996493, i3, -1, "com.heytap.sports.home.compose.EmptySpaceCard (EmptySpaceCard.kt:30)");
            }
            if (liveData == null) {
                composerStartRestartGroup.startReplaceGroup(-1585130236);
                composerStartRestartGroup.endReplaceGroup();
                stateObserveAsState = null;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1713701219);
                stateObserveAsState = LiveDataAdapterKt.observeAsState(liveData, new SportsHomeRecordData(0L, null, 3, null), composerStartRestartGroup, (i3 >> 3) & 14);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (stateObserveAsState == null || ((SportsHomeRecordData) stateObserveAsState.getValue()).b().isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(-1585024711);
                BoxKt.Box(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(3)), 0.0f, 1, null), composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (((SportsHomeRecordData) stateObserveAsState.getValue()).b().size() != 1 || i == 31) {
                    composerStartRestartGroup.startReplaceGroup(-1586304267);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1584772712);
                    BoxKt.Box(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(96)), 0.0f, 1, null), composerStartRestartGroup, 6);
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ew6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return fw6.c(i, liveData, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit c(int i, LiveData liveData, int i2, Composer composer, int i3) {
        b(i, liveData, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }
}
