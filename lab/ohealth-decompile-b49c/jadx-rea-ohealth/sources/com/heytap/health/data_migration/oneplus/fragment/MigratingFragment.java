package com.heytap.health.data_migration.oneplus.fragment;

import android.view.View;
import android.widget.TextView;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.data_migration.R$id;
import com.heytap.health.data_migration.R$layout;
import com.heytap.health.data_migration.R$string;
import com.heytap.health.data_migration.oneplus.fragment.MigratingFragment;
import com.heytap.health.data_migration.ui.view.MaterialLoading;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0003¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/data_migration/oneplus/fragment/MigratingFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "h0", "()I", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "initData", "o0", "r0", "onDestroy", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MigratingFragment extends BaseFragment {
    public static final void p0(TextView textView, TextView textView2) {
        if (textView != null) {
            textView.setText(R$string.data_transferring);
        }
        if (textView2 != null) {
            textView2.setText(R$string.data_transferring_tips);
        }
    }

    public static final void q0(MaterialLoading materialLoading) {
        if (materialLoading != null) {
            materialLoading.l();
        }
    }

    public static final void s0(TextView textView, TextView textView2) {
        if (textView != null) {
            textView.setText(R$string.data_oneplus_importing_data);
        }
        if (textView2 != null) {
            textView2.setText(R$string.data_migrate_tips);
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getLayout() {
        return R$layout.fragment_oneplus_migrating;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        f2b.c("MigratingFragment", "initData() called");
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        final MaterialLoading materialLoading = view != null ? (MaterialLoading) view.findViewById(R$id.progress) : null;
        if (view != null) {
            view.post(new Runnable() { // from class: com.oplus.aiunit.vision.aac
                @Override // java.lang.Runnable
                public final void run() {
                    MigratingFragment.q0(materialLoading);
                }
            });
        }
    }

    public final void o0() {
        f2b.c("MigratingFragment", "changePackagingCompletedState() called");
        View view = getView();
        final TextView textView = view != null ? (TextView) view.findViewById(R$id.title) : null;
        View view2 = getView();
        final TextView textView2 = view2 != null ? (TextView) view2.findViewById(R$id.tips) : null;
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.y9c
            @Override // java.lang.Runnable
            public final void run() {
                MigratingFragment.p0(textView, textView2);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        f2b.c("MigratingFragment", "onDestroy() called");
        View view = getView();
        MaterialLoading materialLoading = view != null ? (MaterialLoading) view.findViewById(R$id.progress) : null;
        if (materialLoading != null) {
            materialLoading.e();
        }
    }

    public final void r0() {
        f2b.c("MigratingFragment", "onFileReceived() called");
        View view = getView();
        final TextView textView = view != null ? (TextView) view.findViewById(R$id.title) : null;
        View view2 = getView();
        final TextView textView2 = view2 != null ? (TextView) view2.findViewById(R$id.tips) : null;
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.z9c
            @Override // java.lang.Runnable
            public final void run() {
                MigratingFragment.s0(textView, textView2);
            }
        });
    }
}
