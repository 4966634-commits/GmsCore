package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.DashPathEffect;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.sports.record.stat.vm.SportStatisticsViewModel;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H&¢\u0006\u0004\b\u000f\u0010\bJ\u001d\u0010\u0013\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00102\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010H&¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001cH&¢\u0006\u0004\b&\u0010\u001eJ\u0017\u0010'\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\t2\u0006\u0010*\u001a\u00020)H&¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\bJ\u0019\u0010.\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0019¢\u0006\u0004\b1\u00102J\u0015\u00103\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b5\u00104R\"\u0010<\u001a\u00020\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R$\u0010H\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010?¨\u0006N"}, d2 = {"Lcom/oplus/aiunit/vision/jdk;", "Lcom/heytap/health/base/view/recyclercard/a;", "<init>", "()V", "", "G", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "k", "(Landroid/content/Context;Landroid/view/View;)V", "u", "", "Lcom/oplus/aiunit/vision/lpk;", "list", "K", "(Ljava/util/List;)V", "bean", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/lpk;)Ljava/util/List;", "", "B", "(Landroid/content/Context;)Ljava/lang/String;", "", "D", "()Z", "", "C", "()[F", "t", "(Landroid/content/Context;)I", "v", "()Ljava/util/List;", ExifInterface.LONGITUDE_EAST, "P", "(Landroid/content/Context;)V", "Lcom/github/mikephil/charting/data/Entry;", "entry", "w", "(Landroid/content/Context;Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "J", UserInfo.SEX_FEMALE, "(Landroid/content/Context;)Landroid/view/View;", TypedValues.Custom.S_STRING, UserInfo.SEX_OTHER, "(Ljava/lang/String;)V", "y", "(Lcom/oplus/aiunit/vision/lpk;)I", "z", "o", "Lcom/oplus/aiunit/vision/lpk;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lcom/oplus/aiunit/vision/lpk;", "N", "(Lcom/oplus/aiunit/vision/lpk;)V", "statCardBean", "Landroid/widget/TextView;", TtmlNode.TAG_P, "Landroid/widget/TextView;", "tvTitle", "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "q", "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "x", "()Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "setMChart", "(Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;)V", "mChart", "Landroid/widget/ImageView;", "r", "Landroid/widget/ImageView;", "tiltIcon", "mUnitTv", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportHighOrderCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportHighOrderCard.kt\ncom/heytap/sports/home/card/sporthighordercard/SportHighOrderCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,276:1\n1#2:277\n774#3:278\n865#3,2:279\n1056#3:281\n1056#3:282\n774#3:283\n865#3,2:284\n*S KotlinDebug\n*F\n+ 1 SportHighOrderCard.kt\ncom/heytap/sports/home/card/sporthighordercard/SportHighOrderCard\n*L\n99#1:278\n99#1:279,2\n146#1:281\n204#1:282\n264#1:283\n264#1:284,2\n*E\n"})
/* loaded from: classes7.dex */
public abstract class jdk extends com.heytap.health.base.view.recyclercard.a {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public SportStatCardBean statCardBean = new SportStatCardBean(100, 600030, 0, CollectionsKt.emptyList(), null, null, null, 112, null);

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public TextView tvTitle;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public HealthTimeXBarChart mChart;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public ImageView tiltIcon;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public TextView mUnitTv;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SportHighOrderCard.kt\ncom/heytap/sports/home/card/sporthighordercard/SportHighOrderCard\n*L\n1#1,328:1\n205#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Long) ((Pair) t).getFirst(), (Long) ((Pair) t2).getFirst());
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/oplus/aiunit/vision/jdk$b", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", CmcdData.STREAMING_FORMAT_HLS, "", "onValueSelected", "(Lcom/github/mikephil/charting/data/Entry;Lcom/github/mikephil/charting/highlight/Highlight;)V", "onNothingSelected", "()V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements OnChartValueSelectedListener {
        public b() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            TextView textView = jdk.this.mUnitTv;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e, Highlight h) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(h, "h");
            TextView textView = jdk.this.mUnitTv;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/jdk$c", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends MarkerViewValueFormatter {
        public final /* synthetic */ Context b;

        public c(Context context) {
            this.b = context;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return jdk.this.w(this.b, entry);
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return "";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SportHighOrderCard.kt\ncom/heytap/sports/home/card/sporthighordercard/SportHighOrderCard\n*L\n1#1,328:1\n146#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Long) ((Pair) t).getFirst(), (Long) ((Pair) t2).getFirst());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public e(Function1 function) {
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

    private final void G() {
        HealthTimeXBarChart healthTimeXBarChart = this.mChart;
        if (healthTimeXBarChart != null) {
            final Context context = healthTimeXBarChart.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            healthTimeXBarChart.setExtraTopOffset(36.0f);
            healthTimeXBarChart.getAxisRight().setGridDashedLine(new DashPathEffect(new float[]{oth.a(context, 3.0f), oth.a(context, 3.0f)}, 0.0f));
            healthTimeXBarChart.setGridLinePos(new float[]{UIUtil.dip(context, 0.0f), oth.e(context) - UIUtil.dip(context, 85.0f)});
            if (ml0.o(context)) {
                YAxis axisRight = healthTimeXBarChart.getAxisRight();
                Resources resources = context.getResources();
                int i = com.heytap.sports.R$color.sports_grid_line_night;
                axisRight.setGridColor(resources.getColor(i, null));
                healthTimeXBarChart.getAxisLeft().setGridColor(context.getResources().getColor(i, null));
            } else {
                YAxis axisRight2 = healthTimeXBarChart.getAxisRight();
                Resources resources2 = context.getResources();
                int i2 = com.heytap.sports.R$color.sports_grid_line;
                axisRight2.setGridColor(resources2.getColor(i2, null));
                healthTimeXBarChart.getAxisLeft().setGridColor(context.getResources().getColor(i2, null));
            }
            healthTimeXBarChart.setDefaultBatHeightScale(0.0f);
            healthTimeXBarChart.setVibrate(false);
            healthTimeXBarChart.setShowYAxisStartLine(true);
            healthTimeXBarChart.setYAxisLabelCount(2);
            healthTimeXBarChart.setYAxisValues(new float[]{0.0f, 5.0f, 10.0f});
            healthTimeXBarChart.customOffsetsEnabled(true, false, true, false);
            healthTimeXBarChart.setOffsets(10.0f, 0.0f, 35.0f, 0.0f);
            healthTimeXBarChart.setBarWidth(0.5f);
            healthTimeXBarChart.setVisibleXRange(6.0f, 6.0f);
            healthTimeXBarChart.getXAxis().setLabelCount(7, false);
            final List listSortedWith = CollectionsKt.sortedWith(this.statCardBean.b(), new d());
            final boolean z = this.statCardBean.getSportMode() == 31;
            healthTimeXBarChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.hdk
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i3, double d2) {
                    return jdk.H(listSortedWith, z, context, i3, d2);
                }
            });
            healthTimeXBarChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.idk
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i3, double d2) {
                    return jdk.I(i3, d2);
                }
            });
            healthTimeXBarChart.setXAxisTimeUnit(TimeUnit.ORIGINAL);
            CommonMarkerView commonMarkerView = new CommonMarkerView(healthTimeXBarChart.getContext(), new c(context));
            commonMarkerView.showTitleView(Boolean.FALSE);
            healthTimeXBarChart.setMarker(commonMarkerView);
            commonMarkerView.setChartView(this.mChart);
            healthTimeXBarChart.setOnChartValueSelectedListener(new b());
            healthTimeXBarChart.setBarStyle(BaseBarChartRenderer.BarStyle.RECT);
            healthTimeXBarChart.setTimeXAxisMinimum(AudioStats.AUDIO_AMPLITUDE_NONE);
            healthTimeXBarChart.setTimeXAxisMaximum(6.0d);
            healthTimeXBarChart.setYAxisValues(C());
            healthTimeXBarChart.setBarData(v());
            healthTimeXBarChart.setBarColor(t(context));
            healthTimeXBarChart.setRadius(0.0f);
        }
    }

    public static final String H(List list, boolean z, Context context, int i, double d2) {
        if (!list.isEmpty() && i < list.size()) {
            long jLongValue = ((Number) ((Pair) list.get(i)).getFirst()).longValue();
            double dDoubleValue = ((Number) ((Pair) list.get(i)).getSecond()).doubleValue();
            LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(jLongValue), ZoneId.systemDefault());
            if (!z ? dDoubleValue > AudioStats.AUDIO_AMPLITUDE_NONE : dDoubleValue >= AudioStats.AUDIO_AMPLITUDE_NONE) {
                return context.getString(com.heytap.sports.R$string.sports_highorder_card_unit, Integer.valueOf(localDateTimeOfInstant.getMonthValue()), Integer.valueOf(localDateTimeOfInstant.getDayOfMonth()));
            }
        }
        return "--";
    }

    public static final String I(int i, double d2) {
        return c3d.h((int) d2);
    }

    public static final void L(jdk jdkVar, Context context, View view) {
        jdkVar.P(context);
    }

    public static final Unit M(jdk jdkVar, List list) {
        boolean z;
        Intrinsics.checkNotNull(list);
        jdkVar.K(list);
        if (jdkVar.D()) {
            jdkVar.G();
            z = true;
        } else {
            z = false;
        }
        jdkVar.l(z);
        return Unit.INSTANCE;
    }

    @NotNull
    /* renamed from: A, reason: from getter */
    public final SportStatCardBean getStatCardBean() {
        return this.statCardBean;
    }

    @NotNull
    public abstract String B(@NotNull Context context);

    @NotNull
    public abstract float[] C();

    public abstract boolean D();

    public abstract boolean E();

    @Nullable
    public View F(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iJ = J();
        if (iJ != 0) {
            return View.inflate(context, iJ, null);
        }
        return null;
    }

    public int J() {
        return 0;
    }

    public void K(@NotNull List<SportStatCardBean> list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((SportStatCardBean) next).getCardType() == u()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        SportStatCardBean sportStatCardBean = (SportStatCardBean) next;
        if (sportStatCardBean != null) {
            this.statCardBean = sportStatCardBean;
            List<Pair<Long, Double>> listB = sportStatCardBean.b();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listB) {
                if (((Number) ((Pair) obj).getSecond()).doubleValue() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                    arrayList.add(obj);
                }
            }
            sportStatCardBean.h(arrayList);
        }
    }

    public final void N(@NotNull SportStatCardBean sportStatCardBean) {
        Intrinsics.checkNotNullParameter(sportStatCardBean, "<set-?>");
        this.statCardBean = sportStatCardBean;
    }

    public final void O(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        TextView textView = this.mUnitTv;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText(string);
        }
    }

    public void P(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        f2b.n("titleIconOnClick");
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.sports.R$layout.sports_highorder_card;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@NotNull final Context context, @Nullable View cardView) {
        boolean z;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(context, "context");
        this.tvTitle = cardView != null ? (TextView) cardView.findViewById(com.heytap.sports.R$id.sport_stat_title) : null;
        this.mChart = cardView != null ? (HealthTimeXBarChart) cardView.findViewById(com.heytap.sports.R$id.sport_stat_chart) : null;
        this.tiltIcon = cardView != null ? (ImageView) cardView.findViewById(com.heytap.sports.R$id.iv_title_info) : null;
        this.mUnitTv = cardView != null ? (TextView) cardView.findViewById(com.heytap.sports.R$id.sport_stat_unit) : null;
        if (!E() && (imageView = this.tiltIcon) != null) {
            imageView.setVisibility(8);
        }
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(B(context));
        }
        ImageView imageView2 = this.tiltIcon;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fdk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    jdk.L(this.i, context, view);
                }
            });
        }
        if (D()) {
            G();
            z = true;
        } else {
            z = false;
        }
        l(z);
        ((SportStatisticsViewModel) new ViewModelProvider((FragmentActivity) context).get(SportStatisticsViewModel.class)).x().observe((LifecycleOwner) context, new e(new Function1() { // from class: com.oplus.aiunit.vision.gdk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jdk.M(this.i, (List) obj);
            }
        }));
    }

    @NotNull
    public final List<TimeStampedData> s(@NotNull SportStatCardBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        ArrayList arrayList = new ArrayList();
        List listSortedWith = CollectionsKt.sortedWith(bean.b(), new a());
        int size = listSortedWith.size();
        for (int i = 0; i < size; i++) {
            TimeStampedData timeStampedData = new TimeStampedData();
            timeStampedData.setTimestamp(((Number) ((Pair) listSortedWith.get(i)).getFirst()).longValue());
            timeStampedData.setY((float) ((Number) ((Pair) listSortedWith.get(i)).getSecond()).doubleValue());
            arrayList.add(timeStampedData);
        }
        return arrayList;
    }

    public abstract int t(@NotNull Context context);

    public abstract int u();

    @NotNull
    public abstract List<TimeStampedData> v();

    @NotNull
    public abstract String w(@NotNull Context context, @NotNull Entry entry);

    @Nullable
    /* renamed from: x, reason: from getter */
    public final HealthTimeXBarChart getMChart() {
        return this.mChart;
    }

    public final int y(@NotNull SportStatCardBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        List<Pair<Long, Double>> listB = bean.b();
        int size = listB.size();
        double dDoubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
        for (int i = 0; i < size; i++) {
            if (listB.get(i).getSecond().doubleValue() > dDoubleValue) {
                dDoubleValue = listB.get(i).getSecond().doubleValue();
            }
        }
        return MathKt.roundToInt(dDoubleValue);
    }

    public final int z(@NotNull SportStatCardBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        List<Pair<Long, Double>> listB = bean.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (((Number) ((Pair) obj).getSecond()).doubleValue() >= AudioStats.AUDIO_AMPLITUDE_NONE) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return 0;
        }
        double dDoubleValue = ((Number) ((Pair) arrayList.get(0)).getSecond()).doubleValue();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((Number) ((Pair) arrayList.get(i)).getSecond()).doubleValue() < dDoubleValue) {
                dDoubleValue = ((Number) ((Pair) arrayList.get(i)).getSecond()).doubleValue();
            }
        }
        return MathKt.roundToInt(dDoubleValue);
    }
}
