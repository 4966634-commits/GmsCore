package com.heytap.health.sleep.day.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.text.format.DateFormat;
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
import com.heytap.health.core.widget.charts.SleepDetailsChart;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.SleepUnitData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener;
import com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.sleep.R$drawable;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.day.SleepDayHorizontalActivity;
import com.heytap.health.sleep.day.view.SleepDayViewPage2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j55;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.vfj;
import com.oplus.aiunit.vision.wv8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0002<=B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0017\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\"R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\"R\u001c\u0010(\u001a\b\u0018\u00010&R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R0\u0010:\u001a\b\u0012\u0004\u0012\u00020!062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020!068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010\u001b¨\u0006>"}, d2 = {"Lcom/heytap/health/sleep/day/view/SleepDayViewPage2;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "k", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyMoreDataDetailConfigBean", "setFamilyConfig", "(Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "j", "()V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "dataList", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;)V", "Landroid/view/MotionEvent;", "ev", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "Ljava/util/List;", "dayTimeList", "Landroid/view/View;", "mViewCache", "Lcom/heytap/health/sleep/day/view/SleepDayViewPage2$ChartPageAdapter;", "Lcom/heytap/health/sleep/day/view/SleepDayViewPage2$ChartPageAdapter;", "mChartPageAdapter", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/content/Context;", "mContext", "Landroid/view/LayoutInflater;", "n", "Landroid/view/LayoutInflater;", "mLayoutInflater", "Lcom/oplus/aiunit/vision/vfj;", "o", "Lcom/oplus/aiunit/vision/vfj;", "sleepTransform", TtmlNode.TAG_P, "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "", "getData", "()Ljava/util/List;", "setData", "data", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "ChartPageAdapter", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepDayViewPage2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepDayViewPage2.kt\ncom/heytap/health/sleep/day/view/SleepDayViewPage2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,495:1\n1#2:496\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepDayViewPage2 extends ViewPager {
    public static final int r = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<Long> dayTimeList;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public List<SleepDayBean> dataList;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<View> mViewCache;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public ChartPageAdapter mChartPageAdapter;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Context mContext;

    /* renamed from: n, reason: from kotlin metadata */
    public LayoutInflater mLayoutInflater;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public vfj sleepTransform;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\u0004\u0018\u00002\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\fR(\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/sleep/day/view/SleepDayViewPage2$ChartPageAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "<init>", "(Lcom/heytap/health/sleep/day/view/SleepDayViewPage2;)V", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "", "position", "", "object", "", "setPrimaryItem", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "getCount", "()I", "Landroid/view/View;", "view", "", "isViewFromObject", "(Landroid/view/View;Ljava/lang/Object;)Z", "getItemPosition", "(Ljava/lang/Object;)I", "instantiateItem", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "destroyItem", "value", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/view/View;", "b", "()Landroid/view/View;", "currentView", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSleepDayViewPage2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepDayViewPage2.kt\ncom/heytap/health/sleep/day/view/SleepDayViewPage2$ChartPageAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,495:1\n254#2:496\n*S KotlinDebug\n*F\n+ 1 SleepDayViewPage2.kt\ncom/heytap/health/sleep/day/view/SleepDayViewPage2$ChartPageAdapter\n*L\n175#1:496\n*E\n"})
    public final class ChartPageAdapter extends PagerAdapter {

        /* renamed from: a, reason: from kotlin metadata */
        @Nullable
        public View currentView;

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010'\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010)\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"R\u0014\u0010*\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\"R\u0014\u0010+\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0014\u0010-\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\"R\u0014\u0010/\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\"R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00101R\u0014\u00104\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101R\u0014\u00106\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00101R\u0016\u00109\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/heytap/health/sleep/day/view/SleepDayViewPage2$ChartPageAdapter$a;", "", "Landroid/view/View;", "contentView", "<init>", "(Lcom/heytap/health/sleep/day/view/SleepDayViewPage2$ChartPageAdapter;Landroid/view/View;)V", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "sleepDayBean", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/sleep/bean/SleepDayBean;)V", "", "isNoData", "k", "(Lcom/heytap/health/sleep/bean/SleepDayBean;Z)V", "isMarkerVisible", "o", "(Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V", "Lcom/heytap/health/core/widget/charts/SleepDetailsChart;", "b", "Lcom/heytap/health/core/widget/charts/SleepDetailsChart;", "g", "()Lcom/heytap/health/core/widget/charts/SleepDetailsChart;", "setBarChart", "(Lcom/heytap/health/core/widget/charts/SleepDetailsChart;)V", "barChart", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "tvSleepTime", "d", "tvNoData", "e", "tvSleepStatus", "f", "tvAllSleepTitle", "tvSleepStartDate", "tvSleepStartTime", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "tvSleepEndDate", "j", "tvSleepEndTime", "Landroid/widget/LinearLayout;", "Landroid/widget/LinearLayout;", "linRem", CmcdData.STREAM_TYPE_LIVE, "linFullScreen", CmcdData.OBJECT_TYPE_MANIFEST, "loading", "n", "Z", "showSleepStatus", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSleepDayViewPage2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepDayViewPage2.kt\ncom/heytap/health/sleep/day/view/SleepDayViewPage2$ChartPageAdapter$ViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,495:1\n254#2:496\n254#2:497\n*S KotlinDebug\n*F\n+ 1 SleepDayViewPage2.kt\ncom/heytap/health/sleep/day/view/SleepDayViewPage2$ChartPageAdapter$ViewHolder\n*L\n463#1:496\n354#1:497\n*E\n"})
        public final class a {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public View contentView;

            /* renamed from: b, reason: from kotlin metadata */
            @NotNull
            public SleepDetailsChart barChart;

            /* renamed from: c, reason: from kotlin metadata */
            @NotNull
            public final TextView tvSleepTime;

            /* renamed from: d, reason: from kotlin metadata */
            @NotNull
            public final TextView tvNoData;

            /* renamed from: e, reason: from kotlin metadata */
            @NotNull
            public final TextView tvSleepStatus;

            /* renamed from: f, reason: from kotlin metadata */
            @NotNull
            public final TextView tvAllSleepTitle;

            /* renamed from: g, reason: from kotlin metadata */
            @NotNull
            public final TextView tvSleepStartDate;

            /* renamed from: h, reason: from kotlin metadata */
            @NotNull
            public final TextView tvSleepStartTime;

            /* renamed from: i, reason: from kotlin metadata */
            @NotNull
            public final TextView tvSleepEndDate;

            /* renamed from: j, reason: from kotlin metadata */
            @NotNull
            public final TextView tvSleepEndTime;

            /* renamed from: k, reason: from kotlin metadata */
            @NotNull
            public final LinearLayout linRem;

            /* renamed from: l, reason: from kotlin metadata */
            @NotNull
            public final LinearLayout linFullScreen;

            /* renamed from: m, reason: from kotlin metadata */
            @NotNull
            public final LinearLayout loading;

            /* renamed from: n, reason: from kotlin metadata */
            public boolean showSleepStatus;
            public final /* synthetic */ ChartPageAdapter o;

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/sleep/day/view/SleepDayViewPage2$ChartPageAdapter$a$a", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.sleep.day.view.SleepDayViewPage2$ChartPageAdapter$a$a, reason: collision with other inner class name */
            public static final class C0385a extends MarkerViewValueFormatter {
                public final /* synthetic */ SleepDayViewPage2 a;

                public C0385a(SleepDayViewPage2 sleepDayViewPage2) {
                    this.a = sleepDayViewPage2;
                }

                @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
                public String getContentLabel(Entry entry) {
                    Intrinsics.checkNotNullParameter(entry, "entry");
                    if (!(entry.getData() instanceof SleepUnitData)) {
                        return "";
                    }
                    Object data = entry.getData();
                    Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.SleepUnitData");
                    SleepUnitData sleepUnitData = (SleepUnitData) data;
                    long duration = sleepUnitData.getDuration() / 60000;
                    long j = 60;
                    long j2 = duration / j;
                    long j3 = duration % j;
                    String string = this.a.getContext().getString(R$string.health_sleep_charts_unit_hour);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = this.a.getContext().getString(R$string.health_sleep_charts_unit_minute);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    StringBuilder sb = new StringBuilder();
                    int type = sleepUnitData.getType();
                    if (type == 1) {
                        sb.append(this.a.getContext().getString(R$string.health_sleep_deep));
                    } else if (type == 2) {
                        sb.append(this.a.getContext().getString(R$string.health_sleep_light));
                    } else if (type == 3) {
                        sb.append(this.a.getContext().getString(R$string.health_sleep_rem_full_name));
                    } else if (type == 4) {
                        sb.append(this.a.getContext().getString(R$string.health_sleep_awake));
                    }
                    sb.append(" ");
                    if (j2 > 0 && j3 != 0) {
                        sb.append(j2);
                        sb.append(string);
                        sb.append(j3);
                        sb.append(string2);
                    } else if (j2 > 0) {
                        sb.append(j2);
                        sb.append(string);
                    } else {
                        sb.append(j3);
                        sb.append(string2);
                    }
                    String string3 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    return string3;
                }

                @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
                public String getTitleLabel(Entry entry) {
                    Intrinsics.checkNotNullParameter(entry, "entry");
                    if (!(entry.getData() instanceof SleepUnitData)) {
                        return "";
                    }
                    Object data = entry.getData();
                    Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.SleepUnitData");
                    SleepUnitData sleepUnitData = (SleepUnitData) data;
                    if (!sleepUnitData.isStageSleepEnd()) {
                        return op9.d(sleepUnitData.getTimestamp(), "HH:mm") + "-" + op9.d(sleepUnitData.getTimestamp() + sleepUnitData.getDuration(), "HH:mm");
                    }
                    long timestamp = sleepUnitData.getTimestamp() + sleepUnitData.getDuration();
                    if (!sleepUnitData.isIWatch()) {
                        timestamp -= 60000;
                    }
                    return op9.d(sleepUnitData.getTimestamp(), "HH:mm") + "-" + op9.d(timestamp, "HH:mm");
                }
            }

            @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/sleep/day/view/SleepDayViewPage2$ChartPageAdapter$a$b", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class b implements OnChartValueSelectedListener {
                public b() {
                }

                @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
                public void onNothingSelected() {
                    a.this.getBarChart().setSelected(-1);
                    a.this.o(false);
                }

                @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
                public void onValueSelected(Entry e, Highlight h) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Intrinsics.checkNotNullParameter(h, "h");
                    a.this.o(MathKt.roundToInt(e.getX()) >= 0);
                }
            }

            public a(@NotNull ChartPageAdapter chartPageAdapter, View contentView) {
                Intrinsics.checkNotNullParameter(contentView, "contentView");
                this.o = chartPageAdapter;
                this.contentView = contentView;
                View viewFindViewById = contentView.findViewById(R$id.chart_sleep_daily);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.barChart = (SleepDetailsChart) viewFindViewById;
                View viewFindViewById2 = this.contentView.findViewById(R$id.tv_sleep_time);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.tvSleepTime = (TextView) viewFindViewById2;
                View viewFindViewById3 = this.contentView.findViewById(R$id.tv_no_data);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.tvNoData = (TextView) viewFindViewById3;
                View viewFindViewById4 = this.contentView.findViewById(R$id.tv_sleep_status);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                this.tvSleepStatus = (TextView) viewFindViewById4;
                View viewFindViewById5 = this.contentView.findViewById(R$id.tv_all_sleep_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                this.tvAllSleepTitle = (TextView) viewFindViewById5;
                View viewFindViewById6 = this.contentView.findViewById(R$id.tv_sleep_start_date);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                this.tvSleepStartDate = (TextView) viewFindViewById6;
                View viewFindViewById7 = this.contentView.findViewById(R$id.tv_sleep_start_time);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
                this.tvSleepStartTime = (TextView) viewFindViewById7;
                View viewFindViewById8 = this.contentView.findViewById(R$id.tv_sleep_end_date);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
                this.tvSleepEndDate = (TextView) viewFindViewById8;
                View viewFindViewById9 = this.contentView.findViewById(R$id.tv_sleep_end_time);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
                this.tvSleepEndTime = (TextView) viewFindViewById9;
                View viewFindViewById10 = this.contentView.findViewById(R$id.lin_rem);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
                this.linRem = (LinearLayout) viewFindViewById10;
                View viewFindViewById11 = this.contentView.findViewById(R$id.lin_full_screen);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
                this.linFullScreen = (LinearLayout) viewFindViewById11;
                View viewFindViewById12 = this.contentView.findViewById(R$id.loading_layout);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
                this.loading = (LinearLayout) viewFindViewById12;
            }

            public static final void i(SleepDayViewPage2 sleepDayViewPage2, SleepDayBean sleepDayBean, View view) {
                Intent intent = new Intent(sleepDayViewPage2.mContext, (Class<?>) SleepDayHorizontalActivity.class);
                intent.putExtra("startTime", sleepDayBean.getCurDayStartTime());
                intent.putExtra("endTime", sleepDayBean.getCurDayEndTime());
                intent.putExtra("ARGUMENT_MORE_DATA_DETAIL", sleepDayViewPage2.familyMoreDataDetailConfigBean);
                Context context = sleepDayViewPage2.mContext;
                Intrinsics.checkNotNull(context);
                context.startActivity(intent);
            }

            public static final void j(a aVar) {
                if (aVar.contentView.getVisibility() == 0 && aVar.barChart.hasData()) {
                    if (aVar.barChart.getPhaseY() <= 0.0f || (!aVar.barChart.isAnimating() && aVar.barChart.getPhaseY() < 1.0f)) {
                        aVar.barChart.show();
                    }
                }
            }

            public static final String l(a aVar, int i, double d) {
                return DateFormat.format("HH:mm", new Date((long) ((d - aVar.barChart.getXMinuteOffset()) * aVar.barChart.getXAxisTimeUnit().getUnit()))).toString();
            }

            public static final void m(SleepDayViewPage2 sleepDayViewPage2) {
                sleepDayViewPage2.getParent().requestDisallowInterceptTouchEvent(false);
            }

            public static final void n(SleepDayViewPage2 sleepDayViewPage2) {
                if (sleepDayViewPage2.familyMoreDataDetailConfigBean == null) {
                    pqc.a().a("moduleid", 3).a("position1", 1).b();
                }
            }

            @NotNull
            /* renamed from: g, reason: from getter */
            public final SleepDetailsChart getBarChart() {
                return this.barChart;
            }

            public final void h(@Nullable final SleepDayBean sleepDayBean) {
                if (sleepDayBean == null) {
                    this.barChart.setVisibility(4);
                    this.loading.setVisibility(0);
                    this.tvSleepStatus.setVisibility(4);
                    this.tvAllSleepTitle.setVisibility(4);
                    this.tvSleepStartDate.setVisibility(4);
                    this.tvSleepStartTime.setVisibility(4);
                    this.tvSleepEndDate.setVisibility(4);
                    this.tvSleepEndTime.setVisibility(4);
                    this.tvSleepTime.setVisibility(4);
                    this.tvNoData.setVisibility(4);
                    return;
                }
                this.showSleepStatus = false;
                this.barChart.setVisibility(0);
                this.loading.setVisibility(8);
                k(sleepDayBean, sleepDayBean.sleepDataIsUnreal());
                CommonMarkerView commonMarkerView = new CommonMarkerView(this.barChart.getContext(), new C0385a(SleepDayViewPage2.this));
                commonMarkerView.setChartView(this.barChart);
                this.barChart.getXAxis().setLabelCount(2, true);
                this.barChart.setSleepData(sleepDayBean.getSleepUnitDataList());
                this.barChart.moveToIndex(sleepDayBean.getSleepUnitDataList().size() - 1);
                this.barChart.setMarker(commonMarkerView);
                this.barChart.highlightValue(null);
                this.linRem.setVisibility(sleepDayBean.getTotalREMSleepTime() > 0 ? 0 : 8);
                this.linFullScreen.setVisibility(sleepDayBean.getTotalSleepTime() <= 0 ? 8 : 0);
                LinearLayout linearLayout = this.linFullScreen;
                final SleepDayViewPage2 sleepDayViewPage2 = SleepDayViewPage2.this;
                linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.s2j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SleepDayViewPage2.ChartPageAdapter.a.i(sleepDayViewPage2, sleepDayBean, view);
                    }
                });
                this.barChart.post(new Runnable() { // from class: com.oplus.aiunit.vision.t2j
                    @Override // java.lang.Runnable
                    public final void run() {
                        SleepDayViewPage2.ChartPageAdapter.a.j(this.i);
                    }
                });
            }

            public final void k(SleepDayBean sleepDayBean, boolean isNoData) {
                this.barChart.setVisibility(0);
                this.tvSleepStartDate.setVisibility(0);
                this.tvSleepStartTime.setVisibility(0);
                this.tvSleepEndDate.setVisibility(0);
                this.tvSleepEndTime.setVisibility(0);
                this.tvAllSleepTitle.setVisibility(0);
                this.tvSleepTime.setVisibility(0);
                this.tvNoData.setVisibility(0);
                if (isNoData) {
                    this.tvSleepTime.setVisibility(4);
                    this.tvSleepStatus.setVisibility(4);
                } else {
                    this.tvNoData.setVisibility(8);
                    this.tvSleepTime.setTextSize(14.0f);
                    this.tvSleepTime.setText(j55.d(sleepDayBean.getTotalSleepTime(), 34.0f, 0, true, 0));
                    if (sleepDayBean.getTotalSleepTime() < 240 || SleepDayViewPage2.this.familyMoreDataDetailConfigBean != null) {
                        this.tvSleepStatus.setVisibility(4);
                    } else {
                        this.tvSleepStatus.setVisibility(0);
                        this.showSleepStatus = true;
                        vfj vfjVar = SleepDayViewPage2.this.sleepTransform;
                        Intrinsics.checkNotNull(vfjVar);
                        int iB = vfjVar.b(sleepDayBean);
                        if (iB < 0) {
                            this.tvSleepStatus.setText(R$string.health_sleep_time_state_less);
                            this.tvSleepStatus.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
                        } else if (iB == 0) {
                            this.tvSleepStatus.setText(R$string.health_sleep_normal);
                            this.tvSleepStatus.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_normal);
                        } else {
                            this.tvSleepStatus.setText(R$string.health_sleep_time_state_many);
                            this.tvSleepStatus.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
                        }
                    }
                }
                long startSleepChartTime = sleepDayBean.getStartSleepChartTime();
                long endSleepChartTime = sleepDayBean.getEndSleepChartTime();
                TextView textView = this.tvSleepStartDate;
                wv8 wv8Var = wv8.a;
                textView.setText(wv8Var.x(startSleepChartTime, "M/d"));
                if (isNoData) {
                    this.tvSleepStartTime.setText(wv8Var.x(startSleepChartTime, "HH:mm"));
                    this.tvSleepEndTime.setText(wv8Var.x(endSleepChartTime, "HH:mm"));
                    this.tvSleepEndDate.setText(wv8Var.x(endSleepChartTime, "M/d"));
                } else {
                    if (startSleepChartTime == wv8Var.o(startSleepChartTime)) {
                        this.tvSleepStartTime.setText(wv8Var.x(startSleepChartTime, "HH:mm"));
                    } else {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        Context context = SleepDayViewPage2.this.mContext;
                        Intrinsics.checkNotNull(context);
                        String string = context.getString(R$string.health_sleep_in_time);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str = String.format(string, Arrays.copyOf(new Object[]{wv8Var.x(startSleepChartTime, "HH:mm")}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        this.tvSleepStartTime.setText(str);
                    }
                    if (endSleepChartTime == wv8Var.n(endSleepChartTime)) {
                        this.tvSleepEndTime.setText(wv8Var.x(endSleepChartTime, "HH:mm"));
                        this.tvSleepEndDate.setText(wv8Var.x(endSleepChartTime, "M/d"));
                    } else {
                        long j = sleepDayBean.isIWatch() ? endSleepChartTime : endSleepChartTime - 60000;
                        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                        Context context2 = SleepDayViewPage2.this.mContext;
                        Intrinsics.checkNotNull(context2);
                        String string2 = context2.getString(R$string.health_sleep_out_time);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        String str2 = String.format(string2, Arrays.copyOf(new Object[]{wv8Var.x(j, "HH:mm")}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        this.tvSleepEndTime.setText(str2);
                        this.tvSleepEndDate.setText(wv8Var.x(j, "M/d"));
                    }
                }
                f2b.o("SleepDayViewPage", "startTime:" + startSleepChartTime + "/endTime" + endSleepChartTime);
                this.barChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.u2j
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i, double d) {
                        return SleepDayViewPage2.ChartPageAdapter.a.l(this.a, i, d);
                    }
                });
                this.barChart.setHighlightPerDragEnabled(false);
                SleepDetailsChart sleepDetailsChart = this.barChart;
                Matrix matrixTouch = sleepDetailsChart.getViewPortHandler().getMatrixTouch();
                final SleepDayViewPage2 sleepDayViewPage2 = SleepDayViewPage2.this;
                HealthBarLineChartTouchListener healthBarLineChartTouchListener = new HealthBarLineChartTouchListener(sleepDetailsChart, matrixTouch, 3.0f, new HealthChartInterceptListener() { // from class: com.oplus.aiunit.vision.v2j
                    @Override // com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener
                    public final void onVerticalIntercept() {
                        SleepDayViewPage2.ChartPageAdapter.a.m(sleepDayViewPage2);
                    }
                });
                final SleepDayViewPage2 sleepDayViewPage22 = SleepDayViewPage2.this;
                healthBarLineChartTouchListener.setSleepChartClickListener(new HealthBarLineChartTouchListener.SleepChartClickListener() { // from class: com.oplus.aiunit.vision.w2j
                    @Override // com.heytap.health.core.widget.charts.listener.HealthBarLineChartTouchListener.SleepChartClickListener
                    public final void chartClick() {
                        SleepDayViewPage2.ChartPageAdapter.a.n(sleepDayViewPage22);
                    }
                });
                this.barChart.setOnTouchListener((ChartTouchListener) healthBarLineChartTouchListener);
                this.barChart.setOnChartValueSelectedListener(new b());
            }

            public final void o(boolean isMarkerVisible) {
                if (this.tvNoData.getVisibility() == 0) {
                    return;
                }
                int i = isMarkerVisible ? 4 : 0;
                if (i == this.tvSleepTime.getVisibility()) {
                    return;
                }
                this.tvSleepTime.setVisibility(i);
                this.tvAllSleepTitle.setVisibility(i);
                if (this.showSleepStatus) {
                    this.tvSleepStatus.setVisibility(i);
                }
            }
        }

        public ChartPageAdapter() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static final void c(Ref.ObjectRef objectRef, ChartPageAdapter chartPageAdapter) {
            if (((SleepDetailsChart) objectRef.element).hasData()) {
                View view = chartPageAdapter.currentView;
                Intrinsics.checkNotNull(view);
                if (view.getVisibility() == 0) {
                    ((SleepDetailsChart) objectRef.element).show();
                }
            }
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final View getCurrentView() {
            return this.currentView;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup container, int position, @NotNull Object object) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(object, "object");
            View view = (View) object;
            f2b.c("SleepDayViewPage2", "destroyItem:" + position + " mViewCache size:" + SleepDayViewPage2.this.mViewCache.size() + " :" + view.hashCode());
            container.removeView(view);
            SleepDayViewPage2.this.mViewCache.add(view);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return SleepDayViewPage2.this.dayTimeList.size();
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
            long jLongValue = ((Number) SleepDayViewPage2.this.dayTimeList.get(position)).longValue();
            f2b.c("SleepDayViewPage2", "instantiateItem:" + position + " mViewCache size:" + SleepDayViewPage2.this.mViewCache.size() + ", timestamp:" + wv8.a.x(jLongValue, "yyyy-MM-dd HH:mm:ss"));
            SleepDayBean sleepDayBean = null;
            int i = 0;
            if (SleepDayViewPage2.this.mViewCache.isEmpty()) {
                LayoutInflater layoutInflater = SleepDayViewPage2.this.mLayoutInflater;
                if (layoutInflater == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLayoutInflater");
                    layoutInflater = null;
                }
                viewInflate = layoutInflater.inflate(R$layout.health_sleep_day_viewpage_view, (ViewGroup) null, false);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                aVar = new a(this, viewInflate);
                viewInflate.setTag(aVar);
            } else {
                viewInflate = (View) SleepDayViewPage2.this.mViewCache.get(0);
                SleepDayViewPage2.this.mViewCache.remove(0);
                Object tag = viewInflate.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.heytap.health.sleep.day.view.SleepDayViewPage2.ChartPageAdapter.ViewHolder");
                f2b.c("SleepDayViewPage2", "reuse :" + viewInflate.hashCode());
                aVar = (a) tag;
            }
            List list = SleepDayViewPage2.this.dataList;
            if (list != null) {
                int size = list.size();
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    SleepDayBean sleepDayBean2 = (SleepDayBean) list.get(i);
                    if (sleepDayBean2.getTimestamp() == jLongValue) {
                        sleepDayBean = sleepDayBean2;
                        break;
                    }
                    i++;
                }
            }
            aVar.h(sleepDayBean);
            container.addView(viewInflate);
            return viewInflate;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View view, @NotNull Object object) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(object, "object");
            return Intrinsics.areEqual(view, object);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v10, types: [T, android.view.View, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v16, types: [T, android.view.View, java.lang.Object] */
        @Override // androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(@NotNull ViewGroup container, int position, @NotNull Object object) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(object, "object");
            super.setPrimaryItem(container, position, object);
            View view = (View) object;
            view.setVisibility(0);
            if (!Intrinsics.areEqual(this.currentView, view)) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                View view2 = this.currentView;
                if (view2 != null) {
                    Intrinsics.checkNotNull(view2);
                    view2.setVisibility(4);
                    View view3 = this.currentView;
                    Intrinsics.checkNotNull(view3);
                    ?? FindViewById = view3.findViewById(R$id.chart_sleep_daily);
                    Intrinsics.checkNotNullExpressionValue(FindViewById, "findViewById(...)");
                    objectRef.element = FindViewById;
                    ((SleepDetailsChart) FindViewById).reset();
                }
                this.currentView = view;
                Intrinsics.checkNotNull(view);
                ?? FindViewById2 = view.findViewById(R$id.chart_sleep_daily);
                Intrinsics.checkNotNullExpressionValue(FindViewById2, "findViewById(...)");
                objectRef.element = FindViewById2;
                if (((SleepDetailsChart) FindViewById2).hasData()) {
                    ((SleepDetailsChart) objectRef.element).show();
                    return;
                } else {
                    ((SleepDetailsChart) objectRef.element).post(new Runnable() { // from class: com.oplus.aiunit.vision.r2j
                        @Override // java.lang.Runnable
                        public final void run() {
                            SleepDayViewPage2.ChartPageAdapter.c(objectRef, this);
                        }
                    });
                    return;
                }
            }
            View view4 = this.currentView;
            if (view4 != null) {
                Intrinsics.checkNotNull(view4);
                view4.setVisibility(0);
                View view5 = this.currentView;
                Intrinsics.checkNotNull(view5);
                SleepDetailsChart sleepDetailsChart = (SleepDetailsChart) view5.findViewById(R$id.chart_sleep_daily);
                f2b.c("SleepDayViewPage2", "setPrimaryItem phaseY:" + sleepDetailsChart.getPhaseY() + ", hasData:" + sleepDetailsChart.hasData() + ", isAnimating:" + sleepDetailsChart.isAnimating());
                if (sleepDetailsChart.hasData()) {
                    if (sleepDetailsChart.getPhaseY() <= 0.0f || (!sleepDetailsChart.isAnimating() && sleepDetailsChart.getPhaseY() < 1.0f)) {
                        sleepDetailsChart.show();
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepDayViewPage2(@NotNull Context context) throws Resources.NotFoundException {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dayTimeList = new ArrayList();
        this.mViewCache = new ArrayList();
        k(context);
    }

    private final void k(Context context) throws Resources.NotFoundException {
        this.mContext = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.mLayoutInflater = layoutInflaterFrom;
        ChartPageAdapter chartPageAdapter = new ChartPageAdapter();
        this.mChartPageAdapter = chartPageAdapter;
        setAdapter(chartPageAdapter);
        this.sleepTransform = new vfj();
    }

    public static final void m(SleepDayViewPage2 sleepDayViewPage2) {
        sleepDayViewPage2.j();
    }

    @NotNull
    public final List<Long> getData() {
        return this.dayTimeList;
    }

    public final void i() {
        ChartPageAdapter chartPageAdapter = this.mChartPageAdapter;
        if (chartPageAdapter != null) {
            Intrinsics.checkNotNull(chartPageAdapter);
            View currentView = chartPageAdapter.getCurrentView();
            if (currentView != null) {
                ((SleepDetailsChart) currentView.findViewById(R$id.chart_sleep_daily)).reset();
            }
        }
    }

    public final void j() {
        ChartPageAdapter chartPageAdapter = this.mChartPageAdapter;
        if (chartPageAdapter != null) {
            Intrinsics.checkNotNull(chartPageAdapter);
            View currentView = chartPageAdapter.getCurrentView();
            if (currentView != null) {
                ((SleepDetailsChart) currentView.findViewById(R$id.chart_sleep_daily)).show();
            }
        }
    }

    public final void l(@NotNull List<SleepDayBean> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.dataList = dataList;
        ChartPageAdapter chartPageAdapter = this.mChartPageAdapter;
        if (chartPageAdapter != null) {
            chartPageAdapter.notifyDataSetChanged();
        }
        post(new Runnable() { // from class: com.oplus.aiunit.vision.q2j
            @Override // java.lang.Runnable
            public final void run() {
                SleepDayViewPage2.m(this.i);
            }
        });
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            getParent().requestDisallowInterceptTouchEvent(true);
            return super.onInterceptTouchEvent(ev);
        } catch (Exception e) {
            f2b.g("SleepDayViewPage2", "sleep viewPage onInterceptTouchEvent:" + e);
            return false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) throws Resources.NotFoundException {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(RangesKt.coerceAtLeast((View.MeasureSpec.getSize(widthMeasureSpec) - getPaddingLeft()) - getPaddingRight(), 0), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int childCount = getChildCount();
        int iMax = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
            }
        }
        super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(iMax + getPaddingTop() + getPaddingBottom(), getMinimumHeight()), 1073741824));
    }

    public final void setData(@NotNull List<Long> dataList) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        int size = this.dayTimeList.size();
        this.dayTimeList.clear();
        this.dayTimeList.addAll(dataList);
        if (this.mChartPageAdapter == null || size != dataList.size()) {
            ChartPageAdapter chartPageAdapter = new ChartPageAdapter();
            this.mChartPageAdapter = chartPageAdapter;
            setAdapter(chartPageAdapter);
        } else {
            ChartPageAdapter chartPageAdapter2 = this.mChartPageAdapter;
            if (chartPageAdapter2 != null) {
                chartPageAdapter2.notifyDataSetChanged();
            }
        }
    }

    public final void setFamilyConfig(@Nullable FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean) {
        this.familyMoreDataDetailConfigBean = familyMoreDataDetailConfigBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepDayViewPage2(@NotNull Context context, @Nullable AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dayTimeList = new ArrayList();
        this.mViewCache = new ArrayList();
        k(context);
    }
}
