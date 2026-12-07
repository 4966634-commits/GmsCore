package com.heytap.health.wrist_temperature.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.DashPathEffect;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.wrist_temperature.R$id;
import com.heytap.health.wrist_temperature.R$layout;
import com.heytap.health.wrist_temperature.R$string;
import com.heytap.health.wrist_temperature.ui.WristDayChart;
import com.heytap.health.wrist_temperature.view.WristTemperatureChart;
import com.oplus.aiunit.vision.WristValue;
import com.oplus.aiunit.vision.a1o;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iwp;
import com.oplus.aiunit.vision.jwp;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002HIB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001cJ\u0019\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010\"R$\u0010(\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010\u0005R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001c\u00100\u001a\b\u0018\u00010-R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00100\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R$\u00109\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u0010\u000eR$\u0010A\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010G\u001a\u00020B8\u0006X\u0086D¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristDayChart;", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "e", "Lcom/heytap/health/wrist_temperature/ui/WristDayChart$a;", "listener", "f", "(Lcom/heytap/health/wrist_temperature/ui/WristDayChart$a;)V", "", "Lcom/oplus/aiunit/vision/jwp;", "dataList", "setData", "(Ljava/util/List;)V", "", "getData", "()Ljava/util/List;", "", "position", "g", "(I)V", "c", "()V", "d", "Landroid/view/MotionEvent;", "ev", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "mContext", "Landroid/view/LayoutInflater;", "j", "Landroid/view/LayoutInflater;", "mLayoutInflater", "Lcom/heytap/health/wrist_temperature/ui/WristDayChart$PagerChartAdapter;", "k", "Lcom/heytap/health/wrist_temperature/ui/WristDayChart$PagerChartAdapter;", "mAdapter", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "mDayBeanList", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/wrist_temperature/ui/WristDayChart$a;", "getMChartListener", "()Lcom/heytap/health/wrist_temperature/ui/WristDayChart$a;", "setMChartListener", "mChartListener", "Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;", "n", "Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;", "getMChart", "()Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;", "setMChart", "(Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;)V", "mChart", "", "o", UserInfo.SEX_FEMALE, "getDEFAULT_AXIS_MAX", "()F", "DEFAULT_AXIS_MAX", "PagerChartAdapter", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WristDayChart extends ViewPager {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Context mContext;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public LayoutInflater mLayoutInflater;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public PagerChartAdapter mAdapter;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<jwp> mDayBeanList;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public a mChartListener;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public WristTemperatureChart mChart;

    /* renamed from: o, reason: from kotlin metadata */
    public final float DEFAULT_AXIS_MAX;

    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010!\u001a\u00020 2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\b!\u0010\"J#\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010)R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010+R \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010.R\u0016\u00101\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u00100¨\u00062"}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristDayChart$PagerChartAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "<init>", "(Lcom/heytap/health/wrist_temperature/ui/WristDayChart;)V", "", "getCount", "()I", "Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;", "c", "()Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;", "position", "", "e", "(I)V", "Landroid/view/View;", "view", "", "object", "", "isViewFromObject", "(Landroid/view/View;Ljava/lang/Object;)Z", "getItemPosition", "(Ljava/lang/Object;)I", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "instantiateItem", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "destroyItem", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "", "Lcom/oplus/aiunit/vision/szp;", "dataList", "", "d", "(Ljava/util/List;)F", "wristValueList", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(I)Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;", "Ljava/util/LinkedList;", "Ljava/util/LinkedList;", "mViewCache", "", "Ljava/util/Map;", "mInstantiatedViews", "I", "mCurrentPosition", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PagerChartAdapter extends PagerAdapter {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final LinkedList<View> mViewCache = new LinkedList<>();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Map<Integer, View> mInstantiatedViews = new HashMap();

        /* renamed from: c, reason: from kotlin metadata */
        public int mCurrentPosition = -1;

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristDayChart$PagerChartAdapter$a;", "", "Landroid/view/View;", "contentView", "<init>", "(Lcom/heytap/health/wrist_temperature/ui/WristDayChart$PagerChartAdapter;Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/jwp;", "wristDayBean", "", "c", "(Lcom/oplus/aiunit/vision/jwp;)V", "Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;", "getMChart", "()Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;", "setMChart", "(Lcom/heytap/health/wrist_temperature/view/WristTemperatureChart;)V", "mChart", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public final class a {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public WristTemperatureChart mChart;
            public final /* synthetic */ PagerChartAdapter b;

            @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/wrist_temperature/ui/WristDayChart$PagerChartAdapter$a$a", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.wrist_temperature.ui.WristDayChart$PagerChartAdapter$a$a, reason: collision with other inner class name */
            public static final class C0460a implements OnChartValueSelectedListener {
                public final /* synthetic */ WristDayChart a;

                public C0460a(WristDayChart wristDayChart) {
                    this.a = wristDayChart;
                }

                @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
                public void onNothingSelected() {
                    a mChartListener = this.a.getMChartListener();
                    if (mChartListener != null) {
                        mChartListener.onNothingSelected();
                    }
                }

                @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
                public void onValueSelected(Entry e, Highlight h) {
                    a mChartListener = this.a.getMChartListener();
                    if (mChartListener != null) {
                        mChartListener.b0();
                    }
                }
            }

            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/wrist_temperature/ui/WristDayChart$PagerChartAdapter$a$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class b extends MarkerViewValueFormatter {
                public final /* synthetic */ WristDayChart a;

                public b(WristDayChart wristDayChart) {
                    this.a = wristDayChart;
                }

                @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
                public String getContentLabel(Entry entry) {
                    Intrinsics.checkNotNullParameter(entry, "entry");
                    String strF = iwp.INSTANCE.f(entry.getY(), this.a.getContext());
                    if (a1o.a.b()) {
                        return strF + this.a.getContext().getString(R$string.health_wrist_temperature_unit_f);
                    }
                    return strF + this.a.getContext().getString(R$string.health_wrist_temperature_unit);
                }

                @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
                public String getTitleLabel(Entry entry) {
                    Intrinsics.checkNotNullParameter(entry, "entry");
                    Object data = entry.getData();
                    if (data instanceof TimeStampedData) {
                        Object data2 = entry.getData();
                        Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                        String strD = op9.d(((TimeStampedData) data2).getTimestamp(), "HH:mm");
                        Intrinsics.checkNotNull(strD);
                        return strD;
                    }
                    if (!(data instanceof TimeStampedCandleData)) {
                        return "anything";
                    }
                    Object data3 = entry.getData();
                    Intrinsics.checkNotNull(data3, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedCandleData");
                    String strD2 = op9.d(((TimeStampedCandleData) data3).getTimestamp(), "HH:mm");
                    Intrinsics.checkNotNull(strD2);
                    return strD2;
                }
            }

            public a(@NotNull PagerChartAdapter pagerChartAdapter, View contentView) {
                Intrinsics.checkNotNullParameter(contentView, "contentView");
                this.b = pagerChartAdapter;
                View viewFindViewById = contentView.findViewById(R$id.health_wrist_chart_day);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.mChart = (WristTemperatureChart) viewFindViewById;
            }

            public static final String d(WristTemperatureChart wristTemperatureChart, int i, double d) {
                return DateFormat.format("HH:mm", new Date((long) (d * wristTemperatureChart.getXAxisTimeUnit().getUnit()))).toString();
            }

            public static final String e(WristDayChart wristDayChart, int i, double d) {
                return d == AudioStats.AUDIO_AMPLITUDE_NONE ? "基线" : iwp.INSTANCE.f((float) d, wristDayChart.getContext());
            }

            public final void c(@NotNull jwp wristDayBean) {
                Intrinsics.checkNotNullParameter(wristDayBean, "wristDayBean");
                final WristTemperatureChart wristTemperatureChart = this.mChart;
                PagerChartAdapter pagerChartAdapter = this.b;
                final WristDayChart wristDayChart = WristDayChart.this;
                CommonMarkerView commonMarkerView = new CommonMarkerView(wristTemperatureChart.getContext(), new b(wristDayChart));
                wristTemperatureChart.setMarker(commonMarkerView);
                commonMarkerView.setChartView(wristTemperatureChart);
                wristTemperatureChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.kwp
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i, double d) {
                        return WristDayChart.PagerChartAdapter.a.d(wristTemperatureChart, i, d);
                    }
                });
                wristTemperatureChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.lwp
                    @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                    public final String getAxisLabel(int i, double d) {
                        return WristDayChart.PagerChartAdapter.a.e(wristDayChart, i, d);
                    }
                });
                wristTemperatureChart.setDrawZeroGridLine(true);
                wristTemperatureChart.setOnChartValueSelectedListener(new C0460a(wristDayChart));
                wristTemperatureChart.getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{oth.a(wristTemperatureChart.getContext(), 3.0f), oth.a(wristTemperatureChart.getContext(), 3.0f)}, 0.0f));
                float fE = oth.e(wristDayChart.getContext());
                Context context = wristDayChart.getContext();
                Intrinsics.checkNotNull(context);
                float fDip = fE - UIUtil.dip(context, 67.0f);
                float fE2 = oth.e(wristDayChart.getContext()) / 2;
                Context context2 = wristDayChart.getContext();
                Intrinsics.checkNotNull(context2);
                wristTemperatureChart.setGridLinePos(new float[]{0.0f, fDip, fE2 - UIUtil.dip(context2, 33.0f)});
                wristTemperatureChart.setXAxisTimeUnit(TimeUnit.MINUTE);
                wristTemperatureChart.getXAxis().setLabelCount(2);
                float default_axis_max = wristDayChart.getDEFAULT_AXIS_MAX();
                List<WristValue> listC = wristDayBean.c();
                if (listC != null) {
                    default_axis_max = pagerChartAdapter.d(listC);
                }
                wristTemperatureChart.setYAxisRightValues(new float[]{-default_axis_max, 0.0f, default_axis_max});
                wristTemperatureChart.setChartType(0);
                wristTemperatureChart.setTimeXAxisMinimum(wristDayBean.getStartTimestamp());
                wristTemperatureChart.setTimeXAxisMaximum(wristDayBean.getEndTimestamp());
                wristTemperatureChart.setEntryData(pagerChartAdapter.a(wristDayBean.c()));
                List<WristValue> listC2 = wristDayBean.c();
                if (listC2 != null) {
                    if (listC2.size() == 1 && listC2.get(0).getValue() == -10000.0f) {
                        wristTemperatureChart.setIfDrawMask(false);
                    } else {
                        wristTemperatureChart.setIfDrawMask(true);
                    }
                }
            }
        }

        public PagerChartAdapter() {
        }

        @NotNull
        public final List<TimeStampedData> a(@Nullable List<WristValue> wristValueList) {
            if (wristValueList == null) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            int size = wristValueList.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(new TimeStampedData(wristValueList.get(i).getStartTimestamp(), wristValueList.get(i).getValue()));
            }
            return arrayList;
        }

        public final WristTemperatureChart b(int position) {
            View view = this.mInstantiatedViews.get(Integer.valueOf(position));
            if (view != null) {
                return (WristTemperatureChart) view.findViewById(R$id.health_wrist_chart_day);
            }
            return null;
        }

        @Nullable
        public final WristTemperatureChart c() {
            View view = this.mInstantiatedViews.get(Integer.valueOf(this.mCurrentPosition));
            if (view != null) {
                return (WristTemperatureChart) view.findViewById(R$id.health_wrist_chart_day);
            }
            return null;
        }

        public final float d(@NotNull List<WristValue> dataList) {
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            int default_axis_max = (int) WristDayChart.this.getDEFAULT_AXIS_MAX();
            int i = -default_axis_max;
            int size = dataList.size();
            for (int i2 = 0; i2 < size; i2++) {
                float value = dataList.get(i2).getValue();
                if (value != -10000.0f && value != 10000.0f) {
                    if (value > default_axis_max) {
                        default_axis_max = value % ((float) 2) == 0.0f ? (int) value : ((((int) value) / 2) + 1) * 2;
                    }
                    if (value < i) {
                        i = value % ((float) 2) == 0.0f ? (int) value : ((((int) value) / 2) - 1) * 2;
                    }
                }
            }
            int i3 = -i;
            if (i3 > default_axis_max) {
                default_axis_max = i3;
            }
            return default_axis_max;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup container, int position, @NotNull Object object) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(object, "object");
            View view = (View) object;
            container.removeView(view);
            this.mViewCache.add(view);
            this.mInstantiatedViews.remove(Integer.valueOf(position));
        }

        public final void e(int position) {
            WristTemperatureChart wristTemperatureChartB = b(position);
            if (wristTemperatureChartB != null) {
                wristTemperatureChartB.animateShow();
            }
            this.mCurrentPosition = position;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return WristDayChart.this.mDayBeanList.size();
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
            if (this.mViewCache.isEmpty()) {
                LayoutInflater layoutInflater = WristDayChart.this.mLayoutInflater;
                Intrinsics.checkNotNull(layoutInflater);
                viewInflate = layoutInflater.inflate(R$layout.health_wrist_temperature_daychart_layout, (ViewGroup) null, false);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                WristDayChart.this.setMChart((WristTemperatureChart) viewInflate.findViewById(R$id.health_wrist_chart_day));
                aVar = new a(this, viewInflate);
                viewInflate.setTag(aVar);
            } else {
                View viewRemoveFirst = this.mViewCache.removeFirst();
                Intrinsics.checkNotNullExpressionValue(viewRemoveFirst, "removeFirst(...)");
                viewInflate = viewRemoveFirst;
                Object tag = viewInflate.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.heytap.health.wrist_temperature.ui.WristDayChart.PagerChartAdapter.ViewHolder");
                aVar = (a) tag;
            }
            aVar.c((jwp) WristDayChart.this.mDayBeanList.get(position));
            container.addView(viewInflate);
            this.mInstantiatedViews.put(Integer.valueOf(position), viewInflate);
            return viewInflate;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View view, @NotNull Object object) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(object, "object");
            return Intrinsics.areEqual(view, object);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/heytap/health/wrist_temperature/ui/WristDayChart$a;", "", "", "b0", "()V", "onNothingSelected", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void b0();

        void onNothingSelected();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WristDayChart(@NotNull Context context) throws Resources.NotFoundException {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mDayBeanList = new ArrayList();
        this.DEFAULT_AXIS_MAX = 2.0f;
        e(context);
    }

    private final void e(Context context) throws Resources.NotFoundException {
        this.mContext = context;
        this.mLayoutInflater = LayoutInflater.from(context);
        PagerChartAdapter pagerChartAdapter = new PagerChartAdapter();
        this.mAdapter = pagerChartAdapter;
        setAdapter(pagerChartAdapter);
    }

    public final void c() {
        PagerChartAdapter pagerChartAdapter = this.mAdapter;
        WristTemperatureChart wristTemperatureChartC = pagerChartAdapter != null ? pagerChartAdapter.c() : null;
        if (wristTemperatureChartC != null) {
            wristTemperatureChartC.animateShow();
        }
    }

    public final void d() {
        PagerChartAdapter pagerChartAdapter = this.mAdapter;
        WristTemperatureChart wristTemperatureChartC = pagerChartAdapter != null ? pagerChartAdapter.c() : null;
        if (wristTemperatureChartC != null) {
            wristTemperatureChartC.reset();
        }
    }

    public final void f(@NotNull a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mChartListener = listener;
    }

    public final void g(int position) {
        PagerChartAdapter pagerChartAdapter = this.mAdapter;
        if (pagerChartAdapter != null) {
            pagerChartAdapter.e(position);
        }
    }

    public final float getDEFAULT_AXIS_MAX() {
        return this.DEFAULT_AXIS_MAX;
    }

    @NotNull
    public final List<jwp> getData() {
        return this.mDayBeanList;
    }

    @Nullable
    public final WristTemperatureChart getMChart() {
        return this.mChart;
    }

    @Nullable
    public final a getMChartListener() {
        return this.mChartListener;
    }

    @Nullable
    public final Context getMContext() {
        return this.mContext;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent ev) {
        try {
            getParent().requestDisallowInterceptTouchEvent(true);
            return super.onInterceptTouchEvent(ev);
        } catch (Exception e) {
            f2b.f("sleep viewPage onInterceptTouchEvent:" + e);
            return false;
        }
    }

    public final void setData(@NotNull List<jwp> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.mDayBeanList.clear();
        this.mDayBeanList.addAll(dataList);
        PagerChartAdapter pagerChartAdapter = this.mAdapter;
        if (pagerChartAdapter != null) {
            pagerChartAdapter.notifyDataSetChanged();
        }
    }

    public final void setMChart(@Nullable WristTemperatureChart wristTemperatureChart) {
        this.mChart = wristTemperatureChart;
    }

    public final void setMChartListener(@Nullable a aVar) {
        this.mChartListener = aVar;
    }

    public final void setMContext(@Nullable Context context) {
        this.mContext = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WristDayChart(@NotNull Context context, @Nullable AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mDayBeanList = new ArrayList();
        this.DEFAULT_AXIS_MAX = 2.0f;
        e(context);
    }
}
