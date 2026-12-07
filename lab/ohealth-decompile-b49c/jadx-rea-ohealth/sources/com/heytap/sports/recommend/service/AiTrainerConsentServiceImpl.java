package com.heytap.sports.recommend.service;

import android.content.Context;
import android.content.DialogInterface;
import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.sport.services.AiTrainerConsentService;
import com.heytap.sports.recommend.R$string;
import com.heytap.sports.recommend.service.AiTrainerConsentServiceImpl;
import com.oplus.aiunit.vision.euf;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Route(path = "/recommend/AiTrainerConsentService")
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J+\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/sports/recommend/service/AiTrainerConsentServiceImpl;", "Lcom/heytap/health/sport/services/AiTrainerConsentService;", "<init>", "()V", "", "I1", "()I", "state", "", "A3", "(I)V", "", "enabled", "setEnabled", "(Z)V", "Q1", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "onSelected", "a2", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "init", "(Landroid/content/Context;)V", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class AiTrainerConsentServiceImpl implements AiTrainerConsentService {
    public static final void B3(AiTrainerConsentServiceImpl aiTrainerConsentServiceImpl, Function1 function1, DialogInterface dialogInterface, int i) {
        aiTrainerConsentServiceImpl.A3(1);
        aiTrainerConsentServiceImpl.setEnabled(true);
        dialogInterface.dismiss();
        function1.invoke(1);
    }

    public static final void e4(AiTrainerConsentServiceImpl aiTrainerConsentServiceImpl, Function1 function1, DialogInterface dialogInterface, int i) {
        aiTrainerConsentServiceImpl.A3(2);
        aiTrainerConsentServiceImpl.setEnabled(false);
        dialogInterface.dismiss();
        function1.invoke(2);
    }

    @Override // com.heytap.health.sport.services.AiTrainerConsentService
    public void A3(int state) {
        euf.a.D(state);
    }

    @Override // com.heytap.health.sport.services.AiTrainerConsentService
    public int I1() {
        return euf.a.k();
    }

    @Override // com.heytap.health.sport.services.AiTrainerConsentService
    public void Q1() {
        euf.a.d();
    }

    @Override // com.heytap.health.sport.services.AiTrainerConsentService
    public void a2(@NotNull Context context, @NotNull final Function1<? super Integer, Unit> onSelected) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSelected, "onSelected");
        new HealthAlertDialogBuilder(context).setTitle(R$string.recommend_privacy_title).setMessage(R$string.recommend_privacy_message).setPositiveButton(R$string.recommend_privacy_agree, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ez
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AiTrainerConsentServiceImpl.B3(this.i, onSelected, dialogInterface, i);
            }
        }).setNegativeButton(R$string.recommend_privacy_decline, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.fz
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AiTrainerConsentServiceImpl.e4(this.i, onSelected, dialogInterface, i);
            }
        }).setCancelable(false).show();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    @Override // com.heytap.health.sport.services.AiTrainerConsentService
    public void setEnabled(boolean enabled) {
        euf.a.E(enabled);
    }
}
