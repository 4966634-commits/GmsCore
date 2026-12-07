package com.heytap.health.watchpair.parentalcontrol.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.watchpair.parentalcontrol.OobeParentalControlActivity;
import com.oplus.aiunit.vision.ParentalControlsItemBean;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watchpair/parentalcontrol/fragment/OobeParentalControlFragment;", "Lcom/heytap/health/watchpair/parentalcontrol/fragment/BaseParentalControlPreferenceFragment;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/oplus/aiunit/vision/k8e;", "itemBean", "Lcom/coui/appcompat/preference/COUISwitchLoadingPreference;", "itemPreference", "", "isCheck", "i0", "(Lcom/oplus/aiunit/vision/k8e;Lcom/coui/appcompat/preference/COUISwitchLoadingPreference;Z)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOobeParentalControlFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OobeParentalControlFragment.kt\ncom/heytap/health/watchpair/parentalcontrol/fragment/OobeParentalControlFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,45:1\n157#2,8:46\n*S KotlinDebug\n*F\n+ 1 OobeParentalControlFragment.kt\ncom/heytap/health/watchpair/parentalcontrol/fragment/OobeParentalControlFragment\n*L\n29#1:46,8\n*E\n"})
/* loaded from: classes2.dex */
public final class OobeParentalControlFragment extends BaseParentalControlPreferenceFragment {
    @Override // com.heytap.health.watchpair.parentalcontrol.fragment.BaseParentalControlPreferenceFragment
    public void i0(@NotNull ParentalControlsItemBean itemBean, @NotNull COUISwitchLoadingPreference itemPreference, boolean isCheck) {
        Intrinsics.checkNotNullParameter(itemBean, "itemBean");
        Intrinsics.checkNotNullParameter(itemPreference, "itemPreference");
        super.i0(itemBean, itemPreference, isCheck);
        itemPreference.j();
        itemPreference.setChecked(isCheck);
        itemBean.g(isCheck);
    }

    @Override // com.heytap.health.watchpair.parentalcontrol.fragment.BaseParentalControlPreferenceFragment, com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (getActivity() instanceof OobeParentalControlActivity) {
            RecyclerView listView = getListView();
            Intrinsics.checkNotNullExpressionValue(listView, "getListView(...)");
            listView.setPadding(listView.getPaddingLeft(), listView.getPaddingTop(), listView.getPaddingRight(), w0h.b(16.0f));
            getListView().setClipToPadding(true);
        }
        p0();
    }
}
