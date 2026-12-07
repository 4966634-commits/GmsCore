package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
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
import androidx.media3.exoplayer.RendererCapabilities;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.health.base.R$font;
import com.heytap.health.ui.R$color;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.RecordDetailsInstructionActivity;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.k01;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\n*\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/heytap/sports/record/details/cards/e;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "Landroidx/compose/foundation/layout/ColumnScope;", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "M", "(Landroidx/compose/foundation/layout/ColumnScope;Lcom/heytap/databaseengine/model/RunExtra;Landroid/content/Context;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/Color;", "color", "", "titleRes", "value", "", "percent", "S", "(JIIFLandroidx/compose/runtime/Composer;I)V", "", "U", "(Lcom/heytap/databaseengine/model/RunExtra;)Z", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "getOneTimeSport", "()Lcom/heytap/databaseengine/model/OneTimeSport;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBadmintonHittingDistributionCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadmintonHittingDistributionCard.kt\ncom/heytap/sports/record/details/cards/BadmintonHittingDistributionCard\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,239:1\n1225#2,6:240\n1225#2,6:376\n1225#2,6:386\n86#3,7:246\n93#3:281\n97#3:286\n86#3,7:328\n93#3:363\n97#3:372\n78#4,11:253\n91#4:285\n78#4,11:294\n91#4:326\n78#4,11:335\n91#4:371\n456#5,8:264\n464#5,3:278\n467#5,3:282\n456#5,8:305\n464#5,3:319\n467#5,3:323\n456#5,8:346\n464#5,3:360\n467#5,3:368\n3737#6,6:272\n3737#6,6:313\n3737#6,6:354\n154#7:287\n154#7:364\n154#7:365\n154#7:366\n154#7:367\n154#7:373\n154#7:374\n154#7:375\n154#7:382\n154#7:383\n154#7:384\n154#7:385\n154#7:392\n154#7:393\n154#7:394\n74#8,6:288\n80#8:322\n84#8:327\n*S KotlinDebug\n*F\n+ 1 BadmintonHittingDistributionCard.kt\ncom/heytap/sports/record/details/cards/BadmintonHittingDistributionCard\n*L\n80#1:240,6\n110#1:376,6\n158#1:386,6\n93#1:246,7\n93#1:281\n93#1:286\n211#1:328,7\n211#1:363\n211#1:372\n93#1:253,11\n93#1:285\n101#1:294,11\n101#1:326\n211#1:335,11\n211#1:371\n93#1:264,8\n93#1:278,3\n93#1:282,3\n101#1:305,8\n101#1:319,3\n101#1:323,3\n211#1:346,8\n211#1:360,3\n211#1:368,3\n93#1:272,6\n101#1:313,6\n211#1:354,6\n101#1:287\n214#1:364\n215#1:365\n219#1:366\n234#1:367\n117#1:373\n167#1:374\n108#1:375\n119#1:382\n130#1:383\n143#1:384\n156#1:385\n169#1:392\n180#1:393\n192#1:394\n101#1:288,6\n101#1:322\n101#1:327\n*E\n"})
/* loaded from: classes7.dex */
public final class e extends e0 {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport oneTimeSport;

    public e(@NotNull OneTimeSport oneTimeSport) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.oneTimeSport = oneTimeSport;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit N(RunExtra runExtra, e eVar, int i, Composer composer, int i2) {
        float f;
        float f2;
        int i3;
        float f3;
        Composer composer2 = composer;
        if ((i2 & 3) == 2 && composer2.getSkipping()) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1503075855, i2, -1, "com.heytap.sports.record.details.cards.BadmintonHittingDistributionCard.DistributionDetail.<anonymous>.<anonymous> (BadmintonHittingDistributionCard.kt:104)");
            }
            final float foreHandPrecent = runExtra.getForeHandPrecent() / 100.0f;
            Modifier.Companion companion = Modifier.INSTANCE;
            float f4 = 12;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f4)), 0.0f, 1, null);
            boolean zChanged = composer2.changed(foreHandPrecent);
            Object objRememberedValue = composer2.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.h01
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return com.heytap.sports.record.details.cards.e.P(foreHandPrecent, (DrawScope) obj);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            CanvasKt.Canvas(modifierFillMaxWidth$default, (Function1) objRememberedValue, composer2, 6);
            float f5 = 16;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f5)), composer2, 6);
            if (foreHandPrecent > 0.0f) {
                composer2.startReplaceGroup(1197048829);
                f = f5;
                f2 = 0.0f;
                i3 = 1192220145;
                eVar.S(k01.a, R$string.sports_badminton_zs, runExtra.getForeHandNum(), foreHandPrecent, composer2, 6);
                foreHandPrecent = foreHandPrecent;
                composer2 = composer2;
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f4)), composer2, 6);
            } else {
                f = f5;
                f2 = 0.0f;
                i3 = 1192220145;
                composer2.startReplaceGroup(1192220145);
            }
            composer2.endReplaceGroup();
            float f6 = 1;
            float f7 = f6 - foreHandPrecent;
            if (f7 > f2) {
                composer2.startReplaceGroup(1197454743);
                f3 = f6;
                Composer composer3 = composer2;
                eVar.S(k01.b, R$string.sports_badminton_fs, runExtra.getBackHandNum(), f7, composer3, 6);
                composer2 = composer3;
            } else {
                f3 = f6;
                composer2.startReplaceGroup(i3);
            }
            composer2.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), composer2, 6);
            int overHandNum = (i - runExtra.getOverHandNum()) - runExtra.getUnderHandNum();
            double d = i;
            BigDecimal bigDecimal = new BigDecimal(runExtra.getOverHandNum() / d);
            RoundingMode roundingMode = RoundingMode.HALF_UP;
            final float fFloatValue = bigDecimal.setScale(2, roundingMode).floatValue();
            final float fFloatValue2 = new BigDecimal(runExtra.getUnderHandNum() / d).setScale(2, roundingMode).floatValue();
            float f8 = f3 - (fFloatValue + fFloatValue2);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f4)), f2, 1, null);
            boolean zChanged2 = composer2.changed(fFloatValue) | composer2.changed(fFloatValue2);
            Object objRememberedValue2 = composer2.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.i01
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return com.heytap.sports.record.details.cards.e.O(fFloatValue, fFloatValue2, (DrawScope) obj);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
            }
            CanvasKt.Canvas(modifierFillMaxWidth$default2, (Function1) objRememberedValue2, composer2, 6);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), composer2, 6);
            if (fFloatValue > 0.0f) {
                composer2.startReplaceGroup(1199229152);
                eVar.S(k01.a, R$string.sports_badminton_ssq, runExtra.getOverHandNum(), fFloatValue, composer2, 6);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f4)), composer2, 6);
            } else {
                composer2.startReplaceGroup(1192220145);
            }
            composer2.endReplaceGroup();
            if (fFloatValue2 > 0.0f) {
                composer2.startReplaceGroup(1199626045);
                eVar.S(k01.b, R$string.sports_badminton_xsq, runExtra.getUnderHandNum(), fFloatValue2, composer2, 6);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f4)), composer2, 6);
            } else {
                composer2.startReplaceGroup(1192220145);
            }
            composer2.endReplaceGroup();
            if (f8 > 0.0f) {
                composer2.startReplaceGroup(1200022597);
                eVar.S(Color.INSTANCE.m2089getGray0d7_KjU(), R$string.sports_record_swim_stroke_others, overHandNum, f8, composer2, 6);
            } else {
                composer2.startReplaceGroup(1192220145);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit O(float f, float f2, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        Brush.Companion companion = Brush.INSTANCE;
        Pair pair = TuplesKt.to(Float.valueOf(f), Color.m2049boximpl(k01.a));
        Pair pair2 = TuplesKt.to(Float.valueOf(f + 1.0E-4f), Color.m2049boximpl(k01.b));
        float f3 = f + f2;
        DrawScope.m2598drawRoundRectZuiqVtQ$default(Canvas, Brush.Companion.m2009horizontalGradient8A3gB4$default(companion, new Pair[]{pair, pair2, TuplesKt.to(Float.valueOf(f3), Color.m2049boximpl(k01.b)), TuplesKt.to(Float.valueOf(f3 + 1.0E-4f), Color.m2049boximpl(Color.INSTANCE.m2089getGray0d7_KjU()))}, 0.0f, 0.0f, 0, 14, (Object) null), 0L, 0L, CornerRadiusKt.CornerRadius$default(Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(2)), 0.0f, 2, null), 0.0f, null, null, 0, 246, null);
        return Unit.INSTANCE;
    }

    public static final Unit P(float f, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fM1887getWidthimpl = Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()) * f;
        DrawScope.m2598drawRoundRectZuiqVtQ$default(Canvas, Brush.Companion.m2008horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(k01.a), Color.m2049boximpl(k01.b)}), fM1887getWidthimpl, fM1887getWidthimpl + 0.01f, 0, 8, (Object) null), 0L, 0L, CornerRadiusKt.CornerRadius$default(Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(2)), 0.0f, 2, null), 0.0f, null, null, 0, 246, null);
        return Unit.INSTANCE;
    }

    public static final Unit Q(e eVar, ColumnScope columnScope, RunExtra runExtra, Context context, int i, int i2, Composer composer, int i3) {
        eVar.M(columnScope, runExtra, context, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Unit R(Context context) {
        if (context != null) {
            Intent intent = new Intent(context, (Class<?>) RecordDetailsInstructionActivity.class);
            intent.putExtra("type", "badminton_batting_distribution");
            context.startActivity(intent);
        }
        return Unit.INSTANCE;
    }

    public static final Unit T(e eVar, long j, int i, int i2, float f, int i3, Composer composer, int i4) {
        eVar.S(j, i, i2, f, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit V(final e eVar, final RunExtra runExtra, final Context context, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1937023646, i, -1, "com.heytap.sports.record.details.cards.BadmintonHittingDistributionCard.renderView.<anonymous>.<anonymous> (BadmintonHittingDistributionCard.kt:63)");
            }
            SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(-109817015, true, new Function3() { // from class: com.oplus.aiunit.vision.d01
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return com.heytap.sports.record.details.cards.e.W(this.i, runExtra, context, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit W(e eVar, RunExtra runExtra, Context context, ColumnScope LayoutCardRoot, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
        if ((i & 6) == 0) {
            i |= composer.changed(LayoutCardRoot) ? 4 : 2;
        }
        if ((i & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-109817015, i, -1, "com.heytap.sports.record.details.cards.BadmintonHittingDistributionCard.renderView.<anonymous>.<anonymous>.<anonymous> (BadmintonHittingDistributionCard.kt:64)");
            }
            eVar.M(LayoutCardRoot, runExtra, context, composer, i & 14, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void M(@NotNull final ColumnScope columnScope, @Nullable RunExtra runExtra, @Nullable final Context context, @Nullable Composer composer, final int i, final int i2) {
        RunExtra runExtra2;
        int i3;
        final RunExtra runExtra3;
        Intrinsics.checkNotNullParameter(columnScope, "<this>");
        Composer composerStartRestartGroup = composer.startRestartGroup(-742956726);
        if ((i & 48) == 0) {
            if ((i2 & 1) == 0) {
                runExtra2 = runExtra;
                int i4 = composerStartRestartGroup.changedInstance(runExtra2) ? 32 : 16;
                i3 = i4 | i;
            } else {
                runExtra2 = runExtra;
            }
            i3 = i4 | i;
        } else {
            runExtra2 = runExtra;
            i3 = i;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(context) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(this) ? 2048 : 1024;
        }
        if ((i3 & 1169) == 1168 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            runExtra3 = runExtra2;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i3 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                }
            } else if ((i2 & 1) != 0) {
                RunExtra runExtra4 = new RunExtra(0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, null, 0, 0, 0, 0, 0, 0, null, null, null, null, 0, 0, 0.0f, 0, 0, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, 0.0f, 0.0f, null, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0L, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0L, 0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, -1, -1, -1, -1, -1, 8388607, null);
                i3 &= ErrorInfo.OC_OPTION_ERROR_DIR;
                runExtra2 = runExtra4;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-742956726, i3, -1, "com.heytap.sports.record.details.cards.BadmintonHittingDistributionCard.DistributionDetail (BadmintonHittingDistributionCard.kt:76)");
            }
            int i5 = R$string.sports_record_tennis_detail_card_title;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.e01
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return com.heytap.sports.record.details.cards.e.R(context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            SportCardComposeKt.h0(i5, (Function0) objRememberedValue, composerStartRestartGroup, 0, 0);
            final int foreHandNum = runExtra2.getForeHandNum() + runExtra2.getBackHandNum();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            final RunExtra runExtra5 = runExtra2;
            SportCardComposeKt.O(RowScopeInstance.INSTANCE, StringResources_androidKt.stringResource(R$string.sports_badminton_card_swing_num_title, composerStartRestartGroup, 0), String.valueOf(foreHandNum), "", null, composerStartRestartGroup, 3078, 8);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            float f = 16;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(12), Dp.m4370constructorimpl(f), 0.0f, 8, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            TextKt.ProvideTextStyle(new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.opposans_en_os_medium, null, 0, 0, 14, null)), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777183, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1503075855, true, new Function2() { // from class: com.oplus.aiunit.vision.f01
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.e.N(runExtra5, this, foreHandNum, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            runExtra3 = runExtra5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.g01
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.e.Q(this.i, columnScope, runExtra3, context, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void S(final long j, final int i, final int i2, final float f, @Nullable Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(619155875);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 256 : 128;
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i4 |= composerStartRestartGroup.changed(f) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(619155875, i4, -1, "com.heytap.sports.record.details.cards.BadmintonHittingDistributionCard.DistributionItem (BadmintonHittingDistributionCard.kt:209)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            float f2 = 8;
            BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(f2)), j, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(4))), composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composerStartRestartGroup, (i4 >> 3) & 14), RowScope.weight$default(rowScopeInstance, PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null), 1.0f, false, 2, null), ColorResources_androidKt.colorResource(R$color.black_85alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131056);
            String strValueOf = String.valueOf(i2);
            long sp = TextUnitKt.getSp(14);
            int i5 = R$color.black_55alpha;
            TextKt.m1514Text4IGK_g(strValueOf, (Modifier) null, ColorResources_androidKt.colorResource(i5, composerStartRestartGroup, 0), sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            String str = NumberFormat.getPercentInstance().format(Float.valueOf(f));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            TextKt.m1514Text4IGK_g(str, SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(72)), ColorResources_androidKt.colorResource(i5, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4263getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3120, 0, 130544);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.j01
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.e.T(this.i, j, i, i2, f, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final boolean U(RunExtra runExtra) {
        return runExtra.getOverHandNum() > 0 || runExtra.getUnderHandNum() > 0 || runExtra.getForeHandNum() > 0 || runExtra.getBackHandNum() > 0;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable final Context context, @Nullable View cardView) {
        super.k(context, cardView);
        ComposeView composeView = (ComposeView) cardView;
        if (composeView != null) {
            SportChartDataViewModel viewModel = getViewModel();
            final RunExtra runExtraX = viewModel != null ? viewModel.X(this.oneTimeSport) : null;
            if (runExtraX != null && U(runExtraX)) {
                composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1937023646, true, new Function2() { // from class: com.oplus.aiunit.vision.c01
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.sports.record.details.cards.e.V(this.i, runExtraX, context, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }));
            } else {
                composeView.setVisibility(8);
                f2b.g("BadmintonHittingDistributionCard", "no data ");
            }
        }
    }
}
