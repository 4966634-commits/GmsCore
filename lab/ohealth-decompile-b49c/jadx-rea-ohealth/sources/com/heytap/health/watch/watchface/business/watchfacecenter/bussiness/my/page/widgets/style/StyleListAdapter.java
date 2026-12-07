package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleListAdapter;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002!\"B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u00142\n\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001a\u001a\u00020\u00142\n\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/c;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleListAdapter$ViewHolder;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleListAdapter$a;", "listener", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleListDiff;", "diff", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleListAdapter$a;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleListDiff;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "z", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleListAdapter$ViewHolder;", "getItemCount", "()I", "holder", "position", "", "v", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleListAdapter$ViewHolder;I)V", "", "", "payloads", "w", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleListAdapter$ViewHolder;ILjava/util/List;)V", "data", "u", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/c;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleListAdapter$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "ViewHolder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStyleListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleListAdapter.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleListAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n1878#2,3:73\n*S KotlinDebug\n*F\n+ 1 StyleListAdapter.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleListAdapter\n*L\n55#1:73,3\n*E\n"})
/* loaded from: classes2.dex */
public final class StyleListAdapter extends ListAdapter<StyleListData, ViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final a listener;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u000b\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleListAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleListAdapter;Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "K", "()Landroid/widget/TextView;", "nameTv", "Landroid/widget/RadioButton;", "j", "J", "()Landroid/widget/RadioButton;", "checkBox", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final Lazy nameTv;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Lazy checkBox;
        public final /* synthetic */ StyleListAdapter k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull StyleListAdapter styleListAdapter, final View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.k = styleListAdapter;
            this.nameTv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xsl
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StyleListAdapter.ViewHolder.L(itemView);
                }
            });
            this.checkBox = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ysl
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StyleListAdapter.ViewHolder.I(itemView);
                }
            });
        }

        public static final RadioButton I(View view) {
            return (RadioButton) view.findViewById(R$id.radio_button);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextView L(View view) {
            return (TextView) view.findViewById(R$id.tv_name);
        }

        @NotNull
        public final RadioButton J() {
            Object value = this.checkBox.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (RadioButton) value;
        }

        @NotNull
        public final TextView K() {
            Object value = this.nameTv.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (TextView) value;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleListAdapter$a;", "", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/c;", "option", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/c;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(@NotNull StyleListData option);
    }

    public /* synthetic */ StyleListAdapter(a aVar, StyleListDiff styleListDiff, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i & 2) != 0 ? new StyleListDiff() : styleListDiff);
    }

    public static final void x(ViewHolder viewHolder, View view) {
        if (viewHolder.J().isChecked()) {
            return;
        }
        viewHolder.J().setPressed(true);
        viewHolder.J().setChecked(true);
        viewHolder.J().setPressed(false);
    }

    public static final void y(StyleListAdapter styleListAdapter, StyleListData styleListData, CompoundButton btn, boolean z) {
        Intrinsics.checkNotNullParameter(btn, "btn");
        if (btn.isPressed()) {
            a aVar = styleListAdapter.listener;
            Intrinsics.checkNotNull(styleListData);
            aVar.a(styleListData);
            styleListData.d(true);
            styleListAdapter.u(styleListData);
        }
    }

    @Override // androidx.recyclerview.widget.ListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getCurrentList().size();
    }

    public final void u(StyleListData data) {
        List<StyleListData> currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        int i = 0;
        for (Object obj : currentList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            StyleListData styleListData = (StyleListData) obj;
            if (styleListData.getIsCurrent() && !Intrinsics.areEqual(styleListData.getId(), data.getId())) {
                styleListData.d(false);
                notifyItemChanged(i, 0);
            }
            i = i2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull final ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final StyleListData styleListData = getCurrentList().get(position);
        holder.K().setText(styleListData.getDisplayName());
        holder.J().setChecked(styleListData.getIsCurrent());
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.vsl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StyleListAdapter.x(holder, view);
            }
        });
        holder.J().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.wsl
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                StyleListAdapter.y(this.i, styleListData, compoundButton, z);
            }
        });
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
        StyleListData styleListData = getCurrentList().get(position);
        holder.K().setText(styleListData.getDisplayName());
        holder.J().setChecked(styleListData.getIsCurrent());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_style_list, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StyleListAdapter(@NotNull a listener, @NotNull StyleListDiff diff) {
        super(diff);
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(diff, "diff");
        this.listener = listener;
    }
}
