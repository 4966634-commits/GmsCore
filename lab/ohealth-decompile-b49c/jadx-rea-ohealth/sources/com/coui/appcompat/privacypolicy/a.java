package com.coui.appcompat.privacypolicy;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.ViewGroupKt;
import com.support.privacypolicy.R$dimen;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\t\u001a\u00020\b*\u00020\u00012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\f\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\r\"\u0018\u0010\u0010\u001a\u00020\u0006*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0013\u001a\u00020\u0006*\u0004\u0018\u00010\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroid/view/ViewGroup;", "Landroid/view/View;", "child", "", "g", "(Landroid/view/ViewGroup;Landroid/view/View;)V", "", "dimRes", "Landroid/widget/LinearLayout$LayoutParams;", "e", "(Landroid/view/View;Ljava/lang/Integer;)Landroid/widget/LinearLayout$LayoutParams;", "resId", "b", "(Landroid/view/View;I)I", "c", "(Landroid/view/View;)I", "intTag", "d", "(Landroid/view/ViewGroup;)I", "lastIntTag", "coui-support-privacypolicy_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCOUIPrivacyPolicyView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUIPrivacyPolicyView.kt\ncom/coui/appcompat/privacypolicy/COUIPrivacyPolicyViewKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,338:1\n1#2:339\n169#3,2:340\n169#3,2:342\n*S KotlinDebug\n*F\n+ 1 COUIPrivacyPolicyView.kt\ncom/coui/appcompat/privacypolicy/COUIPrivacyPolicyViewKt\n*L\n276#1:340,2\n305#1:342,2\n*E\n"})
/* loaded from: classes9.dex */
public final class a {
    public static final int b(View view, int i) {
        return view.getContext().getResources().getDimensionPixelSize(i);
    }

    public static final int c(View view) {
        Object tag = view.getTag();
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public static final int d(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() == 0) {
            return -1;
        }
        return c(ViewGroupKt.get(viewGroup, viewGroup.getChildCount() - 1));
    }

    public static final LinearLayout.LayoutParams e(View view, Integer num) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = num != null ? Integer.valueOf(b(view, num.intValue())).intValue() : 0;
        return layoutParams;
    }

    public static /* synthetic */ LinearLayout.LayoutParams f(View view, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        return e(view, num);
    }

    public static final void g(ViewGroup viewGroup, View view) {
        view.setLayoutParams(viewGroup.getChildCount() == 0 ? f(viewGroup, null, 1, null) : c(view) == 2 ? e(viewGroup, Integer.valueOf(R$dimen.coui_component_privacy_policy_small_title_margin_top)) : ((c(view) != 3 || viewGroup.getChildCount() <= 0) && d(viewGroup) != 3) ? e(viewGroup, Integer.valueOf(R$dimen.coui_component_privacy_policy_body_margin_top)) : e(viewGroup, Integer.valueOf(R$dimen.coui_component_privacy_policy_table_margin_vertical)));
    }
}
