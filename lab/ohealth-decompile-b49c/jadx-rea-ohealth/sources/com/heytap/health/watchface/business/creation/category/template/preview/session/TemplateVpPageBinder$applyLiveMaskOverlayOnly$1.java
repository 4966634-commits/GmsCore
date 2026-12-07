package com.heytap.health.watchface.business.creation.category.template.preview.session;

import android.graphics.Bitmap;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$applyLiveMaskOverlayOnly$1", f = "TemplateVpPageBinder.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {3054, 1113, 1131, 1158}, m = "invokeSuspend", n = {"$this$launch", "$this$withLock_u24default$iv", "$i$f$withLock", "$this$launch", "$this$withLock_u24default$iv", "liveTintGen", "$i$f$withLock", "$i$a$-withLock$default-TemplateVpPageBinder$applyLiveMaskOverlayOnly$1$1", "updatedInPlace", "$this$launch", "$this$withLock_u24default$iv", "liveTintGen", "$i$f$withLock", "$i$a$-withLock$default-TemplateVpPageBinder$applyLiveMaskOverlayOnly$1$1", "updatedInPlace", "$this$launch", "$this$withLock_u24default$iv", "liveTintGen", "$i$f$withLock", "$i$a$-withLock$default-TemplateVpPageBinder$applyLiveMaskOverlayOnly$1$1", "updatedInPlace"}, s = {"L$0", "L$1", "I$2", "L$0", "L$1", "L$5", "I$2", "I$3", "Z$0", "L$0", "L$1", "L$5", "I$2", "I$3", "Z$0", "L$0", "L$1", "L$5", "I$2", "I$3", "Z$0"})
@SourceDebugExtension({"SMAP\nTemplateVpPageBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpPageBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder$applyLiveMaskOverlayOnly$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3048:1\n116#2,8:3049\n125#2,2:3058\n1#3:3057\n*S KotlinDebug\n*F\n+ 1 TemplateVpPageBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder$applyLiveMaskOverlayOnly$1\n*L\n1085#1:3049,8\n1085#1:3058,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$applyLiveMaskOverlayOnly$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ i $cb;
    final /* synthetic */ TemplatePreviewFrame $frame;
    final /* synthetic */ int $generation;
    final /* synthetic */ long $maskRev;
    final /* synthetic */ int $mutationGen;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    int label;
    final /* synthetic */ TemplateVpPageBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$applyLiveMaskOverlayOnly$1(TemplateVpPageBinder templateVpPageBinder, int i, int i2, TemplatePreviewFrame templatePreviewFrame, long j, i iVar, Continuation<? super TemplateVpPageBinder$applyLiveMaskOverlayOnly$1> continuation) {
        super(2, continuation);
        this.this$0 = templateVpPageBinder;
        this.$mutationGen = i;
        this.$generation = i2;
        this.$frame = templatePreviewFrame;
        this.$maskRev = j;
        this.$cb = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4$lambda$1(TemplateVpPageBinder templateVpPageBinder, TemplatePreviewFrame templatePreviewFrame, int i, i iVar) {
        TemplateVpPageBinder.R(templateVpPageBinder, templatePreviewFrame, i, false, 4, null);
        if (iVar != null) {
            iVar.f(templatePreviewFrame, VpOverlayRefreshPlan.INSTANCE.a());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4$lambda$2(i iVar, TemplatePreviewFrame templatePreviewFrame) {
        if (iVar != null) {
            iVar.f(templatePreviewFrame, VpOverlayRefreshPlan.INSTANCE.a());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateVpPageBinder$applyLiveMaskOverlayOnly$1 templateVpPageBinder$applyLiveMaskOverlayOnly$1 = new TemplateVpPageBinder$applyLiveMaskOverlayOnly$1(this.this$0, this.$mutationGen, this.$generation, this.$frame, this.$maskRev, this.$cb, continuation);
        templateVpPageBinder$applyLiveMaskOverlayOnly$1.L$0 = obj;
        return templateVpPageBinder$applyLiveMaskOverlayOnly$1;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:(1:(1:(16:8|9|145|(1:148)|149|(2:151|(1:153))|159|(1:163)|164|208|209|210|211|(1:213)|214|215)(2:14|15))(22:16|262|17|18|134|135|93|242|136|(3:141|(15:144|145|(1:148)|149|(0)|159|(2:161|163)|164|208|209|210|211|(0)|214|215)|143)|157|158|159|(0)|164|208|209|210|211|(0)|214|215))(22:21|270|22|23|91|92|93|242|136|(4:138|141|(0)|143)|157|158|159|(0)|164|208|209|210|211|(0)|214|215)|245|191|195|(10:197|(1:201)|164|208|209|210|211|(0)|214|215)(1:204)) */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x04c0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x04c1, code lost:
    
        r6 = kotlin.Result.INSTANCE;
        kotlin.Result.m4889constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03d9 A[Catch: all -> 0x042f, TryCatch #7 {all -> 0x042f, blocks: (B:136:0x03d3, B:138:0x03d9, B:141:0x03e4, B:157:0x0432), top: B:242:0x03d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0421 A[Catch: all -> 0x0046, TryCatch #15 {all -> 0x0046, blocks: (B:9:0x0039, B:145:0x040d, B:148:0x0414, B:149:0x041b, B:151:0x0421, B:153:0x0427, B:159:0x0459, B:161:0x045f, B:163:0x0465, B:134:0x03a6, B:91:0x02a5), top: B:255:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x045f A[Catch: all -> 0x0046, TryCatch #15 {all -> 0x0046, blocks: (B:9:0x0039, B:145:0x040d, B:148:0x0414, B:149:0x041b, B:151:0x0421, B:153:0x0427, B:159:0x0459, B:161:0x045f, B:163:0x0465, B:134:0x03a6, B:91:0x02a5), top: B:255:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x04ce A[Catch: all -> 0x04fb, TryCatch #9 {all -> 0x04fb, blocks: (B:195:0x04ca, B:197:0x04ce, B:199:0x04f0, B:201:0x04f6, B:204:0x04ff, B:194:0x04c1, B:191:0x04b1), top: B:245:0x04b1, inners: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04ff A[Catch: all -> 0x04fb, TRY_LEAVE, TryCatch #9 {all -> 0x04fb, blocks: (B:195:0x04ca, B:197:0x04ce, B:199:0x04f0, B:201:0x04f6, B:204:0x04ff, B:194:0x04c1, B:191:0x04b1), top: B:245:0x04b1, inners: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x01f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02fb  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v39, types: [long] */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r26v4, types: [com.heytap.health.watchface.business.creation.category.template.preview.session.a] */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r3v24, types: [int] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v18, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v28, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        int i;
        ?? r4;
        long j;
        Mutex mutex;
        TemplateVpPageBinder templateVpPageBinder;
        TemplatePreviewFrame templatePreviewFrame;
        Throwable th;
        Mutex mutex2;
        Object obj2;
        int i2;
        final TemplatePreviewFrame templatePreviewFrame2;
        TemplateVpPageBinder templateVpPageBinder2;
        long j2;
        final i iVar;
        int i3;
        int i4;
        int i5;
        long j3;
        int i6;
        final TemplatePreviewFrame templatePreviewFrame3;
        Mutex mutex3;
        ?? r26;
        boolean zI1;
        final TemplateVpPageBinder templateVpPageBinder3;
        final int i7;
        a aVar;
        String pageId;
        Bitmap timeBp;
        String str;
        boolean z2;
        int size;
        boolean z3;
        boolean z4;
        Function0 function0;
        int i8;
        TemplatePreviewFrame templatePreviewFrame4;
        Mutex mutex4;
        long j4;
        Integer num;
        String str2;
        int i9;
        CoroutineScope coroutineScope;
        i iVar2;
        int i10;
        int i11;
        long j5;
        boolean z5;
        int i12;
        a aVar2;
        String pageId2;
        boolean z6;
        int size2;
        boolean z7;
        Function0 function02;
        int i13;
        i iVar3;
        boolean z8;
        boolean z9;
        i iVar4;
        int i14;
        int i15;
        Integer num2;
        boolean z10;
        Object objO;
        long j6;
        String str3;
        CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i16 = this.label;
        ?? r1 = 3;
        String str4 = " rev=";
        int i17 = 1;
        try {
            try {
            } catch (Throwable th2) {
                th = th2;
                i = i17;
                r4 = str4;
                j = r1;
            }
            try {
                if (i16 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Mutex mutex5 = this.this$0.liveMaskMutationMutex;
                    int i18 = this.$generation;
                    TemplateVpPageBinder templateVpPageBinder4 = this.this$0;
                    i2 = this.$mutationGen;
                    templatePreviewFrame2 = this.$frame;
                    long j7 = this.$maskRev;
                    i iVar5 = this.$cb;
                    this.L$0 = coroutineScope2;
                    this.L$1 = mutex5;
                    this.L$2 = templateVpPageBinder4;
                    this.L$3 = templatePreviewFrame2;
                    this.L$4 = iVar5;
                    this.I$0 = i18;
                    this.I$1 = i2;
                    this.J$0 = j7;
                    try {
                        this.I$2 = 0;
                        this.label = 1;
                        obj2 = null;
                        if (mutex5.lock(null, this) != coroutine_suspended) {
                            templateVpPageBinder2 = templateVpPageBinder4;
                            j2 = j7;
                            mutex2 = mutex5;
                            iVar = iVar5;
                            i3 = i18;
                            i4 = 0;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th3) {
                        th = th3;
                        z = false;
                    }
                } else if (i16 != 1) {
                    try {
                        if (i16 == 2) {
                            boolean z11 = this.Z$0;
                            int i19 = this.I$3;
                            int i20 = this.I$2;
                            long j8 = this.J$0;
                            int i21 = this.I$1;
                            int i22 = this.I$0;
                            Integer num3 = (Integer) this.L$5;
                            i iVar6 = (i) this.L$4;
                            TemplatePreviewFrame templatePreviewFrame5 = (TemplatePreviewFrame) this.L$3;
                            TemplateVpPageBinder templateVpPageBinder5 = (TemplateVpPageBinder) this.L$2;
                            Mutex mutex6 = (Mutex) this.L$1;
                            try {
                                ResultKt.throwOnFailure(obj);
                                i9 = i20;
                                num = num3;
                                templatePreviewFrame = templatePreviewFrame5;
                                coroutineScope = coroutineScope2;
                                z5 = z11;
                                mutex = mutex6;
                                iVar2 = iVar6;
                                templateVpPageBinder = templateVpPageBinder5;
                                str2 = " rev=";
                                i11 = i21;
                                i12 = i19;
                                j5 = j8;
                                i10 = i22;
                                z9 = z5;
                                hnp.a(templateVpPageBinder.logTag, "vp_preview applyLiveMaskOverlayOnly carrierOverlay page=" + templatePreviewFrame.getPageId() + str2 + j5 + " windowRestore=false inPlace=false");
                                iVar4 = iVar2;
                                coroutineScope2 = coroutineScope;
                                i14 = i9;
                                i15 = i12;
                                String str5 = str2;
                                num2 = num;
                                i = i10;
                                r4 = i11;
                                j = j5;
                                z10 = z9;
                                if (r4 == templateVpPageBinder.liveMaskMutationGeneration) {
                                    a aVar3 = templateVpPageBinder.session;
                                    this.L$0 = coroutineScope2;
                                    this.L$1 = mutex;
                                    this.L$2 = templateVpPageBinder;
                                    this.L$3 = templatePreviewFrame;
                                    this.L$4 = iVar4;
                                    this.L$5 = num2;
                                    this.I$0 = i;
                                    this.I$1 = r4;
                                    this.J$0 = j;
                                    this.I$2 = i14;
                                    this.I$3 = i15;
                                    this.Z$0 = z10;
                                    this.label = 4;
                                    objO = aVar3.o(this);
                                    if (objO != coroutine_suspended) {
                                    }
                                    return coroutine_suspended;
                                }
                                hnp.a(templateVpPageBinder.logTag, "vp_preview applyLiveMaskOverlayOnly skip commit mutationAborted page=" + templatePreviewFrame.getPageId() + str5 + j);
                                r1 = j;
                                str4 = r4;
                                i17 = i;
                                if (i17 == templateVpPageBinder.getBindGeneration()) {
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                j = j8;
                                r4 = i21;
                                i = i22;
                                templatePreviewFrame = templatePreviewFrame5;
                                templateVpPageBinder = templateVpPageBinder5;
                                mutex = mutex6;
                            }
                            mutex2 = mutex;
                            Unit unit = Unit.INSTANCE;
                            mutex2.unlock(null);
                            if (this.$mutationGen == this.this$0.liveMaskMutationGeneration) {
                            }
                            return Unit.INSTANCE;
                        }
                        if (i16 != 3) {
                            if (i16 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            long j9 = this.J$0;
                            ?? r3 = this.I$1;
                            i17 = this.I$0;
                            num2 = (Integer) this.L$5;
                            iVar4 = (i) this.L$4;
                            templatePreviewFrame = (TemplatePreviewFrame) this.L$3;
                            templateVpPageBinder = (TemplateVpPageBinder) this.L$2;
                            mutex = (Mutex) this.L$1;
                            ResultKt.throwOnFailure(obj);
                            objO = ((Result) obj).getValue();
                            j6 = j9;
                            str3 = r3;
                            ResultKt.throwOnFailure(objO);
                            if (num2 != null && iVar4 != null) {
                                iVar4.c(num2.intValue());
                            }
                            r1 = j6;
                            str4 = str3;
                            if (i17 == templateVpPageBinder.getBindGeneration()) {
                                r1 = j6;
                                str4 = str3;
                                if (templateVpPageBinder.getActive()) {
                                    templateVpPageBinder.session.play();
                                    r1 = j6;
                                    str4 = str3;
                                }
                            }
                            if (i17 == templateVpPageBinder.getBindGeneration() && str4 == templateVpPageBinder.liveMaskMutationGeneration) {
                                templateVpPageBinder.M0(templatePreviewFrame, r1);
                            }
                            mutex2 = mutex;
                            Unit unit2 = Unit.INSTANCE;
                            mutex2.unlock(null);
                            if (this.$mutationGen == this.this$0.liveMaskMutationGeneration) {
                                this.this$0.liveMaskPresentationMutationInFlight = false;
                            }
                            return Unit.INSTANCE;
                        }
                        boolean z12 = this.Z$0;
                        int i23 = this.I$3;
                        int i24 = this.I$2;
                        long j10 = this.J$0;
                        r4 = this.I$1;
                        int i25 = this.I$0;
                        Integer num4 = (Integer) this.L$5;
                        i iVar7 = (i) this.L$4;
                        TemplatePreviewFrame templatePreviewFrame6 = (TemplatePreviewFrame) this.L$3;
                        TemplateVpPageBinder templateVpPageBinder6 = (TemplateVpPageBinder) this.L$2;
                        Mutex mutex7 = (Mutex) this.L$1;
                        try {
                            ResultKt.throwOnFailure(obj);
                            i13 = i24;
                            num = num4;
                            iVar3 = iVar7;
                            z8 = z12;
                            mutex = mutex7;
                            str2 = " rev=";
                            i11 = r4;
                            i10 = i25;
                            templateVpPageBinder = templateVpPageBinder6;
                            i12 = i23;
                            j5 = j10;
                            templatePreviewFrame = templatePreviewFrame6;
                            z9 = z8;
                            hnp.a(templateVpPageBinder.logTag, "vp_preview applyLiveMaskOverlayOnly carrierOverlay page=" + templatePreviewFrame.getPageId() + str2 + j5 + " windowRestore=false inPlace=true");
                            i14 = i13;
                            iVar4 = iVar3;
                            i15 = i12;
                            String str52 = str2;
                            num2 = num;
                            i = i10;
                            r4 = i11;
                            j = j5;
                            z10 = z9;
                            try {
                            } catch (Throwable th5) {
                                th = th5;
                                th = th;
                                Result.Companion companion = Result.INSTANCE;
                                templateVpPageBinder.session.z();
                                Result.m4889constructorimpl(Unit.INSTANCE);
                                if (th instanceof CancellationException) {
                                }
                            }
                        } catch (Throwable th6) {
                            templateVpPageBinder = templateVpPageBinder6;
                            i = i25;
                            th = th6;
                            j = j10;
                            mutex = mutex7;
                            templatePreviewFrame = templatePreviewFrame6;
                        }
                        if (r4 == templateVpPageBinder.liveMaskMutationGeneration && templateVpPageBinder.session.t()) {
                            a aVar32 = templateVpPageBinder.session;
                            this.L$0 = coroutineScope2;
                            this.L$1 = mutex;
                            this.L$2 = templateVpPageBinder;
                            this.L$3 = templatePreviewFrame;
                            this.L$4 = iVar4;
                            this.L$5 = num2;
                            this.I$0 = i;
                            this.I$1 = r4;
                            this.J$0 = j;
                            this.I$2 = i14;
                            this.I$3 = i15;
                            this.Z$0 = z10;
                            this.label = 4;
                            objO = aVar32.o(this);
                            if (objO != coroutine_suspended) {
                                j6 = j;
                                str3 = r4;
                                i17 = i;
                                ResultKt.throwOnFailure(objO);
                                if (num2 != null) {
                                    iVar4.c(num2.intValue());
                                }
                                r1 = j6;
                                str4 = str3;
                                if (i17 == templateVpPageBinder.getBindGeneration()) {
                                }
                                if (i17 == templateVpPageBinder.getBindGeneration()) {
                                    templateVpPageBinder.M0(templatePreviewFrame, r1);
                                }
                                mutex2 = mutex;
                                Unit unit22 = Unit.INSTANCE;
                                mutex2.unlock(null);
                                if (this.$mutationGen == this.this$0.liveMaskMutationGeneration) {
                                }
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        }
                        hnp.a(templateVpPageBinder.logTag, "vp_preview applyLiveMaskOverlayOnly skip commit mutationAborted page=" + templatePreviewFrame.getPageId() + str52 + j);
                        r1 = j;
                        str4 = r4;
                        i17 = i;
                        if (i17 == templateVpPageBinder.getBindGeneration()) {
                        }
                        mutex2 = mutex;
                        Unit unit222 = Unit.INSTANCE;
                        mutex2.unlock(null);
                        if (this.$mutationGen == this.this$0.liveMaskMutationGeneration) {
                        }
                        return Unit.INSTANCE;
                        Result.Companion companion2 = Result.INSTANCE;
                        templateVpPageBinder.session.z();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                        if (th instanceof CancellationException) {
                            throw th;
                        }
                        hnp.b(templateVpPageBinder.logTag, "applyLiveMaskOverlayOnly presentationMutation failed: " + th.getMessage());
                        if (i == templateVpPageBinder.getBindGeneration() && r4 == templateVpPageBinder.liveMaskMutationGeneration) {
                            templateVpPageBinder.M0(templatePreviewFrame, j);
                        }
                        mutex2 = mutex;
                        Unit unit2222 = Unit.INSTANCE;
                        mutex2.unlock(null);
                        if (this.$mutationGen == this.this$0.liveMaskMutationGeneration) {
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th7) {
                        th = th7;
                        mutex2 = mutex;
                        z = false;
                        obj2 = null;
                        try {
                            mutex2.unlock(obj2);
                            throw th;
                        } catch (Throwable th8) {
                            th = th8;
                        }
                    }
                } else {
                    int i26 = this.I$2;
                    long j11 = this.J$0;
                    int i27 = this.I$1;
                    i3 = this.I$0;
                    i iVar8 = (i) this.L$4;
                    TemplatePreviewFrame templatePreviewFrame7 = (TemplatePreviewFrame) this.L$3;
                    TemplateVpPageBinder templateVpPageBinder7 = (TemplateVpPageBinder) this.L$2;
                    Mutex mutex8 = (Mutex) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    j2 = j11;
                    i2 = i27;
                    templatePreviewFrame2 = templatePreviewFrame7;
                    templateVpPageBinder2 = templateVpPageBinder7;
                    obj2 = null;
                    iVar = iVar8;
                    mutex2 = mutex8;
                    i4 = i26;
                }
            } catch (Throwable th9) {
                th = th9;
                z = false;
                mutex2.unlock(obj2);
                throw th;
            }
        } catch (Throwable th10) {
            th = th10;
            z = false;
        }
        if (i3 == templateVpPageBinder2.getBindGeneration()) {
            try {
                if (i2 == templateVpPageBinder2.liveMaskMutationGeneration) {
                    if (templateVpPageBinder2.session.t()) {
                        try {
                            String str6 = templateVpPageBinder2.logTag;
                            String pageId3 = templatePreviewFrame2.getPageId();
                            StringBuilder sb = new StringBuilder();
                            i5 = i3;
                            sb.append("vp_preview applyLiveMaskOverlayOnly reclaim gate page=");
                            sb.append(pageId3);
                            sb.append(" rev=");
                            sb.append(j2);
                            hnp.a(str6, sb.toString());
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                templateVpPageBinder2.session.z();
                                Result.m4889constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th11) {
                                Result.Companion companion4 = Result.INSTANCE;
                                Result.m4889constructorimpl(ResultKt.createFailure(th11));
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            z = false;
                            obj2 = null;
                            mutex2.unlock(obj2);
                            throw th;
                        }
                    } else {
                        i5 = i3;
                    }
                    templateVpPageBinder2.session.w();
                    Integer numBoxInt = iVar != null ? Boxing.boxInt(iVar.getLiveTintEpoch()) : null;
                    try {
                        r26 = templateVpPageBinder2.session;
                        a.L0(r26, null, null, null, 4, null);
                        templateVpPageBinder2.session.l(false);
                    } catch (Throwable th13) {
                        th = th13;
                        j3 = j2;
                        i6 = i2;
                        templatePreviewFrame3 = templatePreviewFrame2;
                    }
                    if (iVar == null) {
                        templatePreviewFrame3 = templatePreviewFrame2;
                        zI1 = TemplateVpPageBinder.I1(templateVpPageBinder2, templatePreviewFrame3, i5, null, 4, null);
                        templateVpPageBinder3 = templateVpPageBinder2;
                        i7 = i5;
                        if (zI1) {
                        }
                        return coroutine_suspended;
                    }
                    try {
                        iVar.b();
                        iVar.F(templatePreviewFrame2);
                        templatePreviewFrame3 = templatePreviewFrame2;
                        try {
                            zI1 = TemplateVpPageBinder.I1(templateVpPageBinder2, templatePreviewFrame3, i5, null, 4, null);
                            templateVpPageBinder3 = templateVpPageBinder2;
                            i7 = i5;
                            try {
                            } catch (Throwable th14) {
                                th = th14;
                            }
                        } catch (Throwable th15) {
                            th = th15;
                            j3 = j2;
                            i6 = i2;
                            mutex3 = mutex2;
                            th = th;
                            templateVpPageBinder = templateVpPageBinder2;
                            templatePreviewFrame = templatePreviewFrame3;
                            i = i5;
                            mutex = mutex3;
                            r4 = i6;
                            j = j3;
                            Result.Companion companion22 = Result.INSTANCE;
                            templateVpPageBinder.session.z();
                            Result.m4889constructorimpl(Unit.INSTANCE);
                            if (th instanceof CancellationException) {
                            }
                        }
                    } catch (Throwable th16) {
                        th = th16;
                        j = j2;
                        r4 = i2;
                        templatePreviewFrame = templatePreviewFrame2;
                        mutex = mutex2;
                        templateVpPageBinder = templateVpPageBinder2;
                        i = i5;
                    }
                    if (zI1) {
                        try {
                            aVar = templateVpPageBinder3.session;
                            pageId = templatePreviewFrame2.getPageId();
                            TemplateTimeState time = templatePreviewFrame2.getTime();
                            if (time != null) {
                                try {
                                    timeBp = time.getTimeBp();
                                } catch (Throwable th17) {
                                    i = i7;
                                    j = j2;
                                    th = th17;
                                    r4 = i2;
                                    mutex = mutex2;
                                    templateVpPageBinder = templateVpPageBinder3;
                                    templatePreviewFrame = templatePreviewFrame2;
                                }
                            } else {
                                timeBp = null;
                            }
                            if (timeBp != null) {
                                str = " rev=";
                                z2 = true;
                            } else {
                                str = " rev=";
                                z2 = false;
                            }
                            size = templatePreviewFrame2.m().size();
                            z3 = templatePreviewFrame2.getSticker() != null;
                            z4 = z2;
                            function0 = new Function0() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.session.b
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TemplateVpPageBinder$applyLiveMaskOverlayOnly$1.invokeSuspend$lambda$4$lambda$1(templateVpPageBinder3, templatePreviewFrame2, i7, iVar);
                                }
                            };
                            this.L$0 = coroutineScope2;
                            this.L$1 = mutex2;
                            this.L$2 = templateVpPageBinder3;
                            this.L$3 = templatePreviewFrame2;
                            this.L$4 = iVar;
                            this.L$5 = numBoxInt;
                            this.I$0 = i7;
                            this.I$1 = i2;
                            this.J$0 = j2;
                            this.I$2 = i4;
                            int i28 = i4;
                            this.I$3 = 0;
                            this.Z$0 = zI1;
                            this.label = 2;
                            i8 = i2;
                            templatePreviewFrame4 = templatePreviewFrame2;
                            mutex4 = mutex2;
                            j4 = j2;
                            num = numBoxInt;
                            str2 = str;
                            i9 = i28;
                            coroutineScope = coroutineScope2;
                            iVar2 = iVar;
                        } catch (Throwable th18) {
                            th = th18;
                            j3 = j2;
                            i6 = i2;
                            templatePreviewFrame3 = templatePreviewFrame2;
                            templateVpPageBinder2 = templateVpPageBinder3;
                            r26 = mutex2;
                            th = th;
                            templateVpPageBinder = templateVpPageBinder2;
                            templatePreviewFrame = templatePreviewFrame3;
                            mutex = r26;
                            i = i7;
                            r4 = i6;
                            j = j3;
                            Result.Companion companion222 = Result.INSTANCE;
                            templateVpPageBinder.session.z();
                            Result.m4889constructorimpl(Unit.INSTANCE);
                            if (th instanceof CancellationException) {
                            }
                        }
                        if (a.V0(aVar, "liveMaskSlotOverlay", pageId, z4, size, z3, false, null, function0, this, 64, null) != coroutine_suspended) {
                            templateVpPageBinder = templateVpPageBinder3;
                            templatePreviewFrame = templatePreviewFrame4;
                            mutex = mutex4;
                            i10 = i7;
                            i11 = i8;
                            j5 = j4;
                            z5 = zI1;
                            i12 = 0;
                            z9 = z5;
                            hnp.a(templateVpPageBinder.logTag, "vp_preview applyLiveMaskOverlayOnly carrierOverlay page=" + templatePreviewFrame.getPageId() + str2 + j5 + " windowRestore=false inPlace=false");
                            iVar4 = iVar2;
                            coroutineScope2 = coroutineScope;
                            i14 = i9;
                            i15 = i12;
                            String str522 = str2;
                            num2 = num;
                            i = i10;
                            r4 = i11;
                            j = j5;
                            z10 = z9;
                            if (r4 == templateVpPageBinder.liveMaskMutationGeneration) {
                            }
                            hnp.a(templateVpPageBinder.logTag, "vp_preview applyLiveMaskOverlayOnly skip commit mutationAborted page=" + templatePreviewFrame.getPageId() + str522 + j);
                            r1 = j;
                            str4 = r4;
                            i17 = i;
                            if (i17 == templateVpPageBinder.getBindGeneration()) {
                            }
                            mutex2 = mutex;
                            Unit unit22222 = Unit.INSTANCE;
                            mutex2.unlock(null);
                            if (this.$mutationGen == this.this$0.liveMaskMutationGeneration) {
                            }
                            return Unit.INSTANCE;
                        }
                    } else {
                        int i29 = i4;
                        j3 = j2;
                        i6 = i2;
                        templatePreviewFrame3 = templatePreviewFrame2;
                        templateVpPageBinder2 = templateVpPageBinder3;
                        mutex3 = mutex2;
                        Integer num5 = numBoxInt;
                        str2 = " rev=";
                        final i iVar9 = iVar;
                        try {
                            aVar2 = templateVpPageBinder2.session;
                            pageId2 = templatePreviewFrame3.getPageId();
                            TemplateTimeState time2 = templatePreviewFrame3.getTime();
                            z6 = (time2 != null ? time2.getTimeBp() : null) != null;
                            size2 = templatePreviewFrame3.m().size();
                            z7 = templatePreviewFrame3.getSticker() != null;
                            try {
                                function02 = new Function0() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.session.c
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TemplateVpPageBinder$applyLiveMaskOverlayOnly$1.invokeSuspend$lambda$4$lambda$2(iVar9, templatePreviewFrame3);
                                    }
                                };
                                this.L$0 = coroutineScope2;
                                try {
                                    this.L$1 = mutex3;
                                    try {
                                        this.L$2 = templateVpPageBinder2;
                                        this.L$3 = templatePreviewFrame3;
                                        this.L$4 = iVar9;
                                        templatePreviewFrame3 = templatePreviewFrame3;
                                        try {
                                            this.L$5 = num5;
                                            num = num5;
                                            try {
                                                this.I$0 = i7;
                                                i5 = i7;
                                                try {
                                                    this.I$1 = i6;
                                                    i6 = i6;
                                                    try {
                                                        this.J$0 = j3;
                                                        j3 = j3;
                                                        try {
                                                            this.I$2 = i29;
                                                            this.I$3 = 0;
                                                            i13 = i29;
                                                            this.Z$0 = zI1;
                                                            this.label = 3;
                                                            mutex3 = mutex3;
                                                            templateVpPageBinder2 = templateVpPageBinder2;
                                                            iVar3 = iVar9;
                                                            coroutineScope2 = coroutineScope2;
                                                            try {
                                                            } catch (Throwable th19) {
                                                                th = th19;
                                                                th = th;
                                                                templateVpPageBinder = templateVpPageBinder2;
                                                                templatePreviewFrame = templatePreviewFrame3;
                                                                i = i5;
                                                                mutex = mutex3;
                                                                r4 = i6;
                                                                j = j3;
                                                                Result.Companion companion2222 = Result.INSTANCE;
                                                                templateVpPageBinder.session.z();
                                                                Result.m4889constructorimpl(Unit.INSTANCE);
                                                                if (th instanceof CancellationException) {
                                                                }
                                                            }
                                                        } catch (Throwable th20) {
                                                            th = th20;
                                                            mutex3 = mutex3;
                                                            templateVpPageBinder2 = templateVpPageBinder2;
                                                            th = th;
                                                            templateVpPageBinder = templateVpPageBinder2;
                                                            templatePreviewFrame = templatePreviewFrame3;
                                                            i = i5;
                                                            mutex = mutex3;
                                                            r4 = i6;
                                                            j = j3;
                                                            Result.Companion companion22222 = Result.INSTANCE;
                                                            templateVpPageBinder.session.z();
                                                            Result.m4889constructorimpl(Unit.INSTANCE);
                                                            if (th instanceof CancellationException) {
                                                            }
                                                        }
                                                    } catch (Throwable th21) {
                                                        th = th21;
                                                        j3 = j3;
                                                    }
                                                } catch (Throwable th22) {
                                                    th = th22;
                                                    i6 = i6;
                                                }
                                            } catch (Throwable th23) {
                                                th = th23;
                                                i5 = i7;
                                            }
                                        } catch (Throwable th24) {
                                            th = th24;
                                            mutex3 = mutex3;
                                            templateVpPageBinder2 = templateVpPageBinder2;
                                            i5 = i7;
                                            th = th;
                                            templateVpPageBinder = templateVpPageBinder2;
                                            templatePreviewFrame = templatePreviewFrame3;
                                            i = i5;
                                            mutex = mutex3;
                                            r4 = i6;
                                            j = j3;
                                            Result.Companion companion222222 = Result.INSTANCE;
                                            templateVpPageBinder.session.z();
                                            Result.m4889constructorimpl(Unit.INSTANCE);
                                            if (th instanceof CancellationException) {
                                            }
                                        }
                                    } catch (Throwable th25) {
                                        th = th25;
                                        templatePreviewFrame3 = templatePreviewFrame3;
                                    }
                                } catch (Throwable th26) {
                                    th = th26;
                                    templatePreviewFrame3 = templatePreviewFrame3;
                                    mutex3 = mutex3;
                                }
                            } catch (Throwable th27) {
                                th = th27;
                                templatePreviewFrame3 = templatePreviewFrame3;
                            }
                        } catch (Throwable th28) {
                            th = th28;
                        }
                        if (a.V0(aVar2, "liveMaskSlotOverlayInPlace", pageId2, z6, size2, z7, true, null, function02, this, 64, null) != coroutine_suspended) {
                            templateVpPageBinder = templateVpPageBinder2;
                            templatePreviewFrame = templatePreviewFrame3;
                            i10 = i5;
                            mutex = mutex3;
                            i11 = i6;
                            j5 = j3;
                            z8 = zI1;
                            i12 = 0;
                            z9 = z8;
                            hnp.a(templateVpPageBinder.logTag, "vp_preview applyLiveMaskOverlayOnly carrierOverlay page=" + templatePreviewFrame.getPageId() + str2 + j5 + " windowRestore=false inPlace=true");
                            i14 = i13;
                            iVar4 = iVar3;
                            i15 = i12;
                            String str5222 = str2;
                            num2 = num;
                            i = i10;
                            r4 = i11;
                            j = j5;
                            z10 = z9;
                            if (r4 == templateVpPageBinder.liveMaskMutationGeneration) {
                            }
                            hnp.a(templateVpPageBinder.logTag, "vp_preview applyLiveMaskOverlayOnly skip commit mutationAborted page=" + templatePreviewFrame.getPageId() + str5222 + j);
                            r1 = j;
                            str4 = r4;
                            i17 = i;
                            if (i17 == templateVpPageBinder.getBindGeneration()) {
                            }
                            mutex2 = mutex;
                            Unit unit222222 = Unit.INSTANCE;
                            mutex2.unlock(null);
                            if (this.$mutationGen == this.this$0.liveMaskMutationGeneration) {
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                    if (this.$mutationGen == this.this$0.liveMaskMutationGeneration) {
                        this.this$0.liveMaskPresentationMutationInFlight = z;
                    }
                    throw th;
                }
            } catch (Throwable th29) {
                th = th29;
                z = false;
                obj2 = null;
                mutex2.unlock(obj2);
                throw th;
            }
        }
        mutex2 = mutex2;
        Unit unit2222222 = Unit.INSTANCE;
        mutex2.unlock(null);
        if (this.$mutationGen == this.this$0.liveMaskMutationGeneration) {
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpPageBinder$applyLiveMaskOverlayOnly$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
