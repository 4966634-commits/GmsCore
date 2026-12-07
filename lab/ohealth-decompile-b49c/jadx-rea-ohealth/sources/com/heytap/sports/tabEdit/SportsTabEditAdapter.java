package com.heytap.sports.tabEdit;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.tabEdit.SportsTabEditAdapter;
import com.oplus.aiunit.vision.f2b;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005+,-./B%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u00020\u00162\n\u0010\u0015\u001a\u00060\u001bR\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020$8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u00060"}, d2 = {"Lcom/heytap/sports/tabEdit/SportsTabEditAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$b;", "items", "Landroid/content/Context;", "mContext", "Lcom/heytap/sports/tabEdit/SportsTabEditViewModel;", "mSportsTabEditViewModel", "<init>", "(Ljava/util/List;Landroid/content/Context;Lcom/heytap/sports/tabEdit/SportsTabEditViewModel;)V", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$CardSportsViewsHolder;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$CardSportsViewsHolder;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "j", "Landroid/content/Context;", "k", "Lcom/heytap/sports/tabEdit/SportsTabEditViewModel;", "Landroidx/recyclerview/widget/ItemTouchHelper;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/Lazy;", "x", "()Landroidx/recyclerview/widget/ItemTouchHelper;", "helper", CmcdData.OBJECT_TYPE_MANIFEST, "CardHeaderViewHolder", "CardSportsViewsHolder", "OneLineTextViewHolder", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportsTabEditAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int n = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<b> items;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Context mContext;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final SportsTabEditViewModel mSportsTabEditViewModel;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy helper;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$CardHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/sports/tabEdit/SportsTabEditAdapter;Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "G", "()Landroid/widget/TextView;", "textView", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class CardHeaderViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final TextView textView;
        public final /* synthetic */ SportsTabEditAdapter j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CardHeaderViewHolder(@NotNull SportsTabEditAdapter sportsTabEditAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.j = sportsTabEditAdapter;
            View viewFindViewById = itemView.findViewById(R$id.header_box);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.textView = (TextView) viewFindViewById;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final TextView getTextView() {
            return this.textView;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$CardSportsViewsHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/sports/tabEdit/SportsTabEditAdapter;Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "I", "()Landroid/widget/TextView;", "textView", "Landroid/widget/ImageView;", "j", "Landroid/widget/ImageView;", "G", "()Landroid/widget/ImageView;", "imageView", "k", "Landroid/view/View;", "H", "()Landroid/view/View;", "textDividerLine", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class CardSportsViewsHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final TextView textView;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final ImageView imageView;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final View textDividerLine;
        public final /* synthetic */ SportsTabEditAdapter l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CardSportsViewsHolder(@NotNull SportsTabEditAdapter sportsTabEditAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.l = sportsTabEditAdapter;
            View viewFindViewById = itemView.findViewById(R$id.running_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.textView = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.sports_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.imageView = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.running_text_divider_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.textDividerLine = viewFindViewById3;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final ImageView getImageView() {
            return this.imageView;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final View getTextDividerLine() {
            return this.textDividerLine;
        }

        @NotNull
        /* renamed from: I, reason: from getter */
        public final TextView getTextView() {
            return this.textView;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$OneLineTextViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/heytap/sports/tabEdit/SportsTabEditAdapter;Landroid/view/View;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class OneLineTextViewHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ SportsTabEditAdapter i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OneLineTextViewHolder(@NotNull SportsTabEditAdapter sportsTabEditAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.i = sportsTabEditAdapter;
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0017\u0018\u0000 \t2\u00020\u0001:\u0004\u0006\t\n\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$b;", "", "", "type", "<init>", "(I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", "b", "d", "c", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class b {

        /* renamed from: a, reason: from kotlin metadata */
        public final int type;

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$b$a;", "Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$b;", "", "data", "<init>", "(I)V", "c", "I", "b", "()I", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends b {

            /* renamed from: c, reason: from kotlin metadata */
            public final int data;

            public a(int i) {
                super(0);
                this.data = i;
            }

            /* renamed from: b, reason: from getter */
            public final int getData() {
                return this.data;
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$b$b;", "Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$b;", "", "name", "image", "<init>", "(II)V", "c", "I", "()I", "d", "b", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.sports.tabEdit.SportsTabEditAdapter$b$b, reason: collision with other inner class name */
        public static final class C0494b extends b {

            /* renamed from: c, reason: from kotlin metadata */
            public final int name;

            /* renamed from: d, reason: from kotlin metadata */
            public final int image;

            public C0494b(int i, int i2) {
                super(1);
                this.name = i;
                this.image = i2;
            }

            /* renamed from: b, reason: from getter */
            public final int getImage() {
                return this.image;
            }

            /* renamed from: c, reason: from getter */
            public final int getName() {
                return this.name;
            }
        }

        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$b$d;", "Lcom/heytap/sports/tabEdit/SportsTabEditAdapter$b;", "<init>", "()V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class d extends b {
            public d() {
                super(2);
            }
        }

        public b(int i) {
            this.type = i;
        }

        /* renamed from: a, reason: from getter */
        public final int getType() {
            return this.type;
        }
    }

    public SportsTabEditAdapter(@NotNull List<b> items, @NotNull Context mContext, @NotNull SportsTabEditViewModel mSportsTabEditViewModel) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mSportsTabEditViewModel, "mSportsTabEditViewModel");
        this.items = items;
        this.mContext = mContext;
        this.mSportsTabEditViewModel = mSportsTabEditViewModel;
        this.helper = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.a3l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportsTabEditAdapter.y(this.i);
            }
        });
    }

    public static final ItemTouchHelper y(final SportsTabEditAdapter sportsTabEditAdapter) {
        return new ItemTouchHelper(new ItemTouchHelper.Callback() { // from class: com.heytap.sports.tabEdit.SportsTabEditAdapter$helper$2$1
            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                return ItemTouchHelper.Callback.makeMovementFlags(3, 0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean isLongPressDragEnabled() {
                return false;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder from, RecyclerView.ViewHolder to) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                f2b.c("SportsEntranceAdapter", "onMove started!");
                int absoluteAdapterPosition = to.getAbsoluteAdapterPosition();
                if (absoluteAdapterPosition <= 1) {
                    return false;
                }
                int absoluteAdapterPosition2 = from.getAbsoluteAdapterPosition();
                Collections.swap(this.a.items, absoluteAdapterPosition2, absoluteAdapterPosition);
                this.a.mSportsTabEditViewModel.M(absoluteAdapterPosition2, absoluteAdapterPosition);
                this.a.notifyItemMoved(absoluteAdapterPosition2, absoluteAdapterPosition);
                HashSet hashSet = new HashSet(6);
                for (int i = -1; i < 2; i++) {
                    hashSet.add(Integer.valueOf(absoluteAdapterPosition2 + i));
                    hashSet.add(Integer.valueOf(absoluteAdapterPosition + i));
                }
                SportsTabEditAdapter sportsTabEditAdapter2 = this.a;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    f2b.c("SportsEntranceAdapter", "move updateUI:" + iIntValue);
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iIntValue);
                    SportsTabEditAdapter.CardSportsViewsHolder cardSportsViewsHolder = viewHolderFindViewHolderForAdapterPosition instanceof SportsTabEditAdapter.CardSportsViewsHolder ? (SportsTabEditAdapter.CardSportsViewsHolder) viewHolderFindViewHolderForAdapterPosition : null;
                    if (cardSportsViewsHolder != null) {
                        f2b.c("SportsEntranceAdapter", "move updateUI:" + ((Object) cardSportsViewsHolder.getTextView().getText()));
                        sportsTabEditAdapter2.A(cardSportsViewsHolder, iIntValue);
                    }
                }
                return true;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }
        });
    }

    public static final boolean z(RecyclerView.ViewHolder viewHolder, SportsTabEditAdapter sportsTabEditAdapter, View view) {
        if (!(viewHolder instanceof CardSportsViewsHolder)) {
            return false;
        }
        sportsTabEditAdapter.x().startDrag(viewHolder);
        return true;
    }

    public final void A(CardSportsViewsHolder holder, int position) {
        b bVar;
        b bVar2 = this.items.get(position);
        Intrinsics.checkNotNull(bVar2, "null cannot be cast to non-null type com.heytap.sports.tabEdit.SportsTabEditAdapter.MyCard.CardSports");
        b.C0494b c0494b = (b.C0494b) bVar2;
        int i = position - 1;
        b bVar3 = (b) CollectionsKt.getOrNull(this.items, i);
        if (bVar3 != null && bVar3.getType() == c0494b.getType() && (bVar = (b) CollectionsKt.getOrNull(this.items, position + 1)) != null && bVar.getType() == c0494b.getType()) {
            holder.itemView.setBackgroundResource(R$drawable.sports_entrance_item_no_round_bg);
            holder.getTextDividerLine().setVisibility(0);
            return;
        }
        b bVar4 = (b) CollectionsKt.getOrNull(this.items, i);
        if (bVar4 != null && bVar4.getType() == c0494b.getType()) {
            holder.itemView.setBackgroundResource(R$drawable.sports_entrance_item_down_round_bg);
            holder.getTextDividerLine().setVisibility(8);
            return;
        }
        b bVar5 = (b) CollectionsKt.getOrNull(this.items, position + 1);
        if (bVar5 == null || bVar5.getType() != c0494b.getType()) {
            holder.itemView.setBackgroundResource(R$drawable.sports_entrance_item_bg);
            holder.getTextDividerLine().setVisibility(8);
        } else {
            holder.itemView.setBackgroundResource(R$drawable.sports_entrance_item_up_round_bg);
            holder.getTextDividerLine().setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getJ() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.items.get(position).getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull final RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        f2b.c("SportsEntranceAdapter", "onBindViewHolder(" + position + ")");
        if (holder instanceof CardHeaderViewHolder) {
            b bVar = this.items.get(position);
            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.heytap.sports.tabEdit.SportsTabEditAdapter.MyCard.CardHeader");
            if (((b.a) bVar).getData() == 0) {
                ((CardHeaderViewHolder) holder).getTextView().setText(this.mContext.getString(R$string.sports_tab_edit_hint_display));
            } else {
                ((CardHeaderViewHolder) holder).getTextView().setText(this.mContext.getString(R$string.sports_tab_edit_hint_hide));
            }
        } else if (holder instanceof CardSportsViewsHolder) {
            b bVar2 = this.items.get(position);
            Intrinsics.checkNotNull(bVar2, "null cannot be cast to non-null type com.heytap.sports.tabEdit.SportsTabEditAdapter.MyCard.CardSports");
            b.C0494b c0494b = (b.C0494b) bVar2;
            CardSportsViewsHolder cardSportsViewsHolder = (CardSportsViewsHolder) holder;
            cardSportsViewsHolder.getTextView().setText(c0494b.getName());
            ImageView imageView = cardSportsViewsHolder.getImageView();
            Drawable drawable = AppCompatResources.getDrawable(imageView.getContext(), c0494b.getImage());
            imageView.setImageTintList(drawable instanceof VectorDrawable ? AppCompatResources.getColorStateList(imageView.getContext(), R$color.sports_color_black) : null);
            imageView.setImageDrawable(drawable);
            A(cardSportsViewsHolder, position);
        }
        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.z2l
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return SportsTabEditAdapter.z(holder, this, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.sports_entrance_item_header, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new CardHeaderViewHolder(this, viewInflate);
        }
        if (viewType == 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.sports_entrance_item, parent, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new CardSportsViewsHolder(this, viewInflate2);
        }
        if (viewType != 2) {
            throw new IllegalArgumentException("Invalid card type");
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R$layout.sports_entrance_one_line_text, parent, false);
        Intrinsics.checkNotNull(viewInflate3);
        return new OneLineTextViewHolder(this, viewInflate3);
    }

    @NotNull
    public final ItemTouchHelper x() {
        return (ItemTouchHelper) this.helper.getValue();
    }
}
