package com.heytap.sports.service;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.sport.services.SportNotifyService;
import com.heytap.sports.R$string;
import com.heytap.sports.service.SportNotifyServiceImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Route(path = "/sports/NotifyServiceHelper")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/sports/service/SportNotifyServiceImpl;", "Lcom/heytap/health/sport/services/SportNotifyService;", "<init>", "()V", "Landroid/content/Context;", "context", "", "success", "", "K0", "(Landroid/content/Context;Z)V", "init", "(Landroid/content/Context;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportNotifyServiceImpl implements SportNotifyService {
    public static final void J2(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    @Override // com.heytap.health.sport.services.SportNotifyService
    public void K0(@NotNull Context context, boolean success) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        new HealthAlertDialogBuilder(context).setTitle(success ? R$string.sports_recommend_start_success_title : R$string.sports_recommend_start_failed_title).setMessage(success ? R$string.sports_recommend_start_success_content : R$string.sports_recommend_start_failed_content).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.rhk
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SportNotifyServiceImpl.J2(dialogInterface, i);
            }
        }).show();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }
}
