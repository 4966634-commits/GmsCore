package com.heytap.health.data_migration.ui.fragments;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.heytap.health.account.IAccount;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.data_migration.R$id;
import com.heytap.health.data_migration.R$layout;
import com.heytap.health.data_migration.R$string;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lz5;
import com.oplus.aiunit.vision.n56;
import com.platform.account.webview.constant.Constants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\nR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/data_migration/ui/fragments/ReceiveNoLoginFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "l0", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "onPause", "initData", "", "h0", "()I", "", Constants.PRODUCT, "m0", "(Ljava/lang/String;)V", "v", "onClick", "n", "Ljava/lang/String;", "mAccountName", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReceiveNoLoginFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReceiveNoLoginFragment.kt\ncom/heytap/health/data_migration/ui/fragments/ReceiveNoLoginFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
/* loaded from: classes10.dex */
public final class ReceiveNoLoginFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public String mAccountName;

    private final void l0() {
        String str;
        String string;
        View view = this.j;
        if (view != null) {
            FragmentActivity activity = getActivity();
            if (activity == null || (string = activity.getString(R$string.data_receive_nologin)) == null) {
                str = null;
            } else {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                str = String.format(string, Arrays.copyOf(new Object[]{this.mAccountName}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            }
            ((TextView) view.findViewById(R$id.tips)).setText(str);
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.fragment_receive_nologin;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        l0();
        g0(R$id.login_button).setOnClickListener(this);
    }

    public final void m0(@NotNull String account) {
        Intrinsics.checkNotNullParameter(account, "account");
        this.mAccountName = account;
        l0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        n56 n56VarC = lz5.c();
        f2b.c("ReceiveNoLoginFragment", "onClick deviceType = " + n56VarC);
        if (Intrinsics.areEqual(n56VarC, n56.c.c)) {
            bm.a().k(getActivity());
            return;
        }
        if (Intrinsics.areEqual(n56VarC, n56.d.c)) {
            bm.a().k(getActivity());
            return;
        }
        if (Intrinsics.areEqual(n56VarC, n56.e.c)) {
            bm.a().l(getActivity(), IAccount.HealthBrand.ONEPLUS);
        } else if (Intrinsics.areEqual(n56VarC, n56.f.c)) {
            bm.a().l(getActivity(), IAccount.HealthBrand.OPPO);
        } else {
            bm.a().k(getActivity());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
