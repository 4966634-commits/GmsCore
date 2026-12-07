package com.heytap.health.menstrual_period.service;

import com.heytap.health.menstrual.data.CycleSetting;
import com.heytap.health.menstrual_period.net.CycleNetRepository;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fl4;
import com.oplus.aiunit.vision.r0c;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.service.MenstrualServiceImpl$queryCycleSetting$1$1", f = "MenstrualServiceImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {243, 246}, m = "invokeSuspend", n = {"$this$launch", "beforeSetting", "beforePredictiveData", "cycleNetRepository", "beforeEffective", "beforeValidPeriodDays", "beforeValidCycleDays", "$this$launch", "beforeSetting", "beforePredictiveData", "cycleNetRepository", "cycleSetting", "beforeEffective", "beforeValidPeriodDays", "beforeValidCycleDays"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class MenstrualServiceImpl$queryCycleSetting$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    final /* synthetic */ MenstrualServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenstrualServiceImpl$queryCycleSetting$1$1(MenstrualServiceImpl menstrualServiceImpl, Continuation<? super MenstrualServiceImpl$queryCycleSetting$1$1> continuation) {
        super(2, continuation);
        this.this$0 = menstrualServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MenstrualServiceImpl$queryCycleSetting$1$1 menstrualServiceImpl$queryCycleSetting$1$1 = new MenstrualServiceImpl$queryCycleSetting$1$1(this.this$0, continuation);
        menstrualServiceImpl$queryCycleSetting$1$1.L$0 = obj;
        return menstrualServiceImpl$queryCycleSetting$1$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x025c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0217  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        CycleSetting cycleSettingQ;
        String str;
        boolean zU;
        boolean zU2;
        int iS;
        int iR;
        String strZ;
        Object obj2;
        String strZ2;
        int i;
        String str2;
        Object objK;
        boolean z;
        int i2;
        CycleSetting cycleSetting;
        CycleNetRepository cycleNetRepository;
        boolean zU3;
        int iS2;
        int iR2;
        String strZ3;
        Object obj3;
        boolean zU4;
        int iS3;
        int iR3;
        String strZ4;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int iR4 = this.label;
        int i3 = 2;
        try {
            if (iR4 == 0) {
                ResultKt.throwOnFailure(obj);
                fl4.Companion companion = fl4.INSTANCE;
                zU = fl4.Companion.u(companion, null, 1, null);
                cycleSettingQ = companion.q();
                int iS4 = companion.s();
                iR4 = companion.r();
                strZ2 = r0c.z();
                if (strZ2 == null) {
                    strZ2 = "";
                }
                try {
                    CycleNetRepository cycleNetRepository2 = new CycleNetRepository();
                    this.L$0 = coroutineScope;
                    this.L$1 = cycleSettingQ;
                    this.L$2 = strZ2;
                    this.L$3 = cycleNetRepository2;
                    this.Z$0 = zU;
                    this.I$0 = iS4;
                    this.I$1 = iR4;
                    this.label = 1;
                    objK = cycleNetRepository2.k(this);
                    if (objK != coroutine_suspended) {
                        z = zU;
                        i2 = iS4;
                        cycleSetting = cycleSettingQ;
                        cycleNetRepository = cycleNetRepository2;
                        CycleSetting cycleSetting2 = (CycleSetting) objK;
                        f2b.o("MenstrualServiceImpl", "queryCycleSetting back:" + cycleSetting2);
                        this.L$0 = coroutineScope;
                        this.L$1 = cycleSetting;
                        this.L$2 = strZ2;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(cycleNetRepository);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(cycleSetting2);
                        this.Z$0 = z;
                        this.I$0 = i2;
                        this.I$1 = iR4;
                        this.label = 2;
                        if (cycleNetRepository.l(this) != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                } catch (Exception e) {
                    e = e;
                    i = iS4;
                    str2 = strZ2;
                    f2b.g("MenstrualServiceImpl", "queryCycleSetting error:" + e.getMessage());
                    fl4.Companion companion2 = fl4.INSTANCE;
                    zU3 = fl4.Companion.u(companion2, null, 1, null);
                    CycleSetting cycleSettingQ2 = companion2.q();
                    iS2 = companion2.s();
                    iR2 = companion2.r();
                    strZ3 = r0c.z();
                    if (strZ3 == null) {
                    }
                    if (zU != zU3) {
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    i3 = iS4;
                    str = strZ2;
                    fl4.Companion companion3 = fl4.INSTANCE;
                    zU2 = fl4.Companion.u(companion3, null, 1, null);
                    CycleSetting cycleSettingQ3 = companion3.q();
                    iS = companion3.s();
                    iR = companion3.r();
                    strZ = r0c.z();
                    if (strZ == null) {
                    }
                    if (zU == zU2) {
                        f2b.o("MenstrualServiceImpl", "queryCycleSetting local display data changed, notify LiveData");
                        this.this$0.s4().postValue(TuplesKt.to(Boxing.boxInt(iS), Boxing.boxInt(iR)));
                    }
                    obj2 = this.this$0.queryCycleSettingLock;
                    MenstrualServiceImpl menstrualServiceImpl = this.this$0;
                    synchronized (obj2) {
                    }
                }
            } else {
                if (iR4 == 1) {
                    iR4 = this.I$1;
                    i2 = this.I$0;
                    z = this.Z$0;
                    cycleNetRepository = (CycleNetRepository) this.L$3;
                    strZ2 = (String) this.L$2;
                    cycleSetting = (CycleSetting) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objK = obj;
                        CycleSetting cycleSetting22 = (CycleSetting) objK;
                        f2b.o("MenstrualServiceImpl", "queryCycleSetting back:" + cycleSetting22);
                        this.L$0 = coroutineScope;
                        this.L$1 = cycleSetting;
                        this.L$2 = strZ2;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(cycleNetRepository);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(cycleSetting22);
                        this.Z$0 = z;
                        this.I$0 = i2;
                        this.I$1 = iR4;
                        this.label = 2;
                        if (cycleNetRepository.l(this) != coroutine_suspended) {
                            i = i2;
                            zU = z;
                            str2 = strZ2;
                            cycleSettingQ = cycleSetting;
                            fl4.Companion companion4 = fl4.INSTANCE;
                            zU4 = fl4.Companion.u(companion4, null, 1, null);
                            CycleSetting cycleSettingQ4 = companion4.q();
                            iS3 = companion4.s();
                            iR3 = companion4.r();
                            strZ4 = r0c.z();
                            if (strZ4 == null) {
                            }
                            if (zU == zU4) {
                                f2b.o("MenstrualServiceImpl", "queryCycleSetting local display data changed, notify LiveData");
                                this.this$0.s4().postValue(TuplesKt.to(Boxing.boxInt(iS3), Boxing.boxInt(iR3)));
                                obj3 = this.this$0.queryCycleSettingLock;
                                MenstrualServiceImpl menstrualServiceImpl2 = this.this$0;
                                synchronized (obj3) {
                                }
                            }
                        }
                        return coroutine_suspended;
                    } catch (Exception e2) {
                        e = e2;
                        i = i2;
                        zU = z;
                        str2 = strZ2;
                        cycleSettingQ = cycleSetting;
                        f2b.g("MenstrualServiceImpl", "queryCycleSetting error:" + e.getMessage());
                        fl4.Companion companion22 = fl4.INSTANCE;
                        zU3 = fl4.Companion.u(companion22, null, 1, null);
                        CycleSetting cycleSettingQ22 = companion22.q();
                        iS2 = companion22.s();
                        iR2 = companion22.r();
                        strZ3 = r0c.z();
                        if (strZ3 == null) {
                        }
                        if (zU != zU3) {
                            f2b.o("MenstrualServiceImpl", "queryCycleSetting local display data changed, notify LiveData");
                            this.this$0.s4().postValue(TuplesKt.to(Boxing.boxInt(iS2), Boxing.boxInt(iR2)));
                            obj3 = this.this$0.queryCycleSettingLock;
                            MenstrualServiceImpl menstrualServiceImpl3 = this.this$0;
                            synchronized (obj3) {
                            }
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        i3 = i2;
                        zU = z;
                        str = strZ2;
                        cycleSettingQ = cycleSetting;
                        fl4.Companion companion32 = fl4.INSTANCE;
                        zU2 = fl4.Companion.u(companion32, null, 1, null);
                        CycleSetting cycleSettingQ32 = companion32.q();
                        iS = companion32.s();
                        iR = companion32.r();
                        strZ = r0c.z();
                        if (strZ == null) {
                            strZ = "";
                        }
                        if (zU == zU2 || cycleSettingQ.getModifiedTime() != cycleSettingQ32.getModifiedTime() || !companion32.v(cycleSettingQ, cycleSettingQ32) || i3 != iS || iR4 != iR || !Intrinsics.areEqual(str, strZ)) {
                            f2b.o("MenstrualServiceImpl", "queryCycleSetting local display data changed, notify LiveData");
                            this.this$0.s4().postValue(TuplesKt.to(Boxing.boxInt(iS), Boxing.boxInt(iR)));
                        }
                        obj2 = this.this$0.queryCycleSettingLock;
                        MenstrualServiceImpl menstrualServiceImpl4 = this.this$0;
                        synchronized (obj2) {
                            try {
                                if (menstrualServiceImpl4.queryCycleSettingJob == coroutineScope.getCoroutineContext().get(Job.INSTANCE)) {
                                    menstrualServiceImpl4.queryCycleSettingJob = null;
                                }
                                Unit unit = Unit.INSTANCE;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        throw th;
                    }
                }
                if (iR4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iR4 = this.I$1;
                i = this.I$0;
                zU = this.Z$0;
                str2 = (String) this.L$2;
                cycleSettingQ = (CycleSetting) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    fl4.Companion companion42 = fl4.INSTANCE;
                    zU4 = fl4.Companion.u(companion42, null, 1, null);
                    CycleSetting cycleSettingQ42 = companion42.q();
                    iS3 = companion42.s();
                    iR3 = companion42.r();
                    strZ4 = r0c.z();
                    if (strZ4 == null) {
                        strZ4 = "";
                    }
                    if (zU == zU4 || cycleSettingQ.getModifiedTime() != cycleSettingQ42.getModifiedTime() || !companion42.v(cycleSettingQ, cycleSettingQ42) || i != iS3 || iR4 != iR3 || !Intrinsics.areEqual(str2, strZ4)) {
                        f2b.o("MenstrualServiceImpl", "queryCycleSetting local display data changed, notify LiveData");
                        this.this$0.s4().postValue(TuplesKt.to(Boxing.boxInt(iS3), Boxing.boxInt(iR3)));
                    }
                    obj3 = this.this$0.queryCycleSettingLock;
                    MenstrualServiceImpl menstrualServiceImpl22 = this.this$0;
                    synchronized (obj3) {
                        try {
                            if (menstrualServiceImpl22.queryCycleSettingJob == coroutineScope.getCoroutineContext().get(Job.INSTANCE)) {
                                menstrualServiceImpl22.queryCycleSettingJob = null;
                            }
                            Unit unit2 = Unit.INSTANCE;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    f2b.g("MenstrualServiceImpl", "queryCycleSetting error:" + e.getMessage());
                    fl4.Companion companion222 = fl4.INSTANCE;
                    zU3 = fl4.Companion.u(companion222, null, 1, null);
                    CycleSetting cycleSettingQ222 = companion222.q();
                    iS2 = companion222.s();
                    iR2 = companion222.r();
                    strZ3 = r0c.z();
                    if (strZ3 == null) {
                        strZ3 = "";
                    }
                    if (zU != zU3 || cycleSettingQ.getModifiedTime() != cycleSettingQ222.getModifiedTime() || !companion222.v(cycleSettingQ, cycleSettingQ222) || i != iS2 || iR4 != iR2 || !Intrinsics.areEqual(str2, strZ3)) {
                        f2b.o("MenstrualServiceImpl", "queryCycleSetting local display data changed, notify LiveData");
                        this.this$0.s4().postValue(TuplesKt.to(Boxing.boxInt(iS2), Boxing.boxInt(iR2)));
                    }
                    obj3 = this.this$0.queryCycleSettingLock;
                    MenstrualServiceImpl menstrualServiceImpl32 = this.this$0;
                    synchronized (obj3) {
                        try {
                            if (menstrualServiceImpl32.queryCycleSettingJob == coroutineScope.getCoroutineContext().get(Job.INSTANCE)) {
                                menstrualServiceImpl32.queryCycleSettingJob = null;
                            }
                            Unit unit3 = Unit.INSTANCE;
                            return Unit.INSTANCE;
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th6) {
            th = th6;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MenstrualServiceImpl$queryCycleSetting$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
