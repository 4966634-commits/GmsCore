package com.heytap.health.device.tab.utils;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device.tab.utils.RequestDeviceListHelper;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.gp4;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2", f = "RequestDeviceListHelper.kt", i = {0, 0}, l = {FitnessProto$FitnessCmdId.CMD_MCU_EXERCISE_TIME_GOAL_VALUE}, m = "invokeSuspend", n = {"$this$collectIndexed$iv", "$i$f$collectIndexed"}, s = {"L$0", "I$0"})
@SourceDebugExtension({"SMAP\nRequestDeviceListHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestDeviceListHelper.kt\ncom/heytap/health/device/tab/utils/RequestDeviceListHelper$requestDeviceList$2\n+ 2 Collect.kt\nkotlinx/coroutines/flow/FlowKt__CollectKt\n*L\n1#1,173:1\n56#2,4:174\n*S KotlinDebug\n*F\n+ 1 RequestDeviceListHelper.kt\ncom/heytap/health/device/tab/utils/RequestDeviceListHelper$requestDeviceList$2\n*L\n98#1:174,4\n*E\n"})
/* loaded from: classes10.dex */
public final class RequestDeviceListHelper$requestDeviceList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RequestDeviceListHelper.b $callback;
    final /* synthetic */ RequestDeviceListHelper.c $requestType;
    int I$0;
    Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$a;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/ProducerScope;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$1", f = "RequestDeviceListHelper.kt", i = {0}, l = {74}, m = "invokeSuspend", n = {"$this$channelFlow"}, s = {"L$0"})
    /* renamed from: com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super RequestDeviceListHelper.AssembleQueryResultWrapper>, Continuation<? super Unit>, Object> {
        final /* synthetic */ RequestDeviceListHelper.c $requestType;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$1$1", f = "RequestDeviceListHelper.kt", i = {0, 1, 1}, l = {64, 72}, m = "invokeSuspend", n = {"$i$a$-runCatching-RequestDeviceListHelper$requestDeviceList$2$1$1$1", "it", "$i$a$-onFailure-RequestDeviceListHelper$requestDeviceList$2$1$1$2"}, s = {"I$0", "L$1", "I$0"})
        /* renamed from: com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
            final /* synthetic */ ProducerScope<RequestDeviceListHelper.AssembleQueryResultWrapper> $$this$channelFlow;
            int I$0;
            Object L$0;
            Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C03401(ProducerScope<? super RequestDeviceListHelper.AssembleQueryResultWrapper> producerScope, Continuation<? super C03401> continuation) {
                super(2, continuation);
                this.$$this$channelFlow = producerScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03401(this.$$this$channelFlow, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM4889constructorimpl;
                Object obj2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                } catch (Throwable th) {
                    Result.Companion companion = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ProducerScope<RequestDeviceListHelper.AssembleQueryResultWrapper> producerScope = this.$$this$channelFlow;
                    Result.Companion companion2 = Result.INSTANCE;
                    Duration.Companion companion3 = Duration.INSTANCE;
                    long duration = DurationKt.toDuration(5000L, DurationUnit.MILLISECONDS);
                    RequestDeviceListHelper$requestDeviceList$2$1$1$1$1 requestDeviceListHelper$requestDeviceList$2$1$1$1$1 = new RequestDeviceListHelper$requestDeviceList$2$1$1$1$1(producerScope, null);
                    this.I$0 = 0;
                    this.label = 1;
                    if (TimeoutKt.m6362withTimeoutKLykuaI(duration, requestDeviceListHelper$requestDeviceList$2$1$1$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj2 = this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objM4889constructorimpl = obj2;
                        return Result.m4888boximpl(objM4889constructorimpl);
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                ProducerScope<RequestDeviceListHelper.AssembleQueryResultWrapper> producerScope2 = this.$$this$channelFlow;
                Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                    gp4.b(RequestDeviceListHelper.TAG, "getDeviceListByCache fail " + thM4892exceptionOrNullimpl.getMessage());
                    RequestDeviceListHelper.AssembleQueryResultWrapper assembleQueryResultWrapperA = RequestDeviceListHelper.AssembleQueryResultWrapper.INSTANCE.a();
                    this.L$0 = objM4889constructorimpl;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(thM4892exceptionOrNullimpl);
                    this.I$0 = 0;
                    this.label = 2;
                    if (producerScope2.send(assembleQueryResultWrapperA, this) != coroutine_suspended) {
                        obj2 = objM4889constructorimpl;
                        objM4889constructorimpl = obj2;
                    }
                    return coroutine_suspended;
                }
                return Result.m4888boximpl(objM4889constructorimpl);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
                return ((C03401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RequestDeviceListHelper.c cVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$requestType = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$requestType, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                gp4.d(RequestDeviceListHelper.TAG, "requestDeviceList " + this.$requestType);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(producerScope, fw8.a.e(), null, new C03401(producerScope, null), 2, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.label = 1;
                if (deferredAsync$default.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            gp4.d(RequestDeviceListHelper.TAG, "channelFlow end");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super RequestDeviceListHelper.AssembleQueryResultWrapper> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$a;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/FlowCollector;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$2", f = "RequestDeviceListHelper.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super RequestDeviceListHelper.AssembleQueryResultWrapper>, Continuation<? super Unit>, Object> {
        final /* synthetic */ RequestDeviceListHelper.b $callback;
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$2$1", f = "RequestDeviceListHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ RequestDeviceListHelper.b $callback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(RequestDeviceListHelper.b bVar, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$callback = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$callback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                gp4.d(RequestDeviceListHelper.TAG, "onStart");
                this.$callback.onStart();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(RequestDeviceListHelper.b bVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callback = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContextF = fw8.a.f();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$callback, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineContextF, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super RequestDeviceListHelper.AssembleQueryResultWrapper> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$a;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/FlowCollector;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$3", f = "RequestDeviceListHelper.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super RequestDeviceListHelper.AssembleQueryResultWrapper>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ RequestDeviceListHelper.b $callback;
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$3$1", f = "RequestDeviceListHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$3$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ RequestDeviceListHelper.b $callback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(RequestDeviceListHelper.b bVar, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$callback = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$callback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                gp4.d(RequestDeviceListHelper.TAG, "onCompletion");
                this.$callback.c();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(RequestDeviceListHelper.b bVar, Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
            this.$callback = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContextF = fw8.a.f();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$callback, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineContextF, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super RequestDeviceListHelper.AssembleQueryResultWrapper> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass3(this.$callback, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$a;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/FlowCollector;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$4", f = "RequestDeviceListHelper.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<FlowCollector<? super RequestDeviceListHelper.AssembleQueryResultWrapper>, Continuation<? super Unit>, Object> {
        final /* synthetic */ RequestDeviceListHelper.b $callback;
        int label;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$4$1", f = "RequestDeviceListHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$4$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ RequestDeviceListHelper.b $callback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(RequestDeviceListHelper.b bVar, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$callback = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$callback, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                gp4.d(RequestDeviceListHelper.TAG, "onEmpty");
                this.$callback.a();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(RequestDeviceListHelper.b bVar, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$callback = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContextF = fw8.a.f();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$callback, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineContextF, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super RequestDeviceListHelper.AssembleQueryResultWrapper> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/heytap/health/device/tab/utils/RequestDeviceListHelper$a;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/FlowCollector;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$5", f = "RequestDeviceListHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.device.tab.utils.RequestDeviceListHelper$requestDeviceList$2$5, reason: invalid class name */
    public static final class AnonymousClass5 extends SuspendLambda implements Function3<FlowCollector<? super RequestDeviceListHelper.AssembleQueryResultWrapper>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            gp4.b(RequestDeviceListHelper.TAG, "catch " + th);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super RequestDeviceListHelper.AssembleQueryResultWrapper> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(continuation);
            anonymousClass5.L$0 = th;
            return anonymousClass5.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collectIndexed$2", "Lkotlinx/coroutines/flow/FlowCollector;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "index", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCollect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collect.kt\nkotlinx/coroutines/flow/FlowKt__CollectKt$collectIndexed$2\n+ 2 FlowExceptions.common.kt\nkotlinx/coroutines/flow/internal/FlowExceptions_commonKt\n+ 3 RequestDeviceListHelper.kt\ncom/heytap/health/device/tab/utils/RequestDeviceListHelper$requestDeviceList$2\n*L\n1#1,114:1\n29#2,4:115\n99#3,3:119\n*S KotlinDebug\n*F\n+ 1 Collect.kt\nkotlinx/coroutines/flow/FlowKt__CollectKt$collectIndexed$2\n*L\n58#1:115,4\n*E\n"})
    public static final class a implements FlowCollector<RequestDeviceListHelper.AssembleQueryResultWrapper> {

        /* renamed from: i, reason: from kotlin metadata */
        public int index;
        public final /* synthetic */ RequestDeviceListHelper.b j;

        public a(RequestDeviceListHelper.b bVar) {
            this.j = bVar;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public Object emit(RequestDeviceListHelper.AssembleQueryResultWrapper assembleQueryResultWrapper, Continuation<? super Unit> continuation) {
            int i = this.index;
            this.index = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened");
            }
            RequestDeviceListHelper.AssembleQueryResultWrapper assembleQueryResultWrapper2 = assembleQueryResultWrapper;
            gp4.d(RequestDeviceListHelper.TAG, "value:" + assembleQueryResultWrapper2 + " index:" + i);
            Object objB = this.j.b(assembleQueryResultWrapper2, continuation);
            return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestDeviceListHelper$requestDeviceList$2(RequestDeviceListHelper.c cVar, RequestDeviceListHelper.b bVar, Continuation<? super RequestDeviceListHelper$requestDeviceList$2> continuation) {
        super(2, continuation);
        this.$requestType = cVar;
        this.$callback = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RequestDeviceListHelper$requestDeviceList$2(this.$requestType, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowM6396catch = FlowKt.m6396catch(FlowKt.onEmpty(FlowKt.onCompletion(FlowKt.onStart(FlowKt.channelFlow(new AnonymousClass1(this.$requestType, null)), new AnonymousClass2(this.$callback, null)), new AnonymousClass3(this.$callback, null)), new AnonymousClass4(this.$callback, null)), new AnonymousClass5(null));
            a aVar = new a(this.$callback);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowM6396catch);
            this.I$0 = 0;
            this.label = 1;
            if (flowM6396catch.collect(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RequestDeviceListHelper$requestDeviceList$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
