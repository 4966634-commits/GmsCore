package com.heytap.health.data_migration.oneplus.fragment;

import android.os.RemoteException;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.data_migration.OnePlusInterface;
import com.heytap.health.data_migration.R$id;
import com.heytap.health.data_migration.R$layout;
import com.heytap.health.data_migration.oneplus.MigrateActivity;
import com.heytap.health.data_migration.oneplus.fragment.MigrateFragment;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u0003R.\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/health/data_migration/oneplus/fragment/MigrateFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "h0", "()I", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "initData", "q0", "s0", "Lcom/heytap/health/data_migration/OnePlusInterface;", "value", "n", "Lcom/heytap/health/data_migration/OnePlusInterface;", "getMService", "()Lcom/heytap/health/data_migration/OnePlusInterface;", "r0", "(Lcom/heytap/health/data_migration/OnePlusInterface;)V", "mService", "", "o", "J", "mLastClickTime", "", TtmlNode.TAG_P, "Z", "mMigrateFlag", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MigrateFragment extends BaseFragment {

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public OnePlusInterface mService;

    /* renamed from: o, reason: from kotlin metadata */
    public long mLastClickTime = -1;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean mMigrateFlag;

    public static final void o0(MigrateFragment migrateFragment, View view) {
        FragmentActivity activity = migrateFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void p0(MigrateFragment migrateFragment, View view) {
        if (System.currentTimeMillis() - migrateFragment.mLastClickTime < 1000) {
            return;
        }
        migrateFragment.mLastClickTime = System.currentTimeMillis();
        migrateFragment.q0();
    }

    public static final void t0(MigrateFragment migrateFragment) throws RemoteException {
        OnePlusInterface onePlusInterface = migrateFragment.mService;
        if (onePlusInterface != null) {
            onePlusInterface.startMigrate();
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.fragment_oneplus_migrate;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        View viewFindViewById;
        View viewFindViewById2;
        if (view != null && (viewFindViewById2 = view.findViewById(R$id.btn_cancel)) != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.j9c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MigrateFragment.o0(this.i, view2);
                }
            });
        }
        if (view == null || (viewFindViewById = view.findViewById(R$id.btn_migrate)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.k9c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MigrateFragment.p0(this.i, view2);
            }
        });
    }

    public final void q0() {
        f2b.c("MigrateFragment", "migrateData() called " + this.mService);
        if (this.mService != null) {
            s0();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((MigrateActivity) activity).Da();
        }
        this.mMigrateFlag = true;
    }

    public final void r0(@Nullable OnePlusInterface onePlusInterface) {
        this.mService = onePlusInterface;
        if (this.mMigrateFlag) {
            this.mMigrateFlag = false;
            s0();
        }
    }

    public final void s0() {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.l9c
            @Override // java.lang.Runnable
            public final void run() throws RemoteException {
                MigrateFragment.t0(this.i);
            }
        });
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((MigrateActivity) activity).La();
        }
    }
}
