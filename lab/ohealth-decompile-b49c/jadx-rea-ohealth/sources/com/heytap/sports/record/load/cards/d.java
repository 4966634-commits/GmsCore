package com.heytap.sports.record.load.cards;

import android.content.res.Resources;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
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
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.sports.R$color;
import com.heytap.sports.R$plurals;
import com.heytap.sports.R$string;
import com.oplus.aiunit.vision.eq3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.wyk;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0002\r\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/heytap/sports/record/load/cards/d;", "Lcom/heytap/sports/record/load/cards/b;", "<init>", "()V", "Landroidx/compose/ui/platform/ComposeView;", "", "x", "(Landroidx/compose/ui/platform/ComposeView;)V", "Lcom/heytap/sports/record/load/cards/d$b;", "data", "G", "(Lcom/heytap/sports/record/load/cards/d$b;Landroidx/compose/runtime/Composer;I)V", "u", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseLoadEvaluateCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseLoadEvaluateCard.kt\ncom/heytap/sports/record/load/cards/ExerciseLoadEvaluateCard\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,182:1\n154#2:183\n154#2,11:267\n164#2:278\n154#2:279\n164#2:280\n154#2:281\n154#2:282\n154#2:283\n73#3,7:184\n80#3:219\n84#3:224\n73#3,7:231\n80#3:266\n84#3:288\n78#4,11:191\n91#4:223\n78#4,11:238\n91#4:287\n456#5,8:202\n464#5,3:216\n467#5,3:220\n456#5,8:249\n464#5,3:263\n467#5,3:284\n3737#6,6:210\n3737#6,6:257\n1225#7,6:225\n*S KotlinDebug\n*F\n+ 1 ExerciseLoadEvaluateCard.kt\ncom/heytap/sports/record/load/cards/ExerciseLoadEvaluateCard\n*L\n43#1:183\n51#1:267,11\n56#1:278\n56#1:279\n57#1:280\n124#1:281\n131#1:282\n133#1:283\n178#1:184,7\n178#1:219\n178#1:224\n44#1:231,7\n44#1:266\n44#1:288\n178#1:191,11\n178#1:223\n44#1:238,11\n44#1:287\n178#1:202,8\n178#1:216,3\n178#1:220,3\n44#1:249,8\n44#1:263,3\n44#1:284,3\n178#1:210,6\n44#1:257,6\n32#1:225,6\n*E\n"})
/* loaded from: classes7.dex */
public final class d extends b {
    public static final int v = 8;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/sports/record/load/cards/d$b;", "", "", DBPhysicalMentalAchievement.LEVEL, "daysLeft", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "setLevel", "(I)V", "setDaysLeft", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.record.load.cards.d$b, reason: from toString */
    public static final /* data */ class UIData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public int level;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public int daysLeft;

        /* JADX WARN: Illegal instructions before constructor call */
        public UIData() {
            int i = 0;
            this(i, i, 3, null);
        }

        /* renamed from: a, reason: from getter */
        public final int getDaysLeft() {
            return this.daysLeft;
        }

        /* renamed from: b, reason: from getter */
        public final int getLevel() {
            return this.level;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UIData)) {
                return false;
            }
            UIData uIData = (UIData) other;
            return this.level == uIData.level && this.daysLeft == uIData.daysLeft;
        }

        public int hashCode() {
            return (Integer.hashCode(this.level) * 31) + Integer.hashCode(this.daysLeft);
        }

        @NotNull
        public String toString() {
            return "UIData(level=" + this.level + ", daysLeft=" + this.daysLeft + ")";
        }

        public UIData(int i, int i2) {
            this.level = i;
            this.daysLeft = i2;
        }

        public /* synthetic */ UIData(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
        }
    }

    public static final Unit H(d dVar, UIData uIData, int i, Composer composer, int i2) {
        dVar.G(uIData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit I(UIData uIData, BoxScope RoundedCard, Composer composer, int i) throws Resources.NotFoundException {
        int i2;
        long jColor;
        String strStringResource;
        Intrinsics.checkNotNullParameter(RoundedCard, "$this$RoundedCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1899891824, i, -1, "com.heytap.sports.record.load.cards.ExerciseLoadEvaluateCard.MyContent.<anonymous> (ExerciseLoadEvaluateCard.kt:43)");
            }
            composer.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String strStringResource2 = StringResources_androidKt.stringResource(R$string.sports_exercise_load_evaluate_card_title, composer, 0);
            long sp = TextUnitKt.getSp(14);
            FontFamily fontFamilyC = wyk.c(0, 1, null);
            FontWeight.Companion companion3 = FontWeight.INSTANCE;
            FontWeight w500 = companion3.getW500();
            int i3 = R$color.sports_exercise_load_card_title;
            float f = 16;
            TextKt.m1514Text4IGK_g(strStringResource2, PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl((float) 14.5d), Dp.m4370constructorimpl(f), 0.0f, 8, null), ColorResources_androidKt.colorResource(i3, composer, 0), sp, (FontStyle) null, w500, fontFamilyC, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199728, 0, 130960);
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl((float) 12.5d), Dp.m4370constructorimpl(f), 0.0f, 8, null), Dp.m4370constructorimpl((float) 0.33d)), ColorResources_androidKt.colorResource(R$color.sports_exercise_load_card_line, composer, 0), null, 2, null), composer, 0);
            switch (uIData.getLevel()) {
                case 1:
                    composer.startReplaceGroup(-291382341);
                    i2 = R$string.sports_home_exercise_load_evaluate_1;
                    jColor = ColorKt.Color(4278216447L);
                    strStringResource = StringResources_androidKt.stringResource(R$string.sports_home_exercise_load_evaluate_content_1, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 2:
                    composer.startReplaceGroup(-291047045);
                    i2 = R$string.sports_home_exercise_load_evaluate_2;
                    jColor = ColorKt.Color(4278216447L);
                    strStringResource = StringResources_androidKt.stringResource(R$string.sports_home_exercise_load_evaluate_content_2, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 3:
                    composer.startReplaceGroup(-290711749);
                    i2 = R$string.sports_home_exercise_load_evaluate_3;
                    jColor = ColorKt.Color(4278238483L);
                    strStringResource = StringResources_androidKt.stringResource(R$string.sports_home_exercise_load_evaluate_content_3, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 4:
                    composer.startReplaceGroup(-290376453);
                    i2 = R$string.sports_home_exercise_load_evaluate_4;
                    jColor = ColorKt.Color(4278238483L);
                    strStringResource = StringResources_androidKt.stringResource(R$string.sports_home_exercise_load_evaluate_content_4, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 5:
                    composer.startReplaceGroup(-290041157);
                    i2 = R$string.sports_home_exercise_load_evaluate_5;
                    jColor = ColorKt.Color(4293606191L);
                    strStringResource = StringResources_androidKt.stringResource(R$string.sports_home_exercise_load_evaluate_content_5, composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 6:
                    composer.startReplaceGroup(-289705861);
                    i2 = R$string.sports_home_exercise_load_evaluate_6;
                    jColor = ColorKt.Color(4293606191L);
                    strStringResource = StringResources_androidKt.stringResource(R$string.sports_home_exercise_load_evaluate_content_6, composer, 0);
                    composer.endReplaceGroup();
                    break;
                default:
                    composer.startReplaceGroup(-289367961);
                    i2 = R$string.sports_home_exercise_load_evaluate_0;
                    if (uIData.getDaysLeft() > 22) {
                        composer.startReplaceGroup(1514690060);
                        int iCoerceAtMost = RangesKt.coerceAtMost(uIData.getDaysLeft(), 28);
                        strStringResource = eq3.d(composer, 0).getQuantityString(R$plurals.sports_exercise_load_evaluate_card_nodata_content_gt22days_surplus, iCoerceAtMost, String.valueOf(iCoerceAtMost));
                        Intrinsics.checkNotNull(strStringResource);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(1514702674);
                        strStringResource = eq3.d(composer, 0).getQuantityString(R$plurals.sports_exercise_load_evaluate_card_nodata_content_within22days_surplus, uIData.getDaysLeft(), String.valueOf(uIData.getDaysLeft()));
                        Intrinsics.checkNotNull(strStringResource);
                        composer.endReplaceGroup();
                    }
                    jColor = ColorResources_androidKt.colorResource(i3, composer, 0);
                    composer.endReplaceGroup();
                    break;
            }
            String str = strStringResource;
            float f2 = 12;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i2, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), 0.0f, 8, null), jColor, TextUnitKt.getSp(18), (FontStyle) null, companion3.getW500(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199680, 0, 131024);
            TextKt.m1514Text4IGK_g(str, PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), 0.0f, 8, null), ColorResources_androidKt.colorResource(R$color.sports_exercise_load_card_content, composer, 0), TextUnitKt.getSp(14), (FontStyle) null, companion3.getW400(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199680, 0, 131024);
            BoxKt.Box(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f)), composer, 6);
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

    public static final Unit J(d dVar, UIData uIData, int i, Composer composer, int i2) {
        dVar.G(uIData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit K(d dVar, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1393671850, i, -1, "com.heytap.sports.record.load.cards.ExerciseLoadEvaluateCard.initCompose.<anonymous> (ExerciseLoadEvaluateCard.kt:31)");
            }
            if (composer.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                composer.updateRememberedValue(dVar.w().M());
            }
            f2b.o("ExerciseLoadEvaluateCar", "weekEvaluateState changed");
            dVar.G(dVar.w().M().getValue(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void G(final UIData uIData, Composer composer, final int i) {
        int i2;
        final d dVar;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1726119370);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(uIData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            dVar = this;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1726119370, i2, -1, "com.heytap.sports.record.load.cards.ExerciseLoadEvaluateCard.MyContent (ExerciseLoadEvaluateCard.kt:38)");
            }
            if (uIData.getLevel() == -1) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.a67
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return com.heytap.sports.record.load.cards.d.H(this.i, uIData, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            dVar = this;
            dVar.q(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(-1899891824, true, new Function3() { // from class: com.oplus.aiunit.vision.b67
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return com.heytap.sports.record.load.cards.d.I(uIData, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 54 | ((i2 << 3) & 896), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.c67
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.load.cards.d.J(this.i, uIData, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.heytap.sports.record.load.cards.b
    public void x(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1393671850, true, new Function2() { // from class: com.oplus.aiunit.vision.z57
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return com.heytap.sports.record.load.cards.d.K(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
