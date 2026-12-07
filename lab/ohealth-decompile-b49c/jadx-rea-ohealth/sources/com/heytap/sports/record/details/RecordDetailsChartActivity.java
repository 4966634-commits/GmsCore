package com.heytap.sports.record.details;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.HighlightLineBean;
import com.heytap.health.core.widget.charts.data.RecordCombinedData;
import com.heytap.health.core.widget.charts.data.RecordMsgData;
import com.heytap.health.core.widget.charts.data.RecordTimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.sport.SportChartDataUtils;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$plurals;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.RecordDetailsChartActivity;
import com.heytap.sports.record.details.RecordDetailsUtils;
import com.heytap.sports.record.details.ui.DetailsChartComposeKt;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.yyk;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 X2\u00020\u0001:\u0001YB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J-\u0010 \u001a\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u001f\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b$\u0010\u0018J\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010.\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010,H\u0014¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0015H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0015H\u0016¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020\u0015H\u0016¢\u0006\u0004\b3\u00101R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00106R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010D\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR&\u0010I\u001a\u0012\u0012\u0004\u0012\u00020\u000b0Ej\b\u0012\u0004\u0012\u00020\u000b`F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001c\u0010L\u001a\b\u0012\u0004\u0012\u00020(0\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010O\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u001c\u0010S\u001a\b\u0012\u0004\u0012\u00020(0P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00150T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006Z"}, d2 = {"Lcom/heytap/sports/record/details/RecordDetailsChartActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "Oa", "Lcom/heytap/databaseengine/model/OneTimeSport;", "record", "Ta", "(Lcom/heytap/databaseengine/model/OneTimeSport;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deviceType", "", "duration", "", "Lcom/heytap/health/core/widget/charts/data/RecordCombinedData;", "recordCombinedDataList", "Xa", "(Ljava/lang/String;JLjava/util/List;)V", "type", "", "select", "Wa", "(Ljava/lang/String;Z)V", "", "dataList", "", "Ja", "(Ljava/lang/String;Ljava/util/List;)I", "La", "chartDataList", "Ua", "(Ljava/util/List;JLjava/lang/String;)V", "Qa", "name", "Ia", "Landroid/graphics/drawable/Drawable;", "Ka", "(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "Lcom/heytap/health/core/widget/charts/data/RecordMsgData;", "item", "Va", "(Lcom/heytap/health/core/widget/charts/data/RecordMsgData;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "allowViewSizeControl", "()Z", "isNeedSetPortrait", "isNeedSetLandscape", "Landroidx/compose/ui/platform/ComposeView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/compose/ui/platform/ComposeView;", "contentView", "j", "btnView", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "k", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "mCOUIToolbar", "Lcom/heytap/health/core/widget/charts/RecordCombinedLineChart;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/core/widget/charts/RecordCombinedLineChart;", "recordCombinedLineChart", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "defaultType", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "n", "Ljava/util/ArrayList;", "typeList", "o", "Ljava/util/List;", "mDataList", TtmlNode.TAG_P, "I", "mSportMode", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "q", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "msgDataList", "Landroidx/compose/runtime/MutableState;", "r", "Landroidx/compose/runtime/MutableState;", "isSpread", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecordDetailsChartActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordDetailsChartActivity.kt\ncom/heytap/sports/record/details/RecordDetailsChartActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,723:1\n1969#2,14:724\n1869#2,2:738\n1021#2,2:740\n1869#2,2:742\n1021#2,2:744\n1225#3,6:746\n1225#3,6:752\n1225#3,6:758\n1225#3,6:764\n1225#3,6:770\n1225#3,6:776\n1225#3,6:782\n1225#3,6:788\n1225#3,6:794\n1225#3,6:800\n1225#3,6:806\n1225#3,6:812\n*S KotlinDebug\n*F\n+ 1 RecordDetailsChartActivity.kt\ncom/heytap/sports/record/details/RecordDetailsChartActivity\n*L\n186#1:724,14\n330#1:738,2\n345#1:740,2\n599#1:742,2\n200#1:744,2\n196#1:746,6\n197#1:752,6\n198#1:758,6\n210#1:764,6\n221#1:770,6\n232#1:776,6\n243#1:782,6\n257#1:788,6\n268#1:794,6\n279#1:800,6\n290#1:806,6\n301#1:812,6\n*E\n"})
/* loaded from: classes7.dex */
public final class RecordDetailsChartActivity extends BaseActivity {
    public static final int t = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public ComposeView contentView;

    /* renamed from: j, reason: from kotlin metadata */
    public ComposeView btnView;

    /* renamed from: k, reason: from kotlin metadata */
    public COUIToolbar mCOUIToolbar;

    /* renamed from: l, reason: from kotlin metadata */
    public RecordCombinedLineChart recordCombinedLineChart;

    /* renamed from: p, reason: from kotlin metadata */
    public int mSportMode;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public String defaultType = RecordCombinedLineChart.KEY_HEART_RATE;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public ArrayList<String> typeList = new ArrayList<>();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public List<RecordMsgData> mDataList = new ArrayList();

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public SnapshotStateList<RecordMsgData> msgDataList = SnapshotStateKt.mutableStateListOf();

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> isSpread = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/sports/record/details/RecordDetailsChartActivity$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRecordDetailsChartActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordDetailsChartActivity.kt\ncom/heytap/sports/record/details/RecordDetailsChartActivity$initChart$topMarkerView$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,723:1\n1869#2,2:724\n*S KotlinDebug\n*F\n+ 1 RecordDetailsChartActivity.kt\ncom/heytap/sports/record/details/RecordDetailsChartActivity$initChart$topMarkerView$1\n*L\n388#1:724,2\n*E\n"})
    public static final class b extends MarkerViewValueFormatter {
        public b() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) throws Resources.NotFoundException {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            String str8;
            Intrinsics.checkNotNullParameter(entry, "entry");
            StringBuilder sb = new StringBuilder();
            RecordCombinedLineChart recordCombinedLineChart = RecordDetailsChartActivity.this.recordCombinedLineChart;
            if (recordCombinedLineChart == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
                recordCombinedLineChart = null;
            }
            Iterable<ILineDataSet> dataSets = ((LineData) recordCombinedLineChart.getData()).getDataSets();
            Intrinsics.checkNotNull(dataSets);
            RecordDetailsChartActivity recordDetailsChartActivity = RecordDetailsChartActivity.this;
            for (ILineDataSet iLineDataSet : dataSets) {
                Intrinsics.checkNotNull(iLineDataSet, "null cannot be cast to non-null type com.github.mikephil.charting.data.LineDataSet");
                LineDataSet lineDataSet = (LineDataSet) iLineDataSet;
                List<T> entriesForXValue = lineDataSet.getEntriesForXValue(entry.getX());
                RecordCombinedLineChart recordCombinedLineChart2 = recordDetailsChartActivity.recordCombinedLineChart;
                if (recordCombinedLineChart2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
                    recordCombinedLineChart2 = null;
                }
                if (!Intrinsics.areEqual(recordCombinedLineChart2.getLineShowModelMap().get(lineDataSet.getLabel()), Boolean.FALSE)) {
                    if (sb.length() > 0) {
                        sb.append(" ");
                    }
                    String label = lineDataSet.getLabel();
                    if (label != null) {
                        switch (label.hashCode()) {
                            case -2048123946:
                                if (label.equals(RecordCombinedLineChart.KEY_100M_PACE)) {
                                    break;
                                } else {
                                    break;
                                }
                            case -891986215:
                                if (label.equals(RecordCombinedLineChart.KEY_STRIDE)) {
                                    List<T> list = entriesForXValue;
                                    if (list == null || list.isEmpty()) {
                                        str = recordDetailsChartActivity.getString(R$string.sports_stride_Label) + "--";
                                    } else {
                                        Intrinsics.checkNotNull(((Entry) entriesForXValue.get(0)).getData(), "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                                        double dG = fwk.g(((TimeStampedData) r4).getY() / 100.0d);
                                        str = recordDetailsChartActivity.getString(R$string.sports_stride_Label) + d3d.a(2, dG) + " " + StringsKt.trim((CharSequence) cwk.INSTANCE.d((int) dG)).toString();
                                    }
                                    sb.append(str);
                                    break;
                                } else {
                                    continue;
                                }
                            case -70023844:
                                if (label.equals(RecordCombinedLineChart.KEY_STEP_CADENCE)) {
                                    List<T> list2 = entriesForXValue;
                                    if (list2 == null || list2.isEmpty()) {
                                        str2 = recordDetailsChartActivity.getString(R$string.sports_frequency_Label) + "--";
                                    } else {
                                        Object data = ((Entry) entriesForXValue.get(0)).getData();
                                        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                                        str2 = recordDetailsChartActivity.getString(R$string.sports_frequency_Label) + ((int) ((TimeStampedData) data).getY()) + " " + recordDetailsChartActivity.getString(R$string.sports_running_steps_fre_unit);
                                    }
                                    sb.append(str2);
                                    break;
                                } else {
                                    continue;
                                }
                            case -4379043:
                                if (label.equals("elevation")) {
                                    List<T> list3 = entriesForXValue;
                                    if (list3 == null || list3.isEmpty()) {
                                        str3 = recordDetailsChartActivity.getString(R$string.sports_elevation_Label) + "--";
                                    } else {
                                        Object data2 = ((Entry) entriesForXValue.get(0)).getData();
                                        Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                                        int iH = fwk.h((int) ((TimeStampedData) data2).getY());
                                        str3 = recordDetailsChartActivity.getString(R$string.sports_elevation_Label) + iH + " " + StringsKt.trim((CharSequence) cwk.INSTANCE.d(iH)).toString();
                                    }
                                    sb.append(str3);
                                    break;
                                } else {
                                    continue;
                                }
                                break;
                            case 3432979:
                                if (label.equals(RecordCombinedLineChart.KEY_PACE)) {
                                    break;
                                } else {
                                    break;
                                }
                            case 109641799:
                                if (label.equals(RecordCombinedLineChart.KEY_SPEED)) {
                                    List<T> list4 = entriesForXValue;
                                    if (list4 == null || list4.isEmpty()) {
                                        str5 = recordDetailsChartActivity.getString(R$string.sports_speed_Label) + "--";
                                    } else {
                                        Object data3 = ((Entry) entriesForXValue.get(0)).getData();
                                        Intrinsics.checkNotNull(data3, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                                        str5 = recordDetailsChartActivity.getString(R$string.sports_speed_Label) + ((TimeStampedData) data3).getY() + " " + recordDetailsChartActivity.getString(com.heytap.health.sport.R$string.sport_record_card_speed_card_avg_speed_unit);
                                    }
                                    sb.append(str5);
                                    break;
                                } else {
                                    continue;
                                }
                            case 200416838:
                                if (label.equals(RecordCombinedLineChart.KEY_HEART_RATE)) {
                                    List<T> list5 = entriesForXValue;
                                    if (list5 == null || list5.isEmpty()) {
                                        str6 = recordDetailsChartActivity.getString(R$string.sports_heartrate_Label) + "--";
                                    } else {
                                        Object data4 = ((Entry) entriesForXValue.get(0)).getData();
                                        Intrinsics.checkNotNull(data4, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                                        str6 = recordDetailsChartActivity.getString(R$string.sports_heartrate_Label) + ((int) ((TimeStampedData) data4).getY()) + recordDetailsChartActivity.getString(R$string.sports_running_avg_hr_unit);
                                    }
                                    sb.append(str6);
                                    break;
                                } else {
                                    continue;
                                }
                                break;
                            case 1130304918:
                                if (label.equals(RecordCombinedLineChart.KEY_REAL_TIME_SPEED)) {
                                    List<T> list6 = entriesForXValue;
                                    if (list6 == null || list6.isEmpty()) {
                                        str7 = recordDetailsChartActivity.getString(R$string.sports_speed_Label) + "--";
                                    } else {
                                        Object data5 = ((Entry) entriesForXValue.get(0)).getData();
                                        Intrinsics.checkNotNull(data5, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                                        str7 = recordDetailsChartActivity.getString(R$string.sports_speed_Label) + d3d.a(2, fwk.m(r4.getY())) + " " + StringsKt.trim((CharSequence) cwk.INSTANCE.h((int) ((TimeStampedData) data5).getY())).toString();
                                    }
                                    sb.append(str7);
                                    break;
                                } else {
                                    continue;
                                }
                                break;
                            case 1931377695:
                                if (label.equals(RecordCombinedLineChart.KEY_STROKE_FREQ)) {
                                    List<T> list7 = entriesForXValue;
                                    if (list7 == null || list7.isEmpty()) {
                                        str8 = recordDetailsChartActivity.getString(R$string.sports_stroke_freq_Label) + "--";
                                    } else {
                                        Object data6 = ((Entry) entriesForXValue.get(0)).getData();
                                        Intrinsics.checkNotNull(data6, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                                        int y = (int) ((TimeStampedData) data6).getY();
                                        str8 = recordDetailsChartActivity.getString(R$string.sports_stroke_freq_Label) + y + recordDetailsChartActivity.getResources().getQuantityString(R$plurals.sports_swim_stroke_speed_card_unit, y);
                                    }
                                    sb.append(str8);
                                    break;
                                } else {
                                    continue;
                                }
                        }
                        List<T> list8 = entriesForXValue;
                        if (list8 == null || list8.isEmpty()) {
                            str4 = recordDetailsChartActivity.getString(R$string.sports_pace_Label) + "--";
                        } else {
                            Object data7 = ((Entry) entriesForXValue.get(0)).getData();
                            Intrinsics.checkNotNull(data7, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                            TimeStampedData timeStampedData = (TimeStampedData) data7;
                            str4 = recordDetailsChartActivity.getString(R$string.sports_pace_Label) + (Intrinsics.areEqual(lineDataSet.getLabel(), RecordCombinedLineChart.KEY_PACE) ? yyk.p((long) (timeStampedData.getY() * (-1))) : yyk.g((int) (timeStampedData.getY() * (809 == recordDetailsChartActivity.mSportMode ? -10 : -1))));
                        }
                        sb.append(str4);
                    }
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry.getData() instanceof RecordTimeStampedData)) {
                return "";
            }
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.RecordTimeStampedData");
            return RecordDetailsUtils.INSTANCE.l(((RecordTimeStampedData) data).getX());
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 RecordDetailsChartActivity.kt\ncom/heytap/sports/record/details/RecordDetailsChartActivity\n*L\n1#1,328:1\n345#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Boolean.valueOf(((RecordMsgData) t2).isSelect()), Boolean.valueOf(((RecordMsgData) t).isSelect()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 RecordDetailsChartActivity.kt\ncom/heytap/sports/record/details/RecordDetailsChartActivity\n*L\n1#1,328:1\n200#2:329\n*E\n"})
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Boolean.valueOf(((RecordMsgData) t2).isSelect()), Boolean.valueOf(((RecordMsgData) t).isSelect()));
        }
    }

    private final void La() {
        CommonMarkerView commonMarkerView = new CommonMarkerView(this, new b());
        commonMarkerView.setContentSingleLine(false);
        RecordCombinedLineChart recordCombinedLineChart = this.recordCombinedLineChart;
        if (recordCombinedLineChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart = null;
        }
        final RecordCombinedLineChart recordCombinedLineChart2 = recordCombinedLineChart;
        commonMarkerView.setChartView(recordCombinedLineChart2);
        recordCombinedLineChart2.setMarker(commonMarkerView);
        recordCombinedLineChart2.setHighlightPerTapEnabled(true);
        recordCombinedLineChart2.setHighlightPerDragEnabled(true);
        recordCombinedLineChart2.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.jig
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return RecordDetailsChartActivity.Ma(recordCombinedLineChart2, this, i, d2);
            }
        });
        recordCombinedLineChart2.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.kig
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d2) {
                return RecordDetailsChartActivity.Na(i, d2);
            }
        });
        int color = ContextCompat.getColor(this, R$color.sports_health_charts_red);
        int color2 = ContextCompat.getColor(this, R$color.sports_health_charts_pace);
        int color3 = ContextCompat.getColor(this, R$color.sports_health_charts_stride);
        int i = R$color.sports_health_charts_light_green;
        recordCombinedLineChart2.setLineColor(color, color2, color3, ContextCompat.getColor(this, i), ContextCompat.getColor(this, R$color.sports_health_charts_blue), ContextCompat.getColor(this, R$color.sports_health_charts_real_time_speed), ContextCompat.getColor(this, i), ContextCompat.getColor(this, R$color.sports_health_charts_stroke_speed2));
        recordCombinedLineChart2.setXAxisTimeUnit(TimeUnit.SECOND);
        recordCombinedLineChart2.setLineWidth(1.0f);
        recordCombinedLineChart2.setXAxisMinimum(0.0f);
        recordCombinedLineChart2.setDefaultShowType(this.defaultType);
        BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.CUSTOM_DP;
        recordCombinedLineChart2.setGridLineStartPos(linePosition, 24.0f);
        recordCombinedLineChart2.setGridLineEndPos(linePosition, 36.0f);
    }

    public static final String Ma(RecordCombinedLineChart recordCombinedLineChart, RecordDetailsChartActivity recordDetailsChartActivity, int i, double d2) {
        TimeUnit xAxisTimeUnit = recordCombinedLineChart.getXAxisTimeUnit();
        if (xAxisTimeUnit == null) {
            xAxisTimeUnit = TimeUnit.MINUTE;
        }
        int unit = (int) ((xAxisTimeUnit.getUnit() * d2) / 60000);
        if (d2 > recordCombinedLineChart.getXAxis().getAxisMinimum()) {
            return String.valueOf(unit);
        }
        return unit + recordDetailsChartActivity.getString(R$string.sports_badminton_duration_unit);
    }

    public static final String Na(int i, double d2) {
        return String.valueOf((int) d2);
    }

    private final void Oa() {
        ((SportRecordViewModel) new ViewModelProvider(this).get(SportRecordViewModel.class)).V(getIntent().getBooleanExtra("EXTRA_KEY_RECORD_IS_NEW", false), getIntent().getStringExtra("EXTRA_KEY_RECORD_SPORT"), (OneTimeSport) getIntent().getParcelableExtra("new_default_record")).observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.gig
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecordDetailsChartActivity.Pa(this.i, (OneTimeSport) obj);
            }
        }));
    }

    public static final Unit Pa(RecordDetailsChartActivity recordDetailsChartActivity, OneTimeSport oneTimeSport) {
        if (oneTimeSport != null) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(recordDetailsChartActivity), null, null, new RecordDetailsChartActivity$initData$1$1$1(recordDetailsChartActivity, oneTimeSport, null), 3, null);
            return Unit.INSTANCE;
        }
        f2b.o("RecordDetailsChartActivity", "oneTimeSport is null ");
        recordDetailsChartActivity.finish();
        return Unit.INSTANCE;
    }

    private final void Qa() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        String strT = hnh.m("health_common_sp_name").t("display_vertical_screen");
        if (TextUtils.isEmpty(strT)) {
            return;
        }
        DisplayMetrics displayMetrics2 = (DisplayMetrics) nk8.a(strT, DisplayMetrics.class);
        if (displayMetrics2 == null) {
            f2b.o("RecordDetailsChartActivity", "spDisplayMetrics is null");
            return;
        }
        displayMetrics.density = displayMetrics2.density;
        displayMetrics.densityDpi = displayMetrics2.densityDpi;
        displayMetrics.scaledDensity = displayMetrics2.scaledDensity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ra(View view) {
        pqc.d().a("moduleid", 2).b();
    }

    public static final Unit Sa(RecordDetailsChartActivity recordDetailsChartActivity, NearUIConfig.Status status) {
        RecordCombinedLineChart recordCombinedLineChart = recordDetailsChartActivity.recordCombinedLineChart;
        if (recordCombinedLineChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart = null;
        }
        if (status == NearUIConfig.Status.UNFOLD) {
            recordCombinedLineChart.getLayoutParams().height = oth.a(recordCombinedLineChart.getContext(), 210.0f);
        } else if (recordCombinedLineChart.getResources().getConfiguration().orientation == 2) {
            recordCombinedLineChart.getLayoutParams().height = -1;
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ya(final RecordDetailsChartActivity recordDetailsChartActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1328079012, i, -1, "com.heytap.sports.record.details.RecordDetailsChartActivity.update.<anonymous> (RecordDetailsChartActivity.kt:195)");
            }
            Object objRememberedValue = composer.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                composer.updateRememberedValue(recordDetailsChartActivity.msgDataList);
            }
            if (composer.rememberedValue() == companion.getEmpty()) {
                composer.updateRememberedValue(recordDetailsChartActivity.isSpread);
            }
            SnapshotStateList<RecordMsgData> snapshotStateList = recordDetailsChartActivity.msgDataList;
            MutableState<Boolean> mutableState = recordDetailsChartActivity.isSpread;
            boolean zChangedInstance = composer.changedInstance(recordDetailsChartActivity);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.eig
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecordDetailsChartActivity.Za(this.i, (RecordMsgData) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            DetailsChartComposeKt.x(snapshotStateList, mutableState, (Function1) objRememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Za(RecordDetailsChartActivity recordDetailsChartActivity, RecordMsgData it1) {
        Intrinsics.checkNotNullParameter(it1, "it1");
        SnapshotStateList<RecordMsgData> snapshotStateList = recordDetailsChartActivity.msgDataList;
        if (snapshotStateList.size() > 1) {
            CollectionsKt.sortWith(snapshotStateList, new e());
        }
        recordDetailsChartActivity.Va(it1);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit ab(final RecordDetailsChartActivity recordDetailsChartActivity, List list, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1897552443, i, -1, "com.heytap.sports.record.details.RecordDetailsChartActivity.update.<anonymous> (RecordDetailsChartActivity.kt:204)");
            }
            String string = recordDetailsChartActivity.getString(R$string.sports_record_detail_heart_rate);
            Integer numValueOf = Integer.valueOf(recordDetailsChartActivity.Ja(RecordCombinedLineChart.KEY_HEART_RATE, list));
            boolean zChangedInstance = composer.changedInstance(recordDetailsChartActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.lig
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecordDetailsChartActivity.bb(this.i, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Triple triple = new Triple(string, numValueOf, objRememberedValue);
            int i2 = R$string.sports_pace;
            String string2 = recordDetailsChartActivity.getString(i2);
            Integer numValueOf2 = Integer.valueOf(recordDetailsChartActivity.Ja(RecordCombinedLineChart.KEY_PACE, list));
            boolean zChangedInstance2 = composer.changedInstance(recordDetailsChartActivity);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.mig
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecordDetailsChartActivity.cb(this.i, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Triple triple2 = new Triple(string2, numValueOf2, objRememberedValue2);
            String string3 = recordDetailsChartActivity.getString(i2);
            Integer numValueOf3 = Integer.valueOf(recordDetailsChartActivity.Ja(RecordCombinedLineChart.KEY_100M_PACE, list));
            boolean zChangedInstance3 = composer.changedInstance(recordDetailsChartActivity);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.nig
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecordDetailsChartActivity.db(this.i, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            Triple triple3 = new Triple(string3, numValueOf3, objRememberedValue3);
            String string4 = recordDetailsChartActivity.getString(R$string.sports_record_swim_stroke_speed_card_title);
            Integer numValueOf4 = Integer.valueOf(recordDetailsChartActivity.Ja(RecordCombinedLineChart.KEY_STROKE_FREQ, list));
            boolean zChangedInstance4 = composer.changedInstance(recordDetailsChartActivity);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.yhg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecordDetailsChartActivity.eb(this.i, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            Triple triple4 = new Triple(string4, numValueOf4, objRememberedValue4);
            int i3 = com.heytap.health.sport.R$string.sport_record_card_speed_card;
            String string5 = recordDetailsChartActivity.getString(i3);
            Integer numValueOf5 = Integer.valueOf(recordDetailsChartActivity.Ja(RecordCombinedLineChart.KEY_REAL_TIME_SPEED, list));
            boolean zChangedInstance5 = composer.changedInstance(recordDetailsChartActivity);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.oplus.aiunit.vision.zhg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecordDetailsChartActivity.fb(this.i, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            Triple triple5 = new Triple(string5, numValueOf5, objRememberedValue5);
            String string6 = recordDetailsChartActivity.getString(i3);
            Integer numValueOf6 = Integer.valueOf(recordDetailsChartActivity.Ja(RecordCombinedLineChart.KEY_SPEED, list));
            boolean zChangedInstance6 = composer.changedInstance(recordDetailsChartActivity);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChangedInstance6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: com.oplus.aiunit.vision.aig
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecordDetailsChartActivity.gb(this.i, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue6);
            }
            Triple triple6 = new Triple(string6, numValueOf6, objRememberedValue6);
            String string7 = recordDetailsChartActivity.getString(R$string.sports_stride_card_title);
            Integer numValueOf7 = Integer.valueOf(recordDetailsChartActivity.Ja(RecordCombinedLineChart.KEY_STRIDE, list));
            boolean zChangedInstance7 = composer.changedInstance(recordDetailsChartActivity);
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChangedInstance7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function1() { // from class: com.oplus.aiunit.vision.big
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecordDetailsChartActivity.hb(this.i, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue7);
            }
            Triple triple7 = new Triple(string7, numValueOf7, objRememberedValue7);
            String string8 = recordDetailsChartActivity.getString(R$string.sports_record_step_rate_card_title);
            Integer numValueOf8 = Integer.valueOf(recordDetailsChartActivity.Ja(RecordCombinedLineChart.KEY_STEP_CADENCE, list));
            boolean zChangedInstance8 = composer.changedInstance(recordDetailsChartActivity);
            Object objRememberedValue8 = composer.rememberedValue();
            if (zChangedInstance8 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function1() { // from class: com.oplus.aiunit.vision.cig
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecordDetailsChartActivity.ib(this.i, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue8);
            }
            Triple triple8 = new Triple(string8, numValueOf8, objRememberedValue8);
            String string9 = recordDetailsChartActivity.getString(R$string.sports_health_record_altitude);
            Integer numValueOf9 = Integer.valueOf(recordDetailsChartActivity.Ja("elevation", list));
            boolean zChangedInstance9 = composer.changedInstance(recordDetailsChartActivity);
            Object objRememberedValue9 = composer.rememberedValue();
            if (zChangedInstance9 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function1() { // from class: com.oplus.aiunit.vision.dig
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RecordDetailsChartActivity.jb(this.i, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue9);
            }
            DetailsChartComposeKt.q(CollectionsKt.arrayListOf(triple, triple2, triple3, triple4, triple5, triple6, triple7, triple8, new Triple(string9, numValueOf9, objRememberedValue9)), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit bb(RecordDetailsChartActivity recordDetailsChartActivity, boolean z) {
        RecordCombinedLineChart recordCombinedLineChart = recordDetailsChartActivity.recordCombinedLineChart;
        if (recordCombinedLineChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart = null;
        }
        recordCombinedLineChart.refresh(RecordCombinedLineChart.KEY_HEART_RATE, z);
        recordDetailsChartActivity.Wa(RecordCombinedLineChart.KEY_HEART_RATE, z);
        String string = recordDetailsChartActivity.getString(R$string.sports_record_detail_heart_rate);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        recordDetailsChartActivity.Ia(string, z);
        return Unit.INSTANCE;
    }

    public static final Unit cb(RecordDetailsChartActivity recordDetailsChartActivity, boolean z) {
        RecordCombinedLineChart recordCombinedLineChart = recordDetailsChartActivity.recordCombinedLineChart;
        if (recordCombinedLineChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart = null;
        }
        recordCombinedLineChart.refresh(RecordCombinedLineChart.KEY_PACE, z);
        recordDetailsChartActivity.Wa(RecordCombinedLineChart.KEY_PACE, z);
        String string = recordDetailsChartActivity.getString(R$string.sports_pace);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        recordDetailsChartActivity.Ia(string, z);
        return Unit.INSTANCE;
    }

    public static final Unit db(RecordDetailsChartActivity recordDetailsChartActivity, boolean z) {
        RecordCombinedLineChart recordCombinedLineChart = recordDetailsChartActivity.recordCombinedLineChart;
        if (recordCombinedLineChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart = null;
        }
        recordCombinedLineChart.refresh(RecordCombinedLineChart.KEY_100M_PACE, z);
        recordDetailsChartActivity.Wa(RecordCombinedLineChart.KEY_100M_PACE, z);
        String string = recordDetailsChartActivity.getString(R$string.sports_pace);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        recordDetailsChartActivity.Ia(string, z);
        return Unit.INSTANCE;
    }

    public static final Unit eb(RecordDetailsChartActivity recordDetailsChartActivity, boolean z) {
        RecordCombinedLineChart recordCombinedLineChart = recordDetailsChartActivity.recordCombinedLineChart;
        if (recordCombinedLineChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart = null;
        }
        recordCombinedLineChart.refresh(RecordCombinedLineChart.KEY_STROKE_FREQ, z);
        recordDetailsChartActivity.Wa(RecordCombinedLineChart.KEY_STROKE_FREQ, z);
        String string = recordDetailsChartActivity.getString(R$string.sports_record_swim_stroke_speed_card_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        recordDetailsChartActivity.Ia(string, z);
        return Unit.INSTANCE;
    }

    public static final Unit fb(RecordDetailsChartActivity recordDetailsChartActivity, boolean z) {
        RecordCombinedLineChart recordCombinedLineChart = recordDetailsChartActivity.recordCombinedLineChart;
        if (recordCombinedLineChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart = null;
        }
        recordCombinedLineChart.refresh(RecordCombinedLineChart.KEY_REAL_TIME_SPEED, z);
        recordDetailsChartActivity.Wa(RecordCombinedLineChart.KEY_REAL_TIME_SPEED, z);
        String string = recordDetailsChartActivity.getString(R$string.sports_pace);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        recordDetailsChartActivity.Ia(string, z);
        return Unit.INSTANCE;
    }

    public static final Unit gb(RecordDetailsChartActivity recordDetailsChartActivity, boolean z) {
        RecordCombinedLineChart recordCombinedLineChart = recordDetailsChartActivity.recordCombinedLineChart;
        if (recordCombinedLineChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart = null;
        }
        recordCombinedLineChart.refresh(RecordCombinedLineChart.KEY_SPEED, z);
        recordDetailsChartActivity.Wa(RecordCombinedLineChart.KEY_SPEED, z);
        String string = recordDetailsChartActivity.getString(R$string.sports_pace);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        recordDetailsChartActivity.Ia(string, z);
        return Unit.INSTANCE;
    }

    public static final Unit hb(RecordDetailsChartActivity recordDetailsChartActivity, boolean z) {
        RecordCombinedLineChart recordCombinedLineChart = recordDetailsChartActivity.recordCombinedLineChart;
        if (recordCombinedLineChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart = null;
        }
        recordCombinedLineChart.refresh(RecordCombinedLineChart.KEY_STRIDE, z);
        recordDetailsChartActivity.Wa(RecordCombinedLineChart.KEY_STRIDE, z);
        String string = recordDetailsChartActivity.getString(R$string.sports_stride_card_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        recordDetailsChartActivity.Ia(string, z);
        return Unit.INSTANCE;
    }

    public static final Unit ib(RecordDetailsChartActivity recordDetailsChartActivity, boolean z) {
        RecordCombinedLineChart recordCombinedLineChart = recordDetailsChartActivity.recordCombinedLineChart;
        if (recordCombinedLineChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart = null;
        }
        recordCombinedLineChart.refresh(RecordCombinedLineChart.KEY_STEP_CADENCE, z);
        recordDetailsChartActivity.Wa(RecordCombinedLineChart.KEY_STEP_CADENCE, z);
        String string = recordDetailsChartActivity.getString(R$string.sports_record_step_rate_card_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        recordDetailsChartActivity.Ia(string, z);
        return Unit.INSTANCE;
    }

    private final void initView() {
        Qa();
        setContentView(R$layout.sports_activity_record_chart_details);
        View viewFindViewById = findViewById(R$id.lib_base_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUIToolbar cOUIToolbar = (COUIToolbar) viewFindViewById;
        this.mCOUIToolbar = cOUIToolbar;
        ComposeView composeView = null;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            cOUIToolbar = null;
        }
        cOUIToolbar.setTitle(getString(R$string.sports_advanced_evaluatiuon));
        COUIToolbar cOUIToolbar2 = this.mCOUIToolbar;
        if (cOUIToolbar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCOUIToolbar");
            cOUIToolbar2 = null;
        }
        initToolbar(this, cOUIToolbar2, true);
        View viewFindViewById2 = findViewById(com.heytap.sports.R$id.content_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.contentView = (ComposeView) viewFindViewById2;
        View viewFindViewById3 = findViewById(com.heytap.sports.R$id.btn_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.btnView = (ComposeView) viewFindViewById3;
        View viewFindViewById4 = findViewById(com.heytap.sports.R$id.recordCombinedLineChart);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        RecordCombinedLineChart recordCombinedLineChart = (RecordCombinedLineChart) viewFindViewById4;
        this.recordCombinedLineChart = recordCombinedLineChart;
        if (recordCombinedLineChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart = null;
        }
        recordCombinedLineChart.setVisibility(4);
        RecordCombinedLineChart recordCombinedLineChart2 = this.recordCombinedLineChart;
        if (recordCombinedLineChart2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart2 = null;
        }
        recordCombinedLineChart2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hig
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecordDetailsChartActivity.Ra(view);
            }
        });
        ComposeView composeView2 = this.contentView;
        if (composeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            composeView2 = null;
        }
        ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed disposeOnViewTreeLifecycleDestroyed = ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE;
        composeView2.setViewCompositionStrategy(disposeOnViewTreeLifecycleDestroyed);
        ComposeView composeView3 = this.btnView;
        if (composeView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnView");
        } else {
            composeView = composeView3;
        }
        composeView.setViewCompositionStrategy(disposeOnViewTreeLifecycleDestroyed);
        La();
        com.heytap.health.base.resposiveui.config.a.m(this).p().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.iig
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecordDetailsChartActivity.Sa(this.i, (NearUIConfig.Status) obj);
            }
        }));
    }

    public static final Unit jb(RecordDetailsChartActivity recordDetailsChartActivity, boolean z) {
        RecordCombinedLineChart recordCombinedLineChart = recordDetailsChartActivity.recordCombinedLineChart;
        if (recordCombinedLineChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart = null;
        }
        recordCombinedLineChart.refresh("elevation", z);
        recordDetailsChartActivity.Wa("elevation", z);
        String string = recordDetailsChartActivity.getString(R$string.sports_health_record_altitude);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        recordDetailsChartActivity.Ia(string, z);
        return Unit.INSTANCE;
    }

    public final void Ia(String name, boolean select) {
        pqc.a().a("moduleid", 3).a("element", "data_switch:" + name + ",switch:" + (!select ? 1 : 0)).b();
    }

    public final int Ja(String type, List<RecordCombinedData> dataList) {
        int size = dataList.size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(type, this.defaultType)) {
                return 0;
            }
            if (Intrinsics.areEqual(type, dataList.get(i).getType())) {
                return 2;
            }
        }
        return 4;
    }

    public final Drawable Ka(String type) {
        switch (type.hashCode()) {
            case -2048123946:
                if (!type.equals(RecordCombinedLineChart.KEY_100M_PACE)) {
                    return null;
                }
                break;
            case -1759080899:
                if (type.equals(RecordCombinedLineChart.KEY_CLIMB_SPEED)) {
                    return ContextCompat.getDrawable(this, R$drawable.sports_health_charts_pace_fill);
                }
                return null;
            case -891986215:
                if (type.equals(RecordCombinedLineChart.KEY_STRIDE)) {
                    return ContextCompat.getDrawable(this, R$drawable.sports_health_charts_stride_fill);
                }
                return null;
            case -70023844:
                if (type.equals(RecordCombinedLineChart.KEY_STEP_CADENCE)) {
                    return ContextCompat.getDrawable(this, R$drawable.sports_health_step_rate_fill);
                }
                return null;
            case -4379043:
                if (type.equals("elevation")) {
                    return ContextCompat.getDrawable(this, R$drawable.sports_health_charts_blue_fill);
                }
                return null;
            case 3432979:
                if (!type.equals(RecordCombinedLineChart.KEY_PACE)) {
                    return null;
                }
                break;
            case 109641799:
                if (type.equals(RecordCombinedLineChart.KEY_SPEED)) {
                    return ContextCompat.getDrawable(this, R$drawable.sports_health_charts_cyan_fill);
                }
                return null;
            case 200416838:
                if (type.equals(RecordCombinedLineChart.KEY_HEART_RATE)) {
                    return ContextCompat.getDrawable(this, R$drawable.sports_health_charts_orange_fill);
                }
                return null;
            case 1130304918:
                if (type.equals(RecordCombinedLineChart.KEY_REAL_TIME_SPEED)) {
                    return ContextCompat.getDrawable(this, R$drawable.sports_health_speed_charts_fill);
                }
                return null;
            case 1931377695:
                if (type.equals(RecordCombinedLineChart.KEY_STROKE_FREQ)) {
                    return ContextCompat.getDrawable(this, R$drawable.sports_health_charts_stroke_speed2_fill);
                }
                return null;
            default:
                return null;
        }
        return ContextCompat.getDrawable(this, R$drawable.sports_health_charts_pace_fill);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Ta(OneTimeSport oneTimeSport, Continuation<? super Unit> continuation) throws NumberFormatException {
        RecordDetailsChartActivity$loadData$1 recordDetailsChartActivity$loadData$1;
        String str;
        Ref.LongRef longRef;
        if (continuation instanceof RecordDetailsChartActivity$loadData$1) {
            recordDetailsChartActivity$loadData$1 = (RecordDetailsChartActivity$loadData$1) continuation;
            int i = recordDetailsChartActivity$loadData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recordDetailsChartActivity$loadData$1.label = i - Integer.MIN_VALUE;
            } else {
                recordDetailsChartActivity$loadData$1 = new RecordDetailsChartActivity$loadData$1(this, continuation);
            }
        }
        Object obj = recordDetailsChartActivity$loadData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = recordDetailsChartActivity$loadData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.mSportMode = oneTimeSport.getSportMode();
            String deviceType = oneTimeSport.getDeviceType();
            Ref.LongRef longRef2 = new Ref.LongRef();
            SportMetaData sportMetaData = (SportMetaData) nk8.a(oneTimeSport.getMetaData(), SportMetaData.class);
            if (sportMetaData == null) {
                finish();
                f2b.g("RecordDetailsChartActivity", "loadData() sportMetaData==null");
                return Unit.INSTANCE;
            }
            longRef2.element = sportMetaData.getTotalTime();
            RecordDetailsUtils.Companion companion = RecordDetailsUtils.INSTANCE;
            ArrayList<String> arrayList = this.typeList;
            recordDetailsChartActivity$loadData$1.L$0 = SpillingKt.nullOutSpilledVariable(oneTimeSport);
            recordDetailsChartActivity$loadData$1.L$1 = deviceType;
            recordDetailsChartActivity$loadData$1.L$2 = longRef2;
            recordDetailsChartActivity$loadData$1.label = 1;
            Object objE = companion.e(oneTimeSport, arrayList, recordDetailsChartActivity$loadData$1);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = deviceType;
            obj = objE;
            longRef = longRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef = (Ref.LongRef) recordDetailsChartActivity$loadData$1.L$2;
            str = (String) recordDetailsChartActivity$loadData$1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        List<RecordCombinedData> list = (List) obj;
        RecordDetailsUtils.Companion companion2 = RecordDetailsUtils.INSTANCE;
        List<RecordMsgData> listH = companion2.h(this.mSportMode, this.defaultType, list, this);
        List<RecordMsgData> listF = companion2.f(this.defaultType, list, this);
        this.mDataList.clear();
        this.mDataList.addAll(listH);
        this.mDataList.addAll(listF);
        Iterator<T> it = list.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            RecordTimeStampedData recordTimeStampedData = (RecordTimeStampedData) CollectionsKt.lastOrNull((List) ((RecordCombinedData) next).getTimeStampedDataList());
            float x = recordTimeStampedData != null ? recordTimeStampedData.getX() : 0.0f;
            do {
                Object next2 = it.next();
                RecordTimeStampedData recordTimeStampedData2 = (RecordTimeStampedData) CollectionsKt.lastOrNull((List) ((RecordCombinedData) next2).getTimeStampedDataList());
                float x2 = recordTimeStampedData2 != null ? recordTimeStampedData2.getX() : 0.0f;
                if (Float.compare(x, x2) < 0) {
                    next = next2;
                    x = x2;
                }
            } while (it.hasNext());
        }
        RecordTimeStampedData recordTimeStampedData3 = (RecordTimeStampedData) CollectionsKt.lastOrNull((List) ((RecordCombinedData) next).getTimeStampedDataList());
        long x3 = recordTimeStampedData3 != null ? (long) recordTimeStampedData3.getX() : 0L;
        if (x3 > longRef.element) {
            longRef.element = x3;
        }
        Intrinsics.checkNotNull(str);
        Xa(str, longRef.element, list);
        return Unit.INSTANCE;
    }

    public final void Ua(List<RecordCombinedData> chartDataList, long duration, String type) {
        RecordCombinedLineChart recordCombinedLineChart = this.recordCombinedLineChart;
        RecordCombinedLineChart recordCombinedLineChart2 = null;
        if (recordCombinedLineChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart = null;
        }
        RecordDetailsUtils.Companion companion = RecordDetailsUtils.INSTANCE;
        RecordCombinedLineChart recordCombinedLineChart3 = this.recordCombinedLineChart;
        if (recordCombinedLineChart3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart3 = null;
        }
        recordCombinedLineChart.setXAxisMaximum(companion.p(recordCombinedLineChart3, duration) + 2);
        if (!Intrinsics.areEqual(type, "Phone")) {
            ArrayList arrayList = new ArrayList();
            for (RecordCombinedData recordCombinedData : chartDataList) {
                if (!recordCombinedData.getTimeStampedDataList().isEmpty()) {
                    arrayList.addAll(recordCombinedData.getTimeStampedDataList());
                }
            }
            RecordCombinedLineChart recordCombinedLineChart4 = this.recordCombinedLineChart;
            if (recordCombinedLineChart4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
                recordCombinedLineChart4 = null;
            }
            recordCombinedLineChart4.setXCutInterval(SportChartDataUtils.a.i(arrayList));
        }
        RecordCombinedLineChart recordCombinedLineChart5 = this.recordCombinedLineChart;
        if (recordCombinedLineChart5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart5 = null;
        }
        recordCombinedLineChart5.setChartData(chartDataList);
        RecordCombinedLineChart recordCombinedLineChart6 = this.recordCombinedLineChart;
        if (recordCombinedLineChart6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
        } else {
            recordCombinedLineChart2 = recordCombinedLineChart6;
        }
        recordCombinedLineChart2.setVisibility(0);
    }

    public final void Va(RecordMsgData item) {
        HighlightLineBean highlightLineBean = new HighlightLineBean();
        highlightLineBean.setDataSetLabel(item.getType());
        double x1 = item.getX1();
        RecordCombinedLineChart recordCombinedLineChart = this.recordCombinedLineChart;
        RecordCombinedLineChart recordCombinedLineChart2 = null;
        if (recordCombinedLineChart == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart = null;
        }
        highlightLineBean.setStartX((float) (x1 / recordCombinedLineChart.getXAxisTimeUnit().getUnit()));
        double x2 = item.getX2();
        RecordCombinedLineChart recordCombinedLineChart3 = this.recordCombinedLineChart;
        if (recordCombinedLineChart3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
            recordCombinedLineChart3 = null;
        }
        highlightLineBean.setEndX((float) (x2 / recordCombinedLineChart3.getXAxisTimeUnit().getUnit()));
        highlightLineBean.setRadius(6.0f);
        highlightLineBean.setLineWidth(4.0f);
        highlightLineBean.setFillDrawable(Ka(item.getType()));
        RecordCombinedLineChart recordCombinedLineChart4 = this.recordCombinedLineChart;
        if (recordCombinedLineChart4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordCombinedLineChart");
        } else {
            recordCombinedLineChart2 = recordCombinedLineChart4;
        }
        recordCombinedLineChart2.setHighlightLineBean(highlightLineBean);
    }

    public final void Wa(String type, boolean select) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (RecordMsgData recordMsgData : this.mDataList) {
            if (Intrinsics.areEqual(type, recordMsgData.getType())) {
                recordMsgData.setIfShow(select);
            }
            if (recordMsgData.getIfShow()) {
                arrayList.add(recordMsgData);
                if (recordMsgData.isSelect()) {
                    z = true;
                }
            } else {
                recordMsgData.setSelect(false);
            }
        }
        if (z) {
            if (arrayList.size() > 1) {
                CollectionsKt.sortWith(arrayList, new d());
            }
        } else if (!arrayList.isEmpty()) {
            ((RecordMsgData) arrayList.get(0)).setSelect(true);
        }
        this.msgDataList.clear();
        this.msgDataList.addAll(arrayList);
        this.isSpread.setValue(Boolean.FALSE);
        RecordMsgData recordMsgData2 = (RecordMsgData) CollectionsKt.firstOrNull((List) arrayList);
        if (recordMsgData2 != null) {
            Va(recordMsgData2);
        }
    }

    public final void Xa(String deviceType, long duration, final List<RecordCombinedData> recordCombinedDataList) {
        Wa(this.defaultType, true);
        ComposeView composeView = this.contentView;
        ComposeView composeView2 = null;
        if (composeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            composeView = null;
        }
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1328079012, true, new Function2() { // from class: com.oplus.aiunit.vision.xhg
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RecordDetailsChartActivity.Ya(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        ComposeView composeView3 = this.btnView;
        if (composeView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnView");
        } else {
            composeView2 = composeView3;
        }
        composeView2.setContent(ComposableLambdaKt.composableLambdaInstance(-1897552443, true, new Function2() { // from class: com.oplus.aiunit.vision.fig
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RecordDetailsChartActivity.ab(this.i, recordCombinedDataList, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        Ua(recordCombinedDataList, duration, deviceType);
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.u31
    public boolean isNeedSetLandscape() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.u31
    public boolean isNeedSetPortrait() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        changeStatusBarStyle(this, getColor(R$color.sports_chart_status_bar_color));
        String stringExtra = getIntent().getStringExtra("chart_type");
        if (stringExtra == null) {
            stringExtra = RecordCombinedLineChart.KEY_HEART_RATE;
        }
        this.defaultType = stringExtra;
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("chart_type_list");
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>();
        }
        this.typeList = stringArrayListExtra;
        initView();
        Oa();
        pqc.d().a("moduleid", -1).a("element", getString(R$string.sports_advanced_evaluatiuon)).b();
    }
}
