package com.heytap.health.watch.watchface.business.flexible.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.view.WatchFacePreviewView;
import com.oplus.aiunit.vision.d40;
import com.oplus.aiunit.vision.if8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002@AB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00132\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016¢\u0006\u0004\b\u0019\u0010!J\u000f\u0010\"\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\"\u0010#J'\u0010'\u001a\u00020\n2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R$\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\b0+j\b\u0012\u0004\u0012\u00020\b`,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\"\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001b038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006B"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/PreviewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/content/Context;", "mContext", "<init>", "(Landroid/content/Context;)V", "", "Lcom/oplus/aiunit/vision/d40;", "previewList", "", CmcdData.STREAMING_FORMAT_SS, "(Ljava/util/List;)V", "", "styleColor", "v", "(Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "Landroid/view/View;", "t", "(I)Landroid/view/View;", "", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "getItemCount", "()I", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/PreviewAdapter$ViewHolder;", "hold", "previewBean", "u", "(Lcom/heytap/health/watch/watchface/business/flexible/adapter/PreviewAdapter$ViewHolder;Lcom/oplus/aiunit/vision/d40;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "j", "Ljava/util/ArrayList;", "mPreviewList", "k", "Ljava/lang/String;", "mStyleColor", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/Map;", "mWidgetGroupView", "Lcom/heytap/health/watch/watchface/view/WatchFacePreviewView;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watch/watchface/view/WatchFacePreviewView;", "mMainPreviewView", "", "n", "Z", "mMainPreviewVideo", "o", "ViewHolder", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class PreviewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int p = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context mContext;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<d40> mPreviewList;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public String mStyleColor;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public Map<Integer, View> mWidgetGroupView;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public WatchFacePreviewView mMainPreviewView;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean mMainPreviewVideo;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001f\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\"\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001bR\u0017\u0010%\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\u001bR\u0017\u0010(\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u001b¨\u0006)"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/PreviewAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/heytap/health/watch/watchface/view/WatchFacePreviewView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/view/WatchFacePreviewView;", "I", "()Lcom/heytap/health/watch/watchface/view/WatchFacePreviewView;", "mPreviewWpv", "j", "Landroid/view/View;", "N", "()Landroid/view/View;", "mWidgetGroupShow", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "K", "()Landroid/widget/TextView;", "mTitleTv", "Landroid/widget/ImageView;", CmcdData.STREAM_TYPE_LIVE, "Landroid/widget/ImageView;", "J", "()Landroid/widget/ImageView;", "mTimeLayer", CmcdData.OBJECT_TYPE_MANIFEST, "L", "mTopLeftIv", "n", "M", "mTopRightIv", "o", "G", "mBottomLeftIv", TtmlNode.TAG_P, "H", "mBottomRightIv", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final WatchFacePreviewView mPreviewWpv;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final View mWidgetGroupShow;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final TextView mTitleTv;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final ImageView mTimeLayer;

        /* renamed from: m, reason: from kotlin metadata */
        @NotNull
        public final ImageView mTopLeftIv;

        /* renamed from: n, reason: from kotlin metadata */
        @NotNull
        public final ImageView mTopRightIv;

        /* renamed from: o, reason: from kotlin metadata */
        @NotNull
        public final ImageView mBottomLeftIv;

        /* renamed from: p, reason: from kotlin metadata */
        @NotNull
        public final ImageView mBottomRightIv;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.wpv_preview);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.mPreviewWpv = (WatchFacePreviewView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.cl_widget_group_show);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.mWidgetGroupShow = viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.mTitleTv = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.iv_time_layer);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.mTimeLayer = (ImageView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.iv_top_left);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.mTopLeftIv = (ImageView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R$id.iv_top_right);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.mTopRightIv = (ImageView) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(R$id.iv_bottom_left);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.mBottomLeftIv = (ImageView) viewFindViewById7;
            View viewFindViewById8 = itemView.findViewById(R$id.iv_bottom_right);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.mBottomRightIv = (ImageView) viewFindViewById8;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final ImageView getMBottomLeftIv() {
            return this.mBottomLeftIv;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final ImageView getMBottomRightIv() {
            return this.mBottomRightIv;
        }

        @NotNull
        /* renamed from: I, reason: from getter */
        public final WatchFacePreviewView getMPreviewWpv() {
            return this.mPreviewWpv;
        }

        @NotNull
        /* renamed from: J, reason: from getter */
        public final ImageView getMTimeLayer() {
            return this.mTimeLayer;
        }

        @NotNull
        /* renamed from: K, reason: from getter */
        public final TextView getMTitleTv() {
            return this.mTitleTv;
        }

        @NotNull
        /* renamed from: L, reason: from getter */
        public final ImageView getMTopLeftIv() {
            return this.mTopLeftIv;
        }

        @NotNull
        /* renamed from: M, reason: from getter */
        public final ImageView getMTopRightIv() {
            return this.mTopRightIv;
        }

        @NotNull
        /* renamed from: N, reason: from getter */
        public final View getMWidgetGroupShow() {
            return this.mWidgetGroupShow;
        }
    }

    public PreviewAdapter(@NotNull Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.mPreviewList = new ArrayList<>();
        this.mStyleColor = "#FFFFFFFF";
        this.mWidgetGroupView = new LinkedHashMap();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mPreviewList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ViewHolder viewHolder = (ViewHolder) holder;
        d40 d40Var = this.mPreviewList.get(position);
        Intrinsics.checkNotNullExpressionValue(d40Var, "get(...)");
        d40 d40Var2 = d40Var;
        viewHolder.getMTitleTv().setText(d40Var2.getCom.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan.TITLE java.lang.String());
        boolean zIsEmpty = TextUtils.isEmpty(d40Var2.getMediaSource().getVideoPath());
        boolean z = !zIsEmpty;
        if (position == 0) {
            this.mMainPreviewView = viewHolder.getMPreviewWpv();
            this.mMainPreviewVideo = z;
        }
        if (!zIsEmpty && position == 0) {
            viewHolder.getMPreviewWpv().setVideoVisible(true);
            viewHolder.getMPreviewWpv().a(d40Var2.getMediaSource().getVideoPath());
        } else if (TextUtils.isEmpty(d40Var2.getMediaSource().getImgPath())) {
            viewHolder.getMPreviewWpv().setVideoVisible(false);
            if8.a(this.mContext, R$drawable.watch_face_v4round_starriver_album_default_bg, viewHolder.getMPreviewWpv().getIvWatchFaceImage());
        } else {
            viewHolder.getMPreviewWpv().setVideoVisible(false);
            if8.g(this.mContext, d40Var2.getMediaSource().getImgPath(), viewHolder.getMPreviewWpv().getIvWatchFaceImage());
        }
        this.mWidgetGroupView.put(Integer.valueOf(position), viewHolder.getMWidgetGroupShow());
        u(viewHolder, d40Var2, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R$layout.watch_face_flexible_item_preview, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(viewInflate);
    }

    public final void s(@NotNull List<d40> previewList) {
        Intrinsics.checkNotNullParameter(previewList, "previewList");
        this.mPreviewList.clear();
        this.mPreviewList.addAll(previewList);
        notifyItemRangeChanged(0, getItemCount(), 1);
    }

    @Nullable
    public final View t(int position) {
        return this.mWidgetGroupView.get(Integer.valueOf(position));
    }

    public final void u(ViewHolder hold, d40 previewBean, int position) {
        hold.getMTopLeftIv().setImageBitmap(previewBean.getTopLeftBitmap());
        hold.getMTopRightIv().setImageBitmap(previewBean.getTopRightBitmap());
        hold.getMBottomLeftIv().setImageBitmap(previewBean.getBottomLeftBitmap());
        hold.getMBottomRightIv().setImageBitmap(previewBean.getBottomRightBitmap());
        Bitmap timeLayerBitmap = previewBean.getTimeLayerBitmap();
        if (timeLayerBitmap != null) {
            hold.getMTimeLayer().setBackgroundResource(position != 0 ? R$drawable.watch_face_flexible_aod_mask : 0);
            if (previewBean.getType() != 1) {
                hold.getMTimeLayer().setColorFilter(new PorterDuffColorFilter(Color.parseColor(this.mStyleColor), PorterDuff.Mode.SRC_IN));
            } else {
                hold.getMTimeLayer().setColorFilter((ColorFilter) null);
            }
            hold.getMTimeLayer().setImageBitmap(timeLayerBitmap);
        }
    }

    public final void v(@NotNull String styleColor) {
        Intrinsics.checkNotNullParameter(styleColor, "styleColor");
        this.mStyleColor = styleColor;
        notifyItemRangeChanged(0, getItemCount(), 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, position, payloads);
        if (payloads.isEmpty()) {
            return;
        }
        ViewHolder viewHolder = (ViewHolder) holder;
        d40 d40Var = this.mPreviewList.get(position);
        Intrinsics.checkNotNullExpressionValue(d40Var, "get(...)");
        d40 d40Var2 = d40Var;
        if (TextUtils.isEmpty(d40Var2.getMediaSource().getImgPath())) {
            if8.a(this.mContext, R$drawable.watch_face_v4round_starriver_album_default_bg, viewHolder.getMPreviewWpv().getIvWatchFaceImage());
        } else {
            if8.g(this.mContext, d40Var2.getMediaSource().getImgPath(), viewHolder.getMPreviewWpv().getIvWatchFaceImage());
        }
        u(viewHolder, d40Var2, position);
    }
}
