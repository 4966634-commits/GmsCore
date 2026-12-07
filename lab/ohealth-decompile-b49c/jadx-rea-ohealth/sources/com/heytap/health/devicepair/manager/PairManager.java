package com.heytap.health.devicepair.manager;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import com.heytap.health.devicepair.manager.PairManager;
import com.heytap.health.devicepair.manager.ResultData;
import com.heytap.health.devicepair.manager.task.TaskCheckSsoid;
import com.heytap.health.devicepair.manager.task.TaskConnectDevice;
import com.heytap.health.devicepair.manager.task.iwatch.TaskIWatchConnectDevice;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.yx1;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\t2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\t¢\u0006\u0004\b \u0010\rJ\u0017\u0010!\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\u0013J\u0017\u0010\"\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\"\u0010\u0013J\u0017\u0010#\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010\u0013J\u000f\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010\rJ\u000f\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R!\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/heytap/health/devicepair/manager/PairManager;", "", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;)V", "", "Lcom/heytap/health/devicepair/manager/a;", "tasks", "", "d", "(Ljava/util/List;)V", "t", "()V", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/devicepair/manager/ResultData;", "resultData", "g", "(Lcom/heytap/health/devicepair/manager/ResultData;)V", "Lkotlin/Function1;", "resetResultCallback", "r", "(Lkotlin/jvm/functions/Function1;)V", "", "gmsAssociate", "n", "(Lcom/heytap/health/devicepair/manager/ResultData;Z)V", "Lcom/heytap/health/devicepair/manager/PairManager$a;", "pairCallback", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/devicepair/manager/PairManager$a;)V", "f", "k", "j", CmcdData.OBJECT_TYPE_MANIFEST, "q", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/devicepair/manager/PairContext;", "", "b", "Ljava/lang/String;", "TAG", "c", "Lcom/heytap/health/devicepair/manager/PairManager$a;", "Ljava/util/LinkedList;", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/util/LinkedList;", "pairTasks", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPairManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PairManager.kt\ncom/heytap/health/devicepair/manager/PairManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,293:1\n1869#2,2:294\n1869#2,2:296\n*S KotlinDebug\n*F\n+ 1 PairManager.kt\ncom/heytap/health/devicepair/manager/PairManager\n*L\n50#1:294,2\n247#1:296,2\n*E\n"})
/* loaded from: classes10.dex */
public final class PairManager {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final PairContext pairContext;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public a pairCallback;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy pairTasks;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/devicepair/manager/PairManager$a;", "", "Lcom/heytap/health/devicepair/manager/ResultData;", "resultData", "", "p5", "(Lcom/heytap/health/devicepair/manager/ResultData;)V", "E6", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void E6(@NotNull ResultData resultData);

        void p5(@NotNull ResultData resultData);
    }

    public PairManager(@NotNull PairContext pairContext) {
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        this.pairContext = pairContext;
        this.TAG = "PairManager";
        this.pairTasks = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.z6e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PairManager.p();
            }
        });
    }

    public static final Unit l(PairManager pairManager, ResultData resultData) {
        try {
            gp4.d(pairManager.TAG, "pair handle finish result " + resultData);
            if (resultData.b()) {
                pairManager.m(resultData);
            } else {
                if (!ml0.s()) {
                    iin.d(resultData.getPairExpandBean().getMsg());
                }
                if (resultData.c() == 0) {
                    pairManager.j(resultData);
                }
            }
        } catch (Exception e) {
            gp4.b(pairManager.TAG, "notify error!!!" + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    public static final boolean o(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.S5();
    }

    public static final LinkedList p() {
        return new LinkedList();
    }

    public final void d(@NotNull List<? extends com.heytap.health.devicepair.manager.a> tasks) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        i().clear();
        i().addAll(tasks);
        com.heytap.health.devicepair.manager.a aVar = null;
        for (com.heytap.health.devicepair.manager.a aVar2 : i()) {
            if (aVar != null) {
                aVar2.n(aVar);
                aVar.m(aVar2);
            }
            aVar = aVar2;
        }
    }

    public final void e() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        ResultData taskResultData;
        ResultData taskResultData2;
        ResultData.PairExpandBean pairExpandBean;
        String msg;
        Iterator<com.heytap.health.devicepair.manager.a> it = i().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        boolean z2 = false;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.heytap.health.devicepair.manager.a next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            com.heytap.health.devicepair.manager.a aVar = next;
            if (Intrinsics.areEqual(aVar.getClass(), TaskIWatchConnectDevice.class) && (taskResultData2 = aVar.getTaskResultData()) != null && (pairExpandBean = taskResultData2.getPairExpandBean()) != null && (msg = pairExpandBean.getMsg()) != null && StringsKt.startsWith$default(msg, "-10001", false, 2, (Object) null)) {
                gp4.b(this.TAG, "checkPairState iwatch reject pair by user");
                z = false;
                z2 = true;
                break;
            }
            if (Intrinsics.areEqual(aVar.getClass(), TaskConnectDevice.class)) {
                com.heytap.health.devicepair.manager.a preTask = aVar.getPreTask();
                z2 = (preTask == null || (taskResultData = preTask.getTaskResultData()) == null || !taskResultData.b()) ? false : true;
            }
            if (z2 && aVar.j()) {
                ResultData taskResultData3 = aVar.getTaskResultData();
                if (taskResultData3 == null || !taskResultData3.b()) {
                    break;
                } else {
                    z = true;
                }
            }
        }
        z = false;
        gp4.d(this.TAG, "checkPairState bindSuccess:" + z + " isExeConnect:" + z2);
        if (!z2 || z) {
            return;
        }
        n(ResultData.Companion.b(ResultData.INSTANCE, 0, new ResultData.PairExpandBean(ResultData.PairFailType.NORMAL, "PairActivity Finish"), 1, null), this.pairContext.getPairParams().getGmsAssociate());
    }

    public final void f() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        e();
        q();
    }

    public final void g(@NotNull ResultData resultData) {
        Intrinsics.checkNotNullParameter(resultData, "resultData");
        this.pairContext.s(resultData);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0080 A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:13:0x003a, B:38:0x0105, B:24:0x007a, B:26:0x0080, B:30:0x00be, B:32:0x00df, B:34:0x00e5, B:43:0x012c, B:20:0x0056, B:23:0x006c), top: B:48:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00df A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:13:0x003a, B:38:0x0105, B:24:0x007a, B:26:0x0080, B:30:0x00be, B:32:0x00df, B:34:0x00e5, B:43:0x012c, B:20:0x0056, B:23:0x006c), top: B:48:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0104 -> B:38:0x0105). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0128 -> B:24:0x007a). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(@NotNull Continuation<? super Unit> continuation) {
        PairManager$executeTask$1 pairManager$executeTask$1;
        Iterator<com.heytap.health.devicepair.manager.a> it;
        ResultData resultData;
        Object obj;
        Iterator<com.heytap.health.devicepair.manager.a> it2;
        com.heytap.health.devicepair.manager.a aVar;
        ResultData resultData2;
        if (continuation instanceof PairManager$executeTask$1) {
            pairManager$executeTask$1 = (PairManager$executeTask$1) continuation;
            int i = pairManager$executeTask$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                pairManager$executeTask$1.label = i - Integer.MIN_VALUE;
            } else {
                pairManager$executeTask$1 = new PairManager$executeTask$1(this, continuation);
            }
        }
        Object obj2 = pairManager$executeTask$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = pairManager$executeTask$1.label;
        try {
        } catch (Exception e) {
            gp4.b(this.TAG, "interceptors for error!!!" + e.getMessage());
            k(ResultData.Companion.b(ResultData.INSTANCE, 0, new ResultData.PairExpandBean(ResultData.PairFailType.OTHER, "pair manager fore catch " + e.getMessage()), 1, null));
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            ResultData resultDataB = ResultData.Companion.b(ResultData.INSTANCE, 0, new ResultData.PairExpandBean(ResultData.PairFailType.OTHER, "default faile"), 1, null);
            it = i().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            resultData = resultDataB;
            if (it.hasNext()) {
            }
            k(resultData);
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) pairManager$executeTask$1.L$1;
            ResultKt.throwOnFailure(obj2);
            Object obj3 = obj2;
            resultData = (ResultData) obj3;
            gp4.d(this.TAG, "pair handle pauseResult:" + resultData);
            if (resultData.b()) {
                if (it.hasNext()) {
                    com.heytap.health.devicepair.manager.a next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    com.heytap.health.devicepair.manager.a aVar2 = next;
                    gp4.d(this.TAG, "pair handle curr execute:" + aVar2.getTAG());
                    pairManager$executeTask$1.L$0 = SpillingKt.nullOutSpilledVariable(resultData);
                    pairManager$executeTask$1.L$1 = it;
                    pairManager$executeTask$1.L$2 = aVar2;
                    pairManager$executeTask$1.L$3 = null;
                    pairManager$executeTask$1.label = 1;
                    Object objA = aVar2.a(pairManager$executeTask$1);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Iterator<com.heytap.health.devicepair.manager.a> it3 = it;
                    aVar = aVar2;
                    obj = objA;
                    it2 = it3;
                    resultData2 = (ResultData) obj;
                    aVar.o(resultData2);
                    gp4.d(this.TAG, "pair handle execute result:" + resultData2);
                    if (resultData2.b()) {
                        resultData = resultData2;
                        it = it2;
                        if (it.hasNext()) {
                        }
                    } else {
                        if (resultData2.getNeedPause()) {
                            PairContext pairContext = this.pairContext;
                            pairManager$executeTask$1.L$0 = SpillingKt.nullOutSpilledVariable(resultData);
                            pairManager$executeTask$1.L$1 = it2;
                            pairManager$executeTask$1.L$2 = SpillingKt.nullOutSpilledVariable(aVar);
                            pairManager$executeTask$1.L$3 = SpillingKt.nullOutSpilledVariable(resultData2);
                            pairManager$executeTask$1.label = 2;
                            Object objQ = pairContext.q(pairManager$executeTask$1);
                            if (objQ != coroutine_suspended) {
                                it = it2;
                                obj3 = objQ;
                                resultData = (ResultData) obj3;
                                gp4.d(this.TAG, "pair handle pauseResult:" + resultData);
                                if (resultData.b()) {
                                }
                            }
                            return coroutine_suspended;
                        }
                        resultData = resultData2;
                    }
                }
            }
            k(resultData);
            return Unit.INSTANCE;
        }
        aVar = (com.heytap.health.devicepair.manager.a) pairManager$executeTask$1.L$2;
        it2 = (Iterator) pairManager$executeTask$1.L$1;
        resultData = (ResultData) pairManager$executeTask$1.L$0;
        ResultKt.throwOnFailure(obj2);
        obj = obj2;
        resultData2 = (ResultData) obj;
        aVar.o(resultData2);
        gp4.d(this.TAG, "pair handle execute result:" + resultData2);
        if (resultData2.b()) {
        }
    }

    public final LinkedList<com.heytap.health.devicepair.manager.a> i() {
        return (LinkedList) this.pairTasks.getValue();
    }

    public final void j(ResultData resultData) {
        a aVar = this.pairCallback;
        if (aVar != null) {
            aVar.E6(resultData);
        }
    }

    public final void k(final ResultData resultData) {
        if (this.pairCallback == null) {
            gp4.b(this.TAG, "pairCallback == null");
        } else {
            this.pairContext.p(new Function0() { // from class: com.oplus.aiunit.vision.b7e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PairManager.l(this.i, resultData);
                }
            });
        }
    }

    public final void m(ResultData resultData) {
        a aVar = this.pairCallback;
        if (aVar != null) {
            aVar.p5(resultData);
        }
    }

    public final void n(@NotNull ResultData resultData, boolean gmsAssociate) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(resultData, "resultData");
        if (StringsKt.startsWith$default(resultData.getPairExpandBean().getMsg(), "-10001", false, 2, (Object) null)) {
            gp4.d(this.TAG, "pairFailToClean Igonre for Iwatch");
            return;
        }
        String id = this.pairContext.getPairParams().getId();
        String model = this.pairContext.getPairParams().getModel();
        DMLocalDeviceManager.a.z(id).n().c();
        ip4 ip4Var = lo4.managerApi;
        ip4Var.disconnectDeviceByMac(new DMPairParams(id, model, "pairmanager pair faile : " + resultData.getPairExpandBean().getMsg(), 0, null, null, null, 120, null));
        ip4Var.w(id, model, "pairmanager pair faile : " + resultData.getPairExpandBean().getMsg());
        ip4Var.deleteDeviceByMac(id);
        if (!((Boolean) ur5.e(this.pairContext.getPairParams().getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.a7e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PairManager.o((DeviceModel) obj));
            }
        })).booleanValue()) {
            yx1.a.m(id);
        } else {
            if (gmsAssociate) {
                return;
            }
            yx1.a.m(id);
        }
    }

    public final void q() {
        Iterator<T> it = i().iterator();
        while (it.hasNext()) {
            ((com.heytap.health.devicepair.manager.a) it.next()).k();
        }
        this.pairCallback = null;
        this.pairContext.r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(@NotNull Function1<? super ResultData, Unit> resetResultCallback) {
        Intrinsics.checkNotNullParameter(resetResultCallback, "resetResultCallback");
        new TaskCheckSsoid(this.pairContext, null, 2, 0 == true ? 1 : 0).w(1, resetResultCallback);
    }

    public final void s(@NotNull a pairCallback) {
        Intrinsics.checkNotNullParameter(pairCallback, "pairCallback");
        this.pairCallback = pairCallback;
    }

    public final void t() {
        gp4.d(this.TAG, "start pair " + this.pairContext.getPairParams());
        if (this.pairContext.getPairParams().getId().length() == 0 || this.pairContext.getPairParams().getModel().length() == 0) {
            return;
        }
        this.pairContext.x(new PairManager$startPair$1(this, null));
    }
}
