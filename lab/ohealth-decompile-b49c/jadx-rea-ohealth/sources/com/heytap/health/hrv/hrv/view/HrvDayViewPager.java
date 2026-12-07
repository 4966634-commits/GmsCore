package com.heytap.health.hrv.hrv.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.heytap.health.core.widget.charts.GluCombineChart;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.hrv.R$id;
import com.heytap.health.hrv.R$layout;
import com.heytap.health.hrv.R$string;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import com.heytap.health.hrv.hrv.view.HrvDayViewPager;
import com.oplus.aiunit.vision.SleepHeartRateDayBean;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.wv8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\b\u0007\u0018\u0000 B2\u00020\u0001:\u0002CDB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0017\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0010J\u001b\u0010\u0015\u001a\u00020\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001dR\u001e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010&\u001a\b\u0018\u00010#R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u000209088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R0\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001c0=2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u001c0=8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b>\u0010?\"\u0004\b@\u0010\u0016¨\u0006E"}, d2 = {"Lcom/heytap/health/hrv/hrv/view/HrvDayViewPager;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyMoreDataDetailConfigBean", "setFamilyConfig", "(Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", CmcdData.STREAMING_FORMAT_HLS, "()V", "g", "", "Lcom/oplus/aiunit/vision/gj9;", "dataList", "j", "(Ljava/util/List;)V", "Landroid/view/MotionEvent;", "ev", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "Ljava/util/List;", "dayTimeList", "Landroid/view/LayoutInflater;", "k", "Landroid/view/LayoutInflater;", "mLayoutInflater", "Lcom/heytap/health/hrv/hrv/view/HrvDayViewPager$ChartPageAdapter;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/hrv/hrv/view/HrvDayViewPager$ChartPageAdapter;", "mChartPageAdapter", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "lineMode", "n", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "", "o", "[F", "yAxisValues", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", TtmlNode.TAG_P, "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "getHrvDataType", "()Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "setHrvDataType", "(Lcom/heytap/health/hrv/hrv/util/HrvDataType;)V", "hrvDataType", "Ljava/util/LinkedList;", "Landroid/view/View;", "q", "Ljava/util/LinkedList;", "mViewCache", "", "getData", "()Ljava/util/List;", "setData", "data", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "ChartPageAdapter", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvDayViewPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvDayViewPager.kt\ncom/heytap/health/hrv/hrv/view/HrvDayViewPager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,384:1\n1#2:385\n*E\n"})
/* loaded from: classes10.dex */
public final class HrvDayViewPager extends ViewPager {
    public static final int s = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<Long> dayTimeList;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public List<SleepHeartRateDayBean> dataList;

    /* renamed from: k, reason: from kotlin metadata */
    public LayoutInflater mLayoutInflater;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public ChartPageAdapter mChartPageAdapter;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean lineMode;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final float[] yAxisValues;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public HrvDataType hrvDataType;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final LinkedList<View> mViewCache;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\u0004\u0018\u00002\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\fR(\u0010\u001d\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/hrv/hrv/view/HrvDayViewPager$ChartPageAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "<init>", "(Lcom/heytap/health/hrv/hrv/view/HrvDayViewPager;)V", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "", "position", "", "object", "", "setPrimaryItem", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "getCount", "()I", "Landroid/view/View;", "view", "", "isViewFromObject", "(Landroid/view/View;Ljava/lang/Object;)Z", "getItemPosition", "(Ljava/lang/Object;)I", "instantiateItem", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "destroyItem", "value", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/view/View;", "()Landroid/view/View;", "currentView", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ChartPageAdapter extends PagerAdapter {

        /* renamed from: a, reason: from kotlin metadata */
        @Nullable
        public View currentView;

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0016\u0010\u0018\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0016\u0010\u0019\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0016\u0010\u001b\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012R\u0016\u0010\u001d\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0012R\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/heytap/health/hrv/hrv/view/HrvDayViewPager$ChartPageAdapter$a;", "", "Landroid/view/View;", "contentView", "<init>", "(Lcom/heytap/health/hrv/hrv/view/HrvDayViewPager$ChartPageAdapter;Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/gj9;", "dayBean", "", "d", "(Lcom/oplus/aiunit/vision/gj9;)V", "e", "", "isMarkerVisible", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/widget/TextView;", "tvRangeTitle", "b", "tvNoData", "c", "tvRangeValue", "tvRangeValueUnit", "tvSleepStartTime", "f", "tvSleepEndTime", "g", "tvTypicalType", "Lcom/heytap/health/hrv/hrv/view/HrvChart;", "Lcom/heytap/health/hrv/hrv/view/HrvChart;", "chart", "Landroid/widget/LinearLayout;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/LinearLayout;", "loading", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public final class a {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public TextView tvRangeTitle;

            /* renamed from: b, reason: from kotlin metadata */
            @NotNull
            public TextView tvNoData;

            /* renamed from: c, reason: from kotlin metadata */
            @NotNull
            public TextView tvRangeValue;

            /* renamed from: d, reason: from kotlin metadata */
            @NotNull
            public TextView tvRangeValueUnit;

            /* renamed from: e, reason: from kotlin metadata */
            @NotNull
            public TextView tvSleepStartTime;

            /* renamed from: f, reason: from kotlin metadata */
            @NotNull
            public TextView tvSleepEndTime;

            /* renamed from: g, reason: from kotlin metadata */
            @NotNull
            public TextView tvTypicalType;

            /* renamed from: h, reason: from kotlin metadata */
            @NotNull
            public HrvChart chart;

            /* renamed from: i, reason: from kotlin metadata */
            @NotNull
            public final LinearLayout loading;
            public final /* synthetic */ ChartPageAdapter j;

            @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/hrv/hrv/view/HrvDayViewPager$ChartPageAdapter$a$a", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.hrv.hrv.view.HrvDayViewPager$ChartPageAdapter$a$a, reason: collision with other inner class name */
            public static final class C0356a implements OnChartValueSelectedListener {
                public C0356a() {
                }

                @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
                public void onNothingSelected() {
                    a.this.h(false);
                }

                @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
                public void onValueSelected(Entry e, Highlight h) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Intrinsics.checkNotNullParameter(h, "h");
                    a.this.h(MathKt.roundToInt(e.getX()) >= 0);
                }
            }

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/hrv/hrv/view/HrvDayViewPager$ChartPageAdapter$a$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class b extends MarkerViewValueFormatter {
                public final /* synthetic */ HrvDayViewPager a;

                public b(HrvDayViewPager hrvDayViewPager) {
                    this.a = hrvDayViewPager;
                }

                @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
                @SuppressLint({"DefaultLocale"})
                public String getContentLabel(Entry entry) {
                    Intrinsics.checkNotNullParameter(entry, "entry");
                    if (!(entry.getData() instanceof TimeStampedData)) {
                        return String.valueOf((int) entry.getY());
                    }
                    Object data = entry.getData();
                    Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    Context context = this.a.getContext();
                    Intrinsics.checkNotNull(context);
                    String string = context.getString(R$string.health_hrv_charts_line_marker_content_format);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf((int) ((TimeStampedData) data).getY())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    return str;
                }

                @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
                public String getTitleLabel(Entry entry) {
                    Intrinsics.checkNotNullParameter(entry, "entry");
                    if (!(entry.getData() instanceof TimeStampedData)) {
                        return "anything";
                    }
                    Object data = entry.getData();
                    Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                    return wv8.a.x(((TimeStampedData) data).getTimestamp(), "HH:mm");
                }
            }

            public a(@NotNull ChartPageAdapter chartPageAdapter, View contentView) {
                Intrinsics.checkNotNullParameter(contentView, "contentView");
                this.j = chartPageAdapter;
                View viewFindViewById = contentView.findViewById(R$id.tv_range_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.tvRangeTitle = (TextView) viewFindViewById;
                View viewFindViewById2 = contentView.findViewById(R$id.tv_no_data);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.tvNoData = (TextView) viewFindViewById2;
                View viewFindViewById3 = contentView.findViewById(R$id.tv_range_value);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.tvRangeValue = (TextView) viewFindViewById3;
                View viewFindViewById4 = contentView.findViewById(R$id.tv_range_value_unit);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                this.tvRangeValueUnit = (TextView) viewFindViewById4;
                View viewFindViewById5 = contentView.findViewById(R$id.tv_sleep_start_time);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                this.tvSleepStartTime = (TextView) viewFindViewById5;
                View viewFindViewById6 = contentView.findViewById(R$id.tv_sleep_end_time);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                this.tvSleepEndTime = (TextView) viewFindViewById6;
                View viewFindViewById7 = contentView.findViewById(R$id.tv_typical_type);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
                this.tvTypicalType = (TextView) viewFindViewById7;
                View viewFindViewById8 = contentView.findViewById(R$id.view_history_chart);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
                this.chart = (HrvChart) viewFindViewById8;
                View viewFindViewById9 = contentView.findViewById(R$id.loading_layout);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
                this.loading = (LinearLayout) viewFindViewById9;
            }

            public static final void f(HrvDayViewPager hrvDayViewPager) {
                hrvDayViewPager.getParent().requestDisallowInterceptTouchEvent(false);
            }

            public static final String g(int i, double d) {
                return String.valueOf((int) d);
            }

            public final void d(@Nullable SleepHeartRateDayBean dayBean) {
                if (dayBean == null) {
                    f2b.c("HrvDayViewPager", "init dayBean is null");
                    this.loading.setVisibility(0);
                    this.tvNoData.setVisibility(0);
                    this.tvRangeValue.setVisibility(8);
                    this.tvRangeValueUnit.setVisibility(8);
                    this.chart.setVisibility(4);
                    return;
                }
                f2b.c("HrvDayViewPager", "init dayBean is not null");
                this.loading.setVisibility(8);
                this.chart.setVisibility(0);
                CommonMarkerView commonMarkerView = new CommonMarkerView(this.chart.getContext(), new b(HrvDayViewPager.this));
                this.chart.setMarker(commonMarkerView);
                commonMarkerView.setChartView(this.chart);
                e(dayBean);
                this.chart.setOnChartValueSelectedListener(new C0356a());
            }

            @SuppressLint({"SetTextI18n"})
            public final void e(SleepHeartRateDayBean dayBean) {
                this.tvRangeTitle.setVisibility(0);
                if (dayBean.getIsNoData()) {
                    this.tvNoData.setVisibility(0);
                    this.tvRangeValue.setVisibility(8);
                    this.tvRangeValueUnit.setVisibility(8);
                    TextView textView = this.tvSleepStartTime;
                    wv8 wv8Var = wv8.a;
                    textView.setText(wv8Var.x(dayBean.getChartStartTime(), "HH:mm"));
                    this.tvSleepEndTime.setText(wv8Var.x(dayBean.getChartEndTime(), "HH:mm"));
                } else {
                    this.tvNoData.setVisibility(8);
                    this.tvRangeValue.setVisibility(0);
                    this.tvRangeValueUnit.setVisibility(0);
                    if (dayBean.getMinValue() == dayBean.getMaxValue()) {
                        this.tvRangeValue.setText(c3d.h(dayBean.getMinValue()));
                    } else {
                        this.tvRangeValue.setText(c3d.c(dayBean.getMinValue(), dayBean.getMaxValue()));
                    }
                    if (HrvDayViewPager.this.getHrvDataType() == HrvDataType.SLEEP) {
                        TextView textView2 = this.tvSleepStartTime;
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        Context context = HrvDayViewPager.this.getContext();
                        Intrinsics.checkNotNull(context);
                        String string = context.getString(R$string.health_hrv_sleep_in_time);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        wv8 wv8Var2 = wv8.a;
                        String str = String.format(string, Arrays.copyOf(new Object[]{wv8Var2.x(dayBean.getChartStartTime(), "HH:mm")}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        textView2.setText(str);
                        TextView textView3 = this.tvSleepEndTime;
                        Context context2 = HrvDayViewPager.this.getContext();
                        Intrinsics.checkNotNull(context2);
                        String string2 = context2.getString(R$string.health_hrv_sleep_out_time);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        String str2 = String.format(string2, Arrays.copyOf(new Object[]{wv8Var2.x(dayBean.getChartEndTime() - 60000, "HH:mm")}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        textView3.setText(str2);
                    } else {
                        this.tvSleepStartTime.setText("00:00");
                        this.tvSleepEndTime.setText("24:00");
                    }
                }
                if (HrvDayViewPager.this.getHrvDataType() == HrvDataType.SLEEP) {
                    this.tvTypicalType.setVisibility(0);
                } else {
                    this.tvTypicalType.setVisibility(8);
                }
                HrvChart hrvChart = this.chart;
                final HrvDayViewPager hrvDayViewPager = HrvDayViewPager.this;
                hrvChart.setExtraTopOffset(55.0f);
                hrvChart.setExtraLeftOffset(0.0f);
                hrvChart.setExtraRightOffset(0.0f);
                hrvChart.setExtraBottomOffset(0.0f);
                hrvChart.setOnTouchListener((ChartTouchListener) new HealthBarLineChartTouchListener(hrvChart, hrvChart.getViewPortHandler().getMatrixTouch(), 3.0f, new HealthChartInterceptListener() { // from class: com.oplus.aiunit.vision.pj9
                    @Override // com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener
                    public final void onVerticalIntercept() {
                        HrvDayViewPager.ChartPageAdapter.a.f(hrvDayViewPager);
                    }
                }));
                hrvChart.setThreshold(dayBean.getHighThreshold() > 0 ? dayBean.getHighThreshold() : 0.0f, dayBean.getLowThreshold() > 0 ? dayBean.getLowThreshold() : 0.0f);
                if (dayBean.getIsNoData() || (dayBean.getMaxValue() < dayBean.getMinValue() && dayBean.getHighThreshold() <= dayBean.getLowThreshold())) {
                    hrvChart.setYAxisRightValues(hrvDayViewPager.yAxisValues);
                } else {
                    int iCoerceAtLeast = RangesKt.coerceAtLeast(dayBean.getMaxValue(), dayBean.getHighThreshold());
                    int minValue = dayBean.getMinValue() > 0 ? dayBean.getMinValue() : 0;
                    int lowThreshold = dayBean.getLowThreshold();
                    if (1 <= lowThreshold && lowThreshold < minValue) {
                        minValue = dayBean.getLowThreshold();
                    }
                    hrvChart.b(iCoerceAtLeast, minValue);
                }
                hrvChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.qj9
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i, double d) {
                        return HrvDayViewPager.ChartPageAdapter.a.g(i, d);
                    }
                });
                hrvChart.setSectionDraw(false);
                hrvChart.setShowYAxisStartLine(true);
                hrvChart.setDrawZeroGridLine(true);
                hrvChart.setDrawMode(hrvDayViewPager.lineMode, !hrvDayViewPager.lineMode);
                hrvChart.setNeedChangeMonthBar(false);
                hrvChart.setUseDefaultLabelPosition(true);
                hrvChart.enableSkipBarWidthOffset();
                hrvChart.setRightYAxisValueOffsets(-5.0f, 5.0f);
                hrvChart.setOffsets(16.0f, 55.0f, 35.0f, 8.0f);
                hrvChart.customOffsetsEnabled(true, true, true, true);
                hrvChart.setLineStrokeWidth(1.5f);
                BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.CUSTOM_DP;
                hrvChart.setGridLineStartPos(linePosition, 16.0f);
                hrvChart.setGridLineEndPos(linePosition, 36.0f);
                hrvChart.setGridLinePos(new float[]{UIUtil.dip(hrvChart.getContext(), 16.0f), oth.e(hrvChart.getContext()) - UIUtil.dip(hrvChart.getContext(), 36.0f)});
                hrvChart.setXAxisTimeUnit(TimeUnit.MINUTE);
                hrvChart.setXCutInterval(180.0f);
                hrvChart.getXAxis().setLabelCount(5, true);
                hrvChart.getXAxis().setDrawLabels(false);
                hrvChart.setTimeXAxisMinimum(dayBean.getChartStartTime());
                hrvChart.setTimeXAxisMaximum(dayBean.getChartEndTime());
                hrvChart.animateReset();
                hrvChart.setEntryData(dayBean.f(), new ArrayList());
            }

            public final void h(boolean isMarkerVisible) {
                if (this.tvNoData.getVisibility() == 0) {
                    return;
                }
                int i = isMarkerVisible ? 4 : 0;
                if (i == this.tvRangeValue.getVisibility()) {
                    return;
                }
                this.tvRangeValue.setVisibility(i);
                this.tvRangeTitle.setVisibility(i);
                this.tvRangeValueUnit.setVisibility(i);
            }
        }

        public ChartPageAdapter() {
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final View getCurrentView() {
            return this.currentView;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup container, int position, @NotNull Object object) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(object, "object");
            f2b.c("HrvDayViewPager", "destroyItem:" + position + " mViewCache size:" + HrvDayViewPager.this.mViewCache.size());
            View view = (View) object;
            container.removeView(view);
            HrvDayViewPager.this.mViewCache.add(view);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return HrvDayViewPager.this.dayTimeList.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NotNull Object object) {
            Intrinsics.checkNotNullParameter(object, "object");
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup container, int position) {
            View viewInflate;
            a aVar;
            Intrinsics.checkNotNullParameter(container, "container");
            f2b.c("HrvDayViewPager", "instantiateItem:" + position + " mViewCache size:" + HrvDayViewPager.this.mViewCache.size());
            int i = 0;
            SleepHeartRateDayBean sleepHeartRateDayBean = null;
            if (HrvDayViewPager.this.mViewCache.size() == 0) {
                LayoutInflater layoutInflater = HrvDayViewPager.this.mLayoutInflater;
                if (layoutInflater == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLayoutInflater");
                    layoutInflater = null;
                }
                viewInflate = layoutInflater.inflate(R$layout.health_hrv_day_view_page_view, (ViewGroup) null, false);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                aVar = new a(this, viewInflate);
                viewInflate.setTag(aVar);
            } else {
                Object objRemoveFirst = HrvDayViewPager.this.mViewCache.removeFirst();
                Intrinsics.checkNotNullExpressionValue(objRemoveFirst, "removeFirst(...)");
                viewInflate = (View) objRemoveFirst;
                Object tag = viewInflate.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.heytap.health.hrv.hrv.view.HrvDayViewPager.ChartPageAdapter.ViewHolder");
                aVar = (a) tag;
            }
            long jLongValue = ((Number) HrvDayViewPager.this.dayTimeList.get(position)).longValue();
            List list = HrvDayViewPager.this.dataList;
            if (list != null) {
                int size = list.size();
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    SleepHeartRateDayBean sleepHeartRateDayBean2 = (SleepHeartRateDayBean) list.get(i);
                    if (sleepHeartRateDayBean2.getCurDayMinTimestamp() == jLongValue) {
                        sleepHeartRateDayBean = sleepHeartRateDayBean2;
                        break;
                    }
                    i++;
                }
            }
            aVar.d(sleepHeartRateDayBean);
            container.addView(viewInflate);
            return viewInflate;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View view, @NotNull Object object) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(object, "object");
            return Intrinsics.areEqual(view, object);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(@NotNull ViewGroup container, int position, @NotNull Object object) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(object, "object");
            super.setPrimaryItem(container, position, object);
            if (Intrinsics.areEqual(this.currentView, object)) {
                View view = this.currentView;
                if (view != null) {
                    Intrinsics.checkNotNull(view);
                    GluCombineChart gluCombineChart = (GluCombineChart) view.findViewById(R$id.view_history_chart);
                    if (gluCombineChart.getPhaseY() <= 0.0f) {
                        gluCombineChart.animateShow();
                        return;
                    }
                    return;
                }
                return;
            }
            f2b.c("HrvDayViewPager", "animate");
            View view2 = this.currentView;
            if (view2 != null) {
                Intrinsics.checkNotNull(view2);
                View viewFindViewById = view2.findViewById(R$id.view_history_chart);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                ((GluCombineChart) viewFindViewById).animateReset();
            }
            View view3 = (View) object;
            this.currentView = view3;
            Intrinsics.checkNotNull(view3);
            View viewFindViewById2 = view3.findViewById(R$id.view_history_chart);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            ((GluCombineChart) viewFindViewById2).animateShow();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HrvDayViewPager(@NotNull Context context) throws Resources.NotFoundException {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dayTimeList = new ArrayList();
        this.lineMode = true;
        this.yAxisValues = new float[]{20.0f, 50.0f, 80.0f};
        this.hrvDataType = HrvDataType.ALL_DAY;
        this.mViewCache = new LinkedList<>();
        i(context);
    }

    private final void i(Context context) throws Resources.NotFoundException {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.mLayoutInflater = layoutInflaterFrom;
        ChartPageAdapter chartPageAdapter = new ChartPageAdapter();
        this.mChartPageAdapter = chartPageAdapter;
        setAdapter(chartPageAdapter);
    }

    public final void g() {
        ChartPageAdapter chartPageAdapter = this.mChartPageAdapter;
        if (chartPageAdapter != null) {
            Intrinsics.checkNotNull(chartPageAdapter);
            View currentView = chartPageAdapter.getCurrentView();
            if (currentView != null) {
                ((GluCombineChart) currentView.findViewById(R$id.view_history_chart)).animateReset();
            }
        }
    }

    @NotNull
    public final List<Long> getData() {
        return this.dayTimeList;
    }

    @NotNull
    public final HrvDataType getHrvDataType() {
        return this.hrvDataType;
    }

    public final void h() {
        ChartPageAdapter chartPageAdapter = this.mChartPageAdapter;
        if (chartPageAdapter != null) {
            Intrinsics.checkNotNull(chartPageAdapter);
            View currentView = chartPageAdapter.getCurrentView();
            if (currentView != null) {
                ((GluCombineChart) currentView.findViewById(R$id.view_history_chart)).animateShow();
            }
        }
    }

    public final void j(@NotNull List<SleepHeartRateDayBean> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.dataList = dataList;
        ChartPageAdapter chartPageAdapter = this.mChartPageAdapter;
        if (chartPageAdapter != null) {
            chartPageAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent ev) {
        try {
            getParent().requestDisallowInterceptTouchEvent(true);
            return super.onInterceptTouchEvent(ev);
        } catch (Exception e) {
            f2b.f("viewPage onInterceptTouchEvent:" + e);
            return false;
        }
    }

    public final void setData(@NotNull List<Long> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.dayTimeList.clear();
        this.dayTimeList.addAll(dataList);
        ChartPageAdapter chartPageAdapter = new ChartPageAdapter();
        this.mChartPageAdapter = chartPageAdapter;
        setAdapter(chartPageAdapter);
    }

    public final void setFamilyConfig(@Nullable FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean) {
        this.familyMoreDataDetailConfigBean = familyMoreDataDetailConfigBean;
    }

    public final void setHrvDataType(@NotNull HrvDataType hrvDataType) {
        Intrinsics.checkNotNullParameter(hrvDataType, "<set-?>");
        this.hrvDataType = hrvDataType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HrvDayViewPager(@NotNull Context context, @Nullable AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dayTimeList = new ArrayList();
        this.lineMode = true;
        this.yAxisValues = new float[]{20.0f, 50.0f, 80.0f};
        this.hrvDataType = HrvDataType.ALL_DAY;
        this.mViewCache = new LinkedList<>();
        i(context);
    }
}
