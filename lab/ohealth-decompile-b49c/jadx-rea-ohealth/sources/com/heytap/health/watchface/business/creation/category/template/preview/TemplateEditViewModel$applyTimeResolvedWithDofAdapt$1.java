package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Rect;
import com.oplus.aiunit.vision.TemplateImageState;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.hen;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.qnm;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.NonCancellable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1", f = "TemplateEditViewModel.kt", i = {2, 2, 2, 2, 2, 2, 2}, l = {1224, 1358, 1257, 1358, 1358, 1358}, m = "invokeSuspend", n = {"snapshot", "sx", "sy", "tw", "th", "timeRect", "itemsToAdapt"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
@SourceDebugExtension({"SMAP\nTemplateEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2382:1\n1#2:2383\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AtomicInteger $atomicTimeGen;
    final /* synthetic */ TemplateTimeState $resolved;
    final /* synthetic */ int $screenH;
    final /* synthetic */ int $screenW;
    final /* synthetic */ int $timeGen;
    final /* synthetic */ String $workspaceRoot;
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
    final /* synthetic */ TemplateEditViewModel this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1$2", f = "TemplateEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AtomicInteger $atomicTimeGen;
        final /* synthetic */ int $timeGen;
        int label;
        final /* synthetic */ TemplateEditViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AtomicInteger atomicInteger, int i, TemplateEditViewModel templateEditViewModel, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$atomicTimeGen = atomicInteger;
            this.$timeGen = i;
            this.this$0 = templateEditViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$atomicTimeGen, this.$timeGen, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$atomicTimeGen.get() == this.$timeGen) {
                this.this$0.G0();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1(TemplateEditViewModel templateEditViewModel, AtomicInteger atomicInteger, int i, TemplateTimeState templateTimeState, int i2, int i3, String str, Continuation<? super TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditViewModel;
        this.$atomicTimeGen = atomicInteger;
        this.$timeGen = i;
        this.$resolved = templateTimeState;
        this.$screenW = i2;
        this.$screenH = i3;
        this.$workspaceRoot = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TemplateUiState invokeSuspend$lambda$2(TemplateTimeState templateTimeState, List list, List list2, TemplateUiState templateUiState) {
        TemplateTimeState templateTimeStateCopy$default = TemplateTimeState.copy$default(templateUiState.getTimeRender().f(), null, null, null, null, 0.0f, null, templateTimeState.getTimeBp(), templateTimeState.getSource(), templateTimeState.getStartX(), templateTimeState.getStartY(), templateTimeState.getWidth(), templateTimeState.getHeight(), templateTimeState.getStyleType(), templateTimeState.getTimeBgBp(), templateTimeState.getTimeBgStartX(), templateTimeState.getTimeBgStartY(), templateTimeState.getTimeBgWidth(), templateTimeState.getTimeBgHeight(), 63, null);
        return TemplateUiState.b(templateUiState, null, null, null, list == list2 ? templateUiState.getImage() : new TemplateImageState(list), templateUiState.getTimeRender().getMode() == TimeRenderMode.NORMAL ? templateUiState.getTimeRender().i(templateTimeStateCopy$default) : templateUiState.getTimeRender().h(templateTimeStateCopy$default), null, null, null, 0, null, 0, null, null, null, null, null, templateUiState.getMultiComposite(), "", null, null, 851943, null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1(this.this$0, this.$atomicTimeGen, this.$timeGen, this.$resolved, this.$screenW, this.$screenH, this.$workspaceRoot, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x02d0, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r0, r3, r22) == r2) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:12:0x0069, B:65:0x01c9, B:70:0x01d9, B:73:0x01e5, B:75:0x01fb, B:77:0x0209, B:78:0x026c, B:79:0x026f, B:82:0x0278, B:88:0x02d7, B:91:0x02e2, B:17:0x0079, B:23:0x008c, B:25:0x00a5, B:27:0x00af, B:28:0x00b6, B:33:0x00d9, B:35:0x00f7, B:37:0x00fd, B:39:0x0103, B:41:0x0107, B:47:0x0113, B:49:0x011c, B:51:0x0124, B:53:0x0159, B:57:0x0164, B:59:0x016e, B:61:0x0177, B:20:0x0080), top: B:100:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d9 A[Catch: all -> 0x0071, TRY_ENTER, TryCatch #0 {all -> 0x0071, blocks: (B:12:0x0069, B:65:0x01c9, B:70:0x01d9, B:73:0x01e5, B:75:0x01fb, B:77:0x0209, B:78:0x026c, B:79:0x026f, B:82:0x0278, B:88:0x02d7, B:91:0x02e2, B:17:0x0079, B:23:0x008c, B:25:0x00a5, B:27:0x00af, B:28:0x00b6, B:33:0x00d9, B:35:0x00f7, B:37:0x00fd, B:39:0x0103, B:41:0x0107, B:47:0x0113, B:49:0x011c, B:51:0x0124, B:53:0x0159, B:57:0x0164, B:59:0x016e, B:61:0x0177, B:20:0x0080), top: B:100:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d9 A[Catch: all -> 0x0071, TRY_ENTER, TryCatch #0 {all -> 0x0071, blocks: (B:12:0x0069, B:65:0x01c9, B:70:0x01d9, B:73:0x01e5, B:75:0x01fb, B:77:0x0209, B:78:0x026c, B:79:0x026f, B:82:0x0278, B:88:0x02d7, B:91:0x02e2, B:17:0x0079, B:23:0x008c, B:25:0x00a5, B:27:0x00af, B:28:0x00b6, B:33:0x00d9, B:35:0x00f7, B:37:0x00fd, B:39:0x0103, B:41:0x0107, B:47:0x0113, B:49:0x011c, B:51:0x0124, B:53:0x0159, B:57:0x0164, B:59:0x016e, B:61:0x0177, B:20:0x0080), top: B:100:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02d7 A[Catch: all -> 0x0071, TRY_ENTER, TryCatch #0 {all -> 0x0071, blocks: (B:12:0x0069, B:65:0x01c9, B:70:0x01d9, B:73:0x01e5, B:75:0x01fb, B:77:0x0209, B:78:0x026c, B:79:0x026f, B:82:0x0278, B:88:0x02d7, B:91:0x02e2, B:17:0x0079, B:23:0x008c, B:25:0x00a5, B:27:0x00af, B:28:0x00b6, B:33:0x00d9, B:35:0x00f7, B:37:0x00fd, B:39:0x0103, B:41:0x0107, B:47:0x0113, B:49:0x011c, B:51:0x0124, B:53:0x0159, B:57:0x0164, B:59:0x016e, B:61:0x0177, B:20:0x0080), top: B:100:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0352 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        TemplateUiState templateUiState;
        Float startX;
        Float startY;
        Float width;
        Float height;
        Rect rect;
        final List<TemplateImageItem> listB;
        final List<TemplateImageItem> list;
        Object objWithContext;
        Rect rect2;
        hen timePalette;
        Unit unit;
        NonCancellable nonCancellable;
        AnonymousClass2 anonymousClass2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
        } catch (Throwable th) {
            NonCancellable nonCancellable2 = NonCancellable.INSTANCE;
            AnonymousClass2 anonymousClass22 = new AnonymousClass2(this.$atomicTimeGen, this.$timeGen, this.this$0, null);
            this.L$0 = th;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.L$6 = null;
            this.label = 6;
            if (BuildersKt.withContext(nonCancellable2, anonymousClass22, this) != coroutine_suspended) {
                throw th;
            }
        }
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(100L, this) != coroutine_suspended) {
                    templateUiState = (TemplateUiState) this.this$0._uiState.getValue();
                    if (templateUiState.getTimeRender().getMode() != TimeRenderMode.SMART) {
                        if (this.$atomicTimeGen.get() == this.$timeGen) {
                            this.this$0.I0(this.$resolved);
                        }
                        Unit unit2 = Unit.INSTANCE;
                        NonCancellable nonCancellable3 = NonCancellable.INSTANCE;
                        AnonymousClass2 anonymousClass23 = new AnonymousClass2(this.$atomicTimeGen, this.$timeGen, this.this$0, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(templateUiState);
                        this.L$1 = unit2;
                        this.label = 2;
                        if (BuildersKt.withContext(nonCancellable3, anonymousClass23, this) != coroutine_suspended) {
                            return unit2;
                        }
                    } else {
                        startX = this.$resolved.getStartX();
                        startY = this.$resolved.getStartY();
                        width = this.$resolved.getWidth();
                        height = this.$resolved.getHeight();
                        qnm template = templateUiState.getTemplate();
                        if (template != null && (timePalette = template.getTimePalette()) != null && timePalette.getDof() && this.$screenW > 0 && this.$screenH > 0 && startX != null && startY != null && width != null && height != null && width.floatValue() > 0.0f && height.floatValue() > 0.0f) {
                            Rect rect3 = new Rect(MathKt.roundToInt(startX.floatValue()), MathKt.roundToInt(startY.floatValue()), MathKt.roundToInt(startX.floatValue() + width.floatValue()), MathKt.roundToInt(startY.floatValue() + height.floatValue()));
                            if (rect3.width() > 0 && rect3.height() > 0) {
                                rect = rect3;
                            }
                            listB = templateUiState.getImage().b();
                            if (rect != null || listB.isEmpty()) {
                                list = listB;
                                if (listB == null && this.$atomicTimeGen.get() == this.$timeGen) {
                                    TemplateEditViewModel templateEditViewModel = this.this$0;
                                    StringBuilder sb = new StringBuilder();
                                    int iMin = Math.min(list.size(), listB.size());
                                    for (int i = 0; i < iMin; i++) {
                                        TemplateImageItem templateImageItem = list.get(i);
                                        TemplateImageItem templateImageItem2 = listB.get(i);
                                        if (templateImageItem != templateImageItem2) {
                                            sb.append("[");
                                            sb.append(templateImageItem.getWidgetId());
                                            sb.append(" dof=");
                                            sb.append(templateImageItem.getDofEnabled());
                                            sb.append("->");
                                            sb.append(templateImageItem2.getDofEnabled());
                                            sb.append(" bg=");
                                            sb.append(templateEditViewModel.r1(templateImageItem.getBgPath()));
                                            sb.append("->");
                                            sb.append(templateEditViewModel.r1(templateImageItem2.getBgPath()));
                                            sb.append(" fg=");
                                            sb.append(templateEditViewModel.r1(templateImageItem.getFgPath()));
                                            sb.append("->");
                                            sb.append(templateEditViewModel.r1(templateImageItem2.getFgPath()));
                                            sb.append("]");
                                        }
                                    }
                                    String string = sb.toString();
                                    hnp.d("TemplateEditViewModel", "phase=dof_adapt_commit gen=" + this.$timeGen + " imageChanged=" + (listB != list) + " pathDiff=" + string + " note=updateState_will_trigger_rebuildPreview");
                                    TemplateEditViewModel templateEditViewModel2 = this.this$0;
                                    final TemplateTimeState templateTimeState = this.$resolved;
                                    templateEditViewModel2.L2(new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.c
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1.invokeSuspend$lambda$2(templateTimeState, listB, list, (TemplateUiState) obj2);
                                        }
                                    });
                                    NonCancellable nonCancellable4 = NonCancellable.INSTANCE;
                                    AnonymousClass2 anonymousClass24 = new AnonymousClass2(this.$atomicTimeGen, this.$timeGen, this.this$0, null);
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.L$4 = null;
                                    this.L$5 = null;
                                    this.L$6 = null;
                                    this.label = 5;
                                    break;
                                } else {
                                    hnp.d("TemplateEditViewModel", "phase=dof_adapt_abort_stale gen=" + this.$timeGen + " atomic=" + this.$atomicTimeGen.get() + " adaptedNull=" + (listB == null));
                                    Unit unit3 = Unit.INSTANCE;
                                    nonCancellable = NonCancellable.INSTANCE;
                                    anonymousClass2 = new AnonymousClass2(this.$atomicTimeGen, this.$timeGen, this.this$0, null);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(templateUiState);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(startX);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(startY);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(width);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(height);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(rect);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(list);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(listB);
                                    this.L$8 = unit3;
                                    this.label = 4;
                                    if (BuildersKt.withContext(nonCancellable, anonymousClass2, this) == coroutine_suspended) {
                                        return unit3;
                                    }
                                }
                            } else {
                                CoroutineDispatcher io2 = Dispatchers.getIO();
                                TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1$adaptedItems$1 templateEditViewModel$applyTimeResolvedWithDofAdapt$1$adaptedItems$1 = new TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1$adaptedItems$1(listB, this.$atomicTimeGen, this.$timeGen, this.this$0, rect, this.$screenW, this.$screenH, this.$workspaceRoot, null);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(templateUiState);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(startX);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(startY);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(width);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(height);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(rect);
                                this.L$6 = listB;
                                this.label = 3;
                                objWithContext = BuildersKt.withContext(io2, templateEditViewModel$applyTimeResolvedWithDofAdapt$1$adaptedItems$1, this);
                                if (objWithContext != coroutine_suspended) {
                                    rect2 = rect;
                                    List<TemplateImageItem> list2 = listB;
                                    listB = (List) objWithContext;
                                    list = list2;
                                    rect = rect2;
                                    if (listB == null) {
                                        if (listB == null) {
                                        }
                                        hnp.d("TemplateEditViewModel", "phase=dof_adapt_abort_stale gen=" + this.$timeGen + " atomic=" + this.$atomicTimeGen.get() + " adaptedNull=" + (listB == null));
                                        Unit unit32 = Unit.INSTANCE;
                                        nonCancellable = NonCancellable.INSTANCE;
                                        anonymousClass2 = new AnonymousClass2(this.$atomicTimeGen, this.$timeGen, this.this$0, null);
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(templateUiState);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(startX);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(startY);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(width);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(height);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(rect);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(list);
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(listB);
                                        this.L$8 = unit32;
                                        this.label = 4;
                                        if (BuildersKt.withContext(nonCancellable, anonymousClass2, this) == coroutine_suspended) {
                                        }
                                    }
                                }
                            }
                        }
                        rect = null;
                        listB = templateUiState.getImage().b();
                        if (rect != null) {
                        }
                        list = listB;
                        if (listB == null) {
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                ResultKt.throwOnFailure(obj);
                templateUiState = (TemplateUiState) this.this$0._uiState.getValue();
                if (templateUiState.getTimeRender().getMode() != TimeRenderMode.SMART) {
                }
                return coroutine_suspended;
            case 2:
                unit = (Unit) this.L$1;
                ResultKt.throwOnFailure(obj);
                return unit;
            case 3:
                List<TemplateImageItem> list3 = (List) this.L$6;
                rect2 = (Rect) this.L$5;
                height = (Float) this.L$4;
                width = (Float) this.L$3;
                startY = (Float) this.L$2;
                startX = (Float) this.L$1;
                templateUiState = (TemplateUiState) this.L$0;
                ResultKt.throwOnFailure(obj);
                listB = list3;
                objWithContext = obj;
                List<TemplateImageItem> list22 = listB;
                listB = (List) objWithContext;
                list = list22;
                rect = rect2;
                if (listB == null) {
                }
                return coroutine_suspended;
            case 4:
                unit = (Unit) this.L$8;
                ResultKt.throwOnFailure(obj);
                return unit;
            case 5:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 6:
                Throwable th2 = (Throwable) this.L$0;
                ResultKt.throwOnFailure(obj);
                throw th2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditViewModel$applyTimeResolvedWithDofAdapt$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
