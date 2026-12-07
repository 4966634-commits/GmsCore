package com.heytap.health.bloodoxygen.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.bloodoxygen.R$id;
import com.heytap.health.bloodoxygen.R$layout;
import com.heytap.health.bloodoxygen.adapter.Spo2MeasureRecordAdapter;
import com.heytap.health.bloodoxygen.view.Spo2MeasureRecordView;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ#\u0010\u0012\u001a\u00020\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\bR\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/heytap/health/bloodoxygen/view/Spo2MeasureRecordView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "data", "", "dayStartTimeStamp", "", "g", "(Ljava/util/List;J)V", "d", "Landroid/widget/LinearLayout;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "getRootView", "()Landroid/widget/LinearLayout;", "rootView", "Landroid/widget/TextView;", "j", "getTvNoRecord", "()Landroid/widget/TextView;", "tvNoRecord", "Landroidx/recyclerview/widget/RecyclerView;", "k", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/heytap/health/bloodoxygen/adapter/Spo2MeasureRecordAdapter;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/bloodoxygen/adapter/Spo2MeasureRecordAdapter;", "adapter", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/List;", "dataList", "n", "J", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class Spo2MeasureRecordView extends FrameLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy rootView;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvNoRecord;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy recyclerView;

    /* renamed from: l, reason: from kotlin metadata */
    public Spo2MeasureRecordAdapter adapter;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public List<TimeStampedData> dataList;

    /* renamed from: n, reason: from kotlin metadata */
    public long dayStartTimeStamp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Spo2MeasureRecordView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.rootView = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.lwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2MeasureRecordView.f(this.i);
            }
        });
        this.tvNoRecord = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.mwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2MeasureRecordView.h(this.i);
            }
        });
        this.recyclerView = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2MeasureRecordView.e(this.i);
            }
        });
        this.dataList = new ArrayList();
        d(context, null);
    }

    public static final RecyclerView e(Spo2MeasureRecordView spo2MeasureRecordView) {
        return (RecyclerView) spo2MeasureRecordView.findViewById(R$id.recyclerView);
    }

    public static final LinearLayout f(Spo2MeasureRecordView spo2MeasureRecordView) {
        return (LinearLayout) spo2MeasureRecordView.findViewById(R$id.rootView);
    }

    private final RecyclerView getRecyclerView() {
        Object value = this.recyclerView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    private final LinearLayout getRootView() {
        Object value = this.rootView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final TextView getTvNoRecord() {
        Object value = this.tvNoRecord.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public static final TextView h(Spo2MeasureRecordView spo2MeasureRecordView) {
        return (TextView) spo2MeasureRecordView.findViewById(R$id.tv_no_record);
    }

    public final void d(final Context context, AttributeSet attrs) {
        View.inflate(context, R$layout.health_spo2_measure_record_view, this);
        this.adapter = new Spo2MeasureRecordAdapter(context, this.dataList);
        getRecyclerView().setLayoutManager(new LinearLayoutManager(context) { // from class: com.heytap.health.bloodoxygen.view.Spo2MeasureRecordView$initView$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
        RecyclerView recyclerView = getRecyclerView();
        Spo2MeasureRecordAdapter spo2MeasureRecordAdapter = this.adapter;
        if (spo2MeasureRecordAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            spo2MeasureRecordAdapter = null;
        }
        recyclerView.setAdapter(spo2MeasureRecordAdapter);
    }

    public final void g(@NotNull List<? extends TimeStampedData> data, long dayStartTimeStamp) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.dayStartTimeStamp = dayStartTimeStamp;
        this.dataList.clear();
        List<? extends TimeStampedData> list = data;
        this.dataList.addAll(list);
        if (list.isEmpty()) {
            getTvNoRecord().setVisibility(0);
            getRecyclerView().setVisibility(8);
            return;
        }
        getTvNoRecord().setVisibility(8);
        getRecyclerView().setVisibility(0);
        Spo2MeasureRecordAdapter spo2MeasureRecordAdapter = this.adapter;
        if (spo2MeasureRecordAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            spo2MeasureRecordAdapter = null;
        }
        spo2MeasureRecordAdapter.notifyDataSetChanged();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Spo2MeasureRecordView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.rootView = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.lwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2MeasureRecordView.f(this.i);
            }
        });
        this.tvNoRecord = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.mwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2MeasureRecordView.h(this.i);
            }
        });
        this.recyclerView = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2MeasureRecordView.e(this.i);
            }
        });
        this.dataList = new ArrayList();
        d(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Spo2MeasureRecordView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.rootView = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.lwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2MeasureRecordView.f(this.i);
            }
        });
        this.tvNoRecord = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.mwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2MeasureRecordView.h(this.i);
            }
        });
        this.recyclerView = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nwj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Spo2MeasureRecordView.e(this.i);
            }
        });
        this.dataList = new ArrayList();
        d(context, attributeSet);
    }
}
