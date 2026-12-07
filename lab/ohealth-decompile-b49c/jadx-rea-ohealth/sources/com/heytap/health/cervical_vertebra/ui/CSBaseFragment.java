package com.heytap.health.cervical_vertebra.ui;

import android.graphics.DashPathEffect;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.cervical_vertebra.R$id;
import com.heytap.health.cervical_vertebra.R$layout;
import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.cervical_vertebra.repository.CSRepository;
import com.heytap.health.cervical_vertebra.ui.CSBaseFragment;
import com.heytap.health.cervical_vertebra.ui.CalendarPanelFragment;
import com.heytap.health.cervical_vertebra.util.CSChartTouchListener;
import com.heytap.health.cervical_vertebra.view.CSBarChart;
import com.heytap.health.core.widget.charts.listener.OnChartScrollListener;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.core.widget.charts.utils.UIExtensionKt;
import com.heytap.health.lib_chart.R$color;
import com.oplus.aiunit.vision.ej2;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.t45;
import com.oplus.aiunit.vision.vv8;
import com.oplus.aiunit.vision.x45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H&¢\u0006\u0004\b\u0013\u0010\u0006J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0006J\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0006J\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0006J\r\u0010\u001e\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u0006J\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010\u0012J/\u0010&\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0004¢\u0006\u0004\b&\u0010'J'\u0010)\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010(\u001a\u00020#H\u0004¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+H&¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b/\u00100R\"\u00108\u001a\u0002018\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010<\u001a\u0002018\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b9\u00103\u001a\u0004\b:\u00105\"\u0004\b;\u00107R\"\u0010D\u001a\u00020=8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010?R\"\u0010J\u001a\u00020=8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bG\u0010?\u001a\u0004\bH\u0010A\"\u0004\bI\u0010CR\u0016\u0010L\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010?R\"\u0010T\u001a\u00020M8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010\\\u001a\u00020U8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010b\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010f\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bc\u0010]\u001a\u0004\bd\u0010_\"\u0004\be\u0010aR\"\u0010j\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bg\u0010]\u001a\u0004\bh\u0010_\"\u0004\bi\u0010aR\"\u0010n\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bk\u0010]\u001a\u0004\bl\u0010_\"\u0004\bm\u0010aR\"\u0010v\u001a\u00020o8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u001b\u0010|\u001a\u00020w8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R#\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020~0}8\u0004X\u0084\u0004¢\u0006\u000e\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0005\b\u0081\u0001\u0010.R\u001f\u0010\u0087\u0001\u001a\u00020#8\u0004X\u0084D¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001d\u0010\u008d\u0001\u001a\u00030\u0088\u00018\u0006¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R,\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001¨\u0006\u009a\u0001"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/CSBaseFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Landroid/view/View$OnClickListener;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/cervical_vertebra/ui/CalendarPanelFragment$b;", "<init>", "()V", "", "S0", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "q0", "()Lcom/coui/appcompat/panel/COUIPanelFragment;", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "R0", "Ljava/time/LocalDate;", "date", "", "P0", "(Ljava/time/LocalDate;)J", "M0", "W0", "X0", "V0", "Z0", "t1", "v", "onClick", "startTime", "endTime", "", "pattern", "pattern2", "f1", "(JJLjava/lang/String;Ljava/lang/String;)V", "str", "e1", "(JJLjava/lang/String;)V", "", "Lcom/heytap/health/base/view/recyclercard/a;", "r0", "()Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "Landroid/widget/ImageView;", "n", "Landroid/widget/ImageView;", "x0", "()Landroid/widget/ImageView;", "i1", "(Landroid/widget/ImageView;)V", "ivLast", "o", "y0", "j1", "ivNext", "Landroid/widget/TextView;", TtmlNode.TAG_P, "Landroid/widget/TextView;", "Q0", "()Landroid/widget/TextView;", "s1", "(Landroid/widget/TextView;)V", "tvDate", "q", "mTvTitle", "r", "I0", "r1", "mTvLowerHeadTime", CmcdData.STREAMING_FORMAT_SS, "mTvNoData", "Lcom/heytap/health/cervical_vertebra/view/CSBarChart;", "t", "Lcom/heytap/health/cervical_vertebra/view/CSBarChart;", "p0", "()Lcom/heytap/health/cervical_vertebra/view/CSBarChart;", "a1", "(Lcom/heytap/health/cervical_vertebra/view/CSBarChart;)V", "barChart", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "u", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "t0", "()Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "c1", "(Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;)V", "controller", "J", "B0", "()J", "n1", "(J)V", "lastStartTime", "w", "A0", "k1", "lastEndTime", "x", "H0", "q1", "mStartTime", "y", "G0", "o1", "mEndTime", "Lcom/heytap/health/cervical_vertebra/util/CSChartTouchListener;", "z", "Lcom/heytap/health/cervical_vertebra/util/CSChartTouchListener;", "s0", "()Lcom/heytap/health/cervical_vertebra/util/CSChartTouchListener;", "b1", "(Lcom/heytap/health/cervical_vertebra/util/CSChartTouchListener;)V", "chartTouchListener", "Lcom/heytap/health/core/widget/charts/listener/OnChartScrollListener;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lkotlin/Lazy;", "D0", "()Lcom/heytap/health/core/widget/charts/listener/OnChartScrollListener;", "mChartScrollListener", "", "Lcom/heytap/health/cervical_vertebra/bean/CSData;", "B", "Ljava/util/List;", "F0", "mDataList", "C", "Ljava/lang/String;", "w0", "()Ljava/lang/String;", "hourUnit", "Lcom/heytap/health/cervical_vertebra/repository/CSRepository;", "D", "Lcom/heytap/health/cervical_vertebra/repository/CSRepository;", "L0", "()Lcom/heytap/health/cervical_vertebra/repository/CSRepository;", "repository", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", ExifInterface.LONGITUDE_EAST, "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "u0", "()Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "setDialogFragment", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)V", "dialogFragment", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCSBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CSBaseFragment.kt\ncom/heytap/health/cervical_vertebra/ui/CSBaseFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,343:1\n774#2:344\n865#2,2:345\n1#3:347\n*S KotlinDebug\n*F\n+ 1 CSBaseFragment.kt\ncom/heytap/health/cervical_vertebra/ui/CSBaseFragment\n*L\n308#1:344\n308#1:345,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class CSBaseFragment extends BaseFragment implements View.OnClickListener, CoroutineScope, CalendarPanelFragment.b {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Lazy mChartScrollListener = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ki2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CSBaseFragment.U0();
        }
    });

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final List<CSData> mDataList = new ArrayList();

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final String hourUnit = "H";

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final CSRepository repository = new CSRepository();

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment dialogFragment;

    /* renamed from: n, reason: from kotlin metadata */
    public ImageView ivLast;

    /* renamed from: o, reason: from kotlin metadata */
    public ImageView ivNext;

    /* renamed from: p, reason: from kotlin metadata */
    public TextView tvDate;

    /* renamed from: q, reason: from kotlin metadata */
    public TextView mTvTitle;

    /* renamed from: r, reason: from kotlin metadata */
    public TextView mTvLowerHeadTime;

    /* renamed from: s, reason: from kotlin metadata */
    public TextView mTvNoData;

    /* renamed from: t, reason: from kotlin metadata */
    public CSBarChart barChart;

    /* renamed from: u, reason: from kotlin metadata */
    public RecyclerCardController controller;

    /* renamed from: v, reason: from kotlin metadata */
    public long lastStartTime;

    /* renamed from: w, reason: from kotlin metadata */
    public long lastEndTime;

    /* renamed from: x, reason: from kotlin metadata */
    public long mStartTime;

    /* renamed from: y, reason: from kotlin metadata */
    public long mEndTime;

    /* renamed from: z, reason: from kotlin metadata */
    public CSChartTouchListener chartTouchListener;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/cervical_vertebra/ui/CSBaseFragment$a", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements OnChartValueSelectedListener {
        public a() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            TextView textView = CSBaseFragment.this.mTvTitle;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvTitle");
                textView = null;
            }
            textView.setVisibility(0);
            TextView textViewI0 = CSBaseFragment.this.I0();
            TextView textView3 = CSBaseFragment.this.mTvNoData;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvNoData");
            } else {
                textView2 = textView3;
            }
            textViewI0.setVisibility(textView2.getVisibility() != 8 ? 8 : 0);
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(h, "h");
            if (e.getY() > 0.0f) {
                TextView textView = CSBaseFragment.this.mTvTitle;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvTitle");
                    textView = null;
                }
                textView.setVisibility(4);
                CSBaseFragment.this.I0().setVisibility(8);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/cervical_vertebra/ui/CSBaseFragment$b", "Lcom/heytap/health/core/widget/charts/listener/OnChartScrollListener;", "", "quick", "", "onChartScrollLeft", "(Z)V", "onChartScrollRight", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements OnChartScrollListener {
        @Override // com.heytap.health.core.widget.charts.listener.OnChartScrollListener
        public void onChartScrollLeft(boolean quick) {
        }

        @Override // com.heytap.health.core.widget.charts.listener.OnChartScrollListener
        public void onChartScrollRight(boolean quick) {
        }
    }

    private final void S0() {
        ((CommonScrollTopLineView) g0(R$id.top_line)).m(getContext(), (NestedScrollView) g0(R$id.scrollView));
    }

    public static final void T0(CSBarChart cSBarChart) {
        if (cSBarChart.getRendererXAxis() instanceof LineCombinedXAxisRenderer) {
            float[] fArr = {0.0f, cSBarChart.getViewPortHandler().contentRight() + cSBarChart.getViewPortHandler().offsetRight()};
            XAxisRenderer rendererXAxis = cSBarChart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis).setGridLinePos(new float[]{0.0f, cSBarChart.getWidth() - oth.a(cSBarChart.getContext(), 34.0f)});
            XAxisRenderer rendererXAxis2 = cSBarChart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis2).setAxisLineStartEndPos(fArr);
        }
        cSBarChart.getXAxis().setYOffset(14.0f);
    }

    public static final b U0() {
        return new b();
    }

    /* renamed from: A0, reason: from getter */
    public final long getLastEndTime() {
        return this.lastEndTime;
    }

    /* renamed from: B0, reason: from getter */
    public final long getLastStartTime() {
        return this.lastStartTime;
    }

    @NotNull
    public final OnChartScrollListener D0() {
        return (OnChartScrollListener) this.mChartScrollListener.getValue();
    }

    @NotNull
    public final List<CSData> F0() {
        return this.mDataList;
    }

    /* renamed from: G0, reason: from getter */
    public final long getMEndTime() {
        return this.mEndTime;
    }

    /* renamed from: H0, reason: from getter */
    public final long getMStartTime() {
        return this.mStartTime;
    }

    @NotNull
    public final TextView I0() {
        TextView textView = this.mTvLowerHeadTime;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTvLowerHeadTime");
        return null;
    }

    @NotNull
    /* renamed from: L0, reason: from getter */
    public final CSRepository getRepository() {
        return this.repository;
    }

    public long M0(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDate localDatePlusDays = date.plusDays(7 - date.getDayOfWeek().getValue()).plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        return x45.b(localDatePlusDays) - 1000;
    }

    public long P0(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDate localDateMinusDays = date.minusDays(date.getDayOfWeek().getValue() - 1);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        return x45.b(localDateMinusDays);
    }

    @NotNull
    public final TextView Q0() {
        TextView textView = this.tvDate;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvDate");
        return null;
    }

    public abstract void R0();

    public void V0() {
        p0().highlightValue((Highlight) null, false);
        Z0();
    }

    public void W0() {
    }

    public void X0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Z0() {
        IBarDataSet iBarDataSet;
        List<T> dataSets = ((BarData) p0().getData()).getDataSets();
        List<T> list = dataSets;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (!(dataSets.get(0) instanceof BarDataSet) || (iBarDataSet = (IBarDataSet) dataSets.get(0)) == null || iBarDataSet.getEntryCount() <= 0 || !(((BarEntry) iBarDataSet.getEntryForIndex(0)).getData() instanceof CSData)) {
            return;
        }
        int entryCount = iBarDataSet.getEntryCount();
        long jMax = 0;
        for (int i = 0; i < entryCount; i++) {
            Object data = ((BarEntry) iBarDataSet.getEntryForIndex(i)).getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.cervical_vertebra.bean.CSData");
            long j = this.lastStartTime;
            long j2 = this.lastEndTime;
            long date = ((CSData) data).getDate();
            if (j <= date && date <= j2) {
                jMax = Math.max(jMax, r5.sumOfStateSeconds() * 1000);
            }
        }
        p0().c(jMax);
    }

    @Override // com.heytap.health.cervical_vertebra.ui.CalendarPanelFragment.b
    public void a(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.lastStartTime = P0(date);
        this.lastEndTime = M0(date);
        p0().moveToDataX(p0().getXAxisTimeUnit().timeStampToUnitDouble(this.lastStartTime) - (p0().getBarWidth() / 2));
        V0();
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.dialogFragment;
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
    }

    public final void a1(@NotNull CSBarChart cSBarChart) {
        Intrinsics.checkNotNullParameter(cSBarChart, "<set-?>");
        this.barChart = cSBarChart;
    }

    public final void b1(@NotNull CSChartTouchListener cSChartTouchListener) {
        Intrinsics.checkNotNullParameter(cSChartTouchListener, "<set-?>");
        this.chartTouchListener = cSChartTouchListener;
    }

    public final void c1(@NotNull RecyclerCardController recyclerCardController) {
        Intrinsics.checkNotNullParameter(recyclerCardController, "<set-?>");
        this.controller = recyclerCardController;
    }

    public final void e1(long startTime, long endTime, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        List<CSData> list = this.mDataList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            CSData cSData = (CSData) obj;
            long j = this.lastStartTime;
            long j2 = this.lastEndTime;
            long date = cSData.getDate();
            if (j <= date && date <= j2 && cSData.getWearSeconds() > 0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int iCoerceAtLeast = 0;
        while (it.hasNext()) {
            iCoerceAtLeast += RangesKt.coerceAtLeast(((CSData) it.next()).getValidDays(), 1);
        }
        Iterator it2 = arrayList.iterator();
        int wearSeconds = 0;
        while (it2.hasNext()) {
            wearSeconds += ((CSData) it2.next()).getWearSeconds();
        }
        float fCoerceAtLeast = wearSeconds / RangesKt.coerceAtLeast(iCoerceAtLeast, 1);
        TextView textView = null;
        if (fCoerceAtLeast == 0.0f) {
            TextView textView2 = this.mTvTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvTitle");
                textView2 = null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.mTvNoData;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvNoData");
            } else {
                textView = textView3;
            }
            textView.setVisibility(0);
            I0().setVisibility(8);
        } else {
            TextView textView4 = this.mTvTitle;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvTitle");
                textView4 = null;
            }
            textView4.setVisibility(0);
            I0().setVisibility(0);
            TextView textView5 = this.mTvNoData;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvNoData");
            } else {
                textView = textView5;
            }
            textView.setVisibility(8);
            I0().setText(ej2.f((long) fCoerceAtLeast, 34.0f));
        }
        x0().setVisibility(startTime == this.mStartTime ? 8 : 0);
        y0().setVisibility(endTime >= this.mEndTime ? 8 : 0);
        Q0().setText(str);
    }

    public final void f1(long startTime, long endTime, @NotNull String pattern, @NotNull String pattern2) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(pattern2, "pattern2");
        if (x45.c(startTime).getYear() == x45.c(System.currentTimeMillis()).getYear()) {
            vv8 vv8Var = vv8.a;
            e1(startTime, endTime, vv8Var.c(startTime, pattern) + "-" + vv8Var.c(endTime, pattern));
            return;
        }
        vv8 vv8Var2 = vv8.a;
        e1(startTime, endTime, vv8Var2.c(startTime, pattern2) + "-" + vv8Var2.c(endTime, pattern2));
    }

    @Override // kotlinx.coroutines.CoroutineScope
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return Dispatchers.getMain();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_cs_fragment_base;
    }

    public final void i1(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.ivLast = imageView;
    }

    @Override // com.heytap.health.base.base.BaseFragment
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
        View viewG04 = g0(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewG04, "findViewById(...)");
        this.mTvTitle = (TextView) viewG04;
        View viewG05 = g0(R$id.tv_time);
        Intrinsics.checkNotNullExpressionValue(viewG05, "findViewById(...)");
        r1((TextView) viewG05);
        View viewG06 = g0(R$id.tv_no_data);
        Intrinsics.checkNotNullExpressionValue(viewG06, "findViewById(...)");
        this.mTvNoData = (TextView) viewG06;
        View viewG07 = g0(R$id.bar_chart);
        Intrinsics.checkNotNullExpressionValue(viewG07, "findViewById(...)");
        a1((CSBarChart) viewG07);
        rlo.d(this, g0(R$id.cl_change_date));
        rlo.d(this, g0(R$id.top_line));
        rlo.d(this, g0(R$id.cs_base_chart));
        rlo.d(this, g0(R$id.rv_cs_card));
        x0().setOnClickListener(this);
        y0().setOnClickListener(this);
        Q0().setOnClickListener(this);
        final CSBarChart cSBarChartP0 = p0();
        cSBarChartP0.getAxisRight().setYOffset(10.0f);
        cSBarChartP0.getAxisRight().setXOffset(4.0f);
        cSBarChartP0.setHighlightPerTapEnabled(true);
        cSBarChartP0.setHighlightPerDragEnabled(false);
        cSBarChartP0.customOffsetsEnabled(true, true, true, true);
        cSBarChartP0.setOffsets(0.0f, 84.0f, 34.0f, 40.0f);
        YAxis axisRight = cSBarChartP0.getAxisRight();
        float[] fArr = new float[2];
        for (int i = 0; i < 2; i++) {
            fArr[i] = oth.a(cSBarChartP0.getContext(), 3.0f);
        }
        axisRight.setGridDashedLine(new DashPathEffect(fArr, 0.0f));
        XAxis xAxis = cSBarChartP0.getXAxis();
        xAxis.setDrawAxisLine(true);
        xAxis.setAxisLineColor(cSBarChartP0.getContext().getColor(R$color.lib_core_charts_grid_line));
        float[] fArr2 = new float[2];
        for (int i2 = 0; i2 < 2; i2++) {
            fArr2[i2] = oth.a(cSBarChartP0.getContext(), 3.0f);
        }
        xAxis.setAxisLineDashedLine(new DashPathEffect(fArr2, 0.0f));
        xAxis.setAxisLineWidth(0.6f);
        cSBarChartP0.post(new Runnable() { // from class: com.oplus.aiunit.vision.ji2
            @Override // java.lang.Runnable
            public final void run() {
                CSBaseFragment.T0(cSBarChartP0);
            }
        });
        cSBarChartP0.setYAxisLabelCount(3);
        cSBarChartP0.setUseDefaultLabelPosition(true);
        cSBarChartP0.getXAxis().setGridDashedLine(new DashPathEffect(new float[]{UIExtensionKt.getPx(3.67f), UIExtensionKt.getPx(3.67f), UIExtensionKt.getPx(3.67f), UIExtensionKt.getPx(3.67f)}, 0.0f));
        cSBarChartP0.getXAxis().setGranularityEnabled(true);
        cSBarChartP0.enableSkipBarWidthOffset();
        cSBarChartP0.setShowYAxisStartLine(false);
        cSBarChartP0.setOnChartValueSelectedListener(new a());
        c1(new RecyclerCardController(requireContext(), (RecyclerView) g0(R$id.rv_cs_card)));
        t0().j(r0());
        S0();
        R0();
    }

    public final void j1(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.ivNext = imageView;
    }

    public final void k1(long j) {
        this.lastEndTime = j;
    }

    public final void n1(long j) {
        this.lastStartTime = j;
    }

    public final void o1(long j) {
        this.mEndTime = j;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (Intrinsics.areEqual(v, x0())) {
            s0().scrollToNextPage(false);
        } else if (Intrinsics.areEqual(v, y0())) {
            s0().scrollToNextPage(true);
        } else if (Intrinsics.areEqual(v, Q0())) {
            t1();
        }
    }

    @NotNull
    public final CSBarChart p0() {
        CSBarChart cSBarChart = this.barChart;
        if (cSBarChart != null) {
            return cSBarChart;
        }
        Intrinsics.throwUninitializedPropertyAccessException("barChart");
        return null;
    }

    public final COUIPanelFragment q0() {
        CalendarPanelFragment calendarPanelFragment = new CalendarPanelFragment();
        calendarPanelFragment.setLocalDate(t45.INSTANCE.c(this.lastStartTime));
        calendarPanelFragment.setOnClickDateListener(this);
        return calendarPanelFragment;
    }

    public final void q1(long j) {
        this.mStartTime = j;
    }

    @NotNull
    public abstract List<com.heytap.health.base.view.recyclercard.a> r0();

    public final void r1(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mTvLowerHeadTime = textView;
    }

    @NotNull
    public final CSChartTouchListener s0() {
        CSChartTouchListener cSChartTouchListener = this.chartTouchListener;
        if (cSChartTouchListener != null) {
            return cSChartTouchListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("chartTouchListener");
        return null;
    }

    public final void s1(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvDate = textView;
    }

    @NotNull
    public final RecyclerCardController t0() {
        RecyclerCardController recyclerCardController = this.controller;
        if (recyclerCardController != null) {
            return recyclerCardController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("controller");
        return null;
    }

    public final void t1() {
        FragmentManager supportFragmentManager;
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment;
        FragmentActivity activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || supportFragmentManager.getFragments() == null) {
            return;
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = this.dialogFragment;
        if (cOUIBottomSheetDialogFragment2 != null) {
            cOUIBottomSheetDialogFragment2.dismiss();
        }
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = new COUIBottomSheetDialogFragment();
        this.dialogFragment = cOUIBottomSheetDialogFragment3;
        cOUIBottomSheetDialogFragment3.setDraggable(false);
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment4 = this.dialogFragment;
        if (cOUIBottomSheetDialogFragment4 != null) {
            cOUIBottomSheetDialogFragment4.setMainPanelFragment(q0());
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (cOUIBottomSheetDialogFragment = this.dialogFragment) == null) {
            return;
        }
        cOUIBottomSheetDialogFragment.show(activity2.getSupportFragmentManager(), "calendarPanelfragment");
    }

    @Nullable
    /* renamed from: u0, reason: from getter */
    public final COUIBottomSheetDialogFragment getDialogFragment() {
        return this.dialogFragment;
    }

    @NotNull
    /* renamed from: w0, reason: from getter */
    public final String getHourUnit() {
        return this.hourUnit;
    }

    @NotNull
    public final ImageView x0() {
        ImageView imageView = this.ivLast;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ivLast");
        return null;
    }

    @NotNull
    public final ImageView y0() {
        ImageView imageView = this.ivNext;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ivNext");
        return null;
    }
}
