package com.heytap.health.devicemanagerimpl.host.business;

import android.annotation.SuppressLint;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.s41;
import com.oplus.aiunit.vision.sn4;
import com.oplus.aiunit.vision.yv0;
import com.oplus.aiunit.vision.z2h;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/host/business/ReportDeviceInfoBusiness;", "Lcom/oplus/aiunit/vision/s41;", "<init>", "()V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", ExifInterface.LONGITUDE_EAST, "", IDeviceEvent.FLAG_MAC, "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "C", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "connectDeviceInfo", "originDeviceInfo", "D", "(Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
@SourceDebugExtension({"SMAP\nReportDeviceInfoBusiness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReportDeviceInfoBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/ReportDeviceInfoBusiness\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,112:1\n351#2,11:113\n*S KotlinDebug\n*F\n+ 1 ReportDeviceInfoBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/ReportDeviceInfoBusiness\n*L\n71#1:113,11\n*E\n"})
/* loaded from: classes10.dex */
public final class ReportDeviceInfoBusiness extends s41 {

    @NotNull
    public static final ReportDeviceInfoBusiness m = new ReportDeviceInfoBusiness();

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/health/devicemanagerimpl/host/business/ReportDeviceInfoBusiness$a", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/oplus/aiunit/vision/z2h;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/z2h;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends yv0<z2h<UserDeviceInfo>> {
        public final /* synthetic */ CancellableContinuation<UserDeviceInfo> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(CancellableContinuation<? super UserDeviceInfo> cancellableContinuation) {
            this.i = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(z2h<UserDeviceInfo> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            UserDeviceInfo userDeviceInfoB = result.b();
            if (userDeviceInfoB != null) {
                this.i.resumeWith(Result.m4889constructorimpl(userDeviceInfoB));
                return;
            }
            CancellableContinuation<UserDeviceInfo> cancellableContinuation = this.i;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(new IllegalStateException("loca list is empty"))));
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            super.onError(e);
            CancellableContinuation<UserDeviceInfo> cancellableContinuation = this.i;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(e)));
        }
    }

    public ReportDeviceInfoBusiness() {
        super("Report");
    }

    public final Object C(String str, Continuation<? super UserDeviceInfo> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        DMLocalDeviceManager.a.J(str).n().D0(mqh.d()).h0(oc0.b()).subscribe(new a(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void D(DMProto$ConnectDeviceInfo connectDeviceInfo, UserDeviceInfo originDeviceInfo) {
        if (connectDeviceInfo == null || originDeviceInfo == null) {
            return;
        }
        gp4.a(getTAG(), "replaceCacheData connectDeviceInfo" + connectDeviceInfo + "origin:" + originDeviceInfo);
        UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(connectDeviceInfo.getDeviceBtMac());
        if (boundDeviceInfoByMac != null) {
            DMLocalDeviceManager.a.R(boundDeviceInfoByMac);
            return;
        }
        gp4.b(m.getTAG(), "replaceCacheData not find " + d7b.a(connectDeviceInfo.getDeviceBtMac()));
    }

    public final void E(Node node) {
        BuildersKt__Builders_commonKt.launch$default(sn4.j, null, null, new ReportDeviceInfoBusiness$reportDeviceInfo$1(node, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.s41
    public void s(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        super.s(node);
        E(node);
    }
}
