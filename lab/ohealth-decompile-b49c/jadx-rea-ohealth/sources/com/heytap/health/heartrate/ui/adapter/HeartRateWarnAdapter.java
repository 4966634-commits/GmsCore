package com.heytap.health.heartrate.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.HeartRateWarning;
import com.heytap.health.heartrate.R$id;
import com.heytap.health.heartrate.R$layout;
import com.heytap.health.heartrate.R$string;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.op9;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0019\u001a\u00020\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u001dj\b\u0012\u0004\u0012\u00020\u0017`\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/heytap/health/heartrate/ui/adapter/HeartRateWarnAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/heartrate/ui/adapter/HeartRateWarnAdapter$ViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/heartrate/ui/adapter/HeartRateWarnAdapter$ViewHolder;", "holder", "position", "", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/heartrate/ui/adapter/HeartRateWarnAdapter$ViewHolder;I)V", "getItemCount", "()I", "", "isDay", "v", "(Z)V", "", "Lcom/heytap/databaseengine/model/HeartRateWarning;", "dataList", "u", "(Ljava/util/List;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "j", "Ljava/util/ArrayList;", "ViewHolder", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HeartRateWarnAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isDay;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<HeartRateWarning> dataList = new ArrayList<>();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/heartrate/ui/adapter/HeartRateWarnAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "H", "()Landroid/widget/TextView;", "timeRangeTv", "j", "G", "heartRateRangeTv", "k", "I", "warnTypeTv", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final TextView timeRangeTv;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final TextView heartRateRangeTv;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final TextView warnTypeTv;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_time_range);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.timeRangeTv = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_heart_rate_range);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.heartRateRangeTv = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_warn_type);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.warnTypeTv = (TextView) viewFindViewById3;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final TextView getHeartRateRangeTv() {
            return this.heartRateRangeTv;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final TextView getTimeRangeTv() {
            return this.timeRangeTv;
        }

        @NotNull
        /* renamed from: I, reason: from getter */
        public final TextView getWarnTypeTv() {
            return this.warnTypeTv;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.dataList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        HeartRateWarning heartRateWarning = this.dataList.get(position);
        Intrinsics.checkNotNullExpressionValue(heartRateWarning, "get(...)");
        HeartRateWarning heartRateWarning2 = heartRateWarning;
        String strD = op9.d(heartRateWarning2.getStartTimestamp(), this.isDay ? "HH:mm" : "yyyy/MM/dd HH:mm");
        holder.getTimeRangeTv().setText(strD + "-" + op9.d(heartRateWarning2.getEndTimestamp(), "HH:mm"));
        holder.getHeartRateRangeTv().setText(jf8.a().getString(R$string.health_heart_rate_frequency, c3d.c(heartRateWarning2.getMinHeartRate(), heartRateWarning2.getMaxHeartRate())));
        holder.getWarnTypeTv().setText(heartRateWarning2.getWarningType() == 1 ? jf8.a().getString(R$string.health_heart_rate_warn_low) : jf8.a().getString(R$string.health_heart_rate_warn_high));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.health_heart_rate_warn_data_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(viewInflate);
    }

    public final void u(@NotNull List<? extends HeartRateWarning> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.dataList.clear();
        this.dataList.addAll(dataList);
        notifyDataSetChanged();
    }

    public final void v(boolean isDay) {
        this.isDay = isDay;
    }
}
