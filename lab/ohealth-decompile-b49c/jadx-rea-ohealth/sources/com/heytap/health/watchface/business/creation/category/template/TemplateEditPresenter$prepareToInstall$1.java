package com.heytap.health.watchface.business.creation.category.template;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.oplus.aiunit.vision.ApplyExportResult;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.qnm;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.StateFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditPresenter$prepareToInstall$1", f = "TemplateEditPresenter.kt", i = {0, 0, 1, 1, 2, 2, 2, 2}, l = {553, 556, 577}, m = "invokeSuspend", n = {"screenW", "screenH", "screenW", "screenH", "exportResult", "installState", "screenW", "screenH"}, s = {"I$0", "I$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class TemplateEditPresenter$prepareToInstall$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ String $packageName;
    final /* synthetic */ TemplateUiState $state;
    final /* synthetic */ qnm $template;
    final /* synthetic */ String $uniqueId;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TemplateEditPresenter this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditPresenter$prepareToInstall$1$1", f = "TemplateEditPresenter.kt", i = {}, l = {554}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditPresenter$prepareToInstall$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $screenH;
        final /* synthetic */ int $screenW;
        int label;
        final /* synthetic */ TemplateEditPresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TemplateEditPresenter templateEditPresenter, int i, int i2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = templateEditPresenter;
            this.$screenW = i;
            this.$screenH = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$screenW, this.$screenH, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TemplateEditViewModel templateEditViewModel = this.this$0.viewModel;
                if (templateEditViewModel == null) {
                    return null;
                }
                int i2 = this.$screenW;
                int i3 = this.$screenH;
                this.label = 1;
                if (templateEditViewModel.s1(i2, i3, this) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPresenter$prepareToInstall$1(TemplateEditPresenter templateEditPresenter, AppCompatActivity appCompatActivity, qnm qnmVar, TemplateUiState templateUiState, String str, Context context, String str2, Continuation<? super TemplateEditPresenter$prepareToInstall$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditPresenter;
        this.$activity = appCompatActivity;
        this.$template = qnmVar;
        this.$state = templateUiState;
        this.$packageName = str;
        this.$ctx = context;
        this.$uniqueId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditPresenter$prepareToInstall$1(this.this$0, this.$activity, this.$template, this.$state, this.$packageName, this.$ctx, this.$uniqueId, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f1, code lost:
    
        if (r0.A0(r2, r2, r3, r4, r17) != r6) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0109 A[Catch: Exception -> 0x0027, CancellationException -> 0x018a, TryCatch #2 {CancellationException -> 0x018a, Exception -> 0x0027, blocks: (B:8:0x0022, B:15:0x0036, B:37:0x00a0, B:39:0x00a5, B:42:0x00b0, B:44:0x00bf, B:46:0x00c5, B:51:0x00d3, B:50:0x00d0, B:54:0x00f4, B:56:0x0109, B:59:0x010f, B:60:0x0112, B:18:0x0042, B:33:0x0082, B:21:0x004b, B:23:0x0053, B:25:0x0059, B:27:0x0061, B:29:0x0067), top: B:73:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010f A[Catch: Exception -> 0x0027, CancellationException -> 0x018a, TryCatch #2 {CancellationException -> 0x018a, Exception -> 0x0027, blocks: (B:8:0x0022, B:15:0x0036, B:37:0x00a0, B:39:0x00a5, B:42:0x00b0, B:44:0x00bf, B:46:0x00c5, B:51:0x00d3, B:50:0x00d0, B:54:0x00f4, B:56:0x0109, B:59:0x010f, B:60:0x0112, B:18:0x0042, B:33:0x0082, B:21:0x004b, B:23:0x0053, B:25:0x0059, B:27:0x0061, B:29:0x0067), top: B:73:0x0012 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        Object objV0;
        int i3;
        ApplyExportResult applyExportResult;
        TemplateEditActivity templateEditActivity;
        TemplateEditViewModel templateEditViewModel;
        StateFlow<TemplateUiState> stateFlowG1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            hnp.b("TemplateEditPresenter", "prepareToInstall failed wfUniqueId=" + this.$uniqueId + " err=" + e2.getMessage());
            this.this$0.b1(false);
            this.this$0.pendingWristFreeScreenOnSync = false;
            AppCompatActivity appCompatActivity = this.$activity;
            TemplateEditActivity templateEditActivity2 = appCompatActivity instanceof TemplateEditActivity ? (TemplateEditActivity) appCompatActivity : null;
            if (templateEditActivity2 != null) {
                templateEditActivity2.yd(false);
            }
            TemplateEditPresenter templateEditPresenter = this.this$0;
            String string = this.$ctx.getString(R$string.watch_face_install_apply);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            templateEditPresenter.l1(0, string, 0.0f, true);
            iin.e(this.$ctx.getString(R$string.watch_face_store_install_install_failed_error_tips));
        }
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            Proto.DeviceInfo deviceInfo = this.this$0.l;
            int screenWidth = deviceInfo != null ? deviceInfo.getScreenWidth() : 0;
            Proto.DeviceInfo deviceInfo2 = this.this$0.l;
            int screenHeight = deviceInfo2 != null ? deviceInfo2.getScreenHeight() : 0;
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, screenWidth, screenHeight, null);
            this.I$0 = screenWidth;
            this.I$1 = screenHeight;
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = screenWidth;
            i2 = screenHeight;
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                int i5 = this.I$1;
                i3 = this.I$0;
                ResultKt.throwOnFailure(obj);
                i2 = i5;
                objV0 = obj;
                applyExportResult = (ApplyExportResult) objV0;
                if (applyExportResult != null && !StringsKt.isBlank(applyExportResult.getOutResPath())) {
                    this.this$0.c1(this.$activity, applyExportResult);
                    templateEditViewModel = this.this$0.viewModel;
                    if (templateEditViewModel != null || (stateFlowG1 = templateEditViewModel.g1()) == null || (value = stateFlowG1.getValue()) == null) {
                        TemplateUiState value = this.$state;
                    }
                    TemplateUiState templateUiState = value;
                    TemplateEditPresenter templateEditPresenter2 = this.this$0;
                    String str = this.$uniqueId;
                    String str2 = this.$packageName;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(applyExportResult);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(templateUiState);
                    this.I$0 = i3;
                    this.I$1 = i2;
                    this.label = 3;
                }
                hnp.g("TemplateEditPresenter", "resolveInstallExportResult empty, skip install");
                this.this$0.b1(false);
                this.this$0.pendingWristFreeScreenOnSync = false;
                AppCompatActivity appCompatActivity2 = this.$activity;
                templateEditActivity = !(appCompatActivity2 instanceof TemplateEditActivity) ? (TemplateEditActivity) appCompatActivity2 : null;
                if (templateEditActivity != null) {
                    templateEditActivity.yd(false);
                }
                TemplateEditPresenter templateEditPresenter3 = this.this$0;
                String string2 = this.$ctx.getString(R$string.watch_face_install_apply);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                templateEditPresenter3.l1(0, string2, 0.0f, true);
                iin.e(this.$ctx.getString(R$string.watch_face_store_install_install_failed_error_tips));
                return Unit.INSTANCE;
            }
            int i6 = this.I$1;
            int i7 = this.I$0;
            ResultKt.throwOnFailure(obj);
            i2 = i6;
            i = i7;
        }
        TemplateEditPresenter templateEditPresenter4 = this.this$0;
        AppCompatActivity appCompatActivity3 = this.$activity;
        qnm qnmVar = this.$template;
        TemplateUiState templateUiState2 = this.$state;
        String str3 = this.$packageName;
        this.I$0 = i;
        this.I$1 = i2;
        this.label = 2;
        objV0 = templateEditPresenter4.V0(appCompatActivity3, qnmVar, templateUiState2, str3, this);
        if (objV0 == coroutine_suspended) {
            return coroutine_suspended;
        }
        i3 = i;
        applyExportResult = (ApplyExportResult) objV0;
        if (applyExportResult != null) {
            this.this$0.c1(this.$activity, applyExportResult);
            templateEditViewModel = this.this$0.viewModel;
            if (templateEditViewModel != null) {
            }
            TemplateUiState value2 = this.$state;
            TemplateUiState templateUiState3 = value2;
            TemplateEditPresenter templateEditPresenter22 = this.this$0;
            String str4 = this.$uniqueId;
            String str22 = this.$packageName;
            this.L$0 = SpillingKt.nullOutSpilledVariable(applyExportResult);
            this.L$1 = SpillingKt.nullOutSpilledVariable(templateUiState3);
            this.I$0 = i3;
            this.I$1 = i2;
            this.label = 3;
        }
        hnp.g("TemplateEditPresenter", "resolveInstallExportResult empty, skip install");
        this.this$0.b1(false);
        this.this$0.pendingWristFreeScreenOnSync = false;
        AppCompatActivity appCompatActivity22 = this.$activity;
        if (!(appCompatActivity22 instanceof TemplateEditActivity)) {
        }
        if (templateEditActivity != null) {
        }
        TemplateEditPresenter templateEditPresenter32 = this.this$0;
        String string22 = this.$ctx.getString(R$string.watch_face_install_apply);
        Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
        templateEditPresenter32.l1(0, string22, 0.0f, true);
        iin.e(this.$ctx.getString(R$string.watch_face_store_install_install_failed_error_tips));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditPresenter$prepareToInstall$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
