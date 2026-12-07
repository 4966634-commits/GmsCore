package com.heytap.health.stress.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.view.KeyEventDispatcher;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.ViewPager;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.stress.Stress;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.health.storemodel.DataModel;
import com.heytap.health.stress.R$id;
import com.heytap.health.stress.R$layout;
import com.heytap.health.stress.R$string;
import com.heytap.health.stress.bean.StressDayBean;
import com.heytap.health.stress.bean.StressTSData;
import com.heytap.health.stress.ui.StressHistoryDayFragment;
import com.heytap.health.stress.util.ChartType;
import com.heytap.health.stress.view.StressDayChart;
import com.heytap.health.stress.view.StressDetailView;
import com.heytap.health.stress.view.StressPercentPieView;
import com.heytap.health.stress.viewmodel.StressHistoryViewModel;
import com.heytap.health.stress.viewmodel.StressStoreViewModel;
import com.oplus.aiunit.vision.bpl;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.ex9;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.pll;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.rnl;
import com.oplus.aiunit.vision.vkl;
import com.oplus.aiunit.vision.xfl;
import com.oplus.aiunit.vision.yfl;
import com.oplus.wearable.linkservice.sdk.Node;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0015\u0018\u0000 \u0098\u00012\u00020\u0001:\u0002\u0099\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00162\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010\u0003J\u0019\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\rH\u0014¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00042\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u0004¢\u0006\u0004\b6\u0010\u0003J\u0015\u00107\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b7\u0010\u0010J\r\u00108\u001a\u00020\u0004¢\u0006\u0004\b8\u0010\u0003J\u000f\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\b9\u0010\u0003R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010PR\u0016\u0010U\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010PR\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010PR\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010b\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010aR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020j0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020n0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010lR\u0016\u0010s\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020u0t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010{\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010\u007f\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R$\u0010\u0087\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00110\u0085\u00010\u0084\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bz\u0010\u0086\u0001R%\u0010\u0089\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020u0\u0085\u00010\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0086\u0001R%\u0010\u008b\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u001b0\u0085\u00010\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0086\u0001R\u001e\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0086\u0001R \u0010\u008f\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010j0\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u0086\u0001R \u0010\u0091\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010n0\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0086\u0001R\u001b\u0010\u0094\u0001\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0017\u0010\u0097\u0001\u001a\u00020\u00068BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001¨\u0006\u009a\u0001"}, d2 = {"Lcom/heytap/health/stress/ui/StressHistoryDayFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "b1", "", "valid", "p2", "(Z)V", "Z0", "t1", "a1", "", "position", "n2", "(I)V", "Lcom/heytap/health/stress/bean/StressDayBean;", "dayBean", "U1", "(Lcom/heytap/health/stress/bean/StressDayBean;)V", "X1", "", "startTime", "endTime", "Y1", "(JJ)V", "Lcom/heytap/databaseengine/model/stress/Stress;", "dayLastData", "Z1", "(Lcom/heytap/databaseengine/model/stress/Stress;)V", "m2", "timestamp", "S1", "(J)V", "stressDayBean", "h2", "(Lcom/heytap/health/stress/bean/StressDayBean;I)V", "Ljava/time/LocalDate;", "localDate", "v1", "(Ljava/time/LocalDate;)J", Node.I_TAG, "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "W0", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)Lcom/coui/appcompat/panel/COUIPanelFragment;", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "T0", "L1", "N1", "initData", "Lcom/heytap/health/stress/view/StressDayChart;", "n", "Lcom/heytap/health/stress/view/StressDayChart;", "mDayChart", "Lcom/oplus/aiunit/vision/vkl;", "o", "Lcom/oplus/aiunit/vision/vkl;", "mPaging", "Lcom/heytap/health/stress/view/StressDetailView;", TtmlNode.TAG_P, "Lcom/heytap/health/stress/view/StressDetailView;", "mDetailView", "Lcom/heytap/health/stress/view/StressPercentPieView;", "q", "Lcom/heytap/health/stress/view/StressPercentPieView;", "mPercentView", "Landroid/widget/LinearLayout;", "r", "Landroid/widget/LinearLayout;", "mLoading", "Landroid/widget/TextView;", CmcdData.STREAMING_FORMAT_SS, "Landroid/widget/TextView;", "mTvStressRangeText", "t", "mTvStressRange", "u", "mTvStressNoData", "Landroid/widget/ScrollView;", "v", "Landroid/widget/ScrollView;", "mScrollView", "w", "mTvStressDate", "Landroid/widget/ImageView;", "x", "Landroid/widget/ImageView;", "mIvStressIcon", "y", "Landroid/view/View;", "mPrevious", "z", "mNext", "Lcom/heytap/health/stress/viewmodel/StressHistoryViewModel;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/health/stress/viewmodel/StressHistoryViewModel;", "mViewModel", "Lcom/heytap/health/base/livedata/OLiveData;", "", "B", "Lcom/heytap/health/base/livedata/OLiveData;", "averageLiveData", "", "C", "balanceLiveData", "D", "Z", "ifNext", "", "Lcom/heytap/databaseengine/model/stress/StressDataStat;", ExifInterface.LONGITUDE_EAST, "Ljava/util/List;", "mDayStatDataList", UserInfo.SEX_FEMALE, "I", "mCurrentPage", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "G", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "mPageListener", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "H", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyDetailConfig", "Landroidx/lifecycle/Observer;", "", "Landroidx/lifecycle/Observer;", "mStressDayBeanObserver", "L", "mStressDayStatObserver", "M", "mStressDayLastDataObserver", "Q", "mUpdateChartObserver", "R", "averageObserver", ExifInterface.LONGITUDE_WEST, "balanceObserver", "X", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "calendarDialogFragment", "u1", "()Z", "isFromFamily", "Y", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStressHistoryDayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressHistoryDayFragment.kt\ncom/heytap/health/stress/ui/StressHistoryDayFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,566:1\n1869#2,2:567\n*S KotlinDebug\n*F\n+ 1 StressHistoryDayFragment.kt\ncom/heytap/health/stress/ui/StressHistoryDayFragment\n*L\n522#1:567,2\n*E\n"})
/* loaded from: classes11.dex */
public final class StressHistoryDayFragment extends BaseFragment {

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public StressHistoryViewModel mViewModel;

    /* renamed from: F, reason: from kotlin metadata */
    public int mCurrentPage;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public ViewPager.OnPageChangeListener mPageListener;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyDetailConfig;

    /* renamed from: X, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment calendarDialogFragment;

    /* renamed from: n, reason: from kotlin metadata */
    public StressDayChart mDayChart;

    /* renamed from: o, reason: from kotlin metadata */
    public vkl mPaging;

    /* renamed from: p, reason: from kotlin metadata */
    public StressDetailView mDetailView;

    /* renamed from: q, reason: from kotlin metadata */
    public StressPercentPieView mPercentView;

    /* renamed from: r, reason: from kotlin metadata */
    public LinearLayout mLoading;

    /* renamed from: s, reason: from kotlin metadata */
    public TextView mTvStressRangeText;

    /* renamed from: t, reason: from kotlin metadata */
    public TextView mTvStressRange;

    /* renamed from: u, reason: from kotlin metadata */
    public TextView mTvStressNoData;

    /* renamed from: v, reason: from kotlin metadata */
    public ScrollView mScrollView;

    /* renamed from: w, reason: from kotlin metadata */
    public TextView mTvStressDate;

    /* renamed from: x, reason: from kotlin metadata */
    public ImageView mIvStressIcon;

    /* renamed from: y, reason: from kotlin metadata */
    public View mPrevious;

    /* renamed from: z, reason: from kotlin metadata */
    public View mNext;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<String> averageLiveData = new OLiveData<>();

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<Float> balanceLiveData = new OLiveData<>();

    /* renamed from: D, reason: from kotlin metadata */
    public boolean ifNext = true;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final List<StressDataStat> mDayStatDataList = new ArrayList();

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final Observer<List<StressDayBean>> mStressDayBeanObserver = new Observer() { // from class: com.oplus.aiunit.vision.zml
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            StressHistoryDayFragment.z1(this.i, (List) obj);
        }
    };

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final Observer<List<StressDataStat>> mStressDayStatObserver = new Observer() { // from class: com.oplus.aiunit.vision.jml
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            StressHistoryDayFragment.B1(this.i, (List) obj);
        }
    };

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final Observer<List<Stress>> mStressDayLastDataObserver = new Observer() { // from class: com.oplus.aiunit.vision.kml
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            StressHistoryDayFragment.A1(this.i, (List) obj);
        }
    };

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final Observer<Boolean> mUpdateChartObserver = new Observer() { // from class: com.oplus.aiunit.vision.lml
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            StressHistoryDayFragment.C1(this.i, ((Boolean) obj).booleanValue());
        }
    };

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final Observer<String> averageObserver = new Observer() { // from class: com.oplus.aiunit.vision.mml
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            StressHistoryDayFragment.U0(this.i, (String) obj);
        }
    };

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public final Observer<Float> balanceObserver = new Observer() { // from class: com.oplus.aiunit.vision.nml
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            StressHistoryDayFragment.V0(this.i, (Float) obj);
        }
    };

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/stress/ui/StressHistoryDayFragment$b", "Lcom/oplus/aiunit/vision/xfl;", "Lcom/oplus/aiunit/vision/yfl;", "resultBean", "", "b", "(Lcom/oplus/aiunit/vision/yfl;)V", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends xfl {
        public b() {
            super(StressHistoryDayFragment.this);
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(yfl resultBean) {
            long jA;
            Intrinsics.checkNotNullParameter(resultBean, "resultBean");
            rnl.a("StressHistoryDayFragment", "prepareFetchData:" + resultBean);
            long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(resultBean.a()), ZoneId.systemDefault()).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
            vkl vklVar = StressHistoryDayFragment.this.mPaging;
            vkl vklVar2 = null;
            if (vklVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPaging");
                vklVar = null;
            }
            vklVar.n(epochMilli);
            if (StressHistoryDayFragment.this.u1()) {
                vkl vklVar3 = StressHistoryDayFragment.this.mPaging;
                if (vklVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPaging");
                } else {
                    vklVar2 = vklVar3;
                }
                FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = StressHistoryDayFragment.this.familyDetailConfig;
                Intrinsics.checkNotNull(familyMoreDataDetailConfigBean);
                vklVar2.i(familyMoreDataDetailConfigBean.getDayTime());
                return;
            }
            if (resultBean.b() instanceof StressDataStat) {
                Object objB = resultBean.b();
                Intrinsics.checkNotNull(objB, "null cannot be cast to non-null type com.heytap.databaseengine.model.stress.StressDataStat");
                jA = h55.a(((StressDataStat) objB).getDate());
            } else {
                jA = LocalDate.now().plusDays(1L).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
            }
            if (d(jA)) {
                vkl vklVar4 = StressHistoryDayFragment.this.mPaging;
                if (vklVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPaging");
                } else {
                    vklVar2 = vklVar4;
                }
                vklVar2.i(System.currentTimeMillis());
                return;
            }
            vkl vklVar5 = StressHistoryDayFragment.this.mPaging;
            if (vklVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPaging");
            } else {
                vklVar2 = vklVar5;
            }
            vklVar2.i(jA);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/stress/ui/StressHistoryDayFragment$c", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements OnChartValueSelectedListener {
        public c() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            StressHistoryDayFragment.this.p2(false);
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            Intrinsics.checkNotNullParameter(h, "h");
            StressHistoryDayFragment.this.p2(MathKt.roundToInt(e != null ? e.getY() : -1.0f) > 0);
        }
    }

    public static final void A1(StressHistoryDayFragment stressHistoryDayFragment, List stresses) {
        Intrinsics.checkNotNullParameter(stresses, "stresses");
        if (!bwa.a(stresses)) {
            stressHistoryDayFragment.Z1((Stress) stresses.get(stresses.size() - 1));
            return;
        }
        StressDetailView stressDetailView = stressHistoryDayFragment.mDetailView;
        if (stressDetailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailView");
            stressDetailView = null;
        }
        stressDetailView.h(R$string.health_stress_recent, "- -");
    }

    public static final void B1(StressHistoryDayFragment stressHistoryDayFragment, List stressDataStats) {
        Intrinsics.checkNotNullParameter(stressDataStats, "stressDataStats");
        rnl.a("StressHistoryDayFragment", "mStressDayStatObserver size is " + stressDataStats.size());
        if (stressHistoryDayFragment.ifNext) {
            stressHistoryDayFragment.mDayStatDataList.addAll(stressDataStats);
        } else {
            stressHistoryDayFragment.mDayStatDataList.addAll(0, stressDataStats);
        }
    }

    public static final void C1(StressHistoryDayFragment stressHistoryDayFragment, boolean z) {
        StressDayChart stressDayChart = stressHistoryDayFragment.mDayChart;
        LinearLayout linearLayout = null;
        if (stressDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart = null;
        }
        stressDayChart.setVisibility(0);
        LinearLayout linearLayout2 = stressHistoryDayFragment.mLoading;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoading");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setVisibility(8);
    }

    private final void R1() {
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment;
        StressDayChart stressDayChart = this.mDayChart;
        if (stressDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart = null;
        }
        if (bwa.a(stressDayChart.getData()) || (activity = getActivity()) == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (fragments = supportFragmentManager.getFragments()) == null) {
            return;
        }
        Iterator<T> it = fragments.iterator();
        while (it.hasNext()) {
            if (((Fragment) it.next()) instanceof StressHistoryDayFragment) {
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = this.calendarDialogFragment;
                if (cOUIBottomSheetDialogFragment2 != null) {
                    cOUIBottomSheetDialogFragment2.dismiss();
                }
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = new COUIBottomSheetDialogFragment();
                this.calendarDialogFragment = cOUIBottomSheetDialogFragment3;
                cOUIBottomSheetDialogFragment3.setMainPanelFragment(W0(cOUIBottomSheetDialogFragment3));
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && (cOUIBottomSheetDialogFragment = this.calendarDialogFragment) != null) {
                    cOUIBottomSheetDialogFragment.show(activity2.getSupportFragmentManager(), "calendar Panel fragment");
                }
            }
        }
    }

    public static final void U0(StressHistoryDayFragment stressHistoryDayFragment, String str) {
        rnl.c("StressHistoryDayFragment", "average: " + str);
        StressDetailView stressDetailView = stressHistoryDayFragment.mDetailView;
        if (stressDetailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailView");
            stressDetailView = null;
        }
        stressDetailView.j(R$string.health_stress_average, str);
    }

    public static final void V0(StressHistoryDayFragment stressHistoryDayFragment, Float f) {
        rnl.c("StressHistoryDayFragment", "balance: " + f);
        StressDetailView stressDetailView = stressHistoryDayFragment.mDetailView;
        if (stressDetailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailView");
            stressDetailView = null;
        }
        int i = R$string.health_stress_day_assessment;
        Context context = stressHistoryDayFragment.getContext();
        Intrinsics.checkNotNull(f);
        stressDetailView.k(i, bpl.a(context, f.floatValue()));
    }

    private final COUIPanelFragment W0(final COUIBottomSheetDialogFragment dialogFragment) {
        StressDayChart stressDayChart = this.mDayChart;
        if (stressDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart = null;
        }
        List<StressDayBean> data = stressDayChart.getData();
        StressDayChart stressDayChart2 = this.mDayChart;
        if (stressDayChart2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart2 = null;
        }
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(data.get(stressDayChart2.getCurrentItem()).getStartTime()), ZoneId.systemDefault()).toLocalDate();
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
        return new StressCalendarFragment(familyMoreDataDetailConfigBean != null ? familyMoreDataDetailConfigBean.getSsoid() : null, localDate, new Function1() { // from class: com.oplus.aiunit.vision.pml
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StressHistoryDayFragment.X0(this.i, dialogFragment, (LocalDate) obj);
            }
        });
    }

    public static final Unit X0(StressHistoryDayFragment stressHistoryDayFragment, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        rnl.c("StressHistoryDayFragment", "onClickDate data is " + date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        vkl vklVar = stressHistoryDayFragment.mPaging;
        vkl vklVar2 = null;
        if (vklVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaging");
            vklVar = null;
        }
        StressDayChart stressDayChart = stressHistoryDayFragment.mDayChart;
        if (stressDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart = null;
        }
        List<StressDayBean> data = stressDayChart.getData();
        StressDayChart stressDayChart2 = stressHistoryDayFragment.mDayChart;
        if (stressDayChart2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart2 = null;
        }
        if (vklVar.f(data.get(stressDayChart2.getCurrentItem()).getStartTime()).compareTo((ChronoLocalDate) date) != 0) {
            stressHistoryDayFragment.mDayStatDataList.clear();
            vkl vklVar3 = stressHistoryDayFragment.mPaging;
            if (vklVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPaging");
            } else {
                vklVar2 = vklVar3;
            }
            vklVar2.h(date);
            if (cOUIBottomSheetDialogFragment != null) {
                cOUIBottomSheetDialogFragment.dismiss();
            }
        }
        return Unit.INSTANCE;
    }

    private final void Z0() {
        if (getArguments() != null) {
            this.familyDetailConfig = (FamilyMoreDataDetailConfigBean) requireArguments().getSerializable("ARGUMENT_MORE_DATA_DETAIL");
        }
    }

    private final void a1() {
        StressStoreViewModel stressStoreViewModel = (StressStoreViewModel) new ViewModelProvider(this).get(StressStoreViewModel.class);
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
        if (familyMoreDataDetailConfigBean != null) {
            Intrinsics.checkNotNull(familyMoreDataDetailConfigBean);
            stressStoreViewModel.y(familyMoreDataDetailConfigBean.getSsoid());
        }
        new b().k(DataModel.LAST).e(stressStoreViewModel);
    }

    public static final void c1(View view, hnh hnhVar, View view2) {
        view.setVisibility(8);
        hnhVar.D("health_stress_day_top_tips_dismissed", true);
    }

    public static final void e1(StressHistoryDayFragment stressHistoryDayFragment, String str) {
        if (stressHistoryDayFragment.requireActivity() instanceof ex9) {
            KeyEventDispatcher.Component componentRequireActivity = stressHistoryDayFragment.requireActivity();
            Intrinsics.checkNotNull(componentRequireActivity, "null cannot be cast to non-null type com.heytap.health.stress.util.IStressDialogListener");
            ((ex9) componentRequireActivity).a5(str);
        }
    }

    public static final void f1(StressHistoryDayFragment stressHistoryDayFragment, String str) {
        if (stressHistoryDayFragment.requireActivity() instanceof ex9) {
            KeyEventDispatcher.Component componentRequireActivity = stressHistoryDayFragment.requireActivity();
            Intrinsics.checkNotNull(componentRequireActivity, "null cannot be cast to non-null type com.heytap.health.stress.util.IStressDialogListener");
            Float value = stressHistoryDayFragment.balanceLiveData.getValue();
            Intrinsics.checkNotNull(value);
            ((ex9) componentRequireActivity).t1(str, value.floatValue());
        }
    }

    public static final Unit i1(StressHistoryDayFragment stressHistoryDayFragment, Long l, Long l2) {
        Intrinsics.checkNotNull(l);
        int i = h55.i(l.longValue());
        Intrinsics.checkNotNull(l2);
        rnl.c("StressHistoryDayFragment", "requestDataScope start " + i + " end is " + h55.i(l2.longValue()));
        LinearLayout linearLayout = stressHistoryDayFragment.mLoading;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoading");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        StressHistoryViewModel stressHistoryViewModel = stressHistoryDayFragment.mViewModel;
        Intrinsics.checkNotNull(stressHistoryViewModel);
        stressHistoryViewModel.z(l.longValue(), l2.longValue());
        StressHistoryViewModel stressHistoryViewModel2 = stressHistoryDayFragment.mViewModel;
        Intrinsics.checkNotNull(stressHistoryViewModel2);
        stressHistoryViewModel2.x(l.longValue(), l2.longValue());
        return Unit.INSTANCE;
    }

    public static final Unit j1(final StressHistoryDayFragment stressHistoryDayFragment, List dataList, final int i) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        rnl.c("StressHistoryDayFragment", "onDataCompleteCallBack size is " + dataList.size() + " index is " + i + " currentPosition is " + stressHistoryDayFragment.mCurrentPage);
        StressDayChart stressDayChart = stressHistoryDayFragment.mDayChart;
        LinearLayout linearLayout = null;
        if (stressDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart = null;
        }
        stressDayChart.setData(dataList);
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.oml
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                StressHistoryDayFragment.k1(this.i, i);
            }
        }, 50L);
        LinearLayout linearLayout2 = stressHistoryDayFragment.mLoading;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoading");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static final void k1(StressHistoryDayFragment stressHistoryDayFragment, int i) throws Resources.NotFoundException {
        if (stressHistoryDayFragment.mCurrentPage == i) {
            ViewPager.OnPageChangeListener onPageChangeListener = stressHistoryDayFragment.mPageListener;
            Intrinsics.checkNotNull(onPageChangeListener);
            onPageChangeListener.onPageSelected(i);
        } else {
            StressDayChart stressDayChart = stressHistoryDayFragment.mDayChart;
            if (stressDayChart == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
                stressDayChart = null;
            }
            stressDayChart.setCurrentItem(i, false);
        }
    }

    public static final void n1(StressHistoryDayFragment stressHistoryDayFragment, View view) throws Resources.NotFoundException {
        StressDayChart stressDayChart = stressHistoryDayFragment.mDayChart;
        StressDayChart stressDayChart2 = null;
        if (stressDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart = null;
        }
        StressDayChart stressDayChart3 = stressHistoryDayFragment.mDayChart;
        if (stressDayChart3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
        } else {
            stressDayChart2 = stressDayChart3;
        }
        stressDayChart.setCurrentItem(stressDayChart2.getCurrentItem() - 1, true);
    }

    public static final void o1(StressHistoryDayFragment stressHistoryDayFragment, View view) throws Resources.NotFoundException {
        StressDayChart stressDayChart = stressHistoryDayFragment.mDayChart;
        StressDayChart stressDayChart2 = null;
        if (stressDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart = null;
        }
        StressDayChart stressDayChart3 = stressHistoryDayFragment.mDayChart;
        if (stressDayChart3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
        } else {
            stressDayChart2 = stressDayChart3;
        }
        stressDayChart.setCurrentItem(stressDayChart2.getCurrentItem() + 1, true);
    }

    public static final void q1(StressHistoryDayFragment stressHistoryDayFragment, View view) {
        stressHistoryDayFragment.R1();
    }

    public static final void r1(StressHistoryDayFragment stressHistoryDayFragment, View view) {
        stressHistoryDayFragment.R1();
    }

    public static final void s1(StressHistoryDayFragment stressHistoryDayFragment, String str) {
        if (stressHistoryDayFragment.requireActivity() instanceof ex9) {
            StressHistoryViewModel stressHistoryViewModel = stressHistoryDayFragment.mViewModel;
            Intrinsics.checkNotNull(stressHistoryViewModel);
            List<Stress> value = stressHistoryViewModel.C().getValue();
            Intrinsics.checkNotNull(value);
            List<Stress> list = value;
            if (!bwa.a(list)) {
                KeyEventDispatcher.Component componentRequireActivity = stressHistoryDayFragment.requireActivity();
                Intrinsics.checkNotNull(componentRequireActivity, "null cannot be cast to non-null type com.heytap.health.stress.util.IStressDialogListener");
                ((ex9) componentRequireActivity).j4(list.get(list.size() - 1).getStressValue());
                return;
            }
            StressDayChart stressDayChart = stressHistoryDayFragment.mDayChart;
            StressDayChart stressDayChart2 = null;
            if (stressDayChart == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
                stressDayChart = null;
            }
            if (!bwa.a(stressDayChart.getData())) {
                StressDayChart stressDayChart3 = stressHistoryDayFragment.mDayChart;
                if (stressDayChart3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
                    stressDayChart3 = null;
                }
                List<StressDayBean> data = stressDayChart3.getData();
                StressDayChart stressDayChart4 = stressHistoryDayFragment.mDayChart;
                if (stressDayChart4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
                    stressDayChart4 = null;
                }
                if (!bwa.a(data.get(stressDayChart4.getCurrentItem()).getDataList())) {
                    StressDayChart stressDayChart5 = stressHistoryDayFragment.mDayChart;
                    if (stressDayChart5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
                        stressDayChart5 = null;
                    }
                    List<StressDayBean> data2 = stressDayChart5.getData();
                    StressDayChart stressDayChart6 = stressHistoryDayFragment.mDayChart;
                    if (stressDayChart6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
                    } else {
                        stressDayChart2 = stressDayChart6;
                    }
                    List<StressTSData> dataList = data2.get(stressDayChart2.getCurrentItem()).getDataList();
                    KeyEventDispatcher.Component componentRequireActivity2 = stressHistoryDayFragment.requireActivity();
                    Intrinsics.checkNotNull(componentRequireActivity2, "null cannot be cast to non-null type com.heytap.health.stress.util.IStressDialogListener");
                    ((ex9) componentRequireActivity2).j4(dataList.get(dataList.size() - 1).getMaxStress());
                    return;
                }
            }
            KeyEventDispatcher.Component componentRequireActivity3 = stressHistoryDayFragment.requireActivity();
            Intrinsics.checkNotNull(componentRequireActivity3, "null cannot be cast to non-null type com.heytap.health.stress.util.IStressDialogListener");
            ((ex9) componentRequireActivity3).j4(0);
        }
    }

    private final void t1() {
        this.mViewModel = (StressHistoryViewModel) new ViewModelProvider(this).get(StressHistoryViewModel.class);
        if (u1()) {
            StressHistoryViewModel stressHistoryViewModel = this.mViewModel;
            Intrinsics.checkNotNull(stressHistoryViewModel);
            FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
            Intrinsics.checkNotNull(familyMoreDataDetailConfigBean);
            stressHistoryViewModel.G(familyMoreDataDetailConfigBean.getSsoid());
        }
        StressHistoryViewModel stressHistoryViewModel2 = this.mViewModel;
        Intrinsics.checkNotNull(stressHistoryViewModel2);
        stressHistoryViewModel2.D().observe(this, this.mStressDayBeanObserver);
        StressHistoryViewModel stressHistoryViewModel3 = this.mViewModel;
        Intrinsics.checkNotNull(stressHistoryViewModel3);
        stressHistoryViewModel3.E().observe(this, this.mStressDayStatObserver);
        StressHistoryViewModel stressHistoryViewModel4 = this.mViewModel;
        Intrinsics.checkNotNull(stressHistoryViewModel4);
        stressHistoryViewModel4.C().observe(this, this.mStressDayLastDataObserver);
        this.averageLiveData.observe(this, this.averageObserver);
        this.balanceLiveData.observe(this, this.balanceObserver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u1() {
        return this.familyDetailConfig != null;
    }

    public static final void z1(StressHistoryDayFragment stressHistoryDayFragment, List dayBeanList) {
        Intrinsics.checkNotNullParameter(dayBeanList, "dayBeanList");
        rnl.a("StressHistoryDayFragment", "mStressDayBeanObserver size is " + dayBeanList.size());
        vkl vklVar = stressHistoryDayFragment.mPaging;
        if (vklVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaging");
            vklVar = null;
        }
        vklVar.j(dayBeanList);
    }

    public final void L1(int position) {
        StressDayChart stressDayChart = this.mDayChart;
        if (stressDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart = null;
        }
        stressDayChart.f(position);
    }

    public final void N1() {
        StressDayChart stressDayChart = this.mDayChart;
        if (stressDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart = null;
        }
        stressDayChart.g();
    }

    public final void S1(long timestamp) {
        if (getActivity() == null) {
            return;
        }
        TextView textView = null;
        if (LocalDate.now().getYear() == i55.q(timestamp)) {
            TextView textView2 = this.mTvStressDate;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStressDate");
            } else {
                textView = textView2;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s，%s", Arrays.copyOf(new Object[]{op9.d(timestamp, "MMMdd"), op9.a(requireActivity(), timestamp)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            return;
        }
        TextView textView3 = this.mTvStressDate;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStressDate");
        } else {
            textView = textView3;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("%s，%s", Arrays.copyOf(new Object[]{op9.d(timestamp, "yyyyMMMdd"), op9.a(requireActivity(), timestamp)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView.setText(str2);
    }

    public final void T0() {
        StressDayChart stressDayChart = this.mDayChart;
        if (stressDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart = null;
        }
        stressDayChart.d();
    }

    public final void U1(StressDayBean dayBean) {
        StressHistoryViewModel stressHistoryViewModel = this.mViewModel;
        Intrinsics.checkNotNull(stressHistoryViewModel);
        stressHistoryViewModel.s(this.averageLiveData, dayBean.getHalfHourData());
    }

    public final void X1(StressDayBean dayBean) {
        StressHistoryViewModel stressHistoryViewModel = this.mViewModel;
        Intrinsics.checkNotNull(stressHistoryViewModel);
        stressHistoryViewModel.u(this.balanceLiveData, dayBean.getHalfHourData(), ChartType.DAY);
    }

    public final void Y1(long startTime, long endTime) {
        StressHistoryViewModel stressHistoryViewModel = this.mViewModel;
        Intrinsics.checkNotNull(stressHistoryViewModel);
        stressHistoryViewModel.y(startTime, endTime);
    }

    public final void Z1(Stress dayLastData) {
        int stressValue = dayLastData.getStressValue();
        String string = getString(R$string.health_stress_recent_format, String.valueOf(stressValue), getString(bpl.f(stressValue)));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R$string.health_stress_detail_recent_time, i55.a(dayLastData.getDataCreatedTimestamp(), "HH:mm"));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        StressDetailView stressDetailView = this.mDetailView;
        if (stressDetailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailView");
            stressDetailView = null;
        }
        stressDetailView.i(R$string.health_stress_recent, string2, string);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1() {
        boolean z;
        final View viewG0 = g0(R$id.health_stress_top_tips);
        final hnh hnhVarM = hnh.m("health_common_sp_name");
        ip4 ip4Var = lo4.managerApi;
        UserDeviceInfo userDeviceInfoH = ip4Var.h();
        if (userDeviceInfoH != null) {
            z = pll.a(userDeviceInfoH.getModel()).x0();
        }
        viewG0.setVisibility((u1() || !z || !ip4Var.m().c() || hnhVarM.h("health_stress_day_top_tips_dismissed", false)) ? 8 : 0);
        g0(R$id.iv_stress_top_tips_close).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.qml
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StressHistoryDayFragment.c1(viewG0, hnhVarM, view);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_stress_fragment_history_day;
    }

    public final void h2(StressDayBean stressDayBean, int position) {
        StressTSData stressTSData = stressDayBean.getDataList().get(0);
        Intrinsics.checkNotNullExpressionValue(stressTSData, "get(...)");
        StressTSData stressTSData2 = stressTSData;
        S1(stressTSData2.getTimestamp());
        n2(position);
        m2();
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(stressTSData2.getTimestamp()), ZoneId.systemDefault()).toLocalDate();
        long jK = i55.k(stressTSData2.getTimestamp());
        LocalDate localDatePlusDays = localDate.plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        Y1(jK, v1(localDatePlusDays) - 1000);
        U1(stressDayBean);
        X1(stressDayBean);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        a1();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Z0();
        t1();
        View viewG0 = g0(R$id.tv_date);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        this.mTvStressDate = (TextView) viewG0;
        View viewG02 = g0(R$id.date_icon);
        Intrinsics.checkNotNullExpressionValue(viewG02, "findViewById(...)");
        this.mIvStressIcon = (ImageView) viewG02;
        View viewG03 = g0(R$id.iv_previous);
        Intrinsics.checkNotNullExpressionValue(viewG03, "findViewById(...)");
        this.mPrevious = viewG03;
        View viewG04 = g0(R$id.iv_next);
        Intrinsics.checkNotNullExpressionValue(viewG04, "findViewById(...)");
        this.mNext = viewG04;
        View viewG05 = g0(R$id.chart_health_stress_history_day);
        Intrinsics.checkNotNullExpressionValue(viewG05, "findViewById(...)");
        this.mDayChart = (StressDayChart) viewG05;
        View viewG06 = g0(R$id.health_stress_detail);
        Intrinsics.checkNotNullExpressionValue(viewG06, "findViewById(...)");
        this.mDetailView = (StressDetailView) viewG06;
        View viewG07 = g0(R$id.view_health_stress_percent);
        Intrinsics.checkNotNullExpressionValue(viewG07, "findViewById(...)");
        this.mPercentView = (StressPercentPieView) viewG07;
        int i = R$id.loading_health_stress_day;
        View viewG08 = g0(i);
        Intrinsics.checkNotNullExpressionValue(viewG08, "findViewById(...)");
        this.mLoading = (LinearLayout) viewG08;
        View viewG09 = g0(R$id.health_stress_range_text);
        Intrinsics.checkNotNullExpressionValue(viewG09, "findViewById(...)");
        this.mTvStressRangeText = (TextView) viewG09;
        View viewG010 = g0(R$id.tv_health_stress_range);
        Intrinsics.checkNotNullExpressionValue(viewG010, "findViewById(...)");
        this.mTvStressRange = (TextView) viewG010;
        View viewG011 = g0(R$id.tv_health_stress_no_data);
        Intrinsics.checkNotNullExpressionValue(viewG011, "findViewById(...)");
        this.mTvStressNoData = (TextView) viewG011;
        View viewG012 = g0(R$id.scrollview_stress);
        Intrinsics.checkNotNullExpressionValue(viewG012, "findViewById(...)");
        this.mScrollView = (ScrollView) viewG012;
        b1();
        rlo.d(this, g0(R$id.stress_day_base_content_container));
        rlo.d(this, g0(R$id.fl_stress_date_container));
        rlo.e(this, g0(R$id.ll_range_container));
        rlo.e(this, g0(R$id.health_stress_view_explanation));
        rlo.e(this, g0(i));
        this.mPaging = new vkl(new Function2() { // from class: com.oplus.aiunit.vision.iml
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return StressHistoryDayFragment.i1(this.i, (Long) obj, (Long) obj2);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.rml
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return StressHistoryDayFragment.j1(this.i, (List) obj, ((Integer) obj2).intValue());
            }
        });
        StressDayChart stressDayChart = this.mDayChart;
        ScrollView scrollView = null;
        if (stressDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart = null;
        }
        stressDayChart.getUpdateChartLiveData().observe(this, this.mUpdateChartObserver);
        this.mPageListener = new ViewPager.OnPageChangeListener() { // from class: com.heytap.health.stress.ui.StressHistoryDayFragment.initView.3
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                StressHistoryDayFragment.this.L1(position);
                rnl.c("StressHistoryDayFragment", "chart onPageSelected: " + position);
                StressDayChart stressDayChart2 = StressHistoryDayFragment.this.mDayChart;
                vkl vklVar = null;
                if (stressDayChart2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
                    stressDayChart2 = null;
                }
                List<StressDayBean> data = stressDayChart2.getData();
                StressDayChart stressDayChart3 = StressHistoryDayFragment.this.mDayChart;
                if (stressDayChart3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
                    stressDayChart3 = null;
                }
                StressDayBean stressDayBean = data.get(stressDayChart3.getCurrentItem());
                StressHistoryDayFragment.this.mCurrentPage = position;
                StressHistoryDayFragment stressHistoryDayFragment = StressHistoryDayFragment.this;
                Intrinsics.checkNotNull(stressDayBean);
                stressHistoryDayFragment.h2(stressDayBean, position);
                if (LocalDate.now().isEqual(LocalDateTime.ofInstant(Instant.ofEpochMilli(stressDayBean.getStartTime()), ZoneId.systemDefault()).toLocalDate())) {
                    return;
                }
                StressHistoryDayFragment stressHistoryDayFragment2 = StressHistoryDayFragment.this;
                vkl vklVar2 = stressHistoryDayFragment2.mPaging;
                if (vklVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPaging");
                    vklVar2 = null;
                }
                stressHistoryDayFragment2.ifNext = position == vklVar2.g().size() - 1;
                vkl vklVar3 = StressHistoryDayFragment.this.mPaging;
                if (vklVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPaging");
                } else {
                    vklVar = vklVar3;
                }
                vklVar.c(position);
            }
        };
        StressDayChart stressDayChart2 = this.mDayChart;
        if (stressDayChart2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart2 = null;
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.mPageListener;
        Intrinsics.checkNotNull(onPageChangeListener);
        stressDayChart2.addOnPageChangeListener(onPageChangeListener);
        View view2 = this.mPrevious;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPrevious");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sml
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) throws Resources.NotFoundException {
                StressHistoryDayFragment.n1(this.i, view3);
            }
        });
        View view3 = this.mNext;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNext");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tml
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) throws Resources.NotFoundException {
                StressHistoryDayFragment.o1(this.i, view4);
            }
        });
        TextView textView = this.mTvStressDate;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStressDate");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.uml
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                StressHistoryDayFragment.q1(this.i, view4);
            }
        });
        ImageView imageView = this.mIvStressIcon;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvStressIcon");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.vml
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                StressHistoryDayFragment.r1(this.i, view4);
            }
        });
        StressPercentPieView stressPercentPieView = this.mPercentView;
        if (stressPercentPieView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPercentView");
            stressPercentPieView = null;
        }
        stressPercentPieView.setTitle(R$string.health_stress_percent);
        StressDetailView stressDetailView = this.mDetailView;
        if (stressDetailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailView");
            stressDetailView = null;
        }
        stressDetailView.h(R$string.health_stress_recent, "- -");
        StressDetailView stressDetailView2 = this.mDetailView;
        if (stressDetailView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailView");
            stressDetailView2 = null;
        }
        stressDetailView2.j(R$string.health_stress_average, "- -");
        StressDetailView stressDetailView3 = this.mDetailView;
        if (stressDetailView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailView");
            stressDetailView3 = null;
        }
        stressDetailView3.k(R$string.health_stress_day_assessment, "- -");
        StressDetailView stressDetailView4 = this.mDetailView;
        if (stressDetailView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailView");
            stressDetailView4 = null;
        }
        stressDetailView4.setFirstLayoutOnClickListener(new StressDetailView.a() { // from class: com.oplus.aiunit.vision.wml
            @Override // com.heytap.health.stress.view.StressDetailView.a
            public final void d(String str) {
                StressHistoryDayFragment.s1(this.a, str);
            }
        });
        StressDetailView stressDetailView5 = this.mDetailView;
        if (stressDetailView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailView");
            stressDetailView5 = null;
        }
        stressDetailView5.setSecondLayoutOnClickListener(new StressDetailView.a() { // from class: com.oplus.aiunit.vision.xml
            @Override // com.heytap.health.stress.view.StressDetailView.a
            public final void d(String str) {
                StressHistoryDayFragment.e1(this.a, str);
            }
        });
        StressDetailView stressDetailView6 = this.mDetailView;
        if (stressDetailView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDetailView");
            stressDetailView6 = null;
        }
        stressDetailView6.setThirdLayoutOnClickListener(new StressDetailView.a() { // from class: com.oplus.aiunit.vision.yml
            @Override // com.heytap.health.stress.view.StressDetailView.a
            public final void d(String str) {
                StressHistoryDayFragment.f1(this.a, str);
            }
        });
        StressDayChart stressDayChart3 = this.mDayChart;
        if (stressDayChart3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart3 = null;
        }
        stressDayChart3.setOnChartValueSelectedListener(new c());
        CommonScrollTopLineView commonScrollTopLineView = (CommonScrollTopLineView) g0(R$id.top_line);
        Context context = getContext();
        ScrollView scrollView2 = this.mScrollView;
        if (scrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mScrollView");
        } else {
            scrollView = scrollView2;
        }
        commonScrollTopLineView.l(context, scrollView);
    }

    public final void m2() {
        StressDayChart stressDayChart = this.mDayChart;
        View view = null;
        if (stressDayChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart = null;
        }
        List<StressDayBean> data = stressDayChart.getData();
        StressDayChart stressDayChart2 = this.mDayChart;
        if (stressDayChart2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDayChart");
            stressDayChart2 = null;
        }
        StressTSData stressTSData = data.get(stressDayChart2.getCurrentItem()).getDataList().get(0);
        Intrinsics.checkNotNullExpressionValue(stressTSData, "get(...)");
        long timestamp = stressTSData.getTimestamp();
        S1(timestamp);
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate();
        vkl vklVar = this.mPaging;
        if (vklVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaging");
            vklVar = null;
        }
        LocalDate localDate2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(vklVar.getFirstDataTime()), ZoneId.systemDefault()).toLocalDate();
        if (localDate.compareTo((ChronoLocalDate) LocalDate.now()) == 0 && localDate.compareTo((ChronoLocalDate) localDate2) == 0) {
            View view2 = this.mNext;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNext");
                view2 = null;
            }
            view2.setVisibility(8);
            View view3 = this.mPrevious;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPrevious");
            } else {
                view = view3;
            }
            view.setVisibility(8);
            return;
        }
        if (localDate.compareTo((ChronoLocalDate) LocalDate.now()) == 0) {
            View view4 = this.mNext;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNext");
                view4 = null;
            }
            view4.setVisibility(8);
            View view5 = this.mPrevious;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPrevious");
            } else {
                view = view5;
            }
            view.setVisibility(0);
            return;
        }
        if (localDate.compareTo((ChronoLocalDate) localDate2) == 0) {
            View view6 = this.mNext;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNext");
                view6 = null;
            }
            view6.setVisibility(0);
            View view7 = this.mPrevious;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPrevious");
            } else {
                view = view7;
            }
            view.setVisibility(8);
            return;
        }
        View view8 = this.mNext;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNext");
            view8 = null;
        }
        view8.setVisibility(0);
        View view9 = this.mPrevious;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPrevious");
        } else {
            view = view9;
        }
        view.setVisibility(0);
    }

    public final void n2(int position) {
        rnl.c("StressHistoryDayFragment", "updatePercentChart, position = " + position);
        if (position > this.mDayStatDataList.size() - 1) {
            rnl.b("StressHistoryDayFragment", "updatePercentChart data failed, position = " + position + ", size = " + this.mDayStatDataList.size());
            return;
        }
        StressDataStat stressDataStat = this.mDayStatDataList.get(position);
        TextView textView = null;
        if (bpl.e(stressDataStat)) {
            StressPercentPieView stressPercentPieView = this.mPercentView;
            if (stressPercentPieView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPercentView");
                stressPercentPieView = null;
            }
            stressPercentPieView.g();
            TextView textView2 = this.mTvStressRange;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStressRange");
                textView2 = null;
            }
            textView2.setText("");
            TextView textView3 = this.mTvStressRange;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStressRange");
                textView3 = null;
            }
            textView3.setVisibility(4);
            TextView textView4 = this.mTvStressNoData;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStressNoData");
                textView4 = null;
            }
            textView4.setText(R$string.health_stress_no_data);
            TextView textView5 = this.mTvStressNoData;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStressNoData");
                textView5 = null;
            }
            textView5.setVisibility(0);
            TextView textView6 = this.mTvStressRangeText;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStressRangeText");
            } else {
                textView = textView6;
            }
            textView.setVisibility(0);
            return;
        }
        StressPercentPieView stressPercentPieView2 = this.mPercentView;
        if (stressPercentPieView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPercentView");
            stressPercentPieView2 = null;
        }
        stressPercentPieView2.setData(stressDataStat);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%d-%d", Arrays.copyOf(new Object[]{Integer.valueOf(stressDataStat.getMinStress()), Integer.valueOf(stressDataStat.getMaxStress())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        TextView textView7 = this.mTvStressRange;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStressRange");
            textView7 = null;
        }
        textView7.setText(str);
        TextView textView8 = this.mTvStressRange;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStressRange");
            textView8 = null;
        }
        textView8.setVisibility(0);
        TextView textView9 = this.mTvStressRangeText;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStressRangeText");
            textView9 = null;
        }
        textView9.setVisibility(0);
        TextView textView10 = this.mTvStressNoData;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStressNoData");
            textView10 = null;
        }
        textView10.setText("");
        TextView textView11 = this.mTvStressNoData;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStressNoData");
        } else {
            textView = textView11;
        }
        textView.setVisibility(8);
    }

    public final void p2(boolean valid) {
        TextView textView = null;
        if (valid) {
            TextView textView2 = this.mTvStressRange;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStressRange");
                textView2 = null;
            }
            textView2.setVisibility(4);
            TextView textView3 = this.mTvStressRangeText;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStressRangeText");
                textView3 = null;
            }
            textView3.setVisibility(4);
            TextView textView4 = this.mTvStressNoData;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvStressNoData");
            } else {
                textView = textView4;
            }
            textView.setVisibility(4);
            return;
        }
        TextView textView5 = this.mTvStressRange;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStressRange");
            textView5 = null;
        }
        textView5.setVisibility(0);
        TextView textView6 = this.mTvStressRangeText;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStressRangeText");
            textView6 = null;
        }
        textView6.setVisibility(0);
        TextView textView7 = this.mTvStressNoData;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvStressNoData");
        } else {
            textView = textView7;
        }
        textView.setVisibility(0);
    }

    public final long v1(LocalDate localDate) {
        return localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }
}
