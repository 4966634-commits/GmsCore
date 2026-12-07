package com.heytap.health.watch.watchface.business.flexible.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.flexible.adapter.ComplicationListAdapter;
import com.oplus.aiunit.vision.jl3;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0007\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004-./0B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\n2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016¢\u0006\u0004\b\u0018\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)¨\u00061"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/content/Context;", "mContext", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationListAdapter$b;", "mListener", "", "Lcom/oplus/aiunit/vision/jl3;", "mDataList", "", "mProvideId", "<init>", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationListAdapter$b;Ljava/util/List;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "position", "getItemViewType", "(I)I", "holder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "t", "()Lcom/oplus/aiunit/vision/jl3;", "", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "j", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationListAdapter$b;", "k", "Ljava/util/List;", CmcdData.STREAM_TYPE_LIVE, "I", CmcdData.OBJECT_TYPE_MANIFEST, "mSelectPosition", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "TitleViewHolder", "ContentViewHolder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComplicationListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComplicationListAdapter.kt\ncom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationListAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n360#2,7:113\n*S KotlinDebug\n*F\n+ 1 ComplicationListAdapter.kt\ncom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationListAdapter\n*L\n28#1:113,7\n*E\n"})
/* loaded from: classes2.dex */
public final class ComplicationListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int o = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context mContext;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final b mListener;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<jl3> mDataList;

    /* renamed from: l, reason: from kotlin metadata */
    public final int mProvideId;

    /* renamed from: m, reason: from kotlin metadata */
    public int mSelectPosition;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationListAdapter$ContentViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "H", "()Landroid/widget/TextView;", "mTitleTv", "Landroid/widget/RadioButton;", "j", "Landroid/widget/RadioButton;", "G", "()Landroid/widget/RadioButton;", "mCheckBtn", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ContentViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final TextView mTitleTv;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final RadioButton mCheckBtn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.mTitleTv = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.rb_widget);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.mCheckBtn = (RadioButton) viewFindViewById2;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final RadioButton getMCheckBtn() {
            return this.mCheckBtn;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final TextView getMTitleTv() {
            return this.mTitleTv;
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationListAdapter$TitleViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "H", "()Landroid/widget/TextView;", "mTitleTv", "j", "Landroid/view/View;", "G", "()Landroid/view/View;", "mDividerView", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TitleViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final TextView mTitleTv;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final View mDividerView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TitleViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.mTitleTv = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.view_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.mDividerView = viewFindViewById2;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final View getMDividerView() {
            return this.mDividerView;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final TextView getMTitleTv() {
            return this.mTitleTv;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationListAdapter$b;", "", "", "providerId", "", ExifInterface.GPS_DIRECTION_TRUE, "(I)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void T(int providerId);
    }

    public ComplicationListAdapter(@NotNull Context mContext, @NotNull b mListener, @NotNull List<jl3> mDataList, int i) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        Intrinsics.checkNotNullParameter(mDataList, "mDataList");
        this.mContext = mContext;
        this.mListener = mListener;
        this.mDataList = mDataList;
        this.mProvideId = i;
        Iterator<jl3> it = mDataList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (it.next().getProviderId() == this.mProvideId) {
                break;
            } else {
                i2++;
            }
        }
        this.mSelectPosition = i2;
    }

    public static final void u(ComplicationListAdapter complicationListAdapter, int i, jl3 jl3Var, View view) {
        if (complicationListAdapter.mSelectPosition == i) {
            return;
        }
        complicationListAdapter.mListener.T(jl3Var.getProviderId());
        int i2 = complicationListAdapter.mSelectPosition;
        complicationListAdapter.mSelectPosition = i;
        complicationListAdapter.notifyItemChanged(i2, 0);
        complicationListAdapter.notifyItemChanged(complicationListAdapter.mSelectPosition, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mDataList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.mDataList.get(position).getIsTitle() ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final int adapterPosition = holder.getAdapterPosition();
        final jl3 jl3Var = this.mDataList.get(adapterPosition);
        int itemViewType = getItemViewType(adapterPosition);
        if (itemViewType == 1) {
            TitleViewHolder titleViewHolder = (TitleViewHolder) holder;
            titleViewHolder.getMTitleTv().setText(jl3Var.getProviderTitle());
            titleViewHolder.getMDividerView().setVisibility(adapterPosition == 0 ? 8 : 0);
        }
        if (itemViewType == 0) {
            ContentViewHolder contentViewHolder = (ContentViewHolder) holder;
            contentViewHolder.getMTitleTv().setText(jl3Var.getWidgetName());
            contentViewHolder.getMCheckBtn().setChecked(this.mSelectPosition == adapterPosition);
            contentViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.il3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ComplicationListAdapter.u(this.i, adapterPosition, jl3Var, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            View viewInflate = LayoutInflater.from(this.mContext).inflate(R$layout.watch_face_flexible_item_complication_title, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new TitleViewHolder(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(this.mContext).inflate(R$layout.watch_face_flexible_item_complication_list, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new ContentViewHolder(viewInflate2);
    }

    @NotNull
    public final jl3 t() {
        return this.mDataList.get(this.mSelectPosition);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, position, payloads);
        if (!payloads.isEmpty() && getItemViewType(position) == 0) {
            ((ContentViewHolder) holder).getMCheckBtn().setChecked(this.mSelectPosition == position);
        }
    }
}
