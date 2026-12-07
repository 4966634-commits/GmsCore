package com.heytap.health.wallet.entrance.ui.fragment;

import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.heytap.health.base.base.BaseFragment;
import com.oplus.aiunit.vision.dd0;
import com.oplus.aiunit.vision.y1b;
import com.oplus.aiunit.vision.ze0;
import com.oppo.lib.common.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u0003R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/wallet/entrance/ui/fragment/DoorCardIdentiFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "h0", "()I", "Landroid/view/View;", "v", "", "initView", "(Landroid/view/View;)V", "initData", "onDestroyView", "", "n", "Ljava/lang/String;", "TAG", "Lcom/airbnb/lottie/LottieAnimationView;", "o", "Lcom/airbnb/lottie/LottieAnimationView;", "identifyingAnim", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DoorCardIdentiFragment extends BaseFragment {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "DoorCardIdentiFragment";

    /* renamed from: o, reason: from kotlin metadata */
    public LottieAnimationView identifyingAnim;

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getLayout() {
        return R.layout.fragment_door_card_identify;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View v) {
        LottieAnimationView lottieAnimationView = null;
        LottieAnimationView lottieAnimationView2 = v != null ? (LottieAnimationView) v.findViewById(R.id.identifyingAnim) : null;
        Intrinsics.checkNotNull(lottieAnimationView2);
        this.identifyingAnim = lottieAnimationView2;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("identifyingAnim");
        } else {
            lottieAnimationView = lottieAnimationView2;
        }
        dd0.a(lottieAnimationView);
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        LottieAnimationView lottieAnimationView = this.identifyingAnim;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("identifyingAnim");
            lottieAnimationView = null;
        }
        ze0.a(lottieAnimationView);
        y1b.e(this.TAG, "onDestroyView");
    }
}
