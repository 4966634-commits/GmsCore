package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoSelectAdapter;
import com.oplus.aiunit.vision.VideoItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002-.B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00122\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b\u0018\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R$\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\b0\"j\b\u0012\u0004\u0012\u00020\b`#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectAdapter$a;", "mListener", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectAdapter$a;)V", "", "Lcom/oplus/aiunit/vision/sho;", "videoList", "", "y", "(Ljava/util/List;)V", "videoItem", "x", "(Lcom/oplus/aiunit/vision/sho;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectAdapter$a;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "j", "Ljava/util/ArrayList;", "mVideoList", "k", "Lcom/oplus/aiunit/vision/sho;", "mSelectVideo", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "mSelectPositions", "VideoSelectItemViewHolder", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VideoSelectAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final a mListener;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<VideoItem> mVideoList;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public VideoItem mSelectVideo;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public List<Integer> mSelectPositions;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectAdapter$VideoSelectItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectAdapter;Landroid/view/View;)V", "Landroid/widget/ImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/ImageView;", "H", "()Landroid/widget/ImageView;", "setPreviewIv", "(Landroid/widget/ImageView;)V", "previewIv", "Lcom/coui/appcompat/checkbox/COUICheckBox;", "j", "Lcom/coui/appcompat/checkbox/COUICheckBox;", "G", "()Lcom/coui/appcompat/checkbox/COUICheckBox;", "setCheckStateCb", "(Lcom/coui/appcompat/checkbox/COUICheckBox;)V", "checkStateCb", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class VideoSelectItemViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public ImageView previewIv;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public COUICheckBox checkStateCb;
        public final /* synthetic */ VideoSelectAdapter k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VideoSelectItemViewHolder(@NotNull VideoSelectAdapter videoSelectAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.k = videoSelectAdapter;
            View viewFindViewById = itemView.findViewById(R$id.thumbnailIv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.previewIv = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.selectStateCb);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.checkStateCb = (COUICheckBox) viewFindViewById2;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final COUICheckBox getCheckStateCb() {
            return this.checkStateCb;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final ImageView getPreviewIv() {
            return this.previewIv;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectAdapter$a;", "", "Lcom/oplus/aiunit/vision/sho;", "videoItem", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/sho;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(@Nullable VideoItem videoItem);
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/VideoSelectAdapter$b", "Lcom/coui/appcompat/checkbox/COUICheckBox$c;", "Lcom/coui/appcompat/checkbox/COUICheckBox;", "buttonView", "", "getState", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/coui/appcompat/checkbox/COUICheckBox;I)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements COUICheckBox.c {
        public final /* synthetic */ VideoItem b;
        public final /* synthetic */ int c;

        public b(VideoItem videoItem, int i) {
            this.b = videoItem;
            this.c = i;
        }

        @Override // com.coui.appcompat.checkbox.COUICheckBox.c
        public void a(COUICheckBox buttonView, int getState) {
            Intrinsics.checkNotNullParameter(buttonView, "buttonView");
            if (buttonView.isPressed() && buttonView.isEnabled()) {
                if (Intrinsics.areEqual(VideoSelectAdapter.this.mSelectVideo, this.b)) {
                    VideoSelectAdapter.this.mListener.a(null);
                } else {
                    VideoSelectAdapter.this.mSelectPositions.add(Integer.valueOf(this.c));
                    VideoSelectAdapter.this.mListener.a(this.b);
                }
            }
        }
    }

    public VideoSelectAdapter(@NotNull a mListener) {
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.mListener = mListener;
        this.mVideoList = new ArrayList<>();
        this.mSelectPositions = new ArrayList();
    }

    public static final void w(VideoSelectItemViewHolder videoSelectItemViewHolder, View view) {
        videoSelectItemViewHolder.getCheckStateCb().setPressed(true);
        videoSelectItemViewHolder.getCheckStateCb().setChecked(true ^ videoSelectItemViewHolder.getCheckStateCb().isChecked());
        videoSelectItemViewHolder.getCheckStateCb().setPressed(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mVideoList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        VideoItem videoItem = this.mVideoList.get(position);
        Intrinsics.checkNotNullExpressionValue(videoItem, "get(...)");
        VideoItem videoItem2 = videoItem;
        final VideoSelectItemViewHolder videoSelectItemViewHolder = (VideoSelectItemViewHolder) holder;
        com.bumptech.glide.a.t(holder.itemView.getContext()).t(videoItem2.c()).I0(((VideoSelectItemViewHolder) holder).getPreviewIv());
        videoSelectItemViewHolder.getCheckStateCb().setChecked(false);
        VideoItem videoItem3 = this.mSelectVideo;
        if (videoItem3 != null && Intrinsics.areEqual(videoItem3, videoItem2)) {
            videoSelectItemViewHolder.getCheckStateCb().setChecked(true);
        }
        videoSelectItemViewHolder.getPreviewIv().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.wio
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoSelectAdapter.w(videoSelectItemViewHolder, view);
            }
        });
        videoSelectItemViewHolder.getCheckStateCb().setOnStateChangeListener(new b(videoItem2, position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_video_select, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new VideoSelectItemViewHolder(this, viewInflate);
    }

    public final void x(@Nullable VideoItem videoItem) {
        this.mSelectVideo = videoItem;
        Iterator<Integer> it = this.mSelectPositions.iterator();
        while (it.hasNext()) {
            notifyItemChanged(it.next().intValue(), 1);
        }
        this.mSelectPositions.clear();
        if (videoItem != null) {
            this.mSelectPositions.add(Integer.valueOf(this.mVideoList.indexOf(videoItem)));
        }
    }

    public final void y(@Nullable List<VideoItem> videoList) {
        this.mVideoList.clear();
        if (videoList != null) {
            this.mVideoList.addAll(videoList);
        }
        VideoItem videoItem = this.mSelectVideo;
        if (videoItem != null && !this.mVideoList.contains(videoItem)) {
            this.mListener.a(null);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, position, payloads);
            return;
        }
        VideoSelectItemViewHolder videoSelectItemViewHolder = (VideoSelectItemViewHolder) holder;
        VideoItem videoItem = this.mSelectVideo;
        if (videoItem == null) {
            videoSelectItemViewHolder.getCheckStateCb().setChecked(false);
        } else if (Intrinsics.areEqual(videoItem, this.mVideoList.get(position))) {
            videoSelectItemViewHolder.getCheckStateCb().setChecked(true);
        } else {
            videoSelectItemViewHolder.getCheckStateCb().setChecked(false);
        }
    }
}
