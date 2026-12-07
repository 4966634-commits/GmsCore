package com.heytap.health.wallet.entrance.ui.fragment;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.airbnb.lottie.LottieAnimationView;
import com.heytap.health.base.base.BaseFragment;
import com.oplus.aiunit.vision.dd0;
import com.oplus.aiunit.vision.y1b;
import com.oplus.aiunit.vision.ze0;
import com.oppo.lib.common.R;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u0003R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/wallet/entrance/ui/fragment/DoorCardIssueFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "h0", "()I", "Landroid/view/View;", "v", "", "initView", "(Landroid/view/View;)V", "initData", "onDestroyView", "l0", "", "n", "Ljava/lang/String;", "TAG", "Lcom/airbnb/lottie/LottieAnimationView;", "o", "Lcom/airbnb/lottie/LottieAnimationView;", "mIssueLottie", "Landroid/widget/TextView;", TtmlNode.TAG_P, "Landroid/widget/TextView;", "mIssueTitle", "Landroid/widget/RelativeLayout;", "q", "Landroid/widget/RelativeLayout;", "rnRoot", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DoorCardIssueFragment extends BaseFragment {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "DoorCardIssueFragment";

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public LottieAnimationView mIssueLottie;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public TextView mIssueTitle;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout rnRoot;

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getLayout() {
        return R.layout.fragment_door_card_issue;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View v) {
        this.mIssueLottie = v != null ? (LottieAnimationView) v.findViewById(R.id.openCardAnim) : null;
        this.mIssueTitle = v != null ? (TextView) v.findViewById(R.id.tv_title) : null;
        this.rnRoot = v != null ? (RelativeLayout) v.findViewById(R.id.rnRoot) : null;
        l0();
    }

    public final void l0() {
        dd0.a(this.mIssueLottie);
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        y1b.e(this.TAG, "onDestroyView");
        ze0.a(this.mIssueLottie);
    }
}
