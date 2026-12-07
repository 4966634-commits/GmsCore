package com.heytap.health.watch.notification.impl.apiprovider;

import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.settings.notifications.AppMuteState;
import com.google.android.libraries.wear.companion.settings.notifications.AppMuteStates;
import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel;
import com.heytap.health.watch.notification.c;
import com.oplus.aiunit.vision.l1d;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1", f = "NotificationMainApisImpl.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nNotificationMainApisImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationMainApisImpl.kt\ncom/heytap/health/watch/notification/impl/apiprovider/NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,102:1\n49#2:103\n51#2:107\n46#3:104\n51#3:106\n105#4:105\n*S KotlinDebug\n*F\n+ 1 NotificationMainApisImpl.kt\ncom/heytap/health/watch/notification/impl/apiprovider/NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1\n*L\n81#1:103\n81#1:107\n81#1:104\n81#1:106\n81#1:105\n*E\n"})
/* loaded from: classes2.dex */
public final class NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1(Continuation<? super NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ValueStream<AppMuteStates> appMuteStates;
        final Flow<AppMuteStates> flow;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NotificationFilteringModel notificationFilteringModelG = l1d.a.g();
            if (notificationFilteringModelG != null && (appMuteStates = notificationFilteringModelG.getAppMuteStates()) != null && (flow = appMuteStates.toFlow()) != null) {
                Flow<Unit> flow2 = new Flow<Unit>() { // from class: com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$invokeSuspend$$inlined$map$1

                    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 NotificationMainApisImpl.kt\ncom/heytap/health/watch/notification/impl/apiprovider/NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1\n*L\n1#1,49:1\n50#2:50\n82#3,14:51\n*E\n"})
                    /* renamed from: com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector i;

                        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                        @DebugMetadata(c = "com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$invokeSuspend$$inlined$map$1$2", f = "NotificationMainApisImpl.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                        /* renamed from: com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
                                for (AppMuteState appMuteState : ((AppMuteStates) obj).getAllAppMuteStates()) {
                                    if (appMuteState.getApp().getType() == AppType.PHONE_PERSONAL && !Intrinsics.areEqual(appMuteState.getApp().getPackageName(), "com.coloros.alarmclock")) {
                                        c.a.e(appMuteState.getApp().getPackageName(), !appMuteState.isMuted(), 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0087: INVOKE 
                                              (wrap:com.heytap.health.watch.notification.c:0x0073: SGET  A[WRAPPED] com.heytap.health.watch.notification.c.a com.heytap.health.watch.notification.c)
                                              (wrap:java.lang.String:0x0079: INVOKE 
                                              (wrap:com.google.android.libraries.wear.companion.settings.notifications.App:0x0075: INVOKE (r2v5 'appMuteState' com.google.android.libraries.wear.companion.settings.notifications.AppMuteState) VIRTUAL call: com.google.android.libraries.wear.companion.settings.notifications.AppMuteState.getApp():com.google.android.libraries.wear.companion.settings.notifications.App A[MD:():com.google.android.libraries.wear.companion.settings.notifications.App (m), WRAPPED])
                                             VIRTUAL call: com.google.android.libraries.wear.companion.settings.notifications.App.getPackageName():java.lang.String A[MD:():java.lang.String (m), WRAPPED])
                                              (wrap:boolean:NOT 
                                              (wrap:boolean:0x007d: INVOKE (r2v5 'appMuteState' com.google.android.libraries.wear.companion.settings.notifications.AppMuteState) VIRTUAL call: com.google.android.libraries.wear.companion.settings.notifications.AppMuteState.isMuted():boolean A[DONT_GENERATE, MD:():boolean (m), REMOVE, WRAPPED])
                                             A[WRAPPED])
                                              (wrap:com.heytap.health.watch.notification.INotificationBooleanCallback$Stub:0x0084: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$1$1.<init>():void type: CONSTRUCTOR)
                                             VIRTUAL call: com.heytap.health.watch.notification.c.e(java.lang.String, boolean, com.heytap.health.watch.notification.INotificationBooleanCallback):void A[MD:(java.lang.String, boolean, com.heytap.health.watch.notification.INotificationBooleanCallback):void (m)] in method: com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$invokeSuspend$$inlined$map$1.2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object, file: classes2.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:207)
                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:171)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$1$1, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 33 more
                                            */
                                        /*
                                            this = this;
                                            boolean r0 = r9 instanceof com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                            if (r0 == 0) goto L13
                                            r0 = r9
                                            com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                                            int r1 = r0.label
                                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                            r3 = r1 & r2
                                            if (r3 == 0) goto L13
                                            int r1 = r1 - r2
                                            r0.label = r1
                                            goto L18
                                        L13:
                                            com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$invokeSuspend$$inlined$map$1$2$1
                                            r0.<init>(r9)
                                        L18:
                                            java.lang.Object r9 = r0.result
                                            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                            int r2 = r0.label
                                            r3 = 1
                                            if (r2 == 0) goto L3a
                                            if (r2 != r3) goto L32
                                            java.lang.Object r7 = r0.L$3
                                            kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                                            java.lang.Object r7 = r0.L$1
                                            com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$invokeSuspend$$inlined$map$1$2$1 r7 = (com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                                            kotlin.ResultKt.throwOnFailure(r9)
                                            goto Lb1
                                        L32:
                                            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                                            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                                            r7.<init>(r8)
                                            throw r7
                                        L3a:
                                            kotlin.ResultKt.throwOnFailure(r9)
                                            kotlinx.coroutines.flow.FlowCollector r7 = r7.i
                                            r9 = r8
                                            com.google.android.libraries.wear.companion.settings.notifications.AppMuteStates r9 = (com.google.android.libraries.wear.companion.settings.notifications.AppMuteStates) r9
                                            java.util.List r9 = r9.getAllAppMuteStates()
                                            java.util.Iterator r9 = r9.iterator()
                                        L4a:
                                            boolean r2 = r9.hasNext()
                                            if (r2 == 0) goto L8b
                                            java.lang.Object r2 = r9.next()
                                            com.google.android.libraries.wear.companion.settings.notifications.AppMuteState r2 = (com.google.android.libraries.wear.companion.settings.notifications.AppMuteState) r2
                                            com.google.android.libraries.wear.companion.settings.notifications.App r4 = r2.getApp()
                                            com.google.android.libraries.wear.companion.settings.notifications.AppType r4 = r4.getType()
                                            com.google.android.libraries.wear.companion.settings.notifications.AppType r5 = com.google.android.libraries.wear.companion.settings.notifications.AppType.PHONE_PERSONAL
                                            if (r4 != r5) goto L4a
                                            com.google.android.libraries.wear.companion.settings.notifications.App r4 = r2.getApp()
                                            java.lang.String r4 = r4.getPackageName()
                                            java.lang.String r5 = "com.coloros.alarmclock"
                                            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
                                            if (r4 == 0) goto L73
                                            goto L4a
                                        L73:
                                            com.heytap.health.watch.notification.c r4 = com.heytap.health.watch.notification.c.a
                                            com.google.android.libraries.wear.companion.settings.notifications.App r5 = r2.getApp()
                                            java.lang.String r5 = r5.getPackageName()
                                            boolean r2 = r2.isMuted()
                                            r2 = r2 ^ r3
                                            com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$1$1 r6 = new com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$1$1
                                            r6.<init>()
                                            r4.e(r5, r2, r6)
                                            goto L4a
                                        L8b:
                                            kotlin.Unit r9 = kotlin.Unit.INSTANCE
                                            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                                            r0.L$0 = r2
                                            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                                            r0.L$1 = r2
                                            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                                            r0.L$2 = r8
                                            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                                            r0.L$3 = r8
                                            r8 = 0
                                            r0.I$0 = r8
                                            r0.label = r3
                                            java.lang.Object r7 = r7.emit(r9, r0)
                                            if (r7 != r1) goto Lb1
                                            return r1
                                        Lb1:
                                            kotlin.Unit r7 = kotlin.Unit.INSTANCE
                                            return r7
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.watch.notification.impl.apiprovider.NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                                    }
                                }

                                @Override // kotlinx.coroutines.flow.Flow
                                public Object collect(FlowCollector<? super Unit> flowCollector, Continuation continuation) {
                                    Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                                }
                            };
                            this.label = 1;
                            if (FlowKt.first(flow2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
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
                    return ((NotificationMainApisImpl$iBinder$1$syncWearOSSwitchesStatusToStub$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }
