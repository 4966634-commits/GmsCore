package com.heytap.health.sport.moving;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.sport.moving.ISportLifecycle;
import com.oplus.aiunit.vision.ct9;
import com.oplus.aiunit.vision.f2b;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u00142\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u001a\u001a\u00020\u0006*\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u00142\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\bJ\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010 \u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020\tH\u0082@¢\u0006\u0004\b \u0010!R \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R$\u0010/\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010,\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/heytap/health/sport/moving/MoveLifecycleManager;", "", "<init>", "()V", "Lcom/heytap/health/sport/moving/ISportLifecycle;", "observer", "", "q", "(Lcom/heytap/health/sport/moving/ISportLifecycle;)V", "Lcom/heytap/health/sport/moving/ISportLifecycle$State;", "state", "", "sportMode", "", "k", "(Lcom/heytap/health/sport/moving/ISportLifecycle$State;I)Z", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/health/sport/moving/ISportLifecycle$State;", TtmlNode.TAG_P, "()Z", "Ljava/util/concurrent/ConcurrentHashMap;", "e", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/concurrent/ConcurrentHashMap;Lcom/heytap/health/sport/moving/ISportLifecycle;)Z", "Lkotlin/Function1;", Constants.EXTRA_INTENT_ACTION, "n", "(Ljava/util/concurrent/ConcurrentHashMap;Lkotlin/jvm/functions/Function1;)V", "r", "j", "(Lcom/heytap/health/sport/moving/ISportLifecycle;Lcom/heytap/health/sport/moving/ISportLifecycle$State;)V", "Lcom/oplus/aiunit/vision/ct9;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/ct9;Lcom/heytap/health/sport/moving/ISportLifecycle$State;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "mMovingStateObserver", "c", "Lcom/oplus/aiunit/vision/ct9;", "mMovingActionObserver", "d", "Lcom/heytap/health/sport/moving/ISportLifecycle$State;", "mState", "value", "I", "o", "()I", "currentSportMode", "Lkotlinx/coroutines/CoroutineScope;", "f", "Lkotlinx/coroutines/CoroutineScope;", "mainScope", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "g", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoveLifecycleManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoveLifecycleManager.kt\ncom/heytap/health/sport/moving/MoveLifecycleManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,223:1\n1869#2,2:224\n46#3,4:226\n*S KotlinDebug\n*F\n+ 1 MoveLifecycleManager.kt\ncom/heytap/health/sport/moving/MoveLifecycleManager\n*L\n44#1:224,2\n36#1:226,4\n*E\n"})
/* loaded from: classes11.dex */
public final class MoveLifecycleManager {

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static ct9 mMovingActionObserver;

    @NotNull
    public static final MoveLifecycleManager a = new MoveLifecycleManager();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<ISportLifecycle, Boolean> mMovingStateObserver = new ConcurrentHashMap<>();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static ISportLifecycle.State mState = ISportLifecycle.State.DEFAULT;

    /* renamed from: e, reason: from kotlin metadata */
    public static volatile int currentSportMode = -1;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineScope mainScope = CoroutineScopeKt.MainScope();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineExceptionHandler exceptionHandler = new b(CoroutineExceptionHandler.INSTANCE);
    public static final int h = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ISportLifecycle.State.values().length];
            try {
                iArr[ISportLifecycle.State.STOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ISportLifecycle.State.DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ISportLifecycle.State.START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ISportLifecycle.State.PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ISportLifecycle.State.RECOVERY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 MoveLifecycleManager.kt\ncom/heytap/health/sport/moving/MoveLifecycleManager\n*L\n1#1,48:1\n37#2,2:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public b(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("MoveLifecycleManager", exception.toString());
        }
    }

    public static /* synthetic */ boolean l(MoveLifecycleManager moveLifecycleManager, ISportLifecycle.State state, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = currentSportMode;
        }
        return moveLifecycleManager.k(state, i);
    }

    public final boolean h(ConcurrentHashMap<ISportLifecycle, Boolean> concurrentHashMap, ISportLifecycle iSportLifecycle) {
        Boolean bool = Boolean.TRUE;
        return Intrinsics.areEqual(concurrentHashMap.putIfAbsent(iSportLifecycle, bool), bool);
    }

    public final Object i(ct9 ct9Var, ISportLifecycle.State state, Continuation<? super Unit> continuation) {
        int i = a.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            Object objC = ct9Var.c(continuation);
            return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
        }
        if (i == 2) {
            f2b.g("MoveLifecycleManager", "move not start");
            return Unit.INSTANCE;
        }
        if (i == 3) {
            Object objA = ct9Var.a(continuation);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
        }
        if (i == 4) {
            Object objD = ct9Var.d(continuation);
            return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        Object objB = ct9Var.b(continuation);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }

    public final void j(ISportLifecycle observer, ISportLifecycle.State state) {
        int i = a.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            observer.stop();
            return;
        }
        if (i == 2) {
            f2b.g("MoveLifecycleManager", "move not start");
            return;
        }
        if (i == 3) {
            observer.start();
        } else if (i == 4) {
            observer.pause();
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            observer.b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009a A[Catch: all -> 0x0057, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0006, B:6:0x003b, B:11:0x005b, B:18:0x0074, B:19:0x0079, B:20:0x007a, B:36:0x00a1, B:38:0x00a5, B:42:0x00ad, B:41:0x00ab, B:25:0x0088, B:32:0x009a), top: B:50:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(@NotNull ISportLifecycle.State state, int sportMode) {
        int i;
        Intrinsics.checkNotNullParameter(state, "state");
        synchronized (this) {
            f2b.o("MoveLifecycleManager", "changeState:" + state.name() + " currentState:" + mState.name() + " sportMode:" + sportMode);
            if (mState == state) {
                f2b.v("MoveLifecycleManager", "state is already " + state.name());
                return false;
            }
            int[] iArr = a.$EnumSwitchMapping$0;
            int i2 = iArr[state.ordinal()];
            if (i2 == 1) {
                i = iArr[mState.ordinal()];
                if (i != 2) {
                    if (state == ISportLifecycle.State.STOP) {
                        if (sportMode != -1) {
                        }
                    }
                    return false;
                }
                if (i != 3 && i != 4 && i != 5) {
                    return false;
                }
            } else if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4 && i2 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = iArr[mState.ordinal()];
                    if (i != 2) {
                    }
                } else {
                    int i3 = iArr[mState.ordinal()];
                    if (i3 != 1 && i3 != 2) {
                        return false;
                    }
                }
            }
            if (state == ISportLifecycle.State.START || (state == ISportLifecycle.State.STOP && sportMode != -1)) {
                currentSportMode = sportMode;
            }
            mState = state;
            Unit unit = Unit.INSTANCE;
            BuildersKt__Builders_commonKt.launch$default(mainScope, exceptionHandler, null, new MoveLifecycleManager$changeState$2(state, null), 2, null);
            return true;
        }
    }

    @NotNull
    public final ISportLifecycle.State m() {
        ISportLifecycle.State state;
        synchronized (this) {
            state = mState;
        }
        return state;
    }

    public final void n(ConcurrentHashMap<ISportLifecycle, Boolean> concurrentHashMap, Function1<? super ISportLifecycle, Unit> function1) {
        Set<Map.Entry<ISportLifecycle, Boolean>> setEntrySet = concurrentHashMap.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Object key = ((Map.Entry) it.next()).getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            function1.invoke(key);
        }
    }

    public final int o() {
        return currentSportMode;
    }

    public final boolean p() {
        boolean z;
        synchronized (this) {
            z = mState == ISportLifecycle.State.PAUSE;
        }
        return z;
    }

    public final void q(@NotNull ISportLifecycle observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        h(mMovingStateObserver, observer);
        r(observer);
    }

    public final void r(ISportLifecycle observer) {
        j(observer, mState);
    }
}
