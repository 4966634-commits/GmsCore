package com.heytap.health.devicemanagerimpl.host.business;

import androidx.media3.exoplayer.ExoPlayer;
import com.heytap.health.devicemanager.lock.LocKDMHashSet;
import com.heytap.health.devicemanager.processor.bean.PrivacyPolicyBean;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicemanagerimpl.host.business.PrivacyPolicyBusiness$sendAlreadyReportPrivacy$1", f = "PrivacyPolicyBusiness.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPrivacyPolicyBusiness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyPolicyBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/PrivacyPolicyBusiness$sendAlreadyReportPrivacy$1\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,237:1\n28#2,9:238\n28#2,5:247\n17#2,9:254\n34#2,3:263\n1869#3,2:252\n*S KotlinDebug\n*F\n+ 1 PrivacyPolicyBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/PrivacyPolicyBusiness$sendAlreadyReportPrivacy$1\n*L\n143#1:238,9\n149#1:247,5\n164#1:254,9\n149#1:263,3\n152#1:252,2\n*E\n"})
/* loaded from: classes10.dex */
public final class PrivacyPolicyBusiness$sendAlreadyReportPrivacy$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $reason;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyPolicyBusiness$sendAlreadyReportPrivacy$1(String str, Continuation<? super PrivacyPolicyBusiness$sendAlreadyReportPrivacy$1> continuation) {
        super(2, continuation);
        this.$reason = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PrivacyPolicyBusiness$sendAlreadyReportPrivacy$1(this.$reason, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0110 A[Catch: all -> 0x0114, TryCatch #0 {all -> 0x0114, blocks: (B:28:0x0105, B:31:0x010c, B:33:0x0110, B:36:0x0117, B:27:0x00fb, B:40:0x0121, B:42:0x0183, B:46:0x018d, B:47:0x0190, B:41:0x0169), top: B:55:0x010c, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0117 A[Catch: all -> 0x0114, TryCatch #0 {all -> 0x0114, blocks: (B:28:0x0105, B:31:0x010c, B:33:0x0110, B:36:0x0117, B:27:0x00fb, B:40:0x0121, B:42:0x0183, B:46:0x018d, B:47:0x0190, B:41:0x0169), top: B:55:0x010c, inners: #4 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        LocKDMHashSet locKDMHashSet;
        PrivacyPolicyBean privacyPolicyBean;
        Object objM4889constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (PrivacyPolicyBusiness.mPrivacyPolicyBeanAlreadyReportSet.isEmpty()) {
            gp4.d(PrivacyPolicyBusiness.m.getTAG(), "sendAlreadyReportPrivacy is empty,reason:" + this.$reason);
            return Unit.INSTANCE;
        }
        String currActiveMac = lo4.managerApi.getCurrActiveMac();
        if (currActiveMac.length() == 0) {
            return Unit.INSTANCE;
        }
        LocKDMHashSet locKDMHashSet2 = PrivacyPolicyBusiness.mPrivacyPolicyBeanAlreadyReportSet;
        String str = this.$reason;
        try {
            locKDMHashSet2.readLock();
            PrivacyPolicyBusiness privacyPolicyBusiness = PrivacyPolicyBusiness.m;
            gp4.d(privacyPolicyBusiness.getTAG(), "sendAlreadyReportPrivacy mac:" + d7b.a(currActiveMac) + ",size:" + PrivacyPolicyBusiness.mPrivacyPolicyBeanAlreadyReportSet.size() + ",reason:" + str);
            String tag = privacyPolicyBusiness.getTAG();
            LocKDMHashSet locKDMHashSet3 = PrivacyPolicyBusiness.mPrivacyPolicyBeanAlreadyReportSet;
            StringBuilder sb = new StringBuilder();
            sb.append("sendAlreadyReportPrivacy ");
            sb.append(locKDMHashSet3);
            gp4.a(tag, sb.toString());
            Unit unit = Unit.INSTANCE;
            locKDMHashSet2.readUnLock();
            LocKDMHashSet<PrivacyPolicyBean> locKDMHashSet4 = new LocKDMHashSet();
            locKDMHashSet4.addAll(PrivacyPolicyBusiness.mPrivacyPolicyBeanAlreadyReportSet);
            try {
                locKDMHashSet4.readLock();
                LocKDMHashSet locKDMHashSet5 = new LocKDMHashSet();
                LocKDMHashSet locKDMHashSet6 = new LocKDMHashSet();
                for (PrivacyPolicyBean privacyPolicyBean2 : locKDMHashSet4) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        nn4 nn4Var = lo4.devicePrimary.callApi;
                        MessageEvent messageEventR = d5c.R(privacyPolicyBean2);
                        Intrinsics.checkNotNullExpressionValue(messageEventR, "getPrivacyPolicyMessage(...)");
                        locKDMHashSet = locKDMHashSet4;
                        privacyPolicyBean = privacyPolicyBean2;
                        try {
                            objM4889constructorimpl = Result.m4889constructorimpl(nn4.c(nn4Var, currActiveMac, messageEventR, null, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, 0, 20, null));
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                            }
                            if (((MessageEvent) objM4889constructorimpl) == null) {
                            }
                            locKDMHashSet4 = locKDMHashSet;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        locKDMHashSet = locKDMHashSet4;
                        privacyPolicyBean = privacyPolicyBean2;
                    }
                    if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                        objM4889constructorimpl = null;
                    }
                    try {
                        if (((MessageEvent) objM4889constructorimpl) == null) {
                            locKDMHashSet5.add(privacyPolicyBean);
                        } else {
                            locKDMHashSet6.add(privacyPolicyBean);
                        }
                        locKDMHashSet4 = locKDMHashSet;
                    } catch (Throwable th3) {
                        th = th3;
                        locKDMHashSet.readUnLock();
                        throw th;
                    }
                }
                locKDMHashSet = locKDMHashSet4;
                PrivacyPolicyBusiness privacyPolicyBusiness2 = PrivacyPolicyBusiness.m;
                gp4.d(privacyPolicyBusiness2.getTAG(), "sendSuccess:" + locKDMHashSet5.size() + " sendFaile:" + locKDMHashSet6.size());
                gp4.a(privacyPolicyBusiness2.getTAG(), "sendSuccess:" + locKDMHashSet5 + " sendFaile:" + locKDMHashSet6);
                LocKDMHashSet locKDMHashSet7 = PrivacyPolicyBusiness.mPrivacyPolicyBeanAlreadyReportSet;
                try {
                    locKDMHashSet7.writeLock();
                    PrivacyPolicyBusiness.mPrivacyPolicyBeanAlreadyReportSet.removeAll(locKDMHashSet5);
                    PrivacyPolicyBusiness.mPrivacyPolicyBeanAlreadyReportSet.addAll(locKDMHashSet6);
                    privacyPolicyBusiness2.O(PrivacyPolicyBusiness.mPrivacyPolicyBeanAlreadyReportSet);
                    Unit unit2 = Unit.INSTANCE;
                    locKDMHashSet.readUnLock();
                    return Unit.INSTANCE;
                } finally {
                    locKDMHashSet7.writeUnLock();
                }
            } catch (Throwable th4) {
                th = th4;
                locKDMHashSet = locKDMHashSet4;
            }
        } catch (Throwable th5) {
            locKDMHashSet2.readUnLock();
            throw th5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PrivacyPolicyBusiness$sendAlreadyReportPrivacy$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
