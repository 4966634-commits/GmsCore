package com.heytap.health.watchface.business.creation.category.template;

import com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallConfig;
import com.oplus.aiunit.vision.TemplateEditSessionContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bootstrapSessionAndLoadTemplate$1", f = "TemplateEditActivity.kt", i = {0, 1}, l = {1254, 1257}, m = "invokeSuspend", n = {"session", "session"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class TemplateEditActivity$bootstrapSessionAndLoadTemplate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TemplateEditActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bootstrapSessionAndLoadTemplate$1$1", f = "TemplateEditActivity.kt", i = {}, l = {1255}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bootstrapSessionAndLoadTemplate$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateInstallConfig>, Object> {
        final /* synthetic */ TemplateEditSessionContext $session;
        int label;
        final /* synthetic */ TemplateEditActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TemplateEditActivity templateEditActivity, TemplateEditSessionContext templateEditSessionContext, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = templateEditActivity;
            this.$session = templateEditSessionContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$session, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            TemplateEditActivity templateEditActivity = this.this$0;
            TemplateEditSessionContext templateEditSessionContext = this.$session;
            this.label = 1;
            Object objBd = templateEditActivity.bd(templateEditSessionContext, this);
            return objBd == coroutine_suspended ? coroutine_suspended : objBd;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateInstallConfig> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bootstrapSessionAndLoadTemplate$1$2", f = "TemplateEditActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity$bootstrapSessionAndLoadTemplate$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateInstallConfig>, Object> {
        final /* synthetic */ TemplateEditSessionContext $session;
        int label;
        final /* synthetic */ TemplateEditActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TemplateEditActivity templateEditActivity, TemplateEditSessionContext templateEditSessionContext, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = templateEditActivity;
            this.$session = templateEditSessionContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$session, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.this$0.cd(this.$session);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateInstallConfig> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditActivity$bootstrapSessionAndLoadTemplate$1(TemplateEditActivity templateEditActivity, Continuation<? super TemplateEditActivity$bootstrapSessionAndLoadTemplate$1> continuation) {
        super(2, continuation);
        this.this$0 = templateEditActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditActivity$bootstrapSessionAndLoadTemplate$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TemplateEditSessionContext templateEditSessionContextTd;
        TemplateEditActivity templateEditActivity;
        TemplateInstallConfig templateInstallConfig;
        TemplateEditActivity templateEditActivity2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            templateEditSessionContextTd = this.this$0.td();
            templateEditActivity = this.this$0;
            templateInstallConfig = null;
            if (!templateEditSessionContextTd.j()) {
                String overrideRootDir = templateEditSessionContextTd.getOverrideRootDir();
                if (overrideRootDir != null && !StringsKt.isBlank(overrideRootDir)) {
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, templateEditSessionContextTd, null);
                    this.L$0 = templateEditSessionContextTd;
                    this.L$1 = templateEditActivity;
                    this.label = 2;
                    Object objWithContext = BuildersKt.withContext(io2, anonymousClass2, this);
                    if (objWithContext != coroutine_suspended) {
                        templateEditActivity2 = templateEditActivity;
                        obj = objWithContext;
                        templateInstallConfig = (TemplateInstallConfig) obj;
                    }
                }
                TemplateEditSessionContext templateEditSessionContext = templateEditSessionContextTd;
                templateEditActivity.pendingRestoreConfig = templateInstallConfig;
                TemplateInstallConfig templateInstallConfig2 = this.this$0.pendingRestoreConfig;
                TemplateEditSessionContext templateEditSessionContextB = TemplateEditSessionContext.b(templateEditSessionContext, null, null, null, null, null, templateInstallConfig2 == null && templateInstallConfig2.getFromNfcTouch(), null, 95, null);
                this.this$0.sessionContext = templateEditSessionContextB;
                ((TemplateEditPresenter) this.this$0.k).r0(templateEditSessionContextB);
                this.this$0.dd(templateEditSessionContextB);
                return Unit.INSTANCE;
            }
            CoroutineDispatcher io3 = Dispatchers.getIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, templateEditSessionContextTd, null);
            this.L$0 = templateEditSessionContextTd;
            this.L$1 = templateEditActivity;
            this.label = 1;
            Object objWithContext2 = BuildersKt.withContext(io3, anonymousClass1, this);
            if (objWithContext2 != coroutine_suspended) {
                templateEditActivity2 = templateEditActivity;
                obj = objWithContext2;
                templateInstallConfig = (TemplateInstallConfig) obj;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            templateEditActivity2 = (TemplateEditActivity) this.L$1;
            templateEditSessionContextTd = (TemplateEditSessionContext) this.L$0;
            ResultKt.throwOnFailure(obj);
            templateInstallConfig = (TemplateInstallConfig) obj;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            templateEditActivity2 = (TemplateEditActivity) this.L$1;
            templateEditSessionContextTd = (TemplateEditSessionContext) this.L$0;
            ResultKt.throwOnFailure(obj);
            templateInstallConfig = (TemplateInstallConfig) obj;
        }
        templateEditActivity = templateEditActivity2;
        TemplateEditSessionContext templateEditSessionContext2 = templateEditSessionContextTd;
        templateEditActivity.pendingRestoreConfig = templateInstallConfig;
        TemplateInstallConfig templateInstallConfig22 = this.this$0.pendingRestoreConfig;
        TemplateEditSessionContext templateEditSessionContextB2 = TemplateEditSessionContext.b(templateEditSessionContext2, null, null, null, null, null, templateInstallConfig22 == null && templateInstallConfig22.getFromNfcTouch(), null, 95, null);
        this.this$0.sessionContext = templateEditSessionContextB2;
        ((TemplateEditPresenter) this.this$0.k).r0(templateEditSessionContextB2);
        this.this$0.dd(templateEditSessionContextB2);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateEditActivity$bootstrapSessionAndLoadTemplate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
