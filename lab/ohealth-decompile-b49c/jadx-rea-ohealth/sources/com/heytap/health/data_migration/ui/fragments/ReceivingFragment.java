package com.heytap.health.data_migration.ui.fragments;

import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.GradientHorizontalProgressBar;
import com.heytap.health.data_migration.R$id;
import com.heytap.health.data_migration.R$layout;
import com.heytap.health.data_migration.R$string;
import com.heytap.health.data_migration.ui.fragments.ReceivingFragment;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u0015\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\tR\u0016\u0010\u0017\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/health/data_migration/ui/fragments/ReceivingFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "initData", "", "h0", "()I", "onDestroyView", "", "progress", "p0", "(D)V", "v", "onClick", "n", "D", "mProgress", "Landroid/widget/TextView;", "o", "Landroid/widget/TextView;", "mProgressText", "Lcom/heytap/health/base/view/GradientHorizontalProgressBar;", TtmlNode.TAG_P, "Lcom/heytap/health/base/view/GradientHorizontalProgressBar;", "mProgressBar", "Landroidx/appcompat/app/AlertDialog;", "q", "Landroidx/appcompat/app/AlertDialog;", "mAlertDialog", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ReceivingFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: n, reason: from kotlin metadata */
    public double mProgress;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public TextView mProgressText;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public GradientHorizontalProgressBar mProgressBar;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public AlertDialog mAlertDialog;

    public static final void n0(ReceivingFragment receivingFragment, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        receivingFragment.mAlertDialog = null;
    }

    public static final void o0(ReceivingFragment receivingFragment, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        FragmentActivity activity = receivingFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        receivingFragment.mAlertDialog = null;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.fragment_receiving;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        g0(R$id.cancel_button).setOnClickListener(this);
        GradientHorizontalProgressBar gradientHorizontalProgressBar = (GradientHorizontalProgressBar) g0(R$id.progress_bar);
        this.mProgressBar = gradientHorizontalProgressBar;
        if (gradientHorizontalProgressBar != null) {
            gradientHorizontalProgressBar.setMax(100);
        }
        TextView textView = (TextView) g0(R$id.text_progress);
        this.mProgressText = textView;
        if (textView != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(this.mProgress)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(StringsKt.replace$default(str, Consistents.CONTACT_DOS, ".", false, 4, (Object) null));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(requireActivity());
        cOUIAlertDialogBuilder.setNegativeButton(R$string.data_continue_migration, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.srf
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ReceivingFragment.n0(this.i, dialogInterface, i);
            }
        });
        cOUIAlertDialogBuilder.setPositiveButton(R$string.data_stop_migration, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.trf
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ReceivingFragment.o0(this.i, dialogInterface, i);
            }
        });
        FragmentActivity activity = getActivity();
        cOUIAlertDialogBuilder.setMessage("\n" + (activity != null ? activity.getString(R$string.data_continue_migration_tip) : null));
        this.mAlertDialog = cOUIAlertDialogBuilder.show();
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        f2b.c("ReceivingFragment", "onDestroyView");
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    public final void p0(double progress) {
        double d = progress * 100;
        this.mProgress = d;
        TextView textView = this.mProgressText;
        if (textView != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(StringsKt.replace$default(str, Consistents.CONTACT_DOS, ".", false, 4, (Object) null));
        }
        GradientHorizontalProgressBar gradientHorizontalProgressBar = this.mProgressBar;
        if (gradientHorizontalProgressBar != null) {
            gradientHorizontalProgressBar.setProgress((int) this.mProgress);
        }
    }
}
