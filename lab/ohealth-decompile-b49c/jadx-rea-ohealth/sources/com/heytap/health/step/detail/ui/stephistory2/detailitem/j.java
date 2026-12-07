package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/j;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView;", "Landroid/content/Context;", "mContext", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "mode", "<init>", "(Landroid/content/Context;Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;)V", "", "d", "()Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "context", "", "b", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroid/content/Context;)V", "Landroid/view/View;", "rootView", "Landroid/widget/LinearLayout;", "subViewRoot", "n", "(Landroid/view/View;Landroid/widget/LinearLayout;)V", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class j extends BaseItemView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull Context mContext, @NotNull BaseItemView.CARD_MODE mode) {
        super(mode);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mode, "mode");
        i(mContext);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView, com.oplus.aiunit.vision.hkc
    public int a() {
        return R$layout.step_todo_item;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView, com.oplus.aiunit.vision.hkc
    public void b(@Nullable RecyclerView.ViewHolder holder, int position, @Nullable Context context) {
        if (context == null) {
            context = jf8.a();
            Intrinsics.checkNotNullExpressionValue(context, "getAppContext(...)");
        }
        i(context);
        if ((holder != null ? holder.itemView : null) != null) {
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            View viewFindViewById = holder.itemView.findViewById(R$id.ll_todo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            n(itemView, (LinearLayout) viewFindViewById);
        }
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    @NotNull
    /* renamed from: d */
    public String getTitle() {
        return "";
    }

    public final void n(View rootView, LinearLayout subViewRoot) {
        ViewGroup.LayoutParams layoutParams = subViewRoot.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
        layoutParams2.setMarginStart(oth.a(getContext(), -18.0f));
        layoutParams2.setMarginEnd(oth.a(getContext(), -16.0f));
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = oth.a(getContext(), -12.0f);
        subViewRoot.setLayoutParams(layoutParams2);
    }
}
