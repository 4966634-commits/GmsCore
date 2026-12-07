package com.heytap.health.devicemanagerimpl.host.business;

import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.lock.LocKDMHashSet;
import com.heytap.health.devicemanager.processor.bean.PrivacyPolicyBean;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.gp4;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicemanagerimpl.host.business.PrivacyPolicyBusiness$reportPrivacyPolicy$1", f = "PrivacyPolicyBusiness.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {90}, m = "invokeSuspend", n = {"hashSet", "reportSuccess", "reportFaile", "$this$forEach$iv", "element$iv", "bean", "$i$f$forEach", "$i$a$-forEach-PrivacyPolicyBusiness$reportPrivacyPolicy$1$2", "$i$a$-runCatching-PrivacyPolicyBusiness$reportPrivacyPolicy$1$2$result$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "I$2"})
@SourceDebugExtension({"SMAP\nPrivacyPolicyBusiness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyPolicyBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/PrivacyPolicyBusiness$reportPrivacyPolicy$1\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,237:1\n28#2,9:238\n17#2,9:249\n17#2,9:258\n1869#3,2:247\n*S KotlinDebug\n*F\n+ 1 PrivacyPolicyBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/PrivacyPolicyBusiness$reportPrivacyPolicy$1\n*L\n80#1:238,9\n113#1:249,9\n118#1:258,9\n88#1:247,2\n*E\n"})
/* loaded from: classes10.dex */
public final class PrivacyPolicyBusiness$reportPrivacyPolicy$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $reason;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyPolicyBusiness$reportPrivacyPolicy$1(String str, Continuation<? super PrivacyPolicyBusiness$reportPrivacyPolicy$1> continuation) {
        super(2, continuation);
        this.$reason = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$5() {
        PrivacyPolicyBusiness.m.N("retry report");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PrivacyPolicyBusiness$reportPrivacyPolicy$1(this.$reason, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x016f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x010c -> B:25:0x010f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Iterable iterable;
        Iterable iterable2;
        LocKDMHashSet locKDMHashSet;
        int i;
        LocKDMHashSet locKDMHashSet2;
        Object objM4889constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (PrivacyPolicyBusiness.mPrivacyPolicyBeanReportSet.isEmpty()) {
                gp4.d(PrivacyPolicyBusiness.m.getTAG(), "reportPrivacyPolicy is empty,reason:" + this.$reason);
                return Unit.INSTANCE;
            }
            LocKDMHashSet locKDMHashSet3 = PrivacyPolicyBusiness.mPrivacyPolicyBeanReportSet;
            String str = this.$reason;
            try {
                locKDMHashSet3.readLock();
                PrivacyPolicyBusiness privacyPolicyBusiness = PrivacyPolicyBusiness.m;
                gp4.d(privacyPolicyBusiness.getTAG(), "reportPrivacyPolicy size:" + PrivacyPolicyBusiness.mPrivacyPolicyBeanReportSet.size() + ",reason:" + str);
                gp4.a(privacyPolicyBusiness.getTAG(), "reportPrivacyPolicy set:" + PrivacyPolicyBusiness.mPrivacyPolicyBeanReportSet);
                Unit unit = Unit.INSTANCE;
                locKDMHashSet3.readUnLock();
                LocKDMHashSet locKDMHashSet4 = new LocKDMHashSet();
                locKDMHashSet4.addAll(PrivacyPolicyBusiness.mPrivacyPolicyBeanReportSet);
                LocKDMHashSet locKDMHashSet5 = new LocKDMHashSet();
                LocKDMHashSet locKDMHashSet6 = new LocKDMHashSet();
                it = locKDMHashSet4.iterator();
                iterable = locKDMHashSet4;
                iterable2 = iterable;
                locKDMHashSet = locKDMHashSet5;
                i = 0;
                locKDMHashSet2 = locKDMHashSet6;
                if (it.hasNext()) {
                }
            } catch (Throwable th) {
                locKDMHashSet3.readUnLock();
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            PrivacyPolicyBean privacyPolicyBean = (PrivacyPolicyBean) this.L$6;
            it = (Iterator) this.L$4;
            iterable = (Iterable) this.L$3;
            locKDMHashSet2 = (LocKDMHashSet) this.L$2;
            locKDMHashSet = (LocKDMHashSet) this.L$1;
            iterable2 = (LocKDMHashSet) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                gp4.d(PrivacyPolicyBusiness.m.getTAG(), "report fail:" + privacyPolicyBean.getVersion() + Consistents.CONTACT_DOS + thM4892exceptionOrNullimpl.getMessage());
                objM4889constructorimpl = Boxing.boxBoolean(false);
            }
            if (((Boolean) objM4889constructorimpl).booleanValue()) {
                locKDMHashSet2.add(privacyPolicyBean);
            } else {
                locKDMHashSet.add(privacyPolicyBean);
            }
            if (it.hasNext()) {
                Object next = it.next();
                privacyPolicyBean = (PrivacyPolicyBean) next;
                Result.Companion companion2 = Result.INSTANCE;
                PrivacyPolicyBusiness privacyPolicyBusiness2 = PrivacyPolicyBusiness.m;
                this.L$0 = SpillingKt.nullOutSpilledVariable(iterable2);
                this.L$1 = locKDMHashSet;
                this.L$2 = locKDMHashSet2;
                this.L$3 = SpillingKt.nullOutSpilledVariable(iterable);
                this.L$4 = it;
                this.L$5 = SpillingKt.nullOutSpilledVariable(next);
                this.L$6 = privacyPolicyBean;
                this.I$0 = i;
                this.I$1 = 0;
                this.I$2 = 0;
                this.label = 1;
                obj = privacyPolicyBusiness2.M(privacyPolicyBean, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objM4889constructorimpl = Result.m4889constructorimpl(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl2 != null) {
                }
                if (((Boolean) objM4889constructorimpl).booleanValue()) {
                }
                if (it.hasNext()) {
                    PrivacyPolicyBusiness privacyPolicyBusiness3 = PrivacyPolicyBusiness.m;
                    gp4.d(privacyPolicyBusiness3.getTAG(), "report end,reportSuccess:" + locKDMHashSet.size() + " reportFaile:" + locKDMHashSet2.size());
                    gp4.a(privacyPolicyBusiness3.getTAG(), "report end,reportSuccess:" + locKDMHashSet + " reportFaile:" + locKDMHashSet2);
                    if (!locKDMHashSet2.isEmpty()) {
                        gp4.d(privacyPolicyBusiness3.getTAG(), "reportFaile not empty,delay retry");
                        Object obj2 = PrivacyPolicyBusiness.retryTaskId;
                        if (obj2 != null) {
                            ThreadUtils.removeTask(obj2);
                        }
                        PrivacyPolicyBusiness.retryTaskId = ThreadUtils.doInBackground(new Runnable() { // from class: com.heytap.health.devicemanagerimpl.host.business.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                PrivacyPolicyBusiness$reportPrivacyPolicy$1.invokeSuspend$lambda$5();
                            }
                        }, 1800000L);
                    }
                    LocKDMHashSet locKDMHashSet7 = PrivacyPolicyBusiness.mPrivacyPolicyBeanReportSet;
                    try {
                        locKDMHashSet7.writeLock();
                        PrivacyPolicyBusiness.mPrivacyPolicyBeanReportSet.removeAll(locKDMHashSet);
                        PrivacyPolicyBusiness.mPrivacyPolicyBeanReportSet.addAll(locKDMHashSet2);
                        privacyPolicyBusiness3.P(PrivacyPolicyBusiness.mPrivacyPolicyBeanReportSet);
                        Unit unit2 = Unit.INSTANCE;
                        locKDMHashSet7.writeUnLock();
                        LocKDMHashSet locKDMHashSet8 = PrivacyPolicyBusiness.mPrivacyPolicyBeanAlreadyReportSet;
                        try {
                            locKDMHashSet8.writeLock();
                            PrivacyPolicyBusiness.mPrivacyPolicyBeanAlreadyReportSet.addAll(locKDMHashSet);
                            privacyPolicyBusiness3.O(PrivacyPolicyBusiness.mPrivacyPolicyBeanAlreadyReportSet);
                            locKDMHashSet8.writeUnLock();
                            if (!Intrinsics.areEqual(this.$reason, PrivacyPolicyBusiness.REASON_TYPE_INIT)) {
                                privacyPolicyBusiness3.Q(this.$reason);
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th3) {
                            locKDMHashSet8.writeUnLock();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        locKDMHashSet7.writeUnLock();
                        throw th4;
                    }
                }
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PrivacyPolicyBusiness$reportPrivacyPolicy$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
