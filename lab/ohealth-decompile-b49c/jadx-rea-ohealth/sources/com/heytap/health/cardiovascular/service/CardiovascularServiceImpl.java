package com.heytap.health.cardiovascular.service;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.cardiovascular.R$layout;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.service.CardiovascularServiceImpl;
import com.heytap.health.cardiovascular.util.CardiovascularUtil;
import com.heytap.health.cardiovascular.util.QuicklyCheckupV2DateUtil;
import com.heytap.health.cardiovascular.util.b;
import com.heytap.health.core.router.providers.IECGService;
import com.heytap.health.device_settings.setting.EcgActiveStateBean;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.health.cardiovascular.CardiovascularService;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils.EcgActiveStateUtils;
import com.oplus.aiunit.vision.ey2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gy2;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.oy2;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xug;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Route(path = "/cardiovascular/CardiovascularService")
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\fR\u001a\u0010\u001b\u001a\u00020\u00168\u0006X\u0086D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/cardiovascular/service/CardiovascularServiceImpl;", "Lcom/heytap/health/health/cardiovascular/CardiovascularService;", "<init>", "()V", "Landroid/content/Context;", "context", "", "init", "(Landroid/content/Context;)V", "", "needCheckAgain", "m3", "(Z)V", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "assessmentRecord", "H3", "(Lcom/heytap/databaseengine/model/AssessmentRecord;)Z", "k0", "(Lcom/heytap/databaseengine/model/AssessmentRecord;)V", "i4", "()Z", "f4", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CardiovascularServiceImpl implements CardiovascularService {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "CardiovascularServiceImpl";

    public static final Unit g4(CardiovascularServiceImpl cardiovascularServiceImpl, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
            if (userDeviceInfoH == null || !userDeviceInfoH.isConnect()) {
                f2b.o(cardiovascularServiceImpl.TAG, "checkNeedShowRemindDialog() no connect device");
            } else {
                u1.c().a("/cardiovascular/CardiovascularPrepareActivity").navigation();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void h4(int i, int i2, int i3, Function1 function1) {
        if (xug.a.f(i, i2, i3, R$layout.health_cardiovascular_dialog_remind, true, function1)) {
            CardiovascularUtil.a.o(0L);
        }
    }

    public static final Unit j4(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            u1.c().a("/operation/EcgActivationActivity").navigation(jf8.a());
        }
        return Unit.INSTANCE;
    }

    public static final void k4(int i, int i2, int i3, Function1 function1) {
        if (xug.a.f(i, i2, i3, R$layout.health_cardiovascular_dialog_remind_ecg, false, function1)) {
            EcgActiveStateUtils.INSTANCE.C(0L);
        }
    }

    @Override // com.heytap.health.health.cardiovascular.CardiovascularService
    public boolean H3(@NotNull AssessmentRecord assessmentRecord) {
        Intrinsics.checkNotNullParameter(assessmentRecord, "assessmentRecord");
        Integer version = assessmentRecord.getVersion();
        int iIntValue = version != null ? version.intValue() : 0;
        if (iIntValue == 1) {
            oy2 oy2Var = oy2.a;
            String focusMeasurementItems = assessmentRecord.getFocusMeasurementItems();
            Intrinsics.checkNotNullExpressionValue(focusMeasurementItems, "getFocusMeasurementItems(...)");
            return !oy2.f(oy2Var, focusMeasurementItems, false, 2, null).isEmpty();
        }
        if (iIntValue == 2) {
            b.Companion aVar = b.INSTANCE;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            return !aVar.j(contextA, assessmentRecord).isEmpty();
        }
        if (iIntValue != 3) {
            return false;
        }
        QuicklyCheckupV2DateUtil.Companion companion = QuicklyCheckupV2DateUtil.INSTANCE;
        Context contextA2 = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA2, "getAppContext(...)");
        return !companion.e(contextA2, assessmentRecord).isEmpty();
    }

    public final void f4(boolean needCheckAgain) {
        if (System.currentTimeMillis() - CardiovascularUtil.a.a() > 300000) {
            f2b.o(this.TAG, "checkNeedShowRemindDialog() over 5 min");
            return;
        }
        final int i = R$string.health_cardiovascular_60s_remind_dialog_title;
        final int i2 = R$string.health_cardiovascular_60s_remind_dialog_content;
        final int i3 = R$string.health_cardiovascular_remind_dialog_done;
        final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.a03
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CardiovascularServiceImpl.g4(this.i, (Boolean) obj);
            }
        };
        if (needCheckAgain) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new CardiovascularServiceImpl$checkCardioPrepareDialog$1(i, i2, i3, function1, null), 3, null);
        } else {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.b03
                @Override // java.lang.Runnable
                public final void run() {
                    CardiovascularServiceImpl.h4(i, i2, i3, function1);
                }
            }, 500L);
        }
    }

    public final boolean i4() {
        EcgActiveStateUtils.Companion companion = EcgActiveStateUtils.INSTANCE;
        if (System.currentTimeMillis() - companion.t() > 300000) {
            f2b.o(this.TAG, "checkNeedShowRemindDialog() over 5 min");
            return false;
        }
        final int i = R$string.health_cardiovascular_ecg_active_dialog_title;
        final int i2 = R$string.health_cardiovascular_ecg_active_dialog_content;
        final int i3 = R$string.health_cardiovascular_remind_dialog_done;
        final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.yz2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CardiovascularServiceImpl.j4((Boolean) obj);
            }
        };
        EcgActiveStateBean ecgActiveStateBeanQ = companion.q();
        IECGService iECGService = (IECGService) u1.c().g(IECGService.class);
        if (ecgActiveStateBeanQ != null && ecgActiveStateBeanQ.isActive) {
            String str = ecgActiveStateBeanQ.area;
            if (str == null) {
                str = "";
            }
            if (iECGService.M1(str)) {
                long j = ecgActiveStateBeanQ.activeTime;
                String area = ecgActiveStateBeanQ.area;
                Intrinsics.checkNotNullExpressionValue(area, "area");
                companion.l(j, area, false, null);
                return false;
            }
        }
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.zz2
            @Override // java.lang.Runnable
            public final void run() {
                CardiovascularServiceImpl.k4(i, i2, i3, function1);
            }
        }, 500L);
        return true;
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    @Override // com.heytap.health.health.cardiovascular.CardiovascularService
    public void k0(@NotNull AssessmentRecord assessmentRecord) {
        Intrinsics.checkNotNullParameter(assessmentRecord, "assessmentRecord");
        Integer version = assessmentRecord.getVersion();
        int iIntValue = version != null ? version.intValue() : 0;
        if (iIntValue == 2) {
            u1.c().a("/cardiovascular/QuicklyCheckupDetailActivity").withParcelable("KEY_INTENT_60S_RECORD", assessmentRecord).navigation();
            return;
        }
        if (iIntValue == 3) {
            u1.c().a("/cardiovascular/QuicklyCheckupDetailV2Activity").withParcelable("KEY_INTENT_60S_RECORD", assessmentRecord).navigation();
            return;
        }
        f2b.o(this.TAG, "jumpToDetailPage() no support version:" + assessmentRecord.getVersion());
        Unit unit = Unit.INSTANCE;
    }

    @Override // com.heytap.health.health.cardiovascular.CardiovascularService
    public void m3(boolean needCheckAgain) {
        ey2 ey2VarB = gy2.b(lo4.managerApi.getCurrActiveMac());
        if (!ey2VarB.Q4()) {
            if (ey2VarB.M0()) {
                f4(needCheckAgain);
            }
        } else {
            if (i4() || !ey2VarB.M0()) {
                return;
            }
            f4(needCheckAgain);
        }
    }
}
