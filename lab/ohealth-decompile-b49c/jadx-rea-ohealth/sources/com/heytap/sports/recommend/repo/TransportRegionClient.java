package com.heytap.sports.recommend.repo;

import android.os.IBinder;
import android.os.RemoteException;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.recommend.IRecommendAidl;
import com.heytap.sports.recommend.IRecommendRegionCB;
import com.heytap.sports.recommend.service.AiCoachRegionState;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ \u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/recommend/repo/TransportRegionClient;", "", "", "timeoutMillis", "Lkotlin/Function0;", "Lcom/heytap/sports/recommend/IRecommendAidl;", "serviceProvider", "<init>", "(JLkotlin/jvm/functions/Function0;)V", "", "accountCountry", "requestScope", "Lcom/heytap/sports/recommend/service/AiCoachRegionState;", "f", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "Lkotlin/jvm/functions/Function0;", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransportRegionClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransportRegionClient.kt\ncom/heytap/sports/recommend/repo/TransportRegionClient\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n351#2,9:72\n360#2,2:82\n1#3:81\n*S KotlinDebug\n*F\n+ 1 TransportRegionClient.kt\ncom/heytap/sports/recommend/repo/TransportRegionClient\n*L\n29#1:72,9\n29#1:82,2\n*E\n"})
/* loaded from: classes7.dex */
public final class TransportRegionClient {

    /* renamed from: a, reason: from kotlin metadata */
    public final long timeoutMillis;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<IRecommendAidl> serviceProvider;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements IBinder.DeathRecipient {
        public final /* synthetic */ AtomicBoolean a;
        public final /* synthetic */ Ref.ObjectRef<IBinder> b;
        public final /* synthetic */ CancellableContinuation<AiCoachRegionState> c;
        public final /* synthetic */ TransportRegionClient d;
        public final /* synthetic */ Ref.ObjectRef<IBinder.DeathRecipient> e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(AtomicBoolean atomicBoolean, Ref.ObjectRef<IBinder> objectRef, CancellableContinuation<? super AiCoachRegionState> cancellableContinuation, TransportRegionClient transportRegionClient, Ref.ObjectRef<IBinder.DeathRecipient> objectRef2) {
            this.a = atomicBoolean;
            this.b = objectRef;
            this.c = cancellableContinuation;
            this.d = transportRegionClient;
            this.e = objectRef2;
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            TransportRegionClient.e(this.a, this.b, this.c, this.d, this.e, AiCoachRegionState.UNKNOWN);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTransportRegionClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransportRegionClient.kt\ncom/heytap/sports/recommend/repo/TransportRegionClient$awaitResult$2$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
    public static final class b implements Function1<Throwable, Unit> {
        public final /* synthetic */ AtomicBoolean i;
        public final /* synthetic */ Ref.ObjectRef<IBinder> j;
        public final /* synthetic */ TransportRegionClient k;
        public final /* synthetic */ Ref.ObjectRef<IBinder.DeathRecipient> l;

        public b(AtomicBoolean atomicBoolean, Ref.ObjectRef<IBinder> objectRef, TransportRegionClient transportRegionClient, Ref.ObjectRef<IBinder.DeathRecipient> objectRef2) {
            this.i = atomicBoolean;
            this.j = objectRef;
            this.k = transportRegionClient;
            this.l = objectRef2;
        }

        public final void a(Throwable th) {
            IBinder iBinder;
            IBinder.DeathRecipient deathRecipient;
            if (!this.i.compareAndSet(false, true) || (iBinder = this.j.element) == null) {
                return;
            }
            Ref.ObjectRef<IBinder.DeathRecipient> objectRef = this.l;
            try {
                Result.Companion companion = Result.INSTANCE;
                IBinder.DeathRecipient deathRecipient2 = objectRef.element;
                if (deathRecipient2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deathRecipient");
                    deathRecipient = null;
                } else {
                    deathRecipient = deathRecipient2;
                }
                Result.m4889constructorimpl(Boolean.valueOf(iBinder.unlinkToDeath(deathRecipient, 0)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TransportRegionClient(long j, @NotNull Function0<? extends IRecommendAidl> serviceProvider) {
        Intrinsics.checkNotNullParameter(serviceProvider, "serviceProvider");
        this.timeoutMillis = j;
        this.serviceProvider = serviceProvider;
    }

    public static final void e(AtomicBoolean atomicBoolean, Ref.ObjectRef<IBinder> objectRef, CancellableContinuation<? super AiCoachRegionState> cancellableContinuation, TransportRegionClient transportRegionClient, Ref.ObjectRef<IBinder.DeathRecipient> objectRef2, AiCoachRegionState aiCoachRegionState) {
        Object objM4889constructorimpl;
        IBinder.DeathRecipient deathRecipient;
        if (atomicBoolean.compareAndSet(false, true)) {
            IBinder iBinder = objectRef.element;
            if (iBinder != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    IBinder.DeathRecipient deathRecipient2 = objectRef2.element;
                    if (deathRecipient2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deathRecipient");
                        deathRecipient = null;
                    } else {
                        deathRecipient = deathRecipient2;
                    }
                    objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(iBinder.unlinkToDeath(deathRecipient, 0)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                Result.m4888boximpl(objM4889constructorimpl);
            }
            if (cancellableContinuation.isActive()) {
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(aiCoachRegionState));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.heytap.sports.recommend.repo.TransportRegionClient$a] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, android.os.IBinder] */
    public final Object d(String str, String str2, Continuation<? super AiCoachRegionState> continuation) throws RemoteException {
        Object objM4889constructorimpl;
        IBinder.DeathRecipient deathRecipient;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new a(atomicBoolean, objectRef, cancellableContinuationImpl, this, objectRef2);
        cancellableContinuationImpl.invokeOnCancellation(new b(atomicBoolean, objectRef, this, objectRef2));
        try {
            IRecommendAidl iRecommendAidl = (IRecommendAidl) this.serviceProvider.invoke();
            if (iRecommendAidl == null) {
                e(atomicBoolean, objectRef, cancellableContinuationImpl, this, objectRef2, AiCoachRegionState.UNKNOWN);
            } else if (cancellableContinuationImpl.isActive()) {
                ?? AsBinder = iRecommendAidl.asBinder();
                objectRef.element = AsBinder;
                IBinder iBinder = (IBinder) AsBinder;
                IBinder.DeathRecipient deathRecipient2 = null;
                if (iBinder != null) {
                    T t = objectRef2.element;
                    if (t == 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("deathRecipient");
                        deathRecipient = null;
                    } else {
                        deathRecipient = (IBinder.DeathRecipient) t;
                    }
                    iBinder.linkToDeath(deathRecipient, 0);
                }
                if (cancellableContinuationImpl.isActive()) {
                    iRecommendAidl.checkRegion(str, str2, new IRecommendRegionCB.Stub() { // from class: com.heytap.sports.recommend.repo.TransportRegionClient$awaitResult$2$3
                        @Override // com.heytap.sports.recommend.IRecommendRegionCB
                        public void onResult(int state) {
                            TransportRegionClient.e(atomicBoolean, objectRef, cancellableContinuationImpl, this, objectRef2, AiCoachRegionState.INSTANCE.a(state));
                        }
                    });
                } else {
                    IBinder iBinder2 = (IBinder) objectRef.element;
                    if (iBinder2 != null) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            T t2 = objectRef2.element;
                            if (t2 == 0) {
                                Intrinsics.throwUninitializedPropertyAccessException("deathRecipient");
                            } else {
                                deathRecipient2 = (IBinder.DeathRecipient) t2;
                            }
                            objM4889constructorimpl = Result.m4889constructorimpl(Boxing.boxBoolean(iBinder2.unlinkToDeath(deathRecipient2, 0)));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                        }
                        Result.m4888boximpl(objM4889constructorimpl);
                    }
                }
            }
        } catch (CancellationException e) {
            cancellableContinuationImpl.cancel(e);
        } catch (Exception unused) {
            e(atomicBoolean, objectRef, cancellableContinuationImpl, this, objectRef2, AiCoachRegionState.UNKNOWN);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super AiCoachRegionState> continuation) {
        TransportRegionClient$check$1 transportRegionClient$check$1;
        if (continuation instanceof TransportRegionClient$check$1) {
            transportRegionClient$check$1 = (TransportRegionClient$check$1) continuation;
            int i = transportRegionClient$check$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                transportRegionClient$check$1.label = i - Integer.MIN_VALUE;
            } else {
                transportRegionClient$check$1 = new TransportRegionClient$check$1(this, continuation);
            }
        }
        Object objWithTimeoutOrNull = transportRegionClient$check$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = transportRegionClient$check$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            long j = this.timeoutMillis;
            TransportRegionClient$check$2 transportRegionClient$check$2 = new TransportRegionClient$check$2(this, str, str2, null);
            transportRegionClient$check$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            transportRegionClient$check$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            transportRegionClient$check$1.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, transportRegionClient$check$2, transportRegionClient$check$1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        AiCoachRegionState aiCoachRegionState = (AiCoachRegionState) objWithTimeoutOrNull;
        return aiCoachRegionState == null ? AiCoachRegionState.UNKNOWN : aiCoachRegionState;
    }

    public /* synthetic */ TransportRegionClient(long j, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 150000L : j, function0);
    }
}
