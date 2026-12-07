package com.heytap.health.watchface.business.creation.category.template.trim;

import android.net.Uri;
import androidx.appcompat.app.AlertDialog;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity;
import com.oplus.aiunit.vision.TemplateVideoTrimJob;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.xgo;
import java.io.File;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1", f = "TemplateVideoTrimActivity.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7}, l = {344, 351, 368, 374, 382, 388, 407, 417}, m = "invokeSuspend", n = {"$this$launch", "exportPath", "$this$launch", "exportPath", "requireMatting", "$this$launch", "exportPath", "result", "resultUri", "requireMatting", "$this$launch", "exportPath", "result", "resultUri", "coverUri", "requireMatting", "$this$launch", "exportPath", "result", "resultUri", "coverUri", "requireMatting", "$this$launch", "exportPath", "result", "resultUri", "coverUri", "requireMatting", "$this$launch", "exportPath", "result", "resultUri", "coverUri", "requireMatting", "$this$launch", "exportPath", "result", "resultUri", "coverUri", "trimResult", "requireMatting"}, s = {"L$0", "L$1", "L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0"})
@SourceDebugExtension({"SMAP\nTemplateVideoTrimActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVideoTrimActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1037:1\n1#2:1038\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $trimInMs;
    final /* synthetic */ long $trimOutMs;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    int label;
    final /* synthetic */ TemplateVideoTrimActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1(TemplateVideoTrimActivity templateVideoTrimActivity, long j, long j2, Continuation<? super TemplateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1> continuation) {
        super(2, continuation);
        this.this$0 = templateVideoTrimActivity;
        this.$trimInMs = j;
        this.$trimOutMs = j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$3(final TemplateVideoTrimActivity templateVideoTrimActivity, final int i) {
        templateVideoTrimActivity.runOnUiThread(new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.trim.a
            @Override // java.lang.Runnable
            public final void run() {
                TemplateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.invokeSuspend$lambda$3$lambda$2(templateVideoTrimActivity, i);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$3$lambda$2(TemplateVideoTrimActivity templateVideoTrimActivity, int i) {
        templateVideoTrimActivity.Lb((i * 85) / 100);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1 templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1 = new TemplateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1(this.this$0, this.$trimInMs, this.$trimOutMs, continuation);
        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$0 = obj;
        return templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x03cd, code lost:
    
        if (r7.ob(r6) != r12) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0279, code lost:
    
        if (r5.ob(r6) == r12) goto L123;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0338 A[PHI: r0 r1 r2 r3 r4 r6
  0x0338: PHI (r0v61 boolean) = (r0v51 boolean), (r0v64 boolean) binds: [B:104:0x0334, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x0338: PHI (r1v37 android.net.Uri) = (r1v28 android.net.Uri), (r1v41 android.net.Uri) binds: [B:104:0x0334, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x0338: PHI (r2v23 android.net.Uri) = (r2v18 android.net.Uri), (r2v26 android.net.Uri) binds: [B:104:0x0334, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x0338: PHI (r3v30 java.lang.Object) = (r3v27 java.lang.Object), (r3v32 java.lang.Object) binds: [B:104:0x0334, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x0338: PHI (r4v24 java.lang.String) = (r4v20 java.lang.String), (r4v27 java.lang.String) binds: [B:104:0x0334, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x0338: PHI (r6v7 com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1) = 
  (r6v5 com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1)
  (r6v0 com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1)
 binds: [B:104:0x0334, B:7:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02dd  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        String exportFilePath;
        TemplateTrimControlBarView2 templateTrimControlBarView2;
        Object objB;
        String str;
        boolean z;
        Object objSb;
        Object obj2;
        Uri uri;
        boolean z2;
        Uri uri2;
        String str2;
        Object obj3;
        Uri uri3;
        TemplateSlotMediaType mediaType;
        Object objEb;
        String str3;
        boolean z3;
        Object obj4;
        Uri uri4;
        AlertDialog alertDialog;
        TemplateTrimControlBarView2 templateTrimControlBarView22;
        boolean z4;
        TemplateVideoTrimActivity templateVideoTrimActivity;
        TemplateVideoTrimActivity.b bVar;
        TemplateVideoTrimJob templateVideoTrimJob;
        TemplateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1 templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1 = this;
        CoroutineScope coroutineScope = (CoroutineScope) templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        TemplateTrimControlBarView2 templateTrimControlBarView23 = null;
        TemplateTrimControlBarView2 templateTrimControlBarView24 = null;
        switch (templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                VideoEditTrimConfig videoEditTrimConfig = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.trimConfig;
                if (videoEditTrimConfig != null && (exportFilePath = videoEditTrimConfig.getExportFilePath()) != null) {
                    if (StringsKt.isBlank(exportFilePath)) {
                        exportFilePath = null;
                    }
                    if (exportFilePath != null) {
                        VideoLibTrimSession videoLibTrimSession = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.session;
                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1 = exportFilePath;
                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.label = 1;
                        if (videoLibTrimSession.o(templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1) != coroutine_suspended) {
                            String str4 = exportFilePath;
                            templateTrimControlBarView2 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.controllerView;
                            if (templateTrimControlBarView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("controllerView");
                                templateTrimControlBarView2 = null;
                            }
                            templateTrimControlBarView2.A();
                            templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.Hb();
                            boolean booleanExtra = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.getIntent().getBooleanExtra("extra_require_portrait_matting", false);
                            VideoLibTrimExporter videoLibTrimExporter = VideoLibTrimExporter.a;
                            TemplateVideoTrimActivity templateVideoTrimActivity2 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0;
                            xgo xgoVarF = templateVideoTrimActivity2.session.f();
                            VideoEditTrimConfig videoEditTrimConfig2 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.trimConfig;
                            Intrinsics.checkNotNull(videoEditTrimConfig2);
                            long j = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.$trimInMs;
                            long j2 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.$trimOutMs;
                            final TemplateVideoTrimActivity templateVideoTrimActivity3 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0;
                            Function1<? super Integer, Unit> function1 = new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.trim.b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    return TemplateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.invokeSuspend$lambda$3(templateVideoTrimActivity3, ((Integer) obj5).intValue());
                                }
                            };
                            templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1 = str4;
                            templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.Z$0 = booleanExtra;
                            templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.label = 2;
                            objB = videoLibTrimExporter.b(templateVideoTrimActivity2, xgoVarF, videoEditTrimConfig2, str4, j, j2, function1, templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1);
                            templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1;
                            if (objB != coroutine_suspended) {
                                str = str4;
                                z = booleanExtra;
                                if (Result.m4896isSuccessimpl(objB)) {
                                    AlertDialog alertDialog2 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.compileDialog;
                                    if (alertDialog2 != null) {
                                        alertDialog2.dismiss();
                                    }
                                    templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.session.r();
                                    TemplateTrimControlBarView2 templateTrimControlBarView25 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.controllerView;
                                    if (templateTrimControlBarView25 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("controllerView");
                                    } else {
                                        templateTrimControlBarView23 = templateTrimControlBarView25;
                                    }
                                    templateTrimControlBarView23.A();
                                    iin.e(templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.getString(R$string.watch_face_video_save_fail));
                                    return Unit.INSTANCE;
                                }
                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.session.k();
                                Uri uriFromFile = Uri.fromFile((File) (Result.m4895isFailureimpl(objB) ? null : objB));
                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.Lb(85);
                                TemplateVideoTrimActivity templateVideoTrimActivity4 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0;
                                Intrinsics.checkNotNull(uriFromFile);
                                int i = z ? 85 : 100;
                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1 = str;
                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$2 = SpillingKt.nullOutSpilledVariable(objB);
                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$3 = uriFromFile;
                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.Z$0 = z;
                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.label = 3;
                                objSb = templateVideoTrimActivity4.sb(uriFromFile, 85, i, templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1);
                                if (objSb != coroutine_suspended) {
                                    obj2 = objB;
                                    uri = uriFromFile;
                                    z2 = z;
                                    uri2 = (Uri) objSb;
                                    if (uri2 != null) {
                                        TemplateVideoTrimActivity templateVideoTrimActivity5 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0;
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$4 = SpillingKt.nullOutSpilledVariable(uri2);
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.Z$0 = z2;
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.label = 4;
                                        if (templateVideoTrimActivity5.pb(templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1) != coroutine_suspended) {
                                            str3 = str;
                                            z3 = z2;
                                            obj4 = obj2;
                                            uri4 = uri2;
                                            alertDialog = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.compileDialog;
                                            if (alertDialog != null) {
                                                alertDialog.dismiss();
                                            }
                                            TemplateVideoTrimJob templateVideoTrimJob2 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.currentJob;
                                            hnp.a("TemplateVideoTrimActivity", "trim " + (templateVideoTrimJob2 == null ? templateVideoTrimJob2.getWidgetId() : null) + " fail,coverUri is null");
                                            templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.session.r();
                                            templateTrimControlBarView22 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.controllerView;
                                            if (templateTrimControlBarView22 != null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("controllerView");
                                            } else {
                                                templateTrimControlBarView24 = templateTrimControlBarView22;
                                            }
                                            templateTrimControlBarView24.A();
                                            iin.e(templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.getString(R$string.watch_face_video_save_fail));
                                            if (templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.isBatchMode) {
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.pendingJobs.pollFirst();
                                                TemplateVideoTrimActivity templateVideoTrimActivity6 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0;
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$2 = SpillingKt.nullOutSpilledVariable(obj4);
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$4 = SpillingKt.nullOutSpilledVariable(uri4);
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.Z$0 = z3;
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.label = 5;
                                                break;
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    } else if (z2) {
                                        TemplateVideoTrimActivity templateVideoTrimActivity7 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0;
                                        Intrinsics.checkNotNull(uri);
                                        String path = uri2.getPath();
                                        TemplateVideoTrimJob templateVideoTrimJob3 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.currentJob;
                                        String widgetId = templateVideoTrimJob3 != null ? templateVideoTrimJob3.getWidgetId() : null;
                                        if (widgetId == null) {
                                            widgetId = "";
                                        }
                                        TemplateVideoTrimJob templateVideoTrimJob4 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.currentJob;
                                        if (templateVideoTrimJob4 == null || (mediaType = templateVideoTrimJob4.getMediaType()) == null) {
                                            mediaType = TemplateSlotMediaType.VIDEO;
                                        }
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$3 = uri;
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$4 = uri2;
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.Z$0 = z2;
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.label = 6;
                                        objEb = templateVideoTrimActivity7.Eb(str, uri, path, widgetId, mediaType, templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1);
                                        if (objEb != coroutine_suspended) {
                                            str2 = str;
                                            obj3 = obj2;
                                            uri3 = uri2;
                                            bVar = (TemplateVideoTrimActivity.b) objEb;
                                            if (!Intrinsics.areEqual(bVar, TemplateVideoTrimActivity.b.C0458b.a)) {
                                                if (!(bVar instanceof TemplateVideoTrimActivity.b.Failure)) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                AlertDialog alertDialog3 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.compileDialog;
                                                if (alertDialog3 != null) {
                                                    alertDialog3.dismiss();
                                                }
                                                TemplateVideoTrimActivity.b.Failure failure = (TemplateVideoTrimActivity.b.Failure) bVar;
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.Db(failure.getResumePlayback());
                                                iin.e(templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.getString(failure.getToastRes()));
                                                return Unit.INSTANCE;
                                            }
                                            z4 = z2;
                                            templateVideoTrimActivity = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0;
                                            templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                                            templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$2 = SpillingKt.nullOutSpilledVariable(obj3);
                                            templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$3 = uri;
                                            templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$4 = uri3;
                                            templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.Z$0 = z4;
                                            templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.label = 7;
                                            if (templateVideoTrimActivity.pb(templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1) != coroutine_suspended) {
                                                TemplateVideoTrimJob templateVideoTrimJob5 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.currentJob;
                                                String widgetId2 = templateVideoTrimJob5 == null ? templateVideoTrimJob5.getWidgetId() : null;
                                                String str5 = widgetId2 != null ? widgetId2 : "";
                                                Intrinsics.checkNotNull(uri);
                                                templateVideoTrimJob = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.currentJob;
                                                if (templateVideoTrimJob != null || (mediaType = templateVideoTrimJob.getMediaType()) == null) {
                                                    TemplateSlotMediaType mediaType2 = TemplateSlotMediaType.VIDEO;
                                                }
                                                TemplateVideoTrimResult templateVideoTrimResult = new TemplateVideoTrimResult(str5, uri, uri3, mediaType2);
                                                TemplateVideoTrimJob templateVideoTrimJob6 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.currentJob;
                                                hnp.a("TemplateVideoTrimActivity", "trim " + (templateVideoTrimJob6 != null ? templateVideoTrimJob6.getWidgetId() : null) + " done:" + templateVideoTrimResult);
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.pendingJobs.pollFirst();
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.resultQueue.addLast(templateVideoTrimResult);
                                                TemplateVideoTrimActivity templateVideoTrimActivity8 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0;
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$2 = SpillingKt.nullOutSpilledVariable(obj3);
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$4 = SpillingKt.nullOutSpilledVariable(uri3);
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$5 = SpillingKt.nullOutSpilledVariable(templateVideoTrimResult);
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.Z$0 = z4;
                                                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.label = 8;
                                                break;
                                            }
                                        }
                                    } else {
                                        str2 = str;
                                        obj3 = obj2;
                                        uri3 = uri2;
                                        z4 = z2;
                                        templateVideoTrimActivity = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0;
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$2 = SpillingKt.nullOutSpilledVariable(obj3);
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$3 = uri;
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$4 = uri3;
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.Z$0 = z4;
                                        templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.label = 7;
                                        if (templateVideoTrimActivity.pb(templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1) != coroutine_suspended) {
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    }
                }
                iin.e(templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.getString(R$string.watch_face_video_save_fail));
                return Unit.INSTANCE;
            case 1:
                exportFilePath = (String) templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1;
                ResultKt.throwOnFailure(obj);
                String str42 = exportFilePath;
                templateTrimControlBarView2 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.controllerView;
                if (templateTrimControlBarView2 == null) {
                }
                templateTrimControlBarView2.A();
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.Hb();
                boolean booleanExtra2 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.getIntent().getBooleanExtra("extra_require_portrait_matting", false);
                VideoLibTrimExporter videoLibTrimExporter2 = VideoLibTrimExporter.a;
                TemplateVideoTrimActivity templateVideoTrimActivity22 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0;
                xgo xgoVarF2 = templateVideoTrimActivity22.session.f();
                VideoEditTrimConfig videoEditTrimConfig22 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.trimConfig;
                Intrinsics.checkNotNull(videoEditTrimConfig22);
                long j3 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.$trimInMs;
                long j22 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.$trimOutMs;
                final TemplateVideoTrimActivity templateVideoTrimActivity32 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0;
                Function1<? super Integer, Unit> function12 = new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.trim.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        return TemplateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.invokeSuspend$lambda$3(templateVideoTrimActivity32, ((Integer) obj5).intValue());
                    }
                };
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1 = str42;
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.Z$0 = booleanExtra2;
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.label = 2;
                objB = videoLibTrimExporter2.b(templateVideoTrimActivity22, xgoVarF2, videoEditTrimConfig22, str42, j3, j22, function12, templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1);
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1;
                if (objB != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 2:
                z = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.Z$0;
                str = (String) templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1;
                ResultKt.throwOnFailure(obj);
                objB = ((Result) obj).getValue();
                if (Result.m4896isSuccessimpl(objB)) {
                }
                break;
            case 3:
                z = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.Z$0;
                Uri uri5 = (Uri) templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$3;
                Object obj5 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$2;
                String str6 = (String) templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1;
                ResultKt.throwOnFailure(obj);
                objSb = obj;
                obj2 = obj5;
                uri = uri5;
                str = str6;
                z2 = z;
                uri2 = (Uri) objSb;
                if (uri2 != null) {
                }
                return coroutine_suspended;
            case 4:
                z3 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.Z$0;
                uri4 = (Uri) templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$4;
                uri = (Uri) templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$3;
                obj4 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$2;
                str3 = (String) templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1;
                ResultKt.throwOnFailure(obj);
                alertDialog = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.compileDialog;
                if (alertDialog != null) {
                }
                TemplateVideoTrimJob templateVideoTrimJob22 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.currentJob;
                if (templateVideoTrimJob22 == null) {
                }
                hnp.a("TemplateVideoTrimActivity", "trim " + (templateVideoTrimJob22 == null ? templateVideoTrimJob22.getWidgetId() : null) + " fail,coverUri is null");
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.session.r();
                templateTrimControlBarView22 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.controllerView;
                if (templateTrimControlBarView22 != null) {
                }
                templateTrimControlBarView24.A();
                iin.e(templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.getString(R$string.watch_face_video_save_fail));
                if (templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.isBatchMode) {
                }
                return Unit.INSTANCE;
            case 5:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 6:
                boolean z5 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.Z$0;
                uri3 = (Uri) templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$4;
                uri = (Uri) templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$3;
                obj3 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$2;
                str2 = (String) templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1;
                ResultKt.throwOnFailure(obj);
                z2 = z5;
                objEb = obj;
                bVar = (TemplateVideoTrimActivity.b) objEb;
                if (!Intrinsics.areEqual(bVar, TemplateVideoTrimActivity.b.C0458b.a)) {
                }
                z4 = z2;
                templateVideoTrimActivity = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0;
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$2 = SpillingKt.nullOutSpilledVariable(obj3);
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$3 = uri;
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$4 = uri3;
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.Z$0 = z4;
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.label = 7;
                if (templateVideoTrimActivity.pb(templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 7:
                z4 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.Z$0;
                uri3 = (Uri) templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$4;
                uri = (Uri) templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$3;
                obj3 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$2;
                str2 = (String) templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1;
                ResultKt.throwOnFailure(obj);
                TemplateVideoTrimJob templateVideoTrimJob52 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.currentJob;
                if (templateVideoTrimJob52 == null) {
                }
                if (widgetId2 != null) {
                }
                Intrinsics.checkNotNull(uri);
                templateVideoTrimJob = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.currentJob;
                if (templateVideoTrimJob != null) {
                    break;
                }
                TemplateSlotMediaType mediaType22 = TemplateSlotMediaType.VIDEO;
                TemplateVideoTrimResult templateVideoTrimResult2 = new TemplateVideoTrimResult(str5, uri, uri3, mediaType22);
                TemplateVideoTrimJob templateVideoTrimJob62 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.currentJob;
                if (templateVideoTrimJob62 != null) {
                }
                hnp.a("TemplateVideoTrimActivity", "trim " + (templateVideoTrimJob62 != null ? templateVideoTrimJob62.getWidgetId() : null) + " done:" + templateVideoTrimResult2);
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.pendingJobs.pollFirst();
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0.resultQueue.addLast(templateVideoTrimResult2);
                TemplateVideoTrimActivity templateVideoTrimActivity82 = templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.this$0;
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$2 = SpillingKt.nullOutSpilledVariable(obj3);
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$3 = SpillingKt.nullOutSpilledVariable(uri);
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$4 = SpillingKt.nullOutSpilledVariable(uri3);
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.L$5 = SpillingKt.nullOutSpilledVariable(templateVideoTrimResult2);
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.Z$0 = z4;
                templateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1.label = 8;
                break;
            case 8:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateVideoTrimActivity$cancelDoneListener$1$onDoneClick$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
