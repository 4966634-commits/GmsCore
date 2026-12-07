package com.heytap.health.watch.watchface.business.flexible.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.flexible.adapter.TimeColorAdapter;
import com.heytap.health.watch.watchface.business.flexible.view.FlexibleColorRoundView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.HandPaintColorPickThumbView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.HandPaintColorPickView;
import com.oplus.aiunit.vision.u74;
import com.oplus.aiunit.vision.vn8;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00044567B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016¢\u0006\u0004\b\u001a\u0010\u001fJ\r\u0010 \u001a\u00020\r¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010+¨\u00068"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeColorAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/content/Context;", "mContext", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeColorAdapter$b;", "mListener", "", "", "mColorList", "<init>", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeColorAdapter$b;[Ljava/lang/String;)V", "color", "", "z", "(Ljava/lang/String;)V", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "v", "()V", "getItemCount", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "j", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeColorAdapter$b;", "k", "[Ljava/lang/String;", CmcdData.STREAM_TYPE_LIVE, "I", "mPickColor", "Landroid/view/LayoutInflater;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/view/LayoutInflater;", "mInflater", "n", "mIndex", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "ColorSelectViewHolder", "ColorPickViewHolder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TimeColorAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int p = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context mContext;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final b mListener;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String[] mColorList;

    /* renamed from: l, reason: from kotlin metadata */
    public int mPickColor;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final LayoutInflater mInflater;

    /* renamed from: n, reason: from kotlin metadata */
    public int mIndex;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeColorAdapter$ColorPickViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/paint/widget/HandPaintColorPickThumbView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/paint/widget/HandPaintColorPickThumbView;", "G", "()Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/paint/widget/HandPaintColorPickThumbView;", "mIndicatorView", "Landroid/widget/ImageView;", "j", "Landroid/widget/ImageView;", "H", "()Landroid/widget/ImageView;", "mSelectorView", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ColorPickViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final HandPaintColorPickThumbView mIndicatorView;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final ImageView mSelectorView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ColorPickViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.view_pick);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.mIndicatorView = (HandPaintColorPickThumbView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.view_selector);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.mSelectorView = (ImageView) viewFindViewById2;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final HandPaintColorPickThumbView getMIndicatorView() {
            return this.mIndicatorView;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final ImageView getMSelectorView() {
            return this.mSelectorView;
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeColorAdapter$ColorSelectViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/heytap/health/watch/watchface/business/flexible/view/FlexibleColorRoundView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/business/flexible/view/FlexibleColorRoundView;", "G", "()Lcom/heytap/health/watch/watchface/business/flexible/view/FlexibleColorRoundView;", "mIndicatorView", "Landroid/widget/ImageView;", "j", "Landroid/widget/ImageView;", "H", "()Landroid/widget/ImageView;", "mSelectorView", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ColorSelectViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final FlexibleColorRoundView mIndicatorView;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final ImageView mSelectorView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ColorSelectViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.view_indicator);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.mIndicatorView = (FlexibleColorRoundView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.view_selector);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.mSelectorView = (ImageView) viewFindViewById2;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final FlexibleColorRoundView getMIndicatorView() {
            return this.mIndicatorView;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final ImageView getMSelectorView() {
            return this.mSelectorView;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeColorAdapter$b;", "", "", "color", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(@NotNull String color);
    }

    public TimeColorAdapter(@NotNull Context mContext, @NotNull b mListener, @NotNull String[] mColorList) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        Intrinsics.checkNotNullParameter(mColorList, "mColorList");
        this.mContext = mContext;
        this.mListener = mListener;
        this.mColorList = mColorList;
        this.mPickColor = -1;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(mContext);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.mInflater = layoutInflaterFrom;
    }

    public static final void w(int i, TimeColorAdapter timeColorAdapter, View view) {
        if (i == timeColorAdapter.mIndex) {
            return;
        }
        timeColorAdapter.mListener.a(timeColorAdapter.mColorList[i]);
        int i2 = timeColorAdapter.mIndex;
        timeColorAdapter.mIndex = i;
        timeColorAdapter.mPickColor = -1;
        timeColorAdapter.notifyItemChanged(i2, 0);
        timeColorAdapter.notifyItemChanged(i, 0);
    }

    public static final void x(final TimeColorAdapter timeColorAdapter, final int i, View view) {
        vn8.d().g(timeColorAdapter.mContext, timeColorAdapter.mPickColor, new HandPaintColorPickView.a() { // from class: com.oplus.aiunit.vision.ldn
            @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.HandPaintColorPickView.a
            public final void a(int i2) {
                TimeColorAdapter.y(this.a, i, i2);
            }
        });
    }

    public static final void y(TimeColorAdapter timeColorAdapter, int i, int i2) {
        b bVar = timeColorAdapter.mListener;
        String strA = u74.a(i2, true);
        Intrinsics.checkNotNullExpressionValue(strA, "getHexString(...)");
        bVar.a(strA);
        int i3 = timeColorAdapter.mIndex;
        timeColorAdapter.mIndex = i;
        timeColorAdapter.mPickColor = i2;
        if (i3 != i) {
            timeColorAdapter.notifyItemChanged(i3, 0);
        }
        timeColorAdapter.notifyItemChanged(i, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mColorList.length + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position == this.mColorList.length ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final int bindingAdapterPosition = holder.getBindingAdapterPosition();
        int itemViewType = getItemViewType(bindingAdapterPosition);
        if (itemViewType == 0) {
            ColorSelectViewHolder colorSelectViewHolder = (ColorSelectViewHolder) holder;
            colorSelectViewHolder.getMIndicatorView().setColor(Color.parseColor(this.mColorList[bindingAdapterPosition]));
            colorSelectViewHolder.getMSelectorView().setVisibility(bindingAdapterPosition == this.mIndex ? 0 : 4);
            colorSelectViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jdn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TimeColorAdapter.w(bindingAdapterPosition, this, view);
                }
            });
        }
        if (itemViewType == 1) {
            ColorPickViewHolder colorPickViewHolder = (ColorPickViewHolder) holder;
            if (this.mPickColor == -1) {
                colorPickViewHolder.getMIndicatorView().b();
                colorPickViewHolder.getMSelectorView().setVisibility(4);
            } else {
                colorPickViewHolder.getMIndicatorView().d(this.mPickColor, true);
                colorPickViewHolder.getMSelectorView().setVisibility(0);
            }
            colorPickViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kdn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TimeColorAdapter.x(this.i, bindingAdapterPosition, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            View viewInflate = this.mInflater.inflate(R$layout.watch_face_flexible_item_color_pick, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new ColorPickViewHolder(viewInflate);
        }
        View viewInflate2 = this.mInflater.inflate(R$layout.watch_face_flexible_item_color_select, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new ColorSelectViewHolder(viewInflate2);
    }

    public final void v() {
        vn8.d().c();
    }

    public final void z(@NotNull String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        int iIndexOf = ArraysKt.indexOf(this.mColorList, color);
        int color2 = Color.parseColor(color);
        int i = this.mIndex;
        if (iIndexOf == i && color2 == this.mPickColor) {
            return;
        }
        this.mIndex = iIndexOf;
        if (iIndexOf == -1) {
            this.mIndex = this.mColorList.length;
            this.mPickColor = color2;
        }
        notifyItemChanged(i);
        notifyItemChanged(iIndexOf);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, position, payloads);
        if (payloads.isEmpty()) {
            return;
        }
        int bindingAdapterPosition = holder.getBindingAdapterPosition();
        int itemViewType = getItemViewType(bindingAdapterPosition);
        if (itemViewType == 0) {
            ((ColorSelectViewHolder) holder).getMSelectorView().setVisibility(bindingAdapterPosition == this.mIndex ? 0 : 4);
        }
        if (itemViewType == 1) {
            ColorPickViewHolder colorPickViewHolder = (ColorPickViewHolder) holder;
            if (this.mPickColor == -1) {
                colorPickViewHolder.getMIndicatorView().b();
                colorPickViewHolder.getMSelectorView().setVisibility(4);
            } else {
                colorPickViewHolder.getMIndicatorView().d(this.mPickColor, true);
                colorPickViewHolder.getMSelectorView().setVisibility(0);
            }
        }
    }
}
