package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.customChart.WeekTrentChart;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.health.step.R$color;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.R$string;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.f2b;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 X2\u00020\u0001:\u0002YZB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012JL\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010%JL\u0010&\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0082@¢\u0006\u0004\b&\u0010\u001dJ+\u0010'\u001a\u00020\t2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\u00020 2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u00020 2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b,\u0010+JL\u0010-\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0082@¢\u0006\u0004\b-\u0010\u001dJL\u00100\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0082@¢\u0006\u0004\b0\u0010\u001dJ<\u00101\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0082@¢\u0006\u0004\b1\u00102JN\u00104\u001a\u0004\u0018\u0001032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0082@¢\u0006\u0004\b4\u0010\u001dJL\u00105\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0082@¢\u0006\u0004\b5\u0010\u001dJ+\u00107\u001a\b\u0012\u0004\u0012\u0002060\u00182\u0006\u0010\u0016\u001a\u00020\u00132\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b7\u00108J;\u0010:\u001a\u0002092\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010?\u001a\u00020\u00102\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020 H\u0002¢\u0006\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010FR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010T\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010W\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006["}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/StepReachGoalView;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "cardMode", "<init>", "(Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;)V", "", "d", "()Ljava/lang/String;", "", "j", "()Z", "Landroid/view/View;", "rootView", "Landroid/widget/FrameLayout;", "incomSubViewRoot", "", "g", "(Landroid/view/View;Landroid/widget/FrameLayout;)V", "Ljava/time/LocalDate;", "beforeStartDate", "beforeEndDate", "startDate", "endDate", "", "Lcom/oplus/aiunit/vision/zdl;", "beforeStatList", "afterStatList", UserInfo.SEX_OTHER, "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_MANIFEST, "()V", "", "L", "()I", "parent", "N", "(Landroid/widget/FrameLayout;)V", "P", "M", "(Ljava/util/List;Ljava/util/List;)Z", "statList", UserInfo.SEX_FEMALE, "(Ljava/util/List;)I", "G", "I", "beforeStepStatList", "afterStepStatList", "H", "J", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Q", "R", "Lcom/github/mikephil/charting/data/Entry;", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/time/LocalDate;Ljava/util/List;)Ljava/util/List;", "Lcom/github/mikephil/charting/data/LineData;", "K", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;Ljava/util/List;)Lcom/github/mikephil/charting/data/LineData;", "Lcom/github/mikephil/charting/data/LineDataSet;", "lineDataSet", "lineColor", "S", "(Lcom/github/mikephil/charting/data/LineDataSet;I)V", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/StepItemDataHandler;", "k", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/StepItemDataHandler;", "dataHandler", CmcdData.STREAM_TYPE_LIVE, "Landroid/view/View;", "subViewRoot", "chart", "Landroid/widget/LinearLayout;", "n", "Landroid/widget/LinearLayout;", "chartParent", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/StepReachGoalView$b;", "o", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/StepReachGoalView$b;", "pendingRefresh", "Lkotlinx/coroutines/Job;", TtmlNode.TAG_P, "Lkotlinx/coroutines/Job;", "inflateJob", "q", "Landroid/widget/FrameLayout;", "pendingAttachParent", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepReachGoalView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepReachGoalView.kt\ncom/heytap/health/step/detail/ui/stephistory2/detailitem/StepReachGoalView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,568:1\n1#2:569\n774#3:570\n865#3,2:571\n1563#3:573\n1634#3,3:574\n*S KotlinDebug\n*F\n+ 1 StepReachGoalView.kt\ncom/heytap/health/step/detail/ui/stephistory2/detailitem/StepReachGoalView\n*L\n317#1:570\n317#1:571,2\n516#1:573\n516#1:574,3\n*E\n"})
/* loaded from: classes11.dex */
public final class StepReachGoalView extends BaseItemView {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final StepItemDataHandler dataHandler;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public View subViewRoot;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public View chart;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public LinearLayout chartParent;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public PendingRefresh pendingRefresh;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Job inflateJob;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public FrameLayout pendingAttachParent;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010 R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b\u0017\u0010 ¨\u0006!"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/StepReachGoalView$b;", "", "Ljava/time/LocalDate;", "beforeStartDate", "beforeEndDate", "startDate", "endDate", "", "Lcom/oplus/aiunit/vision/zdl;", "beforeStepStatList", "afterStepStatList", "<init>", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/time/LocalDate;", "c", "()Ljava/time/LocalDate;", "b", "f", "d", "e", "Ljava/util/List;", "()Ljava/util/List;", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.step.detail.ui.stephistory2.detailitem.StepReachGoalView$b, reason: from toString */
    public static final /* data */ class PendingRefresh {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final LocalDate beforeStartDate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LocalDate beforeEndDate;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final LocalDate startDate;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final LocalDate endDate;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<StepStat> beforeStepStatList;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<StepStat> afterStepStatList;

        public PendingRefresh(@NotNull LocalDate beforeStartDate, @NotNull LocalDate beforeEndDate, @NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull List<StepStat> beforeStepStatList, @NotNull List<StepStat> afterStepStatList) {
            Intrinsics.checkNotNullParameter(beforeStartDate, "beforeStartDate");
            Intrinsics.checkNotNullParameter(beforeEndDate, "beforeEndDate");
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            Intrinsics.checkNotNullParameter(beforeStepStatList, "beforeStepStatList");
            Intrinsics.checkNotNullParameter(afterStepStatList, "afterStepStatList");
            this.beforeStartDate = beforeStartDate;
            this.beforeEndDate = beforeEndDate;
            this.startDate = startDate;
            this.endDate = endDate;
            this.beforeStepStatList = beforeStepStatList;
            this.afterStepStatList = afterStepStatList;
        }

        @NotNull
        public final List<StepStat> a() {
            return this.afterStepStatList;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final LocalDate getBeforeEndDate() {
            return this.beforeEndDate;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final LocalDate getBeforeStartDate() {
            return this.beforeStartDate;
        }

        @NotNull
        public final List<StepStat> d() {
            return this.beforeStepStatList;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final LocalDate getEndDate() {
            return this.endDate;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingRefresh)) {
                return false;
            }
            PendingRefresh pendingRefresh = (PendingRefresh) other;
            return Intrinsics.areEqual(this.beforeStartDate, pendingRefresh.beforeStartDate) && Intrinsics.areEqual(this.beforeEndDate, pendingRefresh.beforeEndDate) && Intrinsics.areEqual(this.startDate, pendingRefresh.startDate) && Intrinsics.areEqual(this.endDate, pendingRefresh.endDate) && Intrinsics.areEqual(this.beforeStepStatList, pendingRefresh.beforeStepStatList) && Intrinsics.areEqual(this.afterStepStatList, pendingRefresh.afterStepStatList);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        public int hashCode() {
            return (((((((((this.beforeStartDate.hashCode() * 31) + this.beforeEndDate.hashCode()) * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode()) * 31) + this.beforeStepStatList.hashCode()) * 31) + this.afterStepStatList.hashCode();
        }

        @NotNull
        public String toString() {
            return "PendingRefresh(beforeStartDate=" + this.beforeStartDate + ", beforeEndDate=" + this.beforeEndDate + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", beforeStepStatList=" + this.beforeStepStatList + ", afterStepStatList=" + this.afterStepStatList + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepReachGoalView(@NotNull BaseItemView.CARD_MODE cardMode) {
        super(cardMode);
        Intrinsics.checkNotNullParameter(cardMode, "cardMode");
        this.dataHandler = new StepItemDataHandler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int F(List<StepStat> statList) {
        if (getMode() == BaseItemView.CARD_MODE.YEAR) {
            Iterator<T> it = statList.iterator();
            int reachGoalDays = 0;
            while (it.hasNext()) {
                reachGoalDays += ((StepStat) it.next()).getReachGoalDays();
            }
            return reachGoalDays;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : statList) {
            StepStat stepStat = (StepStat) obj;
            if (stepStat.getStepGoal() > 0 && stepStat.getStep() >= stepStat.getStepGoal()) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    private final int G(List<StepStat> statList) {
        Iterator<T> it = statList.iterator();
        int reachGoalDays = 0;
        while (it.hasNext()) {
            reachGoalDays += ((StepStat) it.next()).getReachGoalDays();
        }
        return reachGoalDays;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int L() {
        return R$layout.step_trent;
    }

    private final void N(FrameLayout parent) {
        this.pendingAttachParent = parent;
        View view = this.subViewRoot;
        if (view == null || view.getParent() == parent) {
            return;
        }
        ViewParent parent2 = view.getParent();
        ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        parent.removeAllViews();
        parent.addView(view);
    }

    private final void S(LineDataSet lineDataSet, int lineColor) {
        lineDataSet.setColor(lineColor);
        lineDataSet.setLineWidth(2.0f);
        lineDataSet.setDrawValues(false);
        lineDataSet.setDrawCircles(false);
        lineDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
    }

    private final List<Entry> T(LocalDate startDate, List<StepStat> statList) {
        List<StepStat> list = statList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (StepStat stepStat : list) {
            a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
            arrayList.add(new Entry(companion.b(startDate, companion.j(stepStat.getTimeStamp())) + startDate.getMonthValue(), stepStat.getReachGoalDays()));
        }
        return arrayList;
    }

    public final Object H(LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, List<StepStat> list, List<StepStat> list2, Continuation<? super View> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new StepReachGoalView$getBarChart$2(this, localDate, localDate2, localDate3, localDate4, list, list2, null), continuation);
    }

    public final Object I(LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, List<StepStat> list, List<StepStat> list2, Continuation<? super View> continuation) {
        return getMode() == BaseItemView.CARD_MODE.YEAR ? J(localDate, localDate3, list, list2, continuation) : H(localDate, localDate2, localDate3, localDate4, list, list2, continuation);
    }

    public final Object J(LocalDate localDate, LocalDate localDate2, List<StepStat> list, List<StepStat> list2, Continuation<? super View> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new StepReachGoalView$getLineChart$2(this, localDate, localDate2, list, list2, null), continuation);
    }

    public final LineData K(LocalDate beforeStartDate, LocalDate startDate, List<StepStat> beforeStepStatList, List<StepStat> afterStepStatList) {
        LineDataSet lineDataSet = new LineDataSet(T(beforeStartDate, beforeStepStatList), "");
        LineDataSet lineDataSet2 = new LineDataSet(T(startDate, afterStepStatList), "");
        S(lineDataSet, getContext().getColor(R$color.step_FFB2B2B2));
        S(lineDataSet2, getContext().getColor(R$color.step_FF29CD68));
        LineData lineData = new LineData();
        lineData.addDataSet(lineDataSet);
        lineData.addDataSet(lineDataSet2);
        return lineData;
    }

    public final boolean M(List<StepStat> beforeStatList, List<StepStat> afterStatList) {
        return getMode() == BaseItemView.CARD_MODE.YEAR ? (G(beforeStatList) == 0 && G(afterStatList) == 0) ? false : true : (F(beforeStatList) == 0 && F(afterStatList) == 0) ? false : true;
    }

    @Nullable
    public final Object O(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, @NotNull LocalDate localDate3, @NotNull LocalDate localDate4, @NotNull List<StepStat> list, @NotNull List<StepStat> list2, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new StepReachGoalView$refresh$2(this, localDate, localDate2, list, localDate3, localDate4, list2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object P(LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, List<StepStat> list, List<StepStat> list2, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new StepReachGoalView$refreshChart$2(this, list, list2, localDate, localDate2, localDate3, localDate4, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object Q(LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, List<StepStat> list, List<StepStat> list2, Continuation<Object> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new StepReachGoalView$refreshData$2(this, localDate, localDate3, list, list2, localDate2, localDate4, null), continuation);
    }

    public final Object R(LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, List<StepStat> list, List<StepStat> list2, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new StepReachGoalView$refreshDesc$2(this, localDate, localDate2, localDate3, localDate4, list, list2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    @NotNull
    /* renamed from: d */
    public String getTitle() {
        String string = getContext().getString(R$string.step_reach_goal_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    public void g(@NotNull View rootView, @NotNull FrameLayout incomSubViewRoot) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(incomSubViewRoot, "incomSubViewRoot");
        this.pendingAttachParent = incomSubViewRoot;
        if (this.chart != null && this.subViewRoot != null) {
            f2b.o("StepDetailReachGoalView", "inflateSubView skip, chart already ready");
            N(incomSubViewRoot);
            return;
        }
        Job job = this.inflateJob;
        if (job == null || !job.isActive()) {
            f2b.o("StepDetailReachGoalView", "inflateSubView");
            this.inflateJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new StepReachGoalView$inflateSubView$2(this, incomSubViewRoot, null), 3, null);
        } else {
            f2b.o("StepDetailReachGoalView", "inflateSubView skip, inflate job running, update pendingAttachParent");
            if (this.subViewRoot != null) {
                N(incomSubViewRoot);
            }
        }
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    public boolean j() {
        return false;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    public void m() {
        super.m();
        LinearLayout linearLayout = this.chartParent;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        View view = this.chart;
        if (view instanceof WeekTrentChart) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.customChart.WeekTrentChart");
            ((WeekTrentChart) view).animateY();
        } else if (view instanceof HealthLineChart) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.HealthLineChart");
            ((HealthLineChart) view).animateY(AnimatorUtil.INSTANCE.getHomeCardAnimateDur());
        }
    }
}
