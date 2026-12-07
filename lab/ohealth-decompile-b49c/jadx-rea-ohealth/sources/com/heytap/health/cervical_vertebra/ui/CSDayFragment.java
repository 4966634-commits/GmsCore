package com.heytap.health.cervical_vertebra.ui;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.cervicalspine.CervicalSpineAction;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.base.view.recyclercard.a;
import com.heytap.health.cervical_vertebra.R$id;
import com.heytap.health.cervical_vertebra.R$layout;
import com.heytap.health.cervical_vertebra.R$string;
import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.cervical_vertebra.bean.CSStatData;
import com.heytap.health.cervical_vertebra.bean.CervicalVertebraSettings;
import com.heytap.health.cervical_vertebra.ui.CSDayFragment;
import com.heytap.health.cervical_vertebra.view.CSBarChart;
import com.heytap.health.cervical_vertebra.viewmodel.CSStoreViewModel;
import com.heytap.health.cervical_vertebra.viewmodel.CervicalVertebraViewModel;
import com.heytap.health.cervical_vertebra.viewmodel.HandsetStateViewModel;
import com.heytap.health.cervical_vertebra.viewmodel.MobilityResultViewModel;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.health.storemodel.DataModel;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.aj2;
import com.oplus.aiunit.vision.al0;
import com.oplus.aiunit.vision.bj2;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.dk2;
import com.oplus.aiunit.vision.ej2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fi2;
import com.oplus.aiunit.vision.gj2;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.ii2;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pj2;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.t45;
import com.oplus.aiunit.vision.x45;
import com.oplus.aiunit.vision.xfl;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.xt7;
import com.oplus.aiunit.vision.yfl;
import com.oplus.aiunit.vision.zbc;
import com.platform.account.webview.constant.Constants;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u0088\u00012\u00020\u0001:\u0007#\u0089\u0001\u008a\u0001\u008b\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\b\u0018\u00010\u0010R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0003J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0003J\u0017\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u001bH\u0016¢\u0006\u0004\b.\u0010\u001eR\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R \u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R&\u0010?\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0<078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010:R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00130<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010H\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010>R$\u0010M\u001a\u00020!2\u0006\u0010I\u001a\u00020!8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bJ\u0010K\"\u0004\bL\u0010$R\u001b\u0010Q\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010\u0006R\u0016\u0010T\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010SR\u0014\u0010Y\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010XR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001b\u0010b\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010O\u001a\u0004\b`\u0010aR\u001b\u0010g\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010O\u001a\u0004\be\u0010fR\u001b\u0010l\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010O\u001a\u0004\bj\u0010kR\u001b\u0010p\u001a\u00020m8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010O\u001a\u0004\bn\u0010oR\u001b\u0010u\u001a\u00020q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010O\u001a\u0004\bs\u0010tR\u0016\u0010y\u001a\u00020v8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010}\u001a\u00020z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b{\u0010|R\u001e\u0010\u0082\u0001\u001a\u00020~8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\b\u007f\u0010O\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\"\u0010\u0087\u0001\u001a\r \u0084\u0001*\u0005\u0018\u00010\u0083\u00010\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001¨\u0006\u008c\u0001"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment;", "Lcom/heytap/health/cervical_vertebra/ui/CSBaseFragment;", "<init>", "()V", "Lcom/oplus/aiunit/vision/xfl;", "b3", "()Lcom/oplus/aiunit/vision/xfl;", "", "c3", "", "position", "lastPosition", "", "g3", "(II)Z", CityBean.POS, "Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment$BaseVH;", "O2", "(I)Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment$BaseVH;", "", "startTime", "endTime", "h3", "(JJ)V", "l3", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "R0", Constants.JS_ACTION_ON_RESUME, "Ljava/time/LocalDate;", "date", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "", "Lcom/heytap/health/base/view/recyclercard/a;", "r0", "()Ljava/util/List;", "W0", "X0", "V0", "initData", "v", "onClick", "Landroidx/recyclerview/widget/COUIRecyclerView;", UserInfo.SEX_FEMALE, "Landroidx/recyclerview/widget/COUIRecyclerView;", "rvCsCard", "Landroidx/viewpager2/widget/ViewPager2;", "G", "Landroidx/viewpager2/widget/ViewPager2;", "vpChart", "", "Lcom/heytap/health/cervical_vertebra/bean/CSStatData;", "H", "Ljava/util/Map;", "mDataStatMap", "", "Lcom/heytap/health/cervical_vertebra/bean/CSData;", "I", "mDataMap", "L", "Ljava/util/List;", "mDataTimeList", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "M", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "mPageLister", "Q", "currentPosition", "value", "R", "Ljava/time/LocalDate;", "j3", "currentDate", ExifInterface.LONGITUDE_WEST, "Lkotlin/Lazy;", "S2", "mStoreRealize", "X", "Z", "mClickDate", "Y", "firstLoad", "Lcom/oplus/aiunit/vision/bj2;", "Lcom/oplus/aiunit/vision/bj2;", "evaluateCard", "Lcom/oplus/aiunit/vision/dk2;", "d0", "Lcom/oplus/aiunit/vision/dk2;", "csHeadDownRatioCard", "Lcom/oplus/aiunit/vision/fi2;", "e0", "K2", "()Lcom/oplus/aiunit/vision/fi2;", "csAboutCard", "Lcom/oplus/aiunit/vision/aj2;", "f0", "M2", "()Lcom/oplus/aiunit/vision/aj2;", "csDownloadHeadphoneAppCard", "Lcom/oplus/aiunit/vision/zbc;", "g0", "T2", "()Lcom/oplus/aiunit/vision/zbc;", "symmetryCard", "Lcom/oplus/aiunit/vision/ii2;", "L2", "()Lcom/oplus/aiunit/vision/ii2;", "csActivityCard", "Lcom/oplus/aiunit/vision/pj2;", "i0", "N2", "()Lcom/oplus/aiunit/vision/pj2;", "csRealTimeCard", "Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityResultViewModel;", "j0", "Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityResultViewModel;", "evaluateViewModel", "Lcom/heytap/health/cervical_vertebra/viewmodel/CervicalVertebraViewModel;", "k0", "Lcom/heytap/health/cervical_vertebra/viewmodel/CervicalVertebraViewModel;", "cervicalVertebraViewModel", "Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", "l0", "P2", "()Lcom/heytap/health/cervical_vertebra/viewmodel/HandsetStateViewModel;", "handsetStateVM", "", "kotlin.jvm.PlatformType", "m0", "Ljava/lang/String;", "minuteUnit", "n0", "ChartPageAdapter", "BaseVH", "ChartPageItemVH", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCSDayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CSDayFragment.kt\ncom/heytap/health/cervical_vertebra/ui/CSDayFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,637:1\n1869#2,2:638\n1869#2,2:640\n*S KotlinDebug\n*F\n+ 1 CSDayFragment.kt\ncom/heytap/health/cervical_vertebra/ui/CSDayFragment\n*L\n325#1:638,2\n331#1:640,2\n*E\n"})
/* loaded from: classes8.dex */
public final class CSDayFragment extends CSBaseFragment {

    /* renamed from: n0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: F, reason: from kotlin metadata */
    public COUIRecyclerView rvCsCard;

    /* renamed from: G, reason: from kotlin metadata */
    public ViewPager2 vpChart;

    /* renamed from: M, reason: from kotlin metadata */
    @Nullable
    public ViewPager2.OnPageChangeCallback mPageLister;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public LocalDate currentDate;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public final Lazy mStoreRealize;

    /* renamed from: X, reason: from kotlin metadata */
    public boolean mClickDate;

    /* renamed from: Y, reason: from kotlin metadata */
    public boolean firstLoad;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public final bj2 evaluateCard;

    /* renamed from: d0, reason: from kotlin metadata */
    @NotNull
    public final dk2 csHeadDownRatioCard;

    /* renamed from: e0, reason: from kotlin metadata */
    @NotNull
    public final Lazy csAboutCard;

    /* renamed from: f0, reason: from kotlin metadata */
    @NotNull
    public final Lazy csDownloadHeadphoneAppCard;

    /* renamed from: g0, reason: from kotlin metadata */
    @NotNull
    public final Lazy symmetryCard;

    /* renamed from: h0, reason: from kotlin metadata */
    @NotNull
    public final Lazy csActivityCard;

    /* renamed from: i0, reason: from kotlin metadata */
    @NotNull
    public final Lazy csRealTimeCard;

    /* renamed from: j0, reason: from kotlin metadata */
    public MobilityResultViewModel evaluateViewModel;

    /* renamed from: k0, reason: from kotlin metadata */
    public CervicalVertebraViewModel cervicalVertebraViewModel;

    /* renamed from: l0, reason: from kotlin metadata */
    @NotNull
    public final Lazy handsetStateVM;

    /* renamed from: m0, reason: from kotlin metadata */
    public final String minuteUnit;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final Map<Long, CSStatData> mDataStatMap = new LinkedHashMap();

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final Map<Long, List<CSData>> mDataMap = new LinkedHashMap();

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final List<Long> mDataTimeList = new ArrayList();

    /* renamed from: Q, reason: from kotlin metadata */
    public int currentPosition = -1;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b¦\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH&¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment$BaseVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment;Landroid/view/View;)V", "", "position", "", "H", "(I)V", "G", "()V", "I", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public abstract class BaseVH extends RecyclerView.ViewHolder {
        public final /* synthetic */ CSDayFragment i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BaseVH(@NotNull CSDayFragment cSDayFragment, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.i = cSDayFragment;
        }

        public abstract void G();

        public abstract void H(int position);

        public abstract void I();
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment$ChartPageAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment$BaseVH;", "Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment;", "<init>", "(Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment$BaseVH;", "holder", "position", "", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment$BaseVH;I)V", "getItemCount", "()I", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ChartPageAdapter extends RecyclerView.Adapter<BaseVH> {
        public ChartPageAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return CSDayFragment.this.mDataTimeList.size();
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
            View viewInflate = View.inflate(parent.getContext(), R$layout.health_cs_vp_item_cs_day_chart, null);
            viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            CSDayFragment cSDayFragment = CSDayFragment.this;
            Intrinsics.checkNotNull(viewInflate);
            return new ChartPageItemVH(cSDayFragment, viewInflate);
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u001c\u0010\u0013\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0017\u001a\n \u0010*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R\u001c\u0010\u001b\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment$ChartPageItemVH;", "Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment$BaseVH;", "Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment;Landroid/view/View;)V", "", "position", "", "H", "(I)V", "G", "()V", "I", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "j", "Landroid/widget/TextView;", "itemTvTitle", "Lcom/heytap/health/cervical_vertebra/view/CSBarChart;", "k", "Lcom/heytap/health/cervical_vertebra/view/CSBarChart;", "itemBarChart", CmcdData.STREAM_TYPE_LIVE, "itemTvTotalTime", CmcdData.OBJECT_TYPE_MANIFEST, "itemTvNoData", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ChartPageItemVH extends BaseVH {

        /* renamed from: j, reason: from kotlin metadata */
        public final TextView itemTvTitle;

        /* renamed from: k, reason: from kotlin metadata */
        public final CSBarChart itemBarChart;

        /* renamed from: l, reason: from kotlin metadata */
        public final TextView itemTvTotalTime;

        /* renamed from: m, reason: from kotlin metadata */
        public final TextView itemTvNoData;
        public final /* synthetic */ CSDayFragment n;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006R\u001c\u0010\u000b\u001a\n \b*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\n \b*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\u000e"}, d2 = {"com/heytap/health/cervical_vertebra/ui/CSDayFragment$ChartPageItemVH$a", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "hourUnit", "b", "minuteUnit", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends MarkerViewValueFormatter {

            /* renamed from: a, reason: from kotlin metadata */
            public final String hourUnit = xt7.f(R$string.health_cs_unit_hour);

            /* renamed from: b, reason: from kotlin metadata */
            public final String minuteUnit = xt7.f(R$string.health_cs_unit_minute);

            @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
            public String getContentLabel(Entry entry) {
                Intrinsics.checkNotNullParameter(entry, "entry");
                if (!(entry.getData() instanceof CSData)) {
                    return null;
                }
                Object data = entry.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.cervical_vertebra.bean.CSData");
                CSData cSData = (CSData) data;
                float goodSeconds = ((cSData.getGoodSeconds() + cSData.getMildSeconds()) + cSData.getHeavySeconds()) / 60.0f;
                float f = 60;
                float f2 = goodSeconds / f;
                float f3 = goodSeconds % f;
                int i = (int) f2;
                if (i > 0) {
                    return i + this.hourUnit + MathKt.roundToInt(f3) + this.minuteUnit;
                }
                if (f3 <= 0.0f) {
                    return "--" + this.minuteUnit;
                }
                return ej2.i().format(Float.valueOf(f3)) + this.minuteUnit;
            }

            @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
            public String getTitleLabel(Entry entry) {
                Intrinsics.checkNotNullParameter(entry, "entry");
                if (!(entry.getData() instanceof CSData)) {
                    return null;
                }
                Object data = entry.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.cervical_vertebra.bean.CSData");
                CSData cSData = (CSData) data;
                String strD = op9.d(cSData.getDate() + 3600000, "HH:mm");
                return op9.d(cSData.getDate(), "HH:mm") + "-" + strD;
            }
        }

        @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/cervical_vertebra/ui/CSDayFragment$ChartPageItemVH$b", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b implements OnChartValueSelectedListener {
            public b() {
            }

            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onNothingSelected() {
                ChartPageItemVH.this.itemTvTitle.setVisibility(0);
                ChartPageItemVH.this.itemTvTotalTime.setVisibility(0);
            }

            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onValueSelected(Entry e, Highlight h) {
                Intrinsics.checkNotNullParameter(e, "e");
                Intrinsics.checkNotNullParameter(h, "h");
                if (e.getY() > 0.0f) {
                    ChartPageItemVH.this.itemTvTitle.setVisibility(4);
                    ChartPageItemVH.this.itemTvTotalTime.setVisibility(4);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChartPageItemVH(@NotNull final CSDayFragment cSDayFragment, View itemView) {
            super(cSDayFragment, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.n = cSDayFragment;
            this.itemTvTitle = (TextView) itemView.findViewById(R$id.tv_desc);
            final CSBarChart cSBarChart = (CSBarChart) itemView.findViewById(R$id.bar_chart);
            this.itemBarChart = cSBarChart;
            this.itemTvTotalTime = (TextView) itemView.findViewById(R$id.tv_total_time);
            this.itemTvNoData = (TextView) itemView.findViewById(R$id.tv_no_data);
            cSBarChart.initLifecycle(cSDayFragment);
            cSBarChart.setNoDataText("");
            cSBarChart.setXAxisLabelCount(5);
            cSBarChart.setMStyle(CSBarChart.Style.DAY);
            cSBarChart.setXAxisTimeUnit(TimeUnit.HOUR);
            cSBarChart.setBarWidth(0.5f);
            cSBarChart.setXAxisMinimum(-0.35f);
            cSBarChart.setXAxisMaximum(24.35f);
            cSBarChart.customOffsetsEnabled(true, true, true, true);
            cSBarChart.setOffsets(0.0f, 84.0f, 34.0f, 40.0f);
            cSBarChart.getAxisRight().setYOffset(10.0f);
            cSBarChart.getAxisRight().setXOffset(3.0f);
            cSBarChart.setRadius(2.0f);
            cSBarChart.getXAxis().setYOffset(14.0f);
            XAxis xAxis = cSBarChart.getXAxis();
            xAxis.setDrawAxisLine(true);
            xAxis.setAxisLineColor(cSBarChart.getContext().getColor(R$color.lib_core_charts_grid_line));
            float[] fArr = new float[2];
            for (int i = 0; i < 2; i++) {
                fArr[i] = oth.a(cSBarChart.getContext(), 3.0f);
            }
            xAxis.setAxisLineDashedLine(new DashPathEffect(fArr, 0.0f));
            xAxis.setAxisLineWidth(0.6f);
            cSBarChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.vi2
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i2, double d) {
                    return CSDayFragment.ChartPageItemVH.L(cSBarChart, i2, d);
                }
            });
            cSBarChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.wi2
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i2, double d) {
                    return CSDayFragment.ChartPageItemVH.J(cSDayFragment, i2, d);
                }
            });
            cSBarChart.setYAxisLabelCount(3);
            cSBarChart.enableSkipBarWidthOffset();
            cSBarChart.highlightValue(null);
            cSBarChart.setUseDefaultLabelPosition(true);
            cSBarChart.post(new Runnable() { // from class: com.oplus.aiunit.vision.xi2
                @Override // java.lang.Runnable
                public final void run() {
                    CSDayFragment.ChartPageItemVH.K(cSBarChart);
                }
            });
            YAxis axisRight = cSBarChart.getAxisRight();
            float[] fArr2 = new float[2];
            for (int i2 = 0; i2 < 2; i2++) {
                fArr2[i2] = oth.a(cSBarChart.getContext(), 3.0f);
            }
            axisRight.setGridDashedLine(new DashPathEffect(fArr2, 0.0f));
            cSBarChart.getXAxis().setGranularityEnabled(true);
            cSBarChart.getXAxis().setGranularity(0.5f);
            cSBarChart.setForceRadiusHalfBarWidth(false);
            cSBarChart.setMarker(new CommonMarkerView(cSBarChart.getContext(), new a()));
            cSBarChart.setHighlightPerTapEnabled(true);
            cSBarChart.setHighlightPerDragEnabled(false);
            cSBarChart.setOnChartValueSelectedListener(new b());
        }

        public static String J(CSDayFragment cSDayFragment, int i, double d) {
            return c3d.h((int) (d / 60000.0f)) + cSDayFragment.minuteUnit;
        }

        public static void K(CSBarChart cSBarChart) {
            if (cSBarChart.getRendererXAxis() instanceof LineCombinedXAxisRenderer) {
                float[] fArr = {0.0f, cSBarChart.getViewPortHandler().contentRight() + cSBarChart.getViewPortHandler().offsetRight()};
                XAxisRenderer rendererXAxis = cSBarChart.getRendererXAxis();
                Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
                ((LineCombinedXAxisRenderer) rendererXAxis).setGridLinePos(new float[]{0.0f, cSBarChart.getWidth() - oth.a(cSBarChart.getContext(), 34.0f)});
                XAxisRenderer rendererXAxis2 = cSBarChart.getRendererXAxis();
                Intrinsics.checkNotNull(rendererXAxis2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
                ((LineCombinedXAxisRenderer) rendererXAxis2).setAxisLineStartEndPos(fArr);
            }
        }

        public static String L(CSBarChart cSBarChart, int i, double d) {
            return c3d.h((int) (d - cSBarChart.getxStart()));
        }

        @Override // com.heytap.health.cervical_vertebra.ui.CSDayFragment.BaseVH
        public void G() {
            f2b.c("CSDayFragment", "animate itemBarChart");
            this.itemBarChart.animateWaveY();
        }

        @Override // com.heytap.health.cervical_vertebra.ui.CSDayFragment.BaseVH
        public void H(int position) {
            long jLongValue = ((Number) this.n.mDataTimeList.get(position)).longValue();
            List<CSData> list = (List) this.n.mDataMap.get(Long.valueOf(jLongValue));
            CSStatData cSStatData = (CSStatData) this.n.mDataStatMap.get(Long.valueOf(jLongValue));
            long wearingSeconds = cSStatData != null ? cSStatData.getWearingSeconds() : 0L;
            if (wearingSeconds == 0) {
                this.itemTvNoData.setVisibility(0);
                this.itemTvTotalTime.setVisibility(8);
                this.itemTvTotalTime.setText("");
            } else {
                this.itemTvNoData.setVisibility(8);
                this.itemTvTotalTime.setVisibility(0);
                this.itemTvTotalTime.setText(ej2.f(wearingSeconds, 34.0f));
            }
            CSBarChart cSBarChart = this.itemBarChart;
            cSBarChart.setXStart(cSBarChart.getXAxisTimeUnit().timeStampToUnitDouble(jLongValue));
            this.itemBarChart.setChartData(list);
            I();
        }

        @Override // com.heytap.health.cervical_vertebra.ui.CSDayFragment.BaseVH
        public void I() {
            ChartAnimator animator = this.itemBarChart.getAnimator();
            if (animator instanceof CustomChartAnimator) {
                ((CustomChartAnimator) animator).resetChartYAxisToZeroState();
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment$a;", "", "<init>", "()V", "Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/cervical_vertebra/ui/CSDayFragment;", "", "TAG", "Ljava/lang/String;", "", "PRELOAD_SIZE", "J", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cervical_vertebra.ui.CSDayFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CSDayFragment a() {
            return new CSDayFragment();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/cervical_vertebra/ui/CSDayFragment$b", "Lcom/oplus/aiunit/vision/xfl;", "Lcom/oplus/aiunit/vision/yfl;", "resultBean", "", "b", "(Lcom/oplus/aiunit/vision/yfl;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends xfl {
        public b(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(yfl resultBean) {
            Intrinsics.checkNotNullParameter(resultBean, "resultBean");
            f2b.o("CSDayFragment", "prepareFetchData:" + x45.d(this.c));
            if (d(this.c)) {
                f2b.o("CSDayFragment", "last data is empty");
            } else {
                CSDayFragment.this.j3(x45.c(this.c));
            }
            CSDayFragment cSDayFragment = CSDayFragment.this;
            LocalDate localDateMinusDays = cSDayFragment.currentDate.minusDays(3L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            long jB = x45.b(localDateMinusDays);
            LocalDate localDatePlusDays = CSDayFragment.this.currentDate.plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            cSDayFragment.h3(jB, x45.b(localDatePlusDays) - 1000);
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

    public CSDayFragment() {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.currentDate = localDateNow;
        this.mStoreRealize = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.oi2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CSDayFragment.d3(this.i);
            }
        });
        this.firstLoad = true;
        this.evaluateCard = new bj2();
        this.csHeadDownRatioCard = new dk2();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.csAboutCard = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.oplus.aiunit.vision.pi2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CSDayFragment.E2(this.i);
            }
        });
        this.csDownloadHeadphoneAppCard = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.oplus.aiunit.vision.qi2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CSDayFragment.H2();
            }
        });
        this.symmetryCard = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.oplus.aiunit.vision.ri2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CSDayFragment.m3();
            }
        });
        this.csActivityCard = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.oplus.aiunit.vision.si2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CSDayFragment.G2();
            }
        });
        this.csRealTimeCard = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.oplus.aiunit.vision.ti2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CSDayFragment.J2();
            }
        });
        this.handsetStateVM = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ui2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CSDayFragment.U2(this.i);
            }
        });
        this.minuteUnit = xt7.f(R$string.health_cs_unit_minute);
    }

    public static final fi2 E2(CSDayFragment cSDayFragment) {
        return new fi2(cSDayFragment.t0());
    }

    public static final ii2 G2() {
        return new ii2();
    }

    public static final aj2 H2() {
        return new aj2();
    }

    public static final pj2 J2() {
        return new pj2();
    }

    private final HandsetStateViewModel P2() {
        return (HandsetStateViewModel) this.handsetStateVM.getValue();
    }

    public static final HandsetStateViewModel U2(CSDayFragment cSDayFragment) {
        FragmentActivity fragmentActivityRequireActivity = cSDayFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (HandsetStateViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(HandsetStateViewModel.class);
    }

    public static final Unit Y2(CSDayFragment cSDayFragment, CervicalSpineAction cervicalSpineAction) {
        if (cervicalSpineAction != null) {
            f2b.c("CSDayFragment", "evaluateViewModel.evaluateData： " + cervicalSpineAction);
            if (cSDayFragment.t0().k().contains(cSDayFragment.L2())) {
                cSDayFragment.t0().m(cSDayFragment.L2());
            }
            if (!cSDayFragment.t0().k().contains(cSDayFragment.T2())) {
                cSDayFragment.t0().i(cSDayFragment.T2(), cSDayFragment.t0().k().size() - 1);
            }
            cSDayFragment.T2().r(cervicalSpineAction, x45.b(cSDayFragment.currentDate));
        } else {
            f2b.o("CSDayFragment", "evaluateViewModel.evaluateData is empty");
            if (!cSDayFragment.t0().k().contains(cSDayFragment.L2())) {
                cSDayFragment.t0().i(cSDayFragment.L2(), cSDayFragment.t0().k().size() - 1);
            }
            if (cSDayFragment.t0().k().contains(cSDayFragment.T2())) {
                cSDayFragment.t0().m(cSDayFragment.T2());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    public static final Unit a3(CSDayFragment cSDayFragment, Pair pair) {
        CervicalVertebraSettings cervicalVertebraSettings = (CervicalVertebraSettings) pair.getSecond();
        if (cervicalVertebraSettings == null || !cervicalVertebraSettings.getRealtime()) {
            ?? Contains = cSDayFragment.t0().k().contains(cSDayFragment.M2());
            int i = Contains;
            if (cSDayFragment.t0().k().contains(cSDayFragment.K2())) {
                i = Contains + 1;
            }
            if (!cSDayFragment.t0().k().contains(cSDayFragment.N2())) {
                cSDayFragment.t0().i(cSDayFragment.N2(), i);
            }
        } else if (cSDayFragment.t0().k().contains(cSDayFragment.N2())) {
            cSDayFragment.t0().m(cSDayFragment.N2());
        }
        return Unit.INSTANCE;
    }

    private final void c3() {
        ViewPager2 viewPager2 = this.vpChart;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpChart");
            viewPager2 = null;
        }
        viewPager2.setOrientation(0);
        viewPager2.setAdapter(new ChartPageAdapter());
        viewPager2.setOffscreenPageLimit(1);
        CSDayFragment$initViewPager$1$1 cSDayFragment$initViewPager$1$1 = new CSDayFragment$initViewPager$1$1(this);
        this.mPageLister = cSDayFragment$initViewPager$1$1;
        Intrinsics.checkNotNull(cSDayFragment$initViewPager$1$1);
        viewPager2.registerOnPageChangeCallback(cSDayFragment$initViewPager$1$1);
    }

    public static final xfl d3(CSDayFragment cSDayFragment) {
        return cSDayFragment.b3();
    }

    public static final zbc m3() {
        return new zbc();
    }

    public final fi2 K2() {
        return (fi2) this.csAboutCard.getValue();
    }

    public final ii2 L2() {
        return (ii2) this.csActivityCard.getValue();
    }

    public final aj2 M2() {
        return (aj2) this.csDownloadHeadphoneAppCard.getValue();
    }

    public final pj2 N2() {
        return (pj2) this.csRealTimeCard.getValue();
    }

    public final BaseVH O2(int pos) {
        if (this.vpChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpChart");
        }
        if (pos >= 0) {
            ViewPager2 viewPager2 = this.vpChart;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vpChart");
                viewPager2 = null;
            }
            RecyclerView.Adapter adapter = viewPager2.getAdapter();
            if (pos < (adapter != null ? adapter.getItemCount() : 0)) {
                ViewPager2 viewPager22 = this.vpChart;
                if (viewPager22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vpChart");
                    viewPager22 = null;
                }
                View childAt = viewPager22.getChildAt(0);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = ((RecyclerView) childAt).findViewHolderForAdapterPosition(pos);
                if (viewHolderFindViewHolderForAdapterPosition instanceof BaseVH) {
                    return (BaseVH) viewHolderFindViewHolderForAdapterPosition;
                }
            }
        }
        return null;
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public void R0() {
    }

    public final xfl S2() {
        return (xfl) this.mStoreRealize.getValue();
    }

    public final zbc T2() {
        return (zbc) this.symmetryCard.getValue();
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public void V0() {
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public void W0() {
        BaseVH baseVHO2 = O2(this.currentPosition);
        if (baseVHO2 != null) {
            baseVHO2.G();
        }
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    public void X0() {
        BaseVH baseVHO2 = O2(this.currentPosition);
        if (baseVHO2 != null) {
            baseVHO2.I();
        }
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment, com.heytap.health.cervical_vertebra.ui.CalendarPanelFragment.b
    public void a(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        f2b.c("CSDayFragment", "onClickDate " + date);
        j3(date);
        this.mClickDate = true;
        int iIndexOf = this.mDataTimeList.indexOf(Long.valueOf(x45.b(this.currentDate)));
        if (-1 == iIndexOf) {
            this.firstLoad = true;
            LocalDate localDateMinusDays = this.currentDate.minusDays(4L);
            LocalDate localDatePlusDays = this.currentDate.plusDays(4L);
            Intrinsics.checkNotNull(localDateMinusDays);
            long jB = x45.b(localDateMinusDays);
            Intrinsics.checkNotNull(localDatePlusDays);
            h3(jB, x45.b(localDatePlusDays) - 10000);
        } else {
            ViewPager2 viewPager2 = this.vpChart;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vpChart");
                viewPager2 = null;
            }
            if (viewPager2 != null) {
                viewPager2.setCurrentItem(iIndexOf, false);
            }
        }
        COUIBottomSheetDialogFragment dialogFragment = getDialogFragment();
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
    }

    public final xfl b3() {
        f2b.c("CSDayFragment", "initStoreModel");
        xfl xflVarK = new b(requireActivity()).k(DataModel.LAST);
        f2b.c("CSDayFragment", "initStoreModel fetchLastDataTime");
        xflVarK.f(CSStoreViewModel.class);
        Intrinsics.checkNotNullExpressionValue(xflVarK, "apply(...)");
        return xflVarK;
    }

    public final boolean g3(int position, int lastPosition) {
        BaseVH baseVHO2;
        BaseVH baseVHO22 = O2(position);
        if (position != lastPosition && (baseVHO2 = O2(lastPosition)) != null) {
            baseVHO2.I();
        }
        if (baseVHO22 == null) {
            return false;
        }
        baseVHO22.G();
        return true;
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment, com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_cs_fragment_day;
    }

    public final void h3(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new CSDayFragment$requestData$1(startTime, endTime, this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    @Override // com.heytap.health.base.base.BaseFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initData() {
        S2().f(CSStoreViewModel.class);
        if (al0.a(ej2.l())) {
            if (ej2.m() < ((Build.VERSION.SDK_INT < 30 || !xim.x()) ? 4003000 : 4003001)) {
                t0().i(M2(), 0);
            }
        }
        if (!hnh.m("sp_name_cs").h("is_cs_about_card_showed", false)) {
            t0().i(K2(), 0);
        }
        MobilityResultViewModel mobilityResultViewModel = (MobilityResultViewModel) ViewModelProviders.of(this).get(MobilityResultViewModel.class);
        this.evaluateViewModel = mobilityResultViewModel;
        CervicalVertebraViewModel cervicalVertebraViewModel = null;
        if (mobilityResultViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("evaluateViewModel");
            mobilityResultViewModel = null;
        }
        mobilityResultViewModel.s().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.mi2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CSDayFragment.Y2(this.i, (CervicalSpineAction) obj);
            }
        }));
        CervicalVertebraViewModel cervicalVertebraViewModel2 = (CervicalVertebraViewModel) ViewModelProviders.of(this).get(CervicalVertebraViewModel.class);
        this.cervicalVertebraViewModel = cervicalVertebraViewModel2;
        if (cervicalVertebraViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cervicalVertebraViewModel");
        } else {
            cervicalVertebraViewModel = cervicalVertebraViewModel2;
        }
        cervicalVertebraViewModel.M().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.ni2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CSDayFragment.a3(this.i, (Pair) obj);
            }
        }));
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewG0 = g0(com.heytap.health.health_base.R$id.iv_last);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        i1((ImageView) viewG0);
        View viewG02 = g0(com.heytap.health.health_base.R$id.iv_next);
        Intrinsics.checkNotNullExpressionValue(viewG02, "findViewById(...)");
        j1((ImageView) viewG02);
        View viewG03 = g0(com.heytap.health.health_base.R$id.tv_date);
        Intrinsics.checkNotNullExpressionValue(viewG03, "findViewById(...)");
        s1((TextView) viewG03);
        int i = R$id.rv_cs_card;
        View viewG04 = g0(i);
        Intrinsics.checkNotNullExpressionValue(viewG04, "findViewById(...)");
        this.rvCsCard = (COUIRecyclerView) viewG04;
        int i2 = R$id.vp_chart;
        View viewG05 = g0(i2);
        Intrinsics.checkNotNullExpressionValue(viewG05, "findViewById(...)");
        this.vpChart = (ViewPager2) viewG05;
        rlo.d(this, g0(R$id.cl_change_date));
        int i3 = R$id.top_line;
        rlo.d(this, g0(i3));
        rlo.d(this, g0(i2));
        rlo.d(this, g0(R$id.cs_chart_bottom_bar));
        rlo.d(this, g0(i));
        x0().setOnClickListener(this);
        y0().setOnClickListener(this);
        Q0().setOnClickListener(this);
        Context contextRequireContext = requireContext();
        COUIRecyclerView cOUIRecyclerView = this.rvCsCard;
        if (cOUIRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCsCard");
            cOUIRecyclerView = null;
        }
        c1(new RecyclerCardController(contextRequireContext, cOUIRecyclerView));
        t0().j(r0());
        ((CommonScrollTopLineView) g0(i3)).m(getContext(), (NestedScrollView) g0(R$id.sv_content));
        c3();
    }

    public final void j3(LocalDate localDate) {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.currentDate = (LocalDate) RangesKt.coerceAtMost(localDate, localDateNow);
        y0().setVisibility(!Intrinsics.areEqual(LocalDate.now(), this.currentDate) ? 0 : 4);
        Q0().setText(i55.s(this.currentDate));
        n1(t45.INSTANCE.e(this.currentDate));
        CSStatData cSStatData = this.mDataStatMap.get(Long.valueOf(x45.b(this.currentDate)));
        if (cSStatData != null) {
            this.evaluateCard.s(cSStatData);
            this.csHeadDownRatioCard.r(cSStatData);
        } else {
            this.evaluateCard.s(new CSStatData(x45.b(this.currentDate), 0L, 0, 0L, 0L, 0, 0, 0, 254, null));
            this.csHeadDownRatioCard.r(new CSStatData(x45.b(this.currentDate), 0L, 0, 0L, 0L, 0, 0, 0, 254, null));
        }
        MobilityResultViewModel mobilityResultViewModel = this.evaluateViewModel;
        if (mobilityResultViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("evaluateViewModel");
            mobilityResultViewModel = null;
        }
        mobilityResultViewModel.p(x45.b(this.currentDate));
    }

    public final void l3() {
        ViewPager2 viewPager2 = null;
        if (!this.firstLoad) {
            final ArrayList arrayList = new ArrayList();
            Iterator<T> it = this.mDataTimeList.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((Number) it.next()).longValue()));
            }
            this.mDataTimeList.clear();
            this.mDataTimeList.addAll(CollectionsKt.toSortedSet(this.mDataMap.keySet()));
            final ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = this.mDataTimeList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Long.valueOf(((Number) it2.next()).longValue()));
            }
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: com.heytap.health.cervical_vertebra.ui.CSDayFragment$setNewData$diffResult$1
                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
                    return arrayList.get(oldItemPosition).longValue() == arrayList2.get(newItemPosition).longValue();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
                    return arrayList.get(oldItemPosition).longValue() == arrayList2.get(newItemPosition).longValue();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public int getNewListSize() {
                    return arrayList2.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public int getOldListSize() {
                    return arrayList.size();
                }
            }, true);
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            ViewPager2 viewPager22 = this.vpChart;
            if (viewPager22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vpChart");
            } else {
                viewPager2 = viewPager22;
            }
            RecyclerView.Adapter adapter = viewPager2.getAdapter();
            if (adapter != null) {
                diffResultCalculateDiff.dispatchUpdatesTo(adapter);
                return;
            }
            return;
        }
        this.mDataTimeList.clear();
        this.mDataTimeList.addAll(CollectionsKt.toSortedSet(this.mDataMap.keySet()));
        this.firstLoad = false;
        int iIndexOf = this.mDataTimeList.indexOf(Long.valueOf(x45.b(this.currentDate)));
        f2b.c("CSDayFragment", "setNewData index is " + iIndexOf + " currentPosition is " + this.currentPosition);
        ViewPager2 viewPager23 = this.vpChart;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpChart");
            viewPager23 = null;
        }
        RecyclerView.Adapter adapter2 = viewPager23.getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
        if (iIndexOf > 0 && this.currentPosition == iIndexOf) {
            ViewPager2.OnPageChangeCallback onPageChangeCallback = this.mPageLister;
            if (onPageChangeCallback != null) {
                onPageChangeCallback.onPageSelected(iIndexOf);
            }
        } else if (iIndexOf > 0) {
            ViewPager2 viewPager24 = this.vpChart;
            if (viewPager24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vpChart");
            } else {
                viewPager2 = viewPager24;
            }
            viewPager2.setCurrentItem(iIndexOf, false);
        }
        CSStatData cSStatData = this.mDataStatMap.get(Long.valueOf(x45.b(this.currentDate)));
        if (cSStatData != null) {
            this.evaluateCard.s(cSStatData);
            this.csHeadDownRatioCard.r(cSStatData);
        }
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ViewPager2 viewPager2 = null;
        if (Intrinsics.areEqual(v, x0())) {
            ViewPager2 viewPager22 = this.vpChart;
            if (viewPager22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vpChart");
                viewPager22 = null;
            }
            ViewPager2 viewPager23 = this.vpChart;
            if (viewPager23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vpChart");
            } else {
                viewPager2 = viewPager23;
            }
            viewPager2.setCurrentItem(viewPager2.getCurrentItem() - 1);
            viewPager22.setCurrentItem(viewPager2.getCurrentItem(), true);
            return;
        }
        if (!Intrinsics.areEqual(v, y0())) {
            if (Intrinsics.areEqual(v, Q0())) {
                t1();
                return;
            }
            return;
        }
        ViewPager2 viewPager24 = this.vpChart;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpChart");
            viewPager24 = null;
        }
        ViewPager2 viewPager25 = this.vpChart;
        if (viewPager25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpChart");
        } else {
            viewPager2 = viewPager25;
        }
        viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
        viewPager24.setCurrentItem(viewPager2.getCurrentItem(), true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        CervicalVertebraViewModel cervicalVertebraViewModel = null;
        if (Intrinsics.areEqual(this.currentDate, LocalDate.now())) {
            MobilityResultViewModel mobilityResultViewModel = this.evaluateViewModel;
            if (mobilityResultViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("evaluateViewModel");
                mobilityResultViewModel = null;
            }
            mobilityResultViewModel.p(x45.b(this.currentDate));
        }
        CervicalVertebraViewModel cervicalVertebraViewModel2 = this.cervicalVertebraViewModel;
        if (cervicalVertebraViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cervicalVertebraViewModel");
        } else {
            cervicalVertebraViewModel = cervicalVertebraViewModel2;
        }
        cervicalVertebraViewModel.N(true);
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CSBaseFragment
    @NotNull
    public List<a> r0() {
        return CollectionsKt.listOf((Object[]) new ss8[]{this.evaluateCard, this.csHeadDownRatioCard, new gj2(P2())});
    }
}
