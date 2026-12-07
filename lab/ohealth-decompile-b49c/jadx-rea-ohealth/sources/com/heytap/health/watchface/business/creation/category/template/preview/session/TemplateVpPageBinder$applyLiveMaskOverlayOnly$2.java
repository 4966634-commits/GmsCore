package com.heytap.health.watchface.business.creation.category.template.preview.session;

import android.graphics.Bitmap;
import android.widget.FrameLayout;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.g3n;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.i1n;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder$applyLiveMaskOverlayOnly$2", f = "TemplateVpPageBinder.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {3054, 1223, 1240}, m = "invokeSuspend", n = {"$this$launch", "$this$withLock_u24default$iv", "$i$f$withLock", "$this$launch", "$this$withLock_u24default$iv", "bgMask", "fgMask", "$i$f$withLock", "$i$a$-withLock$default-TemplateVpPageBinder$applyLiveMaskOverlayOnly$2$1", "hostW", "hostH", "$this$launch", "$this$withLock_u24default$iv", "bgMask", "fgMask", "$i$f$withLock", "$i$a$-withLock$default-TemplateVpPageBinder$applyLiveMaskOverlayOnly$2$1", "hostW", "hostH", "restored"}, s = {"L$0", "L$1", "I$2", "L$0", "L$1", "L$5", "L$6", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$4", "L$5", "I$2", "I$3", "I$4", "I$5", "Z$0"})
@SourceDebugExtension({"SMAP\nTemplateVpPageBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpPageBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder$applyLiveMaskOverlayOnly$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3048:1\n116#2,8:3049\n125#2,2:3058\n1#3:3057\n*S KotlinDebug\n*F\n+ 1 TemplateVpPageBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/session/TemplateVpPageBinder$applyLiveMaskOverlayOnly$2\n*L\n1197#1:3049,8\n1197#1:3058,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVpPageBinder$applyLiveMaskOverlayOnly$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ i $cb;
    final /* synthetic */ TemplatePreviewFrame $frame;
    final /* synthetic */ int $generation;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ long $maskRev;
    final /* synthetic */ int $mutationGen;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    boolean Z$0;
    int label;
    final /* synthetic */ TemplateVpPageBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpPageBinder$applyLiveMaskOverlayOnly$2(TemplateVpPageBinder templateVpPageBinder, int i, int i2, TemplatePreviewFrame templatePreviewFrame, long j, TemplateImageItem templateImageItem, i iVar, Continuation<? super TemplateVpPageBinder$applyLiveMaskOverlayOnly$2> continuation) {
        super(2, continuation);
        this.this$0 = templateVpPageBinder;
        this.$mutationGen = i;
        this.$generation = i2;
        this.$frame = templatePreviewFrame;
        this.$maskRev = j;
        this.$item = templateImageItem;
        this.$cb = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateVpPageBinder$applyLiveMaskOverlayOnly$2 templateVpPageBinder$applyLiveMaskOverlayOnly$2 = new TemplateVpPageBinder$applyLiveMaskOverlayOnly$2(this.this$0, this.$mutationGen, this.$generation, this.$frame, this.$maskRev, this.$item, this.$cb, continuation);
        templateVpPageBinder$applyLiveMaskOverlayOnly$2.L$0 = obj;
        return templateVpPageBinder$applyLiveMaskOverlayOnly$2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0345 A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:8:0x0037, B:94:0x02ec, B:96:0x02f5, B:98:0x02fb, B:111:0x033f, B:113:0x0345, B:115:0x034b), top: B:153:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0379 A[Catch: all -> 0x03a5, TryCatch #2 {all -> 0x03a5, blocks: (B:128:0x0375, B:130:0x0379, B:132:0x039b, B:134:0x03a1, B:137:0x03a9, B:127:0x036c, B:124:0x035c), top: B:155:0x035c, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03a9 A[Catch: all -> 0x03a5, TRY_LEAVE, TryCatch #2 {all -> 0x03a5, blocks: (B:128:0x0375, B:130:0x0379, B:132:0x039b, B:134:0x03a1, B:137:0x03a9, B:127:0x036c, B:124:0x035c), top: B:155:0x035c, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03ba A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02f5 A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:8:0x0037, B:94:0x02ec, B:96:0x02f5, B:98:0x02fb, B:111:0x033f, B:113:0x0345, B:115:0x034b), top: B:153:0x0037 }] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r24v1, types: [com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v7, types: [float] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17, types: [com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20, types: [com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder] */
    /* JADX WARN: Type inference failed for: r7v21, types: [com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v26, types: [com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v8, types: [com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateVpPageBinder] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        int i;
        int i2;
        TemplateVpPageBinder templateVpPageBinder;
        long j;
        TemplateImageItem templateImageItem;
        i iVar;
        int i3;
        TemplatePreviewFrame templatePreviewFrame;
        Object obj2;
        int i4;
        Throwable th;
        TemplatePreviewFrame templatePreviewFrame2;
        ?? r7;
        Mutex mutex2;
        Bitmap bitmapK;
        Bitmap bitmapM;
        int iCoerceAtLeast;
        int iCoerceAtLeast2;
        int i5;
        Object objN1;
        Object obj3;
        int i6;
        int i7;
        int i8;
        ?? r72;
        TemplateImageItem templateImageItem2;
        int i9;
        FrameLayout previewHost;
        FrameLayout previewHost2;
        TemplatePreviewFrame templatePreviewFrame3;
        int i10;
        TemplatePreviewFrame templatePreviewFrame4;
        CoroutineScope coroutineScope;
        int i11;
        boolean zBooleanValue;
        Object obj4;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        ?? textureWindowPanY;
        TemplatePreviewFrame templatePreviewFrame5;
        ?? sb;
        ?? r24;
        int i17;
        ?? r73;
        long j2;
        int i18;
        Object objO;
        ?? r74;
        int i19;
        CoroutineScope coroutineScope2;
        int i20;
        int i21;
        int bindGeneration;
        CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i22 = this.label;
        try {
            try {
                if (i22 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Mutex mutex3 = this.this$0.liveMaskMutationMutex;
                    int i23 = this.$generation;
                    TemplateVpPageBinder templateVpPageBinder2 = this.this$0;
                    int i24 = this.$mutationGen;
                    TemplatePreviewFrame templatePreviewFrame6 = this.$frame;
                    long j3 = this.$maskRev;
                    TemplateImageItem templateImageItem3 = this.$item;
                    i iVar2 = this.$cb;
                    this.L$0 = coroutineScope3;
                    this.L$1 = mutex3;
                    this.L$2 = templateVpPageBinder2;
                    this.L$3 = templatePreviewFrame6;
                    this.L$4 = templateImageItem3;
                    this.L$5 = iVar2;
                    this.I$0 = i23;
                    this.I$1 = i24;
                    this.J$0 = j3;
                    this.I$2 = 0;
                    this.label = 1;
                    if (mutex3.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex = mutex3;
                    i = i23;
                    i2 = i24;
                    templateVpPageBinder = templateVpPageBinder2;
                    j = j3;
                    templateImageItem = templateImageItem3;
                    iVar = iVar2;
                    i3 = 0;
                    templatePreviewFrame = templatePreviewFrame6;
                } else {
                    if (i22 != 1) {
                        if (i22 != 2) {
                            if (i22 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            j2 = this.J$0;
                            i2 = this.I$1;
                            i17 = this.I$0;
                            templatePreviewFrame2 = (TemplatePreviewFrame) this.L$3;
                            r73 = (TemplateVpPageBinder) this.L$2;
                            mutex2 = (Mutex) this.L$1;
                            try {
                                ResultKt.throwOnFailure(obj);
                                objO = ((Result) obj).getValue();
                                i21 = i17;
                                r74 = r73;
                                ResultKt.throwOnFailure(objO);
                                bindGeneration = r74.getBindGeneration();
                                i17 = i21;
                                r73 = r74;
                                if (i21 == bindGeneration) {
                                    boolean active = r74.getActive();
                                    i17 = i21;
                                    r73 = r74;
                                    if (active) {
                                        r74.session.play();
                                        i17 = i21;
                                        r73 = r74;
                                    }
                                }
                                if (i17 == r73.getBindGeneration() && i2 == r73.liveMaskMutationGeneration) {
                                    r73.M0(templatePreviewFrame2, j2);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j = j2;
                                i20 = i17;
                                coroutineScope2 = r73;
                                th = th;
                                i19 = i20;
                                r7 = coroutineScope2;
                                try {
                                    try {
                                        Result.Companion companion = Result.INSTANCE;
                                        r7.session.z();
                                        Result.m4889constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        mutex = mutex2;
                                    }
                                } catch (Throwable th4) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    Result.m4889constructorimpl(ResultKt.createFailure(th4));
                                }
                                if (th instanceof CancellationException) {
                                    throw th;
                                }
                                hnp.b(r7.logTag, "applyLiveMaskOverlayOnly legacy presentationMutation failed: " + th.getMessage());
                                if (i19 == r7.getBindGeneration() && i2 == r7.liveMaskMutationGeneration) {
                                    r7.M0(templatePreviewFrame2, j);
                                }
                                mutex = mutex2;
                                Unit unit = Unit.INSTANCE;
                                mutex.unlock(null);
                                return Unit.INSTANCE;
                            }
                            mutex = mutex2;
                            Unit unit2 = Unit.INSTANCE;
                            mutex.unlock(null);
                            return Unit.INSTANCE;
                        }
                        int i25 = this.I$5;
                        int i26 = this.I$4;
                        int i27 = this.I$3;
                        int i28 = this.I$2;
                        long j4 = this.J$0;
                        int i29 = this.I$1;
                        int i30 = this.I$0;
                        Bitmap bitmap = (Bitmap) this.L$6;
                        Bitmap bitmap2 = (Bitmap) this.L$5;
                        TemplateImageItem templateImageItem4 = (TemplateImageItem) this.L$4;
                        TemplatePreviewFrame templatePreviewFrame7 = (TemplatePreviewFrame) this.L$3;
                        TemplateVpPageBinder templateVpPageBinder3 = (TemplateVpPageBinder) this.L$2;
                        Mutex mutex4 = (Mutex) this.L$1;
                        try {
                            ResultKt.throwOnFailure(obj);
                            bitmapK = bitmap2;
                            i2 = i29;
                            bitmapM = bitmap;
                            i7 = i25;
                            mutex = mutex4;
                            obj3 = coroutine_suspended;
                            i6 = i26;
                            i10 = i30;
                            templateImageItem2 = templateImageItem4;
                            i9 = i27;
                            i8 = i28;
                            r72 = templateVpPageBinder3;
                            templatePreviewFrame3 = templatePreviewFrame7;
                            j = j4;
                            try {
                                Boolean bool = (Boolean) obj;
                                TemplateImageItem templateImageItem5 = templateImageItem2;
                                zBooleanValue = bool.booleanValue();
                                obj4 = obj3;
                                String str = r72.logTag;
                                i12 = i7;
                                String pageId = templatePreviewFrame3.getPageId();
                                i13 = i6;
                                float textureWindowVisibleW = templateImageItem5.getTextureWindowVisibleW();
                                i14 = i9;
                                float textureWindowVisibleH = templateImageItem5.getTextureWindowVisibleH();
                                i15 = i8;
                                float textureWindowPanX = templateImageItem5.getTextureWindowPanX();
                                i16 = i10 == true ? 1 : 0;
                                try {
                                    textureWindowPanY = templateImageItem5.getTextureWindowPanY();
                                    templatePreviewFrame5 = templatePreviewFrame3;
                                    try {
                                        sb = new StringBuilder();
                                        r24 = r72;
                                        try {
                                            sb.append("vp_preview applyLiveMaskOverlayOnly page=");
                                            sb.append(pageId);
                                            sb.append(" rev=");
                                            sb.append(j);
                                            sb.append(" borderOnly=true windowRestore=");
                                            sb.append(zBooleanValue);
                                            sb.append(" tw=");
                                            sb.append(textureWindowVisibleW);
                                            sb.append("x");
                                            sb.append(textureWindowVisibleH);
                                            sb.append(" pan=(");
                                            sb.append(textureWindowPanX);
                                            sb.append(Consistents.CONTACT_DOS);
                                            sb.append(textureWindowPanY);
                                            sb.append(")");
                                            hnp.a(str, sb.toString());
                                            try {
                                            } catch (Throwable th5) {
                                                th = th5;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            sb = templatePreviewFrame5;
                                            textureWindowPanY = i16;
                                            coroutineScope3 = r24;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        templatePreviewFrame3 = templatePreviewFrame5;
                                        i11 = i16;
                                        coroutineScope = r72;
                                        templatePreviewFrame4 = templatePreviewFrame3;
                                        templatePreviewFrame2 = templatePreviewFrame4;
                                        mutex2 = mutex;
                                        i20 = i11;
                                        coroutineScope2 = coroutineScope;
                                        th = th;
                                        i19 = i20;
                                        r7 = coroutineScope2;
                                        Result.Companion companion3 = Result.INSTANCE;
                                        r7.session.z();
                                        Result.m4889constructorimpl(Unit.INSTANCE);
                                        if (th instanceof CancellationException) {
                                        }
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                i11 = i10;
                                coroutineScope = r72;
                                templatePreviewFrame4 = templatePreviewFrame3;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            templatePreviewFrame2 = templatePreviewFrame7;
                            j = j4;
                            i2 = i29;
                            i19 = i30;
                            r7 = templateVpPageBinder3;
                            mutex2 = mutex4;
                            Result.Companion companion32 = Result.INSTANCE;
                            r7.session.z();
                            Result.m4889constructorimpl(Unit.INSTANCE);
                            if (th instanceof CancellationException) {
                            }
                        }
                        if (i2 == r24.liveMaskMutationGeneration || !r24.session.t()) {
                            i17 = i16;
                            hnp.a(r24.logTag, "vp_preview applyLiveMaskOverlayOnly legacy skip commit mutationAborted page=" + templatePreviewFrame5.getPageId() + " rev=" + j);
                            r73 = r24;
                            j2 = j;
                            templatePreviewFrame2 = templatePreviewFrame5;
                            mutex2 = mutex;
                            if (i17 == r73.getBindGeneration()) {
                                r73.M0(templatePreviewFrame2, j2);
                            }
                            mutex = mutex2;
                            Unit unit22 = Unit.INSTANCE;
                            mutex.unlock(null);
                            return Unit.INSTANCE;
                        }
                        a aVar = r24.session;
                        this.L$0 = coroutineScope3;
                        this.L$1 = mutex;
                        coroutineScope3 = r24;
                        try {
                            this.L$2 = coroutineScope3;
                            sb = templatePreviewFrame5;
                            try {
                                this.L$3 = sb;
                                this.L$4 = SpillingKt.nullOutSpilledVariable(bitmapK);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(bitmapM);
                                this.L$6 = null;
                                i18 = i16;
                                this.I$0 = i18;
                                this.I$1 = i2;
                                this.J$0 = j;
                                this.I$2 = i15;
                                this.I$3 = i14;
                                this.I$4 = i13;
                                this.I$5 = i12;
                                this.Z$0 = zBooleanValue;
                                this.label = 3;
                                objO = aVar.o(this);
                            } catch (Throwable th11) {
                                th = th11;
                                textureWindowPanY = i16;
                                coroutineScope = coroutineScope3;
                                i11 = textureWindowPanY;
                                templatePreviewFrame4 = sb;
                                templatePreviewFrame2 = templatePreviewFrame4;
                                mutex2 = mutex;
                                i20 = i11;
                                coroutineScope2 = coroutineScope;
                                th = th;
                                i19 = i20;
                                r7 = coroutineScope2;
                                Result.Companion companion322 = Result.INSTANCE;
                                r7.session.z();
                                Result.m4889constructorimpl(Unit.INSTANCE);
                                if (th instanceof CancellationException) {
                                }
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            sb = templatePreviewFrame5;
                        }
                        if (objO == obj4) {
                            return obj4;
                        }
                        r74 = coroutineScope3;
                        j2 = j;
                        templatePreviewFrame2 = sb;
                        mutex2 = mutex;
                        i21 = i18;
                        ResultKt.throwOnFailure(objO);
                        bindGeneration = r74.getBindGeneration();
                        i17 = i21;
                        r73 = r74;
                        if (i21 == bindGeneration) {
                        }
                        if (i17 == r73.getBindGeneration()) {
                        }
                        mutex = mutex2;
                        Unit unit222 = Unit.INSTANCE;
                        mutex.unlock(null);
                        return Unit.INSTANCE;
                    }
                    int i31 = this.I$2;
                    j = this.J$0;
                    i2 = this.I$1;
                    int i32 = this.I$0;
                    i iVar3 = (i) this.L$5;
                    templateImageItem = (TemplateImageItem) this.L$4;
                    TemplatePreviewFrame templatePreviewFrame8 = (TemplatePreviewFrame) this.L$3;
                    templateVpPageBinder = (TemplateVpPageBinder) this.L$2;
                    mutex = (Mutex) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    i = i32;
                    templatePreviewFrame = templatePreviewFrame8;
                    iVar = iVar3;
                    i3 = i31;
                }
                if (i != templateVpPageBinder.getBindGeneration() || i2 != templateVpPageBinder.liveMaskMutationGeneration) {
                    Unit unit2222 = Unit.INSTANCE;
                    mutex.unlock(null);
                    return Unit.INSTANCE;
                }
                if (templateVpPageBinder.session.t()) {
                    String str2 = templateVpPageBinder.logTag;
                    String pageId2 = templatePreviewFrame.getPageId();
                    obj2 = coroutine_suspended;
                    StringBuilder sb2 = new StringBuilder();
                    i4 = i3;
                    sb2.append("vp_preview applyLiveMaskOverlayOnly legacy reclaim gate page=");
                    sb2.append(pageId2);
                    sb2.append(" rev=");
                    sb2.append(j);
                    hnp.a(str2, sb2.toString());
                    try {
                        Result.Companion companion4 = Result.INSTANCE;
                        templateVpPageBinder.session.z();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th13) {
                        Result.Companion companion5 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th13));
                    }
                } else {
                    obj2 = coroutine_suspended;
                    i4 = i3;
                }
                templateVpPageBinder.session.w();
                try {
                    bitmapK = i1n.a.k(templateImageItem);
                    bitmapM = g3n.a.m(templateImageItem);
                    a.L0(templateVpPageBinder.session, bitmapK, bitmapM, null, 4, null);
                    templateVpPageBinder.session.l((bitmapK == null && bitmapM == null) ? false : true);
                    if (iVar != null) {
                        iVar.b();
                        iVar.F(templatePreviewFrame);
                    }
                    iCoerceAtLeast = (iVar == null || (previewHost2 = iVar.getPreviewHost()) == null) ? 0 : RangesKt.coerceAtLeast(previewHost2.getWidth(), 1);
                    iCoerceAtLeast2 = (iVar == null || (previewHost = iVar.getPreviewHost()) == null) ? 0 : RangesKt.coerceAtLeast(previewHost.getHeight(), 1);
                    this.L$0 = coroutineScope3;
                    this.L$1 = mutex;
                    this.L$2 = templateVpPageBinder;
                    this.L$3 = templatePreviewFrame;
                    this.L$4 = templateImageItem;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(bitmapK);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(bitmapM);
                    this.I$0 = i == true ? 1 : 0;
                    this.I$1 = i2;
                    this.J$0 = j;
                    i5 = i4;
                    this.I$2 = i5;
                    this.I$3 = 0;
                    this.I$4 = iCoerceAtLeast;
                    this.I$5 = iCoerceAtLeast2;
                    this.label = 2;
                    objN1 = templateVpPageBinder.n1(templateImageItem, iCoerceAtLeast, iCoerceAtLeast2, this);
                    obj3 = obj2;
                } catch (Throwable th14) {
                    th = th14;
                    templatePreviewFrame2 = templatePreviewFrame;
                    r7 = templateVpPageBinder;
                    mutex2 = mutex;
                    i19 = i;
                    Result.Companion companion3222 = Result.INSTANCE;
                    r7.session.z();
                    Result.m4889constructorimpl(Unit.INSTANCE);
                    if (th instanceof CancellationException) {
                    }
                }
                if (objN1 == obj3) {
                    return obj3;
                }
                int i33 = iCoerceAtLeast2;
                i6 = iCoerceAtLeast;
                i7 = i33;
                obj = objN1;
                i8 = i5;
                r72 = templateVpPageBinder;
                templateImageItem2 = templateImageItem;
                i9 = 0;
                i10 = i;
                templatePreviewFrame3 = templatePreviewFrame;
                Boolean bool2 = (Boolean) obj;
                TemplateImageItem templateImageItem52 = templateImageItem2;
                zBooleanValue = bool2.booleanValue();
                obj4 = obj3;
                String str3 = r72.logTag;
                i12 = i7;
                String pageId3 = templatePreviewFrame3.getPageId();
                i13 = i6;
                float textureWindowVisibleW2 = templateImageItem52.getTextureWindowVisibleW();
                i14 = i9;
                float textureWindowVisibleH2 = templateImageItem52.getTextureWindowVisibleH();
                i15 = i8;
                float textureWindowPanX2 = templateImageItem52.getTextureWindowPanX();
                i16 = i10 == true ? 1 : 0;
                textureWindowPanY = templateImageItem52.getTextureWindowPanY();
                templatePreviewFrame5 = templatePreviewFrame3;
                sb = new StringBuilder();
                r24 = r72;
                sb.append("vp_preview applyLiveMaskOverlayOnly page=");
                sb.append(pageId3);
                sb.append(" rev=");
                sb.append(j);
                sb.append(" borderOnly=true windowRestore=");
                sb.append(zBooleanValue);
                sb.append(" tw=");
                sb.append(textureWindowVisibleW2);
                sb.append("x");
                sb.append(textureWindowVisibleH2);
                sb.append(" pan=(");
                sb.append(textureWindowPanX2);
                sb.append(Consistents.CONTACT_DOS);
                sb.append(textureWindowPanY);
                sb.append(")");
                hnp.a(str3, sb.toString());
                if (i2 == r24.liveMaskMutationGeneration) {
                }
                i17 = i16;
                hnp.a(r24.logTag, "vp_preview applyLiveMaskOverlayOnly legacy skip commit mutationAborted page=" + templatePreviewFrame5.getPageId() + " rev=" + j);
                r73 = r24;
                j2 = j;
                templatePreviewFrame2 = templatePreviewFrame5;
                mutex2 = mutex;
                if (i17 == r73.getBindGeneration()) {
                }
                mutex = mutex2;
                Unit unit22222 = Unit.INSTANCE;
                mutex.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th15) {
                th = th15;
            }
            th = th15;
            mutex.unlock(null);
            throw th;
        } finally {
            if (this.$mutationGen == this.this$0.liveMaskMutationGeneration) {
                this.this$0.liveMaskPresentationMutationInFlight = false;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVpPageBinder$applyLiveMaskOverlayOnly$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
