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
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.wear.companion.tiles.Tile;
import com.heytap.health.settings.R$drawable;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.watch.tile.TileAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000212B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0019\u001a\u00020\u000f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R$\u0010&\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u0015R\u001a\u0010,\u001a\u00020'8\u0006X\u0086D¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\u00170-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/heytap/health/settings/watch/tile/TileAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroidx/recyclerview/widget/ItemTouchHelper;", "helper", "<init>", "(Landroidx/recyclerview/widget/ItemTouchHelper;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "Lcom/heytap/health/settings/watch/tile/TileAdapter$a;", "onItemDeleteCardListener", "setOnDeleteCardListener", "(Lcom/heytap/health/settings/watch/tile/TileAdapter$a;)V", "", "Lcom/google/android/libraries/wear/companion/tiles/Tile;", "listData", "x", "(Ljava/util/List;)V", "u", "()Ljava/util/List;", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/recyclerview/widget/ItemTouchHelper;", "j", "Lcom/heytap/health/settings/watch/tile/TileAdapter$a;", "getMdeleteCardListener", "()Lcom/heytap/health/settings/watch/tile/TileAdapter$a;", "setMdeleteCardListener", "mdeleteCardListener", "", "k", "Ljava/lang/String;", "getTranslationX", "()Ljava/lang/String;", "translationX", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "itemList", "ActiveHolder", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class TileAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public ItemTouchHelper helper;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public a mdeleteCardListener;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String translationX;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public List<Tile> itemList;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/settings/watch/tile/TileAdapter$ActiveHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "I", "()Landroid/widget/TextView;", "setTvTitle", "(Landroid/widget/TextView;)V", "tvTitle", "Landroid/widget/ImageView;", "j", "Landroid/widget/ImageView;", "G", "()Landroid/widget/ImageView;", "setImageViewCard", "(Landroid/widget/ImageView;)V", "imageViewCard", "k", "H", "setImageViewDelet", "imageViewDelet", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ActiveHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public TextView tvTitle;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public ImageView imageViewCard;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public ImageView imageViewDelet;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActiveHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.img_card);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.imageViewCard = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.img_delete);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.imageViewDelet = (ImageView) viewFindViewById3;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final ImageView getImageViewCard() {
            return this.imageViewCard;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final ImageView getImageViewDelet() {
            return this.imageViewDelet;
        }

        @NotNull
        /* renamed from: I, reason: from getter */
        public final TextView getTvTitle() {
            return this.tvTitle;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/settings/watch/tile/TileAdapter$a;", "", "", "index", "Lcom/google/android/libraries/wear/companion/tiles/Tile;", "item", "", "O8", "(ILcom/google/android/libraries/wear/companion/tiles/Tile;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void O8(int index, @NotNull Tile item);
    }

    public TileAdapter(@NotNull ItemTouchHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.helper = helper;
        this.translationX = "TranslationX";
        this.itemList = new ArrayList();
    }

    public static final boolean v(TileAdapter tileAdapter, RecyclerView.ViewHolder viewHolder, View view) {
        ItemTouchHelper itemTouchHelper = tileAdapter.helper;
        if (itemTouchHelper == null) {
            return false;
        }
        itemTouchHelper.startDrag(viewHolder);
        return true;
    }

    public static final void w(TileAdapter tileAdapter, int i, View view) {
        a aVar = tileAdapter.mdeleteCardListener;
        if (aVar != null) {
            aVar.O8(i, tileAdapter.itemList.get(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.itemList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull final RecyclerView.ViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        getItemViewType(position);
        if (holder instanceof ActiveHolder) {
            Context context = holder.itemView.getContext();
            holder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.pcn
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return TileAdapter.v(this.i, holder, view);
                }
            });
            ActiveHolder activeHolder = (ActiveHolder) holder;
            activeHolder.getTvTitle().setText(this.itemList.get(position).getType().getName());
            Drawable previewImageDrawable = this.itemList.get(position).getType().getPreviewImageDrawable();
            if (previewImageDrawable != null) {
                activeHolder.getImageViewCard().setImageDrawable(previewImageDrawable);
            } else {
                activeHolder.getImageViewCard().setImageDrawable(context.getDrawable(R$drawable.tile_icon_default));
            }
            activeHolder.getImageViewDelet().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.qcn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TileAdapter.w(this.i, position, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.setting_card_active_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ActiveHolder(viewInflate);
    }

    public final void setMdeleteCardListener(@Nullable a aVar) {
        this.mdeleteCardListener = aVar;
    }

    public final void setOnDeleteCardListener(@NotNull a onItemDeleteCardListener) {
        Intrinsics.checkNotNullParameter(onItemDeleteCardListener, "onItemDeleteCardListener");
        this.mdeleteCardListener = onItemDeleteCardListener;
    }

    @NotNull
    public final List<Tile> u() {
        return this.itemList;
    }

    public final void x(@NotNull List<? extends Tile> listData) {
        Intrinsics.checkNotNullParameter(listData, "listData");
        this.itemList.clear();
        this.itemList.addAll(listData);
        notifyDataSetChanged();
    }
}
