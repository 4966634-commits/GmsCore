package com.heytap.health.devicemanagerimpl.host;

import android.text.TextUtils;
import com.heytap.health.devicemanager.client.params.DMParams;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.lock.LockList;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.fp4;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.kk3;
import com.oplus.aiunit.vision.nvc;
import com.oplus.aiunit.vision.ur5;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicemanagerimpl.host.HDM2Connect$connect$1", f = "HDM2Connect.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1}, l = {347, 359}, m = "invokeSuspend", n = {"delay", "$this$readLock$iv", "tag$iv", "it", "info", "$i$f$readLock", "$i$a$-readLock-HDM2Connect$connect$1$1", "$i$a$-runCatching-HDM2Connect$connect$1$1$1", "delay"}, s = {"L$0", "L$1", "L$2", "L$6", "L$7", "I$0", "I$1", "I$2", "L$0"})
@SourceDebugExtension({"SMAP\nHDM2Connect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HDM2Connect.kt\ncom/heytap/health/devicemanagerimpl/host/HDM2Connect$connect$1\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,605:1\n29#2,4:606\n34#2,3:611\n1#3:610\n*S KotlinDebug\n*F\n+ 1 HDM2Connect.kt\ncom/heytap/health/devicemanagerimpl/host/HDM2Connect$connect$1\n*L\n338#1:606,4\n338#1:611,3\n*E\n"})
/* loaded from: classes10.dex */
public final class HDM2Connect$connect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DMParams $params;
    final /* synthetic */ String $reason;
    final /* synthetic */ UserDeviceInfo $this_connect;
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
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ HDM2Connect this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HDM2Connect$connect$1(HDM2Connect hDM2Connect, UserDeviceInfo userDeviceInfo, String str, DMParams dMParams, Continuation<? super HDM2Connect$connect$1> continuation) {
        super(2, continuation);
        this.this$0 = hDM2Connect;
        this.$this_connect = userDeviceInfo;
        this.$reason = str;
        this.$params = dMParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4(HDM2Connect hDM2Connect, UserDeviceInfo userDeviceInfo, String str, DMParams dMParams, DeviceModel deviceModel) {
        if (deviceModel.F7()) {
            String strP7 = deviceModel.p7();
            String deviceUniqueId = userDeviceInfo.getDeviceUniqueId();
            Intrinsics.checkNotNullExpressionValue(deviceUniqueId, "getDeviceUniqueId(...)");
            hDM2Connect.connectDeviceBleOnly(strP7, deviceUniqueId, str);
        } else {
            Node node = null;
            Node nodeA = TextUtils.isEmpty(userDeviceInfo.getBleMac()) ? nvc.a(deviceModel.p7(), userDeviceInfo.getDeviceUniqueId(), null) : nvc.a(deviceModel.p7(), userDeviceInfo.getDeviceUniqueId(), userDeviceInfo.getBleMac());
            if (nodeA != null) {
                gp4.d(hDM2Connect.TAG, "connect device role " + userDeviceInfo.getDeviceRole());
                nodeA.putRole(userDeviceInfo.isSecondary() ? 2 : 1);
                node = nodeA;
            }
            hDM2Connect.connectDeviceByNode(userDeviceInfo, node, dMParams.getReason());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HDM2Connect$connect$1(this.this$0, this.$this_connect, this.$reason, this.$params, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ac, code lost:
    
        if (r4.isConnect() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b2, code lost:
    
        if (r4.isConnecting() != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b9, code lost:
    
        r9.element = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bb, code lost:
    
        r0 = kotlin.Result.INSTANCE;
        r0 = new com.heytap.health.devicemanagerimpl.host.HDM2Connect$connect$1$1$1$1(r12, r4, r11, null);
        r17.L$0 = r9;
        r17.L$1 = r15;
        r17.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14);
        r17.L$3 = r13;
        r17.L$4 = r12;
        r17.L$5 = r11;
        r17.L$6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10);
        r17.L$7 = r4;
        r17.L$8 = r8;
        r17.I$0 = r7;
        r17.I$1 = r6;
        r17.I$2 = 0;
        r17.label = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e5, code lost:
    
        r18 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ed, code lost:
    
        if (kotlinx.coroutines.TimeoutKt.withTimeout(5000, r0, r17) != r2) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00f1, code lost:
    
        r3 = r9;
        r9 = r18;
        r15 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00fd, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00fe, code lost:
    
        r3 = r9;
        r9 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0102, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0103, code lost:
    
        r18 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0146, code lost:
    
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0148, code lost:
    
        r15.readUnLock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x014d, code lost:
    
        if (r9.element == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x014f, code lost:
    
        r17.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9);
        r17.L$1 = null;
        r17.L$2 = null;
        r17.L$3 = null;
        r17.L$4 = null;
        r17.L$5 = null;
        r17.L$6 = null;
        r17.L$7 = null;
        r17.L$8 = null;
        r17.label = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x016e, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(androidx.compose.foundation.BasicTooltipDefaults.TooltipDuration, r17) != r2) goto L55;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0092 A[Catch: all -> 0x00b5, TryCatch #1 {all -> 0x00b5, blocks: (B:44:0x0110, B:46:0x0116, B:17:0x008b, B:19:0x0092, B:21:0x00a8, B:23:0x00ae, B:43:0x0106, B:28:0x00b9, B:49:0x0146), top: B:62:0x0116 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0146 A[EDGE_INSN: B:72:0x0146->B:49:0x0146 BREAK  A[LOOP:0: B:17:0x008b->B:48:0x0143], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [com.oplus.aiunit.vision.fp4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v7, types: [com.oplus.aiunit.vision.fp4] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00f1 -> B:66:0x00f4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0106 -> B:44:0x0110). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        LockList<UserDeviceInfo> mDeviceInfos;
        UserDeviceInfo userDeviceInfo;
        HDM2Connect hDM2Connect;
        Iterator<UserDeviceInfo> it;
        String str;
        int i;
        LockList<UserDeviceInfo> lockList;
        String str2;
        int i2;
        Ref.BooleanRef booleanRef;
        ?? r15;
        Ref.BooleanRef booleanRef2;
        Throwable th;
        Object objM4889constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        ?? r5 = 1;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
            mDeviceInfos = this.this$0.getMDeviceInfos();
            UserDeviceInfo userDeviceInfo2 = this.$this_connect;
            HDM2Connect hDM2Connect2 = this.this$0;
            String str3 = this.$reason;
            try {
                mDeviceInfos.readLock();
                Iterator<UserDeviceInfo> it2 = mDeviceInfos.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                LockList<UserDeviceInfo> lockList2 = mDeviceInfos;
                userDeviceInfo = userDeviceInfo2;
                hDM2Connect = hDM2Connect2;
                it = it2;
                str = "connect";
                i = 0;
                lockList = lockList2;
                str2 = str3;
                i2 = 0;
                booleanRef = booleanRef3;
                r15 = lockList2;
                while (true) {
                    if (!it.hasNext()) {
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                mDeviceInfos.readUnLock();
                throw th;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kk3 kk3VarE = ur5.e(this.$this_connect.getModel());
            final HDM2Connect hDM2Connect3 = this.this$0;
            final UserDeviceInfo userDeviceInfo3 = this.$this_connect;
            final String str4 = this.$reason;
            final DMParams dMParams = this.$params;
            kk3VarE.a(new Function1() { // from class: com.heytap.health.devicemanagerimpl.host.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return HDM2Connect$connect$1.invokeSuspend$lambda$4(hDM2Connect3, userDeviceInfo3, str4, dMParams, (DeviceModel) obj2);
                }
            });
            return Unit.INSTANCE;
        }
        i2 = this.I$1;
        i = this.I$0;
        it = (Iterator) this.L$8;
        UserDeviceInfo userDeviceInfo4 = (UserDeviceInfo) this.L$7;
        lockList = (LockList) this.L$6;
        str2 = (String) this.L$5;
        hDM2Connect = (HDM2Connect) this.L$4;
        userDeviceInfo = (UserDeviceInfo) this.L$3;
        str = (String) this.L$2;
        r15 = (fp4) this.L$1;
        Ref.BooleanRef booleanRef4 = (Ref.BooleanRef) this.L$0;
        try {
            ResultKt.throwOnFailure(obj);
            booleanRef2 = booleanRef4;
            r15 = r15;
        } catch (Throwable th3) {
            th = th3;
            booleanRef2 = booleanRef4;
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            r15 = r15;
            if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
            }
            booleanRef = booleanRef2;
            r5 = 1;
            r15 = r15;
            while (true) {
                if (!it.hasNext()) {
                }
            }
            return coroutine_suspended;
        }
        try {
        } catch (Throwable th4) {
            th = th4;
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            r15 = r15;
            if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
            }
            booleanRef = booleanRef2;
            r5 = 1;
            r15 = r15;
            while (true) {
                if (!it.hasNext()) {
                }
            }
            return coroutine_suspended;
        }
        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        r15 = r15;
        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
            try {
                gp4.b(hDM2Connect.TAG, "disconnect " + d7b.a(userDeviceInfo4.getMac()) + " timeout,reason:" + str2);
            } catch (Throwable th5) {
                th = th5;
                mDeviceInfos = r15;
                mDeviceInfos.readUnLock();
                throw th;
            }
        }
        booleanRef = booleanRef2;
        r5 = 1;
        r15 = r15;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            UserDeviceInfo next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            UserDeviceInfo userDeviceInfo5 = next;
            if (!UserDeviceInfo.isSameDevice(userDeviceInfo5, userDeviceInfo.getMac())) {
                break;
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HDM2Connect$connect$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
