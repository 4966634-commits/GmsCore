package com.heytap.health.watch.watchface.business.flexible.adapter;

import android.content.Context;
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
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.flexible.adapter.AlbumPhotoAdapter;
import com.oplus.aiunit.vision.if8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003012B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016¢\u0006\u0004\b\u0017\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\n0*j\b\u0012\u0004\u0012\u00020\n`+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00063"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/AlbumPhotoAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/content/Context;", "mContext", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/AlbumPhotoAdapter$b;", "mListener", "<init>", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/business/flexible/adapter/AlbumPhotoAdapter$b;)V", "", "Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "styleList", "", "t", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "j", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/AlbumPhotoAdapter$b;", "", "k", "Z", "mNeedFirstSelect", CmcdData.STREAM_TYPE_LIVE, "I", "mIndex", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/ArrayList;", "mPreviewList", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "ViewHolder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class AlbumPhotoAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int o = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context mContext;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final b mListener;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean mNeedFirstSelect;

    /* renamed from: l, reason: from kotlin metadata */
    public int mIndex;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<ImageItem> mPreviewList;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/AlbumPhotoAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/ImageView;", "G", "()Landroid/widget/ImageView;", "mPreviewIv", "j", "H", "mSelectorIv", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final ImageView mPreviewIv;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final ImageView mSelectorIv;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.iv_style);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.mPreviewIv = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.iv_selector);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.mSelectorIv = (ImageView) viewFindViewById2;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final ImageView getMPreviewIv() {
            return this.mPreviewIv;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final ImageView getMSelectorIv() {
            return this.mSelectorIv;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/AlbumPhotoAdapter$b;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "", "index", "Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "item", "b", "(ILcom/heytap/health/watch/watchface/business/album/bean/ImageItem;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a();

        void b(int index, @NotNull ImageItem item);
    }

    public AlbumPhotoAdapter(@NotNull Context mContext, @NotNull b mListener) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.mContext = mContext;
        this.mListener = mListener;
        this.mNeedFirstSelect = true;
        this.mIndex = 1;
        this.mPreviewList = new ArrayList<>();
    }

    public static final void u(int i, AlbumPhotoAdapter albumPhotoAdapter, View view) {
        if (i == 0) {
            albumPhotoAdapter.mListener.a();
            return;
        }
        if (albumPhotoAdapter.mIndex == i) {
            return;
        }
        b bVar = albumPhotoAdapter.mListener;
        int i2 = i - 1;
        ImageItem imageItem = albumPhotoAdapter.mPreviewList.get(i2);
        Intrinsics.checkNotNullExpressionValue(imageItem, "get(...)");
        bVar.b(i2, imageItem);
        int i3 = albumPhotoAdapter.mIndex;
        albumPhotoAdapter.mIndex = i;
        albumPhotoAdapter.notifyItemChanged(i3, 0);
        albumPhotoAdapter.notifyItemChanged(albumPhotoAdapter.mIndex, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mPreviewList.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ViewHolder viewHolder = (ViewHolder) holder;
        final int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (bindingAdapterPosition == 0) {
            viewHolder.getMSelectorIv().setVisibility(4);
            viewHolder.getMPreviewIv().setImageResource(R$drawable.watch_face_flexible_add_photo);
        } else {
            int i = bindingAdapterPosition - 1;
            ImageItem imageItem = this.mPreviewList.get(i);
            Intrinsics.checkNotNullExpressionValue(imageItem, "get(...)");
            if8.d(this.mContext, imageItem.getPreviewUrl(), viewHolder.getMPreviewIv(), 300);
            viewHolder.getMSelectorIv().setVisibility(bindingAdapterPosition == this.mIndex ? 0 : 4);
            if (this.mNeedFirstSelect && bindingAdapterPosition == 1) {
                this.mNeedFirstSelect = false;
                b bVar = this.mListener;
                ImageItem imageItem2 = this.mPreviewList.get(i);
                Intrinsics.checkNotNullExpressionValue(imageItem2, "get(...)");
                bVar.b(i, imageItem2);
            }
        }
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.p30
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlbumPhotoAdapter.u(bindingAdapterPosition, this, view);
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

    public final void t(@NotNull List<? extends ImageItem> styleList) {
        Intrinsics.checkNotNullParameter(styleList, "styleList");
        this.mPreviewList.clear();
        List<? extends ImageItem> list = styleList;
        this.mPreviewList.addAll(list);
        if (!list.isEmpty()) {
            this.mIndex = 1;
            b bVar = this.mListener;
            ImageItem imageItem = this.mPreviewList.get(0);
            Intrinsics.checkNotNullExpressionValue(imageItem, "get(...)");
            bVar.b(0, imageItem);
        }
        notifyDataSetChanged();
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
