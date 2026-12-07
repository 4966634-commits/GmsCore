package com.heytap.health.cardiovascular.ui;

import androidx.annotation.StringRes;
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
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.my2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\nB\u001b\b\u0004\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u000e\u0010\r\u0082\u0001\u0002\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/e;", "", "", "strId", "marginTop", "<init>", "(II)V", "", "b", "(Landroidx/compose/runtime/Composer;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "getStrId", "()I", "getMarginTop", "Lcom/heytap/health/cardiovascular/ui/e$a;", "Lcom/heytap/health/cardiovascular/ui/e$b;", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardiovascularComposeTextTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardiovascularComposeTextTheme.kt\ncom/heytap/health/cardiovascular/ui/TextLevel\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,112:1\n154#2:113\n154#2:114\n154#2:115\n*S KotlinDebug\n*F\n+ 1 CardiovascularComposeTextTheme.kt\ncom/heytap/health/cardiovascular/ui/TextLevel\n*L\n49#1:113\n56#1:114\n63#1:115\n*E\n"})
/* loaded from: classes8.dex */
public abstract class e {

    /* renamed from: a, reason: from kotlin metadata */
    public final int strId;

    /* renamed from: b, reason: from kotlin metadata */
    public final int marginTop;

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/e$a;", "Lcom/heytap/health/cardiovascular/ui/e;", "", "strId", "marginTop", "<init>", "(II)V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends e {
        public a(int i, int i2) {
            super(i, i2, null);
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/e$b;", "Lcom/heytap/health/cardiovascular/ui/e;", "", "strId", "marginTop", "<init>", "(II)V", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends e {
        public b(int i, int i2) {
            super(i, i2, null);
        }
    }

    public /* synthetic */ e(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2);
    }

    public static final Unit c(e eVar, int i, Composer composer, int i2) {
        eVar.b(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void b(@Nullable Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1189387306);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1189387306, i2, -1, "com.heytap.health.cardiovascular.ui.TextLevel.GenerateCompose (CardiovascularComposeTextTheme.kt:42)");
            }
            if (this instanceof b) {
                composerStartRestartGroup.startReplaceGroup(-442851754);
                my2.e(this.strId, PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(this.marginTop), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 0, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (!(this instanceof a)) {
                    composerStartRestartGroup.startReplaceGroup(539902519);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(-442431084);
                my2.c(this.strId, PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(this.marginTop), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 0, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.e7n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.health.cardiovascular.ui.e.c(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public e(@StringRes int i, int i2) {
        this.strId = i;
        this.marginTop = i2;
    }
}
