package com.heytap.health.wallet.entrance.ui.fragment;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.wallet.entrance.ui.fragment.DoorCardFailResultFragment;
import com.oplus.aiunit.vision.CreateCardError;
import com.oppo.lib.common.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003J\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0003R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/heytap/health/wallet/entrance/ui/fragment/DoorCardFailResultFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "h0", "()I", "Landroid/view/View;", "v", "", "initView", "(Landroid/view/View;)V", "initData", "Lcom/oplus/aiunit/vision/za4;", "data", "n0", "(Lcom/oplus/aiunit/vision/za4;)V", "onDestroyView", "Landroid/widget/TextView;", "n", "Landroid/widget/TextView;", "mTitleTextView", "o", "mSubtitleTextView", "Lcom/coui/appcompat/button/COUIButton;", TtmlNode.TAG_P, "Lcom/coui/appcompat/button/COUIButton;", "mRetryBtn", "Landroid/widget/RelativeLayout;", "q", "Landroid/widget/RelativeLayout;", "rnRoot", "r", "I", "unSupport", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DoorCardFailResultFragment extends BaseFragment {

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public TextView mTitleTextView;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public TextView mSubtitleTextView;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public COUIButton mRetryBtn;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout rnRoot;

    /* renamed from: r, reason: from kotlin metadata */
    public final int unSupport = 10001;

    public static final void m0(DoorCardFailResultFragment doorCardFailResultFragment, View view) {
        doorCardFailResultFragment.requireActivity().onBackPressed();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R.layout.fragment_door_card_open_result;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View v) {
        this.mTitleTextView = v != null ? (TextView) v.findViewById(R.id.tvOpenResultTitle) : null;
        this.mSubtitleTextView = v != null ? (TextView) v.findViewById(R.id.tv_reason) : null;
        COUIButton cOUIButton = v != null ? (COUIButton) v.findViewById(R.id.btnRetry) : null;
        this.mRetryBtn = cOUIButton;
        if (cOUIButton != null) {
            cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hh6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DoorCardFailResultFragment.m0(this.i, view);
                }
            });
        }
        this.rnRoot = v != null ? (RelativeLayout) v.findViewById(R.id.rnRoot) : null;
    }

    public final void n0(@NotNull CreateCardError data) {
        Intrinsics.checkNotNullParameter(data, "data");
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setText(data.getTitle());
        }
        TextView textView2 = this.mSubtitleTextView;
        if (textView2 != null) {
            textView2.setText(data.getSubtitle());
        }
        COUIButton cOUIButton = this.mRetryBtn;
        if (cOUIButton != null) {
            cOUIButton.setVisibility(0);
        }
        if (data.getErrorCode() == this.unSupport) {
            COUIButton cOUIButton2 = this.mRetryBtn;
            if (cOUIButton2 != null) {
                cOUIButton2.setText(R.string.entrance_tunning_fail_back);
                return;
            }
            return;
        }
        COUIButton cOUIButton3 = this.mRetryBtn;
        if (cOUIButton3 != null) {
            cOUIButton3.setText(R.string.wallet_retry);
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }
}
