package com.heytap.health.menstrual_period.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.interfaces.datasets.IPieDataSet;
import com.heytap.health.base.R$string;
import com.heytap.health.menstrual.data.DateType;
import com.heytap.health.menstrual.data.PeriodCloseStatus;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.health.menstrual_period.view.MenstrualDrawable;
import com.heytap.health.menstrual_period.view.MenstrualPieChart;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.d0c;
import com.oplus.aiunit.vision.e0c;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__CollectionKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0003567B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\"\u001a\u00020!2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J/\u0010&\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\b\u0010%\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\u00020!2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b(\u0010)R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010\u000fR\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010/\u001a\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00103¨\u00068"}, d2 = {"Lcom/heytap/health/menstrual_period/view/MenstrualPieChart;", "Lcom/github/mikephil/charting/charts/PieChart;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attributeSet", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "init", "()V", "Lcom/oplus/aiunit/vision/xh4;", "cycle", "setMenstrualPieData", "(Lcom/oplus/aiunit/vision/xh4;)V", "", "highLightIndex", CmcdData.STREAM_TYPE_LIVE, "(I)V", "Lcom/heytap/health/menstrual_period/view/MenstrualPieChart$b;", "getCurHighlightEntry", "()Lcom/heytap/health/menstrual_period/view/MenstrualPieChart$b;", "j", "(I)Lcom/heytap/health/menstrual_period/view/MenstrualPieChart$b;", "Lcom/oplus/aiunit/vision/rbe;", "k", "(Lcom/oplus/aiunit/vision/xh4;)Lcom/oplus/aiunit/vision/rbe;", "", "Lcom/heytap/health/menstrual/data/DateType;", "dateType", "Ljava/time/LocalDate;", "date", "Lcom/heytap/health/menstrual_period/view/MenstrualDrawable;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;Ljava/time/LocalDate;)Lcom/heytap/health/menstrual_period/view/MenstrualDrawable;", "type", "finalPredictPeriod", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/time/LocalDate;Ljava/util/List;Lcom/oplus/aiunit/vision/rbe;)Lcom/heytap/health/menstrual_period/view/MenstrualPieChart$b;", "g", "(Ljava/util/List;)Lcom/heytap/health/menstrual_period/view/MenstrualDrawable;", "Lcom/oplus/aiunit/vision/xh4;", "getCycle", "()Lcom/oplus/aiunit/vision/xh4;", "setCycle", "Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "Lkotlin/Lazy;", "getCycleDataHandler", "()Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "cycleDataHandler", "I", "lastHighlightIndex", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "EntryType", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualPieChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualPieChart.kt\ncom/heytap/health/menstrual_period/view/MenstrualPieChart\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,246:1\n774#2:247\n865#2,2:248\n*S KotlinDebug\n*F\n+ 1 MenstrualPieChart.kt\ncom/heytap/health/menstrual_period/view/MenstrualPieChart\n*L\n102#1:247\n102#1:248,2\n*E\n"})
/* loaded from: classes10.dex */
public final class MenstrualPieChart extends PieChart {
    public static final int m = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Cycle cycle;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleDataHandler;

    /* renamed from: k, reason: from kotlin metadata */
    public int lastHighlightIndex;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/menstrual_period/view/MenstrualPieChart$EntryType;", "", "color", "", "<init>", "(Ljava/lang/String;II)V", "getColor", "()I", "Period", "PredictPeriod", "Ovulation", "Normal", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EntryType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EntryType[] $VALUES;
        private final int color;
        public static final EntryType Period = new EntryType("Period", 0, R$color.menstrual_ff688e);
        public static final EntryType PredictPeriod = new EntryType("PredictPeriod", 1, R$color.menstrual_ffaec2);
        public static final EntryType Ovulation = new EntryType("Ovulation", 2, R$color.menstrual_6898F8);
        public static final EntryType Normal = new EntryType("Normal", 3, R$color.menstrual_F5F5F5);

        private static final /* synthetic */ EntryType[] $values() {
            return new EntryType[]{Period, PredictPeriod, Ovulation, Normal};
        }

        static {
            EntryType[] entryTypeArr$values = $values();
            $VALUES = entryTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(entryTypeArr$values);
        }

        private EntryType(String str, int i, int i2) {
            this.color = i2;
        }

        @NotNull
        public static EnumEntries<EntryType> getEntries() {
            return $ENTRIES;
        }

        public static EntryType valueOf(String str) {
            return (EntryType) Enum.valueOf(EntryType.class, str);
        }

        public static EntryType[] values() {
            return (EntryType[]) $VALUES.clone();
        }

        public final int getColor() {
            return this.color;
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/menstrual_period/view/MenstrualPieChart$b;", "", "Ljava/time/LocalDate;", "date", "", "Lcom/heytap/health/menstrual_period/view/MenstrualPieChart$EntryType;", "entryType", "<init>", "(Ljava/time/LocalDate;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/time/LocalDate;", "()Ljava/time/LocalDate;", "b", "Ljava/util/List;", "()Ljava/util/List;", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.menstrual_period.view.MenstrualPieChart$b, reason: from toString */
    public static final /* data */ class EntryData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final LocalDate date;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<EntryType> entryType;

        /* JADX WARN: Multi-variable type inference failed */
        public EntryData(@NotNull LocalDate date, @NotNull List<? extends EntryType> entryType) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(entryType, "entryType");
            this.date = date;
            this.entryType = entryType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final List<EntryType> b() {
            return this.entryType;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntryData)) {
                return false;
            }
            EntryData entryData = (EntryData) other;
            return Intrinsics.areEqual(this.date, entryData.date) && Intrinsics.areEqual(this.entryType, entryData.entryType);
        }

        public int hashCode() {
            return (this.date.hashCode() * 31) + this.entryType.hashCode();
        }

        @NotNull
        public String toString() {
            return "EntryData(date=" + this.date + ", entryType=" + this.entryType + ")";
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.menstrual_period.view.MenstrualPieChart$setMenstrualPieData$1", f = "MenstrualPieChart.kt", i = {0, 0, 0}, l = {85}, m = "invokeSuspend", n = {"cycleDataHandler", "predictPeriod", "dateRange"}, s = {"L$0", "L$1", "I$0"})
    @SourceDebugExtension({"SMAP\nMenstrualPieChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualPieChart.kt\ncom/heytap/health/menstrual_period/view/MenstrualPieChart$setMenstrualPieData$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,246:1\n35#2,6:247\n*S KotlinDebug\n*F\n+ 1 MenstrualPieChart.kt\ncom/heytap/health/menstrual_period/view/MenstrualPieChart$setMenstrualPieData$1\n*L\n76#1:247,6\n*E\n"})
    /* renamed from: com.heytap.health.menstrual_period.view.MenstrualPieChart$setMenstrualPieData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Cycle $cycle;
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ MenstrualPieChart this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Cycle cycle, MenstrualPieChart menstrualPieChart, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$cycle = cycle;
            this.this$0 = menstrualPieChart;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$cycle, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iE = y45.e(this.$cycle.getStartDate(), this.$cycle.getEndDate());
                CycleDataHandler cycleDataHandler = new CycleDataHandler();
                Period periodK = this.this$0.k(this.$cycle);
                Flow flowFlowOn = FlowKt.flowOn(FlowKt.flow(new MenstrualPieChart$setMenstrualPieData$1$invokeSuspend$$inlined$transform$1(FlowKt.asFlow(RangesKt.until(0, iE)), null, this.$cycle, cycleDataHandler, this.this$0, periodK)), fw8.a.e());
                this.L$0 = SpillingKt.nullOutSpilledVariable(cycleDataHandler);
                this.L$1 = SpillingKt.nullOutSpilledVariable(periodK);
                this.I$0 = iE;
                this.label = 1;
                obj = FlowKt__CollectionKt.toList$default(flowFlowOn, null, this, 1, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PieDataSet pieDataSet = new PieDataSet((List) obj, "");
            pieDataSet.setDrawIcons(true);
            pieDataSet.setVisible(true);
            pieDataSet.setColors(CollectionsKt.listOf(Boxing.boxInt(-1)));
            pieDataSet.setDrawValues(true);
            PieData pieData = new PieData();
            pieData.addDataSet(pieDataSet);
            this.this$0.setData(pieData);
            this.this$0.notifyDataSetChanged();
            this.this$0.invalidate();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenstrualPieChart(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cycleDataHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.c0c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MenstrualPieChart.f();
            }
        });
        getDescription().setEnabled(false);
        getLegend().setEnabled(false);
        setDrawEntryLabels(false);
        setDrawHoleEnabled(true);
        setHighlightPerTapEnabled(true);
        setTouchEnabled(true);
        setRotationEnabled(false);
        setDrawRoundedSlices(false);
        setHoleRadius(72.0f);
        setHoleColor(getContext().getColor(com.heytap.health.base.R$color.lib_base_color_nx_transparence));
        setTransparentCircleRadius(0.0f);
        setExtraLeftOffset(10.0f);
        setExtraRightOffset(10.0f);
        setExtraBottomOffset(10.0f);
        setExtraTopOffset(10.0f);
    }

    public static final CycleDataHandler f() {
        return new CycleDataHandler();
    }

    private final CycleDataHandler getCycleDataHandler() {
        return (CycleDataHandler) this.cycleDataHandler.getValue();
    }

    public final MenstrualDrawable g(List<? extends DateType> type) {
        return type.contains(DateType.TODAY) ? type.contains(DateType.PERIOD) ? new MenstrualDrawable(MenstrualDrawable.Type.PREDICT_PERIOD_TODAY, w0h.j(R$string.lib_base_today_short_text)) : type.contains(DateType.OVULATION) ? new MenstrualDrawable(MenstrualDrawable.Type.OVULATION_TODAY, w0h.j(R$string.lib_base_today_short_text)) : new MenstrualDrawable(MenstrualDrawable.Type.NORMAL_TODAY, w0h.j(R$string.lib_base_today_short_text)) : type.contains(DateType.PAST) ? type.contains(DateType.PERIOD) ? new MenstrualDrawable(MenstrualDrawable.Type.PERIOD_PAST_CIRCLE, null, 2, null) : type.contains(DateType.OVULATION) ? new MenstrualDrawable(MenstrualDrawable.Type.OVULATION_PAST_CIRCLE, null, 2, null) : new MenstrualDrawable(MenstrualDrawable.Type.NORMAL_PAST_CIRCLE, null, 2, null) : type.contains(DateType.OVULATION_DAY) ? new MenstrualDrawable(MenstrualDrawable.Type.OVULATION_STAR, null, 2, null) : type.contains(DateType.OVULATION) ? new MenstrualDrawable(MenstrualDrawable.Type.OVULATION_CIRCLE, null, 2, null) : new MenstrualDrawable(MenstrualDrawable.Type.NORMAL_CIRCLE, null, 2, null);
    }

    @Nullable
    public final EntryData getCurHighlightEntry() {
        return j(this.lastHighlightIndex);
    }

    @Nullable
    public final Cycle getCycle() {
        return this.cycle;
    }

    public final EntryData h(LocalDate date, List<? extends DateType> type, Period finalPredictPeriod) {
        DateType dateType = DateType.PERIOD;
        return (type.contains(dateType) && finalPredictPeriod != null && y45.n(date, y45.A(finalPredictPeriod.getStartDate(), null, 1, null), y45.A(finalPredictPeriod.getEndDate(), null, 1, null))) ? new EntryData(date, CollectionsKt.listOf((Object[]) new EntryType[]{EntryType.PredictPeriod, EntryType.Period})) : type.contains(dateType) ? new EntryData(date, CollectionsKt.listOf(EntryType.Period)) : type.contains(DateType.PREDICT_PERIOD) ? new EntryData(date, CollectionsKt.listOf(EntryType.PredictPeriod)) : type.contains(DateType.OVULATION) ? new EntryData(date, CollectionsKt.listOf(EntryType.Ovulation)) : new EntryData(date, CollectionsKt.listOf(EntryType.Normal));
    }

    public final MenstrualDrawable i(List<? extends DateType> dateType, LocalDate date) {
        if (dateType.contains(DateType.PERIOD)) {
            return new MenstrualDrawable(MenstrualDrawable.Type.PERIOD_HIGHLIGHT_DAY, Intrinsics.areEqual(date, LocalDate.now()) ? w0h.j(R$string.lib_base_today_short_text) : c3d.h(date.getDayOfMonth()));
        }
        if (dateType.contains(DateType.PREDICT_PERIOD)) {
            return new MenstrualDrawable(MenstrualDrawable.Type.PREDICT_PERIOD_HIGHLIGHT_DAY, Intrinsics.areEqual(date, LocalDate.now()) ? w0h.j(R$string.lib_base_today_short_text) : c3d.h(date.getDayOfMonth()));
        }
        if (dateType.contains(DateType.OVULATION)) {
            return new MenstrualDrawable(MenstrualDrawable.Type.OVULATION_HIGHLIGHT_DAY, Intrinsics.areEqual(date, LocalDate.now()) ? w0h.j(R$string.lib_base_today_short_text) : c3d.h(date.getDayOfMonth()));
        }
        return new MenstrualDrawable(MenstrualDrawable.Type.NORMAL_HIGHLIGHT_DAY, Intrinsics.areEqual(date, LocalDate.now()) ? w0h.j(R$string.lib_base_today_short_text) : c3d.h(date.getDayOfMonth()));
    }

    @Override // com.github.mikephil.charting.charts.PieChart, com.github.mikephil.charting.charts.PieRadarChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mRenderer = new a(this, this.mAnimator, this.mViewPortHandler);
        this.mChartTouchListener = new e0c(this);
        this.mHighlighter = new d0c(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final EntryData j(int highLightIndex) {
        if (getData() == 0) {
            return null;
        }
        IPieDataSet dataSetByIndex = ((PieData) getData()).getDataSetByIndex(0);
        if (highLightIndex < 0 || highLightIndex >= dataSetByIndex.getEntryCount()) {
            return null;
        }
        Object data = dataSetByIndex.getEntryForIndex(highLightIndex).getData();
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.menstrual_period.view.MenstrualPieChart.EntryData");
        return (EntryData) data;
    }

    public final Period k(Cycle cycle) {
        List<Period> listE = cycle.e();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE) {
            if (((Period) obj).getCloseStatus() == PeriodCloseStatus.PREDICT) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        ((Period) CollectionsKt.first((List) arrayList)).l(cycle.getStartDate());
        return (Period) CollectionsKt.first((List) arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(int highLightIndex) {
        if (highLightIndex == this.lastHighlightIndex) {
            return;
        }
        IPieDataSet dataSetByIndex = ((PieData) getData()).getDataSetByIndex(0);
        PieEntry entryForIndex = dataSetByIndex.getEntryForIndex(this.lastHighlightIndex);
        Object data = entryForIndex.getData();
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.menstrual_period.view.MenstrualPieChart.EntryData");
        EntryData entryData = (EntryData) data;
        if (this.cycle == null) {
            return;
        }
        CycleDataHandler cycleDataHandler = getCycleDataHandler();
        Cycle cycle = this.cycle;
        Intrinsics.checkNotNull(cycle);
        entryForIndex.setIcon(g(cycleDataHandler.v(cycle, entryData.getDate())));
        PieEntry entryForIndex2 = dataSetByIndex.getEntryForIndex(highLightIndex);
        Object data2 = entryForIndex2.getData();
        Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.heytap.health.menstrual_period.view.MenstrualPieChart.EntryData");
        EntryData entryData2 = (EntryData) data2;
        CycleDataHandler cycleDataHandler2 = getCycleDataHandler();
        Cycle cycle2 = this.cycle;
        Intrinsics.checkNotNull(cycle2);
        entryForIndex2.setIcon(i(cycleDataHandler2.v(cycle2, entryData2.getDate()), entryData2.getDate()));
        this.lastHighlightIndex = highLightIndex;
        invalidate();
    }

    public final void setCycle(@Nullable Cycle cycle) {
        this.cycle = cycle;
    }

    public final void setMenstrualPieData(@NotNull Cycle cycle) {
        Intrinsics.checkNotNullParameter(cycle, "cycle");
        this.cycle = cycle;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.f()), null, null, new AnonymousClass1(cycle, this, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenstrualPieChart(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.cycleDataHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.c0c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MenstrualPieChart.f();
            }
        });
        getDescription().setEnabled(false);
        getLegend().setEnabled(false);
        setDrawEntryLabels(false);
        setDrawHoleEnabled(true);
        setHighlightPerTapEnabled(true);
        setTouchEnabled(true);
        setRotationEnabled(false);
        setDrawRoundedSlices(false);
        setHoleRadius(72.0f);
        setHoleColor(getContext().getColor(com.heytap.health.base.R$color.lib_base_color_nx_transparence));
        setTransparentCircleRadius(0.0f);
        setExtraLeftOffset(10.0f);
        setExtraRightOffset(10.0f);
        setExtraBottomOffset(10.0f);
        setExtraTopOffset(10.0f);
    }
}
