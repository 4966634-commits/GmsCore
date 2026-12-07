package com.heytap.health.data_migration.oneplus.fragment;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.data_migration.R$id;
import com.heytap.health.data_migration.R$layout;
import com.heytap.health.data_migration.oneplus.MigrateActivity;
import com.heytap.health.data_migration.oneplus.fragment.ErrorFragment;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003¨\u0006\r"}, d2 = {"Lcom/heytap/health/data_migration/oneplus/fragment/ErrorFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "h0", "()I", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "initData", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ErrorFragment extends BaseFragment {
    public static final void n0(ErrorFragment errorFragment, View view) {
        FragmentActivity activity = errorFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void o0(ErrorFragment errorFragment, View view) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        MigrateActivity migrateActivity = (MigrateActivity) errorFragment.getActivity();
        if (migrateActivity != null) {
            migrateActivity.Pa();
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.fragment_oneplus_error;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        View viewFindViewById;
        View viewFindViewById2;
        if (view != null && (viewFindViewById2 = view.findViewById(R$id.btn_cancel)) != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kz6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ErrorFragment.n0(this.i, view2);
                }
            });
        }
        if (view == null || (viewFindViewById = view.findViewById(R$id.btn_retry)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lz6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                ErrorFragment.o0(this.i, view2);
            }
        });
    }
}
