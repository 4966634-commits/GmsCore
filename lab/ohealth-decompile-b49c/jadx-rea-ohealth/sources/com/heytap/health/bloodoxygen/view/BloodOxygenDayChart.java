package com.heytap.health.bloodoxygen.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.bloodoxygen.R$id;
import com.heytap.health.bloodoxygen.R$layout;
import com.heytap.health.bloodoxygen.view.BloodOxygenDayChart;
import com.heytap.health.core.widget.charts.BloodOxCandleChart;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.HeartRateData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.dp1;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oy0;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000b\u0018\u0000 32\u00020\u0001:\u000245B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010!\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b!\u0010\u0005R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001f\u0010*\u001a\u00060&R\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010'\u001a\u0004\b(\u0010)R6\u00102\u001a\b\u0012\u0004\u0012\u00020\t0+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0+8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00066"}, d2 = {"Lcom/heytap/health/bloodoxygen/view/BloodOxygenDayChart;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/oplus/aiunit/vision/dp1;", "getCurrentItemData", "()Lcom/oplus/aiunit/vision/dp1;", "Ljava/time/LocalDate;", "date", "", "e", "(Ljava/time/LocalDate;)Ljava/lang/Integer;", "getCurrentPosition", "()Ljava/lang/Integer;", "", "k", "()V", "j", "f", "position", CmcdData.STREAMING_FORMAT_HLS, "(I)V", "Landroid/view/MotionEvent;", "ev", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "g", "Landroid/view/LayoutInflater;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/view/LayoutInflater;", "layoutInflater", "Lcom/heytap/health/bloodoxygen/view/BloodOxygenDayChart$a;", "Lkotlin/Lazy;", "getChartPageAdapter", "()Lcom/heytap/health/bloodoxygen/view/BloodOxygenDayChart$a;", "chartPageAdapter", "", "list", "Ljava/util/List;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "data", CmcdData.STREAM_TYPE_LIVE, "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodOxygenDayChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodOxygenDayChart.kt\ncom/heytap/health/bloodoxygen/view/BloodOxygenDayChart\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,410:1\n1878#2,3:411\n*S KotlinDebug\n*F\n+ 1 BloodOxygenDayChart.kt\ncom/heytap/health/bloodoxygen/view/BloodOxygenDayChart\n*L\n90#1:411,3\n*E\n"})
/* loaded from: classes8.dex */
public final class BloodOxygenDayChart extends ViewPager {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public LayoutInflater layoutInflater;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy chartPageAdapter;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public List<? extends dp1> data;

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"R3\u0010)\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0#j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b`$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010+R\"\u00100\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010-\u001a\u0004\b.\u0010\u000f\"\u0004\b/\u0010\b¨\u00061"}, d2 = {"Lcom/heytap/health/bloodoxygen/view/BloodOxygenDayChart$a;", "Landroidx/viewpager/widget/PagerAdapter;", "<init>", "(Lcom/heytap/health/bloodoxygen/view/BloodOxygenDayChart;)V", "", "position", "", CmcdData.OBJECT_TYPE_MANIFEST, "(I)V", "j", "g", "Landroid/view/View;", "c", "()Landroid/view/View;", "getCount", "()I", "view", "", "object", "", "isViewFromObject", "(Landroid/view/View;Ljava/lang/Object;)Z", "getItemPosition", "(Ljava/lang/Object;)I", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "instantiateItem", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "destroyItem", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "f", "(I)Landroid/view/View;", "Lcom/heytap/health/core/widget/charts/BloodOxCandleChart;", "b", "(I)Lcom/heytap/health/core/widget/charts/BloodOxCandleChart;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/HashMap;", "d", "()Ljava/util/HashMap;", "mInstantiateViews", "Ljava/util/LinkedList;", "Ljava/util/LinkedList;", "viewCache", "I", "e", CmcdData.STREAM_TYPE_LIVE, "mPosition", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends PagerAdapter {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final HashMap<Integer, View> mInstantiateViews = new HashMap<>();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final LinkedList<View> viewCache = new LinkedList<>();

        /* renamed from: c, reason: from kotlin metadata */
        public int mPosition = -1;

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010!\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001dR\u0017\u0010#\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\"\u0010\u001dR\u0017\u0010&\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001dR\u0017\u0010)\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b'\u0010\u001b\u001a\u0004\b(\u0010\u001dR\u0017\u0010,\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b*\u0010\u001b\u001a\u0004\b+\u0010\u001d¨\u0006-"}, d2 = {"Lcom/heytap/health/bloodoxygen/view/BloodOxygenDayChart$a$a;", "", "Landroid/view/View;", "contentView", "<init>", "(Lcom/heytap/health/bloodoxygen/view/BloodOxygenDayChart$a;Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/dp1;", "itemData", "", "d", "(Lcom/oplus/aiunit/vision/dp1;)V", "", "isMarkerVisible", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Z)V", "", "spo2RangeStr", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)V", "Lcom/heytap/health/core/widget/charts/BloodOxCandleChart;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/core/widget/charts/BloodOxCandleChart;", "getCandleChart", "()Lcom/heytap/health/core/widget/charts/BloodOxCandleChart;", "candleChart", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "getRangeValueText", "()Landroid/widget/TextView;", "rangeValueText", "c", "getRangeValueUnitText", "rangeValueUnitText", "getEmptyValueText", "emptyValueText", "e", "getRangeValueLabelText", "rangeValueLabelText", "f", "getBloodOxygenNormalValue", "bloodOxygenNormalValue", "g", "getBloodOxygenLowValue", "bloodOxygenLowValue", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.bloodoxygen.view.BloodOxygenDayChart$a$a, reason: collision with other inner class name */
        public final class C0328a {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final BloodOxCandleChart candleChart;

            /* renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final TextView rangeValueText;

            /* renamed from: c, reason: from kotlin metadata */
            @NotNull
            public final TextView rangeValueUnitText;

            /* renamed from: d, reason: from kotlin metadata */
            @NotNull
            public final TextView emptyValueText;

            /* renamed from: e, reason: from kotlin metadata */
            @NotNull
            public final TextView rangeValueLabelText;

            /* renamed from: f, reason: from kotlin metadata */
            @NotNull
            public final TextView bloodOxygenNormalValue;

            /* renamed from: g, reason: from kotlin metadata */
            @NotNull
            public final TextView bloodOxygenLowValue;
            public final /* synthetic */ a h;

            @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/bloodoxygen/view/BloodOxygenDayChart$a$a$a", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.bloodoxygen.view.BloodOxygenDayChart$a$a$a, reason: collision with other inner class name */
            public static final class C0329a implements OnChartValueSelectedListener {
                public C0329a() {
                }

                @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
                public void onNothingSelected() {
                    oy0.a("BloodOxygenDayChart", "onNothingSelected");
                    C0328a.this.i(false);
                }

                @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
                public void onValueSelected(Entry e, Highlight h) {
                    int iRoundToInt = MathKt.roundToInt(e != null ? e.getX() : -1.0f);
                    oy0.a("BloodOxygenDayChart", "onValueSelected index=" + iRoundToInt);
                    C0328a.this.i(iRoundToInt >= 0);
                }
            }

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/bloodoxygen/view/BloodOxygenDayChart$a$a$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.bloodoxygen.view.BloodOxygenDayChart$a$a$b */
            public static final class b extends MarkerViewValueFormatter {
                @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
                public String getContentLabel(Entry entry) {
                    if (entry == null || entry.getData() == null) {
                        return null;
                    }
                    Object data = entry.getData();
                    Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.HeartRateData");
                    HeartRateData heartRateData = (HeartRateData) data;
                    return (heartRateData.getMinimum() > 0 || heartRateData.getMaximum() > 0) ? heartRateData.getMinimum() == heartRateData.getMaximum() ? c3d.f(heartRateData.getMinimum()) : c3d.a(heartRateData.getMinimum(), heartRateData.getMaximum()) : "--";
                }

                @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
                public String getTitleLabel(Entry entry) {
                    if (entry == null || entry.getData() == null) {
                        return null;
                    }
                    Object data = entry.getData();
                    Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.HeartRateData");
                    HeartRateData heartRateData = (HeartRateData) data;
                    return op9.d(heartRateData.getTimestamp(), "HH:mm") + "-" + op9.d(heartRateData.getTimestamp() + 3600000, "HH:mm");
                }
            }

            public C0328a(@NotNull a aVar, View contentView) {
                Intrinsics.checkNotNullParameter(contentView, "contentView");
                this.h = aVar;
                View viewFindViewById = contentView.findViewById(R$id.view_blood_oxygen_candle_chart);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.candleChart = (BloodOxCandleChart) viewFindViewById;
                View viewFindViewById2 = contentView.findViewById(R$id.tv_range_value);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.rangeValueText = (TextView) viewFindViewById2;
                View viewFindViewById3 = contentView.findViewById(R$id.tv_range_value_unit);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.rangeValueUnitText = (TextView) viewFindViewById3;
                View viewFindViewById4 = contentView.findViewById(R$id.tv_empty_value);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                this.emptyValueText = (TextView) viewFindViewById4;
                View viewFindViewById5 = contentView.findViewById(R$id.tv_range_label);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                this.rangeValueLabelText = (TextView) viewFindViewById5;
                View viewFindViewById6 = contentView.findViewById(R$id.tv_blood_oxygen_normal_value);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                TextView textView = (TextView) viewFindViewById6;
                this.bloodOxygenNormalValue = textView;
                View viewFindViewById7 = contentView.findViewById(R$id.tv_blood_oxygen_low_value);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
                TextView textView2 = (TextView) viewFindViewById7;
                this.bloodOxygenLowValue = textView2;
                textView.setText("\u202a≥" + c3d.h(90) + "\u202c");
                textView2.setText(c3d.a(70, 89));
            }

            public static final String e(int i, double d) {
                return c3d.h((int) d);
            }

            public static final String f(int i, double d) {
                return c3d.h(i * 6);
            }

            public static final void g(BloodOxygenDayChart bloodOxygenDayChart) {
                bloodOxygenDayChart.getParent().requestDisallowInterceptTouchEvent(false);
            }

            public final void d(@NotNull dp1 itemData) {
                Intrinsics.checkNotNullParameter(itemData, "itemData");
                XAxis xAxis = this.candleChart.getXAxis();
                YAxis axisRight = this.candleChart.getAxisRight();
                this.candleChart.setBarWidth(0.6f);
                this.candleChart.setRadius(2.0f);
                this.candleChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.hp1
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i, double d) {
                        return BloodOxygenDayChart.a.C0328a.e(i, d);
                    }
                });
                axisRight.removeAllLimitLines();
                BloodOxCandleChart bloodOxCandleChart = this.candleChart;
                TimeUnit timeUnit = TimeUnit.HOUR;
                bloodOxCandleChart.setXAxisTimeUnit(timeUnit);
                this.candleChart.setXAxisLabelCount(5);
                xAxis.setLabelCount(5, true);
                this.candleChart.setHighlightPerDragEnabled(false);
                this.candleChart.setHighlightPerTapEnabled(true);
                this.candleChart.setXAxisMinimum(timeUnit.timeStampToUnitDouble(itemData.b()));
                this.candleChart.setXAxisMaximum(timeUnit.timeStampToUnitDouble(itemData.getChartEndTime()));
                this.candleChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.ip1
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i, double d) {
                        return BloodOxygenDayChart.a.C0328a.f(i, d);
                    }
                });
                BloodOxCandleChart bloodOxCandleChart2 = this.candleChart;
                BloodOxCandleChart bloodOxCandleChart3 = this.candleChart;
                Matrix matrixTouch = bloodOxCandleChart3.getViewPortHandler().getMatrixTouch();
                final BloodOxygenDayChart bloodOxygenDayChart = BloodOxygenDayChart.this;
                bloodOxCandleChart2.setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(bloodOxCandleChart3, matrixTouch, 3.0f, new HealthChartInterceptListener() { // from class: com.oplus.aiunit.vision.jp1
                    @Override // com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener
                    public final void onVerticalIntercept() {
                        BloodOxygenDayChart.a.C0328a.g(bloodOxygenDayChart);
                    }
                }));
                this.candleChart.setOnChartValueSelectedListener(new C0329a());
                CommonMarkerView commonMarkerView = new CommonMarkerView(this.candleChart.getContext(), new b());
                commonMarkerView.setOffsetTop(UIUtil.dip(BloodOxygenDayChart.this.getContext(), 20.0f));
                if (itemData.isUndue()) {
                    this.candleChart.getAxisRight().setEnabled(false);
                    this.candleChart.setYAxisLabel(90.0f);
                    h("");
                } else {
                    this.candleChart.getAxisRight().setEnabled(true);
                    this.candleChart.setYAxisLabel(itemData.isEmptyData() ? 90.0f : itemData.g());
                    if (itemData.g() <= 0 || itemData.f() <= 0) {
                        h("");
                    } else {
                        h(c3d.c(itemData.g(), itemData.f()));
                    }
                }
                BloodOxCandleChart bloodOxCandleChart4 = this.candleChart;
                List<HeartRateData> undueDataList = itemData.isUndue() ? itemData.getUndueDataList() : itemData.a();
                Intrinsics.checkNotNull(undueDataList);
                bloodOxCandleChart4.setHeartRateData(undueDataList);
                if (itemData.j()) {
                    this.candleChart.setMarker(commonMarkerView);
                } else {
                    this.candleChart.setMarker(null);
                }
                if (!(this.candleChart.getAnimator() instanceof CustomChartAnimator)) {
                    this.candleChart.getAnimator().setPhaseY(0.0f);
                    return;
                }
                ChartAnimator animator = this.candleChart.getAnimator();
                Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.animator.CustomChartAnimator");
                ((CustomChartAnimator) animator).resetChartYAxisToZeroState();
            }

            public final void h(String spo2RangeStr) {
                if (TextUtils.isEmpty(spo2RangeStr)) {
                    this.emptyValueText.setVisibility(0);
                    this.rangeValueText.setVisibility(8);
                    this.rangeValueUnitText.setVisibility(8);
                } else {
                    this.emptyValueText.setVisibility(8);
                    this.rangeValueText.setVisibility(0);
                    this.rangeValueText.setText(spo2RangeStr);
                    this.rangeValueUnitText.setVisibility(0);
                }
            }

            public final void i(boolean isMarkerVisible) {
                float f = isMarkerVisible ? 0.0f : 1.0f;
                this.rangeValueUnitText.setAlpha(f);
                this.rangeValueText.setAlpha(f);
                this.rangeValueLabelText.setAlpha(f);
                this.emptyValueText.setAlpha(f);
            }
        }

        public a() {
        }

        public static /* synthetic */ void h(a aVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = aVar.mPosition;
            }
            aVar.g(i);
        }

        public static final void i(a aVar, int i) {
            BloodOxCandleChart bloodOxCandleChartB = aVar.b(i);
            if (bloodOxCandleChartB != null) {
                bloodOxCandleChartB.highlightValue((Highlight) null, true);
            }
        }

        public static /* synthetic */ void k(a aVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = aVar.mPosition;
            }
            aVar.j(i);
        }

        public static /* synthetic */ void n(a aVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = aVar.mPosition;
            }
            aVar.m(i);
        }

        public final BloodOxCandleChart b(int position) {
            View viewF = f(position);
            if (viewF != null) {
                return (BloodOxCandleChart) viewF.findViewById(R$id.view_blood_oxygen_candle_chart);
            }
            return null;
        }

        @Nullable
        public final View c() {
            return f(this.mPosition);
        }

        @NotNull
        public final HashMap<Integer, View> d() {
            return this.mInstantiateViews;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup container, int position, @NotNull Object object) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(object, "object");
            oy0.a("BloodOxygenDayChart", "destroyItem() position = " + position);
            View view = (View) object;
            container.removeView(view);
            this.viewCache.add(view);
            this.mInstantiateViews.remove(Integer.valueOf(position));
        }

        /* renamed from: e, reason: from getter */
        public final int getMPosition() {
            return this.mPosition;
        }

        public final View f(int position) {
            return this.mInstantiateViews.get(Integer.valueOf(position));
        }

        public final void g(final int position) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.gp1
                @Override // java.lang.Runnable
                public final void run() {
                    BloodOxygenDayChart.a.i(this.i, position);
                }
            }, 200L);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return BloodOxygenDayChart.this.getData().size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NotNull Object object) {
            Intrinsics.checkNotNullParameter(object, "object");
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup container, int position) {
            View viewRemoveFirst;
            C0328a c0328a;
            Intrinsics.checkNotNullParameter(container, "container");
            oy0.a("BloodOxygenDayChart", "instantiateItem() position = " + position);
            if (this.viewCache.size() == 0) {
                LayoutInflater layoutInflater = BloodOxygenDayChart.this.layoutInflater;
                Intrinsics.checkNotNull(layoutInflater);
                viewRemoveFirst = layoutInflater.inflate(R$layout.health_blood_oxygen_frgment_daily_chart_v2, (ViewGroup) null, false);
                Intrinsics.checkNotNull(viewRemoveFirst);
                c0328a = new C0328a(this, viewRemoveFirst);
                viewRemoveFirst.setTag(c0328a);
            } else {
                viewRemoveFirst = this.viewCache.removeFirst();
                Object tag = viewRemoveFirst.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.heytap.health.bloodoxygen.view.BloodOxygenDayChart.ChartPageAdapter.ViewHolder");
                c0328a = (C0328a) tag;
            }
            c0328a.d(BloodOxygenDayChart.this.getData().get(position));
            container.addView(viewRemoveFirst);
            this.mInstantiateViews.put(Integer.valueOf(position), viewRemoveFirst);
            Intrinsics.checkNotNull(viewRemoveFirst);
            return viewRemoveFirst;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View view, @NotNull Object object) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(object, "object");
            return view == object;
        }

        public final void j(int position) {
            BloodOxCandleChart bloodOxCandleChartB = b(position);
            if (bloodOxCandleChartB != null) {
                if (!(bloodOxCandleChartB.getAnimator() instanceof CustomChartAnimator)) {
                    bloodOxCandleChartB.getAnimator().setPhaseY(0.0f);
                    return;
                }
                ChartAnimator animator = bloodOxCandleChartB.getAnimator();
                Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.animator.CustomChartAnimator");
                ((CustomChartAnimator) animator).resetChartYAxisToZeroState();
            }
        }

        public final void l(int i) {
            this.mPosition = i;
        }

        public final void m(int position) {
            BloodOxCandleChart bloodOxCandleChartB = b(position);
            if (Intrinsics.areEqual(bloodOxCandleChartB != null ? Boolean.valueOf(bloodOxCandleChartB.isAnimate()) : null, Boolean.TRUE)) {
                oy0.a("BloodOxygenDayChart", "startChartAnimation : animation already start");
                return;
            }
            j(position);
            BloodOxCandleChart bloodOxCandleChartB2 = b(position);
            if (bloodOxCandleChartB2 != null) {
                bloodOxCandleChartB2.animateWaveY();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BloodOxygenDayChart(@NotNull Context context) throws Resources.NotFoundException {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.chartPageAdapter = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ep1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BloodOxygenDayChart.d(this.i);
            }
        });
        this.data = new ArrayList();
        g(context);
    }

    public static final a d(BloodOxygenDayChart bloodOxygenDayChart) {
        return bloodOxygenDayChart.new a();
    }

    private final a getChartPageAdapter() {
        return (a) this.chartPageAdapter.getValue();
    }

    public static final void i(a aVar, int i) {
        aVar.m(i);
    }

    @Nullable
    public final Integer e(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        long epochMilli = date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
        int i = 0;
        for (Object obj : this.data) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (epochMilli == ((dp1) obj).d()) {
                oy0.a("BloodOxygenDayChart", "fetchItemIndexWithDate() index=" + i + "; date=" + date);
                return Integer.valueOf(i);
            }
            i = i2;
        }
        oy0.a("BloodOxygenDayChart", "fetchItemIndexWithDate() not found");
        return null;
    }

    public final void f() {
        a chartPageAdapter = getChartPageAdapter();
        if (chartPageAdapter != null) {
            a.h(chartPageAdapter, 0, 1, null);
        }
    }

    public final void g(Context context) throws Resources.NotFoundException {
        this.layoutInflater = LayoutInflater.from(context);
        setAdapter(getChartPageAdapter());
    }

    @Nullable
    public final dp1 getCurrentItemData() {
        return (dp1) CollectionsKt.getOrNull(this.data, getCurrentItem());
    }

    @Nullable
    public final Integer getCurrentPosition() {
        a chartPageAdapter = getChartPageAdapter();
        if (chartPageAdapter != null) {
            return Integer.valueOf(chartPageAdapter.getMPosition());
        }
        return null;
    }

    @NotNull
    public final List<dp1> getData() {
        return this.data;
    }

    public final void h(final int position) {
        final a chartPageAdapter = getChartPageAdapter();
        if (chartPageAdapter != null) {
            oy0.a("BloodOxygenDayChart", "onPageSelected position=" + position + " mPosition=" + chartPageAdapter.getMPosition());
            chartPageAdapter.g(chartPageAdapter.getMPosition());
            if (chartPageAdapter.getMPosition() != position) {
                chartPageAdapter.j(chartPageAdapter.getMPosition());
            }
            if (chartPageAdapter.getMPosition() < 0) {
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.fp1
                    @Override // java.lang.Runnable
                    public final void run() {
                        BloodOxygenDayChart.i(chartPageAdapter, position);
                    }
                }, 30L);
            } else {
                chartPageAdapter.m(position);
            }
            chartPageAdapter.l(position);
        }
    }

    public final void j() {
        oy0.a("BloodOxygenDayChart", "resetChartAnimation()");
        a chartPageAdapter = getChartPageAdapter();
        if (chartPageAdapter != null) {
            a.k(chartPageAdapter, 0, 1, null);
        }
    }

    public final void k() {
        oy0.a("BloodOxygenDayChart", "startChartAnimation()");
        a chartPageAdapter = getChartPageAdapter();
        if (chartPageAdapter != null) {
            a.n(chartPageAdapter, 0, 1, null);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            getParent().requestDisallowInterceptTouchEvent(true);
            return super.onInterceptTouchEvent(ev);
        } catch (Exception e) {
            oy0.b("BloodOxygenDayChart", e.toString());
            return false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent ev) {
        a chartPageAdapter;
        View viewC;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() != 0 && (chartPageAdapter = getChartPageAdapter()) != null && (viewC = chartPageAdapter.c()) != null) {
            View viewFindViewById = viewC.findViewById(R$id.view_blood_oxygen_candle_chart);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            BloodOxCandleChart bloodOxCandleChart = (BloodOxCandleChart) viewFindViewById;
            bloodOxCandleChart.dispatchTouchEvent(ev);
            if (bloodOxCandleChart.getOnTouchListener().getTouchMode() == 10) {
                return false;
            }
        }
        return super.onTouchEvent(ev);
    }

    public final void setData(@NotNull List<? extends dp1> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.data = new ArrayList(list);
        getChartPageAdapter().d().clear();
        getChartPageAdapter().notifyDataSetChanged();
        PagerAdapter adapter = getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BloodOxygenDayChart(@NotNull Context context, @Nullable AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.chartPageAdapter = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ep1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BloodOxygenDayChart.d(this.i);
            }
        });
        this.data = new ArrayList();
        g(context);
    }
}
