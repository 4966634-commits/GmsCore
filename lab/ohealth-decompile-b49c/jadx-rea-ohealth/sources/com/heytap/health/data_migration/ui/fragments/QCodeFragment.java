package com.heytap.health.data_migration.ui.fragments;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.data_migration.R$id;
import com.heytap.health.data_migration.R$layout;
import com.oplus.aiunit.vision.oth;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0016\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/data_migration/ui/fragments/QCodeFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "initData", "", "h0", "()I", "Landroid/graphics/Bitmap;", "qCode", "l0", "(Landroid/graphics/Bitmap;)V", "n", "Landroid/graphics/Bitmap;", "getMQCode", "()Landroid/graphics/Bitmap;", "setMQCode", "mQCode", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class QCodeFragment extends BaseFragment {

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Bitmap mQCode;

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getLayout() {
        return R$layout.fragment_qcode;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        Bitmap bitmap = this.mQCode;
        if (bitmap != null) {
            RoundedImageView roundedImageView = (RoundedImageView) g0(R$id.img_qCode);
            if (roundedImageView != null) {
                roundedImageView.setCornerRadius(oth.a(getActivity(), 10.0f));
            }
            if (roundedImageView != null) {
                roundedImageView.setImageBitmap(bitmap);
            }
        }
    }

    public final void l0(@NotNull Bitmap qCode) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(qCode, "qCode");
        View view = this.j;
        if (view != null && (imageView = (ImageView) view.findViewById(R$id.img_qCode)) != null) {
            imageView.setImageBitmap(qCode);
        }
        this.mQCode = qCode;
    }
}
