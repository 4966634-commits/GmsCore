package kotlinx.coroutines.rx3;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.accessory.constant.Constants;
import com.oplus.aiunit.vision.ljb;
import com.oplus.aiunit.vision.udd;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a*\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u0001H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a*\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u0005H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0006\u001a9\u0010\n\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u00012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007H\u0086Hø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\n\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007H\u0086Hø\u0001\u0000¢\u0006\u0004\b\n\u0010\f\u0082\u0002\u0004\n\u0002\b9¨\u0006\r"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/ljb;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "openSubscription", "(Lcom/oplus/aiunit/vision/ljb;)Lkotlinx/coroutines/channels/ReceiveChannel;", "Lcom/oplus/aiunit/vision/udd;", "(Lcom/oplus/aiunit/vision/udd;)Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlin/Function1;", "", Constants.EXTRA_INTENT_ACTION, "collect", "(Lcom/oplus/aiunit/vision/ljb;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/oplus/aiunit/vision/udd;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-rx3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRxChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RxChannel.kt\nkotlinx/coroutines/rx3/RxChannelKt\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,87:1\n160#2:88\n94#2,3:89\n161#2,2:92\n101#2:94\n97#2,3:95\n94#2,3:98\n161#2,2:101\n101#2:103\n97#2,3:104\n160#2:107\n94#2,3:108\n161#2,2:111\n101#2:113\n97#2,3:114\n160#2:117\n94#2,3:118\n161#2,2:121\n101#2:123\n97#2,3:124\n*S KotlinDebug\n*F\n+ 1 RxChannel.kt\nkotlinx/coroutines/rx3/RxChannelKt\n*L\n44#1:88\n44#1:89,3\n44#1:92,2\n44#1:94\n44#1:95,3\n44#1:98,3\n44#1:101,2\n44#1:103\n44#1:104,3\n52#1:107\n52#1:108,3\n52#1:111,2\n52#1:113\n52#1:114,3\n52#1:117\n52#1:118,3\n52#1:121,2\n52#1:123\n52#1:124,3\n*E\n"})
/* loaded from: classes12.dex */
public final class RxChannelKt {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    @DebugMetadata(c = "kotlinx.coroutines.rx3.RxChannelKt", f = "RxChannel.kt", i = {0, 0}, l = {92}, m = "collect", n = {Constants.EXTRA_INTENT_ACTION, "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
    /* renamed from: kotlinx.coroutines.rx3.RxChannelKt$collect$1, reason: invalid class name */
    public static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RxChannelKt.collect((ljb) null, (Function1) null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    @DebugMetadata(c = "kotlinx.coroutines.rx3.RxChannelKt", f = "RxChannel.kt", i = {0, 0}, l = {92}, m = "collect", n = {Constants.EXTRA_INTENT_ACTION, "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
    /* renamed from: kotlinx.coroutines.rx3.RxChannelKt$collect$2, reason: invalid class name */
    public static final class AnonymousClass2<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RxChannelKt.collect((udd) null, (Function1) null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:26:0x0064, B:28:0x006c, B:31:0x0079), top: B:44:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0079 A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #1 {all -> 0x0076, blocks: (B:26:0x0064, B:28:0x006c, B:31:0x0079), top: B:44:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0060 -> B:14:0x0037). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object collect(@NotNull ljb<T> ljbVar, @NotNull Function1<? super T, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        ReceiveChannel receiveChannel;
        Throwable th;
        ReceiveChannel receiveChannel2;
        ChannelIterator it;
        Object objHasNext;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ReceiveChannel receiveChannelOpenSubscription = openSubscription(ljbVar);
            try {
                receiveChannel2 = receiveChannelOpenSubscription;
                it = receiveChannelOpenSubscription.iterator();
                anonymousClass1.L$0 = function1;
                anonymousClass1.L$1 = receiveChannel2;
                anonymousClass1.L$2 = it;
                anonymousClass1.label = 1;
                objHasNext = it.hasNext(anonymousClass1);
                if (objHasNext != coroutine_suspended) {
                }
            } catch (Throwable th2) {
                receiveChannel = receiveChannelOpenSubscription;
                th = th2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) anonymousClass1.L$2;
            receiveChannel = (ReceiveChannel) anonymousClass1.L$1;
            Function1<? super T, Unit> function12 = (Function1) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                AnonymousClass1 anonymousClass12 = anonymousClass1;
                ReceiveChannel receiveChannel3 = receiveChannel;
                function1 = function12;
                AnonymousClass1 anonymousClass13 = anonymousClass12;
                try {
                    if (!((Boolean) obj).booleanValue()) {
                        function1.invoke((Object) it.next());
                        receiveChannel2 = receiveChannel3;
                        anonymousClass1 = anonymousClass13;
                        try {
                            anonymousClass1.L$0 = function1;
                            anonymousClass1.L$1 = receiveChannel2;
                            anonymousClass1.L$2 = it;
                            anonymousClass1.label = 1;
                            objHasNext = it.hasNext(anonymousClass1);
                            if (objHasNext != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            anonymousClass12 = anonymousClass1;
                            receiveChannel3 = receiveChannel2;
                            obj = objHasNext;
                            AnonymousClass1 anonymousClass132 = anonymousClass12;
                            if (!((Boolean) obj).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                InlineMarker.finallyStart(1);
                                ChannelsKt.cancelConsumed(receiveChannel3, null);
                                InlineMarker.finallyEnd(1);
                                return Unit.INSTANCE;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel = receiveChannel2;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    receiveChannel = receiveChannel3;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        try {
            throw th;
        } catch (Throwable th6) {
            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed(receiveChannel, th);
            InlineMarker.finallyEnd(1);
            throw th6;
        }
    }

    private static final <T> Object collect$$forInline(ljb<T> ljbVar, Function1<? super T, Unit> function1, Continuation<? super Unit> continuation) {
        ReceiveChannel receiveChannelOpenSubscription = openSubscription(ljbVar);
        try {
            ChannelIterator it = receiveChannelOpenSubscription.iterator();
            while (true) {
                InlineMarker.mark(3);
                InlineMarker.mark(0);
                Object objHasNext = it.hasNext(null);
                InlineMarker.mark(1);
                if (!((Boolean) objHasNext).booleanValue()) {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannelOpenSubscription, null);
                    InlineMarker.finallyEnd(1);
                    return Unit.INSTANCE;
                }
                function1.invoke((Object) it.next());
            }
        } finally {
        }
    }

    @PublishedApi
    @NotNull
    public static final <T> ReceiveChannel<T> openSubscription(@NotNull ljb<T> ljbVar) {
        SubscriptionChannel subscriptionChannel = new SubscriptionChannel();
        ljbVar.a(subscriptionChannel);
        return subscriptionChannel;
    }

    @PublishedApi
    @NotNull
    public static final <T> ReceiveChannel<T> openSubscription(@NotNull udd<T> uddVar) {
        SubscriptionChannel subscriptionChannel = new SubscriptionChannel();
        uddVar.subscribe(subscriptionChannel);
        return subscriptionChannel;
    }

    private static final <T> Object collect$$forInline(udd<T> uddVar, Function1<? super T, Unit> function1, Continuation<? super Unit> continuation) {
        ReceiveChannel receiveChannelOpenSubscription = openSubscription(uddVar);
        try {
            ChannelIterator it = receiveChannelOpenSubscription.iterator();
            while (true) {
                InlineMarker.mark(3);
                InlineMarker.mark(0);
                Object objHasNext = it.hasNext(null);
                InlineMarker.mark(1);
                if (!((Boolean) objHasNext).booleanValue()) {
                    Unit unit = Unit.INSTANCE;
                    InlineMarker.finallyStart(1);
                    ChannelsKt.cancelConsumed(receiveChannelOpenSubscription, null);
                    InlineMarker.finallyEnd(1);
                    return Unit.INSTANCE;
                }
                function1.invoke((Object) it.next());
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:26:0x0064, B:28:0x006c, B:31:0x0079), top: B:44:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0079 A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #1 {all -> 0x0076, blocks: (B:26:0x0064, B:28:0x006c, B:31:0x0079), top: B:44:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0060 -> B:14:0x0037). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object collect(@NotNull udd<T> uddVar, @NotNull Function1<? super T, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass2 anonymousClass2;
        ReceiveChannel receiveChannel;
        Throwable th;
        ReceiveChannel receiveChannel2;
        ChannelIterator it;
        Object objHasNext;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            int i = anonymousClass2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        }
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ReceiveChannel receiveChannelOpenSubscription = openSubscription(uddVar);
            try {
                receiveChannel2 = receiveChannelOpenSubscription;
                it = receiveChannelOpenSubscription.iterator();
                anonymousClass2.L$0 = function1;
                anonymousClass2.L$1 = receiveChannel2;
                anonymousClass2.L$2 = it;
                anonymousClass2.label = 1;
                objHasNext = it.hasNext(anonymousClass2);
                if (objHasNext != coroutine_suspended) {
                }
            } catch (Throwable th2) {
                receiveChannel = receiveChannelOpenSubscription;
                th = th2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) anonymousClass2.L$2;
            receiveChannel = (ReceiveChannel) anonymousClass2.L$1;
            Function1<? super T, Unit> function12 = (Function1) anonymousClass2.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                AnonymousClass2 anonymousClass22 = anonymousClass2;
                ReceiveChannel receiveChannel3 = receiveChannel;
                function1 = function12;
                AnonymousClass2 anonymousClass23 = anonymousClass22;
                try {
                    if (!((Boolean) obj).booleanValue()) {
                        function1.invoke((Object) it.next());
                        receiveChannel2 = receiveChannel3;
                        anonymousClass2 = anonymousClass23;
                        try {
                            anonymousClass2.L$0 = function1;
                            anonymousClass2.L$1 = receiveChannel2;
                            anonymousClass2.L$2 = it;
                            anonymousClass2.label = 1;
                            objHasNext = it.hasNext(anonymousClass2);
                            if (objHasNext != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            anonymousClass22 = anonymousClass2;
                            receiveChannel3 = receiveChannel2;
                            obj = objHasNext;
                            AnonymousClass2 anonymousClass232 = anonymousClass22;
                            if (!((Boolean) obj).booleanValue()) {
                                Unit unit = Unit.INSTANCE;
                                InlineMarker.finallyStart(1);
                                ChannelsKt.cancelConsumed(receiveChannel3, null);
                                InlineMarker.finallyEnd(1);
                                return Unit.INSTANCE;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel = receiveChannel2;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    receiveChannel = receiveChannel3;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        try {
            throw th;
        } catch (Throwable th6) {
            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed(receiveChannel, th);
            InlineMarker.finallyEnd(1);
            throw th6;
        }
    }
}
