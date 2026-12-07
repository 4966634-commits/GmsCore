package com.heytap.health.watch.watchface.business.flexible.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.flexible.adapter.ComplicationSummaryAdapter;
import com.heytap.health.watch.watchface.business.flexible.bean.ComplicationSummaryBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR$\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\n0\u001fj\b\u0012\u0004\u0012\u00020\n` 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationSummaryAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroidx/appcompat/app/AppCompatActivity;", "mContext", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationSummaryAdapter$a;", "mListener", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationSummaryAdapter$a;)V", "", "Lcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;", "list", "", "t", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/appcompat/app/AppCompatActivity;", "j", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationSummaryAdapter$a;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "k", "Ljava/util/ArrayList;", "mComplicationSelectList", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "ItemViewHolder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ComplicationSummaryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final AppCompatActivity mContext;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final a mListener;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<ComplicationSummaryBean> mComplicationSelectList;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationSummaryAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "H", "()Landroid/widget/TextView;", "mTitleTv", "j", "G", "mNameTv", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ItemViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final TextView mTitleTv;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final TextView mNameTv;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.mTitleTv = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.mNameTv = (TextView) viewFindViewById2;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final TextView getMNameTv() {
            return this.mNameTv;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final TextView getMTitleTv() {
            return this.mTitleTv;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationSummaryAdapter$a;", "", "", "index", "Lcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;", "dataBean", "", "Y6", "(ILcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void Y6(int index, @NotNull ComplicationSummaryBean dataBean);
    }

    public ComplicationSummaryAdapter(@NotNull AppCompatActivity mContext, @NotNull a mListener) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.mContext = mContext;
        this.mListener = mListener;
        this.mComplicationSelectList = new ArrayList<>();
    }

    public static final void u(ComplicationSummaryAdapter complicationSummaryAdapter, int i, ComplicationSummaryBean complicationSummaryBean, View view) {
        complicationSummaryAdapter.mListener.Y6(i, complicationSummaryBean);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mComplicationSelectList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ComplicationSummaryBean complicationSummaryBean = this.mComplicationSelectList.get(position);
        Intrinsics.checkNotNullExpressionValue(complicationSummaryBean, "get(...)");
        final ComplicationSummaryBean complicationSummaryBean2 = complicationSummaryBean;
        ItemViewHolder itemViewHolder = (ItemViewHolder) holder;
        itemViewHolder.getMTitleTv().setText(complicationSummaryBean2.getSlotName());
        itemViewHolder.getMNameTv().setText(complicationSummaryBean2.getComplicationName());
        itemViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.pl3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ComplicationSummaryAdapter.u(this.i, position, complicationSummaryBean2, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R$layout.watch_face_flexible_item_complication_summary, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ItemViewHolder(viewInflate);
    }

    public final void t(@NotNull List<ComplicationSummaryBean> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.mComplicationSelectList.clear();
        this.mComplicationSelectList.addAll(list);
        notifyDataSetChanged();
    }
}
