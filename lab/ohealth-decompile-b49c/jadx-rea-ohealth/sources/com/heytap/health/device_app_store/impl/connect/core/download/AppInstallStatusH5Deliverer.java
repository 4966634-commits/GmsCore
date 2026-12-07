package com.heytap.health.device_app_store.impl.connect.core.download;

import androidx.core.app.NotificationCompat;
import com.heytap.health.device_app_store.impl.connect.core.download.a;
import com.oplus.aiunit.vision.cro;
import com.oplus.aiunit.vision.di0;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.vj0;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u0003J*\u0010\f\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\u0082@¢\u0006\u0004\b\f\u0010\rJ:\u0010\u0012\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInstallStatusH5Deliverer;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/AppInfo;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "", "onDeliver", "e", "(Lkotlin/jvm/functions/Function2;)V", "c", "f", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/a$a;", NotificationCompat.CATEGORY_EVENT, "", "waitJsAck", "d", "(Lkotlin/jvm/functions/Function2;Lcom/heytap/health/device_app_store/impl/connect/core/download/a$a;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppInstallStatusH5Deliverer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppInstallStatusH5Deliverer.kt\ncom/heytap/health/device_app_store/impl/connect/core/download/AppInstallStatusH5Deliverer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,93:1\n1869#2,2:94\n326#3:96\n*S KotlinDebug\n*F\n+ 1 AppInstallStatusH5Deliverer.kt\ncom/heytap/health/device_app_store/impl/connect/core/download/AppInstallStatusH5Deliverer\n*L\n42#1:94,2\n84#1:96\n*E\n"})
/* loaded from: classes10.dex */
public final class AppInstallStatusH5Deliverer {

    @NotNull
    public static final AppInstallStatusH5Deliverer a = new AppInstallStatusH5Deliverer();

    public final void c() {
        di0.a.b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f7, code lost:
    
        if (r8 != r12) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Function2<? super AppInfo, ? super b, Unit> function2, a.StatusEvent c0342a, boolean z, Continuation<? super Unit> continuation) {
        AppInstallStatusH5Deliverer$deliver$1 appInstallStatusH5Deliverer$deliver$1;
        CompletableDeferred<Unit> completableDeferred;
        Throwable th;
        Function2<? super AppInfo, ? super b, Unit> function22;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        if (continuation instanceof AppInstallStatusH5Deliverer$deliver$1) {
            appInstallStatusH5Deliverer$deliver$1 = (AppInstallStatusH5Deliverer$deliver$1) continuation;
            int i = appInstallStatusH5Deliverer$deliver$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                appInstallStatusH5Deliverer$deliver$1.label = i - Integer.MIN_VALUE;
            } else {
                appInstallStatusH5Deliverer$deliver$1 = new AppInstallStatusH5Deliverer$deliver$1(this, continuation);
            }
        }
        Object objWithTimeoutOrNull = appInstallStatusH5Deliverer$deliver$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = appInstallStatusH5Deliverer$deliver$1.label;
        try {
        } catch (CancellationException unused) {
            di0.a.c();
            JobKt.ensureActive(appInstallStatusH5Deliverer$deliver$1.get$context());
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            CompletableDeferred<Unit> completableDeferredA = z ? di0.a.a() : null;
            try {
                Result.Companion companion = Result.INSTANCE;
                CoroutineContext coroutineContextF = fw8.a.f();
                AppInstallStatusH5Deliverer$deliver$2$1 appInstallStatusH5Deliverer$deliver$2$1 = new AppInstallStatusH5Deliverer$deliver$2$1(function2, c0342a, null);
                appInstallStatusH5Deliverer$deliver$1.L$0 = SpillingKt.nullOutSpilledVariable(function2);
                appInstallStatusH5Deliverer$deliver$1.L$1 = c0342a;
                appInstallStatusH5Deliverer$deliver$1.L$2 = completableDeferredA;
                appInstallStatusH5Deliverer$deliver$1.Z$0 = z;
                appInstallStatusH5Deliverer$deliver$1.I$0 = 0;
                appInstallStatusH5Deliverer$deliver$1.label = 1;
                if (BuildersKt.withContext(coroutineContextF, appInstallStatusH5Deliverer$deliver$2$1, appInstallStatusH5Deliverer$deliver$1) != coroutine_suspended) {
                    function22 = function2;
                    completableDeferred = completableDeferredA;
                }
            } catch (Throwable th2) {
                completableDeferred = completableDeferredA;
                th = th2;
                function22 = function2;
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                if (z) {
                    AppInstallStatusH5Deliverer$deliver$gotAck$1 appInstallStatusH5Deliverer$deliver$gotAck$1 = new AppInstallStatusH5Deliverer$deliver$gotAck$1(completableDeferred, null);
                    appInstallStatusH5Deliverer$deliver$1.L$0 = SpillingKt.nullOutSpilledVariable(function22);
                    appInstallStatusH5Deliverer$deliver$1.L$1 = SpillingKt.nullOutSpilledVariable(c0342a);
                    appInstallStatusH5Deliverer$deliver$1.L$2 = SpillingKt.nullOutSpilledVariable(completableDeferred);
                    appInstallStatusH5Deliverer$deliver$1.Z$0 = z;
                    appInstallStatusH5Deliverer$deliver$1.label = 2;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(100L, appInstallStatusH5Deliverer$deliver$gotAck$1, appInstallStatusH5Deliverer$deliver$1);
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            if (objWithTimeoutOrNull == null) {
                di0.a.c();
            }
            return Unit.INSTANCE;
        }
        z = appInstallStatusH5Deliverer$deliver$1.Z$0;
        completableDeferred = (CompletableDeferred) appInstallStatusH5Deliverer$deliver$1.L$2;
        c0342a = (a.StatusEvent) appInstallStatusH5Deliverer$deliver$1.L$1;
        function22 = (Function2) appInstallStatusH5Deliverer$deliver$1.L$0;
        try {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        } catch (Throwable th3) {
            th = th3;
            Result.Companion companion22 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
            }
            if (z) {
            }
            return Unit.INSTANCE;
        }
        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            cro.b("AppInstallStatusH5Deliverer", "deliver fail " + c0342a.getAppInfo() + " " + thM4892exceptionOrNullimpl.getMessage());
            di0.a.c();
        }
        if (z && completableDeferred != null) {
            AppInstallStatusH5Deliverer$deliver$gotAck$1 appInstallStatusH5Deliverer$deliver$gotAck$12 = new AppInstallStatusH5Deliverer$deliver$gotAck$1(completableDeferred, null);
            appInstallStatusH5Deliverer$deliver$1.L$0 = SpillingKt.nullOutSpilledVariable(function22);
            appInstallStatusH5Deliverer$deliver$1.L$1 = SpillingKt.nullOutSpilledVariable(c0342a);
            appInstallStatusH5Deliverer$deliver$1.L$2 = SpillingKt.nullOutSpilledVariable(completableDeferred);
            appInstallStatusH5Deliverer$deliver$1.Z$0 = z;
            appInstallStatusH5Deliverer$deliver$1.label = 2;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(100L, appInstallStatusH5Deliverer$deliver$gotAck$12, appInstallStatusH5Deliverer$deliver$1);
        }
        return Unit.INSTANCE;
    }

    public final void e(@NotNull Function2<? super AppInfo, ? super b, Unit> onDeliver) {
        Intrinsics.checkNotNullParameter(onDeliver, "onDeliver");
        BuildersKt__Builders_commonKt.launch$default(vj0.j, null, null, new AppInstallStatusH5Deliverer$init$1(onDeliver, null), 3, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f1, code lost:
    
        if (r1.d(r13, r12, true, r0) == r14) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Function2<? super AppInfo, ? super b, Unit> function2, Continuation<? super Unit> continuation) {
        AppInstallStatusH5Deliverer$processQueue$1 appInstallStatusH5Deliverer$processQueue$1;
        Iterator it;
        Iterable iterable;
        int i;
        a aVar;
        if (continuation instanceof AppInstallStatusH5Deliverer$processQueue$1) {
            appInstallStatusH5Deliverer$processQueue$1 = (AppInstallStatusH5Deliverer$processQueue$1) continuation;
            int i2 = appInstallStatusH5Deliverer$processQueue$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                appInstallStatusH5Deliverer$processQueue$1.label = i2 - Integer.MIN_VALUE;
            } else {
                appInstallStatusH5Deliverer$processQueue$1 = new AppInstallStatusH5Deliverer$processQueue$1(this, continuation);
            }
        }
        Object obj = appInstallStatusH5Deliverer$processQueue$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = appInstallStatusH5Deliverer$processQueue$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            List<a.StatusEvent> listY = a.a.y();
            it = listY.iterator();
            iterable = listY;
            i = 0;
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    aVar = a.a;
                    if (aVar.n()) {
                        aVar.u();
                    }
                    return Unit.INSTANCE;
                }
                function2 = (Function2) appInstallStatusH5Deliverer$processQueue$1.L$0;
                ResultKt.throwOnFailure(obj);
                a.StatusEvent c0342aR = a.a.r();
                if (c0342aR != null) {
                    AppInstallStatusH5Deliverer appInstallStatusH5Deliverer = a;
                    appInstallStatusH5Deliverer$processQueue$1.L$0 = SpillingKt.nullOutSpilledVariable(function2);
                    appInstallStatusH5Deliverer$processQueue$1.L$1 = SpillingKt.nullOutSpilledVariable(c0342aR);
                    appInstallStatusH5Deliverer$processQueue$1.L$2 = null;
                    appInstallStatusH5Deliverer$processQueue$1.L$3 = null;
                    appInstallStatusH5Deliverer$processQueue$1.L$4 = null;
                    appInstallStatusH5Deliverer$processQueue$1.I$0 = 0;
                    appInstallStatusH5Deliverer$processQueue$1.label = 3;
                }
                aVar = a.a;
                if (aVar.n()) {
                }
                return Unit.INSTANCE;
            }
            int i4 = appInstallStatusH5Deliverer$processQueue$1.I$0;
            it = (Iterator) appInstallStatusH5Deliverer$processQueue$1.L$2;
            iterable = (Iterable) appInstallStatusH5Deliverer$processQueue$1.L$1;
            Function2<? super AppInfo, ? super b, Unit> function22 = (Function2) appInstallStatusH5Deliverer$processQueue$1.L$0;
            ResultKt.throwOnFailure(obj);
            i = i4;
            function2 = function22;
        }
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                a.StatusEvent c0342a = (a.StatusEvent) next;
                AppInstallStatusH5Deliverer appInstallStatusH5Deliverer2 = a;
                appInstallStatusH5Deliverer$processQueue$1.L$0 = function2;
                appInstallStatusH5Deliverer$processQueue$1.L$1 = SpillingKt.nullOutSpilledVariable(iterable);
                appInstallStatusH5Deliverer$processQueue$1.L$2 = it;
                appInstallStatusH5Deliverer$processQueue$1.L$3 = SpillingKt.nullOutSpilledVariable(next);
                appInstallStatusH5Deliverer$processQueue$1.L$4 = SpillingKt.nullOutSpilledVariable(c0342a);
                appInstallStatusH5Deliverer$processQueue$1.I$0 = i;
                appInstallStatusH5Deliverer$processQueue$1.I$1 = 0;
                appInstallStatusH5Deliverer$processQueue$1.label = 1;
                if (appInstallStatusH5Deliverer2.d(function2, c0342a, false, appInstallStatusH5Deliverer$processQueue$1) == coroutine_suspended) {
                    break;
                }
            } else {
                a.StatusEvent c0342aQ = a.a.q();
                if (c0342aQ != null) {
                    AppInstallStatusH5Deliverer appInstallStatusH5Deliverer3 = a;
                    appInstallStatusH5Deliverer$processQueue$1.L$0 = function2;
                    appInstallStatusH5Deliverer$processQueue$1.L$1 = SpillingKt.nullOutSpilledVariable(c0342aQ);
                    appInstallStatusH5Deliverer$processQueue$1.L$2 = null;
                    appInstallStatusH5Deliverer$processQueue$1.L$3 = null;
                    appInstallStatusH5Deliverer$processQueue$1.L$4 = null;
                    appInstallStatusH5Deliverer$processQueue$1.I$0 = 0;
                    appInstallStatusH5Deliverer$processQueue$1.label = 2;
                    if (appInstallStatusH5Deliverer3.d(function2, c0342aQ, false, appInstallStatusH5Deliverer$processQueue$1) != coroutine_suspended) {
                    }
                }
            }
        }
        return coroutine_suspended;
    }
}
