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
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleGridAdapter;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002!\"B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u00142\n\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001a\u001a\u00020\u00142\n\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/b;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridAdapter$ViewHolder;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridAdapter$a;", "listener", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridDiff;", "diff", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridAdapter$a;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridDiff;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "x", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridAdapter$ViewHolder;", "getItemCount", "()I", "holder", "position", "", "u", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridAdapter$ViewHolder;I)V", "", "", "payloads", "v", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridAdapter$ViewHolder;ILjava/util/List;)V", "data", "t", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/b;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridAdapter$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "ViewHolder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStyleGridAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleGridAdapter.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1878#2,3:71\n*S KotlinDebug\n*F\n+ 1 StyleGridAdapter.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridAdapter\n*L\n52#1:71,3\n*E\n"})
/* loaded from: classes2.dex */
public final class StyleGridAdapter extends ListAdapter<StyleGridData, ViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final a listener;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u000b\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000e\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u001b\u0010\u0013\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridAdapter;Landroid/view/View;)V", "Landroid/widget/ImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "L", "()Landroid/widget/ImageView;", "iconIv", "j", "K", "bgIv", "Landroid/widget/TextView;", "k", "M", "()Landroid/widget/TextView;", "nameTv", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final Lazy iconIv;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Lazy bgIv;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final Lazy nameTv;
        public final /* synthetic */ StyleGridAdapter l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull StyleGridAdapter styleGridAdapter, final View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.l = styleGridAdapter;
            this.iconIv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nsl
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StyleGridAdapter.ViewHolder.N(itemView);
                }
            });
            this.bgIv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.osl
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StyleGridAdapter.ViewHolder.J(itemView);
                }
            });
            this.nameTv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.psl
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StyleGridAdapter.ViewHolder.O(itemView);
                }
            });
        }

        public static final ImageView J(View view) {
            return (ImageView) view.findViewById(R$id.iv_bg);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ImageView N(View view) {
            return (ImageView) view.findViewById(R$id.iv_icon);
        }

        public static final TextView O(View view) {
            return (TextView) view.findViewById(R$id.tv_name);
        }

        @NotNull
        public final ImageView K() {
            Object value = this.bgIv.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (ImageView) value;
        }

        @NotNull
        public final ImageView L() {
            Object value = this.iconIv.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (ImageView) value;
        }

        @NotNull
        public final TextView M() {
            Object value = this.nameTv.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (TextView) value;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridAdapter$a;", "", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/b;", "option", "", "d", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/b;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void d(@NotNull StyleGridData option);
    }

    public /* synthetic */ StyleGridAdapter(a aVar, StyleGridDiff styleGridDiff, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i & 2) != 0 ? new StyleGridDiff() : styleGridDiff);
    }

    public static final void w(StyleGridData styleGridData, StyleGridAdapter styleGridAdapter, ViewHolder viewHolder, View view) {
        if (styleGridData.getIsCurrent()) {
            return;
        }
        a aVar = styleGridAdapter.listener;
        Intrinsics.checkNotNull(styleGridData);
        aVar.d(styleGridData);
        styleGridData.e(true);
        viewHolder.K().setVisibility(0);
        styleGridAdapter.t(styleGridData);
    }

    @Override // androidx.recyclerview.widget.ListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getCurrentList().size();
    }

    public final void t(StyleGridData data) {
        List<StyleGridData> currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        int i = 0;
        for (Object obj : currentList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            StyleGridData styleGridData = (StyleGridData) obj;
            if (styleGridData.getIsCurrent() && !Intrinsics.areEqual(styleGridData.getId(), data.getId())) {
                styleGridData.e(false);
                notifyItemChanged(i, 0);
            }
            i = i2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull final ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final StyleGridData styleGridData = getCurrentList().get(position);
        holder.M().setText(styleGridData.getDisplayName());
        holder.L().setImageDrawable(styleGridData.getIcon());
        holder.K().setVisibility(styleGridData.getIsCurrent() ? 0 : 4);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.msl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StyleGridAdapter.w(styleGridData, this, holder, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull ViewHolder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, position, payloads);
        if (payloads.isEmpty()) {
            return;
        }
        StyleGridData styleGridData = getCurrentList().get(position);
        holder.M().setText(styleGridData.getDisplayName());
        holder.L().setImageDrawable(styleGridData.getIcon());
        holder.K().setVisibility(styleGridData.getIsCurrent() ? 0 : 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_style_grid, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleGridAdapter(@NotNull a listener, @NotNull StyleGridDiff diff) {
        super(diff);
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(diff, "diff");
        this.listener = listener;
    }
}
