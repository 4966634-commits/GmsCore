package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.SportLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.ValueFormatter;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.SportYAxisRenderer;
import com.heytap.health.sport.SportChartDataUtils;
import com.heytap.sports.R$color;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.cards.PaceAndHeartCard;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.AdvancedPaceData;
import com.oplus.aiunit.vision.SportChartOriginData;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.nv8;
import com.oplus.aiunit.vision.yyk;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0011\b\u0007\u0018\u0000 i2\u00020\u0001:\u0001jB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\fJ#\u0010\u0015\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u0019\u0010\u0016\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0017J5\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110#2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!H\u0002¢\u0006\u0004\b$\u0010%J)\u0010(\u001a\u0004\u0018\u00010\u001f2\u0006\u0010&\u001a\u00020\r2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!H\u0002¢\u0006\u0004\b(\u0010)J\u001b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\r2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b1\u0010\u0010J#\u00104\u001a\u00020\r2\b\u00102\u001a\u0004\u0018\u00010\r2\b\u00103\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b4\u00105J#\u00106\u001a\u00020\r2\b\u00102\u001a\u0004\u0018\u00010\r2\b\u00103\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b6\u00105J\u000f\u00107\u001a\u00020\nH\u0002¢\u0006\u0004\b7\u0010\u001dJ\u000f\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\b8\u0010\u001dR\u001c\u0010=\u001a\n :*\u0004\u0018\u000109098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001c\u0010B\u001a\b\u0012\u0004\u0012\u00020?0>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020?0>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010AR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001f0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010AR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010AR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010JR\u0016\u0010O\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010JR\u0016\u0010Q\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010JR\u0016\u0010S\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010JR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010VR\u0016\u0010]\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010_\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\\R\u0016\u0010a\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010\\R\u0016\u0010c\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010bR\u0016\u0010e\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010bR\u0016\u0010f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010[R\u0016\u0010g\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010[R\u0014\u0010h\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\\¨\u0006k"}, d2 = {"Lcom/heytap/sports/record/details/cards/PaceAndHeartCard;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "d0", "(Landroid/content/Context;Landroid/view/View;)V", "", "value", UserInfo.SEX_OTHER, "(F)F", "", "e", "()I", "k", "U", "b0", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/mv;", "result", "M", "(Lcom/oplus/aiunit/vision/mv;)V", "a0", "()V", "h0", "Lcom/oplus/aiunit/vision/q5k;", "halfPoint", "", "originHeartRateList", "Lkotlin/Pair;", "P", "(Lcom/oplus/aiunit/vision/q5k;Ljava/util/List;)Lkotlin/Pair;", "totalDistance", "distanceList", "Q", "(FLjava/util/List;)Lcom/oplus/aiunit/vision/q5k;", "", "R", "(Landroid/content/Context;)Ljava/lang/String;", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "lineChart", "S", "(Lcom/heytap/health/core/widget/charts/HealthLineChart;)F", "N", "minValue", "maxValue", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/lang/Float;Ljava/lang/Float;)F", "e0", "f0", "g0", "Lcom/heytap/databaseengine/model/SportMetaData;", "kotlin.jvm.PlatformType", "t", "Lcom/heytap/databaseengine/model/SportMetaData;", "metadata", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "u", "Ljava/util/List;", "heartList", "v", "paceList", "w", "originDistanceList", "x", "Landroid/widget/TextView;", "y", "Landroid/widget/TextView;", "cardExplain", "z", "leftPaceTv", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "rightPaceTv", "B", "leftHeartTv", "C", "rightHeartTv", "Lcom/heytap/health/core/widget/charts/SportLineChart;", "D", "Lcom/heytap/health/core/widget/charts/SportLineChart;", "sportLineChart1", ExifInterface.LONGITUDE_EAST, "sportLineChart2", "", UserInfo.SEX_FEMALE, "J", "firstHalfTime", "G", "firstHalfPace", "H", "secondHalfPace", "I", "firstHalfHeartRate", "L", "secondHalfHeartRate", "heartMiddleY", "paceMiddleY", "duration", ExifInterface.LONGITUDE_WEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaceAndHeartCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaceAndHeartCard.kt\ncom/heytap/sports/record/details/cards/PaceAndHeartCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,595:1\n1869#2,2:596\n1869#2,2:598\n1869#2,2:600\n46#3,4:602\n*S KotlinDebug\n*F\n+ 1 PaceAndHeartCard.kt\ncom/heytap/sports/record/details/cards/PaceAndHeartCard\n*L\n241#1:596,2\n247#1:598,2\n254#1:600,2\n221#1:602,4\n*E\n"})
/* loaded from: classes7.dex */
public final class PaceAndHeartCard extends e0 {
    public static final int X = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public TextView rightPaceTv;

    /* renamed from: B, reason: from kotlin metadata */
    public TextView leftHeartTv;

    /* renamed from: C, reason: from kotlin metadata */
    public TextView rightHeartTv;

    /* renamed from: D, reason: from kotlin metadata */
    public SportLineChart sportLineChart1;

    /* renamed from: E, reason: from kotlin metadata */
    public SportLineChart sportLineChart2;

    /* renamed from: F, reason: from kotlin metadata */
    public long firstHalfTime;

    /* renamed from: G, reason: from kotlin metadata */
    public long firstHalfPace;

    /* renamed from: H, reason: from kotlin metadata */
    public long secondHalfPace;

    /* renamed from: I, reason: from kotlin metadata */
    public int firstHalfHeartRate;

    /* renamed from: L, reason: from kotlin metadata */
    public int secondHalfHeartRate;

    /* renamed from: M, reason: from kotlin metadata */
    public float heartMiddleY;

    /* renamed from: Q, reason: from kotlin metadata */
    public float paceMiddleY;

    /* renamed from: R, reason: from kotlin metadata */
    public final long duration;

    /* renamed from: t, reason: from kotlin metadata */
    public final SportMetaData metadata;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public List<TimeStampedData> heartList;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public List<TimeStampedData> paceList;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final List<SportChartOriginData> originDistanceList;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final List<SportChartOriginData> originHeartRateList;

    /* renamed from: y, reason: from kotlin metadata */
    public TextView cardExplain;

    /* renamed from: z, reason: from kotlin metadata */
    public TextView leftPaceTv;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 PaceAndHeartCard.kt\ncom/heytap/sports/record/details/cards/PaceAndHeartCard\n*L\n1#1,48:1\n222#2,2:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public b(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("PaceAndHeartCard", "lifecycleScope exception:" + exception.getMessage());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public PaceAndHeartCard(@NotNull OneTimeSport oneTimeSport) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(oneTimeSport.getMetaData(), SportMetaData.class);
        this.metadata = sportMetaData;
        this.heartList = new ArrayList();
        this.paceList = new ArrayList();
        this.originDistanceList = new ArrayList();
        this.originHeartRateList = new ArrayList();
        this.duration = sportMetaData.getTotalTime();
    }

    private final float O(float value) {
        return Math.min(Math.max(value, 40.0f), 220.0f);
    }

    public static final String V(int i, double d) {
        return yyk.p((long) (d * (-1)));
    }

    public static final String W(Entry value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.getData() == null || !(value.getData() instanceof TimeStampedData)) {
            return null;
        }
        Object data = value.getData();
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
        return c3d.h((int) ((TimeStampedData) data).getY());
    }

    public static final String X(int i, double d) {
        return c3d.h((int) d);
    }

    public static final String Y(SportLineChart sportLineChart, Context context, int i, double d) {
        int unit = (int) ((d * sportLineChart.getXAxisTimeUnit().getUnit()) / 60000);
        if (i != 0) {
            return c3d.h(unit);
        }
        return c3d.h(unit) + context.getString(R$string.sports_minute);
    }

    public static final String Z(Entry value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.getData() == null || !(value.getData() instanceof TimeStampedData)) {
            return null;
        }
        Object data = value.getData();
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
        return c3d.h((int) ((TimeStampedData) data).getY());
    }

    public static final Unit c0(PaceAndHeartCard paceAndHeartCard, Context context, AdvancedPaceData advancedPaceData) {
        f2b.o("PaceAndHeartCard", "advancedPaceLiveData:" + advancedPaceData.a().size() + ":" + advancedPaceData.d().size() + ":" + advancedPaceData.c().size() + ":" + advancedPaceData.b().size());
        LifecycleCoroutineScope lifecycleCoroutineScopeT = paceAndHeartCard.t();
        if (lifecycleCoroutineScopeT != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScopeT, fw8.a.c("PaceHrCard").plus(new b(CoroutineExceptionHandler.INSTANCE)), null, new PaceAndHeartCard$initData$1$2(paceAndHeartCard, context, advancedPaceData, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    private final void d0(Context context, View cardView) {
        if (cardView != null) {
            View viewFindViewById = cardView.findViewById(R$id.card_explain);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.cardExplain = (TextView) viewFindViewById;
            View viewFindViewById2 = cardView.findViewById(R$id.avg_pace_and_heart_card_left);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            int i = R$id.card_top_right_tag;
            ((TextView) viewFindViewById2.findViewById(i)).setText(context != null ? context.getString(R$string.sports_data_details_first_half) : null);
            int i2 = R$id.avg_pace_value;
            View viewFindViewById3 = viewFindViewById2.findViewById(i2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.leftPaceTv = (TextView) viewFindViewById3;
            int i3 = R$id.avg_heart_value;
            View viewFindViewById4 = viewFindViewById2.findViewById(i3);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.leftHeartTv = (TextView) viewFindViewById4;
            View viewFindViewById5 = cardView.findViewById(R$id.avg_pace_and_heart_card_right);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            ((TextView) viewFindViewById5.findViewById(i)).setText(context != null ? context.getString(R$string.sports_data_details_second_half) : null);
            View viewFindViewById6 = viewFindViewById5.findViewById(i2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.rightPaceTv = (TextView) viewFindViewById6;
            View viewFindViewById7 = viewFindViewById5.findViewById(i3);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.rightHeartTv = (TextView) viewFindViewById7;
        }
    }

    public final void M(AdvancedPaceData result) {
        long j;
        f2b.o("PaceAndHeartCard", "calculate start!");
        this.heartList.clear();
        this.paceList.clear();
        this.originDistanceList.clear();
        this.originHeartRateList.clear();
        if (!result.a().isEmpty()) {
            for (TimeStampedData timeStampedData : result.a()) {
                timeStampedData.setY(O(timeStampedData.getY()));
                this.heartList.add(timeStampedData);
            }
        }
        if (!result.d().isEmpty()) {
            for (TimeStampedData timeStampedData2 : result.d()) {
                timeStampedData2.setY(N(timeStampedData2.getY()));
                this.paceList.add(timeStampedData2);
            }
        }
        if (!result.b().isEmpty()) {
            this.originDistanceList.addAll(result.b());
        }
        if (!result.c().isEmpty()) {
            for (SportChartOriginData sportChartOriginData : result.c()) {
                sportChartOriginData.f(O(sportChartOriginData.getData()));
                this.originHeartRateList.add(sportChartOriginData);
            }
        }
        long totalTime = this.metadata.getTotalTime();
        int totalDistance = this.metadata.getTotalDistance();
        SportChartOriginData sportChartOriginDataQ = Q(this.metadata.getTotalDistance(), this.originDistanceList);
        double data = sportChartOriginDataQ != null ? sportChartOriginDataQ.getData() : 0.0d;
        if (sportChartOriginDataQ == null) {
            j = 0;
        } else {
            SportChartOriginData sportChartOriginData2 = null;
            j = 0;
            for (SportChartOriginData sportChartOriginData3 : this.originDistanceList) {
                long timestamp = (sportChartOriginData2 == null || sportChartOriginData2.getState() != 0) ? 0L : sportChartOriginData3.getTimestamp() - sportChartOriginData2.getTimestamp();
                if (sportChartOriginData3.getTimestamp() > sportChartOriginDataQ.getTimestamp()) {
                    timestamp = 0;
                }
                j += timestamp;
                sportChartOriginData2 = sportChartOriginData3;
            }
        }
        this.firstHalfTime = j;
        this.firstHalfPace = data == AudioStats.AUDIO_AMPLITUDE_NONE ? 0L : (long) (j / data);
        double d = totalDistance - data;
        this.secondHalfPace = d != AudioStats.AUDIO_AMPLITUDE_NONE ? (long) ((totalTime - j) / d) : 0L;
        Pair<Integer, Integer> pairP = P(sportChartOriginDataQ, this.originHeartRateList);
        this.firstHalfHeartRate = pairP.getFirst().intValue();
        this.secondHalfHeartRate = pairP.getSecond().intValue();
        f2b.o("PaceAndHeartCard", "calculate end!");
    }

    public final float N(float value) {
        return value < 0.0f ? nv8.a(((long) value) * (-1)) * (-1.0f) : nv8.a((long) value);
    }

    public final Pair<Integer, Integer> P(SportChartOriginData halfPoint, List<SportChartOriginData> originHeartRateList) {
        List<SportChartOriginData> list = originHeartRateList;
        if (list == null || list.isEmpty()) {
            return TuplesKt.to(0, 0);
        }
        if (halfPoint == null) {
            f2b.o("PaceAndHeartCard", "no found half timestamp");
            return TuplesKt.to(0, 0);
        }
        int size = list.size();
        int i = 0;
        int i2 = 0;
        float data = 0.0f;
        float data2 = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            if (originHeartRateList.get(i3).getState() != 1 && originHeartRateList.get(i3).getData() > 0.0f) {
                if (originHeartRateList.get(i3).getTimestamp() <= halfPoint.getTimestamp()) {
                    data += originHeartRateList.get(i3).getData();
                    i++;
                } else {
                    data2 += originHeartRateList.get(i3).getData();
                    i2++;
                }
            }
        }
        return TuplesKt.to(Integer.valueOf(i != 0 ? (int) (data / i) : 0), Integer.valueOf(i2 != 0 ? (int) (data2 / i2) : 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SportChartOriginData Q(float totalDistance, List<SportChartOriginData> distanceList) {
        SportChartOriginData sportChartOriginData;
        SportChartOriginData sportChartOriginData2;
        List<SportChartOriginData> list = distanceList;
        List<SportChartOriginData> list2 = list;
        SportChartOriginData sportChartOriginData3 = null;
        if (list2 != null && !list2.isEmpty()) {
            int size = list.size() / 2;
            float f = totalDistance / 2;
            SportChartOriginData sportChartOriginData4 = list.get(size);
            if (f == sportChartOriginData4.getData()) {
                f2b.o("PaceAndHeartCard", "half distance index == size(" + list.size() + ")/2");
                return sportChartOriginData4;
            }
            String str = " sta=";
            float f2 = Float.MAX_VALUE;
            if (f > sportChartOriginData4.getData()) {
                int size2 = list.size();
                while (true) {
                    if (size >= size2) {
                        sportChartOriginData = sportChartOriginData3;
                        break;
                    }
                    SportChartOriginData sportChartOriginData5 = list.get(size);
                    float fAbs = Math.abs(f - sportChartOriginData5.getData());
                    int size3 = list.size();
                    String str2 = str;
                    long timestamp = sportChartOriginData5.getTimestamp();
                    int state = sportChartOriginData5.getState();
                    sportChartOriginData = sportChartOriginData3;
                    StringBuilder sb = new StringBuilder();
                    float f3 = f;
                    sb.append("halfDis++ i:");
                    sb.append(size);
                    sb.append("/");
                    sb.append(size3);
                    sb.append(" t=");
                    sb.append(timestamp);
                    sb.append(" diff=");
                    sb.append(fAbs);
                    sb.append(str2);
                    sb.append(state);
                    f2b.o("PaceAndHeartCard", sb.toString());
                    if (sportChartOriginData5.getState() != 0) {
                        sportChartOriginData3 = sportChartOriginData;
                    } else {
                        if (fAbs == 0.0f) {
                            sportChartOriginData2 = sportChartOriginData5;
                            break;
                        }
                        if (f2 < fAbs) {
                            break;
                        }
                        if (f2 > fAbs) {
                            sportChartOriginData3 = sportChartOriginData5;
                            f2 = fAbs;
                        }
                    }
                    size++;
                    str = str2;
                    f = f3;
                }
                sportChartOriginData2 = sportChartOriginData;
                f2b.o("PaceAndHeartCard", "halfDis++ tempTimestamp=" + sportChartOriginData2 + " tempMin=" + f2);
                return sportChartOriginData2;
            }
            int i = size - 1;
            while (true) {
                if (-1 >= i) {
                    break;
                }
                SportChartOriginData sportChartOriginData6 = list.get(i);
                float fAbs2 = Math.abs(sportChartOriginData6.getData() - f);
                f2b.o("PaceAndHeartCard", "halfDis-- i:" + i + "/" + list.size() + "  t=" + sportChartOriginData6.getTimestamp() + " diff=" + fAbs2 + " sta=" + sportChartOriginData6.getState());
                if (sportChartOriginData6.getState() == 0) {
                    if (fAbs2 == 0.0f) {
                        sportChartOriginData3 = sportChartOriginData6;
                        break;
                    }
                    if (f2 < fAbs2) {
                        break;
                    }
                    if (f2 > fAbs2) {
                        sportChartOriginData3 = sportChartOriginData6;
                        f2 = fAbs2;
                    }
                }
                i--;
                list = distanceList;
            }
            f2b.o("PaceAndHeartCard", "halfDis-- tempTimestamp=" + sportChartOriginData3 + " tempMin=" + f2);
        }
        return sportChartOriginData3;
    }

    public final String R(Context context) {
        SportMetaData sportMetaData = this.metadata;
        boolean z = ((float) ((sportMetaData != null ? sportMetaData.getTotalClimb() : 0) / this.metadata.getTotalDistance())) <= 0.035f;
        boolean z2 = Math.abs(this.secondHalfPace - this.firstHalfPace) > 7;
        boolean z3 = Math.abs(this.secondHalfPace - this.firstHalfPace) <= 7;
        f2b.o("PaceAndHeartCard", "basicC: " + z + " subjoinC:" + z2 + " subjoinT:" + z3);
        if (z) {
            if (z3) {
                if (this.secondHalfHeartRate - this.firstHalfHeartRate < 5 || context == null) {
                    return null;
                }
                return context.getString(R$string.sports_data_details_pace_and_heart_explain2);
            }
            if (z2) {
                if (this.secondHalfPace > this.firstHalfPace) {
                    if (context != null) {
                        return context.getString(R$string.sports_data_details_pace_and_heart_explain1);
                    }
                    return null;
                }
                if (context != null) {
                    return context.getString(R$string.sports_data_details_pace_and_heart_explain3);
                }
            }
        }
        return null;
    }

    public final float S(HealthLineChart lineChart) {
        return (float) (this.duration / lineChart.getXAxisTimeUnit().getUnit());
    }

    public final float T(Float minValue, Float maxValue) {
        if (minValue != null) {
            return 40.0f;
        }
        if (maxValue == null) {
            return 0.0f;
        }
        float fFloatValue = maxValue.floatValue();
        if (fFloatValue > 200.0f) {
            return 220.0f;
        }
        if (fFloatValue > 160.0f) {
            return 200.0f;
        }
        return fFloatValue > 100.0f ? 160.0f : 100.0f;
    }

    public final void U(final Context context, View cardView) {
        if (cardView == null || context == null) {
            return;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) cardView.findViewById(R$id.pace_and_heart_chart);
        View viewFindViewById = constraintLayout.findViewById(R$id.sportLineChart1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.sportLineChart1 = (SportLineChart) viewFindViewById;
        View viewFindViewById2 = constraintLayout.findViewById(R$id.sportLineChart2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.sportLineChart2 = (SportLineChart) viewFindViewById2;
        a0();
        SportLineChart sportLineChart = this.sportLineChart1;
        if (sportLineChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sportLineChart1");
            sportLineChart = null;
        }
        sportLineChart.setYAxisLabelCount(1);
        sportLineChart.setShowYAxisStartLine(true);
        sportLineChart.setFillDrawable(null);
        int i = R$color.sports_avg_pace_line_color;
        sportLineChart.setLineColor(ContextCompat.getColor(context, i));
        sportLineChart.setLimitLineColor(ContextCompat.getColor(context, i));
        int i2 = R$color.sports_base_colorWhite;
        sportLineChart.setLimitLineTextColor(ContextCompat.getColor(context, i2));
        sportLineChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.a2e
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i3, double d) {
                return PaceAndHeartCard.V(i3, d);
            }
        });
        TimeUnit timeUnit = TimeUnit.SECOND;
        sportLineChart.setXAxisTimeUnit(timeUnit);
        sportLineChart.setValueMarkerFormatter(new ValueFormatter() { // from class: com.oplus.aiunit.vision.b2e
            @Override // com.heytap.health.core.widget.charts.formatter.ValueFormatter
            public final String getFormattedValue(Object obj) {
                return PaceAndHeartCard.W((Entry) obj);
            }
        });
        sportLineChart.getXAxis().setAxisMinimum(0.0f);
        sportLineChart.getXAxis().setAxisMaximum(S(sportLineChart));
        XAxis xAxis = sportLineChart.getXAxis();
        if (xAxis != null) {
            xAxis.setGranularity(300.0f);
        }
        sportLineChart.getXAxis().setDrawLabels(false);
        sportLineChart.setLimitLineWidth(2.0f);
        sportLineChart.customOffsetsEnabled(true, true, true, true);
        sportLineChart.setOffsets(34.0f, 0.0f, 42.0f, 0.0f);
        BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.END;
        sportLineChart.setGridLineStartPos(linePosition, 0.0f);
        sportLineChart.setGridLineEndPos(linePosition, 0.0f);
        SportYAxisRenderer.LimitClippingRectRange limitClippingRectRange = SportYAxisRenderer.LimitClippingRectRange.FOLLOW_GRID_LINE;
        sportLineChart.setLimitClippingRectRange(limitClippingRectRange);
        sportLineChart.setUseDefaultLabelPosition();
        sportLineChart.getAxisRight().setYOffset(10.0f);
        sportLineChart.getAxisRight().setXOffset(15.0f);
        final SportLineChart sportLineChart2 = this.sportLineChart2;
        if (sportLineChart2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sportLineChart2");
            sportLineChart2 = null;
        }
        sportLineChart2.setYAxisLabelCount(1);
        sportLineChart2.setShowYAxisStartLine(true);
        sportLineChart2.getXAxis().setAvoidFirstLastClipping(false);
        sportLineChart2.setFillDrawable(null);
        int i3 = R$color.sports_chart_in_mask_color;
        sportLineChart2.setLineColor(ContextCompat.getColor(context, i3));
        sportLineChart2.setLimitLineColor(ContextCompat.getColor(context, i3));
        sportLineChart2.setLimitLineTextColor(ContextCompat.getColor(context, i2));
        sportLineChart2.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.c2e
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i4, double d) {
                return PaceAndHeartCard.X(i4, d);
            }
        });
        sportLineChart2.setXAxisTimeUnit(timeUnit);
        sportLineChart2.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.d2e
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i4, double d) {
                return PaceAndHeartCard.Y(sportLineChart2, context, i4, d);
            }
        });
        sportLineChart2.setValueMarkerFormatter(new ValueFormatter() { // from class: com.oplus.aiunit.vision.e2e
            @Override // com.heytap.health.core.widget.charts.formatter.ValueFormatter
            public final String getFormattedValue(Object obj) {
                return PaceAndHeartCard.Z((Entry) obj);
            }
        });
        sportLineChart2.getXAxis().setAxisMinimum(0.0f);
        sportLineChart2.getXAxis().setAxisMaximum(S(sportLineChart2));
        XAxis xAxis2 = sportLineChart2.getXAxis();
        if (xAxis2 != null) {
            xAxis2.setGranularity(300.0f);
        }
        sportLineChart2.getXAxis().setDrawLabels(true);
        sportLineChart2.setLimitLineWidth(2.0f);
        sportLineChart2.customOffsetsEnabled(true, true, true, false);
        sportLineChart2.setOffsets(34.0f, 0.0f, 42.0f, 0.0f);
        sportLineChart2.setGridLineStartPos(linePosition, 0.0f);
        sportLineChart2.setGridLineEndPos(linePosition, 0.0f);
        sportLineChart2.setLimitClippingRectRange(limitClippingRectRange);
        sportLineChart2.setUseDefaultLabelPosition();
        sportLineChart2.getAxisRight().setEnabled(false);
        sportLineChart2.getAxisLeft().setEnabled(true);
        sportLineChart2.getAxisLeft().setYOffset(10.0f);
        sportLineChart2.getAxisLeft().setXOffset(15.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a0() {
        float f;
        SportLineChart sportLineChart;
        SportLineChart sportLineChart2;
        SportLineChart sportLineChart3;
        g0();
        f0();
        SportLineChart sportLineChart4 = this.sportLineChart1;
        if (sportLineChart4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sportLineChart1");
            sportLineChart4 = null;
        }
        sportLineChart4.getAxisRight().removeAllLimitLines();
        SportLineChart sportLineChart5 = this.sportLineChart1;
        if (sportLineChart5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sportLineChart1");
            sportLineChart5 = null;
        }
        sportLineChart5.getAxisLeft().removeAllLimitLines();
        if (this.firstHalfTime != 0) {
            SportLineChart sportLineChart6 = this.sportLineChart1;
            if (sportLineChart6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart1");
                sportLineChart3 = null;
            } else {
                sportLineChart3 = sportLineChart6;
            }
            long j = this.firstHalfPace;
            String strP = yyk.p(j);
            Intrinsics.checkNotNullExpressionValue(strP, "transformPace(...)");
            long j2 = this.secondHalfPace;
            String strP2 = yyk.p(j2);
            Intrinsics.checkNotNullExpressionValue(strP2, "transformPace(...)");
            sportLineChart3.setYAxisLimitLine(j * (-1.0f), strP, j2 * (-1.0f), strP2, this.firstHalfTime);
        }
        if (this.paceList.isEmpty()) {
            SportLineChart sportLineChart7 = this.sportLineChart1;
            if (sportLineChart7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart1");
                sportLineChart7 = null;
            }
            sportLineChart7.setData(CollectionsKt.listOf(new TimeStampedData(0L, 0.0f)));
        } else {
            SportLineChart sportLineChart8 = this.sportLineChart1;
            if (sportLineChart8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart1");
                sportLineChart8 = null;
            }
            sportLineChart8.setData(this.paceList);
            SportLineChart sportLineChart9 = this.sportLineChart1;
            if (sportLineChart9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart1");
                sportLineChart9 = null;
            }
            XAxis xAxis = sportLineChart9.getXAxis();
            SportChartDataUtils sportChartDataUtils = SportChartDataUtils.a;
            xAxis.setGranularity(sportChartDataUtils.u(this.duration) * 60.0f);
            SportLineChart sportLineChart10 = this.sportLineChart1;
            if (sportLineChart10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart1");
                sportLineChart10 = null;
            }
            sportLineChart10.setXCutInterval(sportChartDataUtils.i(this.paceList));
        }
        SportLineChart sportLineChart11 = this.sportLineChart1;
        if (sportLineChart11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sportLineChart1");
            sportLineChart11 = null;
        }
        T dataSetByIndex = ((LineData) sportLineChart11.getData()).getDataSetByIndex(0);
        Intrinsics.checkNotNull(dataSetByIndex, "null cannot be cast to non-null type com.github.mikephil.charting.data.LineDataSet");
        LineDataSet lineDataSet = (LineDataSet) dataSetByIndex;
        lineDataSet.setDrawCircles(false);
        LineDataSet.Mode mode = LineDataSet.Mode.LINEAR;
        lineDataSet.setMode(mode);
        lineDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        lineDataSet.setDrawFilled(false);
        SportLineChart sportLineChart12 = this.sportLineChart2;
        if (sportLineChart12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sportLineChart2");
            sportLineChart12 = null;
        }
        sportLineChart12.getAxisRight().removeAllLimitLines();
        SportLineChart sportLineChart13 = this.sportLineChart2;
        if (sportLineChart13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sportLineChart2");
            sportLineChart13 = null;
        }
        sportLineChart13.getAxisLeft().removeAllLimitLines();
        if (this.firstHalfTime != 0) {
            SportLineChart sportLineChart14 = this.sportLineChart2;
            if (sportLineChart14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart2");
                sportLineChart2 = null;
            } else {
                sportLineChart2 = sportLineChart14;
            }
            int i = this.firstHalfHeartRate;
            float f2 = i;
            String strValueOf = String.valueOf(i);
            int i2 = this.secondHalfHeartRate;
            f = 60.0f;
            sportLineChart2.setYAxisLimitLine(f2, strValueOf, i2, String.valueOf(i2), this.firstHalfTime);
        } else {
            f = 60.0f;
        }
        if (this.heartList.isEmpty()) {
            SportLineChart sportLineChart15 = this.sportLineChart2;
            if (sportLineChart15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart2");
                sportLineChart15 = null;
            }
            sportLineChart15.setData(CollectionsKt.listOf(new TimeStampedData(0L, 0.0f)));
        } else {
            SportLineChart sportLineChart16 = this.sportLineChart2;
            if (sportLineChart16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart2");
                sportLineChart16 = null;
            }
            sportLineChart16.setData(this.heartList);
            SportLineChart sportLineChart17 = this.sportLineChart2;
            if (sportLineChart17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart2");
                sportLineChart17 = null;
            }
            XAxis xAxis2 = sportLineChart17.getXAxis();
            SportChartDataUtils sportChartDataUtils2 = SportChartDataUtils.a;
            xAxis2.setGranularity(sportChartDataUtils2.u(this.duration) * f);
            SportLineChart sportLineChart18 = this.sportLineChart2;
            if (sportLineChart18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart2");
                sportLineChart18 = null;
            }
            sportLineChart18.setXCutInterval(sportChartDataUtils2.i(this.heartList));
        }
        SportLineChart sportLineChart19 = this.sportLineChart2;
        if (sportLineChart19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sportLineChart2");
            sportLineChart = null;
        } else {
            sportLineChart = sportLineChart19;
        }
        T dataSetByIndex2 = ((LineData) sportLineChart.getData()).getDataSetByIndex(0);
        Intrinsics.checkNotNull(dataSetByIndex2, "null cannot be cast to non-null type com.github.mikephil.charting.data.LineDataSet");
        LineDataSet lineDataSet2 = (LineDataSet) dataSetByIndex2;
        lineDataSet2.setDrawCircles(false);
        lineDataSet2.setMode(mode);
        lineDataSet2.setAxisDependency(YAxis.AxisDependency.LEFT);
        lineDataSet2.setDrawFilled(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b0(final Context context) {
        SportChartDataViewModel viewModel;
        MutableLiveData<AdvancedPaceData> mutableLiveDataD;
        if (context == 0) {
            return;
        }
        LifecycleOwner lifecycleOwner = context instanceof LifecycleOwner ? (LifecycleOwner) context : null;
        if (lifecycleOwner == null || (viewModel = getViewModel()) == null || (mutableLiveDataD = viewModel.D()) == null) {
            return;
        }
        mutableLiveDataD.observe(lifecycleOwner, new c(new Function1() { // from class: com.oplus.aiunit.vision.z1e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PaceAndHeartCard.c0(this.i, context, (AdvancedPaceData) obj);
            }
        }));
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.sports_activity_record_pace_heart_card;
    }

    public final float e0(Float minValue, Float maxValue) {
        float fFloatValue;
        if (minValue != null) {
            fFloatValue = (float) Math.floor(minValue.floatValue() / 60);
        } else {
            if (maxValue == null) {
                return 0.0f;
            }
            fFloatValue = maxValue.floatValue() / 60;
        }
        return ((int) fFloatValue) * 60.0f;
    }

    public final void f0() {
        float fT;
        float fT2;
        int size = this.heartList.size();
        float fO = Float.MAX_VALUE;
        float y = -3.4028235E38f;
        for (int i = 0; i < size; i++) {
            if (this.heartList.get(i).getY() > y) {
                y = this.heartList.get(i).getY();
            }
            if (this.heartList.get(i).getY() < fO) {
                fO = this.heartList.get(i).getY();
            }
        }
        if (y == -3.4028235E38f) {
            y = 100.0f;
        }
        if (fO == Float.MAX_VALUE) {
            fO = O(0.0f);
        }
        if (y == fO) {
            float f = 10;
            float f2 = y + f;
            fT = T(null, Float.valueOf(f2));
            float f3 = fO - f;
            fT2 = T(Float.valueOf(f3), null);
            SportLineChart sportLineChart = this.sportLineChart2;
            if (sportLineChart == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart2");
                sportLineChart = null;
            }
            sportLineChart.setYAxisMaximum(T(null, Float.valueOf(f2)));
            SportLineChart sportLineChart2 = this.sportLineChart2;
            if (sportLineChart2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart2");
                sportLineChart2 = null;
            }
            sportLineChart2.setYAxisMinimum(T(Float.valueOf(f3), null));
        } else {
            fT = T(null, Float.valueOf(y));
            fT2 = T(Float.valueOf(fO), null);
            SportLineChart sportLineChart3 = this.sportLineChart2;
            if (sportLineChart3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart2");
                sportLineChart3 = null;
            }
            sportLineChart3.setYAxisMaximum(T(null, Float.valueOf(y)));
            SportLineChart sportLineChart4 = this.sportLineChart2;
            if (sportLineChart4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart2");
                sportLineChart4 = null;
            }
            sportLineChart4.setYAxisMinimum(T(Float.valueOf(fO), null));
        }
        this.heartMiddleY = ((fT - fT2) / 2) + fT2;
    }

    public final void g0() {
        float fE0;
        float fE02;
        int size = this.paceList.size();
        float fN = Float.MAX_VALUE;
        float fN2 = -3.4028235E38f;
        for (int i = 0; i < size; i++) {
            if (this.paceList.get(i).getY() > fN2) {
                fN2 = this.paceList.get(i).getY();
            }
            if (this.paceList.get(i).getY() < fN) {
                fN = this.paceList.get(i).getY();
            }
        }
        if (fN2 == -3.4028235E38f) {
            fN2 = N(100.0f);
        }
        if (fN == Float.MAX_VALUE) {
            fN = N(0.0f);
        }
        SportLineChart sportLineChart = null;
        if (fN2 == fN) {
            float f = 10;
            fE0 = e0(null, Float.valueOf(fN2 + f));
            fE02 = e0(Float.valueOf(fN - f), null);
            SportLineChart sportLineChart2 = this.sportLineChart1;
            if (sportLineChart2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart1");
                sportLineChart2 = null;
            }
            sportLineChart2.setYAxisMaximum(fE0);
            SportLineChart sportLineChart3 = this.sportLineChart1;
            if (sportLineChart3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart1");
            } else {
                sportLineChart = sportLineChart3;
            }
            sportLineChart.setYAxisMinimum(fE02);
        } else {
            fE0 = e0(null, Float.valueOf(fN2));
            fE02 = e0(Float.valueOf(fN), null);
            SportLineChart sportLineChart4 = this.sportLineChart1;
            if (sportLineChart4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart1");
                sportLineChart4 = null;
            }
            sportLineChart4.setYAxisMaximum(fE0);
            SportLineChart sportLineChart5 = this.sportLineChart1;
            if (sportLineChart5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sportLineChart1");
            } else {
                sportLineChart = sportLineChart5;
            }
            sportLineChart.setYAxisMinimum(fE02);
        }
        this.paceMiddleY = ((fE0 - fE02) / 2) + fE02;
    }

    public final void h0(Context context) {
        f2b.o("PaceAndHeartCard", "firstHalfTime:" + this.firstHalfTime + " paceList.size:" + this.paceList.size() + " heartList.size:" + this.heartList.size());
        if (this.firstHalfTime == 0 || this.paceList.isEmpty() || this.heartList.isEmpty()) {
            l(false);
            return;
        }
        a0();
        String strR = R(context);
        TextView textView = null;
        f2b.o("PaceAndHeartCard", "explain.length:" + (strR != null ? Integer.valueOf(strR.length()) : null));
        if (strR == null) {
            TextView textView2 = this.cardExplain;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardExplain");
                textView2 = null;
            }
            textView2.setVisibility(8);
        } else {
            TextView textView3 = this.cardExplain;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardExplain");
                textView3 = null;
            }
            textView3.setVisibility(0);
            TextView textView4 = this.cardExplain;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardExplain");
                textView4 = null;
            }
            textView4.setText(strR);
        }
        TextView textView5 = this.leftPaceTv;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftPaceTv");
            textView5 = null;
        }
        textView5.setText(yyk.p(this.firstHalfPace));
        TextView textView6 = this.rightPaceTv;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightPaceTv");
            textView6 = null;
        }
        textView6.setText(yyk.p(this.secondHalfPace));
        TextView textView7 = this.leftHeartTv;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftHeartTv");
            textView7 = null;
        }
        textView7.setText(String.valueOf(this.firstHalfHeartRate));
        TextView textView8 = this.rightHeartTv;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightHeartTv");
        } else {
            textView = textView8;
        }
        textView.setText(String.valueOf(this.secondHalfHeartRate));
        l(true);
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
        l(false);
        d0(context, cardView);
        U(context, cardView);
        b0(context);
    }
}
