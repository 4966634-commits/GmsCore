package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.HandPaintColorInView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleColorAdapter;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0007\u0018\u0000 $2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0005%&'()B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00162\n\u0010\u0015\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001c\u001a\u00020\u00162\n\u0010\u0015\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u0014J\u0017\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006*"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/a;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter$ViewHolder;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter$b;", "listener", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorDiff;", "diff", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter$b;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorDiff;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "y", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter$ViewHolder;", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "holder", "", "v", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter$ViewHolder;I)V", "", "", "payloads", "w", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter$ViewHolder;ILjava/util/List;)V", "u", "data", "t", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/a;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter$b;", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "ViewHolder", "ContentViewHolder", "TitleViewHolder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStyleColorAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleColorAdapter.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1878#2,3:125\n*S KotlinDebug\n*F\n+ 1 StyleColorAdapter.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter\n*L\n97#1:125,3\n*E\n"})
/* loaded from: classes2.dex */
public final class StyleColorAdapter extends ListAdapter<StyleColorData, ViewHolder> {
    public static final int k = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final b listener;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter$ContentViewHolder;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter$ViewHolder;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter;Landroid/view/View;)V", "Landroid/widget/ImageView;", "j", "Lkotlin/Lazy;", "J", "()Landroid/widget/ImageView;", "bgIv", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/paint/widget/HandPaintColorInView;", "k", "K", "()Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/paint/widget/HandPaintColorInView;", "iconIv", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ContentViewHolder extends ViewHolder {

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Lazy bgIv;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final Lazy iconIv;
        public final /* synthetic */ StyleColorAdapter l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentViewHolder(@NotNull StyleColorAdapter styleColorAdapter, final View itemView) {
            super(styleColorAdapter, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.l = styleColorAdapter;
            this.bgIv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bsl
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StyleColorAdapter.ContentViewHolder.I(itemView);
                }
            });
            this.iconIv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.csl
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StyleColorAdapter.ContentViewHolder.L(itemView);
                }
            });
        }

        public static final ImageView I(View view) {
            return (ImageView) view.findViewById(R$id.iv_bg);
        }

        public static final HandPaintColorInView L(View view) {
            return (HandPaintColorInView) view.findViewById(R$id.iv_icon);
        }

        @NotNull
        public final ImageView J() {
            Object value = this.bgIv.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (ImageView) value;
        }

        @NotNull
        public final HandPaintColorInView K() {
            Object value = this.iconIv.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (HandPaintColorInView) value;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter$TitleViewHolder;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter$ViewHolder;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter;Landroid/view/View;)V", "Landroid/widget/TextView;", "j", "Lkotlin/Lazy;", "H", "()Landroid/widget/TextView;", "nameTv", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TitleViewHolder extends ViewHolder {

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Lazy nameTv;
        public final /* synthetic */ StyleColorAdapter k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TitleViewHolder(@NotNull StyleColorAdapter styleColorAdapter, final View itemView) {
            super(styleColorAdapter, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.k = styleColorAdapter;
            this.nameTv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.dsl
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StyleColorAdapter.TitleViewHolder.I(itemView);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextView I(View view) {
            return (TextView) view.findViewById(R$id.tv_name);
        }

        @NotNull
        public final TextView H() {
            Object value = this.nameTv.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (TextView) value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0096\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter;Landroid/view/View;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public class ViewHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ StyleColorAdapter i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull StyleColorAdapter styleColorAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.i = styleColorAdapter;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter$b;", "", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/a;", "option", "", "c", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/a;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void c(@NotNull StyleColorData option);
    }

    public /* synthetic */ StyleColorAdapter(b bVar, StyleColorDiff styleColorDiff, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i & 2) != 0 ? new StyleColorDiff() : styleColorDiff);
    }

    public static final void x(StyleColorData styleColorData, ViewHolder viewHolder, StyleColorAdapter styleColorAdapter, View view) {
        if (styleColorData.getIsCurrent()) {
            return;
        }
        ((ContentViewHolder) viewHolder).J().setVisibility(0);
        b bVar = styleColorAdapter.listener;
        Intrinsics.checkNotNull(styleColorData);
        bVar.c(styleColorData);
        styleColorData.l(true);
        styleColorAdapter.t(styleColorData);
    }

    @Override // androidx.recyclerview.widget.ListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getCurrentList().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return getCurrentList().get(position).getIsTitle() ? 1 : 2;
    }

    public final void t(StyleColorData data) {
        List<StyleColorData> currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        int i = 0;
        for (Object obj : currentList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            StyleColorData styleColorData = (StyleColorData) obj;
            if (styleColorData.getIsCurrent() && !Intrinsics.areEqual(styleColorData.getId(), data.getId())) {
                styleColorData.l(false);
                notifyItemChanged(i, 0);
            }
            i = i2;
        }
    }

    public final int u(int position) {
        return getCurrentList().get(position).getIsTitle() ? 5 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull final ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final StyleColorData styleColorData = getCurrentList().get(position);
        if (holder instanceof TitleViewHolder) {
            ((TitleViewHolder) holder).H().setText(styleColorData.getTitle());
            return;
        }
        if (holder instanceof ContentViewHolder) {
            if (!styleColorData.getIsGradient()) {
                ((ContentViewHolder) holder).K().setClipColor(styleColorData.getColorArray());
            } else if (styleColorData.getColorArray().length == 1 && styleColorData.getColorArray()[0] == 0) {
                ((ContentViewHolder) holder).K().setDrawable(R$drawable.watch_face_widgets_color);
            } else {
                ((ContentViewHolder) holder).K().setGradientColor(styleColorData.getColorArray());
            }
            ((ContentViewHolder) holder).J().setVisibility(styleColorData.getIsCurrent() ? 0 : 4);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.asl
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StyleColorAdapter.x(styleColorData, holder, this, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull ViewHolder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, position, payloads);
        if (payloads.isEmpty()) {
            return;
        }
        StyleColorData styleColorData = getCurrentList().get(position);
        if (holder instanceof TitleViewHolder) {
            ((TitleViewHolder) holder).H().setText(styleColorData.getTitle());
            return;
        }
        if (holder instanceof ContentViewHolder) {
            if (!styleColorData.getIsGradient()) {
                ((ContentViewHolder) holder).K().setClipColor(styleColorData.getColorArray());
            } else if (styleColorData.getColorArray().length == 1 && styleColorData.getColorArray()[0] == 0) {
                ((ContentViewHolder) holder).K().setDrawable(R$drawable.watch_face_widgets_color);
            } else {
                ((ContentViewHolder) holder).K().setGradientColor(styleColorData.getColorArray());
            }
            ((ContentViewHolder) holder).J().setVisibility(styleColorData.getIsCurrent() ? 0 : 4);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_style_color_title, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new TitleViewHolder(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_style_color_content, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new ContentViewHolder(this, viewInflate2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleColorAdapter(@NotNull b listener, @NotNull StyleColorDiff diff) {
        super(diff);
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(diff, "diff");
        this.listener = listener;
    }
}
