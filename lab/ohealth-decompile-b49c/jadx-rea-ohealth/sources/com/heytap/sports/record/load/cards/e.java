package com.heytap.sports.record.load.cards;

import androidx.camera.video.AudioStats;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.R$string;
import com.oplus.aiunit.vision.gn3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/heytap/sports/record/load/cards/e;", "Lcom/heytap/sports/record/load/cards/b;", "<init>", "()V", "Landroidx/compose/ui/platform/ComposeView;", "", "x", "(Landroidx/compose/ui/platform/ComposeView;)V", "Lcom/heytap/sports/record/load/cards/e$a;", "data", "I", "(Lcom/heytap/sports/record/load/cards/e$a;Landroidx/compose/runtime/Composer;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseLoadSummaryCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseLoadSummaryCard.kt\ncom/heytap/sports/record/load/cards/ExerciseLoadSummaryCard\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,262:1\n154#2:263\n154#2:388\n154#2:429\n154#2:470\n154#2:512\n154#2:513\n154#2:514\n154#2:515\n73#3,7:264\n80#3:299\n84#3:304\n73#3,7:305\n80#3:340\n84#3:345\n73#3,7:476\n80#3:511\n84#3:520\n78#4,11:271\n91#4:303\n78#4,11:312\n91#4:344\n78#4,11:358\n91#4:392\n78#4,11:400\n91#4:433\n78#4,11:441\n91#4:474\n78#4,11:483\n91#4:519\n456#5,8:282\n464#5,3:296\n467#5,3:300\n456#5,8:323\n464#5,3:337\n467#5,3:341\n456#5,8:369\n464#5,3:383\n467#5,3:389\n456#5,8:411\n464#5,3:425\n467#5,3:430\n456#5,8:452\n464#5,3:466\n467#5,3:471\n456#5,8:494\n464#5,3:508\n467#5,3:516\n3737#6,6:290\n3737#6,6:331\n3737#6,6:377\n3737#6,6:419\n3737#6,6:460\n3737#6,6:502\n1225#7,6:346\n68#8,6:352\n74#8:386\n78#8:393\n68#8,6:394\n74#8:428\n78#8:434\n68#8,6:435\n74#8:469\n78#8:475\n1#9:387\n*S KotlinDebug\n*F\n+ 1 ExerciseLoadSummaryCard.kt\ncom/heytap/sports/record/load/cards/ExerciseLoadSummaryCard\n*L\n133#1:263\n150#1:388\n170#1:429\n191#1:470\n136#1:512\n155#1:513\n176#1:514\n196#1:515\n221#1:264,7\n221#1:299\n221#1:304\n246#1:305,7\n246#1:340\n246#1:345\n134#1:476,7\n134#1:511\n134#1:520\n221#1:271,11\n221#1:303\n246#1:312,11\n246#1:344\n137#1:358,11\n137#1:392\n156#1:400,11\n156#1:433\n177#1:441,11\n177#1:474\n134#1:483,11\n134#1:519\n221#1:282,8\n221#1:296,3\n221#1:300,3\n246#1:323,8\n246#1:337,3\n246#1:341,3\n137#1:369,8\n137#1:383,3\n137#1:389,3\n156#1:411,8\n156#1:425,3\n156#1:430,3\n177#1:452,8\n177#1:466,3\n177#1:471,3\n134#1:494,8\n134#1:508,3\n134#1:516,3\n221#1:290,6\n246#1:331,6\n137#1:377,6\n156#1:419,6\n177#1:460,6\n134#1:502,6\n42#1:346,6\n137#1:352,6\n137#1:386\n137#1:393\n156#1:394,6\n156#1:428\n156#1:434\n177#1:435,6\n177#1:469\n177#1:475\n*E\n"})
/* loaded from: classes7.dex */
public final class e extends b {

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001f\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001a\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b!\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b \u0010$\"\u0004\b%\u0010&R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010'\u001a\u0004\b\"\u0010(\"\u0004\b)\u0010*R\"\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010#\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R\"\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010'\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010#\u001a\u0004\b/\u0010$\"\u0004\b0\u0010&R\"\u0010\r\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010'\u001a\u0004\b1\u0010(\"\u0004\b2\u0010*¨\u00063"}, d2 = {"Lcom/heytap/sports/record/load/cards/e$a;", "", "", "atlReasonableDays", "atlHighDays", "atlLowDays", "", "atlMax", "", "atlMaxDate", "ctlMax", "ctlMaxDate", "ctlMin", "ctlMinDate", "<init>", "(IIIDJDJDJ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "e", "setAtlReasonableDays", "(I)V", "b", "setAtlHighDays", "c", "setAtlLowDays", "d", "D", "()D", "setAtlMax", "(D)V", "J", "()J", "setAtlMaxDate", "(J)V", "f", "setCtlMax", "g", "setCtlMaxDate", CmcdData.STREAMING_FORMAT_HLS, "setCtlMin", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "setCtlMinDate", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.record.load.cards.e$a, reason: from toString */
    public static final /* data */ class UIData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public int atlReasonableDays;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public int atlHighDays;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public int atlLowDays;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public double atlMax;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public long atlMaxDate;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public double ctlMax;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public long ctlMaxDate;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public double ctlMin;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public long ctlMinDate;

        public UIData() {
            this(0, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, 0L, AudioStats.AUDIO_AMPLITUDE_NONE, 0L, AudioStats.AUDIO_AMPLITUDE_NONE, 0L, 511, null);
        }

        /* renamed from: a, reason: from getter */
        public final int getAtlHighDays() {
            return this.atlHighDays;
        }

        /* renamed from: b, reason: from getter */
        public final int getAtlLowDays() {
            return this.atlLowDays;
        }

        /* renamed from: c, reason: from getter */
        public final double getAtlMax() {
            return this.atlMax;
        }

        /* renamed from: d, reason: from getter */
        public final long getAtlMaxDate() {
            return this.atlMaxDate;
        }

        /* renamed from: e, reason: from getter */
        public final int getAtlReasonableDays() {
            return this.atlReasonableDays;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UIData)) {
                return false;
            }
            UIData uIData = (UIData) other;
            return this.atlReasonableDays == uIData.atlReasonableDays && this.atlHighDays == uIData.atlHighDays && this.atlLowDays == uIData.atlLowDays && Double.compare(this.atlMax, uIData.atlMax) == 0 && this.atlMaxDate == uIData.atlMaxDate && Double.compare(this.ctlMax, uIData.ctlMax) == 0 && this.ctlMaxDate == uIData.ctlMaxDate && Double.compare(this.ctlMin, uIData.ctlMin) == 0 && this.ctlMinDate == uIData.ctlMinDate;
        }

        /* renamed from: f, reason: from getter */
        public final double getCtlMax() {
            return this.ctlMax;
        }

        /* renamed from: g, reason: from getter */
        public final long getCtlMaxDate() {
            return this.ctlMaxDate;
        }

        /* renamed from: h, reason: from getter */
        public final double getCtlMin() {
            return this.ctlMin;
        }

        public int hashCode() {
            return (((((((((((((((Integer.hashCode(this.atlReasonableDays) * 31) + Integer.hashCode(this.atlHighDays)) * 31) + Integer.hashCode(this.atlLowDays)) * 31) + Double.hashCode(this.atlMax)) * 31) + Long.hashCode(this.atlMaxDate)) * 31) + Double.hashCode(this.ctlMax)) * 31) + Long.hashCode(this.ctlMaxDate)) * 31) + Double.hashCode(this.ctlMin)) * 31) + Long.hashCode(this.ctlMinDate);
        }

        /* renamed from: i, reason: from getter */
        public final long getCtlMinDate() {
            return this.ctlMinDate;
        }

        @NotNull
        public String toString() {
            return "UIData(atlReasonableDays=" + this.atlReasonableDays + ", atlHighDays=" + this.atlHighDays + ", atlLowDays=" + this.atlLowDays + ", atlMax=" + this.atlMax + ", atlMaxDate=" + this.atlMaxDate + ", ctlMax=" + this.ctlMax + ", ctlMaxDate=" + this.ctlMaxDate + ", ctlMin=" + this.ctlMin + ", ctlMinDate=" + this.ctlMinDate + ")";
        }

        public UIData(int i, int i2, int i3, double d, long j, double d2, long j2, double d3, long j3) {
            this.atlReasonableDays = i;
            this.atlHighDays = i2;
            this.atlLowDays = i3;
            this.atlMax = d;
            this.atlMaxDate = j;
            this.ctlMax = d2;
            this.ctlMaxDate = j2;
            this.ctlMin = d3;
            this.ctlMinDate = j3;
        }

        public /* synthetic */ UIData(int i, int i2, int i3, double d, long j, double d2, long j2, double d3, long j3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) == 0 ? i3 : 0, (i4 & 8) != 0 ? 0.0d : d, (i4 & 16) != 0 ? 0L : j, (i4 & 32) != 0 ? 0.0d : d2, (i4 & 64) != 0 ? 0L : j2, (i4 & 128) == 0 ? d3 : AudioStats.AUDIO_AMPLITUDE_NONE, (i4 & 256) != 0 ? 0L : j3);
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit J(Function3 function3, Function5 function5, final Function6 function6, final UIData uIData, BoxScope RoundedCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(RoundedCard, "$this$RoundedCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(862282216, i, -1, "com.heytap.sports.record.load.cards.ExerciseLoadSummaryCard.MyContent.<anonymous> (ExerciseLoadSummaryCard.kt:133)");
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
            function3.invoke(Integer.valueOf(R$string.sports_exercise_load_summary_card_atl_title), composer, 48);
            float f = 12;
            function5.invoke(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), 2, ComposableLambdaKt.rememberComposableLambda(-1752026501, true, new Function4() { // from class: com.oplus.aiunit.vision.v67
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return com.heytap.sports.record.load.cards.e.L(function6, uIData, (RowScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer, 54), composer, 3510);
            function5.invoke(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 13, null), 2, ComposableLambdaKt.rememberComposableLambda(1984956732, true, new Function4() { // from class: com.oplus.aiunit.vision.w67
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return com.heytap.sports.record.load.cards.e.M(function6, uIData, (RowScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer, 54), composer, 3510);
            function3.invoke(Integer.valueOf(R$string.sports_exercise_load_summary_card_ctl_title), composer, 48);
            function5.invoke(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), 2, ComposableLambdaKt.rememberComposableLambda(868988606, true, new Function4() { // from class: com.oplus.aiunit.vision.x67
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return com.heytap.sports.record.load.cards.e.K(function6, uIData, (RowScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer, 54), composer, 3510);
            BoxKt.Box(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(16)), composer, 6);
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

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit K(Function6 function6, UIData uIData, RowScope myRow, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(myRow, "$this$myRow");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(myRow) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composer.changed(i) ? 32 : 16;
        }
        if ((i3 & 147) == 146 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(868988606, i3, -1, "com.heytap.sports.record.load.cards.ExerciseLoadSummaryCard.MyContent.<anonymous>.<anonymous>.<anonymous> (ExerciseLoadSummaryCard.kt:176)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierWeight$default = RowScope.weight$default(myRow, companion, 1.0f, false, 2, null);
            composer.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (i == 0) {
                composer.startReplaceGroup(-1220619101);
                String strStringResource = StringResources_androidKt.stringResource(R$string.sports_exercise_load_summary_card_max, composer, 0);
                int ctlMax = (int) (uIData.getCtlMax() / 100);
                function6.invoke(strStringResource, ctlMax != 0 ? String.valueOf(ctlMax) : "--", Long.valueOf(uIData.getCtlMaxDate()), companion, composer, 27648);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1220236468);
                String strStringResource2 = StringResources_androidKt.stringResource(R$string.sports_exercise_load_summary_card_min, composer, 0);
                int ctlMin = (int) (uIData.getCtlMin() / 100);
                function6.invoke(strStringResource2, ctlMin != 0 ? String.valueOf(ctlMin) : "--", Long.valueOf(uIData.getCtlMinDate()), PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null), composer, 27648);
                composer.endReplaceGroup();
            }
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

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit L(Function6 function6, UIData uIData, RowScope myRow, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(myRow, "$this$myRow");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(myRow) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composer.changed(i) ? 32 : 16;
        }
        if ((i3 & 147) == 146 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1752026501, i3, -1, "com.heytap.sports.record.load.cards.ExerciseLoadSummaryCard.MyContent.<anonymous>.<anonymous>.<anonymous> (ExerciseLoadSummaryCard.kt:136)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierWeight$default = RowScope.weight$default(myRow, companion, 1.0f, false, 2, null);
            composer.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (i == 0) {
                composer.startReplaceGroup(-1376280275);
                String strStringResource = StringResources_androidKt.stringResource(R$string.sports_exercise_load_summary_card_reasonable_days, composer, 0);
                int atlReasonableDays = uIData.getAtlReasonableDays();
                function6.invoke(strStringResource, atlReasonableDays != 0 ? String.valueOf(atlReasonableDays) : "--", 0L, companion, composer, 28032);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1375904958);
                String strStringResource2 = StringResources_androidKt.stringResource(R$string.sports_exercise_load_summary_card_high_days, composer, 0);
                int atlHighDays = uIData.getAtlHighDays();
                function6.invoke(strStringResource2, atlHighDays != 0 ? String.valueOf(atlHighDays) : "--", 0L, PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null), composer, 28032);
                composer.endReplaceGroup();
            }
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

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit M(Function6 function6, UIData uIData, RowScope myRow, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(myRow, "$this$myRow");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(myRow) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composer.changed(i) ? 32 : 16;
        }
        if ((i3 & 147) == 146 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1984956732, i3, -1, "com.heytap.sports.record.load.cards.ExerciseLoadSummaryCard.MyContent.<anonymous>.<anonymous>.<anonymous> (ExerciseLoadSummaryCard.kt:155)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierWeight$default = RowScope.weight$default(myRow, companion, 1.0f, false, 2, null);
            composer.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (i == 0) {
                composer.startReplaceGroup(1538901274);
                String strStringResource = StringResources_androidKt.stringResource(R$string.sports_exercise_load_summary_card_low_days, composer, 0);
                int atlLowDays = uIData.getAtlLowDays();
                function6.invoke(strStringResource, atlLowDays != 0 ? String.valueOf(atlLowDays) : "--", 0L, companion, composer, 28032);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1539265400);
                String strStringResource2 = StringResources_androidKt.stringResource(R$string.sports_exercise_load_summary_card_max, composer, 0);
                int atlMax = (int) (uIData.getAtlMax() / 100);
                function6.invoke(strStringResource2, atlMax != 0 ? String.valueOf(atlMax) : "--", Long.valueOf(uIData.getAtlMaxDate()), PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null), composer, 27648);
                composer.endReplaceGroup();
            }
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

    public static final Unit N(e eVar, UIData uIData, int i, Composer composer, int i2) {
        eVar.I(uIData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit O(e eVar, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1581881042, i, -1, "com.heytap.sports.record.load.cards.ExerciseLoadSummaryCard.initCompose.<anonymous> (ExerciseLoadSummaryCard.kt:41)");
            }
            if (composer.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                composer.updateRememberedValue(eVar.w().L());
            }
            eVar.I(eVar.w().L().getValue(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void I(final UIData uIData, Composer composer, final int i) {
        int i2;
        final e eVar;
        Composer composerStartRestartGroup = composer.startRestartGroup(411066894);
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
            eVar = this;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(411066894, i2, -1, "com.heytap.sports.record.load.cards.ExerciseLoadSummaryCard.MyContent (ExerciseLoadSummaryCard.kt:47)");
            }
            gn3 gn3Var = gn3.a;
            final Function3<Integer, Composer, Integer, Unit> function3E = gn3Var.e();
            final Function6<String, String, Long, Modifier, Composer, Integer, Unit> function6F = gn3Var.f();
            final Function5<Modifier, Integer, Function4<? super RowScope, ? super Integer, ? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> function5D = gn3Var.d();
            eVar = this;
            eVar.q(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(862282216, true, new Function3() { // from class: com.oplus.aiunit.vision.t67
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return com.heytap.sports.record.load.cards.e.J(function3E, function5D, function6F, uIData, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 << 3) & 896) | 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.u67
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.load.cards.e.N(this.i, uIData, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.heytap.sports.record.load.cards.b
    public void x(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1581881042, true, new Function2() { // from class: com.oplus.aiunit.vision.s67
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return com.heytap.sports.record.load.cards.e.O(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
