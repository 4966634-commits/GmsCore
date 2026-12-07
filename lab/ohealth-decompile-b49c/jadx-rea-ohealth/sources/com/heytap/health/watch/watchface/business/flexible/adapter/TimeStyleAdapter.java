package com.heytap.health.watch.watchface.business.flexible.adapter;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.flexible.adapter.TimeStyleAdapter;
import com.oplus.aiunit.vision.TimeStyleBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002./B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\t2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016¢\u0006\u0004\b\u001a\u0010\u001fJ\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u000f0)j\b\u0012\u0004\u0012\u00020\u000f`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeStyleAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/content/Context;", "mContext", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeStyleAdapter$a;", "mListener", "<init>", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeStyleAdapter$a;)V", "", "style", "", "v", "(I)V", "", "Lcom/oplus/aiunit/vision/sen;", "styleList", "t", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "j", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeStyleAdapter$a;", "k", "I", "mIndex", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/ArrayList;", "mStyleList", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "ViewHolder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TimeStyleAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context mContext;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final a mListener;

    /* renamed from: k, reason: from kotlin metadata */
    public int mIndex;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<TimeStyleBean> mStyleList;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeStyleAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/ImageView;", "H", "()Landroid/widget/ImageView;", "mStyleIv", "j", "G", "mSelectorIv", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final ImageView mStyleIv;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final ImageView mSelectorIv;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.iv_style);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.mStyleIv = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.iv_selector);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.mSelectorIv = (ImageView) viewFindViewById2;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final ImageView getMSelectorIv() {
            return this.mSelectorIv;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final ImageView getMStyleIv() {
            return this.mStyleIv;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeStyleAdapter$a;", "", "", "index", "Lcom/oplus/aiunit/vision/sen;", "item", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILcom/oplus/aiunit/vision/sen;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(int index, @NotNull TimeStyleBean item);
    }

    public TimeStyleAdapter(@NotNull Context mContext, @NotNull a mListener) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.mContext = mContext;
        this.mListener = mListener;
        this.mStyleList = new ArrayList<>();
    }

    public static final void u(TimeStyleAdapter timeStyleAdapter, int i, View view) {
        if (timeStyleAdapter.mIndex == i) {
            return;
        }
        a aVar = timeStyleAdapter.mListener;
        TimeStyleBean timeStyleBean = timeStyleAdapter.mStyleList.get(i);
        Intrinsics.checkNotNullExpressionValue(timeStyleBean, "get(...)");
        aVar.a(i, timeStyleBean);
        int i2 = timeStyleAdapter.mIndex;
        timeStyleAdapter.mIndex = i;
        timeStyleAdapter.notifyItemChanged(i2, 0);
        timeStyleAdapter.notifyItemChanged(timeStyleAdapter.mIndex, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mStyleList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ViewHolder viewHolder = (ViewHolder) holder;
        final int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        viewHolder.getMStyleIv().setImageBitmap(BitmapFactory.decodeFile(this.mStyleList.get(bindingAdapterPosition).getSource()));
        viewHolder.getMStyleIv().setBackgroundResource(R$drawable.watch_face_flexible_time_style_bg);
        viewHolder.getMSelectorIv().setVisibility(bindingAdapterPosition == this.mIndex ? 0 : 4);
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ren
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimeStyleAdapter.u(this.i, bindingAdapterPosition, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R$layout.watch_face_flexible_item_time_style, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(viewInflate);
    }

    public final void t(@NotNull List<TimeStyleBean> styleList) {
        Intrinsics.checkNotNullParameter(styleList, "styleList");
        this.mStyleList.clear();
        this.mStyleList.addAll(styleList);
        notifyDataSetChanged();
    }

    public final void v(int style) {
        int i = this.mIndex;
        if (i == style) {
            return;
        }
        this.mIndex = style;
        notifyItemChanged(i);
        notifyItemChanged(this.mIndex);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, position, payloads);
        if (payloads.isEmpty()) {
            return;
        }
        ((ViewHolder) holder).getMSelectorIv().setVisibility(position == this.mIndex ? 0 : 4);
    }
}
