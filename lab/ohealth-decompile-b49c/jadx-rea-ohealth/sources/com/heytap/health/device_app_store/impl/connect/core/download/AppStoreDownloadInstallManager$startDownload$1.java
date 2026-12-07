package com.heytap.health.device_app_store.impl.connect.core.download;

import com.heytap.health.device_app_store.impl.appstore.bean.AppStoreInfoBean;
import com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager;
import com.heytap.health.device_app_store.impl.connect.core.download.b;
import com.heytap.health.devicemanager.lock.LockDMHashMap;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.cro;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.zk0;
import java.io.File;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager$startDownload$1", f = "AppStoreDownloadInstallManager.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7}, l = {180, 198, 208, 215, 217, 225, ScreenMirrorSportProto.OPPO_SPORT_TYPE.WUSHU_VALUE, 247}, m = "invokeSuspend", n = {"$this$launch", "appInfo", "key", "downloadStatus", "$this$launch", "appInfo", "key", "downloadStatus", "filePath", "task", "sendStatus", "$this$launch", "appInfo", "key", "downloadStatus", "filePath", "$this$launch", "appInfo", "key", "downloadStatus", "filePath", "$i$a$-runCatching-AppStoreDownloadInstallManager$startDownload$1$appStoreInfoBean$1", "$this$launch", "appInfo", "key", "downloadStatus", "filePath", "it", "$i$a$-getOrElse-AppStoreDownloadInstallManager$startDownload$1$appStoreInfoBean$2", "$this$launch", "appInfo", "key", "downloadStatus", "filePath", "appStoreInfoBean", "$this$launch", "appInfo", "key", "downloadStatus", "filePath", "appStoreInfoBean", "preCheckDownload", "$this$launch", "appInfo", "key", "downloadStatus", "filePath", "appStoreInfoBean", "downloadUrl", "md5", "task", "downloading", "preCheckDownload"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0"})
@SourceDebugExtension({"SMAP\nAppStoreDownloadInstallManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppStoreDownloadInstallManager.kt\ncom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$startDownload$1\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n*L\n1#1,580:1\n17#2,9:581\n17#2,9:590\n17#2,9:599\n*S KotlinDebug\n*F\n+ 1 AppStoreDownloadInstallManager.kt\ncom/heytap/health/device_app_store/impl/connect/core/download/AppStoreDownloadInstallManager$startDownload$1\n*L\n204#1:581,9\n234#1:590,9\n243#1:599,9\n*E\n"})
/* loaded from: classes10.dex */
public final class AppStoreDownloadInstallManager$startDownload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $api;
    final /* synthetic */ Function1<b, Unit> $block;
    final /* synthetic */ String $packageName;
    final /* synthetic */ int $size;
    final /* synthetic */ int $status;
    final /* synthetic */ String $version;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager$startDownload$1$1", f = "AppStoreDownloadInstallManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager$startDownload$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<b, Unit> $block;
        final /* synthetic */ b $downloadStatus;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super b, Unit> function1, b bVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$block = function1;
            this.$downloadStatus = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$block, this.$downloadStatus, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$block.invoke(this.$downloadStatus);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager$startDownload$1$2", f = "AppStoreDownloadInstallManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager$startDownload$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<b, Unit> $block;
        final /* synthetic */ b $sendStatus;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super b, Unit> function1, b bVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function1;
            this.$sendStatus = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$block, this.$sendStatus, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$block.invoke(this.$sendStatus);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager$startDownload$1$4", f = "AppStoreDownloadInstallManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager$startDownload$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AppInfo $appInfo;
        final /* synthetic */ Function1<b, Unit> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(AppInfo appInfo, Function1<? super b, Unit> function1, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$appInfo = appInfo;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$appInfo, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            b.Downloading downloading = new b.Downloading(0.0f);
            AppStoreDownloadInstallManager.a.s(this.$appInfo, downloading);
            this.$block.invoke(downloading);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager$startDownload$1$5", f = "AppStoreDownloadInstallManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager$startDownload$1$5, reason: invalid class name */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AppInfo $appInfo;
        final /* synthetic */ Function1<b, Unit> $block;
        final /* synthetic */ int $size;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass5(int i, AppInfo appInfo, Function1<? super b, Unit> function1, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$size = i;
            this.$appInfo = appInfo;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$size, this.$appInfo, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            b.DownloadFail downloadFail = new b.DownloadFail("pre check size fail(" + this.$size + ")", 8);
            AppStoreDownloadInstallManager.a.s(this.$appInfo, downloadFail);
            this.$block.invoke(downloadFail);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager$startDownload$1$8", f = "AppStoreDownloadInstallManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.device_app_store.impl.connect.core.download.AppStoreDownloadInstallManager$startDownload$1$8, reason: invalid class name */
    public static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<b, Unit> $block;
        final /* synthetic */ b.Downloading $downloading;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass8(Function1<? super b, Unit> function1, b.Downloading downloading, Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
            this.$block = function1;
            this.$downloading = downloading;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass8(this.$block, this.$downloading, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$block.invoke(this.$downloading);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AppStoreDownloadInstallManager$startDownload$1(String str, String str2, String str3, int i, int i2, Function1<? super b, Unit> function1, Continuation<? super AppStoreDownloadInstallManager$startDownload$1> continuation) {
        super(2, continuation);
        this.$api = str;
        this.$packageName = str2;
        this.$version = str3;
        this.$status = i;
        this.$size = i2;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppStoreDownloadInstallManager$startDownload$1 appStoreDownloadInstallManager$startDownload$1 = new AppStoreDownloadInstallManager$startDownload$1(this.$api, this.$packageName, this.$version, this.$status, this.$size, this.$block, continuation);
        appStoreDownloadInstallManager$startDownload$1.L$0 = obj;
        return appStoreDownloadInstallManager$startDownload$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0207, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r0, r10, r20) == r3) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x02fe, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r6, r7, r20) == r3) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x03a3, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r10, r11, r20) == r3) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x03ef, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r0, r2, r20) == r3) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0427, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r0, r2, r20) == r3) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03b4  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        AppStoreInfoBean appStoreInfoBean;
        Object objY;
        b bVar;
        String str;
        AppInfo appInfo;
        String str2;
        boolean zBooleanValue;
        String strX;
        AppInfo appInfo2;
        b bVar2;
        String str3;
        Object objE;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
        } catch (Throwable th) {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                cro.a("AppStoreDownloadInstallManager", "start download " + this.$api);
                AppInfo appInfo3 = new AppInfo(this.$packageName, this.$version, this.$status, 0, 0, 24, null);
                AppStoreDownloadInstallManager appStoreDownloadInstallManager = AppStoreDownloadInstallManager.a;
                strX = appStoreDownloadInstallManager.x(appInfo3);
                b bVarU = appStoreDownloadInstallManager.u(strX);
                cro.d("AppStoreDownloadInstallManager", "startDownload " + this.$packageName + ":" + this.$version + " status:" + bVarU);
                if (!(bVarU instanceof b.Downloading) && !(bVarU instanceof b.g)) {
                    String str4 = appStoreDownloadInstallManager.w().getAbsolutePath() + "/" + this.$packageName + "_" + this.$version + ".zip";
                    if ((bVarU instanceof b.a) && new File(str4).exists()) {
                        AppStoreDownloadInstallManager.d dVar = new AppStoreDownloadInstallManager.d(appInfo3, new AppStoreDownloadInstallManager.b("", str4, ((b.a) bVarU).getMd5(), null, 8, null));
                        b bVarK = dVar.k(dVar);
                        if (bVarK instanceof b.g) {
                            appStoreDownloadInstallManager.C(appStoreDownloadInstallManager.x(appInfo3), bVarK);
                        }
                        appStoreDownloadInstallManager.s(appInfo3, bVarK);
                        CoroutineContext coroutineContextF = fw8.a.f();
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$block, bVarK, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(appInfo3);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(strX);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(bVarU);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(str4);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(dVar);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(bVarK);
                        this.label = 2;
                        break;
                    } else {
                        LockDMHashMap lockDMHashMap = AppStoreDownloadInstallManager.preCheckJobMaps;
                        try {
                            lockDMHashMap.writeLock();
                            lockDMHashMap.put(strX, JobKt.getJob(coroutineScope.getCoroutineContext()));
                            Unit unit = Unit.INSTANCE;
                            lockDMHashMap.writeUnLock();
                            CoroutineContext coroutineContextF2 = fw8.a.f();
                            AnonymousClass4 anonymousClass4 = new AnonymousClass4(appInfo3, this.$block, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.L$1 = appInfo3;
                            this.L$2 = strX;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(bVarU);
                            this.L$4 = str4;
                            this.label = 3;
                            if (BuildersKt.withContext(coroutineContextF2, anonymousClass4, this) != coroutine_suspended) {
                                appInfo2 = appInfo3;
                                bVar2 = bVarU;
                                str3 = str4;
                                String str5 = this.$api;
                                Result.Companion companion2 = Result.INSTANCE;
                                zk0 zk0Var = zk0.a;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                this.L$1 = appInfo2;
                                this.L$2 = strX;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(bVar2);
                                this.L$4 = str3;
                                this.I$0 = 0;
                                this.label = 4;
                                objE = zk0Var.e(str5, this);
                                if (objE == coroutine_suspended) {
                                }
                                objM4889constructorimpl = Result.m4889constructorimpl((AppStoreInfoBean) objE);
                                Function1<b, Unit> function1 = this.$block;
                                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                                if (thM4892exceptionOrNullimpl != null) {
                                    CoroutineContext coroutineContextF3 = fw8.a.f();
                                    AppStoreDownloadInstallManager$startDownload$1$appStoreInfoBean$2$1 appStoreDownloadInstallManager$startDownload$1$appStoreInfoBean$2$1 = new AppStoreDownloadInstallManager$startDownload$1$appStoreInfoBean$2$1(thM4892exceptionOrNullimpl, appInfo2, function1, null);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(appInfo2);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(strX);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(bVar2);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(str3);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(thM4892exceptionOrNullimpl);
                                    this.I$0 = 0;
                                    this.label = 5;
                                    break;
                                } else {
                                    appStoreInfoBean = (AppStoreInfoBean) objM4889constructorimpl;
                                    AppStoreDownloadInstallManager appStoreDownloadInstallManager2 = AppStoreDownloadInstallManager.a;
                                    int i = this.$size;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    this.L$1 = appInfo2;
                                    this.L$2 = strX;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(bVar2);
                                    this.L$4 = str3;
                                    this.L$5 = appStoreInfoBean;
                                    this.label = 6;
                                    objY = appStoreDownloadInstallManager2.y(i, this);
                                    if (objY != coroutine_suspended) {
                                        bVar = bVar2;
                                        str = strX;
                                        appInfo = appInfo2;
                                        str2 = str3;
                                        zBooleanValue = ((Boolean) objY).booleanValue();
                                        if (zBooleanValue) {
                                            CoroutineContext coroutineContextF4 = fw8.a.f();
                                            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$size, appInfo, this.$block, null);
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(appInfo);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(str);
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(bVar);
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(appStoreInfoBean);
                                            this.Z$0 = zBooleanValue;
                                            this.label = 7;
                                            break;
                                        } else {
                                            lockDMHashMap = AppStoreDownloadInstallManager.preCheckJobMaps;
                                            try {
                                                lockDMHashMap.writeLock();
                                                lockDMHashMap.writeUnLock();
                                                String downUrl = appStoreInfoBean.getDownUrl();
                                                String md5 = appStoreInfoBean.getMd5();
                                                AppStoreDownloadInstallManager.d dVar2 = new AppStoreDownloadInstallManager.d(appInfo, new AppStoreDownloadInstallManager.b(downUrl, str2, md5, null, 8, null));
                                                b.Downloading downloading = new b.Downloading(0.0f);
                                                AppStoreDownloadInstallManager.a.C(str, downloading);
                                                LockDMHashMap lockDMHashMap2 = AppStoreDownloadInstallManager.taskMaps;
                                                try {
                                                    lockDMHashMap2.writeLock();
                                                    lockDMHashMap2.put(str, dVar2);
                                                    Unit unit2 = Unit.INSTANCE;
                                                    lockDMHashMap2.writeUnLock();
                                                    dVar2.l();
                                                    CoroutineContext coroutineContextF5 = fw8.a.f();
                                                    AnonymousClass8 anonymousClass8 = new AnonymousClass8(this.$block, downloading, null);
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(appInfo);
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(str);
                                                    this.L$3 = SpillingKt.nullOutSpilledVariable(bVar);
                                                    this.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                                                    this.L$5 = SpillingKt.nullOutSpilledVariable(appStoreInfoBean);
                                                    this.L$6 = SpillingKt.nullOutSpilledVariable(downUrl);
                                                    this.L$7 = SpillingKt.nullOutSpilledVariable(md5);
                                                    this.L$8 = SpillingKt.nullOutSpilledVariable(dVar2);
                                                    this.L$9 = SpillingKt.nullOutSpilledVariable(downloading);
                                                    this.Z$0 = zBooleanValue;
                                                    this.label = 8;
                                                    break;
                                                } catch (Throwable th2) {
                                                    lockDMHashMap2.writeUnLock();
                                                    throw th2;
                                                }
                                            } finally {
                                            }
                                        }
                                    }
                                }
                            }
                        } finally {
                        }
                    }
                } else {
                    CoroutineContext coroutineContextF6 = fw8.a.f();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, bVarU, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(appInfo3);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(strX);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(bVarU);
                    this.label = 1;
                    break;
                }
                return coroutine_suspended;
            case 1:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 3:
                String str6 = (String) this.L$4;
                b bVar3 = (b) this.L$3;
                String str7 = (String) this.L$2;
                AppInfo appInfo4 = (AppInfo) this.L$1;
                ResultKt.throwOnFailure(obj);
                appInfo2 = appInfo4;
                strX = str7;
                bVar2 = bVar3;
                str3 = str6;
                String str52 = this.$api;
                Result.Companion companion22 = Result.INSTANCE;
                zk0 zk0Var2 = zk0.a;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = appInfo2;
                this.L$2 = strX;
                this.L$3 = SpillingKt.nullOutSpilledVariable(bVar2);
                this.L$4 = str3;
                this.I$0 = 0;
                this.label = 4;
                objE = zk0Var2.e(str52, this);
                if (objE == coroutine_suspended) {
                }
                objM4889constructorimpl = Result.m4889constructorimpl((AppStoreInfoBean) objE);
                Function1<b, Unit> function12 = this.$block;
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                return coroutine_suspended;
            case 4:
                str3 = (String) this.L$4;
                bVar2 = (b) this.L$3;
                strX = (String) this.L$2;
                appInfo2 = (AppInfo) this.L$1;
                ResultKt.throwOnFailure(obj);
                objE = obj;
                objM4889constructorimpl = Result.m4889constructorimpl((AppStoreInfoBean) objE);
                Function1<b, Unit> function122 = this.$block;
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                return coroutine_suspended;
            case 5:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 6:
                appStoreInfoBean = (AppStoreInfoBean) this.L$5;
                String str8 = (String) this.L$4;
                b bVar4 = (b) this.L$3;
                String str9 = (String) this.L$2;
                AppInfo appInfo5 = (AppInfo) this.L$1;
                ResultKt.throwOnFailure(obj);
                bVar = bVar4;
                str = str9;
                appInfo = appInfo5;
                str2 = str8;
                objY = obj;
                zBooleanValue = ((Boolean) objY).booleanValue();
                if (zBooleanValue) {
                }
                return coroutine_suspended;
            case 7:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 8:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppStoreDownloadInstallManager$startDownload$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
