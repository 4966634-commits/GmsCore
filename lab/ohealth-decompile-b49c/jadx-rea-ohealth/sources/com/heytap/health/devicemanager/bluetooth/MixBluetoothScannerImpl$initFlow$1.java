package com.heytap.health.devicemanager.bluetooth;

import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl;
import com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.zw1;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1", f = "MixBluetoothScannerImpl.kt", i = {0}, l = {91}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nMixBluetoothScannerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MixBluetoothScannerImpl.kt\ncom/heytap/health/devicemanager/bluetooth/MixBluetoothScannerImpl$initFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,270:1\n49#2:271\n51#2:275\n17#2:276\n19#2:280\n46#3:272\n51#3:274\n46#3:277\n51#3:279\n105#4:273\n105#4:278\n*S KotlinDebug\n*F\n+ 1 MixBluetoothScannerImpl.kt\ncom/heytap/health/devicemanager/bluetooth/MixBluetoothScannerImpl$initFlow$1\n*L\n75#1:271\n75#1:275\n88#1:276\n88#1:280\n75#1:272\n75#1:274\n88#1:277\n88#1:279\n75#1:273\n88#1:278\n*E\n"})
/* loaded from: classes10.dex */
public final class MixBluetoothScannerImpl$initFlow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MixBluetoothScannerImpl this$0;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/oplus/aiunit/vision/zw1;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/ProducerScope;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1$1", f = "MixBluetoothScannerImpl.kt", i = {0}, l = {67}, m = "invokeSuspend", n = {"$this$callbackFlow"}, s = {"L$0"})
    /* renamed from: com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super zw1>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MixBluetoothScannerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MixBluetoothScannerImpl mixBluetoothScannerImpl, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = mixBluetoothScannerImpl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(MixBluetoothScannerImpl mixBluetoothScannerImpl) {
            mixBluetoothScannerImpl.producerScope = null;
            mixBluetoothScannerImpl.u();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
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
                this.this$0.producerScope = producerScope;
                this.this$0.p();
                final MixBluetoothScannerImpl mixBluetoothScannerImpl = this.this$0;
                Function0 function0 = new Function0() { // from class: com.heytap.health.devicemanager.bluetooth.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MixBluetoothScannerImpl$initFlow$1.AnonymousClass1.invokeSuspend$lambda$0(mixBluetoothScannerImpl);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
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
        public final Object invoke(ProducerScope<? super zw1> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/oplus/aiunit/vision/zw1;", "", StravaActivity.ERROR, "", "<anonymous>", "(Lkotlinx/coroutines/flow/FlowCollector;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1$2", f = "MixBluetoothScannerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super zw1>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MixBluetoothScannerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MixBluetoothScannerImpl mixBluetoothScannerImpl, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.this$0 = mixBluetoothScannerImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            gp4.b(this.this$0.TAG, "flow catch:" + th.getMessage());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super zw1> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.L$0 = th;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixBluetoothScannerImpl$initFlow$1(MixBluetoothScannerImpl mixBluetoothScannerImpl, Continuation<? super MixBluetoothScannerImpl$initFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = mixBluetoothScannerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MixBluetoothScannerImpl$initFlow$1 mixBluetoothScannerImpl$initFlow$1 = new MixBluetoothScannerImpl$initFlow$1(this.this$0, continuation);
        mixBluetoothScannerImpl$initFlow$1.L$0 = obj;
        return mixBluetoothScannerImpl$initFlow$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final Flow flowM6396catch = FlowKt.m6396catch(FlowKt.callbackFlow(new AnonymousClass1(this.this$0, null)), new AnonymousClass2(this.this$0, null));
            final MixBluetoothScannerImpl mixBluetoothScannerImpl = this.this$0;
            final Flow<zw1> flow = new Flow<zw1>() { // from class: com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1$invokeSuspend$$inlined$map$1

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MixBluetoothScannerImpl.kt\ncom/heytap/health/devicemanager/bluetooth/MixBluetoothScannerImpl$initFlow$1\n*L\n1#1,49:1\n50#2:50\n76#3,11:51\n*E\n"})
                /* renamed from: com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector i;
                    public final /* synthetic */ MixBluetoothScannerImpl j;

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @DebugMetadata(c = "com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1$invokeSuspend$$inlined$map$1$2", f = "MixBluetoothScannerImpl.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                    /* renamed from: com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int I$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector, MixBluetoothScannerImpl mixBluetoothScannerImpl) {
                        this.i = flowCollector;
                        this.j = mixBluetoothScannerImpl;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        Object objM4889constructorimpl;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i = anonymousClass1.label;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i2 = anonymousClass1.label;
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            FlowCollector flowCollector = this.i;
                            zw1 zw1VarA = (zw1) obj;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                MixBluetoothScannerImpl.a aVar = this.j.interceptor;
                                if (aVar != null) {
                                    zw1VarA = aVar.a(zw1VarA);
                                }
                                objM4889constructorimpl = Result.m4889constructorimpl(zw1VarA);
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                            }
                            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                            if (thM4892exceptionOrNullimpl != null) {
                                String str = this.j.TAG;
                                MixBluetoothScannerImpl.a aVar2 = this.j.interceptor;
                                Class<?> cls = aVar2 != null ? aVar2.getClass() : null;
                                gp4.b(str, "exe interceptor(" + cls + ") error " + thM4892exceptionOrNullimpl.getMessage());
                                objM4889constructorimpl = null;
                            }
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(objM4889constructorimpl, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super zw1> flowCollector, Continuation continuation) {
                    Object objCollect = flowM6396catch.collect(new AnonymousClass2(flowCollector, mixBluetoothScannerImpl), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
            Flow<zw1> flow2 = new Flow<zw1>() { // from class: com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1$invokeSuspend$$inlined$filter$1

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MixBluetoothScannerImpl.kt\ncom/heytap/health/devicemanager/bluetooth/MixBluetoothScannerImpl$initFlow$1\n*L\n1#1,49:1\n18#2:50\n19#2:52\n89#3:51\n*E\n"})
                /* renamed from: com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector i;

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @DebugMetadata(c = "com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1$invokeSuspend$$inlined$filter$1$2", f = "MixBluetoothScannerImpl.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                    /* renamed from: com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int I$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.i = flowCollector;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i = anonymousClass1.label;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i2 = anonymousClass1.label;
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            FlowCollector flowCollector = this.i;
                            if (((zw1) obj) != null) {
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super zw1> flowCollector, Continuation continuation) {
                    Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
            final MixBluetoothScannerImpl mixBluetoothScannerImpl2 = this.this$0;
            FlowCollector<? super zw1> flowCollector = new FlowCollector() { // from class: com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1.5

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1$5$1", f = "MixBluetoothScannerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.heytap.health.devicemanager.bluetooth.MixBluetoothScannerImpl$initFlow$1$5$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ zw1 $result;
                    int label;
                    final /* synthetic */ MixBluetoothScannerImpl this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(MixBluetoothScannerImpl mixBluetoothScannerImpl, zw1 zw1Var, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = mixBluetoothScannerImpl;
                        this.$result = zw1Var;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, this.$result, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        gp4.d(this.this$0.TAG, "onScanDeviceToCallback " + this.$result);
                        this.this$0.d(this.$result);
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(zw1 zw1Var, Continuation<? super Unit> continuation) {
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, fw8.a.f(), null, new AnonymousClass1(mixBluetoothScannerImpl2, zw1Var, null), 2, null);
                    return Unit.INSTANCE;
                }
            };
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.label = 1;
            if (flow2.collect(flowCollector, this) == coroutine_suspended) {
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
        return ((MixBluetoothScannerImpl$initFlow$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
