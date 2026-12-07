package com.heytap.health.data_migration.oneplus.fragment;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.data_migration.R$id;
import com.heytap.health.data_migration.R$layout;
import com.heytap.health.data_migration.R$string;
import com.heytap.health.data_migration.oneplus.fragment.NoSpaceFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/data_migration/oneplus/fragment/NoSpaceFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "", "space", "<init>", "(J)V", "", "h0", "()I", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "initData", "()V", "n", "J", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class NoSpaceFragment extends BaseFragment {

    /* renamed from: n, reason: from kotlin metadata */
    public final long space;

    public NoSpaceFragment(long j) {
        this.space = j;
    }

    public static final void m0(NoSpaceFragment noSpaceFragment, View view) {
        FragmentActivity activity = noSpaceFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getLayout() {
        return R$layout.fragment_oneplus_nospace;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        View viewFindViewById;
        TextView textView = view != null ? (TextView) view.findViewById(R$id.tips) : null;
        String string = getString(R$string.data_no_space_tips, String.valueOf(this.space));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (textView != null) {
            textView.setText(string);
        }
        if (view == null || (viewFindViewById = view.findViewById(R$id.btn_ok)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.wtc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NoSpaceFragment.m0(this.i, view2);
            }
        });
    }
}
