package com.heytap.health.daily.ui.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.daily.R$color;
import com.heytap.health.daily.R$id;
import com.heytap.health.daily.R$layout;
import com.heytap.health.daily.R$plurals;
import com.heytap.health.daily.databinding.HealthDailyFragmentConsumptionDayBinding;
import com.heytap.health.daily.ui.ConsumptionHistoryActivity;
import com.heytap.health.daily.ui.fragment.DailyConsumptionDayFragment;
import com.heytap.health.daily.ui.itemview.CardMode;
import com.heytap.health.daily.utils.ConsumptionRecycleAttrHelper;
import com.heytap.health.daily.utils.ScrollMode;
import com.heytap.health.daily.view.DailyCustBarChart;
import com.heytap.health.daily.viewmodel.ConsumeStoreViewModel;
import com.heytap.health.daily.viewmodel.ConsumptionGoalViewModel;
import com.heytap.health.daily.viewmodel.ConsumptionHistoryViewModel;
import com.heytap.health.lib_chart.R$string;
import com.heytap.sports.utils.EvaluateHelper;
import com.oplus.aiunit.vision.ConsumptionDayBean;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.e04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.g9e;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pen;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.t14;
import com.oplus.aiunit.vision.u45;
import com.oplus.aiunit.vision.v14;
import com.oplus.aiunit.vision.w21;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.xfl;
import com.oplus.aiunit.vision.xt7;
import com.oplus.aiunit.vision.yfl;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u0086\u00012\u00020\u0001:\u0007@\u0087\u0001\u0088\u0001\u0089\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\b\u0018\u00010\u001bR\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u001f\u0010\"\u001a\u00020\u00042\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0003¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0003J+\u0010-\u001a\u00020,2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u0010\u0003J\u000f\u00100\u001a\u00020\u0007H\u0014¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00042\u0006\u00103\u001a\u000202H\u0014¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0004H\u0014¢\u0006\u0004\b6\u0010\u0003J\u0017\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u00020,H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00042\u0006\u0010:\u001a\u00020,H\u0016¢\u0006\u0004\b;\u00109J\u000f\u0010<\u001a\u00020\u0004H\u0016¢\u0006\u0004\b<\u0010\u0003J\u000f\u0010=\u001a\u00020\u0004H\u0016¢\u0006\u0004\b=\u0010\u0003J\u000f\u0010>\u001a\u00020\u0004H\u0016¢\u0006\u0004\b>\u0010\u0003J\u000f\u0010?\u001a\u00020\u0004H\u0016¢\u0006\u0004\b?\u0010\u0003J\u0017\u0010@\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010FR\u0016\u0010K\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010FR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010Q\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010PR \u0010V\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR&\u0010Y\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0W0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010UR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\r0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001c\u0010`\u001a\b\u0018\u00010]R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010c\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010i\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010CR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010q\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR$\u0010v\u001a\u00020\u00152\u0006\u0010r\u001a\u00020\u00158\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bs\u0010t\"\u0004\bu\u0010AR\u0016\u0010x\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010CR\u0014\u0010{\u001a\u00020j8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\by\u0010zR\u0014\u0010~\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}R\u0017\u0010\u0082\u0001\u001a\u00020\u007f8TX\u0094\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0017\u0010\u0085\u0001\u001a\u00020\r8TX\u0094\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u008a\u0001"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment;", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionBaseFragment;", "<init>", "()V", "", "k4", "z1", "", "position", "lastPosition", "", "h4", "(II)Z", "", "firstTime", "finalTime", "i4", "(JJ)V", "g4", "C3", "Z3", "Ljava/time/LocalDate;", "date", "", "B3", "(Ljava/time/LocalDate;)Ljava/lang/String;", CityBean.POS, "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$BaseVH;", "O3", "(I)Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$BaseVH;", "u1", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "sportDataDetails", "c4", "(Ljava/util/List;)V", "F3", "E3", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "h0", "()I", "Lcom/oplus/aiunit/vision/pen;", "timeStampedData", "S1", "(Lcom/oplus/aiunit/vision/pen;)V", "Z1", "view", "initView", "(Landroid/view/View;)V", "v", "onClick", "initData", "v1", "X1", "Y1", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "Q", "Z", "hasSetConsumptionGoalObserver", "R", "J", "startTime", ExifInterface.LONGITUDE_WEST, "totalCalorie", "X", "lastDataTimestamp", "Landroidx/recyclerview/widget/RecyclerView;", "Y", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "I", "currentPosition", "", "Lcom/heytap/databaseengine/model/SportDataStat;", "d0", "Ljava/util/Map;", "mDataStatMap", "", "e0", "mDataMap", "f0", "Ljava/util/List;", "mDataTimeList", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$ChartPageAdapter;", "g0", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$ChartPageAdapter;", "mAdapter", "", "Ljava/lang/Object;", "mLoadingTaskToken", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "i0", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "mPageLister", "j0", "mClickDate", "Lcom/heytap/health/daily/databinding/HealthDailyFragmentConsumptionDayBinding;", "k0", "Lcom/heytap/health/daily/databinding/HealthDailyFragmentConsumptionDayBinding;", "_binding", "Lcom/heytap/health/daily/viewmodel/ConsumptionHistoryViewModel;", "l0", "Lcom/heytap/health/daily/viewmodel/ConsumptionHistoryViewModel;", "mViewModel", "value", "m0", "Ljava/time/LocalDate;", "j4", "currentDate", "n0", "firstLoad", "M3", "()Lcom/heytap/health/daily/databinding/HealthDailyFragmentConsumptionDayBinding;", "bindingDay", "b4", "()Z", "isTodayData", "Lcom/heytap/health/daily/utils/ScrollMode;", "k1", "()Lcom/heytap/health/daily/utils/ScrollMode;", "scrollMode", "q1", "()J", "statStartTime", "o0", "ChartPageAdapter", "BaseVH", "ChartPageItemVH", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDailyConsumptionDayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DailyConsumptionDayFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,742:1\n774#2:743\n865#2,2:744\n1869#2,2:746\n1869#2,2:748\n1869#2,2:750\n774#2:753\n865#2,2:754\n1869#2,2:756\n46#3:752\n*S KotlinDebug\n*F\n+ 1 DailyConsumptionDayFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment\n*L\n475#1:743\n475#1:744,2\n475#1:746,2\n509#1:748,2\n515#1:750,2\n391#1:753\n391#1:754,2\n391#1:756,2\n235#1:752\n*E\n"})
/* loaded from: classes10.dex */
public final class DailyConsumptionDayFragment extends DailyConsumptionBaseFragment {

    /* renamed from: o0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: Q, reason: from kotlin metadata */
    public boolean hasSetConsumptionGoalObserver;

    /* renamed from: R, reason: from kotlin metadata */
    public long startTime;

    /* renamed from: W, reason: from kotlin metadata */
    public long totalCalorie;

    /* renamed from: X, reason: from kotlin metadata */
    public long lastDataTimestamp;

    /* renamed from: Y, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* renamed from: Z, reason: from kotlin metadata */
    public int currentPosition = -1;

    /* renamed from: d0, reason: from kotlin metadata */
    @NotNull
    public final Map<Long, SportDataStat> mDataStatMap = new LinkedHashMap();

    /* renamed from: e0, reason: from kotlin metadata */
    @NotNull
    public final Map<Long, List<TimeStampedData>> mDataMap = new LinkedHashMap();

    /* renamed from: f0, reason: from kotlin metadata */
    @NotNull
    public final List<Long> mDataTimeList = new ArrayList();

    /* renamed from: g0, reason: from kotlin metadata */
    @Nullable
    public ChartPageAdapter mAdapter;

    /* renamed from: h0, reason: from kotlin metadata */
    @Nullable
    public Object mLoadingTaskToken;

    /* renamed from: i0, reason: from kotlin metadata */
    @Nullable
    public ViewPager2.OnPageChangeCallback mPageLister;

    /* renamed from: j0, reason: from kotlin metadata */
    public boolean mClickDate;

    /* renamed from: k0, reason: from kotlin metadata */
    @Nullable
    public HealthDailyFragmentConsumptionDayBinding _binding;

    /* renamed from: l0, reason: from kotlin metadata */
    @Nullable
    public ConsumptionHistoryViewModel mViewModel;

    /* renamed from: m0, reason: from kotlin metadata */
    @NotNull
    public LocalDate currentDate;

    /* renamed from: n0, reason: from kotlin metadata */
    public boolean firstLoad;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b¦\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH&¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$BaseVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment;Landroid/view/View;)V", "", "position", "", "H", "(I)V", "G", "()V", "I", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public abstract class BaseVH extends RecyclerView.ViewHolder {
        public final /* synthetic */ DailyConsumptionDayFragment i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BaseVH(@NotNull DailyConsumptionDayFragment dailyConsumptionDayFragment, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.i = dailyConsumptionDayFragment;
        }

        public abstract void G();

        public abstract void H(int position);

        public abstract void I();
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$ChartPageAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$BaseVH;", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment;", "<init>", "(Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$BaseVH;", "holder", "position", "", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$BaseVH;I)V", "getItemCount", "()I", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ChartPageAdapter extends RecyclerView.Adapter<BaseVH> {
        public ChartPageAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return DailyConsumptionDayFragment.this.mDataTimeList.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull BaseVH holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.H(position);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public BaseVH onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.health_daily_vp_item_consumption_day_chart, parent, false);
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = -1;
                viewInflate.setLayoutParams(layoutParams);
            } else {
                viewInflate.setLayoutParams(new RecyclerView.LayoutParams(-1, -1));
            }
            DailyConsumptionDayFragment dailyConsumptionDayFragment = DailyConsumptionDayFragment.this;
            Intrinsics.checkNotNull(viewInflate);
            return new ChartPageItemVH(dailyConsumptionDayFragment, viewInflate);
        }
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u001c\u0010\u001b\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001f\u001a\n \u0018*\u0004\u0018\u00010\u001c0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$ChartPageItemVH;", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$BaseVH;", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment;Landroid/view/View;)V", "Lcom/heytap/health/core/widget/charts/HealthBarChart;", "chart", "", "highlightX", "", "isLongPressed", "", "M", "(Lcom/heytap/health/core/widget/charts/HealthBarChart;FZ)V", "", "position", "H", "(I)V", "G", "()V", "I", "Lcom/heytap/health/daily/view/DailyCustBarChart;", "kotlin.jvm.PlatformType", "j", "Lcom/heytap/health/daily/view/DailyCustBarChart;", "itemBarChart", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "itemTvTotalCalorie", "Lcom/oplus/aiunit/vision/w21;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/w21;", "barChartAttrHelper", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDailyConsumptionDayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DailyConsumptionDayFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$ChartPageItemVH\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,742:1\n1563#2:743\n1634#2,3:744\n774#2:747\n865#2,2:748\n*S KotlinDebug\n*F\n+ 1 DailyConsumptionDayFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$ChartPageItemVH\n*L\n667#1:743\n667#1:744,3\n670#1:747\n670#1:748,2\n*E\n"})
    public final class ChartPageItemVH extends BaseVH {

        /* renamed from: j, reason: from kotlin metadata */
        public final DailyCustBarChart itemBarChart;

        /* renamed from: k, reason: from kotlin metadata */
        public final TextView itemTvTotalCalorie;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final w21 barChartAttrHelper;
        public final /* synthetic */ DailyConsumptionDayFragment m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChartPageItemVH(@NotNull DailyConsumptionDayFragment dailyConsumptionDayFragment, final View itemView) {
            super(dailyConsumptionDayFragment, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.m = dailyConsumptionDayFragment;
            final DailyCustBarChart itemBarChart = (DailyCustBarChart) itemView.findViewById(R$id.bar_chart);
            this.itemBarChart = itemBarChart;
            this.itemTvTotalCalorie = (TextView) itemView.findViewById(R$id.tv_total_calorie);
            itemBarChart.initLifecycle(dailyConsumptionDayFragment);
            Intrinsics.checkNotNullExpressionValue(itemBarChart, "itemBarChart");
            w21 w21Var = new w21(itemBarChart);
            this.barChartAttrHelper = w21Var;
            w21Var.l();
            w21Var.k(new Function4() { // from class: com.oplus.aiunit.vision.ou4
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return DailyConsumptionDayFragment.ChartPageItemVH.J(((Float) obj).floatValue(), ((Float) obj2).floatValue(), ((Long) obj3).longValue(), ((Long) obj4).longValue());
                }
            }, new Function2() { // from class: com.oplus.aiunit.vision.pu4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DailyConsumptionDayFragment.ChartPageItemVH.L(this.i, itemBarChart, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                }
            }, new Function0() { // from class: com.oplus.aiunit.vision.qu4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DailyConsumptionDayFragment.ChartPageItemVH.K(itemView);
                }
            });
        }

        public static Unit J(float f, float f2, long j, long j2) {
            return Unit.INSTANCE;
        }

        public static Unit K(View view) {
            ((Group) view.findViewById(R$id.header_msg_group)).setVisibility(4);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static Unit L(ChartPageItemVH chartPageItemVH, DailyCustBarChart dailyCustBarChart, float f, float f2) {
            if (chartPageItemVH.barChartAttrHelper.q(f, f2) || chartPageItemVH.barChartAttrHelper.s(f, f2, 1.0f) == -1.0f) {
                Intrinsics.checkNotNull(dailyCustBarChart);
                N(chartPageItemVH, dailyCustBarChart, -1.0f, false, 4, null);
            } else {
                float fS = chartPageItemVH.barChartAttrHelper.s(f, f2, 1.0f);
                BarEntry barEntry = (BarEntry) ((IBarDataSet) ((BarData) dailyCustBarChart.getData()).getDataSetByIndex(0)).getEntryForXValue(fS, 0.0f);
                f2b.o("DailyConsumptionDayFragment", "final highlightX:" + fS + ",find highlightX:" + barEntry.getX());
                Intrinsics.checkNotNull(dailyCustBarChart);
                N(chartPageItemVH, dailyCustBarChart, fS == barEntry.getX() ? fS : -1.0f, false, 4, null);
            }
            return Unit.INSTANCE;
        }

        private final void M(HealthBarChart chart, float highlightX, boolean isLongPressed) {
            Group group = (Group) this.itemView.findViewById(R$id.header_msg_group);
            if (highlightX == -1.0f) {
                f2b.o("DailyConsumptionDayFragment", "***** showHeader *****");
                group.setVisibility(0);
                chart.highlightValue((Highlight) null, false);
                chart.setHighlightPerTapEnabled(false);
                return;
            }
            f2b.o("DailyConsumptionDayFragment", "***** showhighlight ****");
            group.setVisibility(4);
            chart.highlightValue(highlightX, 0);
            if (!isLongPressed) {
                chart.animateMarker(false);
            }
            chart.setHighlightPerTapEnabled(false);
        }

        public static /* synthetic */ void N(ChartPageItemVH chartPageItemVH, HealthBarChart healthBarChart, float f, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                f = -1.0f;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            chartPageItemVH.M(healthBarChart, f, z);
        }

        @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionDayFragment.BaseVH
        public void G() {
            f2b.c("DailyConsumptionDayFragment", "animate itemBarChart");
            this.itemBarChart.animateWaveY();
        }

        @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionDayFragment.BaseVH
        public void H(int position) throws Resources.NotFoundException {
            String quantityString;
            Resources resources;
            long jLongValue = ((Number) this.m.mDataTimeList.get(position)).longValue();
            List list = (List) this.m.mDataMap.get(Long.valueOf(jLongValue));
            if (list == null) {
                return;
            }
            Object obj = this.m.mLoadingTaskToken;
            if (obj != null) {
                ThreadUtils.removeTask(obj);
            }
            this.m.M3().j.setVisibility(8);
            if (list.isEmpty()) {
                this.itemBarChart.setVisibility(4);
                return;
            }
            this.itemBarChart.setVisibility(0);
            DailyCustBarChart dailyCustBarChart = this.itemBarChart;
            dailyCustBarChart.setXStart(dailyCustBarChart.getXAxisTimeUnit().timeStampToUnitDouble(((TimeStampedData) list.get(0)).getTimestamp()));
            int iB = xt7.b(R$color.lib_core_charts_daily_consumption_primary_color);
            DailyCustBarChart dailyCustBarChart2 = this.itemBarChart;
            List<TimeStampedData> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            float f = -0.5f;
            for (TimeStampedData timeStampedData : list2) {
                float f2 = f + 0.5f;
                arrayList.add(new HealthSingleBarEntry(f2, timeStampedData.getY(), timeStampedData, timeStampedData.getColor() != 0 ? iB : 0, timeStampedData.getGradientColor()));
                f = f2;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (((HealthSingleBarEntry) obj2).getY() > 0.0f) {
                    arrayList2.add(obj2);
                }
            }
            dailyCustBarChart2.setEntryList(arrayList2);
            this.itemBarChart.e(((TimeStampedData) CollectionsKt.first(list)).getTimestamp(), ((TimeStampedData) CollectionsKt.last(list)).getTimestamp(), 0.0f, ScrollMode.DAY);
            SportDataStat sportDataStat = (SportDataStat) this.m.mDataStatMap.get(Long.valueOf(jLongValue));
            long totalCalories = sportDataStat != null ? sportDataStat.getTotalCalories() : 0L;
            if (totalCalories == 0) {
                this.itemTvTotalCalorie.setTextSize(24.0f);
                this.itemTvTotalCalorie.setText(xt7.f(R$string.lib_core_no_data));
            } else {
                if (fwk.K()) {
                    Context context = this.m.getContext();
                    if (context == null || (resources = context.getResources()) == null) {
                        quantityString = null;
                    } else {
                        int i = (int) (totalCalories / 1000);
                        quantityString = resources.getQuantityString(R$plurals.health_daily_activity_kilojoule, i, Integer.valueOf(i));
                    }
                } else {
                    quantityString = xt7.g(com.heytap.health.daily.R$string.health_daily_calorie, c3d.h((int) (totalCalories / 1000)));
                }
                this.itemTvTotalCalorie.setTextSize(14.0f);
                this.itemTvTotalCalorie.setText(new g9e.a(this.m.getContext(), quantityString).i(ViewCompat.MEASURED_STATE_MASK).j(2).l(oth.n(this.m.getContext(), 34.0f)).h().a());
            }
            I();
        }

        @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionDayFragment.BaseVH
        public void I() {
            ChartAnimator animator = this.itemBarChart.getAnimator();
            if (animator instanceof CustomChartAnimator) {
                ((CustomChartAnimator) animator).resetChartYAxisToZeroState();
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$a;", "", "<init>", "()V", "Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment;", "", "TAG", "Ljava/lang/String;", "", "PRELOAD_SIZE", "J", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.daily.ui.fragment.DailyConsumptionDayFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DailyConsumptionDayFragment a() {
            return new DailyConsumptionDayFragment();
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDailyConsumptionDayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DailyConsumptionDayFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$checkAndEvaluate$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,742:1\n1869#2,2:743\n*S KotlinDebug\n*F\n+ 1 DailyConsumptionDayFragment.kt\ncom/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$checkAndEvaluate$1\n*L\n360#1:743,2\n*E\n"})
    public static final class b<T> implements a04 {
        public b() {
        }

        public static final void c(DailyConsumptionDayFragment dailyConsumptionDayFragment) {
            EvaluateHelper.a.i(dailyConsumptionDayFragment.getActivity(), dailyConsumptionDayFragment.getString(com.heytap.health.daily.R$string.health_calorie_goal_completed));
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Object obj = it.getObj();
            boolean z = false;
            if (it.getErrorCode() == 0 && (obj instanceof List) && ((List) obj).size() >= 3) {
                boolean z2 = true;
                for (Object obj2 : (Iterable) obj) {
                    f2b.c("DailyConsumptionDayFragment", "checkAndEvaluate " + obj2);
                    if ((obj2 instanceof SportDataStat) && ((SportDataStat) obj2).getCaloriesGoalComplete() != 1) {
                        z2 = false;
                    }
                }
                z = z2;
            }
            f2b.c("DailyConsumptionDayFragment", "checkAndEvaluate, errorCode " + it.getErrorCode() + " showEvaluate " + z);
            if (z) {
                final DailyConsumptionDayFragment dailyConsumptionDayFragment = DailyConsumptionDayFragment.this;
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ru4
                    @Override // java.lang.Runnable
                    public final void run() {
                        DailyConsumptionDayFragment.b.c(dailyConsumptionDayFragment);
                    }
                }, 300L);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/daily/ui/fragment/DailyConsumptionDayFragment$c", "Lcom/oplus/aiunit/vision/xfl;", "Lcom/oplus/aiunit/vision/yfl;", "rusultBean", "", "b", "(Lcom/oplus/aiunit/vision/yfl;)V", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends xfl {
        public c() {
            super(DailyConsumptionDayFragment.this);
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(yfl rusultBean) {
            Intrinsics.checkNotNullParameter(rusultBean, "rusultBean");
            f2b.o("DailyConsumptionDayFragment", "prepareFetchData: " + u45.INSTANCE.z(this.c));
            if (!d(this.c)) {
                DailyConsumptionDayFragment.this.lastDataTimestamp = this.c;
                DailyConsumptionDayFragment.this.F3();
            } else {
                Object obj = DailyConsumptionDayFragment.this.mLoadingTaskToken;
                if (obj != null) {
                    ThreadUtils.removeTask(obj);
                }
                DailyConsumptionDayFragment.this.M3().j.setVisibility(8);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public d(Function1 function) {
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

    public DailyConsumptionDayFragment() {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.currentDate = localDateNow;
        this.firstLoad = true;
    }

    private final void C3() {
        boolean zD = EvaluateHelper.a.d();
        f2b.c("DailyConsumptionDayFragment", "checkAndEvaluate " + zD);
        if (zD) {
            DataReadOption dataReadOption = new DataReadOption();
            long epochMilli = LocalDate.now().minusDays(2L).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setStartTime(epochMilli);
            dataReadOption.setEndTime(System.currentTimeMillis());
            dataReadOption.setReadSportMode(-2);
            dataReadOption.setDataTable(1002);
            ((wdd) SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).h0(mqh.d()).P0(kfh.b(this))).d(new b());
        }
    }

    public static final Unit P3(DailyConsumptionDayFragment dailyConsumptionDayFragment, int i) throws Resources.NotFoundException {
        f2b.o("DailyConsumptionDayFragment", "consumptionGoal change: " + i);
        Map<Long, SportDataStat> map = dailyConsumptionDayFragment.mDataStatMap;
        u45.Companion companion = u45.INSTANCE;
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        SportDataStat sportDataStat = map.get(Long.valueOf(companion.y(localDateNow)));
        if (sportDataStat != null) {
            sportDataStat.setCurrentDayCaloriesGoal(fwk.e(i) * 1000);
        }
        if (dailyConsumptionDayFragment.b4()) {
            dailyConsumptionDayFragment.g4();
        }
        return Unit.INSTANCE;
    }

    public static final void Q3(DailyConsumptionDayFragment dailyConsumptionDayFragment) {
        dailyConsumptionDayFragment.C3();
    }

    public static final void V3(DailyConsumptionDayFragment dailyConsumptionDayFragment, View view, int i, int i2, int i3, int i4) {
        e04 e04VarA;
        e04 e04VarA2;
        Rect rect = new Rect();
        view.getHitRect(rect);
        if (dailyConsumptionDayFragment.M3().o != null) {
            RecyclerView recyclerView = dailyConsumptionDayFragment.M3().o;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
            if (recyclerView.getChildCount() == 0) {
                return;
            }
            View childAt = dailyConsumptionDayFragment.M3().o.getChildAt(0);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            if (!dailyConsumptionDayFragment.getIsChartShowReported() && dailyConsumptionDayFragment.M3().s.getLocalVisibleRect(rect)) {
                pqc.d().a("moduleid", 2).a("position1", 1).a("position2", 1).a("element", "活动消耗").b();
                dailyConsumptionDayFragment.s2(true);
            }
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper = dailyConsumptionDayFragment.getConsumptionRecycleAttrHelper();
            if (consumptionRecycleAttrHelper == null || (e04VarA = consumptionRecycleAttrHelper.a()) == null || e04VarA.getIsShowReported() || !childAt.getLocalVisibleRect(rect)) {
                return;
            }
            pqc.d().a("moduleid", 2).a("position1", 1).a("position2", 2).a("element", "达标情况").b();
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper2 = dailyConsumptionDayFragment.getConsumptionRecycleAttrHelper();
            if (consumptionRecycleAttrHelper2 == null || (e04VarA2 = consumptionRecycleAttrHelper2.a()) == null) {
                return;
            }
            e04VarA2.k(true);
        }
    }

    public static final void Y3(DailyConsumptionDayFragment dailyConsumptionDayFragment) {
        dailyConsumptionDayFragment.M3().j.setVisibility(0);
    }

    private final void Z3() {
        OLiveData<ConsumptionDayBean> oLiveDataR;
        if (this.mViewModel == null) {
            FragmentActivity fragmentActivity = (FragmentActivity) getContext();
            Intrinsics.checkNotNull(fragmentActivity);
            this.mViewModel = (ConsumptionHistoryViewModel) ViewModelProviders.of(fragmentActivity).get(ConsumptionHistoryViewModel.class);
        }
        ConsumptionHistoryViewModel consumptionHistoryViewModel = this.mViewModel;
        if (consumptionHistoryViewModel == null || (oLiveDataR = consumptionHistoryViewModel.r()) == null) {
            return;
        }
        oLiveDataR.observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.lu4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DailyConsumptionDayFragment.a4(this.i, (ConsumptionDayBean) obj);
            }
        }));
    }

    public static final Unit a4(DailyConsumptionDayFragment dailyConsumptionDayFragment, ConsumptionDayBean consumptionDayBean) throws Resources.NotFoundException {
        List<SportDataStat> listA = consumptionDayBean.a();
        List<TimeStampedData> listB = consumptionDayBean.b();
        f2b.c("DailyConsumptionDayFragment", "requestDatastat dataStatList : " + listA);
        f2b.c("DailyConsumptionDayFragment", "requestDatastat dataList : " + listB);
        ArrayList<SportDataStat> arrayList = new ArrayList();
        for (Object obj : listA) {
            if (((SportDataStat) obj).getDate() > 0) {
                arrayList.add(obj);
            }
        }
        for (SportDataStat sportDataStat : arrayList) {
            sportDataStat.setCaloriesGoalComplete(fwk.e(sportDataStat.getCaloriesGoalComplete()));
            sportDataStat.setCurrentDayCaloriesGoal(fwk.e(sportDataStat.getCurrentDayCaloriesGoal()));
            sportDataStat.setTotalCalories((long) fwk.d(sportDataStat.getTotalCalories()));
            dailyConsumptionDayFragment.mDataStatMap.put(Long.valueOf(u45.INSTANCE.x(i55.h(String.valueOf(sportDataStat.getDate()), "yyyyMMdd"))), sportDataStat);
        }
        dailyConsumptionDayFragment.c4(listB);
        return Unit.INSTANCE;
    }

    public static final void d4(DailyConsumptionDayFragment dailyConsumptionDayFragment) {
        dailyConsumptionDayFragment.k4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean h4(int position, int lastPosition) {
        BaseVH baseVHO3;
        BaseVH baseVHO32 = O3(position);
        if (position != lastPosition && (baseVHO3 = O3(lastPosition)) != null) {
            baseVHO3.I();
        }
        if (baseVHO32 == null) {
            return false;
        }
        baseVHO32.G();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i4(long firstTime, long finalTime) {
        f2b.c("DailyConsumptionDayFragment", "requestData firstTime " + firstTime + " finalTime " + finalTime);
        ConsumptionHistoryViewModel consumptionHistoryViewModel = this.mViewModel;
        if (consumptionHistoryViewModel != null) {
            consumptionHistoryViewModel.p(firstTime, finalTime);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j4(LocalDate localDate) throws Resources.NotFoundException {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.currentDate = (LocalDate) RangesKt.coerceAtMost(localDate, localDateNow);
        M3().m.setVisibility(!Intrinsics.areEqual(LocalDate.now(), this.currentDate) ? 0 : 4);
        M3().r.setText(B3(this.currentDate));
        this.startTime = this.currentDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        setEndTime(this.currentDate.plusDays(1L).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1);
        u45.Companion companion = u45.INSTANCE;
        f2b.o("DailyConsumptionDayFragment", "currentDate change startTime " + companion.z(this.startTime) + " endTime " + companion.z(getEndTime()));
        G2(companion.p(this.currentDate));
        g4();
    }

    private final void u1() {
        new c().f(ConsumeStoreViewModel.class);
    }

    private final void z1() {
        M3().p.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.mu4
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                DailyConsumptionDayFragment.V3(this.a, view, i, i2, i3, i4);
            }
        });
    }

    public final String B3(LocalDate date) {
        String strS = i55.s(date);
        Intrinsics.checkNotNullExpressionValue(strS, "toDateWithWeek(...)");
        return strS;
    }

    public final void E3() {
        LocalDate localDateMinusDays = this.currentDate.minusDays(4L);
        LocalDate localDatePlusDays = this.currentDate.plusDays(4L);
        u45.Companion companion = u45.INSTANCE;
        Intrinsics.checkNotNull(localDateMinusDays);
        long jY = companion.y(localDateMinusDays);
        Intrinsics.checkNotNull(localDatePlusDays);
        i4(jY, companion.y(localDatePlusDays) - 10000);
    }

    public final void F3() {
        E3();
    }

    public final HealthDailyFragmentConsumptionDayBinding M3() {
        HealthDailyFragmentConsumptionDayBinding healthDailyFragmentConsumptionDayBinding = this._binding;
        Intrinsics.checkNotNull(healthDailyFragmentConsumptionDayBinding);
        return healthDailyFragmentConsumptionDayBinding;
    }

    public final BaseVH O3(int pos) {
        if (pos >= 0) {
            RecyclerView.Adapter adapter = M3().s.getAdapter();
            if (pos < (adapter != null ? adapter.getItemCount() : 0)) {
                View childAt = M3().s.getChildAt(0);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = ((RecyclerView) childAt).findViewHolderForAdapterPosition(pos);
                if (viewHolderFindViewHolderForAdapterPosition instanceof BaseVH) {
                    return (BaseVH) viewHolderFindViewHolderForAdapterPosition;
                }
            }
        }
        return null;
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void S1(@NotNull pen timeStampedData) {
        Intrinsics.checkNotNullParameter(timeStampedData, "timeStampedData");
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void X1() {
        t14 t14VarB;
        v14 v14VarC;
        e04 e04VarA;
        f2b.c("DailyConsumptionDayFragment", "onFragmentSelected");
        H2(true);
        BaseVH baseVHO3 = O3(this.currentPosition);
        if (baseVHO3 != null) {
            baseVHO3.G();
        }
        ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper = getConsumptionRecycleAttrHelper();
        if (consumptionRecycleAttrHelper != null && (e04VarA = consumptionRecycleAttrHelper.a()) != null) {
            e04VarA.c();
        }
        ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper2 = getConsumptionRecycleAttrHelper();
        if (consumptionRecycleAttrHelper2 != null && (v14VarC = consumptionRecycleAttrHelper2.c()) != null) {
            v14VarC.c();
        }
        ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper3 = getConsumptionRecycleAttrHelper();
        if (consumptionRecycleAttrHelper3 == null || (t14VarB = consumptionRecycleAttrHelper3.b()) == null) {
            return;
        }
        t14VarB.c();
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void Y1() {
        H2(false);
        BaseVH baseVHO3 = O3(this.currentPosition);
        if (baseVHO3 != null) {
            baseVHO3.I();
        }
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void Z1() {
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment, com.heytap.health.daily.ui.fragment.CalendarPanelFragment.b
    public void a(@NotNull LocalDate date) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(date, "date");
        f2b.c("DailyConsumptionDayFragment", "onClickDate " + date);
        j4(date);
        this.mClickDate = true;
        int iIndexOf = this.mDataTimeList.indexOf(Long.valueOf(u45.INSTANCE.y(this.currentDate)));
        if (-1 == iIndexOf) {
            this.firstLoad = true;
            E3();
        } else {
            M3().s.setCurrentItem(iIndexOf, false);
        }
        COUIBottomSheetDialogFragment dialogFragment = getDialogFragment();
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
    }

    public final boolean b4() {
        return i55.e(u45.INSTANCE.y(this.currentDate), System.currentTimeMillis());
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void c4(List<? extends TimeStampedData> sportDataDetails) throws Resources.NotFoundException {
        f2b.c("DailyConsumptionDayFragment", "get day hour data success data firstLoad " + this.firstLoad);
        List<? extends TimeStampedData> list = sportDataDetails;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.firstLoad) {
            this.mDataMap.clear();
        }
        u45.Companion companion = u45.INSTANCE;
        LocalDate localDatePlusDays = LocalDate.now().plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        long jY = companion.y(localDatePlusDays);
        ArrayList<TimeStampedData> arrayList = new ArrayList();
        for (Object obj : sportDataDetails) {
            if (((TimeStampedData) obj).getTimestamp() < jY) {
                arrayList.add(obj);
            }
        }
        for (TimeStampedData timeStampedData : arrayList) {
            timeStampedData.setY((float) fwk.d(timeStampedData.getY()));
            long jX = u45.INSTANCE.x(timeStampedData.getTimestamp());
            List<TimeStampedData> arrayList2 = this.mDataMap.get(Long.valueOf(jX));
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
                this.mDataMap.put(Long.valueOf(jX), arrayList2);
            }
            arrayList2.add(timeStampedData);
        }
        if (!this.firstLoad) {
            final ArrayList arrayList3 = new ArrayList();
            Iterator<T> it = this.mDataTimeList.iterator();
            while (it.hasNext()) {
                arrayList3.add(Long.valueOf(((Number) it.next()).longValue()));
            }
            this.mDataTimeList.clear();
            this.mDataTimeList.addAll(CollectionsKt.toSortedSet(this.mDataMap.keySet()));
            final ArrayList arrayList4 = new ArrayList();
            Iterator<T> it2 = this.mDataTimeList.iterator();
            while (it2.hasNext()) {
                arrayList4.add(Long.valueOf(((Number) it2.next()).longValue()));
            }
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: com.heytap.health.daily.ui.fragment.DailyConsumptionDayFragment$onConsumptionDataChange$diffResult$1
                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
                    return arrayList3.get(oldItemPosition).longValue() == arrayList4.get(newItemPosition).longValue();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
                    return arrayList3.get(oldItemPosition).longValue() == arrayList4.get(newItemPosition).longValue();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public int getNewListSize() {
                    return arrayList4.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public int getOldListSize() {
                    return arrayList3.size();
                }
            }, true);
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            RecyclerView.Adapter adapter = M3().s.getAdapter();
            if (adapter != null) {
                diffResultCalculateDiff.dispatchUpdatesTo(adapter);
                return;
            }
            return;
        }
        this.mDataTimeList.clear();
        this.mDataTimeList.addAll(CollectionsKt.toSortedSet(this.mDataMap.keySet()));
        this.firstLoad = false;
        int iIndexOf = this.mDataTimeList.indexOf(Long.valueOf(u45.INSTANCE.y(this.currentDate)));
        f2b.c("DailyConsumptionDayFragment", "onConsumptionDataChange index is " + iIndexOf + " currentPosition is " + this.currentPosition);
        RecyclerView.Adapter adapter2 = M3().s.getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
        if (this.currentPosition == iIndexOf) {
            ViewPager2.OnPageChangeCallback onPageChangeCallback = this.mPageLister;
            if (onPageChangeCallback != null) {
                onPageChangeCallback.onPageSelected(iIndexOf);
            }
        } else {
            M3().s.setCurrentItem(iIndexOf, false);
        }
        g4();
        if (b4()) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.nu4
                @Override // java.lang.Runnable
                public final void run() {
                    DailyConsumptionDayFragment.d4(this.i);
                }
            }, 50L);
        }
    }

    public final void g4() throws Resources.NotFoundException {
        e04 e04VarA;
        e04 e04VarA2;
        SportDataStat sportDataStat = this.mDataStatMap.get(Long.valueOf(u45.INSTANCE.y(this.currentDate)));
        if (sportDataStat == null) {
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper = getConsumptionRecycleAttrHelper();
            if (consumptionRecycleAttrHelper == null || (e04VarA = consumptionRecycleAttrHelper.a()) == null) {
                return;
            }
            e04VarA.p(0, 0);
            return;
        }
        this.totalCalorie = sportDataStat.getTotalCalories();
        long currentDayCaloriesGoal = sportDataStat.getCurrentDayCaloriesGoal();
        ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper2 = getConsumptionRecycleAttrHelper();
        if (consumptionRecycleAttrHelper2 == null || (e04VarA2 = consumptionRecycleAttrHelper2.a()) == null) {
            return;
        }
        e04VarA2.p((int) currentDayCaloriesGoal, (int) this.totalCalorie);
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment, com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_daily_fragment_consumption_day;
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initData() throws Resources.NotFoundException {
        LocalDate localDateNow;
        Z3();
        if (!this.hasSetConsumptionGoalObserver) {
            ((ConsumptionGoalViewModel) ViewModelProviders.of(requireActivity()).get(ConsumptionGoalViewModel.class)).o().observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.iu4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DailyConsumptionDayFragment.P3(this.i, ((Integer) obj).intValue());
                }
            }));
            this.hasSetConsumptionGoalObserver = true;
        }
        if (getActivity() instanceof ConsumptionHistoryActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.heytap.health.daily.ui.ConsumptionHistoryActivity");
            localDateNow = ((ConsumptionHistoryActivity) activity).getJumpDate();
        } else {
            localDateNow = LocalDate.now();
        }
        if (localDateNow != null) {
            j4(localDateNow);
        }
        u1();
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ju4
            @Override // java.lang.Runnable
            public final void run() {
                DailyConsumptionDayFragment.Q3(this.i);
            }
        }, 300L);
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        M3().m.setVisibility(4);
        View viewFindViewById = view.findViewById(R$id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById;
        t2(new ConsumptionRecycleAttrHelper(getContext(), CardMode.DAY));
        ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper = getConsumptionRecycleAttrHelper();
        if (consumptionRecycleAttrHelper != null) {
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            consumptionRecycleAttrHelper.d(recyclerView);
        }
        this.mLoadingTaskToken = ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ku4
            @Override // java.lang.Runnable
            public final void run() {
                DailyConsumptionDayFragment.Y3(this.i);
            }
        }, 500L);
        M3().l.setOnClickListener(this);
        M3().m.setOnClickListener(this);
        M3().r.setOnClickListener(this);
        M3().k.setOnClickListener(this);
        this.mAdapter = new ChartPageAdapter();
        ViewPager2 viewPager2 = M3().s;
        viewPager2.setOrientation(0);
        viewPager2.setAdapter(this.mAdapter);
        viewPager2.setOffscreenPageLimit(1);
        DailyConsumptionDayFragment$initView$2$1 dailyConsumptionDayFragment$initView$2$1 = new DailyConsumptionDayFragment$initView$2$1(this);
        this.mPageLister = dailyConsumptionDayFragment$initView$2$1;
        Intrinsics.checkNotNull(dailyConsumptionDayFragment$initView$2$1);
        viewPager2.registerOnPageChangeCallback(dailyConsumptionDayFragment$initView$2$1);
        z1();
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    @NotNull
    public ScrollMode k1() {
        return ScrollMode.DAY;
    }

    public final void k4() {
        rlo.d(this, M3().q);
        rlo.d(this, M3().n);
        rlo.d(this, M3().o);
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R$id.iv_last) {
            ViewPager2 viewPager2 = M3().s;
            ViewPager2 viewPager22 = M3().s;
            viewPager22.setCurrentItem(viewPager22.getCurrentItem() - 1);
            viewPager2.setCurrentItem(viewPager22.getCurrentItem(), true);
            return;
        }
        if (id == R$id.iv_next) {
            ViewPager2 viewPager23 = M3().s;
            ViewPager2 viewPager24 = M3().s;
            viewPager24.setCurrentItem(viewPager24.getCurrentItem() + 1);
            viewPager23.setCurrentItem(viewPager24.getCurrentItem(), true);
            return;
        }
        if (id == R$id.tv_date || id == R$id.iv_down) {
            N2();
        }
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment, com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        this._binding = HealthDailyFragmentConsumptionDayBinding.c(inflater, container, false);
        RelativeLayout root = M3().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment, com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public long q1() {
        return 0L;
    }

    @Override // com.heytap.health.daily.ui.fragment.DailyConsumptionBaseFragment
    public void v1() {
    }
}
