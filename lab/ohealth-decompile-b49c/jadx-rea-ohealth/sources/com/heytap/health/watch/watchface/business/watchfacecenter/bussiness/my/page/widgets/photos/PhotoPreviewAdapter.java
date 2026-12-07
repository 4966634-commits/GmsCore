package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import com.google.common.base.Optional;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoPreviewAdapter;
import com.heytap.health.watch.watchface.view.CircleImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002./B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\fJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001c\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\u00020\n2\n\u0010\u001e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001aH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u00078F¢\u0006\u0006\u001a\u0004\b,\u0010\u0010¨\u00060"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoPreviewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoPreviewAdapter$DeleteHolder;", "Landroid/content/Context;", "mContext", "<init>", "(Landroid/content/Context;)V", "", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoInfo;", "photos", "", "C", "(Ljava/util/List;)V", "u", "", "v", "()Ljava/util/List;", "photo", "B", "(Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoInfo;)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoPreviewAdapter$a;", "listener", "setListener", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoPreviewAdapter$a;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Landroid/view/ViewGroup;I)Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoPreviewAdapter$DeleteHolder;", "holder", "position", "x", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoPreviewAdapter$DeleteHolder;I)V", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "j", "Ljava/util/List;", "mPhotos", "k", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoPreviewAdapter$a;", "mListener", "w", "records", "DeleteHolder", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class PhotoPreviewAdapter extends RecyclerView.Adapter<DeleteHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context mContext;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<WatchFacesModel.PhotoInfo> mPhotos;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public a mListener;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoPreviewAdapter$DeleteHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoPreviewAdapter;Landroid/view/View;)V", "Lcom/heytap/health/watch/watchface/view/CircleImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/view/CircleImageView;", "H", "()Lcom/heytap/health/watch/watchface/view/CircleImageView;", "setMPreview", "(Lcom/heytap/health/watch/watchface/view/CircleImageView;)V", "mPreview", "Landroid/widget/ImageView;", "j", "Landroid/widget/ImageView;", "G", "()Landroid/widget/ImageView;", "setMDel", "(Landroid/widget/ImageView;)V", "mDel", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class DeleteHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public CircleImageView mPreview;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public ImageView mDel;
        public final /* synthetic */ PhotoPreviewAdapter k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeleteHolder(@NotNull PhotoPreviewAdapter photoPreviewAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.k = photoPreviewAdapter;
            View viewFindViewById = itemView.findViewById(R$id.iv_preview);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.mPreview = (CircleImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.iv_del);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.mDel = (ImageView) viewFindViewById2;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final ImageView getMDel() {
            return this.mDel;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final CircleImageView getMPreview() {
            return this.mPreview;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoPreviewAdapter$a;", "", "", "selectedSize", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoInfo;", "photoInfo", "", "U8", "(ILcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoInfo;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        boolean U8(int selectedSize, @NotNull WatchFacesModel.PhotoInfo photoInfo);
    }

    public PhotoPreviewAdapter(@NotNull Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.mPhotos = new ArrayList();
    }

    public static final Unit y(DeleteHolder deleteHolder, Optional drawableOptional) {
        Intrinsics.checkNotNullParameter(drawableOptional, "drawableOptional");
        if (drawableOptional.isPresent()) {
            deleteHolder.getMPreview().setImageDrawable((Drawable) drawableOptional.get());
        }
        return Unit.INSTANCE;
    }

    public static final void z(PhotoPreviewAdapter photoPreviewAdapter, int i, WatchFacesModel.PhotoInfo photoInfo, View view) {
        a aVar = photoPreviewAdapter.mListener;
        if (aVar != null) {
            aVar.U8(i, photoInfo);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public DeleteHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_photo_selected_preview_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new DeleteHolder(this, viewInflate);
    }

    public final void B(@NotNull WatchFacesModel.PhotoInfo photo) {
        Intrinsics.checkNotNullParameter(photo, "photo");
        int iIndexOf = this.mPhotos.indexOf(photo);
        this.mPhotos.remove(photo);
        notifyItemRemoved(iIndexOf);
    }

    public final void C(@Nullable List<WatchFacesModel.PhotoInfo> photos) {
        if (photos != null) {
            this.mPhotos.clear();
            this.mPhotos.addAll(photos);
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mPhotos.size();
    }

    public final void setListener(@Nullable a listener) {
        this.mListener = listener;
    }

    public final void u(@Nullable List<WatchFacesModel.PhotoInfo> photos) {
        if (photos != null) {
            int size = this.mPhotos.size();
            this.mPhotos.addAll(photos);
            notifyItemRangeInserted(size, photos.size());
        }
    }

    @NotNull
    public final List<WatchFacesModel.PhotoInfo> v() {
        return this.mPhotos;
    }

    @NotNull
    public final List<WatchFacesModel.PhotoInfo> w() {
        return this.mPhotos;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull final DeleteHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final int adapterPosition = holder.getAdapterPosition();
        final WatchFacesModel.PhotoInfo photoInfo = this.mPhotos.get(adapterPosition);
        photoInfo.getPhoto().get().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.qje
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhotoPreviewAdapter.y(holder, (Optional) obj);
            }
        });
        holder.getMDel().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rje
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoPreviewAdapter.z(this.i, adapterPosition, photoInfo, view);
            }
        });
    }
}
