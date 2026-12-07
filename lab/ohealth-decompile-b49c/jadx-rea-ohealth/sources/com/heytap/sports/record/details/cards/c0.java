package com.heytap.sports.record.details.cards;

import android.content.res.Resources;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.DividerKt;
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
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$plurals;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.RecordDetailsInstructionActivity;
import com.heytap.sports.record.details.running.PAGER;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.adh;
import com.oplus.aiunit.vision.eq3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hw0;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.v1;
import com.oplus.aiunit.vision.v56;
import com.oplus.aiunit.vision.wyk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\b\b\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\b*\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00150\u0014*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ?\u0010\"\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0 H\u0003¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u00160.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00103\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010\"¨\u00066"}, d2 = {"Lcom/heytap/sports/record/details/cards/c0;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "", "reportLabel", "", "f0", "(Ljava/lang/String;)V", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "", "showInvalidTips", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "R", "(ZLcom/heytap/databaseengine/model/RunExtra;Landroidx/compose/runtime/Composer;I)V", "", "", "", "value", "c0", "(Ljava/util/Map;I)Ljava/util/Map;", "P", "(Landroidx/compose/runtime/Composer;I)V", "label", DBPhysicalMentalAchievement.LEVEL, "Landroidx/compose/ui/graphics/Color;", "levelColor", "Lkotlin/Function0;", "onClick", "Z", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "page", "e0", "(ILjava/lang/String;)V", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "getOneTimeSport", "()Lcom/heytap/databaseengine/model/OneTimeSport;", "u", "Ljava/util/Map;", "detailPageParams", "", "v", "Ljava/util/List;", "pages", "w", "isInDoorRun", "x", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunningPostureCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunningPostureCard.kt\ncom/heytap/sports/record/details/cards/RunningPostureCard\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,334:1\n164#2:335\n154#2:336\n154#2:419\n154#2:420\n154#2:501\n154#2:519\n154#2:520\n1225#3,6:337\n1225#3,6:343\n1225#3,6:513\n1225#3,6:521\n1225#3,6:527\n1225#3,6:533\n1225#3,6:539\n87#4,6:349\n93#4:383\n87#4,6:426\n93#4:460\n97#4:506\n97#4:511\n78#5,11:355\n78#5,11:390\n91#5:424\n78#5,11:432\n78#5,11:467\n91#5:499\n91#5:505\n91#5:510\n456#6,8:366\n464#6,3:380\n456#6,8:401\n464#6,3:415\n467#6,3:421\n456#6,8:443\n464#6,3:457\n456#6,8:478\n464#6,3:492\n467#6,3:496\n467#6,3:502\n467#6,3:507\n3737#7,6:374\n3737#7,6:409\n3737#7,6:451\n3737#7,6:486\n74#8,6:384\n80#8:418\n84#8:425\n68#9,6:461\n74#9:495\n78#9:500\n1#10:512\n*S KotlinDebug\n*F\n+ 1 RunningPostureCard.kt\ncom/heytap/sports/record/details/cards/RunningPostureCard\n*L\n108#1:335\n114#1:336\n249#1:419\n261#1:420\n281#1:501\n139#1:519\n144#1:520\n226#1:337,6\n234#1:343,6\n121#1:513,6\n160#1:521,6\n176#1:527,6\n197#1:533,6\n214#1:539,6\n228#1:349,6\n228#1:383\n264#1:426,6\n264#1:460\n264#1:506\n228#1:511\n228#1:355,11\n237#1:390,11\n237#1:424\n264#1:432,11\n268#1:467,11\n268#1:499\n264#1:505\n228#1:510\n228#1:366,8\n228#1:380,3\n237#1:401,8\n237#1:415,3\n237#1:421,3\n264#1:443,8\n264#1:457,3\n268#1:478,8\n268#1:492,3\n268#1:496,3\n264#1:502,3\n228#1:507,3\n228#1:374,6\n237#1:409,6\n264#1:451,6\n268#1:486,6\n237#1:384,6\n237#1:418\n237#1:425\n268#1:461,6\n268#1:495\n268#1:500\n*E\n"})
/* loaded from: classes7.dex */
public final class c0 extends e0 {
    public static final int y = 8;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport oneTimeSport;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> detailPageParams;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> pages;

    /* renamed from: w, reason: from kotlin metadata */
    public final boolean isInDoorRun;

    public c0(@NotNull OneTimeSport oneTimeSport) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.oneTimeSport = oneTimeSport;
        this.detailPageParams = MapsKt.mutableMapOf(TuplesKt.to("EXTRA_KEY_RECORD_SPORT", oneTimeSport.getClientDataId()));
        this.pages = new ArrayList();
        this.isInDoorRun = ArraysKt.contains(new Integer[]{10, 14, 43, 16, 18}, Integer.valueOf(oneTimeSport.getSportMode()));
    }

    public static final Unit Q(c0 c0Var, int i, Composer composer, int i2) {
        c0Var.P(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit S(final c0 c0Var, boolean z, RunExtra runExtra, ColumnScope LayoutCardRoot, Composer composer, int i) throws Resources.NotFoundException {
        String strStringResource;
        String strStringResource2;
        String strStringResource3;
        Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1598981393, i, -1, "com.heytap.sports.record.details.cards.RunningPostureCard.LayoutCard.<anonymous> (RunningPostureCard.kt:120)");
            }
            int i2 = R$string.sports_running_posture_card_title;
            boolean zChangedInstance = composer.changedInstance(c0Var);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.och
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return com.heytap.sports.record.details.cards.c0.X(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            SportCardComposeKt.h0(i2, (Function0) objRememberedValue, composer, 0, 0);
            if (z) {
                composer.startReplaceGroup(228060154);
                float f = 16;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_record_running_posture_total_time_lt_50000ms, composer, 0), PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), 0.0f, 8, null), DarkThemeKt.isSystemInDarkTheme(composer, 0) ? ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.55f, null, 16, null) : ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.55f, null, 16, null), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, ConfigPackage.FRAME_SIZE_4, 0, 131056);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                return Unit.INSTANCE;
            }
            composer.startReplaceGroup(221847475);
            composer.endReplaceGroup();
            c0Var.pages.clear();
            BoxKt.Box(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(16)), composer, 6);
            composer.startReplaceGroup(977210253);
            adh adhVar = adh.a;
            float fR = adhVar.r(runExtra.getAvgBalance()) / 10.0f;
            c0Var.pages.add(Integer.valueOf(PAGER.TOUCHDOWN_BALANCE.getIndex()));
            final String strStringResource4 = StringResources_androidKt.stringResource(R$string.sports_running_posture_leftright_touchdown_balance, composer, 0);
            String strStringResource5 = StringResources_androidKt.stringResource(R$string.sports_running_posture_leftright_touchdown_balance_percent_format, new Object[]{Float.valueOf(fR), Float.valueOf(adhVar.o(fR))}, composer, 0);
            composer.startReplaceGroup(977229071);
            int stanceBalanceEvaluate = runExtra.getStanceBalanceEvaluate();
            String strStringResource6 = "";
            if (stanceBalanceEvaluate == 0) {
                composer.startReplaceGroup(556499572);
                composer.endReplaceGroup();
                strStringResource = "";
            } else {
                composer.startReplaceGroup(987783233);
                strStringResource = StringResources_androidKt.stringResource(adhVar.b(stanceBalanceEvaluate), composer, 0);
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
            long jC = adhVar.c(runExtra.getStanceBalanceEvaluate());
            boolean zChangedInstance2 = composer.changedInstance(c0Var) | composer.changed(strStringResource4);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.pch
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return com.heytap.sports.record.details.cards.c0.T(this.i, strStringResource4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            c0Var.Z(strStringResource4, strStringResource5, strStringResource, jC, (Function0) objRememberedValue2, composer, 0, 0);
            composer.endReplaceGroup();
            composer.startReplaceGroup(977242377);
            int iP = adhVar.p(runExtra.getAvgStance());
            c0Var.pages.add(Integer.valueOf(PAGER.TOUCHDOWN_TIME.getIndex()));
            c0Var.P(composer, 0);
            final String strStringResource7 = StringResources_androidKt.stringResource(R$string.sports_running_posture_card_touchdown_time_label, composer, 0);
            String strC = eq3.c(R$plurals.sports_unit_ms, iP, new Object[]{Integer.valueOf(iP)}, composer, 0);
            composer.startReplaceGroup(977256492);
            int stanceTimeEvaluate = runExtra.getStanceTimeEvaluate();
            if (stanceTimeEvaluate == 0) {
                composer.startReplaceGroup(720767402);
                composer.endReplaceGroup();
                strStringResource2 = "";
            } else {
                composer.startReplaceGroup(715987528);
                strStringResource2 = StringResources_androidKt.stringResource(adhVar.d(stanceTimeEvaluate), composer, 0);
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
            long jE = adhVar.e(runExtra.getStanceTimeEvaluate());
            boolean zChangedInstance3 = composer.changedInstance(c0Var) | composer.changed(strStringResource7);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.qch
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return com.heytap.sports.record.details.cards.c0.U(this.i, strStringResource7);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            c0Var.Z(strStringResource7, strC, strStringResource2, jE, (Function0) objRememberedValue3, composer, 0, 0);
            composer.endReplaceGroup();
            composer.startReplaceGroup(977270870);
            double dQ = adhVar.q(runExtra.getAvgVertical()) / 10.0d;
            c0Var.pages.add(Integer.valueOf(PAGER.VERTICAL_AMPLITUDE.getIndex()));
            c0Var.P(composer, 0);
            final String strStringResource8 = StringResources_androidKt.stringResource(R$string.sports_running_posture_card_vertical_amplitude_label, composer, 0);
            int i3 = R$plurals.sports_unit_cm;
            int i4 = (int) dQ;
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dQ)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String strC2 = eq3.c(i3, i4, new Object[]{str}, composer, 0);
            composer.startReplaceGroup(977289040);
            int verticalEvaluate = runExtra.getVerticalEvaluate();
            if (verticalEvaluate == 0) {
                composer.startReplaceGroup(-1793396741);
                composer.endReplaceGroup();
                strStringResource3 = "";
            } else {
                composer.startReplaceGroup(773432795);
                strStringResource3 = StringResources_androidKt.stringResource(adhVar.f(verticalEvaluate), composer, 0);
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
            long jG = adhVar.g(runExtra.getVerticalEvaluate());
            boolean zChangedInstance4 = composer.changedInstance(c0Var) | composer.changed(strStringResource8);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.rch
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return com.heytap.sports.record.details.cards.c0.V(this.i, strStringResource8);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            c0Var.Z(strStringResource8, strC2, strStringResource3, jG, (Function0) objRememberedValue4, composer, 0, 0);
            composer.endReplaceGroup();
            if (c0Var.isInDoorRun) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                return Unit.INSTANCE;
            }
            c0Var.pages.add(Integer.valueOf(PAGER.VERTICAL_STRIDE_RATIO.getIndex()));
            c0Var.P(composer, 0);
            final String strStringResource9 = StringResources_androidKt.stringResource(R$string.sports_running_posture_card_vertical_stride_ratio_label, composer, 0);
            String str2 = String.format("%.1f%%", Arrays.copyOf(new Object[]{Float.valueOf(runExtra.getAvgVerticalRatio() / 10.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            composer.startReplaceGroup(977317650);
            int verticalRatioEvaluate = runExtra.getVerticalRatioEvaluate();
            if (verticalRatioEvaluate == 0) {
                composer.startReplaceGroup(-1722304741);
            } else {
                composer.startReplaceGroup(-1718125891);
                strStringResource6 = StringResources_androidKt.stringResource(adhVar.h(verticalRatioEvaluate), composer, 0);
            }
            composer.endReplaceGroup();
            String str3 = strStringResource6;
            composer.endReplaceGroup();
            long jI = adhVar.i(runExtra.getVerticalRatioEvaluate());
            boolean zChangedInstance5 = composer.changedInstance(c0Var) | composer.changed(strStringResource9);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.sch
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return com.heytap.sports.record.details.cards.c0.W(this.i, strStringResource9);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            c0Var.Z(strStringResource9, str2, str3, jI, (Function0) objRememberedValue5, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit T(c0 c0Var, String str) {
        c0Var.e0(PAGER.TOUCHDOWN_BALANCE.getIndex(), str);
        return Unit.INSTANCE;
    }

    public static final Unit U(c0 c0Var, String str) {
        c0Var.e0(PAGER.TOUCHDOWN_TIME.getIndex(), str);
        return Unit.INSTANCE;
    }

    public static final Unit V(c0 c0Var, String str) {
        c0Var.e0(PAGER.VERTICAL_AMPLITUDE.getIndex(), str);
        return Unit.INSTANCE;
    }

    public static final Unit W(c0 c0Var, String str) {
        c0Var.e0(PAGER.VERTICAL_STRIDE_RATIO.getIndex(), str);
        return Unit.INSTANCE;
    }

    public static final Unit X(c0 c0Var) {
        g0(c0Var, null, 1, null);
        v1 v1Var = v1.a;
        RecordDetailsInstructionActivity.Companion companion = RecordDetailsInstructionActivity.INSTANCE;
        v1Var.a("/sports/RecordDetailInstructionActivity", MapsKt.mutableMapOf(TuplesKt.to("type", "running_posture")));
        return Unit.INSTANCE;
    }

    public static final Unit Y(c0 c0Var, boolean z, RunExtra runExtra, int i, Composer composer, int i2) {
        c0Var.R(z, runExtra, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit a0() {
        return Unit.INSTANCE;
    }

    public static final Unit b0(c0 c0Var, String str, String str2, String str3, long j, Function0 function0, int i, int i2, Composer composer, int i3) {
        c0Var.Z(str, str2, str3, j, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit d0(boolean z, boolean z2, c0 c0Var, Ref.ObjectRef objectRef, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1263078676, i, -1, "com.heytap.sports.record.details.cards.RunningPostureCard.initCompose.<anonymous> (RunningPostureCard.kt:99)");
            }
            if (!z || z2) {
                composer.startReplaceGroup(168409193);
                c0Var.R(z2, (RunExtra) objectRef.element, composer, 0);
            } else {
                composer.startReplaceGroup(163175246);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private final void f0(String reportLabel) {
        if (reportLabel == null) {
            pqc.a().a("moduleid", 8).a("position1", 1).b();
        } else {
            pqc.a().a("moduleid", 8).a("position1", 2).a("element", reportLabel).b();
        }
    }

    public static /* synthetic */ void g0(c0 c0Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        c0Var.f0(str);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void P(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(358567062);
        if ((i & 1) == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(358567062, i, -1, "com.heytap.sports.record.details.cards.RunningPostureCard.DividerLine (RunningPostureCard.kt:106)");
            }
            float f = 12;
            float f2 = 16;
            DividerKt.m1316DivideroMI9zvI(PaddingKt.m557paddingqDBjuR0(Modifier.INSTANCE, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f)), DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.08f, null, 16, null) : ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.08f, null, 16, null), Dp.m4370constructorimpl((float) 0.66d), 0.0f, composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lch
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.c0.Q(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void R(final boolean z, @NotNull final RunExtra runExtra, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(runExtra, "runExtra");
        Composer composerStartRestartGroup = composer.startRestartGroup(970138614);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(runExtra) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(970138614, i2, -1, "com.heytap.sports.record.details.cards.RunningPostureCard.LayoutCard (RunningPostureCard.kt:117)");
            }
            SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(-1598981393, true, new Function3() { // from class: com.oplus.aiunit.vision.mch
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return com.heytap.sports.record.details.cards.c0.S(this.i, z, runExtra, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.nch
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.c0.Y(this.i, z, runExtra, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0384  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(final String str, final String str2, final String str3, final long j, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        String str4;
        Function0<Unit> function02;
        Function0<Unit> function03;
        Object objRememberedValue;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        int currentCompositeKeyHash3;
        Composer composerM1583constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        int currentCompositeKeyHash4;
        Composer composerM1583constructorimpl4;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4;
        Composer composer2;
        final Function0<Unit> function04;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1400303490);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            str4 = str2;
            i3 |= composerStartRestartGroup.changed(str4) ? 32 : 16;
        } else {
            str4 = str2;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(str3) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 == 0) {
            if ((i & 24576) == 0) {
                function02 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function02) ? 16384 : 8192;
            }
            if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                if (i4 == 0) {
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.tch
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return com.heytap.sports.record.details.cards.c0.a0();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    function03 = (Function0) objRememberedValue2;
                } else {
                    function03 = function02;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1400303490, i3, -1, "com.heytap.sports.record.details.cards.RunningPostureCard.LayoutItem (RunningPostureCard.kt:226)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierFillMaxWidth$default, (MutableInteractionSource) objRememberedValue, null, false, null, null, function03, 28, null);
                Function0<Unit> function05 = function03;
                composerStartRestartGroup.startReplaceableGroup(693286680);
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.Horizontal start = arrangement.getStart();
                Alignment.Companion companion2 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor);
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, rowScopeInstance.align(companion, companion2.getCenterVertically()), 5.0f, false, 2, null);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor2);
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                float f = 16;
                TextKt.m1514Text4IGK_g(str, PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 0.0f, 14, null), !DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.55f, null, 16, null) : ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.55f, null, 16, null), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i3 & 14) | 3120, 0, 130992);
                int i5 = i3 >> 3;
                TextKt.m1514Text4IGK_g(str4, PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(2), 0.0f, 0.0f, 12, null), !DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.85f, null, 16, null) : ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.85f, null, 16, null), TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i5 & 14) | 3120, ConfigPackage.FRAME_SIZE_4, 122800);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                Modifier modifierAlign = rowScopeInstance.align(RowScope.weight$default(rowScopeInstance, companion, 4.0f, false, 2, null), companion2.getCenterVertically());
                Alignment.Vertical centerVertically = companion2.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierAlign);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor3);
                }
                composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
                setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierWeight$default2);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor4);
                }
                composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
                setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                TextKt.m1514Text4IGK_g(str3, BoxScopeInstance.INSTANCE.align(companion, companion2.getCenterEnd()), j, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4267getStarte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i3 >> 6) & 14) | ConfigPackage.FRAME_SIZE_4 | (i5 & 896), 0, 130480);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_alpha_20_right_arrow, composerStartRestartGroup, 0), "", hw0.b(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 11, null)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                composer2 = composerStartRestartGroup;
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function04 = function05;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
                function04 = function02;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.uch
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.sports.record.details.cards.c0.b0(this.i, str, str2, str3, j, function04, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 24576;
        function02 = function0;
        if ((i3 & 9363) == 9362) {
            if (i4 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(companion4, 0.0f, 1, null);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            }
            Modifier modifierM234clickableO2vRcR0$default2 = ClickableKt.m234clickableO2vRcR0$default(modifierFillMaxWidth$default2, (MutableInteractionSource) objRememberedValue, null, false, null, null, function03, 28, null);
            Function0<Unit> function052 = function03;
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement2 = Arrangement.INSTANCE;
            Arrangement.Horizontal start2 = arrangement2.getStart();
            Alignment.Companion companion22 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(start2, companion22.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion32 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor5 = companion32.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy3, companion32.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap5, companion32.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion32.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                Modifier modifierWeight$default3 = RowScope.weight$default(rowScopeInstance2, rowScopeInstance2.align(companion4, companion22.getCenterVertically()), 5.0f, false, 2, null);
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement2.getTop(), companion22.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor22 = companion32.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierWeight$default3);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion32.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion32.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion32.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting()) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    if (!DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0)) {
                    }
                    float f2 = 16;
                    TextKt.m1514Text4IGK_g(str, PaddingKt.m558paddingqDBjuR0$default(companion4, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null), !DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.55f, null, 16, null) : ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.55f, null, 16, null), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i3 & 14) | 3120, 0, 130992);
                    int i52 = i3 >> 3;
                    TextKt.m1514Text4IGK_g(str4, PaddingKt.m558paddingqDBjuR0$default(companion4, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(2), 0.0f, 0.0f, 12, null), !DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.85f, null, 16, null) : ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.85f, null, 16, null), TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i52 & 14) | 3120, ConfigPackage.FRAME_SIZE_4, 122800);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    Modifier modifierAlign2 = rowScopeInstance2.align(RowScope.weight$default(rowScopeInstance2, companion4, 4.0f, false, 2, null), companion22.getCenterVertically());
                    Alignment.Vertical centerVertically2 = companion22.getCenterVertically();
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy22 = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically2, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap32 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor32 = companion32.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf32 = LayoutKt.modifierMaterializerOf(modifierAlign2);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy22, companion32.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap32, companion32.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = companion32.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl3.getInserting()) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        function3ModifierMaterializerOf32.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        Modifier modifierWeight$default22 = RowScope.weight$default(rowScopeInstance2, companion4, 1.0f, false, 2, null);
                        composerStartRestartGroup.startReplaceableGroup(733328855);
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion22.getTopStart(), false, composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap42 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor42 = companion32.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf42 = LayoutKt.modifierMaterializerOf(modifierWeight$default22);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy2, companion32.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap42, companion32.getSetResolvedCompositionLocals());
                        setCompositeKeyHash4 = companion32.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl4.getInserting()) {
                            composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                            function3ModifierMaterializerOf42.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            TextKt.m1514Text4IGK_g(str3, BoxScopeInstance.INSTANCE.align(companion4, companion22.getCenterEnd()), j, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4267getStarte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i3 >> 6) & 14) | ConfigPackage.FRAME_SIZE_4 | (i52 & 896), 0, 130480);
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_alpha_20_right_arrow, composerStartRestartGroup, 0), "", hw0.b(PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 11, null)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                            composer2 = composerStartRestartGroup;
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            function04 = function052;
                        }
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public final Map<String, Object> c0(Map<String, Object> map, int i) {
        map.put("intent_key_page_index", Integer.valueOf(this.pages.indexOf(Integer.valueOf(i))));
        map.put("intent_key_page_index_list", CollectionsKt.toIntArray(this.pages));
        return map;
    }

    public final void e0(int page, String reportLabel) {
        f0(reportLabel);
        v1.a.a("/sports/RunningPostureActivity", c0(this.detailPageParams, page));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0210  */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, com.heytap.databaseengine.model.RunExtra] */
    /* JADX WARN: Type inference failed for: r7v9, types: [T, com.heytap.databaseengine.model.RunExtra] */
    @Override // com.heytap.sports.record.details.cards.e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void z(@NotNull ComposeView composeView) {
        final boolean z;
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(this.oneTimeSport.getMetaData(), SportMetaData.class);
        f2b.c("RunningPostureCard", "metaData:" + sportMetaData + " source:" + this.oneTimeSport.getSource());
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new RunExtra(0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, null, 0, 0, 0, 0, 0, 0, null, null, null, null, 0, 0, 0.0f, 0, 0, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, 0.0f, 0.0f, null, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0L, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0L, 0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, -1, -1, -1, -1, -1, 8388607, null);
        final boolean z2 = false;
        if (sportMetaData == null || this.oneTimeSport.getSource() == 3) {
            z = true;
        } else {
            ?? r7 = (RunExtra) GsonUtil.a(sportMetaData.getRunExtra(), RunExtra.class);
            if (r7 != 0) {
                objectRef.element = r7;
            }
            if (sportMetaData.getTotalTime() >= 60000 && ((RunExtra) objectRef.element).getAvgBalance() > 0 && ((RunExtra) objectRef.element).getAvgStance() > 0 && ((RunExtra) objectRef.element).getAvgVertical() > 0 && (this.isInDoorRun || ((RunExtra) objectRef.element).getAvgVerticalRatio() > 0)) {
                z = false;
            }
        }
        if (z && this.oneTimeSport.getSource() != 3 && v56.a.d(this.oneTimeSport.getDeviceType())) {
            z2 = true;
        }
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1263078676, true, new Function2() { // from class: com.oplus.aiunit.vision.kch
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return com.heytap.sports.record.details.cards.c0.d0(z, z2, this, objectRef, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
