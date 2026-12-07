package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.view.MotionEvent;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.utils.MPPointD;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.step.detail.bean.StepChartType;
import com.heytap.health.step.detail.listener.SportBarChartTouchListener;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag;
import com.heytap.sporthealth.blib.Consistents;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\u0018\u0000 >2\u00020\u0001:\u0001QB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0007J\u001d\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017JQ\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2*\u0010\u001e\u001a&\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00120\u001c¢\u0006\u0004\b\u001f\u0010 JQ\u0010!\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2*\u0010\u001e\u001a&\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00120\u001c¢\u0006\u0004\b!\u0010 JQ\u0010\"\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2*\u0010\u001e\u001a&\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00120\u001c¢\u0006\u0004\b\"\u0010 J\u001d\u0010%\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b¢\u0006\u0004\b%\u0010\u000fJ%\u0010(\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b(\u0010)J\u001d\u0010.\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u001d\u00100\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b¢\u0006\u0004\b0\u00101Jg\u00107\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102$\u0010\u001e\u001a \u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0012022\u0018\u00104\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0012032\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u000105¢\u0006\u0004\b7\u00108J!\u0010;\u001a\u00020\u00122\b\u00109\u001a\u0004\u0018\u00010\b2\b\u0010:\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\u00020\u00122\u0006\u0010=\u001a\u00020*¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\u0012¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u0012¢\u0006\u0004\bB\u0010AJ\r\u0010C\u001a\u00020\u0012¢\u0006\u0004\bC\u0010AJ\r\u0010D\u001a\u00020\u0012¢\u0006\u0004\bD\u0010AJ_\u0010E\u001a\u00020\u00122$\u0010\u001e\u001a \u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0012022\u0018\u00104\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0012032\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u000105¢\u0006\u0004\bE\u0010FJ\r\u0010\f\u001a\u00020\u001a¢\u0006\u0004\b\f\u0010GJ!\u0010L\u001a\u00020\u00122\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020J0H¢\u0006\u0004\bL\u0010MJ\u0015\u0010O\u001a\u00020\b2\u0006\u0010N\u001a\u00020\u0018¢\u0006\u0004\bO\u0010PR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\"\u0010a\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010d\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010\\\u001a\u0004\bb\u0010^\"\u0004\bc\u0010`¨\u0006e"}, d2 = {"Lcom/oplus/aiunit/vision/a8l;", "", "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "chart", "Lcom/heytap/health/step/detail/bean/StepChartType;", "chartType", "<init>", "(Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;Lcom/heytap/health/step/detail/bean/StepChartType;)V", "", "yMax", CmcdData.STREAM_TYPE_LIVE, "(F)F", "x", "range", "z", "(FF)F", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag$a;", "chartStat", "", TtmlNode.TAG_P, "(Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag$a;)V", CmcdData.STREAMING_FORMAT_SS, ExifInterface.LONGITUDE_EAST, "(Lcom/heytap/health/step/detail/bean/StepChartType;F)V", "Ljava/time/LocalDate;", "minDate", "", TtmlNode.LEFT, "Lkotlin/Function5;", "", "onChartSlide", "G", "(Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;Ljava/time/LocalDate;ZLkotlin/jvm/functions/Function5;)V", UserInfo.SEX_FEMALE, "H", "xMin", "xMax", "k", "pointX", "pointY", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(FFF)F", "", "index", "Lcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;", "dataSet", CmcdData.OBJECT_TYPE_MANIFEST, "(ILcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;)I", "y", "(FF)Z", "Lkotlin/Function4;", "Lkotlin/Function2;", "onChartSingleTap", "Lkotlin/Function0;", "onLongPressed", "r", "(Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag$a;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "fromX", "toX", "f", "(Ljava/lang/Float;Ljava/lang/Float;)V", "barCount", "e", "(I)V", "d", "()V", "B", "u", "n", "t", "(Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "()Z", "Lkotlin/Function1;", "Lcom/github/mikephil/charting/data/Entry;", "", "initTitleLabel", "w", "(Lkotlin/jvm/functions/Function1;)V", "date", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/time/LocalDate;)F", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "g", "()Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "setChart", "(Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;)V", "b", "Lcom/heytap/health/step/detail/bean/StepChartType;", "getChartType", "()Lcom/heytap/health/step/detail/bean/StepChartType;", "c", "J", "j", "()J", "D", "(J)V", "lastStartTime", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "C", "lastEndTime", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepChartAttrHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepChartAttrHelper.kt\ncom/heytap/health/step/detail/ui/stephistory2/view/StepChartAttrHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,598:1\n1869#2,2:599\n*S KotlinDebug\n*F\n+ 1 StepChartAttrHelper.kt\ncom/heytap/health/step/detail/ui/stephistory2/view/StepChartAttrHelper\n*L\n95#1:599,2\n*E\n"})
/* loaded from: classes11.dex */
public final class a8l {

    @NotNull
    public static final List<Pair<Integer, Float>> f;

    @NotNull
    public static final List<Pair<Integer, Float>> g;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public HealthTimeXBarChart chart;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final StepChartType chartType;

    /* renamed from: c, reason: from kotlin metadata */
    public long lastStartTime;

    /* renamed from: d, reason: from kotlin metadata */
    public long lastEndTime;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StepChartType.values().length];
            try {
                iArr[StepChartType.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StepChartType.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StepChartType.YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/a8l$c", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "Landroid/view/MotionEvent;", "motionEvent", "onChartSingleTapped", "(Landroid/view/MotionEvent;)V", "onChartLongPressed", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends SimpleChartGestureListener {
        public final /* synthetic */ HealthTimeXBarChart a;
        public final /* synthetic */ a8l b;
        public final /* synthetic */ Function4<Float, Float, Long, Long, Unit> c;
        public final /* synthetic */ Function2<Float, Float, Unit> d;
        public final /* synthetic */ Function0<Unit> e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(HealthTimeXBarChart healthTimeXBarChart, a8l a8lVar, Function4<? super Float, ? super Float, ? super Long, ? super Long, Unit> function4, Function2<? super Float, ? super Float, Unit> function2, Function0<Unit> function0) {
            this.a = healthTimeXBarChart;
            this.b = a8lVar;
            this.c = function4;
            this.d = function2;
            this.e = function0;
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartLongPressed(MotionEvent motionEvent) {
            if (!this.b.x()) {
                Function0<Unit> function0 = this.e;
                if (function0 != null) {
                    function0.invoke();
                }
                this.b.getChart().setHighlightPerTapEnabled(true);
                super.onChartLongPressed(motionEvent);
            }
            f2b.o("StepDetailChartAttrHelper", "onLongPressed has invoke");
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartSingleTapped(MotionEvent motionEvent) {
            if (motionEvent != null) {
                this.d.invoke(Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY()));
            }
            super.onChartSingleTapped(motionEvent);
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (state == ChartScrollState.IDLE) {
                float f = 2;
                long jRoundToInt = (long) (MathKt.roundToInt(this.a.getLowestVisibleValueX() + (this.a.getBarWidth() / f) + this.b.getChart().getExtraXAxisSpace()) * this.a.getXAxisTimeUnit().getUnit());
                long jRoundToInt2 = (long) (MathKt.roundToInt((this.a.getHighestVisibleValueX() - (this.a.getBarWidth() / f)) - this.b.getChart().getExtraXAxisSpace()) * this.a.getXAxisTimeUnit().getUnit());
                f2b.o("StepDetailChartAttrHelper", "initChartGestureListener onScrollStateChanged startDate:" + jRoundToInt + "，endTime:" + jRoundToInt2);
                a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
                long jD = companion.d(jRoundToInt);
                long jC = companion.c(jRoundToInt2);
                if (Intrinsics.compare(this.b.getLastStartTime(), jD) == 0 && Intrinsics.compare(this.b.getLastEndTime(), jC) == 0) {
                    return;
                }
                this.c.invoke(Float.valueOf((float) ((this.a.getLowestVisibleValueX() - this.a.getxStart()) + (this.a.getBarWidth() / f) + this.b.getChart().getExtraXAxisSpace())), Float.valueOf((float) (((this.a.getHighestVisibleValueX() - this.a.getxStart()) - (this.a.getBarWidth() / f)) - this.b.getChart().getExtraXAxisSpace())), Long.valueOf(jD), Long.valueOf(jC));
                this.b.D(jD);
                this.b.C(jC);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/a8l$d", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends MarkerViewValueFormatter {
        public final /* synthetic */ Function1<Entry, String> a;
        public final /* synthetic */ Context b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super Entry, String> function1, Context context) {
            this.a = function1;
            this.b = context;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return c3d.h((int) entry.getY()) + this.b.getString(com.heytap.health.step.R$string.step_step_chart_marker_content);
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return this.a.invoke(entry);
        }
    }

    static {
        Pair pair = TuplesKt.to(2, Float.valueOf(150.0f));
        Pair pair2 = TuplesKt.to(2, Float.valueOf(250.0f));
        Pair pair3 = TuplesKt.to(2, Float.valueOf(500.0f));
        Pair pair4 = TuplesKt.to(2, Float.valueOf(750.0f));
        Float fValueOf = Float.valueOf(1000.0f);
        Pair pair5 = TuplesKt.to(2, fValueOf);
        Pair pair6 = TuplesKt.to(3, fValueOf);
        Pair pair7 = TuplesKt.to(3, Float.valueOf(2000.0f));
        Float fValueOf2 = Float.valueOf(3000.0f);
        f = CollectionsKt.listOf((Object[]) new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to(3, fValueOf2), TuplesKt.to(3, Float.valueOf(4000.0f))});
        g = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(2, fValueOf), TuplesKt.to(2, fValueOf2), TuplesKt.to(2, Float.valueOf(5000.0f)), TuplesKt.to(2, Float.valueOf(10000.0f)), TuplesKt.to(2, Float.valueOf(25000.0f)), TuplesKt.to(2, Float.valueOf(50000.0f))});
    }

    public a8l(@NotNull HealthTimeXBarChart chart, @NotNull StepChartType chartType) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(chartType, "chartType");
        this.chart = chart;
        this.chartType = chartType;
        this.lastStartTime = System.currentTimeMillis();
        this.lastEndTime = System.currentTimeMillis();
    }

    public static final String o(int i, double d2) {
        if (d2 < 100000.0d) {
            return c3d.h((int) d2);
        }
        return c3d.h(((int) d2) / 1000) + "k";
    }

    public static final void q(HealthTimeXBarChart healthTimeXBarChart, a8l a8lVar) {
        if (healthTimeXBarChart.getRendererXAxis() instanceof LineCombinedXAxisRenderer) {
            float[] fArr = {0.0f, a8lVar.chart.getWidth() - oth.a(healthTimeXBarChart.getContext(), 34.0f)};
            float[] fArr2 = {0.0f, healthTimeXBarChart.getViewPortHandler().contentRight() + healthTimeXBarChart.getViewPortHandler().offsetRight()};
            XAxisRenderer rendererXAxis = healthTimeXBarChart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis).setGridLinePos(fArr);
            XAxisRenderer rendererXAxis2 = healthTimeXBarChart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis2).setAxisLineStartEndPos(fArr2);
        }
    }

    public static final void v(HealthTimeXBarChart healthTimeXBarChart, a8l a8lVar) {
        if (healthTimeXBarChart.getRendererXAxis() instanceof LineCombinedXAxisRenderer) {
            float[] fArr = {0.0f, a8lVar.chart.getWidth() - oth.a(healthTimeXBarChart.getContext(), 34.0f)};
            float[] fArr2 = {0.0f, healthTimeXBarChart.getViewPortHandler().contentRight() + healthTimeXBarChart.getViewPortHandler().offsetRight()};
            XAxisRenderer rendererXAxis = healthTimeXBarChart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis).setGridLinePos(fArr);
            XAxisRenderer rendererXAxis2 = healthTimeXBarChart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis2).setAxisLineStartEndPos(fArr2);
        }
    }

    public final float A(float pointX, float pointY, float range) {
        MPPointD valuesByTouchPoint = this.chart.getTransformer(YAxis.AxisDependency.RIGHT).getValuesByTouchPoint(pointX, pointY);
        Intrinsics.checkNotNullExpressionValue(valuesByTouchPoint, "getValuesByTouchPoint(...)");
        float fZ = z((float) valuesByTouchPoint.x, range);
        f2b.g("StepDetailChartAttrHelper", "isValidPointInChart, touchPointX:" + valuesByTouchPoint.x + ",validX:" + fZ);
        return fZ;
    }

    public final void B() {
        f2b.o("StepDetailChartAttrHelper", "resetChart:" + this.chartType);
        if (!(this.chart.getAnimator() instanceof CustomChartAnimator)) {
            this.chart.getAnimator().setPhaseY(0.0f);
            return;
        }
        ChartAnimator animator = this.chart.getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.animator.CustomChartAnimator");
        ((CustomChartAnimator) animator).resetChartYAxisToZeroState();
    }

    public final void C(long j) {
        this.lastEndTime = j;
    }

    public final void D(long j) {
        this.lastStartTime = j;
    }

    public final void E(@NotNull StepChartType chartType, float yMax) {
        Intrinsics.checkNotNullParameter(chartType, "chartType");
        f2b.o("StepDetailChartAttrHelper", "setYAxisAttr chartType:" + chartType + ",yMax:" + yMax);
        List<LimitLine> limitLines = this.chart.getAxisRight().getLimitLines();
        float fCoerceAtLeast = RangesKt.coerceAtLeast(yMax, (limitLines == null || limitLines.isEmpty()) ? 0.0f : this.chart.getAxisRight().getLimitLines().get(0).getLimit());
        if (chartType != StepChartType.DAY) {
            double d2 = 1000;
            this.chart.getAxisRight().setAxisMaximum((float) Math.rint(Math.ceil(RangesKt.coerceAtLeast(fCoerceAtLeast / d2, 1.0d)) * d2));
            HealthTimeXBarChart healthTimeXBarChart = this.chart;
            healthTimeXBarChart.setYInterval(healthTimeXBarChart.getAxisRight().getAxisMaximum() / 2);
            this.chart.getAxisRight().setAxisMinimum(0.0f);
            this.chart.notifyDataSetChanged();
            this.chart.invalidate();
            return;
        }
        Iterator<T> it = f.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (fCoerceAtLeast <= ((Number) pair.getFirst()).floatValue() * ((Number) pair.getSecond()).floatValue()) {
                this.chart.setYInterval(((Number) pair.getSecond()).floatValue());
                this.chart.getAxisRight().setAxisMaximum(((Number) pair.getFirst()).floatValue() * ((Number) pair.getSecond()).floatValue());
                this.chart.getAxisRight().setAxisMinimum(0.0f);
                this.chart.notifyDataSetChanged();
                this.chart.invalidate();
                return;
            }
            this.chart.getAxisRight().setAxisMaximum(RangesKt.coerceAtLeast(l(fCoerceAtLeast), fCoerceAtLeast));
            HealthTimeXBarChart healthTimeXBarChart2 = this.chart;
            healthTimeXBarChart2.setYInterval(healthTimeXBarChart2.getAxisRight().getAxisMaximum() / 2);
            this.chart.getAxisRight().setAxisMinimum(0.0f);
            this.chart.notifyDataSetChanged();
            this.chart.invalidate();
        }
    }

    public final void F(@NotNull HealthTimeXBarChart chart, @NotNull LocalDate minDate, boolean left, @NotNull Function5<? super Boolean, ? super Float, ? super Float, ? super Long, ? super Long, Unit> onChartSlide) {
        LocalDate localDateG;
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(minDate, "minDate");
        Intrinsics.checkNotNullParameter(onChartSlide, "onChartSlide");
        if (left) {
            LocalDate localDate = chart.getLowestVisiableDate().toLocalDate();
            Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
            localDateG = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.h(localDate);
        } else {
            LocalDate localDate2 = chart.getLowestVisiableDate().toLocalDate();
            Intrinsics.checkNotNullExpressionValue(localDate2, "toLocalDate(...)");
            localDateG = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.g(localDate2);
        }
        Comparable comparableCoerceAtLeast = RangesKt.coerceAtLeast(localDateG, minDate);
        a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
        LocalDate localDateMinusDays = companion.o().minusDays(30L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        LocalDate localDate3 = (LocalDate) RangesKt.coerceAtMost((LocalDate) comparableCoerceAtLeast, localDateMinusDays);
        LocalDateTime localDateTimeAtStartOfDay = localDate3.atStartOfDay();
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
        long jP = companion.p(localDate3);
        LocalDate localDatePlusDays = localDate3.plusDays(30L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        long jP2 = companion.p(localDatePlusDays);
        float fDate2XAxisOffset = chart.date2XAxisOffset(localDateTimeAtStartOfDay);
        float barWidth = 30 + fDate2XAxisOffset + (chart.getBarWidth() / 2) + chart.getExtraXAxisSpace();
        chart.moveViewToX(fDate2XAxisOffset);
        f(Float.valueOf(fDate2XAxisOffset), Float.valueOf(barWidth));
        onChartSlide.invoke(Boolean.valueOf(left), Float.valueOf(fDate2XAxisOffset), Float.valueOf(barWidth), Long.valueOf(jP), Long.valueOf(jP2));
    }

    public final void G(@NotNull HealthTimeXBarChart chart, @NotNull LocalDate minDate, boolean left, @NotNull Function5<? super Boolean, ? super Float, ? super Float, ? super Long, ? super Long, Unit> onChartSlide) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(minDate, "minDate");
        Intrinsics.checkNotNullParameter(onChartSlide, "onChartSlide");
        LocalDateTime lowestVisiableDate = chart.getLowestVisiableDate();
        Intrinsics.checkNotNullExpressionValue(lowestVisiableDate, "getLowestVisiableDate(...)");
        a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
        LocalDate localDate = lowestVisiableDate.toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        Comparable comparableCoerceAtLeast = RangesKt.coerceAtLeast(companion.m(localDate, left), minDate);
        LocalDate localDateMinusDays = companion.s().minusDays(6L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        LocalDate localDate2 = (LocalDate) RangesKt.coerceAtMost((LocalDate) comparableCoerceAtLeast, localDateMinusDays);
        LocalDateTime localDateTimeAtStartOfDay = localDate2.atStartOfDay();
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
        long jP = companion.p(localDate2);
        LocalDate localDatePlusDays = localDate2.plusDays(6L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        long jP2 = companion.p(localDatePlusDays);
        float fDate2XAxisOffset = chart.date2XAxisOffset(localDateTimeAtStartOfDay);
        float barWidth = 6 + fDate2XAxisOffset + (chart.getBarWidth() / 2) + chart.getExtraXAxisSpace();
        f2b.o("StepDetailChartAttrHelper", "switchToStandardWeek move to startX:" + fDate2XAxisOffset);
        chart.moveViewToX(fDate2XAxisOffset);
        f(Float.valueOf(fDate2XAxisOffset), Float.valueOf(barWidth));
        onChartSlide.invoke(Boolean.valueOf(left), Float.valueOf(fDate2XAxisOffset), Float.valueOf(barWidth), Long.valueOf(jP), Long.valueOf(jP2));
    }

    public final void H(@NotNull HealthTimeXBarChart chart, @NotNull LocalDate minDate, boolean left, @NotNull Function5<? super Boolean, ? super Float, ? super Float, ? super Long, ? super Long, Unit> onChartSlide) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(minDate, "minDate");
        Intrinsics.checkNotNullParameter(onChartSlide, "onChartSlide");
        float f2 = 2;
        LocalDate localDatePlusMonths = minDate.withDayOfMonth(1).plusMonths(MathKt.roundToInt(chart.getLowestVisibleX() + (chart.getBarWidth() / f2)));
        a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
        Intrinsics.checkNotNull(localDatePlusMonths);
        LocalDate localDateU = companion.u(localDatePlusMonths, left);
        if (localDateU.isBefore(minDate)) {
            localDateU = minDate;
        }
        if (localDateU.isAfter(companion.v().withDayOfMonth(1).minusMonths(11L))) {
            localDateU = companion.v().withDayOfMonth(1).minusMonths(11L);
            Intrinsics.checkNotNullExpressionValue(localDateU, "minusMonths(...)");
        }
        float fB = companion.b(minDate, localDateU);
        float barWidth = 11 + fB + (chart.getBarWidth() / f2) + chart.getExtraXAxisSpace();
        long jP = companion.p(localDateU);
        LocalDate localDatePlusMonths2 = localDateU.plusMonths(11L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusMonths2, "plusMonths(...)");
        long jP2 = companion.p(companion.i((LocalDate) RangesKt.coerceAtMost(localDatePlusMonths2, companion.v())));
        chart.moveViewToX((fB - (chart.getBarWidth() / f2)) - chart.getExtraXAxisSpace());
        f(Float.valueOf(fB), Float.valueOf(barWidth));
        onChartSlide.invoke(Boolean.valueOf(left), Float.valueOf(fB), Float.valueOf(barWidth), Long.valueOf(jP), Long.valueOf(jP2));
    }

    public final void d() {
        f2b.c("StepDetailChartAttrHelper", "animate chart.max:" + this.chart.getXAxis().mAxisMaximum + ", lowX:" + this.chart.getLowestVisibleX() + ", highX:" + this.chart.getHighestVisibleX());
        HealthTimeXBarChart healthTimeXBarChart = this.chart;
        healthTimeXBarChart.animateWaveY(Float.valueOf(healthTimeXBarChart.getLowestVisibleX()), Float.valueOf(this.chart.getHighestVisibleX()));
    }

    public final void e(int barCount) {
        this.chart.animateWaveY(barCount);
    }

    public final void f(@Nullable Float fromX, @Nullable Float toX) {
        f2b.o("StepDetailChartAttrHelper", "animateY");
        this.chart.animateWaveY(fromX, toX);
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final HealthTimeXBarChart getChart() {
        return this.chart;
    }

    public final float h(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return this.chart.date2XAxisOffset(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.l(date));
    }

    /* renamed from: i, reason: from getter */
    public final long getLastEndTime() {
        return this.lastEndTime;
    }

    /* renamed from: j, reason: from getter */
    public final long getLastStartTime() {
        return this.lastStartTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float k(float xMin, float xMax) {
        int iRoundToInt = MathKt.roundToInt(xMin);
        int iRoundToInt2 = MathKt.roundToInt(xMax);
        IBarDataSet iBarDataSet = (IBarDataSet) ((BarData) this.chart.getData()).getDataSetByIndex(0);
        if (iRoundToInt > iRoundToInt2) {
            return 0.0f;
        }
        int i = iRoundToInt;
        float fCoerceAtLeast = 0.0f;
        while (true) {
            BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForXValue(i, 0.0f);
            if (barEntry != null && barEntry.getX() >= iRoundToInt && barEntry.getX() <= iRoundToInt2) {
                fCoerceAtLeast = RangesKt.coerceAtLeast(barEntry.getY(), fCoerceAtLeast);
            }
            if (i == iRoundToInt2) {
                return fCoerceAtLeast;
            }
            i++;
        }
    }

    public final float l(float yMax) {
        if (yMax < 100.0f) {
            return yMax;
        }
        String strValueOf = String.valueOf((int) yMax);
        int length = strValueOf.length();
        Intrinsics.checkNotNullExpressionValue(strValueOf.substring(0, 2), "substring(...)");
        return (Integer.parseInt(r4) + 1) * ((float) Math.pow(10.0f, length - 2));
    }

    public final int m(int index, @NotNull IBarDataSet dataSet) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        return RangesKt.coerceAtMost(RangesKt.coerceAtLeast(index, 0), dataSet.getEntryCount() - 1);
    }

    public final void n() {
        this.chart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.x7l
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return a8l.o(i, d2);
            }
        });
    }

    public final void p(StepDetailBaseFrag.ChartStat chartStat) {
        final HealthTimeXBarChart healthTimeXBarChart = this.chart;
        healthTimeXBarChart.customOffsetsEnabled(true, true, true, true);
        healthTimeXBarChart.setOffsets(0.0f, 84.0f, 34.0f, 40.0f);
        healthTimeXBarChart.getAxisRight().setYOffset(10.0f);
        healthTimeXBarChart.getAxisRight().setXOffset(chartStat.getXOffsetInYAxis());
        healthTimeXBarChart.getXAxis().setYOffset(8.0f);
        YAxis axisRight = healthTimeXBarChart.getAxisRight();
        float[] fArr = new float[2];
        for (int i = 0; i < 2; i++) {
            fArr[i] = oth.a(healthTimeXBarChart.getContext(), 3.0f);
        }
        axisRight.setGridDashedLine(new DashPathEffect(fArr, 0.0f));
        XAxis xAxis = healthTimeXBarChart.getXAxis();
        xAxis.setDrawAxisLine(true);
        xAxis.setAxisLineColor(healthTimeXBarChart.getContext().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line));
        float[] fArr2 = new float[2];
        for (int i2 = 0; i2 < 2; i2++) {
            fArr2[i2] = oth.a(healthTimeXBarChart.getContext(), 3.0f);
        }
        xAxis.setAxisLineDashedLine(new DashPathEffect(fArr2, 0.0f));
        xAxis.setAxisLineWidth(0.6f);
        healthTimeXBarChart.setExtraXAxisSpace((1 - chartStat.getBarWidth()) / 2);
        StepChartType chartType = chartStat.getChartType();
        StepChartType stepChartType = StepChartType.MONTH;
        if (chartType == stepChartType) {
            healthTimeXBarChart.setNeedChangeMonthBar(true);
        }
        healthTimeXBarChart.setBarWidth(chartStat.getBarWidth(), healthTimeXBarChart.getContext());
        healthTimeXBarChart.setRadius(2.0f);
        healthTimeXBarChart.enableSkipBarWidthOffset();
        healthTimeXBarChart.setForceGranularity(chartStat.getChartType() != stepChartType);
        healthTimeXBarChart.setXAxisTimeUnit(chartStat.getTimeUnit());
        healthTimeXBarChart.getXAxis().setGranularity(chartStat.getChartType() != stepChartType ? 1.0f : 6.0f);
        healthTimeXBarChart.getXAxis().setLabelCount(chartStat.getXLabelCount(), true);
        healthTimeXBarChart.getAxisRight().setAxisMinimum(0.0f);
        healthTimeXBarChart.getAxisRight().setLabelCount(chartStat.getYLabelCount());
        healthTimeXBarChart.setForceRadiusHalfBarWidth(false);
        healthTimeXBarChart.setUseDefaultLabelPosition(true);
        healthTimeXBarChart.setGridLineEndPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
        healthTimeXBarChart.setGridLineStartPos(BaseYAxisRenderer.LinePosition.CUSTOM_DP, 0.0f);
        s(healthTimeXBarChart, chartStat.getChartType());
        this.chart.setTouchEnabled(false);
        healthTimeXBarChart.notifyDataSetChanged();
        healthTimeXBarChart.post(new Runnable() { // from class: com.oplus.aiunit.vision.y7l
            @Override // java.lang.Runnable
            public final void run() {
                a8l.q(healthTimeXBarChart, this);
            }
        });
    }

    public final void r(@NotNull StepDetailBaseFrag.ChartStat chartStat, @NotNull Function4<? super Float, ? super Float, ? super Long, ? super Long, Unit> onChartSlide, @NotNull Function2<? super Float, ? super Float, Unit> onChartSingleTap, @Nullable Function0<Unit> onLongPressed) {
        Intrinsics.checkNotNullParameter(chartStat, "chartStat");
        Intrinsics.checkNotNullParameter(onChartSlide, "onChartSlide");
        Intrinsics.checkNotNullParameter(onChartSingleTap, "onChartSingleTap");
        HealthTimeXBarChart healthTimeXBarChart = this.chart;
        p(chartStat);
        n();
        Object context = this.chart.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        healthTimeXBarChart.setOnTouchListener((ChartTouchListener) new SportBarChartTouchListener((LifecycleOwner) context, healthTimeXBarChart, healthTimeXBarChart.getViewPortHandler().getMatrixTouch(), 3.0f, chartStat.getChartType()));
        t(onChartSlide, onChartSingleTap, onLongPressed);
    }

    public final void s(HealthTimeXBarChart chart, StepChartType chartType) {
        int i = b.$EnumSwitchMapping$0[chartType.ordinal()];
        if (i == 1) {
            chart.setXAxisMinimum(0.0f);
            chart.setXAxisMaximum(6.0f);
            a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
            LocalDate localDateMinusDays = companion.s().minusDays(6L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            chart.setBarData(CollectionsKt.mutableListOf(new TimeStampedData(companion.p(localDateMinusDays), -1.0f), new TimeStampedData(System.currentTimeMillis(), -1.0f)));
            E(StepChartType.WEEK, 0.0f);
            return;
        }
        if (i == 2) {
            chart.setXAxisMinimum(0.0f);
            chart.setXAxisMaximum(31.0f);
            a.Companion companion2 = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
            WeekPair weekPairG = companion2.g(BaseItemView.CARD_MODE.MONTH);
            chart.setBarData(CollectionsKt.mutableListOf(new TimeStampedData(companion2.p(weekPairG.getStartDate()), -1.0f), new TimeStampedData(companion2.p(weekPairG.getEndDate()), -1.0f)));
            E(StepChartType.MONTH, 0.0f);
            return;
        }
        if (i != 3) {
            return;
        }
        chart.setXAxisMinimum(0.0f);
        chart.setXAxisMaximum(11.0f);
        BarData barData = new BarData();
        BarDataSet barDataSet = new BarDataSet(CollectionsKt.mutableListOf(new BarEntry(0.0f, -1.0f)), "");
        barDataSet.setDrawValues(false);
        barDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        barData.addDataSet(barDataSet);
        chart.setData(barData);
        E(StepChartType.YEAR, 0.0f);
    }

    public final void t(@NotNull Function4<? super Float, ? super Float, ? super Long, ? super Long, Unit> onChartSlide, @NotNull Function2<? super Float, ? super Float, Unit> onChartSingleTap, @Nullable Function0<Unit> onLongPressed) {
        Intrinsics.checkNotNullParameter(onChartSlide, "onChartSlide");
        Intrinsics.checkNotNullParameter(onChartSingleTap, "onChartSingleTap");
        HealthTimeXBarChart healthTimeXBarChart = this.chart;
        healthTimeXBarChart.setOnChartGestureListener(new c(healthTimeXBarChart, this, onChartSlide, onChartSingleTap, onLongPressed));
    }

    public final void u() {
        final HealthTimeXBarChart healthTimeXBarChart = this.chart;
        healthTimeXBarChart.setBarWidth(0.3f);
        healthTimeXBarChart.setXAxisMinimum(-0.35f);
        healthTimeXBarChart.setXAxisMaximum(24.35f);
        healthTimeXBarChart.customOffsetsEnabled(true, true, true, true);
        healthTimeXBarChart.setOffsets(0.0f, 84.0f, 34.0f, 40.0f);
        healthTimeXBarChart.setRadius(2.0f);
        healthTimeXBarChart.getAxisRight().setYOffset(10.0f);
        healthTimeXBarChart.getAxisRight().setXOffset(3.0f);
        healthTimeXBarChart.getXAxis().setYOffset(8.0f);
        XAxis xAxis = healthTimeXBarChart.getXAxis();
        xAxis.setDrawAxisLine(true);
        xAxis.setAxisLineColor(healthTimeXBarChart.getContext().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_grid_line));
        float[] fArr = new float[2];
        for (int i = 0; i < 2; i++) {
            fArr[i] = oth.a(healthTimeXBarChart.getContext(), 3.0f);
        }
        xAxis.setAxisLineDashedLine(new DashPathEffect(fArr, 0.0f));
        xAxis.setAxisLineWidth(0.6f);
        healthTimeXBarChart.enableSkipBarWidthOffset();
        healthTimeXBarChart.highlightValue(null);
        healthTimeXBarChart.setUseDefaultLabelPosition(true);
        YAxis axisRight = healthTimeXBarChart.getAxisRight();
        float[] fArr2 = new float[2];
        for (int i2 = 0; i2 < 2; i2++) {
            fArr2[i2] = oth.a(healthTimeXBarChart.getContext(), 3.0f);
        }
        axisRight.setGridDashedLine(new DashPathEffect(fArr2, 0.0f));
        BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.END;
        healthTimeXBarChart.setGridLineEndPos(linePosition, 0.0f);
        healthTimeXBarChart.setGridLineStartPos(linePosition, 0.0f);
        healthTimeXBarChart.setForceGranularity(true);
        healthTimeXBarChart.getXAxis().setGranularity(0.5f);
        healthTimeXBarChart.setYAxisMinimum(0.0f);
        healthTimeXBarChart.setForceRadiusHalfBarWidth(false);
        healthTimeXBarChart.post(new Runnable() { // from class: com.oplus.aiunit.vision.z7l
            @Override // java.lang.Runnable
            public final void run() {
                a8l.v(healthTimeXBarChart, this);
            }
        });
    }

    public final void w(@NotNull Function1<? super Entry, String> initTitleLabel) {
        Intrinsics.checkNotNullParameter(initTitleLabel, "initTitleLabel");
        Context context = this.chart.getContext();
        CommonMarkerView commonMarkerView = new CommonMarkerView(context, new d(initTitleLabel, context));
        commonMarkerView.setContentColor(-1);
        commonMarkerView.setTitleColor(-1);
        commonMarkerView.setOffsetTop(oth.a(context, 30.0f));
        this.chart.setMarker(commonMarkerView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean x() {
        IBarDataSet iBarDataSet = (IBarDataSet) ((BarData) this.chart.getData()).getDataSetByIndex(0);
        int entryCount = iBarDataSet.getEntryCount();
        for (int i = 0; i < entryCount; i++) {
            if (((BarEntry) iBarDataSet.getEntryForIndex(i)).getY() > 0.0f) {
                f2b.o("StepDetailChartAttrHelper", "not FakeData");
                return false;
            }
        }
        f2b.o("StepDetailChartAttrHelper", "this chart isFakeData");
        return true;
    }

    public final boolean y(float pointX, float pointY) {
        int measuredWidth = this.chart.getMeasuredWidth();
        float f2 = 0;
        float extraTopOffset = this.chart.getExtraTopOffset() + f2 + this.chart.getTopOffset();
        f2b.o("StepDetailChartAttrHelper", "isPointInTopOffsetView:(" + pointX + Consistents.CONTACT_DOS + pointY + "),(" + measuredWidth + Consistents.CONTACT_DOS + extraTopOffset + ")");
        return pointX >= f2 && pointX <= ((float) measuredWidth) && pointY >= f2 && pointY <= extraTopOffset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float z(float x, float range) {
        String str;
        IBarDataSet iBarDataSet = (IBarDataSet) ((BarData) this.chart.getData()).getDataSetByIndex(0);
        BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForXValue(x, 0.0f);
        if (barEntry == null || barEntry.getY() > 0.0f) {
            if (barEntry != null) {
                str = "x:" + barEntry.getX() + ",y:" + barEntry.getY() + ",roundedX:" + x;
            } else {
                str = "entry == null";
            }
            f2b.o("StepDetailChartAttrHelper", "find valid entry:" + str);
            if (barEntry == null || Math.abs(barEntry.getX() - x) > range || barEntry.getY() <= 0.0f) {
                return -1.0f;
            }
            return barEntry.getX();
        }
        int entryIndex = iBarDataSet.getEntryIndex(barEntry);
        if (entryIndex != -1) {
            int i = (int) range;
            Intrinsics.checkNotNull(iBarDataSet);
            int iM = m(entryIndex - i, iBarDataSet);
            int iM2 = m(entryIndex + i, iBarDataSet);
            if (iM <= iM2) {
                while (true) {
                    BarEntry barEntry2 = (BarEntry) iBarDataSet.getEntryForIndex(iM);
                    if (Math.abs(barEntry2.getX() - x) < range && barEntry2.getY() > 0.0f) {
                        f2b.o("StepDetailChartAttrHelper", "find temp entry,x:" + barEntry2.getX() + ",y:" + barEntry2.getY());
                        return barEntry2.getX();
                    }
                    if (iM == iM2) {
                        break;
                    }
                    iM++;
                }
            }
        }
        return -1.0f;
    }
}
