package com.heytap.health.hrv.hrv;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.base.view.recyclercard.RecyclerCardLayout;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.hrv.R$id;
import com.heytap.health.hrv.R$layout;
import com.heytap.health.hrv.hrv.HrvBaseFragment;
import com.heytap.health.hrv.hrv.listener.HrvChartTouchListener;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import com.heytap.health.hrv.hrv.view.CalendarPanelFragment;
import com.heytap.health.hrv.hrv.view.HrvChart;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.mi9;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.xk9;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\r\b'\u0018\u0000 ª\u00012\u00020\u0001:\u0002«\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H&¢\u0006\u0004\b\u0016\u0010\u0003J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010%\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010$\u001a\u00020#H\u0004¢\u0006\u0004\b%\u0010&J\u001d\u0010+\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020#2\u0006\u0010.\u001a\u00020-H&¢\u0006\u0004\b/\u00100R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010<\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u00107R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u00103R\u0016\u0010D\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u00103R\u0016\u0010F\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u00103R\u0016\u0010H\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u00103R\"\u0010N\u001a\u0002018\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bI\u00103\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0016\u0010P\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u00103R\"\u0010V\u001a\u00020\u000f8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010\u0012R\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010^\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\"\u0010f\u001a\u00020_8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010m\u001a\u00020)8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR$\u0010u\u001a\u0004\u0018\u00010n8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010}\u001a\u00020v8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u001f\u0010\u0083\u0001\u001a\u00020~8DX\u0084\u0084\u0002¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R)\u0010\u008e\u0001\u001a\u00020 8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R)\u0010\u0092\u0001\u001a\u00020 8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0089\u0001\u001a\u0006\b\u0090\u0001\u0010\u008b\u0001\"\u0006\b\u0091\u0001\u0010\u008d\u0001R)\u0010\u0096\u0001\u001a\u00020 8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0089\u0001\u001a\u0006\b\u0094\u0001\u0010\u008b\u0001\"\u0006\b\u0095\u0001\u0010\u008d\u0001R)\u0010\u009a\u0001\u001a\u00020 8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0089\u0001\u001a\u0006\b\u0098\u0001\u0010\u008b\u0001\"\u0006\b\u0099\u0001\u0010\u008d\u0001R&\u0010\u009e\u0001\u001a\u00020)8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u009b\u0001\u0010h\u001a\u0005\b\u009c\u0001\u0010j\"\u0005\b\u009d\u0001\u0010lR*\u0010¦\u0001\u001a\u00030\u009f\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R\u001b\u0010©\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001¨\u0006¬\u0001"}, d2 = {"Lcom/heytap/health/hrv/hrv/HrvBaseFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "V0", "L1", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "B0", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)Lcom/coui/appcompat/panel/COUIPanelFragment;", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "x0", "w0", "initData", "U0", "", "Lcom/oplus/aiunit/vision/ss8;", "G0", "()Ljava/util/List;", "N1", "Ljava/time/LocalDate;", "date", "i1", "(Ljava/time/LocalDate;)V", "", "startTime", "endTime", "", "str", "v1", "(JJLjava/lang/String;)V", "Lcom/oplus/aiunit/vision/xk9;", "visibleDataBean", "", "showThreshold", "k1", "(Lcom/oplus/aiunit/vision/xk9;Z)V", "", "moveToXvalue", "y0", "(F)Ljava/lang/String;", "Landroid/widget/TextView;", "n", "Landroid/widget/TextView;", "tvDate", "Landroid/widget/ImageView;", "o", "Landroid/widget/ImageView;", "ivDown", TtmlNode.TAG_P, "ivLast", "q", "ivNext", "Landroidx/core/widget/NestedScrollView;", "r", "Landroidx/core/widget/NestedScrollView;", "scrollView", CmcdData.STREAMING_FORMAT_SS, "tvRangeTitle", "t", "tvNoData", "u", "tvRangeValue", "v", "tvRangeValueUnit", "w", "T0", "()Landroid/widget/TextView;", "C1", "(Landroid/widget/TextView;)V", "tvRangeFlag", "x", "tvDataType", "y", "Landroid/view/View;", "R0", "()Landroid/view/View;", "A1", "loadingView", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardLayout;", "z", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardLayout;", "recyclerCardLayout", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "controller", "Lcom/heytap/health/hrv/hrv/view/HrvChart;", "B", "Lcom/heytap/health/hrv/hrv/view/HrvChart;", "H0", "()Lcom/heytap/health/hrv/hrv/view/HrvChart;", "q1", "(Lcom/heytap/health/hrv/hrv/view/HrvChart;)V", "chart", "C", "Z", "f1", "()Z", "B1", "(Z)V", "isNotData", "Lcom/oplus/aiunit/vision/mi9;", "D", "Lcom/oplus/aiunit/vision/mi9;", "Q0", "()Lcom/oplus/aiunit/vision/mi9;", "z1", "(Lcom/oplus/aiunit/vision/mi9;)V", "gluChartDataBean", "Lcom/heytap/health/hrv/hrv/listener/HrvChartTouchListener;", ExifInterface.LONGITUDE_EAST, "Lcom/heytap/health/hrv/hrv/listener/HrvChartTouchListener;", "M0", "()Lcom/heytap/health/hrv/hrv/listener/HrvChartTouchListener;", "t1", "(Lcom/heytap/health/hrv/hrv/listener/HrvChartTouchListener;)V", "chartTouchListener", "Lcom/heytap/health/hrv/hrv/HrvHistoryActivity;", UserInfo.SEX_FEMALE, "Lkotlin/Lazy;", "S0", "()Lcom/heytap/health/hrv/hrv/HrvHistoryActivity;", "parentActivity", "", "G", "[F", "yAxisValues", "H", "J", "L0", "()J", "s1", "(J)V", "chartLowestVisibleTime", "I", "I0", "r1", "chartHighestVisibleTime", "L", "A0", "o1", "borderStartTime", "M", "getBorderEndTime", "n1", "borderEndTime", "Q", "P0", "u1", "clickChangeDate", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "R", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "getHrvDataType", "()Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "setHrvDataType", "(Lcom/heytap/health/hrv/hrv/util/HrvDataType;)V", "hrvDataType", ExifInterface.LONGITUDE_WEST, "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "calendarDialogFragment", "X", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvBaseFragment.kt\ncom/heytap/health/hrv/hrv/HrvBaseFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,379:1\n1869#2,2:380\n*S KotlinDebug\n*F\n+ 1 HrvBaseFragment.kt\ncom/heytap/health/hrv/hrv/HrvBaseFragment\n*L\n279#1:380,2\n*E\n"})
/* loaded from: classes10.dex */
public abstract class HrvBaseFragment extends BaseFragment {
    public static final int Y = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public RecyclerCardController controller;

    /* renamed from: B, reason: from kotlin metadata */
    public HrvChart chart;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public mi9 gluChartDataBean;

    /* renamed from: E, reason: from kotlin metadata */
    public HrvChartTouchListener chartTouchListener;

    /* renamed from: H, reason: from kotlin metadata */
    public long chartLowestVisibleTime;

    /* renamed from: I, reason: from kotlin metadata */
    public long chartHighestVisibleTime;

    /* renamed from: L, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: M, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: Q, reason: from kotlin metadata */
    public boolean clickChangeDate;

    /* renamed from: W, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment calendarDialogFragment;

    /* renamed from: n, reason: from kotlin metadata */
    public TextView tvDate;

    /* renamed from: o, reason: from kotlin metadata */
    public ImageView ivDown;

    /* renamed from: p, reason: from kotlin metadata */
    public ImageView ivLast;

    /* renamed from: q, reason: from kotlin metadata */
    public ImageView ivNext;

    /* renamed from: r, reason: from kotlin metadata */
    public NestedScrollView scrollView;

    /* renamed from: s, reason: from kotlin metadata */
    public TextView tvRangeTitle;

    /* renamed from: t, reason: from kotlin metadata */
    public TextView tvNoData;

    /* renamed from: u, reason: from kotlin metadata */
    public TextView tvRangeValue;

    /* renamed from: v, reason: from kotlin metadata */
    public TextView tvRangeValueUnit;

    /* renamed from: w, reason: from kotlin metadata */
    public TextView tvRangeFlag;

    /* renamed from: x, reason: from kotlin metadata */
    public TextView tvDataType;

    /* renamed from: y, reason: from kotlin metadata */
    public View loadingView;

    /* renamed from: z, reason: from kotlin metadata */
    public RecyclerCardLayout recyclerCardLayout;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean isNotData = true;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final Lazy parentActivity = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ci9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HrvBaseFragment.j1(this.i);
        }
    });

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final float[] yAxisValues = {20.0f, 50.0f, 80.0f};

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public HrvDataType hrvDataType = HrvDataType.ALL_DAY;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/hrv/hrv/HrvBaseFragment$b", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements OnChartValueSelectedListener {
        public b() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            HrvBaseFragment.this.H0().setSelectedIndex(-1);
            HrvBaseFragment.this.N1();
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            int iRoundToInt = MathKt.roundToInt(e != null ? e.getX() : -1.0f);
            f2b.c("HrvBaseFragment", "onValueSelected index=" + iRoundToInt);
            HrvBaseFragment.this.H0().setSelectedIndex(iRoundToInt);
            HrvBaseFragment.this.N1();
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

    private final COUIPanelFragment B0(final COUIBottomSheetDialogFragment dialogFragment) {
        return new CalendarPanelFragment(LocalDateTime.ofInstant(Instant.ofEpochMilli(this.chartLowestVisibleTime), wv8.a.c()).toLocalDate(), Long.valueOf(this.borderStartTime), this.hrvDataType, new Function2() { // from class: com.oplus.aiunit.vision.ki9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HrvBaseFragment.D0(this.i, dialogFragment, (LocalDate) obj, ((Boolean) obj2).booleanValue());
            }
        });
    }

    public static final Unit D0(HrvBaseFragment hrvBaseFragment, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, final LocalDate date, final boolean z) {
        Intrinsics.checkNotNullParameter(date, "date");
        hrvBaseFragment.i1(date);
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        hrvBaseFragment.S0().ta(new Function0() { // from class: com.oplus.aiunit.vision.li9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HrvBaseFragment.F0(z, date);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit F0(boolean z, LocalDate localDate) {
        if (z) {
            pqc.a().a("moduleid", 3).a("position1", 3).a("position2", 1).b();
        } else {
            wv8 wv8Var = wv8.a;
            pqc.a().a("moduleid", 3).a("position1", 3).a("position2", 2).a("element", wv8Var.x(wv8Var.p(localDate), "yyy-MM-dd")).b();
        }
        return Unit.INSTANCE;
    }

    private final void L1() {
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment;
        if (this.gluChartDataBean == null || (activity = getActivity()) == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (fragments = supportFragmentManager.getFragments()) == null) {
            return;
        }
        Iterator<T> it = fragments.iterator();
        while (it.hasNext()) {
            if (((Fragment) it.next()) instanceof HrvBaseFragment) {
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = this.calendarDialogFragment;
                if (cOUIBottomSheetDialogFragment2 != null) {
                    cOUIBottomSheetDialogFragment2.dismiss();
                }
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = new COUIBottomSheetDialogFragment();
                this.calendarDialogFragment = cOUIBottomSheetDialogFragment3;
                cOUIBottomSheetDialogFragment3.setMainPanelFragment(B0(cOUIBottomSheetDialogFragment3));
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && (cOUIBottomSheetDialogFragment = this.calendarDialogFragment) != null) {
                    cOUIBottomSheetDialogFragment.show(activity2.getSupportFragmentManager(), "calendar Panel fragment");
                }
            }
        }
    }

    private final void V0() {
        CommonScrollTopLineView commonScrollTopLineView = (CommonScrollTopLineView) g0(R$id.top_line_consumption_history);
        Context context = getContext();
        NestedScrollView nestedScrollView = this.scrollView;
        if (nestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            nestedScrollView = null;
        }
        commonScrollTopLineView.m(context, nestedScrollView);
    }

    public static final void W0(HrvBaseFragment hrvBaseFragment, View view) {
        float fA = hrvBaseFragment.M0().a(false);
        hrvBaseFragment.H0().animateShow();
        hrvBaseFragment.clickChangeDate = true;
        f2b.c("HrvBaseFragment", "targetDate:" + hrvBaseFragment.y0(fA));
        hrvBaseFragment.S0().ta(new Function0() { // from class: com.oplus.aiunit.vision.ii9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HrvBaseFragment.X0();
            }
        });
    }

    public static final Unit X0() {
        return Unit.INSTANCE;
    }

    public static final void Z0(HrvBaseFragment hrvBaseFragment, View view) {
        float fA = hrvBaseFragment.M0().a(true);
        hrvBaseFragment.H0().animateShow();
        hrvBaseFragment.clickChangeDate = true;
        f2b.c("HrvBaseFragment", "targetDate:" + hrvBaseFragment.y0(fA));
        hrvBaseFragment.S0().ta(new Function0() { // from class: com.oplus.aiunit.vision.ji9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HrvBaseFragment.a1();
            }
        });
    }

    public static final Unit a1() {
        return Unit.INSTANCE;
    }

    public static final void b1(HrvBaseFragment hrvBaseFragment, View view) {
        hrvBaseFragment.L1();
    }

    public static final void c1(HrvBaseFragment hrvBaseFragment, View view) {
        hrvBaseFragment.L1();
    }

    public static final Unit e1(final HrvBaseFragment hrvBaseFragment, LifecycleOwner lifecycleOwner) {
        final Lifecycle lifecycle;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new LifecycleEventObserver() { // from class: com.heytap.health.hrv.hrv.HrvBaseFragment$initView$8$1$1

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final /* synthetic */ class a {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[Lifecycle.Event.values().length];
                        try {
                            iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    int i = a.$EnumSwitchMapping$0[event.ordinal()];
                    if (i == 1) {
                        this.i.w0();
                    } else {
                        if (i != 2) {
                            return;
                        }
                        lifecycle.removeObserver(this);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final HrvHistoryActivity j1(HrvBaseFragment hrvBaseFragment) {
        FragmentActivity fragmentActivityRequireActivity = hrvBaseFragment.requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.hrv.hrv.HrvHistoryActivity");
        return (HrvHistoryActivity) fragmentActivityRequireActivity;
    }

    /* renamed from: A0, reason: from getter */
    public final long getBorderStartTime() {
        return this.borderStartTime;
    }

    public final void A1(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.loadingView = view;
    }

    public final void B1(boolean z) {
        this.isNotData = z;
    }

    public final void C1(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvRangeFlag = textView;
    }

    @NotNull
    public abstract List<ss8> G0();

    @NotNull
    public final HrvChart H0() {
        HrvChart hrvChart = this.chart;
        if (hrvChart != null) {
            return hrvChart;
        }
        Intrinsics.throwUninitializedPropertyAccessException("chart");
        return null;
    }

    /* renamed from: I0, reason: from getter */
    public final long getChartHighestVisibleTime() {
        return this.chartHighestVisibleTime;
    }

    /* renamed from: L0, reason: from getter */
    public final long getChartLowestVisibleTime() {
        return this.chartLowestVisibleTime;
    }

    @NotNull
    public final HrvChartTouchListener M0() {
        HrvChartTouchListener hrvChartTouchListener = this.chartTouchListener;
        if (hrvChartTouchListener != null) {
            return hrvChartTouchListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("chartTouchListener");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void N1() {
        boolean z;
        float fCeil = (float) Math.ceil(H0().getLowestVisibleX());
        float fFloor = (float) Math.floor(H0().getHighestVisibleX());
        double xStart = H0().getXStart();
        int selectedIndex = H0().getSelectedIndex();
        f2b.c("HrvBaseFragment", "updateRangeValueVisible() xStart=" + xStart + " low=" + fCeil + "; high=" + fFloor + "; selectedIndex=" + H0().getSelectedIndex() + " ");
        if (selectedIndex >= 0) {
            float f = selectedIndex;
            z = f >= fCeil && f <= fFloor;
        }
        TextView textView = this.tvRangeTitle;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRangeTitle");
            textView = null;
        }
        float alpha = textView.getAlpha();
        float f2 = z ? 0.0f : 1.0f;
        if (alpha == f2) {
            return;
        }
        TextView textView3 = this.tvRangeTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRangeTitle");
            textView3 = null;
        }
        textView3.setAlpha(f2);
        TextView textView4 = this.tvRangeValue;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRangeValue");
            textView4 = null;
        }
        textView4.setAlpha(f2);
        TextView textView5 = this.tvRangeValueUnit;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRangeValueUnit");
            textView5 = null;
        }
        textView5.setAlpha(f2);
        TextView textView6 = this.tvNoData;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNoData");
        } else {
            textView2 = textView6;
        }
        textView2.setAlpha(f2);
    }

    /* renamed from: P0, reason: from getter */
    public final boolean getClickChangeDate() {
        return this.clickChangeDate;
    }

    @Nullable
    /* renamed from: Q0, reason: from getter */
    public final mi9 getGluChartDataBean() {
        return this.gluChartDataBean;
    }

    @NotNull
    public final View R0() {
        View view = this.loadingView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        return null;
    }

    @NotNull
    public final HrvHistoryActivity S0() {
        return (HrvHistoryActivity) this.parentActivity.getValue();
    }

    @NotNull
    public final TextView T0() {
        TextView textView = this.tvRangeFlag;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvRangeFlag");
        return null;
    }

    public abstract void U0();

    /* renamed from: f1, reason: from getter */
    public final boolean getIsNotData() {
        return this.isNotData;
    }

    @NotNull
    public final HrvDataType getHrvDataType() {
        return this.hrvDataType;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_hrv_frg_history;
    }

    public abstract void i1(@NotNull LocalDate date);

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.hrvDataType = requireActivity().getIntent().getBooleanExtra("allDay", true) ? HrvDataType.ALL_DAY : HrvDataType.SLEEP;
        View viewFindViewById = view.findViewById(com.heytap.health.health_base.R$id.tv_date);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvDate = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(com.heytap.health.health_base.R$id.iv_down);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivDown = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(com.heytap.health.health_base.R$id.iv_last);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivLast = (ImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(com.heytap.health.health_base.R$id.iv_next);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivNext = (ImageView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.scrollView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.scrollView = (NestedScrollView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R$id.tv_range_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvRangeTitle = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R$id.tv_no_data);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvNoData = (TextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R$id.tv_range_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.tvRangeValue = (TextView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(R$id.tv_range_value_unit);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.tvRangeValueUnit = (TextView) viewFindViewById9;
        View viewFindViewById10 = view.findViewById(R$id.tv_range_flag);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        C1((TextView) viewFindViewById10);
        View viewFindViewById11 = view.findViewById(R$id.tv_data_type);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.tvDataType = (TextView) viewFindViewById11;
        View viewFindViewById12 = view.findViewById(R$id.rank_loading_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        A1(viewFindViewById12);
        int i = R$id.recyclerCardLayout;
        View viewFindViewById13 = view.findViewById(i);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.recyclerCardLayout = (RecyclerCardLayout) viewFindViewById13;
        View viewFindViewById14 = view.findViewById(R$id.view_history_chart);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        q1((HrvChart) viewFindViewById14);
        if (this.hrvDataType == HrvDataType.ALL_DAY) {
            T0().setVisibility(8);
        }
        rlo.d(this, view.findViewById(R$id.lib_base_view_top_1));
        rlo.d(this, view.findViewById(R$id.lib_base_content_container));
        rlo.d(this, view.findViewById(i));
        HrvChart hrvChartH0 = H0();
        hrvChartH0.setHighlightPerTapEnabled(true);
        hrvChartH0.setHighlightPerDragEnabled(false);
        hrvChartH0.setXCutInterval(1.0f);
        hrvChartH0.setSectionDraw(false);
        hrvChartH0.setYAxisRightValues(this.yAxisValues);
        H0().setOnChartValueSelectedListener(new b());
        V0();
        U0();
        Context contextRequireContext = requireContext();
        RecyclerCardLayout recyclerCardLayout = this.recyclerCardLayout;
        ImageView imageView = null;
        if (recyclerCardLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerCardLayout");
            recyclerCardLayout = null;
        }
        RecyclerCardController recyclerCardController = new RecyclerCardController(contextRequireContext, recyclerCardLayout);
        this.controller = recyclerCardController;
        recyclerCardController.j(G0());
        RecyclerCardLayout recyclerCardLayout2 = this.recyclerCardLayout;
        if (recyclerCardLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerCardLayout");
            recyclerCardLayout2 = null;
        }
        recyclerCardLayout2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.heytap.health.hrv.hrv.HrvBaseFragment.initView.3
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view2, parent, state);
                outRect.top = (int) UIUtil.dip(jf8.a(), 12.0f);
            }
        });
        ImageView imageView2 = this.ivLast;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLast");
            imageView2 = null;
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.di9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HrvBaseFragment.W0(this.i, view2);
            }
        });
        ImageView imageView3 = this.ivNext;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivNext");
            imageView3 = null;
        }
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ei9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HrvBaseFragment.Z0(this.i, view2);
            }
        });
        TextView textView = this.tvDate;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDate");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HrvBaseFragment.b1(this.i, view2);
            }
        });
        ImageView imageView4 = this.ivDown;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDown");
        } else {
            imageView = imageView4;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gi9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HrvBaseFragment.c1(this.i, view2);
            }
        });
        getViewLifecycleOwnerLiveData().observe(requireActivity(), new c(new Function1() { // from class: com.oplus.aiunit.vision.hi9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HrvBaseFragment.e1(this.i, (LifecycleOwner) obj);
            }
        }));
    }

    public final void k1(@NotNull xk9 visibleDataBean, boolean showThreshold) {
        Intrinsics.checkNotNullParameter(visibleDataBean, "visibleDataBean");
        if (!showThreshold || visibleDataBean.getIntervalLow() <= 0 || visibleDataBean.getIntervalHigh() <= 0) {
            H0().setThreshold(0.0f, 0.0f);
        } else {
            H0().setThreshold(visibleDataBean.getIntervalLow(), visibleDataBean.getIntervalHigh());
        }
        if (!visibleDataBean.getIsNoData() || visibleDataBean.getIntervalHigh() > visibleDataBean.getIntervalLow()) {
            int iCoerceAtLeast = RangesKt.coerceAtLeast(visibleDataBean.getMaxAvgValue(), visibleDataBean.getIntervalHigh());
            int minAvgValue = visibleDataBean.getMinAvgValue() > 0 ? visibleDataBean.getMinAvgValue() : 0;
            int intervalLow = visibleDataBean.getIntervalLow();
            if (1 <= intervalLow && intervalLow < minAvgValue) {
                minAvgValue = visibleDataBean.getIntervalLow();
            }
            H0().b(iCoerceAtLeast, minAvgValue);
        } else {
            H0().setYAxisRightValues(this.yAxisValues);
        }
        TextView textView = null;
        if (visibleDataBean.getIsNoData()) {
            TextView textView2 = this.tvNoData;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvNoData");
                textView2 = null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.tvRangeValue;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRangeValue");
                textView3 = null;
            }
            textView3.setVisibility(8);
            TextView textView4 = this.tvRangeValueUnit;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRangeValueUnit");
            } else {
                textView = textView4;
            }
            textView.setVisibility(8);
            return;
        }
        if (visibleDataBean.getMinAvgValue() == visibleDataBean.getMaxAvgValue()) {
            TextView textView5 = this.tvRangeValue;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRangeValue");
                textView5 = null;
            }
            textView5.setText(c3d.h(visibleDataBean.getMinAvgValue()));
        } else {
            TextView textView6 = this.tvRangeValue;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRangeValue");
                textView6 = null;
            }
            textView6.setText(c3d.c(visibleDataBean.getMinAvgValue(), visibleDataBean.getMaxAvgValue()));
        }
        TextView textView7 = this.tvNoData;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNoData");
            textView7 = null;
        }
        textView7.setVisibility(8);
        TextView textView8 = this.tvRangeValue;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRangeValue");
            textView8 = null;
        }
        textView8.setVisibility(0);
        TextView textView9 = this.tvRangeValueUnit;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRangeValueUnit");
        } else {
            textView = textView9;
        }
        textView.setVisibility(0);
    }

    public final void n1(long j) {
        this.borderEndTime = j;
    }

    public final void o1(long j) {
        this.borderStartTime = j;
    }

    public final void q1(@NotNull HrvChart hrvChart) {
        Intrinsics.checkNotNullParameter(hrvChart, "<set-?>");
        this.chart = hrvChart;
    }

    public final void r1(long j) {
        this.chartHighestVisibleTime = j;
    }

    public final void s1(long j) {
        this.chartLowestVisibleTime = j;
    }

    public final void t1(@NotNull HrvChartTouchListener hrvChartTouchListener) {
        Intrinsics.checkNotNullParameter(hrvChartTouchListener, "<set-?>");
        this.chartTouchListener = hrvChartTouchListener;
    }

    public final void u1(boolean z) {
        this.clickChangeDate = z;
    }

    public final void v1(long startTime, long endTime, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        ImageView imageView = this.ivLast;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLast");
            imageView = null;
        }
        imageView.setVisibility(startTime <= this.borderStartTime ? 8 : 0);
        ImageView imageView2 = this.ivNext;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivNext");
            imageView2 = null;
        }
        wv8 wv8Var = wv8.a;
        imageView2.setVisibility(wv8Var.d(endTime) >= wv8Var.d(this.borderEndTime) ? 8 : 0);
        TextView textView2 = this.tvDate;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDate");
        } else {
            textView = textView2;
        }
        textView.setText(str);
    }

    public final void w0() {
        Lifecycle lifecycle;
        FragmentActivity activity = getActivity();
        if (((activity == null || (lifecycle = activity.getLifecycle()) == null) ? null : lifecycle.getState()) == Lifecycle.State.RESUMED && this.chart != null) {
            H0().animateReset();
        }
    }

    public final void x0() {
        Lifecycle lifecycle;
        FragmentActivity activity = getActivity();
        if (((activity == null || (lifecycle = activity.getLifecycle()) == null) ? null : lifecycle.getState()) == Lifecycle.State.RESUMED && this.chart != null) {
            H0().animateShow();
        }
    }

    @NotNull
    public abstract String y0(float moveToXvalue);

    public final void z1(@Nullable mi9 mi9Var) {
        this.gluChartDataBean = mi9Var;
    }
}
