package com.heytap.sports.record.details.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.FiveKmPlan;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.R$color;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.yyk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001c\u001dB\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/heytap/sports/record/details/adapter/FiveKMSegPaceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/sports/record/details/adapter/FiveKMSegPaceAdapter$PaceItemViewHolder;", "Landroid/content/Context;", "mContext", "", "Lcom/heytap/databaseengine/model/FiveKmPlan;", "list", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "(Landroid/view/ViewGroup;I)Lcom/heytap/sports/record/details/adapter/FiveKMSegPaceAdapter$PaceItemViewHolder;", "holder", "position", "", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/sports/record/details/adapter/FiveKMSegPaceAdapter$PaceItemViewHolder;I)V", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "j", "Ljava/util/List;", "k", "PaceItemViewHolder", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FiveKMSegPaceAdapter extends RecyclerView.Adapter<PaceItemViewHolder> {
    public static final int l = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context mContext;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public List<? extends FiveKmPlan> list;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\nR\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/heytap/sports/record/details/adapter/FiveKMSegPaceAdapter$PaceItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "J", "()Landroid/widget/TextView;", "type", "j", "H", "distance", "k", "I", RecordCombinedLineChart.KEY_PACE, CmcdData.STREAM_TYPE_LIVE, "G", DataCollection.CONTENT, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PaceItemViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final TextView type;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final TextView distance;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final TextView pace;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final TextView content;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PaceItemViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_type);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.type = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_distance);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.distance = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_pace);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.pace = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.tv_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.content = (TextView) viewFindViewById4;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final TextView getContent() {
            return this.content;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final TextView getDistance() {
            return this.distance;
        }

        @NotNull
        /* renamed from: I, reason: from getter */
        public final TextView getPace() {
            return this.pace;
        }

        @NotNull
        /* renamed from: J, reason: from getter */
        public final TextView getType() {
            return this.type;
        }
    }

    public FiveKMSegPaceAdapter(@NotNull Context mContext, @NotNull List<? extends FiveKmPlan> list) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(list, "list");
        this.mContext = mContext;
        this.list = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull PaceItemViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        FiveKmPlan fiveKmPlan = this.list.get(position);
        f2b.c("FiveKMSegPaceAdapter", "onBindViewHolder type = " + fiveKmPlan);
        if (fiveKmPlan.getType() == 2) {
            holder.getType().setText(this.mContext.getString(R$string.sports_health_record_five_km_seg_pace_type_2));
        } else {
            holder.getType().setText(this.mContext.getString(com.heytap.health.sport.R$string.sports_run));
        }
        holder.getDistance().setText(fiveKmPlan.getDistance() + this.mContext.getString(R$string.sports_detail_elevation_chart_Y_description));
        holder.getPace().setText(yyk.p((long) fiveKmPlan.getAvgPace()));
        if (fiveKmPlan.getAvgPace() < fiveKmPlan.getMinPace() && fiveKmPlan.getAvgPace() != 0) {
            holder.getContent().setVisibility(0);
            holder.getContent().setText(this.mContext.getString(R$string.sports_health_record_five_km_seg_pace_too_fast));
            holder.getContent().setTextColor(this.mContext.getColor(R$color.lib_base_color_text_too_fast));
            return;
        }
        if (fiveKmPlan.getAvgPace() <= fiveKmPlan.getMaxPace()) {
            holder.getContent().setVisibility(8);
            return;
        }
        holder.getContent().setVisibility(0);
        holder.getContent().setText(this.mContext.getString(R$string.sports_health_record_five_km_seg_pace_too_slow));
        holder.getContent().setTextColor(this.mContext.getColor(R$color.lib_base_color_text_too_slow));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public PaceItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R$layout.sports_card_five_km_seg_pace_item, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new PaceItemViewHolder(viewInflate);
    }
}
