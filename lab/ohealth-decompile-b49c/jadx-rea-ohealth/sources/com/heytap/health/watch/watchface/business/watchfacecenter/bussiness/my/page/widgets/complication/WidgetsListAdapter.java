package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication.WidgetsListAdapter;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0007\u0018\u0000 #2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0006$%&'()B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00162\n\u0010\u0015\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001c\u001a\u00020\u00162\n\u0010\u0015\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006*"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter$ViewHolder;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter$b;", "listener", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListDiff;", "diff", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter$b;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListDiff;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "B", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter$ViewHolder;", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "holder", "", "w", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter$ViewHolder;I)V", "", "", "payloads", "x", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter$ViewHolder;ILjava/util/List;)V", "data", "v", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter$b;", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "ViewHolder", "ContentViewHolder", "TitleViewHolder", "GroupViewHolder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWidgetsListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetsListAdapter.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n1878#2,3:130\n*S KotlinDebug\n*F\n+ 1 WidgetsListAdapter.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter\n*L\n99#1:130,3\n*E\n"})
/* loaded from: classes2.dex */
public final class WidgetsListAdapter extends ListAdapter<ProviderApp, ViewHolder> {
    public static final int k = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final b listener;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter$ContentViewHolder;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter$ViewHolder;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter;Landroid/view/View;)V", "Landroid/widget/ImageView;", "j", "Lkotlin/Lazy;", "L", "()Landroid/widget/ImageView;", "iconIv", "Landroid/widget/TextView;", "k", "M", "()Landroid/widget/TextView;", "nameTv", "Landroid/widget/RadioButton;", CmcdData.STREAM_TYPE_LIVE, "K", "()Landroid/widget/RadioButton;", "checkBox", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ContentViewHolder extends ViewHolder {

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Lazy iconIv;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final Lazy nameTv;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final Lazy checkBox;
        public final /* synthetic */ WidgetsListAdapter m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentViewHolder(@NotNull WidgetsListAdapter widgetsListAdapter, final View itemView) {
            super(widgetsListAdapter, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.m = widgetsListAdapter;
            this.iconIv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rrp
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WidgetsListAdapter.ContentViewHolder.N(itemView);
                }
            });
            this.nameTv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.srp
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WidgetsListAdapter.ContentViewHolder.O(itemView);
                }
            });
            this.checkBox = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.trp
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WidgetsListAdapter.ContentViewHolder.J(itemView);
                }
            });
        }

        public static final RadioButton J(View view) {
            return (RadioButton) view.findViewById(R$id.radio_button);
        }

        public static final ImageView N(View view) {
            return (ImageView) view.findViewById(R$id.iv_icon);
        }

        public static final TextView O(View view) {
            return (TextView) view.findViewById(R$id.tv_name);
        }

        @NotNull
        public final RadioButton K() {
            Object value = this.checkBox.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (RadioButton) value;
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

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter$GroupViewHolder;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter$ViewHolder;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter;Landroid/view/View;)V", "Landroid/widget/TextView;", "j", "Lkotlin/Lazy;", "I", "()Landroid/widget/TextView;", "nameTv", "Landroid/widget/ImageView;", "k", "J", "()Landroid/widget/ImageView;", "rightIv", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class GroupViewHolder extends ViewHolder {

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Lazy nameTv;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final Lazy rightIv;
        public final /* synthetic */ WidgetsListAdapter l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GroupViewHolder(@NotNull WidgetsListAdapter widgetsListAdapter, final View itemView) {
            super(widgetsListAdapter, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.l = widgetsListAdapter;
            this.nameTv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.urp
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WidgetsListAdapter.GroupViewHolder.K(itemView);
                }
            });
            this.rightIv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vrp
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WidgetsListAdapter.GroupViewHolder.L(itemView);
                }
            });
        }

        public static final TextView K(View view) {
            return (TextView) view.findViewById(R$id.tv_name);
        }

        public static final ImageView L(View view) {
            return (ImageView) view.findViewById(R$id.iv_right);
        }

        @NotNull
        public final TextView I() {
            Object value = this.nameTv.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (TextView) value;
        }

        @NotNull
        public final ImageView J() {
            Object value = this.rightIv.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (ImageView) value;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter$TitleViewHolder;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter$ViewHolder;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter;Landroid/view/View;)V", "Landroid/widget/TextView;", "j", "Lkotlin/Lazy;", "H", "()Landroid/widget/TextView;", "nameTv", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TitleViewHolder extends ViewHolder {

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Lazy nameTv;
        public final /* synthetic */ WidgetsListAdapter k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TitleViewHolder(@NotNull WidgetsListAdapter widgetsListAdapter, final View itemView) {
            super(widgetsListAdapter, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.k = widgetsListAdapter;
            this.nameTv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wrp
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WidgetsListAdapter.TitleViewHolder.I(itemView);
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

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0096\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter;Landroid/view/View;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public class ViewHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ WidgetsListAdapter i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull WidgetsListAdapter widgetsListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.i = widgetsListAdapter;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter$b;", "", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;", "data", "", "e", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;)V", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void b(@NotNull ProviderApp data);

        void e(@NotNull ProviderApp data);
    }

    public /* synthetic */ WidgetsListAdapter(b bVar, WidgetsListDiff widgetsListDiff, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i & 2) != 0 ? new WidgetsListDiff() : widgetsListDiff);
    }

    public static final void A(WidgetsListAdapter widgetsListAdapter, ProviderApp providerApp, CompoundButton btn, boolean z) {
        Intrinsics.checkNotNullParameter(btn, "btn");
        if (btn.isPressed()) {
            b bVar = widgetsListAdapter.listener;
            Intrinsics.checkNotNull(providerApp);
            bVar.b(providerApp);
            providerApp.k(true);
            widgetsListAdapter.v(providerApp);
        }
    }

    public static final void y(ProviderApp providerApp, WidgetsListAdapter widgetsListAdapter, View view) {
        if (providerApp.getIsSelf() || providerApp.getIsExpand()) {
            return;
        }
        b bVar = widgetsListAdapter.listener;
        Intrinsics.checkNotNull(providerApp);
        bVar.e(providerApp);
    }

    public static final void z(ViewHolder viewHolder, View view) {
        ContentViewHolder contentViewHolder = (ContentViewHolder) viewHolder;
        if (contentViewHolder.K().isChecked()) {
            return;
        }
        contentViewHolder.K().setPressed(true);
        contentViewHolder.K().setChecked(true);
        contentViewHolder.K().setPressed(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_widgets_group, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new GroupViewHolder(this, viewInflate);
        }
        if (viewType != 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_widgets_content, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            return new ContentViewHolder(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_widgets_title, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "inflate(...)");
        return new TitleViewHolder(this, viewInflate3);
    }

    @Override // androidx.recyclerview.widget.ListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getCurrentList().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        ProviderApp providerApp = getCurrentList().get(position);
        if (providerApp.getIsGroup()) {
            return 0;
        }
        return providerApp.getIsTitle() ? 1 : 2;
    }

    public final void v(ProviderApp data) {
        List<ProviderApp> currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        int i = 0;
        for (Object obj : currentList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ProviderApp providerApp = (ProviderApp) obj;
            if (providerApp.getIsCurrent() && !Intrinsics.areEqual(providerApp.getProviderComponentName(), data.getProviderComponentName())) {
                providerApp.k(false);
                notifyItemChanged(i, 0);
            }
            i = i2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull final ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final ProviderApp providerApp = getCurrentList().get(position);
        if (holder instanceof GroupViewHolder) {
            GroupViewHolder groupViewHolder = (GroupViewHolder) holder;
            groupViewHolder.I().setText(providerApp.getAppName());
            groupViewHolder.J().setVisibility(providerApp.getIsSelf() ? 8 : 0);
            groupViewHolder.J().setRotation(providerApp.getIsExpand() ? 180.0f : 0.0f);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.orp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WidgetsListAdapter.y(providerApp, this, view);
                }
            });
            return;
        }
        if (holder instanceof TitleViewHolder) {
            ((TitleViewHolder) holder).H().setText(providerApp.getAppName());
            return;
        }
        if (holder instanceof ContentViewHolder) {
            ContentViewHolder contentViewHolder = (ContentViewHolder) holder;
            contentViewHolder.M().setText(providerApp.getProviderName());
            contentViewHolder.L().setImageDrawable(providerApp.getProviderIcon());
            contentViewHolder.K().setChecked(providerApp.getIsCurrent());
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.prp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WidgetsListAdapter.z(holder, view);
                }
            });
            contentViewHolder.K().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.oplus.aiunit.vision.qrp
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    WidgetsListAdapter.A(this.i, providerApp, compoundButton, z);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull ViewHolder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, position, payloads);
        if (payloads.isEmpty()) {
            return;
        }
        ProviderApp providerApp = getCurrentList().get(position);
        if (holder instanceof GroupViewHolder) {
            GroupViewHolder groupViewHolder = (GroupViewHolder) holder;
            groupViewHolder.I().setText(providerApp.getAppName());
            groupViewHolder.J().setVisibility(providerApp.getIsSelf() ? 8 : 0);
            groupViewHolder.J().setRotation(providerApp.getIsExpand() ? 180.0f : 0.0f);
            return;
        }
        if (holder instanceof TitleViewHolder) {
            ((TitleViewHolder) holder).H().setText(providerApp.getAppName());
        } else if (holder instanceof ContentViewHolder) {
            ContentViewHolder contentViewHolder = (ContentViewHolder) holder;
            contentViewHolder.M().setText(providerApp.getProviderName());
            contentViewHolder.L().setImageDrawable(providerApp.getProviderIcon());
            contentViewHolder.K().setChecked(providerApp.getIsCurrent());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetsListAdapter(@NotNull b listener, @NotNull WidgetsListDiff diff) {
        super(diff);
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(diff, "diff");
        this.listener = listener;
    }
}
