package com.heytap.health.devicemanagerimpl.host.business;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.devicemanager.lock.LocKDMHashSet;
import com.heytap.health.devicemanager.manager.IDeviceManager;
import com.heytap.health.devicemanager.processor.bean.PrivacyPolicyBean;
import com.heytap.health.protocol.dm.DMProto$PrivacyPolicyInfo;
import com.oplus.aiunit.vision.f5c;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ifi;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nye;
import com.oplus.aiunit.vision.s41;
import com.oplus.aiunit.vision.sn4;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.zb1;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0018\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0 H\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001b0 H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010&\u001a\u00020\f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0 H\u0002¢\u0006\u0004\b&\u0010#J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001b0 H\u0002¢\u0006\u0004\b'\u0010%R\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001b0 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u0010.\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\b\u0010-R\u0014\u00100\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u0010-R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00106¨\u00068"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/host/business/PrivacyPolicyBusiness;", "Lcom/oplus/aiunit/vision/s41;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/devicemanager/manager/IDeviceManager;", "manager", TtmlNode.TAG_P, "(Landroid/content/Context;Lcom/heytap/health/devicemanager/manager/IDeviceManager;)Lcom/oplus/aiunit/vision/s41;", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "w", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "reason", "N", "(Ljava/lang/String;)V", "Q", "Lcom/heytap/health/devicemanager/processor/bean/PrivacyPolicyBean;", "bean", "", "M", "(Lcom/heytap/health/devicemanager/processor/bean/PrivacyPolicyBean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/devicemanager/lock/LocKDMHashSet;", "set", "P", "(Lcom/heytap/health/devicemanager/lock/LocKDMHashSet;)V", "L", "()Lcom/heytap/health/devicemanager/lock/LocKDMHashSet;", UserInfo.SEX_OTHER, "K", "n", "Lcom/heytap/health/devicemanager/lock/LocKDMHashSet;", "mPrivacyPolicyBeanReportSet", "o", "mPrivacyPolicyBeanAlreadyReportSet", "Ljava/lang/String;", "REASON_TYPE_INIT", "q", "REASON_TYPE_RECEIVE", "", "r", "Ljava/lang/Object;", "retryTaskId", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "coroutineDispatcher", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
@SourceDebugExtension({"SMAP\nPrivacyPolicyBusiness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyPolicyBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/PrivacyPolicyBusiness\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n*L\n1#1,237:1\n351#2,11:238\n17#3,9:249\n*S KotlinDebug\n*F\n+ 1 PrivacyPolicyBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/PrivacyPolicyBusiness\n*L\n173#1:238,11\n199#1:249,9\n*E\n"})
/* loaded from: classes10.dex */
public final class PrivacyPolicyBusiness extends s41 {

    @NotNull
    public static final PrivacyPolicyBusiness m = new PrivacyPolicyBusiness();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static LocKDMHashSet<PrivacyPolicyBean> mPrivacyPolicyBeanReportSet = new LocKDMHashSet<>();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static LocKDMHashSet<PrivacyPolicyBean> mPrivacyPolicyBeanAlreadyReportSet = new LocKDMHashSet<>();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final String REASON_TYPE_INIT = "reason_type_init";

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final String REASON_TYPE_RECEIVE = "reason_type_receive";

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public static Object retryTaskId;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final ExecutorCoroutineDispatcher coroutineDispatcher;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/devicemanagerimpl/host/business/PrivacyPolicyBusiness$a", "Lcom/oplus/aiunit/vision/zb1;", "", "result", "", "b", "(Ljava/lang/Object;)V", "", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Throwable;)V", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends zb1<Object> {
        public final /* synthetic */ CancellableContinuation<Boolean> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(CancellableContinuation<? super Boolean> cancellableContinuation) {
            this.i = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.zb1
        public void a(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            CancellableContinuation<Boolean> cancellableContinuation = this.i;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(e)));
        }

        @Override // com.oplus.aiunit.vision.zb1
        public void b(Object result) {
            CancellableContinuation<Boolean> cancellableContinuation = this.i;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
        }
    }

    static {
        ExecutorService executorServiceE = iw8.e("Privacy");
        Intrinsics.checkNotNullExpressionValue(executorServiceE, "newSingleThreadExecutor(...)");
        coroutineDispatcher = ExecutorsKt.from(executorServiceE);
    }

    public PrivacyPolicyBusiness() {
        super("Privacy");
    }

    public final LocKDMHashSet<PrivacyPolicyBean> K() {
        String strC = ifi.c(l(), "PRIVACY_POLICY_ALREADY_REPORT_SET");
        if (strC == null) {
            strC = "";
        }
        LocKDMHashSet<PrivacyPolicyBean> locKDMHashSet = (LocKDMHashSet) new Gson().fromJson(strC, new TypeToken<LocKDMHashSet<PrivacyPolicyBean>>() { // from class: com.heytap.health.devicemanagerimpl.host.business.PrivacyPolicyBusiness$getPrivacyPolicyAlreadyReportSet$1
        }.getType());
        return locKDMHashSet == null ? new LocKDMHashSet<>() : locKDMHashSet;
    }

    public final LocKDMHashSet<PrivacyPolicyBean> L() {
        String strC = ifi.c(l(), "privacy_policy_report_set");
        if (strC == null) {
            strC = "";
        }
        LocKDMHashSet<PrivacyPolicyBean> locKDMHashSet = (LocKDMHashSet) new Gson().fromJson(strC, new TypeToken<LocKDMHashSet<PrivacyPolicyBean>>() { // from class: com.heytap.health.devicemanagerimpl.host.business.PrivacyPolicyBusiness$getPrivacyPolicyReportSet$1
        }.getType());
        return locKDMHashSet == null ? new LocKDMHashSet<>() : locKDMHashSet;
    }

    public final Object M(PrivacyPolicyBean privacyPolicyBean, Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        nye.b("privacyWatch", GsonUtil.e(privacyPolicyBean)).subscribe(new a(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void N(String reason) {
        BuildersKt__Builders_commonKt.launch$default(sn4.j, null, null, new PrivacyPolicyBusiness$reportPrivacyPolicy$1(reason, null), 3, null);
    }

    public final void O(LocKDMHashSet<PrivacyPolicyBean> set) {
        ifi.g(l(), "PRIVACY_POLICY_ALREADY_REPORT_SET", GsonUtil.e(set));
    }

    public final void P(LocKDMHashSet<PrivacyPolicyBean> set) {
        ifi.g(l(), "privacy_policy_report_set", GsonUtil.e(set));
    }

    public final void Q(String reason) {
        BuildersKt__Builders_commonKt.launch$default(sn4.j, coroutineDispatcher, null, new PrivacyPolicyBusiness$sendAlreadyReportPrivacy$1(reason, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.s41
    @NotNull
    public s41 p(@NotNull Context context, @NotNull IDeviceManager manager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(manager, "manager");
        s41 s41VarP = super.p(context, manager);
        PrivacyPolicyBusiness privacyPolicyBusiness = m;
        mPrivacyPolicyBeanAlreadyReportSet = privacyPolicyBusiness.K();
        LocKDMHashSet<PrivacyPolicyBean> locKDMHashSetL = privacyPolicyBusiness.L();
        mPrivacyPolicyBeanReportSet = locKDMHashSetL;
        if (!locKDMHashSetL.isEmpty()) {
            privacyPolicyBusiness.N(REASON_TYPE_INIT);
        }
        return s41VarP;
    }

    @Override // com.oplus.aiunit.vision.s41
    public void s(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        super.s(node);
        Q("onDeviceBondConnected");
    }

    @Override // com.oplus.aiunit.vision.s41
    public void w(@NotNull tq5.c role, @NotNull String mac, @NotNull MessageEvent event) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        super.w(role, mac, event);
        if (f5c.i(event)) {
            lo4.devicePrimary.messageApi.a(mac, new MessageEvent(event.getServiceId(), event.getCommandId(), null));
            DMProto$PrivacyPolicyInfo from = DMProto$PrivacyPolicyInfo.parseFrom(event.getData());
            long clickTime = from.getClickTime();
            String version = from.getVersion();
            if (version == null) {
                version = "";
            }
            String sn = from.getSn();
            PrivacyPolicyBean privacyPolicyBean = new PrivacyPolicyBean(clickTime, version, sn != null ? sn : "");
            gp4.a(getTAG(), "policyInfo:" + privacyPolicyBean);
            LocKDMHashSet<PrivacyPolicyBean> locKDMHashSet = mPrivacyPolicyBeanReportSet;
            try {
                locKDMHashSet.writeLock();
                mPrivacyPolicyBeanReportSet.add(privacyPolicyBean);
                m.P(mPrivacyPolicyBeanReportSet);
                Unit unit = Unit.INSTANCE;
                locKDMHashSet.writeUnLock();
                N(REASON_TYPE_RECEIVE);
            } catch (Throwable th) {
                locKDMHashSet.writeUnLock();
                throw th;
            }
        }
    }
}
