package com.heytap.health.watchface.business.creation.category.template.manage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.IngestTrimmedVideoSlotUseCase;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.kum;
import com.oplus.aiunit.vision.qnm;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.manage.TemplateImageManageActivity$appendPickedVideo$2", f = "TemplateImageManageActivity.kt", i = {0, 1, 1}, l = {516, 535}, m = "invokeSuspend", n = {"scopedRoot", "scopedRoot", "newItem"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
final class TemplateImageManageActivity$appendPickedVideo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.IntRef $height;
    final /* synthetic */ String $videoUriStr;
    final /* synthetic */ String $widgetId;
    final /* synthetic */ Ref.IntRef $width;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TemplateImageManageActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateImageManageActivity$appendPickedVideo$2(TemplateImageManageActivity templateImageManageActivity, String str, String str2, Ref.IntRef intRef, Ref.IntRef intRef2, Continuation<? super TemplateImageManageActivity$appendPickedVideo$2> continuation) {
        super(2, continuation);
        this.this$0 = templateImageManageActivity;
        this.$widgetId = str;
        this.$videoUriStr = str2;
        this.$width = intRef;
        this.$height = intRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateImageManageActivity$appendPickedVideo$2(this.this$0, this.$widgetId, this.$videoUriStr, this.$width, this.$height, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x014e, code lost:
    
        if (r1.ib(r2, r3, r23) == r15) goto L52;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        Unit unit;
        RecyclerView recyclerView;
        Runnable runnable;
        String str;
        String str2;
        Object objC;
        String str3;
        boolean z2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    kum kumVar = kum.a;
                    String strH = kumVar.h();
                    if (strH == null || StringsKt.isBlank(strH)) {
                        String str4 = this.this$0.l;
                        Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p$s-4995371(...)");
                        hnp.g(str4, "appendPickedVideo skip: blank scopedRoot widgetId=" + this.$widgetId);
                        iin.e(this.this$0.getString(R$string.watch_face_video_save_fail));
                        unit = Unit.INSTANCE;
                        this.this$0.isMediaEditorActive = false;
                        recyclerView = this.this$0.recyclerView;
                        if (recyclerView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            recyclerView = null;
                        }
                        final TemplateImageManageActivity templateImageManageActivity = this.this$0;
                        runnable = new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.manage.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                TemplateImageManageActivity.Va(templateImageManageActivity);
                            }
                        };
                        recyclerView.post(runnable);
                        return unit;
                    }
                    Context applicationContext = this.this$0.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    IngestTrimmedVideoSlotUseCase ingestTrimmedVideoSlotUseCase = new IngestTrimmedVideoSlotUseCase(applicationContext);
                    String str5 = this.$widgetId;
                    String str6 = this.$videoUriStr;
                    qnm qnmVarK = kumVar.k();
                    TemplateFrameItem templateFrameItemD = kumVar.d();
                    int i2 = this.$width.element;
                    int i3 = this.$height.element;
                    boolean zJ = kumVar.j();
                    boolean zI = kumVar.i();
                    this.L$0 = strH;
                    this.label = 1;
                    str = strH;
                    str2 = "access$getTAG$p$s-4995371(...)";
                    try {
                        objC = ingestTrimmedVideoSlotUseCase.c(str5, str6, str, qnmVarK, templateFrameItemD, i2, i3, zJ, zI, (1536 & 512) != 0 ? null : null, (1536 & 1024) != 0 ? TemplateSlotMediaType.VIDEO : null, this);
                        if (objC == coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    } catch (Throwable th) {
                        th = th;
                        z = false;
                        this.this$0.isMediaEditorActive = z;
                        RecyclerView recyclerView2 = this.this$0.recyclerView;
                        if (recyclerView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            recyclerView2 = null;
                        }
                        final TemplateImageManageActivity templateImageManageActivity2 = this.this$0;
                        recyclerView2.post(new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.manage.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                TemplateImageManageActivity.Va(templateImageManageActivity2);
                            }
                        });
                        throw th;
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    str3 = "access$getTAG$p$s-4995371(...)";
                    z2 = false;
                    String str7 = this.this$0.l;
                    Intrinsics.checkNotNullExpressionValue(str7, str3);
                    hnp.d(str7, "appendPickedVideo ingest ok widgetId=" + this.$widgetId);
                    this.this$0.isMediaEditorActive = z2;
                    RecyclerView recyclerView3 = this.this$0.recyclerView;
                    if (recyclerView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        recyclerView3 = null;
                    }
                    final TemplateImageManageActivity templateImageManageActivity3 = this.this$0;
                    recyclerView3.post(new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.manage.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            TemplateImageManageActivity.Va(templateImageManageActivity3);
                        }
                    });
                    return Unit.INSTANCE;
                }
                String str8 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                str = str8;
                str2 = "access$getTAG$p$s-4995371(...)";
                objC = obj;
                TemplateImageItem templateImageItem = (TemplateImageItem) objC;
                if (templateImageItem == null) {
                    String str9 = this.this$0.l;
                    Intrinsics.checkNotNullExpressionValue(str9, str2);
                    hnp.g(str9, "appendPickedVideo ingest fail widgetId=" + this.$widgetId);
                    iin.e(this.this$0.getString(R$string.watch_face_video_save_fail));
                    unit = Unit.INSTANCE;
                    this.this$0.isMediaEditorActive = false;
                    recyclerView = this.this$0.recyclerView;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        recyclerView = null;
                    }
                    final TemplateImageManageActivity templateImageManageActivity4 = this.this$0;
                    runnable = new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.manage.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            TemplateImageManageActivity.Va(templateImageManageActivity4);
                        }
                    };
                    recyclerView.post(runnable);
                    return unit;
                }
                str3 = str2;
                z2 = false;
                TemplateImageManageAdapter templateImageManageAdapter = this.this$0.adapter;
                if (templateImageManageAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    templateImageManageAdapter = null;
                }
                templateImageManageAdapter.O(templateImageItem);
                kum kumVar2 = kum.a;
                TemplateImageManageAdapter templateImageManageAdapter2 = this.this$0.adapter;
                if (templateImageManageAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    templateImageManageAdapter2 = null;
                }
                kumVar2.o(CollectionsKt.toMutableList((Collection) templateImageManageAdapter2.D()));
                this.this$0.modified = true;
                TemplateImageManageActivity templateImageManageActivity5 = this.this$0;
                List listListOf = CollectionsKt.listOf(templateImageItem);
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                this.label = 2;
            } catch (Throwable th2) {
                th = th2;
                z = false;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateImageManageActivity$appendPickedVideo$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
