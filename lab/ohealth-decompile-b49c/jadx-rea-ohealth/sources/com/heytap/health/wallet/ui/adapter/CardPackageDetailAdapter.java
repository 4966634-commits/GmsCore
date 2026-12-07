package com.heytap.health.wallet.ui.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.wallet.model.response.PayCardInfo;
import com.heytap.health.wallet.ui.adapter.CardPackageDetailAdapter;
import com.heytap.health.wallet.widget.CircleNetworkImageView;
import com.oplus.aiunit.vision.au2;
import com.oplus.aiunit.vision.du2;
import com.oplus.aiunit.vision.ou2;
import com.oppo.lib.common.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002,-B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\t2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0016¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/heytap/health/wallet/ui/adapter/CardPackageDetailAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/content/Context;", "mContext", "<init>", "(Landroid/content/Context;)V", "", "cardListType", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "position", "getItemViewType", "(I)I", "holder", "", "", "payloads", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/util/List;)V", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "Lcom/heytap/health/wallet/model/response/PayCardInfo;", "mList", "w", "(Ljava/util/List;)V", "payCardInfo", "x", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Lcom/heytap/health/wallet/model/response/PayCardInfo;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "j", "Ljava/util/List;", "cardInfoRspVos", "k", "Ljava/lang/String;", "TitleViewHolder", "DoorCardViewHolder", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CardPackageDetailAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context mContext;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public List<PayCardInfo> cardInfoRspVos;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public String cardListType;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010-\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0010\u001a\u0004\b+\u0010\u0012\"\u0004\b,\u0010\u0014¨\u0006."}, d2 = {"Lcom/heytap/health/wallet/ui/adapter/CardPackageDetailAdapter$DoorCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/heytap/health/wallet/widget/CircleNetworkImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/wallet/widget/CircleNetworkImageView;", "H", "()Lcom/heytap/health/wallet/widget/CircleNetworkImageView;", "setIvDetailImg", "(Lcom/heytap/health/wallet/widget/CircleNetworkImageView;)V", "ivDetailImg", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "L", "()Landroid/widget/TextView;", "setTvDescriptionTop", "(Landroid/widget/TextView;)V", "tvDescriptionTop", "k", "J", "setTvDescriptionCenter", "tvDescriptionCenter", "Landroid/widget/Button;", CmcdData.STREAM_TYPE_LIVE, "Landroid/widget/Button;", "G", "()Landroid/widget/Button;", "setCbBottom", "(Landroid/widget/Button;)V", "cbBottom", "Landroid/widget/RelativeLayout;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/widget/RelativeLayout;", "I", "()Landroid/widget/RelativeLayout;", "setRlDetailRoot", "(Landroid/widget/RelativeLayout;)V", "rlDetailRoot", "n", "K", "setTvDescriptionRight", "tvDescriptionRight", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DoorCardViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public CircleNetworkImageView ivDetailImg;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public TextView tvDescriptionTop;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public TextView tvDescriptionCenter;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public Button cbBottom;

        /* renamed from: m, reason: from kotlin metadata */
        @NotNull
        public RelativeLayout rlDetailRoot;

        /* renamed from: n, reason: from kotlin metadata */
        @NotNull
        public TextView tvDescriptionRight;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DoorCardViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R.id.ivDetailImg);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivDetailImg = (CircleNetworkImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.tvDescriptionTop);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvDescriptionTop = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.tvDescriptionCenter);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvDescriptionCenter = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R.id.tvBottomBtn);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.cbBottom = (Button) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R.id.rlDetailRoot);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.rlDetailRoot = (RelativeLayout) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R.id.tvDescriptionRight);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.tvDescriptionRight = (TextView) viewFindViewById6;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final Button getCbBottom() {
            return this.cbBottom;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final CircleNetworkImageView getIvDetailImg() {
            return this.ivDetailImg;
        }

        @NotNull
        /* renamed from: I, reason: from getter */
        public final RelativeLayout getRlDetailRoot() {
            return this.rlDetailRoot;
        }

        @NotNull
        /* renamed from: J, reason: from getter */
        public final TextView getTvDescriptionCenter() {
            return this.tvDescriptionCenter;
        }

        @NotNull
        /* renamed from: K, reason: from getter */
        public final TextView getTvDescriptionRight() {
            return this.tvDescriptionRight;
        }

        @NotNull
        /* renamed from: L, reason: from getter */
        public final TextView getTvDescriptionTop() {
            return this.tvDescriptionTop;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/wallet/ui/adapter/CardPackageDetailAdapter$TitleViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "H", "()Landroid/widget/TextView;", "setTvTitle", "(Landroid/widget/TextView;)V", "tvTitle", "Landroid/widget/ImageView;", "j", "Landroid/widget/ImageView;", "G", "()Landroid/widget/ImageView;", "setIvAddCard", "(Landroid/widget/ImageView;)V", "ivAddCard", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TitleViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public TextView tvTitle;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public ImageView ivAddCard;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TitleViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R.id.tvTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.ivAddCard);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.ivAddCard = (ImageView) viewFindViewById2;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final ImageView getIvAddCard() {
            return this.ivAddCard;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final TextView getTvTitle() {
            return this.tvTitle;
        }
    }

    public CardPackageDetailAdapter(@NotNull Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.cardInfoRspVos = new ArrayList();
        this.cardListType = "";
    }

    public static final void v(ou2 ou2Var, CardPackageDetailAdapter cardPackageDetailAdapter, View view) {
        ou2Var.b(cardPackageDetailAdapter.cardInfoRspVos);
    }

    public static final void y(du2 du2Var, View view) {
        du2Var.c();
    }

    public static final void z(du2 du2Var, View view) {
        du2Var.i();
    }

    public final void A(@NotNull String cardListType) {
        Intrinsics.checkNotNullParameter(cardListType, "cardListType");
        this.cardListType = cardListType;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<PayCardInfo> list = this.cardInfoRspVos;
        Intrinsics.checkNotNull(list);
        return list.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return (position != 0 && TextUtils.equals("3", this.cardListType)) ? 3 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, position);
        } else if (getItemViewType(position) != 0) {
            Object obj = payloads.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.heytap.health.wallet.model.response.PayCardInfo");
            x(holder, (PayCardInfo) obj);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.item_card_package_title, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new TitleViewHolder(viewInflate);
        }
        if (viewType != 3) {
            View viewInflate2 = LayoutInflater.from(this.mContext).inflate(R.layout.item_card_package_detail_door, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            return new DoorCardViewHolder(viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(this.mContext).inflate(R.layout.item_card_package_detail_door, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "inflate(...)");
        return new DoorCardViewHolder(viewInflate3);
    }

    public final void w(@Nullable List<PayCardInfo> mList) {
        final ArrayList arrayList = new ArrayList(mList);
        final List<PayCardInfo> list = this.cardInfoRspVos;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: com.heytap.health.wallet.ui.adapter.CardPackageDetailAdapter$onCardPackageChanged$diffResult$1
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
                if (oldItemPosition == 0 || newItemPosition == 0) {
                    return false;
                }
                List<PayCardInfo> list2 = list;
                Intrinsics.checkNotNull(list2);
                return Intrinsics.areEqual(list2.get(oldItemPosition - 1), arrayList.get(newItemPosition - 1));
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
                if (oldItemPosition == 0 || newItemPosition == 0) {
                    return false;
                }
                List<PayCardInfo> list2 = list;
                Intrinsics.checkNotNull(list2);
                return Intrinsics.areEqual(list2.get(oldItemPosition - 1).getClass(), arrayList.get(newItemPosition - 1).getClass());
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public Object getChangePayload(int oldItemPosition, int newItemPosition) {
                return arrayList.get(newItemPosition - 1);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public int getNewListSize() {
                return arrayList.size() + 1;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public int getOldListSize() {
                List<PayCardInfo> list2 = list;
                Intrinsics.checkNotNull(list2);
                return list2.size() + 1;
            }
        }, true);
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        this.cardInfoRspVos = new ArrayList(arrayList);
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }

    public final void x(RecyclerView.ViewHolder holder, PayCardInfo payCardInfo) {
        final du2 du2VarA;
        if (!(holder instanceof DoorCardViewHolder) || payCardInfo == null || (du2VarA = au2.a(this.mContext, this.cardListType, payCardInfo, this.cardInfoRspVos)) == null) {
            return;
        }
        DoorCardViewHolder doorCardViewHolder = (DoorCardViewHolder) holder;
        doorCardViewHolder.getIvDetailImg().setImageResource(R.drawable.wallet_accesscard_face_default);
        doorCardViewHolder.getTvDescriptionTop().setText(du2VarA.a());
        doorCardViewHolder.getTvDescriptionCenter().setText(du2VarA.b());
        doorCardViewHolder.getCbBottom().setText(du2VarA.e());
        doorCardViewHolder.getCbBottom().setVisibility(du2VarA.h());
        doorCardViewHolder.getCbBottom().setBackgroundResource(du2VarA.f());
        doorCardViewHolder.getCbBottom().setTextColor(du2VarA.g());
        doorCardViewHolder.getTvDescriptionRight().setText(du2VarA.d());
        doorCardViewHolder.getTvDescriptionRight().setVisibility(TextUtils.isEmpty(du2VarA.d()) ? 8 : 0);
        doorCardViewHolder.getCbBottom().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.uw2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CardPackageDetailAdapter.y(du2VarA, view);
            }
        });
        doorCardViewHolder.getRlDetailRoot().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.vw2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CardPackageDetailAdapter.z(du2VarA, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<PayCardInfo> list = this.cardInfoRspVos;
        if (list != null) {
            if (holder instanceof TitleViewHolder) {
                final ou2 ou2VarB = au2.b(this.mContext, this.cardListType, list);
                if (ou2VarB != null) {
                    TitleViewHolder titleViewHolder = (TitleViewHolder) holder;
                    titleViewHolder.getTvTitle().setText(ou2VarB.getTitle());
                    titleViewHolder.getIvAddCard().setVisibility(ou2VarB.a());
                    titleViewHolder.getIvAddCard().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ww2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            CardPackageDetailAdapter.v(ou2VarB, this, view);
                        }
                    });
                    return;
                }
                return;
            }
            Intrinsics.checkNotNull(list);
            x(holder, list.get(position - 1));
        }
    }
}
