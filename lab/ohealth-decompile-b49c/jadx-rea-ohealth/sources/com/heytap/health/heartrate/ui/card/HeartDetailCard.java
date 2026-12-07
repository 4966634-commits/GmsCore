package com.heytap.health.heartrate.ui.card;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.dialog.BaseNearBottomSheetDialog;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.heartrate.R$id;
import com.heytap.health.heartrate.R$layout;
import com.heytap.health.heartrate.R$string;
import com.heytap.health.heartrate.ui.adapter.HeartRateDetailAdapter;
import com.heytap.health.heartrate.ui.card.HeartDetailCard;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.q49;
import com.support.panel.R$style;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/heytap/health/heartrate/ui/card/HeartDetailCard;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljava/util/ArrayList;", "Lcom/heytap/health/heartrate/ui/adapter/HeartRateDetailAdapter$a;", "Lkotlin/collections/ArrayList;", "getHolderData", "()Ljava/util/ArrayList;", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "timestampData", "Lcom/oplus/aiunit/vision/q49;", "data", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/core/widget/charts/data/TimeStampedData;Lcom/oplus/aiunit/vision/q49;)V", "k", "()V", "f", "(Lcom/heytap/health/core/widget/charts/data/TimeStampedData;Lcom/oplus/aiunit/vision/q49;)Ljava/util/ArrayList;", "Landroid/view/View;", "dialogView", "", "statusStr", "j", "(Landroid/view/View;Ljava/lang/String;)V", "position", "element", CmcdData.OBJECT_TYPE_MANIFEST, "(ILjava/lang/String;)V", "Lcom/heytap/health/heartrate/ui/adapter/HeartRateDetailAdapter;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/heartrate/ui/adapter/HeartRateDetailAdapter;", "adapter", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HeartDetailCard extends FrameLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public HeartRateDetailAdapter adapter;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HeartDetailCard(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void e(View view) {
    }

    public static final void g(HeartDetailCard heartDetailCard, String str, View view) {
        View viewInflate = View.inflate(heartDetailCard.getContext(), R$layout.health_heart_rate_bottom_title_content_dialog, null);
        ((TextView) viewInflate.findViewById(R$id.tv_title)).setText(heartDetailCard.getContext().getString(R$string.health_heart_rate_latest));
        Intrinsics.checkNotNull(viewInflate);
        heartDetailCard.j(viewInflate, str);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_content);
        String string = heartDetailCard.getContext().getString(R$string.health_heart_rate_latest_desc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        textView.setText(StringsKt.replace$default(string, "\n", "\n\n", false, 4, (Object) null));
        BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(heartDetailCard.getContext(), R$style.DefaultBottomSheetDialog);
        baseNearBottomSheetDialog.setContentView(viewInflate);
        baseNearBottomSheetDialog.setCanceledOnTouchOutside(true);
        baseNearBottomSheetDialog.getBehavior().setDraggable(false);
        baseNearBottomSheetDialog.show();
        heartDetailCard.m(1, "最近心率");
    }

    private final ArrayList<HeartRateDetailAdapter.Item> getHolderData() {
        ArrayList<HeartRateDetailAdapter.Item> arrayList = new ArrayList<>();
        String string = jf8.a().getString(R$string.health_heart_rate_frequency, "--");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.oplus.aiunit.vision.v19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeartDetailCard.e(view);
            }
        };
        String string2 = jf8.a().getString(R$string.health_heart_rate_latest);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        arrayList.add(new HeartRateDetailAdapter.Item(string2, string, onClickListener));
        String string3 = jf8.a().getString(R$string.health_heart_rate_rest_v2);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        arrayList.add(new HeartRateDetailAdapter.Item(string3, string, onClickListener));
        String string4 = jf8.a().getString(R$string.health_heart_rate_desc_5);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        arrayList.add(new HeartRateDetailAdapter.Item(string4, string, onClickListener));
        return arrayList;
    }

    public static final void h(HeartDetailCard heartDetailCard, String str, ArrayList arrayList, View view) {
        View viewInflate = View.inflate(heartDetailCard.getContext(), R$layout.health_heart_rate_bottom_title_content_dialog, null);
        ((TextView) viewInflate.findViewById(R$id.tv_title)).setText(heartDetailCard.getContext().getString(R$string.health_heart_rate_rest_v2));
        Intrinsics.checkNotNull(viewInflate);
        heartDetailCard.j(viewInflate, str);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_content);
        String string = heartDetailCard.getContext().getString(R$string.health_heart_rate_rest_desc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        textView.setText(StringsKt.replace$default(string, "\n", "\n\n", false, 4, (Object) null));
        BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(heartDetailCard.getContext(), R$style.DefaultBottomSheetDialog);
        baseNearBottomSheetDialog.setContentView(viewInflate);
        baseNearBottomSheetDialog.setCanceledOnTouchOutside(true);
        baseNearBottomSheetDialog.getBehavior().setDraggable(false);
        baseNearBottomSheetDialog.show();
        heartDetailCard.m(arrayList.size() + 1, "静息心率");
    }

    public static final void i(HeartDetailCard heartDetailCard, String str, ArrayList arrayList, View view) {
        View viewInflate = View.inflate(heartDetailCard.getContext(), R$layout.health_heart_rate_bottom_title_content_dialog, null);
        ((TextView) viewInflate.findViewById(R$id.tv_title)).setText(heartDetailCard.getContext().getString(R$string.health_heart_rate_desc_5));
        Intrinsics.checkNotNull(viewInflate);
        heartDetailCard.j(viewInflate, str);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_content);
        String string = heartDetailCard.getContext().getString(R$string.health_heart_rate_desc_5_3_v2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        textView.setText(StringsKt.replace$default(string, "\n", "\n\n", false, 4, (Object) null));
        BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(heartDetailCard.getContext(), R$style.DefaultBottomSheetDialog);
        baseNearBottomSheetDialog.setContentView(viewInflate);
        baseNearBottomSheetDialog.setCanceledOnTouchOutside(true);
        baseNearBottomSheetDialog.getBehavior().setDraggable(false);
        baseNearBottomSheetDialog.show();
        heartDetailCard.m(arrayList.size() + 1, "睡眠基准心率");
    }

    public final ArrayList<HeartRateDetailAdapter.Item> f(TimeStampedData timestampData, q49 data) {
        String string;
        final ArrayList<HeartRateDetailAdapter.Item> arrayList = new ArrayList<>();
        final String strH = "--";
        if (timestampData != null && data != null && op9.b(data.o(), System.currentTimeMillis())) {
            final String strH2 = timestampData.getY() > 0.0f ? c3d.h((int) timestampData.getY()) : "--";
            if (timestampData.getY() > 0.0f) {
                string = jf8.a().getString(R$string.health_heart_rate_frequency, op9.d(timestampData.getTimestamp(), "HH:mm") + " | " + c3d.h((int) timestampData.getY()));
            } else {
                string = jf8.a().getString(R$string.health_heart_rate_frequency, "--");
            }
            Intrinsics.checkNotNull(string);
            String string2 = jf8.a().getString(R$string.health_heart_rate_latest);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(new HeartRateDetailAdapter.Item(string2, string, new View.OnClickListener() { // from class: com.oplus.aiunit.vision.w19
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HeartDetailCard.g(this.i, strH2, view);
                }
            }));
        }
        final String strH3 = (data == null || data.n() <= 0) ? "--" : c3d.h(data.n());
        String string3 = jf8.a().getString(R$string.health_heart_rate_rest_v2);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Context contextA = jf8.a();
        int i = R$string.health_heart_rate_frequency;
        String string4 = contextA.getString(i, strH3);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        arrayList.add(new HeartRateDetailAdapter.Item(string3, string4, new View.OnClickListener() { // from class: com.oplus.aiunit.vision.x19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeartDetailCard.h(this.i, strH3, arrayList, view);
            }
        }));
        if (data != null && data.a() > 0) {
            strH = c3d.h(data.a());
        }
        String string5 = jf8.a().getString(R$string.health_heart_rate_desc_5);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = jf8.a().getString(i, strH);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        arrayList.add(new HeartRateDetailAdapter.Item(string5, string6, new View.OnClickListener() { // from class: com.oplus.aiunit.vision.y19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeartDetailCard.i(this.i, strH, arrayList, view);
            }
        }));
        return arrayList;
    }

    public final void j(View dialogView, String statusStr) {
        dialogView.findViewById(R$id.ly_status).setVisibility(0);
        if (Intrinsics.areEqual(statusStr, "--")) {
            ((TextView) dialogView.findViewById(R$id.tv_status)).setVisibility(8);
            ((TextView) dialogView.findViewById(R$id.tv_unit)).setText(jf8.a().getString(R$string.health_heart_rate_frequency, "--"));
        } else {
            TextView textView = (TextView) dialogView.findViewById(R$id.tv_status);
            textView.setText(statusStr);
            textView.setVisibility(0);
        }
    }

    public final void k() {
        this.adapter.u(getHolderData());
    }

    public final void l(@Nullable TimeStampedData timestampData, @Nullable q49 data) {
        this.adapter.u(f(timestampData, data));
    }

    public final void m(int position, String element) {
        pqc.a().a("moduleid", 5).a("position1", Integer.valueOf(position)).a("element", element).b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HeartDetailCard(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ HeartDetailCard(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HeartDetailCard(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R$layout.health_heart_rate_bottom_card, this);
        ((TextView) findViewById(R$id.tvHeartDetailCardTitle)).setText(jf8.a().getString(R$string.health_heart_rate_detail));
        findViewById(R$id.lineHeartDetailCard).setVisibility(0);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.rvHeartDetail);
        recyclerView.setVisibility(0);
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.heytap.health.heartrate.ui.card.HeartDetailCard.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
        HeartRateDetailAdapter heartRateDetailAdapter = new HeartRateDetailAdapter();
        this.adapter = heartRateDetailAdapter;
        recyclerView.setAdapter(heartRateDetailAdapter);
        k();
    }
}
