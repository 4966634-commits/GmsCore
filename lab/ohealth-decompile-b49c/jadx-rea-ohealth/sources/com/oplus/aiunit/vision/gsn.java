package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.step.detail.bean.StepChartType;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.StepReachGoalView;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.StepTrentView;
import com.oplus.aiunit.vision.pqc;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010 ¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/gsn;", "", "<init>", "()V", "", TtmlNode.ANNOTATION_POSITION_BEFORE, "", "text", "", "f", "(ZLjava/lang/String;)V", "j", "g", "k", "", "statCardId", CmcdData.STREAM_TYPE_LIVE, "(I)V", "Landroidx/core/widget/NestedScrollView;", "scrollView", CmcdData.STREAMING_FORMAT_HLS, "(Landroidx/core/widget/NestedScrollView;)V", "Lcom/heytap/health/step/detail/bean/StepChartType;", "type", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroidx/core/widget/NestedScrollView;Lcom/heytap/health/step/detail/bean/StepChartType;)V", "d", "(Lcom/heytap/health/step/detail/bean/StepChartType;)I", "Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;", "adapter", "", "c", "(Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;)[I", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTrackUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackUtil.kt\ncom/heytap/health/step/detail/ui/stephistory2/tools/TrackUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,307:1\n1878#2,3:308\n1878#2,3:311\n*S KotlinDebug\n*F\n+ 1 TrackUtil.kt\ncom/heytap/health/step/detail/ui/stephistory2/tools/TrackUtil\n*L\n282#1:308,3\n297#1:311,3\n*E\n"})
/* loaded from: classes11.dex */
public final class gsn {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StepChartType.values().length];
            try {
                iArr[StepChartType.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StepChartType.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StepChartType.YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v5, types: [T, java.lang.CharSequence, java.lang.Object] */
    public static final void i(RecyclerView recyclerView, int[] iArr, ViewPager2 viewPager2, Ref.ObjectRef objectRef, View view, int i, int i2, int i3, int i4) {
        Rect rect = new Rect();
        view.getHitRect(rect);
        View childAt = recyclerView.getChildAt(iArr[0]);
        View childAt2 = recyclerView.getChildAt(iArr[1]);
        View childAt3 = recyclerView.getChildAt(iArr[2]);
        pqc.a aVarA = pqc.d().a("moduleid", 1).a("position1", 1);
        pqc.a aVarA2 = pqc.d().a("moduleid", 1).a("position1", 1);
        pqc.a aVarA3 = pqc.d().a("moduleid", 1).a("position1", 1);
        pqc.a aVarA4 = pqc.d().a("moduleid", 1).a("position1", 1);
        String str = "";
        if (viewPager2.getLocalVisibleRect(rect)) {
            aVarA.a("position2", 1);
            aVarA.a("element", "总步数");
            str = "1";
        }
        String str2 = str;
        if (childAt != null) {
            str2 = str;
            if (childAt.getLocalVisibleRect(rect)) {
                aVarA2.a("position2", 2);
                aVarA2.a("element", "步数打卡");
                str2 = str + "2";
            }
        }
        String str3 = str2;
        if (childAt2 != null) {
            str3 = str2;
            if (childAt2.getLocalVisibleRect(rect)) {
                aVarA3.a("position2", 3);
                aVarA3.a("element", "步行详情");
                str3 = str2 + "3";
            }
        }
        ?? r8 = str3;
        if (childAt3 != null) {
            r8 = str3;
            if (childAt3.getLocalVisibleRect(rect)) {
                aVarA4.a("position2", 4);
                aVarA4.a("element", "步行成就");
                r8 = str3 + "4";
            }
        }
        if (Intrinsics.areEqual((Object) r8, objectRef.element)) {
            return;
        }
        f2b.c("StepDetailTrackUtil", "reportEvent this time");
        if (StringsKt.contains$default((CharSequence) r8, (CharSequence) "1", false, 2, (Object) null)) {
            f2b.c("StepDetailTrackUtil", "report vp");
            aVarA.b();
        }
        if (StringsKt.contains$default((CharSequence) r8, (CharSequence) "2", false, 2, (Object) null)) {
            f2b.c("StepDetailTrackUtil", "report stepcard");
            aVarA2.b();
        }
        if (StringsKt.contains$default((CharSequence) r8, (CharSequence) "3", false, 2, (Object) null)) {
            f2b.c("StepDetailTrackUtil", "report stepstat");
            aVarA3.b();
        }
        if (StringsKt.contains$default((CharSequence) r8, (CharSequence) "4", false, 2, (Object) null)) {
            f2b.c("StepDetailTrackUtil", "report stepMedal");
            aVarA4.b();
        }
        objectRef.element = r8;
    }

    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v9, types: [T, java.lang.CharSequence, java.lang.Object] */
    public static final void n(RecyclerView recyclerView, int[] iArr, gsn gsnVar, StepChartType stepChartType, HealthTimeXBarChart healthTimeXBarChart, Ref.ObjectRef objectRef, View view, int i, int i2, int i3, int i4) {
        pqc.a aVar;
        String str;
        Rect rect = new Rect();
        view.getHitRect(rect);
        View childAt = recyclerView.getChildAt(iArr[0]);
        View childAt2 = recyclerView.getChildAt(iArr[1]);
        View childAt3 = recyclerView.getChildAt(iArr[2]);
        View childAt4 = recyclerView.getChildAt(iArr[3]);
        int iD = gsnVar.d(stepChartType);
        pqc.a aVarA = pqc.d().a("moduleid", 1).a("position1", Integer.valueOf(iD));
        pqc.a aVarA2 = pqc.d().a("moduleid", 1).a("position1", Integer.valueOf(iD));
        pqc.a aVarA3 = pqc.d().a("moduleid", 1).a("position1", Integer.valueOf(iD));
        pqc.a aVarA4 = pqc.d().a("moduleid", 1).a("position1", Integer.valueOf(iD));
        pqc.a aVarA5 = pqc.d().a("moduleid", 1).a("position1", Integer.valueOf(iD));
        String str2 = "";
        if (healthTimeXBarChart.getLocalVisibleRect(rect)) {
            aVarA.a("position2", 1);
            aVarA.a("element", "日均步数");
            str2 = "1";
        }
        if (childAt != null) {
            aVar = aVarA;
            str = str2;
            if (childAt.getLocalVisibleRect(rect)) {
                aVarA2.a("position2", 2);
                aVarA2.a("element", "步数趋势");
                str = str2 + "2";
            }
        } else {
            aVar = aVarA;
            str = str2;
        }
        String str3 = str;
        if (childAt2 != null) {
            str3 = str;
            if (childAt2.getLocalVisibleRect(rect)) {
                aVarA3.a("position2", 3);
                aVarA3.a("element", "达标情况");
                str3 = str + "3";
            }
        }
        String str4 = str3;
        if (childAt3 != null) {
            str4 = str3;
            if (childAt3.getLocalVisibleRect(rect)) {
                aVarA4.a("position2", 4);
                aVarA4.a("element", "总距离");
                str4 = str3 + "4";
            }
        }
        ?? r13 = str4;
        if (childAt4 != null) {
            r13 = str4;
            if (childAt4.getLocalVisibleRect(rect)) {
                aVarA5.a("position2", 5);
                aVarA5.a("element", "总爬楼");
                r13 = str4 + "5";
            }
        }
        if (Intrinsics.areEqual((Object) r13, objectRef.element)) {
            return;
        }
        f2b.c("StepDetailTrackUtil", "reportEvent this time");
        if (StringsKt.contains$default((CharSequence) r13, (CharSequence) "1", false, 2, (Object) null)) {
            aVar.b();
        }
        if (StringsKt.contains$default((CharSequence) r13, (CharSequence) "2", false, 2, (Object) null)) {
            aVarA2.b();
        }
        if (StringsKt.contains$default((CharSequence) r13, (CharSequence) "3", false, 2, (Object) null)) {
            aVarA3.b();
        }
        if (StringsKt.contains$default((CharSequence) r13, (CharSequence) "4", false, 2, (Object) null)) {
            aVarA4.b();
        }
        if (StringsKt.contains$default((CharSequence) r13, (CharSequence) "5", false, 2, (Object) null)) {
            aVarA5.b();
        }
        objectRef.element = r13;
    }

    public final int[] c(MultiLayoutAdapter adapter) {
        int[] iArr = new int[3];
        List<? extends hkc> listS = adapter.s();
        Intrinsics.checkNotNullExpressionValue(listS, "getData(...)");
        int i = 0;
        for (Object obj : listS) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            hkc hkcVar = (hkc) obj;
            if (hkcVar instanceof com.heytap.health.step.detail.ui.stephistory2.detailitem.a) {
                iArr[0] = i;
            } else if (hkcVar instanceof com.heytap.health.step.detail.ui.stephistory2.detailitem.i) {
                iArr[1] = i;
            } else {
                iArr[2] = i;
            }
            i = i2;
        }
        return iArr;
    }

    public final int d(StepChartType type) {
        int i = b.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 1 : 4;
        }
        return 3;
    }

    public final int[] e(MultiLayoutAdapter adapter) {
        int[] iArr = new int[4];
        List<? extends hkc> listS = adapter.s();
        Intrinsics.checkNotNullExpressionValue(listS, "getData(...)");
        int i = 0;
        for (Object obj : listS) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            hkc hkcVar = (hkc) obj;
            if (hkcVar instanceof StepTrentView) {
                iArr[0] = i;
            } else if (hkcVar instanceof StepReachGoalView) {
                iArr[1] = i;
            } else if (hkcVar instanceof com.heytap.health.step.detail.ui.stephistory2.detailitem.b) {
                iArr[2] = i;
            } else {
                iArr[3] = i;
            }
            i = i2;
        }
        return iArr;
    }

    public final void f(boolean before, @NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        pqc.a().a("moduleid", 3).a("position1", Integer.valueOf(before ? 1 : 2)).a("element", text).b();
    }

    public final void g() {
        pqc.a().a("moduleid", 3).a("position1", 3).a("position2", 1).b();
    }

    public final void h(@NotNull NestedScrollView scrollView) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        final ViewPager2 viewPager2 = (ViewPager2) scrollView.findViewById(com.heytap.health.step.R$id.viewpager_for_chart);
        final RecyclerView recyclerView = (RecyclerView) scrollView.findViewById(com.heytap.health.step.R$id.stat_recycle_view);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.heytap.health.base.view.adapter.MultiLayoutAdapter");
        final int[] iArrC = c((MultiLayoutAdapter) adapter);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        scrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.zrn
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                gsn.i(recyclerView, iArrC, viewPager2, objectRef, view, i, i2, i3, i4);
            }
        });
    }

    public final void j() {
        pqc.d().a("moduleid", 3).a("position1", 3).b();
    }

    public final void k() {
        pqc.a().a("moduleid", 4).a("position1", 2).b();
    }

    public final void l(int statCardId) {
        pqc.a aVarA = pqc.a().a("moduleid", 5);
        if (statCardId == 3) {
            aVarA.a("position1", 3).a("element", "爬楼");
        } else if (statCardId == 4) {
            aVarA.a("position1", 2).a("element", "活动消耗");
        } else if (statCardId == 5) {
            aVarA.a("position1", 4).a("element", "步行平均心率");
        } else if (statCardId == 6) {
            aVarA.a("position1", 5).a("element", "步行平均步频");
        } else {
            if (statCardId != 8) {
                Unit unit = Unit.INSTANCE;
                return;
            }
            aVarA.a("position1", 1).a("element", "距离");
        }
        aVarA.b();
    }

    public final void m(@NotNull NestedScrollView scrollView, @NotNull final StepChartType type) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Intrinsics.checkNotNullParameter(type, "type");
        final HealthTimeXBarChart healthTimeXBarChart = (HealthTimeXBarChart) scrollView.findViewById(com.heytap.health.step.R$id.week_chart);
        final RecyclerView recyclerView = (RecyclerView) scrollView.findViewById(com.heytap.health.step.R$id.week_recycleView);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.heytap.health.base.view.adapter.MultiLayoutAdapter");
        final int[] iArrE = e((MultiLayoutAdapter) adapter);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        scrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.asn
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                gsn.n(recyclerView, iArrE, this, type, healthTimeXBarChart, objectRef, view, i, i2, i3, i4);
            }
        });
    }
}
