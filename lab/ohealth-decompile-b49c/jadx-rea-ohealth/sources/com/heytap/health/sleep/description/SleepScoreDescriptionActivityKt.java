package com.heytap.health.sleep.description;

import android.graphics.Typeface;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.ConstrainScope;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutBaseScope;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.Dimension;
import androidx.constraintlayout.compose.HorizontalAnchorable;
import androidx.constraintlayout.compose.Measurer;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import androidx.constraintlayout.compose.VerticalAnchorable;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health_base.R$color;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.description.SleepScoreDescriptionActivityKt;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.pt8;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Landroidx/appcompat/app/AppCompatActivity;", "attachedActivity", "", "j", "(Landroidx/appcompat/app/AppCompatActivity;Landroidx/compose/runtime/Composer;I)V", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.STREAMING_FORMAT_HLS, "f", "sleep_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepScoreDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepScoreDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepScoreDescriptionActivityKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,361:1\n73#2,7:362\n80#2:397\n84#2:402\n74#2,6:404\n80#2:438\n84#2:454\n78#3,11:369\n91#3:401\n78#3,11:410\n91#3:453\n456#4,8:380\n464#4,3:394\n467#4,3:398\n456#4,8:421\n464#4,3:435\n467#4,3:450\n25#4:459\n3737#5,6:388\n3737#5,6:429\n154#6:403\n154#6:439\n154#6:440\n154#6:441\n154#6:442\n154#6:443\n154#6:444\n154#6:445\n154#6:446\n154#6:447\n154#6:448\n154#6:449\n73#7,4:455\n77#7,20:466\n955#8,6:460\n*S KotlinDebug\n*F\n+ 1 SleepScoreDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepScoreDescriptionActivityKt\n*L\n61#1:362,7\n61#1:397\n61#1:402\n72#1:404,6\n72#1:438\n72#1:454\n61#1:369,11\n61#1:401\n72#1:410,11\n72#1:453\n61#1:380,8\n61#1:394,3\n61#1:398,3\n72#1:421,8\n72#1:435,3\n72#1:450,3\n203#1:459\n61#1:388,6\n72#1:429,6\n72#1:403\n73#1:439\n82#1:440\n90#1:441\n99#1:442\n103#1:443\n111#1:444\n115#1:445\n123#1:446\n132#1:447\n153#1:448\n174#1:449\n203#1:455,4\n203#1:466,20\n203#1:460,6\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepScoreDescriptionActivityKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<ConstrainScope, Unit> {
        public static final a i = new a();

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSleepScoreDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepScoreDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepScoreDescriptionActivityKt$ConstraintLayout$1$2$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,361:1\n154#2:362\n*S KotlinDebug\n*F\n+ 1 SleepScoreDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepScoreDescriptionActivityKt$ConstraintLayout$1$2$1\n*L\n238#1:362\n*E\n"})
    public static final class b implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;
        public final /* synthetic */ ConstraintLayoutBaseScope.VerticalAnchor j;

        public b(ConstrainedLayoutReference constrainedLayoutReference, ConstraintLayoutBaseScope.VerticalAnchor verticalAnchor) {
            this.i = constrainedLayoutReference;
            this.j = verticalAnchor;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getTop(), 0.0f, 0.0f, 6, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), this.j, Dp.m4370constructorimpl(2), 0.0f, 4, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getBottom(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
            Dimension.Companion companion = Dimension.INSTANCE;
            constrainAs.setHeight(companion.getFillToConstraints());
            constrainAs.setWidth(companion.getFillToConstraints());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSleepScoreDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepScoreDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepScoreDescriptionActivityKt$ConstraintLayout$1$3$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,361:1\n154#2:362\n*S KotlinDebug\n*F\n+ 1 SleepScoreDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepScoreDescriptionActivityKt$ConstraintLayout$1$3$1\n*L\n255#1:362\n*E\n"})
    public static final class c implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public c(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getBottom(), Dp.m4370constructorimpl(2), 0.0f, 4, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSleepScoreDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepScoreDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepScoreDescriptionActivityKt$ConstraintLayout$1$4$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,361:1\n154#2:362\n*S KotlinDebug\n*F\n+ 1 SleepScoreDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepScoreDescriptionActivityKt$ConstraintLayout$1$4$1\n*L\n272#1:362\n*E\n"})
    public static final class d implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;
        public final /* synthetic */ ConstraintLayoutBaseScope.VerticalAnchor j;

        public d(ConstrainedLayoutReference constrainedLayoutReference, ConstraintLayoutBaseScope.VerticalAnchor verticalAnchor) {
            this.i = constrainedLayoutReference;
            this.j = verticalAnchor;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getTop(), 0.0f, 0.0f, 6, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), this.j, Dp.m4370constructorimpl(2), 0.0f, 4, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getBottom(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
            Dimension.Companion companion = Dimension.INSTANCE;
            constrainAs.setHeight(companion.getFillToConstraints());
            constrainAs.setWidth(companion.getFillToConstraints());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSleepScoreDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepScoreDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepScoreDescriptionActivityKt$ConstraintLayout$1$5$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,361:1\n154#2:362\n*S KotlinDebug\n*F\n+ 1 SleepScoreDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepScoreDescriptionActivityKt$ConstraintLayout$1$5$1\n*L\n289#1:362\n*E\n"})
    public static final class e implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public e(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getBottom(), Dp.m4370constructorimpl(2), 0.0f, 4, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSleepScoreDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepScoreDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepScoreDescriptionActivityKt$ConstraintLayout$1$6$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,361:1\n154#2:362\n*S KotlinDebug\n*F\n+ 1 SleepScoreDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepScoreDescriptionActivityKt$ConstraintLayout$1$6$1\n*L\n307#1:362\n*E\n"})
    public static final class f implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;
        public final /* synthetic */ ConstraintLayoutBaseScope.VerticalAnchor j;

        public f(ConstrainedLayoutReference constrainedLayoutReference, ConstraintLayoutBaseScope.VerticalAnchor verticalAnchor) {
            this.i = constrainedLayoutReference;
            this.j = verticalAnchor;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getTop(), 0.0f, 0.0f, 6, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), this.j, Dp.m4370constructorimpl(2), 0.0f, 4, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getBottom(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
            Dimension.Companion companion = Dimension.INSTANCE;
            constrainAs.setHeight(companion.getFillToConstraints());
            constrainAs.setWidth(companion.getFillToConstraints());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSleepScoreDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepScoreDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepScoreDescriptionActivityKt$ConstraintLayout$1$7$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,361:1\n154#2:362\n*S KotlinDebug\n*F\n+ 1 SleepScoreDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepScoreDescriptionActivityKt$ConstraintLayout$1$7$1\n*L\n324#1:362\n*E\n"})
    public static final class g implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public g(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getBottom(), Dp.m4370constructorimpl(2), 0.0f, 4, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSleepScoreDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepScoreDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepScoreDescriptionActivityKt$ConstraintLayout$1$8$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,361:1\n154#2:362\n*S KotlinDebug\n*F\n+ 1 SleepScoreDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepScoreDescriptionActivityKt$ConstraintLayout$1$8$1\n*L\n342#1:362\n*E\n"})
    public static final class h implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;
        public final /* synthetic */ ConstraintLayoutBaseScope.VerticalAnchor j;

        public h(ConstrainedLayoutReference constrainedLayoutReference, ConstraintLayoutBaseScope.VerticalAnchor verticalAnchor) {
            this.i = constrainedLayoutReference;
            this.j = verticalAnchor;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getTop(), 0.0f, 0.0f, 6, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), this.j, Dp.m4370constructorimpl(2), 0.0f, 4, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getBottom(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
            Dimension.Companion companion = Dimension.INSTANCE;
            constrainAs.setHeight(companion.getFillToConstraints());
            constrainAs.setWidth(companion.getFillToConstraints());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Composable
    public static final void f(@NotNull final AppCompatActivity attachedActivity, @Nullable Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(attachedActivity, "attachedActivity");
        Composer composerStartRestartGroup = composer.startRestartGroup(1651377352);
        if ((i & 1) == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1651377352, i, -1, "com.heytap.health.sleep.description.ClickableText (SleepScoreDescriptionActivity.kt:359)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.fbj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepScoreDescriptionActivityKt.g(attachedActivity, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit g(AppCompatActivity appCompatActivity, int i, Composer composer, int i2) {
        f(appCompatActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void h(@NotNull final AppCompatActivity attachedActivity, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(attachedActivity, "attachedActivity");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1055285644);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(attachedActivity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1055285644, i2, -1, "com.heytap.health.sleep.description.ConstraintLayout (SleepScoreDescriptionActivity.kt:201)");
            }
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null);
            composerStartRestartGroup.startReplaceableGroup(-270267587);
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new Measurer();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final Measurer measurer = (Measurer) objRememberedValue;
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new ConstraintLayoutScope();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue2;
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceableGroup();
            Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope, (MutableState<Boolean>) objRememberedValue3, measurer, composerStartRestartGroup, 4544);
            MeasurePolicy measurePolicyComponent1 = pairRememberConstraintLayoutMeasurePolicy.component1();
            final Function0<Unit> function0Component2 = pairRememberConstraintLayoutMeasurePolicy.component2();
            final int i3 = 6;
            LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierWrapContentHeight$default, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.health.sleep.description.SleepScoreDescriptionActivityKt$ConstraintLayout$$inlined$ConstraintLayout$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    invoke2(semanticsPropertyReceiver);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull SemanticsPropertyReceiver semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    ToolingUtilsKt.setDesignInfoProvider(semantics, measurer);
                }
            }, 1, null), ComposableLambdaKt.composableLambda(composerStartRestartGroup, -819894182, true, new Function2<Composer, Integer, Unit>() { // from class: com.heytap.health.sleep.description.SleepScoreDescriptionActivityKt$ConstraintLayout$$inlined$ConstraintLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                @Composable
                public final void invoke(@Nullable Composer composer3, int i4) {
                    if (((i4 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.reset();
                    ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                    composer3.startReplaceGroup(-1632536004);
                    ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent6 = constrainedLayoutReferencesCreateRefs.component6();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent7 = constrainedLayoutReferencesCreateRefs.component7();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent8 = constrainedLayoutReferencesCreateRefs.component8();
                    ConstraintLayoutBaseScope.VerticalAnchor verticalAnchorM4646createEndBarrier3ABfNKs$default = ConstraintLayoutBaseScope.m4646createEndBarrier3ABfNKs$default(constraintLayoutScope2, new ConstrainedLayoutReference[]{constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent3, constrainedLayoutReferenceComponent5, constrainedLayoutReferenceComponent7}, 0.0f, 2, null);
                    String string = attachedActivity.getString(R$string.health_sleep_appraise_excellent);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    long sp = TextUnitKt.getSp(14);
                    int i5 = R$color.health_base_black_85alpha;
                    long jColorResource = ColorResources_androidKt.colorResource(i5, composer3, 0);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    Object objRememberedValue4 = composer3.rememberedValue();
                    Composer.Companion companion3 = Composer.INSTANCE;
                    if (objRememberedValue4 == companion3.getEmpty()) {
                        objRememberedValue4 = SleepScoreDescriptionActivityKt.a.i;
                        composer3.updateRememberedValue(objRememberedValue4);
                    }
                    float f2 = 106;
                    float f3 = 40;
                    TextKt.m1514Text4IGK_g(string, SizeKt.wrapContentWidth$default(SizeKt.wrapContentHeight$default(SizeKt.m587defaultMinSizeVpY3zN4(SizeKt.m608width3ABfNKs(BackgroundKt.m202backgroundbw27NRU$default(constraintLayoutScope2.constrainAs(companion2, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue4), ColorKt.Color(1500735231), null, 2, null), Dp.m4370constructorimpl(f2)), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f3)), null, false, 3, null), null, false, 3, null), jColorResource, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 131056);
                    String string2 = attachedActivity.getString(R$string.health_sleep_score_description_desc4);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    long sp2 = TextUnitKt.getSp(14);
                    long jColorResource2 = ColorResources_androidKt.colorResource(i5, composer3, 0);
                    boolean zChanged = composer3.changed(constrainedLayoutReferenceComponent1) | composer3.changed(verticalAnchorM4646createEndBarrier3ABfNKs$default);
                    Object objRememberedValue5 = composer3.rememberedValue();
                    if (zChanged || objRememberedValue5 == companion3.getEmpty()) {
                        objRememberedValue5 = new SleepScoreDescriptionActivityKt.b(constrainedLayoutReferenceComponent1, verticalAnchorM4646createEndBarrier3ABfNKs$default);
                        composer3.updateRememberedValue(objRememberedValue5);
                    }
                    TextKt.m1514Text4IGK_g(string2, SizeKt.wrapContentWidth$default(SizeKt.wrapContentHeight$default(BackgroundKt.m202backgroundbw27NRU$default(constraintLayoutScope2.constrainAs(companion2, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue5), ColorKt.Color(1500735231), null, 2, null), null, false, 3, null), null, false, 3, null), jColorResource2, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 131056);
                    String string3 = attachedActivity.getString(R$string.health_sleep_appraise_well);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    long sp3 = TextUnitKt.getSp(14);
                    long jColorResource3 = ColorResources_androidKt.colorResource(i5, composer3, 0);
                    boolean zChanged2 = composer3.changed(constrainedLayoutReferenceComponent1);
                    Object objRememberedValue6 = composer3.rememberedValue();
                    if (zChanged2 || objRememberedValue6 == companion3.getEmpty()) {
                        objRememberedValue6 = new SleepScoreDescriptionActivityKt.c(constrainedLayoutReferenceComponent1);
                        composer3.updateRememberedValue(objRememberedValue6);
                    }
                    TextKt.m1514Text4IGK_g(string3, SizeKt.wrapContentWidth$default(SizeKt.wrapContentHeight$default(SizeKt.m587defaultMinSizeVpY3zN4(SizeKt.m608width3ABfNKs(BackgroundKt.m202backgroundbw27NRU$default(constraintLayoutScope2.constrainAs(companion2, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue6), ColorKt.Color(1064527615), null, 2, null), Dp.m4370constructorimpl(f2)), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f3)), null, false, 3, null), null, false, 3, null), jColorResource3, sp3, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 131056);
                    String string4 = attachedActivity.getString(R$string.health_sleep_score_description_desc5);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    long sp4 = TextUnitKt.getSp(14);
                    long jColorResource4 = ColorResources_androidKt.colorResource(i5, composer3, 0);
                    boolean zChanged3 = composer3.changed(constrainedLayoutReferenceComponent3) | composer3.changed(verticalAnchorM4646createEndBarrier3ABfNKs$default);
                    Object objRememberedValue7 = composer3.rememberedValue();
                    if (zChanged3 || objRememberedValue7 == companion3.getEmpty()) {
                        objRememberedValue7 = new SleepScoreDescriptionActivityKt.d(constrainedLayoutReferenceComponent3, verticalAnchorM4646createEndBarrier3ABfNKs$default);
                        composer3.updateRememberedValue(objRememberedValue7);
                    }
                    TextKt.m1514Text4IGK_g(string4, SizeKt.wrapContentWidth$default(SizeKt.wrapContentHeight$default(BackgroundKt.m202backgroundbw27NRU$default(constraintLayoutScope2.constrainAs(companion2, constrainedLayoutReferenceComponent4, (Function1) objRememberedValue7), ColorKt.Color(1064527615), null, 2, null), null, false, 3, null), null, false, 3, null), jColorResource4, sp4, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 131056);
                    String string5 = attachedActivity.getString(R$string.health_sleep_appraise_general);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    long sp5 = TextUnitKt.getSp(14);
                    long jColorResource5 = ColorResources_androidKt.colorResource(i5, composer3, 0);
                    boolean zChanged4 = composer3.changed(constrainedLayoutReferenceComponent3);
                    Object objRememberedValue8 = composer3.rememberedValue();
                    if (zChanged4 || objRememberedValue8 == companion3.getEmpty()) {
                        objRememberedValue8 = new SleepScoreDescriptionActivityKt.e(constrainedLayoutReferenceComponent3);
                        composer3.updateRememberedValue(objRememberedValue8);
                    }
                    TextKt.m1514Text4IGK_g(string5, SizeKt.wrapContentWidth$default(SizeKt.wrapContentHeight$default(SizeKt.m587defaultMinSizeVpY3zN4(SizeKt.m608width3ABfNKs(BackgroundKt.m202backgroundbw27NRU$default(constraintLayoutScope2.constrainAs(companion2, constrainedLayoutReferenceComponent5, (Function1) objRememberedValue8), ColorKt.Color(645097215), null, 2, null), Dp.m4370constructorimpl(f2)), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f3)), null, false, 3, null), null, false, 3, null), jColorResource5, sp5, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 131056);
                    String string6 = attachedActivity.getString(R$string.health_sleep_score_description_desc6);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    long sp6 = TextUnitKt.getSp(14);
                    long jColorResource6 = ColorResources_androidKt.colorResource(i5, composer3, 0);
                    TextAlign.Companion companion4 = TextAlign.INSTANCE;
                    int iM4262getCentere0LSkKk = companion4.m4262getCentere0LSkKk();
                    boolean zChanged5 = composer3.changed(constrainedLayoutReferenceComponent5) | composer3.changed(verticalAnchorM4646createEndBarrier3ABfNKs$default);
                    Object objRememberedValue9 = composer3.rememberedValue();
                    if (zChanged5 || objRememberedValue9 == companion3.getEmpty()) {
                        objRememberedValue9 = new SleepScoreDescriptionActivityKt.f(constrainedLayoutReferenceComponent5, verticalAnchorM4646createEndBarrier3ABfNKs$default);
                        composer3.updateRememberedValue(objRememberedValue9);
                    }
                    TextKt.m1514Text4IGK_g(string6, SizeKt.wrapContentWidth$default(SizeKt.wrapContentHeight$default(BackgroundKt.m202backgroundbw27NRU$default(constraintLayoutScope2.constrainAs(companion2, constrainedLayoutReferenceComponent6, (Function1) objRememberedValue9), ColorKt.Color(645097215), null, 2, null), null, false, 3, null), null, false, 3, null), jColorResource6, sp6, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(iM4262getCentere0LSkKk), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 130544);
                    String string7 = attachedActivity.getString(R$string.health_sleep_appraise_worse);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    long sp7 = TextUnitKt.getSp(14);
                    long jColorResource7 = ColorResources_androidKt.colorResource(i5, composer3, 0);
                    boolean zChanged6 = composer3.changed(constrainedLayoutReferenceComponent5);
                    Object objRememberedValue10 = composer3.rememberedValue();
                    if (zChanged6 || objRememberedValue10 == companion3.getEmpty()) {
                        objRememberedValue10 = new SleepScoreDescriptionActivityKt.g(constrainedLayoutReferenceComponent5);
                        composer3.updateRememberedValue(objRememberedValue10);
                    }
                    TextKt.m1514Text4IGK_g(string7, SizeKt.wrapContentWidth$default(SizeKt.wrapContentHeight$default(SizeKt.m587defaultMinSizeVpY3zN4(SizeKt.m608width3ABfNKs(BackgroundKt.m202backgroundbw27NRU$default(constraintLayoutScope2.constrainAs(companion2, constrainedLayoutReferenceComponent7, (Function1) objRememberedValue10), ColorKt.Color(208889599), null, 2, null), Dp.m4370constructorimpl(f2)), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f3)), null, false, 3, null), null, false, 3, null), jColorResource7, sp7, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 131056);
                    String string8 = attachedActivity.getString(R$string.health_sleep_score_description_desc7);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    long sp8 = TextUnitKt.getSp(14);
                    long jColorResource8 = ColorResources_androidKt.colorResource(i5, composer3, 0);
                    int iM4262getCentere0LSkKk2 = companion4.m4262getCentere0LSkKk();
                    boolean zChanged7 = composer3.changed(constrainedLayoutReferenceComponent7) | composer3.changed(verticalAnchorM4646createEndBarrier3ABfNKs$default);
                    Object objRememberedValue11 = composer3.rememberedValue();
                    if (zChanged7 || objRememberedValue11 == companion3.getEmpty()) {
                        objRememberedValue11 = new SleepScoreDescriptionActivityKt.h(constrainedLayoutReferenceComponent7, verticalAnchorM4646createEndBarrier3ABfNKs$default);
                        composer3.updateRememberedValue(objRememberedValue11);
                    }
                    TextKt.m1514Text4IGK_g(string8, SizeKt.wrapContentWidth$default(SizeKt.wrapContentHeight$default(BackgroundKt.m202backgroundbw27NRU$default(constraintLayoutScope2.constrainAs(companion2, constrainedLayoutReferenceComponent8, (Function1) objRememberedValue11), ColorKt.Color(208889599), null, 2, null), null, false, 3, null), null, false, 3, null), jColorResource8, sp8, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(iM4262getCentere0LSkKk2), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 130544);
                    composer3.endReplaceGroup();
                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                        function0Component2.invoke();
                    }
                }
            }), measurePolicyComponent1, composerStartRestartGroup, 48, 0);
            composer2 = composerStartRestartGroup;
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.gbj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepScoreDescriptionActivityKt.i(attachedActivity, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit i(AppCompatActivity appCompatActivity, int i, Composer composer, int i2) {
        h(appCompatActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void j(@NotNull final AppCompatActivity attachedActivity, @Nullable Composer composer, final int i) {
        int i2;
        final AppCompatActivity appCompatActivity;
        Intrinsics.checkNotNullParameter(attachedActivity, "attachedActivity");
        Composer composerStartRestartGroup = composer.startRestartGroup(1568644633);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(attachedActivity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            appCompatActivity = attachedActivity;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1568644633, i2, -1, "com.heytap.health.sleep.description.ContentView (SleepScoreDescriptionActivity.kt:59)");
            }
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String string = attachedActivity.getString(R$string.health_sleep_score_tip);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            pt8.n(attachedActivity, true, string, composerStartRestartGroup, (i2 & 14) | 48);
            appCompatActivity = attachedActivity;
            pt8.i(null, appCompatActivity, ComposableLambdaKt.rememberComposableLambda(-1480972989, true, new Function2() { // from class: com.oplus.aiunit.vision.cbj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepScoreDescriptionActivityKt.k(attachedActivity, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 << 3) & 112) | RendererCapabilities.DECODER_SUPPORT_MASK, 1);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.dbj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepScoreDescriptionActivityKt.l(appCompatActivity, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit k(AppCompatActivity appCompatActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1480972989, i, -1, "com.heytap.health.sleep.description.ContentView.<anonymous>.<anonymous> (SleepScoreDescriptionActivity.kt:64)");
            }
            m(appCompatActivity, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit l(AppCompatActivity appCompatActivity, int i, Composer composer, int i2) {
        j(appCompatActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void m(@NotNull final AppCompatActivity attachedActivity, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(attachedActivity, "attachedActivity");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1263724645);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(attachedActivity) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1263724645, i2, -1, "com.heytap.health.sleep.description.Description (SleepScoreDescriptionActivity.kt:70)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f2 = 24;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(dv0.c(companion), Dp.m4370constructorimpl(f2), 0.0f, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(40), 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(20)), composerStartRestartGroup, 6);
            String string = attachedActivity.getString(R$string.health_sleep_score_description_desc1);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            long sp = TextUnitKt.getSp(16);
            int i3 = R$color.health_base_black;
            int i4 = i2;
            long jColorResource = ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0);
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(string, (Modifier) null, jColorResource, sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 130994);
            float f3 = 8;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f3)), composer2, 6);
            String string2 = attachedActivity.getString(R$string.health_sleep_score_description_desc2_v2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            long sp2 = TextUnitKt.getSp(14);
            int i5 = R$color.health_base_black_55alpha;
            TextKt.m1514Text4IGK_g(string2, (Modifier) null, ColorResources_androidKt.colorResource(i5, composer2, 0), sp2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            float f4 = 30;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f4)), composer2, 6);
            String string3 = attachedActivity.getString(R$string.health_sleep_score_description_desc3);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            long sp3 = TextUnitKt.getSp(16);
            long jColorResource2 = ColorResources_androidKt.colorResource(i3, composer2, 0);
            Typeface typefaceCreate2 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
            TextKt.m1514Text4IGK_g(string3, (Modifier) null, jColorResource2, sp3, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 130994);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f3)), composer2, 6);
            int i6 = i4 & 14;
            h(attachedActivity, composer2, i6);
            float f5 = 12;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f5)), composer2, 6);
            String string4 = attachedActivity.getString(R$string.health_sleep_score_description_desc8);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            TextKt.m1514Text4IGK_g(string4, (Modifier) null, ColorResources_androidKt.colorResource(i5, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f5)), composer2, 6);
            f(attachedActivity, composer2, i6);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f5)), composer2, 6);
            String string5 = attachedActivity.getString(R$string.health_sleep_score_description_desc10);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            TextKt.m1514Text4IGK_g(string5, (Modifier) null, ColorResources_androidKt.colorResource(i5, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f4)), composer2, 6);
            String string6 = attachedActivity.getString(R$string.health_sleep_score_description_desc11);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            long sp4 = TextUnitKt.getSp(16);
            long jColorResource3 = ColorResources_androidKt.colorResource(i3, composer2, 0);
            Typeface typefaceCreate3 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate3, "create(...)");
            TextKt.m1514Text4IGK_g(string6, (Modifier) null, jColorResource3, sp4, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate3), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 130994);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f3)), composer2, 6);
            String string7 = attachedActivity.getString(R$string.health_sleep_score_description_desc12);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            long sp5 = TextUnitKt.getSp(14);
            long jColorResource4 = ColorResources_androidKt.colorResource(i3, composer2, 0);
            Typeface typefaceCreate4 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate4, "create(...)");
            TextKt.m1514Text4IGK_g(string7, (Modifier) null, jColorResource4, sp5, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate4), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 130994);
            String string8 = attachedActivity.getString(R$string.health_sleep_score_description_desc13);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            TextKt.m1514Text4IGK_g(string8, (Modifier) null, ColorResources_androidKt.colorResource(i5, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            String string9 = attachedActivity.getString(R$string.health_sleep_score_description_desc14);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            TextKt.m1514Text4IGK_g(string9, (Modifier) null, ColorResources_androidKt.colorResource(i5, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f5)), composer2, 6);
            String string10 = attachedActivity.getString(R$string.health_sleep_score_description_desc15);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            long sp6 = TextUnitKt.getSp(14);
            long jColorResource5 = ColorResources_androidKt.colorResource(i3, composer2, 0);
            Typeface typefaceCreate5 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate5, "create(...)");
            TextKt.m1514Text4IGK_g(string10, (Modifier) null, jColorResource5, sp6, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate5), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 130994);
            String string11 = attachedActivity.getString(R$string.health_sleep_score_description_desc16);
            Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
            TextKt.m1514Text4IGK_g(string11, (Modifier) null, ColorResources_androidKt.colorResource(i5, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            String string12 = attachedActivity.getString(R$string.health_sleep_score_description_desc17);
            Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
            TextKt.m1514Text4IGK_g(string12, (Modifier) null, ColorResources_androidKt.colorResource(i5, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f5)), composer2, 6);
            String string13 = attachedActivity.getString(R$string.health_sleep_score_description_desc21);
            Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
            long sp7 = TextUnitKt.getSp(14);
            long jColorResource6 = ColorResources_androidKt.colorResource(i3, composer2, 0);
            Typeface typefaceCreate6 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate6, "create(...)");
            TextKt.m1514Text4IGK_g(string13, (Modifier) null, jColorResource6, sp7, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate6), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 130994);
            String string14 = attachedActivity.getString(R$string.health_sleep_score_description_desc22);
            Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
            TextKt.m1514Text4IGK_g(string14, (Modifier) null, ColorResources_androidKt.colorResource(i5, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            String string15 = attachedActivity.getString(R$string.health_sleep_score_description_desc23);
            Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
            TextKt.m1514Text4IGK_g(string15, (Modifier) null, ColorResources_androidKt.colorResource(i5, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ebj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepScoreDescriptionActivityKt.n(attachedActivity, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit n(AppCompatActivity appCompatActivity, int i, Composer composer, int i2) {
        m(appCompatActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
