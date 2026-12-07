package com.heytap.health.settings.watch.tile;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.wear.companion.tiles.TileType;
import com.heytap.health.settings.R$drawable;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.watch.tile.TileNeedAddAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\"#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/heytap/health/settings/watch/tile/TileNeedAddAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "", "Lcom/google/android/libraries/wear/companion/tiles/TileType;", "dataList", "u", "(Ljava/util/List;)V", "Lcom/heytap/health/settings/watch/tile/TileNeedAddAdapter$a;", "itemListener", "setOnAddCardListener", "(Lcom/heytap/health/settings/watch/tile/TileNeedAddAdapter$a;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/settings/watch/tile/TileNeedAddAdapter$a;", "maddCardListener", "", "j", "Ljava/util/List;", "itemList", "AddCardHolder", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class TileNeedAddAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public a maddCardListener;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public List<TileType> itemList = new ArrayList();

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0011\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\b\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/settings/watch/tile/TileNeedAddAdapter$AddCardHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "J", "()Landroid/widget/TextView;", "setTvTitle", "(Landroid/widget/TextView;)V", "tvTitle", "j", "I", "setTvDesc", "tvDesc", "Landroid/widget/ImageView;", "k", "Landroid/widget/ImageView;", "H", "()Landroid/widget/ImageView;", "setImageViewCard", "(Landroid/widget/ImageView;)V", "imageViewCard", CmcdData.STREAM_TYPE_LIVE, "G", "setImageViewAdd", "imageViewAdd", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AddCardHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public TextView tvTitle;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public TextView tvDesc;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public ImageView imageViewCard;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public ImageView imageViewAdd;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddCardHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_desc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvDesc = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.img_card);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.imageViewCard = (ImageView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.img_add);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.imageViewAdd = (ImageView) viewFindViewById4;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final ImageView getImageViewAdd() {
            return this.imageViewAdd;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final ImageView getImageViewCard() {
            return this.imageViewCard;
        }

        @NotNull
        /* renamed from: I, reason: from getter */
        public final TextView getTvDesc() {
            return this.tvDesc;
        }

        @NotNull
        /* renamed from: J, reason: from getter */
        public final TextView getTvTitle() {
            return this.tvTitle;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/settings/watch/tile/TileNeedAddAdapter$a;", "", "", "index", "Lcom/google/android/libraries/wear/companion/tiles/TileType;", "item", "", "T8", "(ILcom/google/android/libraries/wear/companion/tiles/TileType;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void T8(int index, @NotNull TileType item);
    }

    public static final void t(TileNeedAddAdapter tileNeedAddAdapter, int i, View view) {
        a aVar = tileNeedAddAdapter.maddCardListener;
        if (aVar != null) {
            aVar.T8(i, tileNeedAddAdapter.itemList.get(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.itemList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof AddCardHolder) {
            Context context = holder.itemView.getContext();
            AddCardHolder addCardHolder = (AddCardHolder) holder;
            addCardHolder.getTvTitle().setText(this.itemList.get(position).getName());
            addCardHolder.getTvDesc().setText(this.itemList.get(position).getApp());
            Drawable previewImageDrawable = this.itemList.get(position).getPreviewImageDrawable();
            if (previewImageDrawable != null) {
                addCardHolder.getImageViewCard().setImageDrawable(previewImageDrawable);
            } else {
                addCardHolder.getImageViewCard().setImageDrawable(context.getDrawable(R$drawable.tile_icon_default));
            }
            addCardHolder.getImageViewAdd().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rcn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TileNeedAddAdapter.t(this.i, position, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.settings_card_add_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new AddCardHolder(viewInflate);
    }

    public final void setOnAddCardListener(@NotNull a itemListener) {
        Intrinsics.checkNotNullParameter(itemListener, "itemListener");
        this.maddCardListener = itemListener;
    }

    public final void u(@NotNull List<? extends TileType> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.itemList.clear();
        this.itemList.addAll(dataList);
        notifyDataSetChanged();
    }
}
