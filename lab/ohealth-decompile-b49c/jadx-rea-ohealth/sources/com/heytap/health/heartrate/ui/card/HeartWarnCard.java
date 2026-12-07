package com.heytap.health.heartrate.ui.card;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.HeartRateWarning;
import com.heytap.health.base.view.dialog.BaseNearBottomSheetDialog;
import com.heytap.health.heartrate.R$id;
import com.heytap.health.heartrate.R$layout;
import com.heytap.health.heartrate.R$string;
import com.heytap.health.heartrate.ui.adapter.HeartRateWarnAdapter;
import com.heytap.health.heartrate.ui.card.HeartWarnCard;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.q49;
import com.support.panel.R$style;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001c¨\u0006("}, d2 = {"Lcom/heytap/health/heartrate/ui/card/HeartWarnCard;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isDay", "", "setShowArrow", "(Z)V", "Lcom/oplus/aiunit/vision/q49;", "data", "hasDeviceData", "b", "(Lcom/oplus/aiunit/vision/q49;Z)V", "d", "()V", "Lcom/heytap/health/heartrate/ui/adapter/HeartRateWarnAdapter;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/heartrate/ui/adapter/HeartRateWarnAdapter;", "adapter", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "tvHeartDetailCardTitle", "Landroidx/recyclerview/widget/RecyclerView;", "k", "Landroidx/recyclerview/widget/RecyclerView;", "rvHeartDetail", "Landroid/widget/ImageView;", CmcdData.STREAM_TYPE_LIVE, "Landroid/widget/ImageView;", "ivRightArrow", CmcdData.OBJECT_TYPE_MANIFEST, "tvNoData", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartWarnCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartWarnCard.kt\ncom/heytap/health/heartrate/ui/card/HeartWarnCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n774#2:114\n865#2,2:115\n*S KotlinDebug\n*F\n+ 1 HeartWarnCard.kt\ncom/heytap/health/heartrate/ui/card/HeartWarnCard\n*L\n75#1:114\n75#1:115,2\n*E\n"})
/* loaded from: classes10.dex */
public final class HeartWarnCard extends FrameLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public HeartRateWarnAdapter adapter;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public TextView tvHeartDetailCardTitle;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public RecyclerView rvHeartDetail;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public ImageView ivRightArrow;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public TextView tvNoData;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HeartWarnCard(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void c(HeartWarnCard heartWarnCard, View view) {
        heartWarnCard.d();
        pqc.a().a("moduleid", 6).a("position1", 1).b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(@Nullable q49 data, boolean hasDeviceData) {
        List<? extends HeartRateWarning> listEmptyList;
        List<HeartRateWarning> listC;
        if (!hasDeviceData) {
            this.tvNoData.setVisibility(0);
            this.rvHeartDetail.setVisibility(8);
            this.tvHeartDetailCardTitle.setText(jf8.a().getString(R$string.health_heart_rate_quiet_warn, "--"));
            return;
        }
        if (data == null || (listC = data.c()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = new ArrayList<>();
            for (Object obj : listC) {
                if (((HeartRateWarning) obj).getWarningHeartRateType() == 1) {
                    listEmptyList.add(obj);
                }
            }
        }
        if (listEmptyList.isEmpty()) {
            this.tvNoData.setVisibility(0);
            this.rvHeartDetail.setVisibility(8);
            this.tvHeartDetailCardTitle.setText(jf8.a().getString(R$string.health_heart_rate_quiet_warn, c3d.h(0)));
        } else {
            this.tvNoData.setVisibility(8);
            this.rvHeartDetail.setVisibility(0);
            this.adapter.u(listEmptyList);
            this.tvHeartDetailCardTitle.setText(jf8.a().getString(R$string.health_heart_rate_quiet_warn, c3d.h(listEmptyList.size())));
        }
    }

    public final void d() {
        View viewInflate = View.inflate(getContext(), R$layout.health_heart_rate_bottom_title_content_dialog, null);
        ((TextView) viewInflate.findViewById(R$id.tv_title)).setText(getContext().getString(R$string.health_heart_rate_warn));
        viewInflate.findViewById(R$id.ly_status).setVisibility(8);
        ((TextView) viewInflate.findViewById(R$id.tv_content)).setText(getContext().getString(R$string.health_heart_rate_quiet_warn_desc));
        BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(getContext(), R$style.DefaultBottomSheetDialog);
        baseNearBottomSheetDialog.setContentView(viewInflate);
        baseNearBottomSheetDialog.setCanceledOnTouchOutside(true);
        baseNearBottomSheetDialog.getBehavior().setDraggable(false);
        baseNearBottomSheetDialog.show();
    }

    public final void setShowArrow(boolean isDay) {
        this.ivRightArrow.setVisibility(isDay ? 0 : 8);
        this.adapter.v(isDay);
        if (isDay) {
            this.tvHeartDetailCardTitle.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kb9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HeartWarnCard.c(this.i, view);
                }
            });
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HeartWarnCard(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ HeartWarnCard(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HeartWarnCard(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R$layout.health_heart_rate_bottom_card, this);
        View viewFindViewById = findViewById(R$id.tvHeartDetailCardTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvHeartDetailCardTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.rvHeartDetail);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.rvHeartDetail = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.ivRightArrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivRightArrow = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.tv_no_data);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvNoData = (TextView) viewFindViewById4;
        this.tvHeartDetailCardTitle.setText(jf8.a().getString(R$string.health_heart_rate_quiet_warn, "--"));
        this.rvHeartDetail.setLayoutManager(new LinearLayoutManager(context) { // from class: com.heytap.health.heartrate.ui.card.HeartWarnCard.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
        HeartRateWarnAdapter heartRateWarnAdapter = new HeartRateWarnAdapter();
        this.adapter = heartRateWarnAdapter;
        this.rvHeartDetail.setAdapter(heartRateWarnAdapter);
    }
}
