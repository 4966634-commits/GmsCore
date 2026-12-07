package com.heytap.health.menstrual_period.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.res.VectorResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.WavUtil;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.R$drawable;
import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.ui.PeriodDescActivity;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.k9n;
import com.oplus.aiunit.vision.mqc;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/menstrual_period/PeriodDescActivity")
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJC\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/PeriodDescActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "Pa", "", "allowViewSizeControl", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Ea", "(Landroidx/compose/runtime/Composer;I)V", "", DBHealthReviewPlan.TITLE, DBHealthReviewPlan.DESC, "", "drawableId", "vectorId", "Landroidx/compose/ui/text/TextStyle;", "secondLevelTitle", "contentStyle", "Aa", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;I)V", "La", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "needJumpToIcon", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeriodDescActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeriodDescActivity.kt\ncom/heytap/health/menstrual_period/ui/PeriodDescActivity\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,280:1\n154#2:281\n154#2:324\n154#2:360\n154#2:361\n154#2:362\n154#2:375\n154#2:381\n154#2:387\n154#2:510\n154#2:511\n154#2:512\n154#2:513\n154#2:514\n154#2:515\n154#2:516\n154#2:517\n1225#3,6:282\n1225#3,6:363\n1225#3,6:369\n73#4,7:288\n80#4:323\n84#4:386\n73#4,7:388\n80#4:423\n73#4,7:424\n80#4:459\n84#4:504\n84#4:509\n78#5,11:295\n78#5,11:331\n91#5:379\n91#5:385\n78#5,11:395\n78#5,11:431\n78#5,11:466\n91#5:498\n91#5:503\n91#5:508\n456#6,8:306\n464#6,3:320\n456#6,8:342\n464#6,3:356\n467#6,3:376\n467#6,3:382\n456#6,8:406\n464#6,3:420\n456#6,8:442\n464#6,3:456\n456#6,8:477\n464#6,3:491\n467#6,3:495\n467#6,3:500\n467#6,3:505\n3737#7,6:314\n3737#7,6:350\n3737#7,6:414\n3737#7,6:450\n3737#7,6:485\n87#8,6:325\n93#8:359\n97#8:380\n68#9,6:460\n74#9:494\n78#9:499\n*S KotlinDebug\n*F\n+ 1 PeriodDescActivity.kt\ncom/heytap/health/menstrual_period/ui/PeriodDescActivity\n*L\n105#1:281\n219#1:324\n227#1:360\n228#1:361\n232#1:362\n243#1:375\n254#1:381\n266#1:387\n110#1:510\n115#1:511\n121#1:512\n126#1:513\n134#1:514\n139#1:515\n201#1:516\n204#1:517\n105#1:282,6\n233#1:363,6\n240#1:369,6\n217#1:288,7\n217#1:323\n217#1:386\n75#1:388,7\n75#1:423\n78#1:424,7\n78#1:459\n78#1:504\n75#1:509\n217#1:295,11\n218#1:331,11\n218#1:379\n217#1:385\n75#1:395,11\n78#1:431,11\n79#1:466,11\n79#1:498\n78#1:503\n75#1:508\n217#1:306,8\n217#1:320,3\n218#1:342,8\n218#1:356,3\n218#1:376,3\n217#1:382,3\n75#1:406,8\n75#1:420,3\n78#1:442,8\n78#1:456,3\n79#1:477,8\n79#1:491,3\n79#1:495,3\n78#1:500,3\n75#1:505,3\n217#1:314,6\n218#1:350,6\n75#1:414,6\n78#1:450,6\n79#1:485,6\n218#1:325,6\n218#1:359\n218#1:380\n79#1:460,6\n79#1:494\n79#1:499\n*E\n"})
/* loaded from: classes10.dex */
public final class PeriodDescActivity extends BaseActivity {
    public static final int k = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean needJumpToIcon;

    public static final ImageView Ba(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = new ImageView(it);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(oth.a(it, 8.0f), oth.a(it, 8.0f)));
        return imageView;
    }

    public static final Unit Ca(Integer num, ImageView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull(num);
        it.setImageResource(num.intValue());
        return Unit.INSTANCE;
    }

    public static final Unit Da(PeriodDescActivity periodDescActivity, String str, String str2, Integer num, Integer num2, TextStyle textStyle, TextStyle textStyle2, int i, Composer composer, int i2) {
        periodDescActivity.Aa(str, str2, num, num2, textStyle, textStyle2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Fa(final PeriodDescActivity periodDescActivity, final TextStyle textStyle, final TextStyle textStyle2, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1311256121, true, new Function3() { // from class: com.oplus.aiunit.vision.ybe
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PeriodDescActivity.Ga(this.i, textStyle, textStyle2, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-683060944, true, new Function3() { // from class: com.oplus.aiunit.vision.zbe
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PeriodDescActivity.Ha(this.i, textStyle2, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-673290383, true, new Function3() { // from class: com.oplus.aiunit.vision.ace
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PeriodDescActivity.Ia(this.i, textStyle, textStyle2, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-663519822, true, new Function3() { // from class: com.oplus.aiunit.vision.bce
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PeriodDescActivity.Ja(this.i, textStyle2, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ga(PeriodDescActivity periodDescActivity, TextStyle textStyle, TextStyle textStyle2, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1311256121, i, -1, "com.heytap.health.menstrual_period.ui.PeriodDescActivity.ContentView.<anonymous>.<anonymous>.<anonymous> (PeriodDescActivity.kt:106)");
            }
            periodDescActivity.La(StringResources_androidKt.stringResource(R$string.health_menstrual_period_physiological_knowledge, composer, 0), composer, 0);
            String strStringResource = StringResources_androidKt.stringResource(R$string.health_menstrual_period_menstruation, composer, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 12;
            TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer, 48, 0, 65532);
            float f2 = 4;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_menstrual_period_menstruation_desc, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle2, composer, 48, 0, 65532);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_menstrual_period_menstrual_cycle, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer, 48, 0, 65532);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_menstrual_period_menstrual_cycle_desc, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle2, composer, 48, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ha(PeriodDescActivity periodDescActivity, TextStyle textStyle, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-683060944, i, -1, "com.heytap.health.menstrual_period.ui.PeriodDescActivity.ContentView.<anonymous>.<anonymous>.<anonymous> (PeriodDescActivity.kt:130)");
            }
            periodDescActivity.La(StringResources_androidKt.stringResource(R$string.health_menstrual_period_prediction_principle, composer, 0), composer, 0);
            String strStringResource = StringResources_androidKt.stringResource(R$string.health_menstrual_period_prediction_principle_desc1, composer, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer, 48, 0, 65532);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_menstrual_period_prediction_principle_desc3, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer, 48, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ia(PeriodDescActivity periodDescActivity, TextStyle textStyle, TextStyle textStyle2, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-673290383, i, -1, "com.heytap.health.menstrual_period.ui.PeriodDescActivity.ContentView.<anonymous>.<anonymous>.<anonymous> (PeriodDescActivity.kt:143)");
            }
            periodDescActivity.La(StringResources_androidKt.stringResource(R$string.health_menstrual_period_chart_interpretation, composer, 0), composer, 0);
            periodDescActivity.Aa(w0h.j(R$string.health_menstrual_period_chart_menstrual_period), w0h.j(R$string.health_menstrual_period_chart_menstrual_period_desc), Integer.valueOf(R$drawable.ic_menstrual_period_8), null, textStyle, textStyle2, composer, ConfigPackage.FRAME_SIZE_4);
            periodDescActivity.Aa(w0h.j(R$string.health_menstrual_period_chart_prediction), w0h.j(R$string.health_menstrual_period_chart_prediction_desc), Integer.valueOf(R$drawable.ic_menstrual_period_8_desc), null, textStyle, textStyle2, composer, ConfigPackage.FRAME_SIZE_4);
            periodDescActivity.Aa(w0h.j(R$string.health_menstrual_period_chart_ovulation), w0h.j(R$string.health_menstrual_period_chart_ovulation_desc), Integer.valueOf(R$drawable.ic_ovulation_period_8_desc), null, textStyle, textStyle2, composer, ConfigPackage.FRAME_SIZE_4);
            periodDescActivity.Aa(w0h.j(R$string.menstrual_ovulation_day), w0h.j(R$string.health_menstrual_period_chart_ovulation_day_desc), Integer.valueOf(R$drawable.ic_ovulation_period_day_small), null, textStyle, textStyle2, composer, ConfigPackage.FRAME_SIZE_4);
            periodDescActivity.Aa(w0h.j(R$string.health_menstrual_period_follicular_phase), w0h.j(R$string.health_menstrual_period_chart_follicular_phase_desc), Integer.valueOf(R$drawable.health_menstrual_period_ic_follicular_phase_small), null, textStyle, textStyle2, composer, ConfigPackage.FRAME_SIZE_4);
            periodDescActivity.Aa(w0h.j(R$string.health_menstrual_period_luteal_phase), w0h.j(R$string.health_menstrual_period_chart_luteal_phase_desc), Integer.valueOf(R$drawable.health_menstrual_period_ic_luteal_phase_small), null, textStyle, textStyle2, composer, ConfigPackage.FRAME_SIZE_4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ja(PeriodDescActivity periodDescActivity, TextStyle textStyle, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-663519822, i, -1, "com.heytap.health.menstrual_period.ui.PeriodDescActivity.ContentView.<anonymous>.<anonymous>.<anonymous> (PeriodDescActivity.kt:197)");
            }
            periodDescActivity.La(StringResources_androidKt.stringResource(R$string.health_menstrual_period_cautions, composer, 0), composer, 0);
            String strStringResource = StringResources_androidKt.stringResource(R$string.health_menstrual_period_cautions_desc, composer, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer, 48, 0, 65532);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(50)), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ka(PeriodDescActivity periodDescActivity, int i, Composer composer, int i2) {
        periodDescActivity.Ea(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Ma(PeriodDescActivity periodDescActivity, String str, int i, Composer composer, int i2) {
        periodDescActivity.La(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Na(final PeriodDescActivity periodDescActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1879037111, i, -1, "com.heytap.health.menstrual_period.ui.PeriodDescActivity.onCreate.<anonymous> (PeriodDescActivity.kt:73)");
            }
            k9n.b(false, ComposableLambdaKt.rememberComposableLambda(-505939114, true, new Function2() { // from class: com.oplus.aiunit.vision.vbe
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PeriodDescActivity.Oa(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Oa(PeriodDescActivity periodDescActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-505939114, i, -1, "com.heytap.health.menstrual_period.ui.PeriodDescActivity.onCreate.<anonymous>.<anonymous> (PeriodDescActivity.kt:74)");
            }
            composer.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String string = periodDescActivity.getString(R$string.health_menstrual_period_menu_desc);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            mqc.d(periodDescActivity, string, composer, 0);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            Modifier modifierC = dv0.c(companion);
            composer.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierC);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            periodDescActivity.Ea(composer, 0);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private final void Pa() {
        this.needJumpToIcon = getIntent().getBooleanExtra("intent_need_jump", false);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Aa(@NotNull final String title, @NotNull final String desc, @Nullable final Integer num, @Nullable final Integer num2, @NotNull final TextStyle secondLevelTitle, @NotNull final TextStyle contentStyle, @Nullable Composer composer, final int i) {
        int i2;
        int i3;
        Modifier.Companion companion;
        Composer composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(secondLevelTitle, "secondLevelTitle");
        Intrinsics.checkNotNullParameter(contentStyle, "contentStyle");
        Composer composerStartRestartGroup = composer.startRestartGroup(617445401);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(desc) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(num) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changed(num2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(secondLevelTitle) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(contentStyle) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(617445401, i2, -1, "com.heytap.health.menstrual_period.ui.PeriodDescActivity.CommonDesc (PeriodDescActivity.kt:215)");
            }
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion3.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion2);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null);
            Alignment.Vertical centerVertically = companion3.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (num2 != null) {
                composerStartRestartGroup.startReplaceGroup(-1825738775);
                ImageVector imageVectorVectorResource = VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, num2.intValue(), composerStartRestartGroup, ((i2 >> 6) & 112) | 6);
                float f = 16;
                Modifier modifierAlign = rowScopeInstance.align(SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(companion2, Dp.m4370constructorimpl(f)), Dp.m4370constructorimpl(f)), companion3.getCenterVertically());
                i3 = i2;
                companion = companion2;
                ImageKt.Image(imageVectorVectorResource, "", modifierAlign, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                i3 = i2;
                companion = companion2;
                composerStartRestartGroup.startReplaceGroup(-1825340301);
                float f2 = 4;
                SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, 6);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                Composer.Companion companion5 = Composer.INSTANCE;
                if (objRememberedValue == companion5.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.dce
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PeriodDescActivity.Ba((Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Function1 function1 = (Function1) objRememberedValue;
                boolean z = (i3 & 896) == 256;
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z || objRememberedValue2 == companion5.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.tbe
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PeriodDescActivity.Ca(num, (ImageView) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                AndroidView_androidKt.AndroidView(function1, null, (Function1) objRememberedValue2, composerStartRestartGroup, 6, 2);
                SpacerKt.Spacer(SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
            }
            int i4 = 16777212;
            DefaultConstructorMarker defaultConstructorMarker = null;
            FontWeight fontWeight = null;
            FontStyle fontStyle = null;
            FontSynthesis fontSynthesis = null;
            FontFamily fontFamily = null;
            String str = null;
            long j = 0;
            BaselineShift baselineShift = null;
            TextGeometricTransform textGeometricTransform = null;
            LocaleList localeList = null;
            long j2 = 0;
            TextDecoration textDecoration = null;
            Shadow shadow = null;
            DrawStyle drawStyle = null;
            int i5 = 0;
            int i6 = 0;
            long j3 = 0;
            TextIndent textIndent = null;
            PlatformTextStyle platformTextStyle = null;
            LineHeightStyle lineHeightStyle = null;
            int i7 = 0;
            int i8 = 0;
            TextMotion textMotion = null;
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(secondLevelTitle.m3901getColor0d7_KjU(), secondLevelTitle.m3902getFontSizeXSAIIZE(), fontWeight, fontStyle, fontSynthesis, fontFamily, str, j, baselineShift, textGeometricTransform, localeList, j2, textDecoration, shadow, drawStyle, i5, i6, j3, textIndent, platformTextStyle, lineHeightStyle, i7, i8, textMotion, i4, defaultConstructorMarker), composer2, i3 & 14, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            TextKt.m1514Text4IGK_g(desc, PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(contentStyle.m3901getColor0d7_KjU(), contentStyle.m3902getFontSizeXSAIIZE(), fontWeight, fontStyle, fontSynthesis, fontFamily, str, j, baselineShift, textGeometricTransform, localeList, j2, textDecoration, shadow, drawStyle, i5, i6, j3, textIndent, platformTextStyle, lineHeightStyle, i7, i8, textMotion, i4, defaultConstructorMarker), composer2, ((i3 >> 3) & 14) | 48, 0, 65532);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ube
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PeriodDescActivity.Da(this.i, title, desc, num, num2, secondLevelTitle, contentStyle, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00df  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Ea(@Nullable Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1950157147);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1950157147, i2, -1, "com.heytap.health.menstrual_period.ui.PeriodDescActivity.ContentView (PeriodDescActivity.kt:92)");
            }
            int i3 = 0;
            int i4 = 0;
            final TextStyle textStyle = new TextStyle(ColorResources_androidKt.colorResource(R$color.menstrual_90_E6000000, composerStartRestartGroup, 0), TextUnitKt.getSp(14), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, i3, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, i4, (TextMotion) null, 16777208, (DefaultConstructorMarker) null);
            final TextStyle textStyle2 = new TextStyle(ColorResources_androidKt.colorResource(R$color.menstrual_55_8C000000, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontWeight) (false ? 1 : 0), (FontStyle) (false ? 1 : 0), (FontSynthesis) (false ? 1 : 0), (FontFamily) (false ? 1 : 0), (String) null, 0L, (BaselineShift) (false ? 1 : 0), (TextGeometricTransform) (false ? 1 : 0), (LocaleList) null, 0L, (TextDecoration) (false ? 1 : 0), (Shadow) (false ? 1 : 0), (DrawStyle) null, i3, 0, 0L, (TextIndent) (false ? 1 : 0), (PlatformTextStyle) (false ? 1 : 0), (LineHeightStyle) null, i4, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
            LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(this.needJumpToIcon ? 2 : 0, 0, composerStartRestartGroup, 0, 2);
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m4370constructorimpl(24), 0.0f, 2, null);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changed(textStyle) | composerStartRestartGroup.changed(textStyle2);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                Object obj = objRememberedValue;
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.wbe
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return PeriodDescActivity.Fa(this.i, textStyle, textStyle2, (LazyListScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function1);
                    obj = function1;
                }
                LazyDslKt.LazyColumn(modifierM556paddingVpY3zN4$default, lazyListStateRememberLazyListState, null, false, null, null, null, false, (Function1) obj, composerStartRestartGroup, 6, 252);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xbe
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return PeriodDescActivity.Ka(this.i, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void La(@NotNull final String title, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Composer composerStartRestartGroup = composer.startRestartGroup(1503165338);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(title) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1503165338, i2, -1, "com.heytap.health.menstrual_period.ui.PeriodDescActivity.FirstLevelTitle (PeriodDescActivity.kt:262)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(title, PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(24), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(R$color.menstrual_90_E6000000, composerStartRestartGroup, 0), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i2 & 14) | 199728, 0, 131024);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cce
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PeriodDescActivity.Ma(this.i, title, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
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
        Pa();
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1879037111, true, new Function2() { // from class: com.oplus.aiunit.vision.sbe
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PeriodDescActivity.Na(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }
}
