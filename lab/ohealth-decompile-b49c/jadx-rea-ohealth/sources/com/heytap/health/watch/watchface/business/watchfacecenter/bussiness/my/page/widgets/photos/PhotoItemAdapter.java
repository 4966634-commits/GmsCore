package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import com.google.common.base.Optional;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoItemAdapter;
import com.oplus.aiunit.vision.hnp;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\"#$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoInfo;", "pictureList", "", "w", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoItemAdapter$b;", "listener", "setOnItemClickListener", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoItemAdapter$b;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "mPictureList", "j", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoItemAdapter$b;", "mListener", "k", "AlbumItemViewHolder", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class PhotoItemAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int l = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public List<WatchFacesModel.PhotoInfo> mPictureList;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public b mListener;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0005R\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoItemAdapter$AlbumItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/view/View;", "getMRootView", "()Landroid/view/View;", "setMRootView", "mRootView", "Lcom/heytap/health/base/view/RoundedImageView;", "j", "Lcom/heytap/health/base/view/RoundedImageView;", "G", "()Lcom/heytap/health/base/view/RoundedImageView;", "setMIconIv", "(Lcom/heytap/health/base/view/RoundedImageView;)V", "mIconIv", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AlbumItemViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public View mRootView;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public RoundedImageView mIconIv;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AlbumItemViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.cl_item_root);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.mRootView = viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.iv_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.mIconIv = (RoundedImageView) viewFindViewById2;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final RoundedImageView getMIconIv() {
            return this.mIconIv;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoItemAdapter$b;", "", "", "position", "", "k0", "(I)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void k0(int position);
    }

    public static final Unit u(AlbumItemViewHolder albumItemViewHolder, Optional drawableOptional) {
        Intrinsics.checkNotNullParameter(drawableOptional, "drawableOptional");
        hnp.d("PhotoItemAdapter", "drawableOptional " + drawableOptional);
        if (drawableOptional.isPresent()) {
            albumItemViewHolder.getMIconIv().setImageDrawable((Drawable) drawableOptional.get());
        }
        return Unit.INSTANCE;
    }

    public static final void v(PhotoItemAdapter photoItemAdapter, int i, View view) {
        b bVar = photoItemAdapter.mListener;
        if (bVar != null) {
            bVar.k0(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<WatchFacesModel.PhotoInfo> list = this.mPictureList;
        return (list != null ? list.size() : 0) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final AlbumItemViewHolder albumItemViewHolder = (AlbumItemViewHolder) holder;
        if (position == 0) {
            albumItemViewHolder.getMIconIv().setImageResource(R$drawable.watch_face_album_v2_add);
        } else {
            List<WatchFacesModel.PhotoInfo> list = this.mPictureList;
            Intrinsics.checkNotNull(list);
            list.get(position - 1).getPhoto().get().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.lje
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PhotoItemAdapter.u(albumItemViewHolder, (Optional) obj);
                }
            });
        }
        albumItemViewHolder.getMIconIv().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mje
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoItemAdapter.v(this.i, position, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_photo_item_round, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new AlbumItemViewHolder(viewInflate);
    }

    public final void setOnItemClickListener(@Nullable b listener) {
        this.mListener = listener;
    }

    public final void w(@Nullable List<WatchFacesModel.PhotoInfo> pictureList) {
        this.mPictureList = pictureList;
    }
}
