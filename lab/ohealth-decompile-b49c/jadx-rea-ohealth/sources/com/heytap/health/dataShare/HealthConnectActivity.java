package com.heytap.health.dataShare;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.AndroidUriHandler;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.PermissionController;
import androidx.health.connect.client.permission.HealthPermission;
import androidx.health.connect.client.records.DistanceRecord;
import androidx.health.connect.client.records.ElevationGainedRecord;
import androidx.health.connect.client.records.ExerciseSessionRecord;
import androidx.health.connect.client.records.FloorsClimbedRecord;
import androidx.health.connect.client.records.HeartRateRecord;
import androidx.health.connect.client.records.HeartRateVariabilityRmssdRecord;
import androidx.health.connect.client.records.HeightRecord;
import androidx.health.connect.client.records.OxygenSaturationRecord;
import androidx.health.connect.client.records.RespiratoryRateRecord;
import androidx.health.connect.client.records.RestingHeartRateRecord;
import androidx.health.connect.client.records.SleepSessionRecord;
import androidx.health.connect.client.records.SpeedRecord;
import androidx.health.connect.client.records.StepsRecord;
import androidx.health.connect.client.records.TotalCaloriesBurnedRecord;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.health.connect.client.records.WeightRecord;
import androidx.media3.exoplayer.RendererCapabilities;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.transition.platform.MaterialContainerTransform;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.view.dialog.BaseNearAlertDialog;
import com.heytap.health.dataShare.HealthConnectActivity;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$layout;
import com.heytap.health.health.impl.R$string;
import com.heytap.health.settings.me.setting.NetWorkOfficeWebViewActivity;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.u1;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import oi.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/health/HealthConnectActivity")
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0014J\u000e\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u0016H\u0082@¢\u0006\u0002\u0010\u0014J\u0012\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\u0019\u001a\u00020\u000eH\u0014J\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u000eH\u0002J\b\u0010\u001e\u001a\u00020\u0013H\u0002J\b\u0010\u001f\u001a\u00020\u000eH\u0002J\b\u0010 \u001a\u00020\u000eH\u0002J\u0010\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\tH\u0002J\u0010\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020\u000eH\u0002J\b\u0010(\u001a\u00020\u000eH\u0002J\u0010\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+H\u0002J\u0010\u0010-\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\tH\u0002J\b\u0010.\u001a\u00020\tH\u0002J\u0016\u0010/\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+H\u0082@¢\u0006\u0002\u00100R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00160,X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/heytap/health/dataShare/HealthConnectActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "hearthConnectBtn", "Landroid/widget/Button;", "hearthConnectContent", "Landroid/widget/TextView;", "btnState", "", "ACTIONS", "", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "hasGotPermissions", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGrantedPermissions", "", "showPrivacyIfNeed", Constants.EXTRA_INTENT_ACTION, com.platform.account.webview.constant.Constants.JS_ACTION_ON_RESUME, "onNewIntent", "intent", "Landroid/content/Intent;", "initView", "needDownloadHC", "initToolbar", "showOpenDialog", "goToHCSettings", DataCollection.COUNT, "permissions", "getSdkStatus", "context", "Landroid/content/Context;", "goToMarket", "goToSupportHCApps", "requestPermissions", "healthConnectClient", "Landroidx/health/connect/client/HealthConnectClient;", "Landroidx/activity/result/ActivityResultLauncher;", "saveCancelTimes", "getCancelTimes", "checkPermissionsAndRun", "(Landroidx/health/connect/client/HealthConnectClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthConnectActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthConnectActivity.kt\ncom/heytap/health/dataShare/HealthConnectActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,398:1\n29#2:399\n*S KotlinDebug\n*F\n+ 1 HealthConnectActivity.kt\ncom/heytap/health/dataShare/HealthConnectActivity\n*L\n323#1:399\n*E\n"})
/* loaded from: classes10.dex */
public final class HealthConnectActivity extends BaseActivity {
    private static final int CLOSE_STATE = 0;

    @NotNull
    private static final String HEALTH_CONNECT_GUIDE_URI = "https://developer.android.com/health-connect";

    @NotNull
    private static final String HEALTH_CONNECT_MARKET_URI = "market://details?id=com.google.android.apps.healthdata&url=healthconnect%3A%2F%2Fonboarding";

    @NotNull
    private static final String HEALTH_CONNECT_SUPPORT_APPS_URI = "https://play.google.com/store/apps/collection/promotion_all__health_connect";
    private static final int NOT_DOWNLOAD = -1;
    private static final int OPEN_STATE = 1;
    private static final int SDK_UNAVAILABLE = -2;

    @NotNull
    private static final String TAG = "HC_HealthConnectActivity";
    private Button hearthConnectBtn;
    private TextView hearthConnectContent;

    @NotNull
    private final Set<String> permissions;

    @NotNull
    private final ActivityResultLauncher<Set<String>> requestPermissions;
    public static final int $stable = 8;
    private int btnState = -1;

    @NotNull
    private final List<String> ACTIONS = CollectionsKt.listOf((Object[]) new String[]{"androidx.health.ACTION_SHOW_PERMISSIONS_RATIONALE", "android.intent.action.VIEW_PERMISSION_USAGE"});

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.HealthConnectActivity", f = "HealthConnectActivity.kt", i = {0, 1, 1}, l = {RendererCapabilities.DECODER_SUPPORT_MASK, 388}, m = "checkPermissionsAndRun", n = {"healthConnectClient", "healthConnectClient", "granted"}, s = {"L$0", "L$0", "L$1"})
    /* renamed from: com.heytap.health.dataShare.HealthConnectActivity$checkPermissionsAndRun$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectActivity.this.checkPermissionsAndRun(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.HealthConnectActivity", f = "HealthConnectActivity.kt", i = {}, l = {105}, m = "getGrantedPermissions", n = {}, s = {})
    /* renamed from: com.heytap.health.dataShare.HealthConnectActivity$getGrantedPermissions$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11311 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C11311(Continuation<? super C11311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectActivity.this.getGrantedPermissions(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.HealthConnectActivity", f = "HealthConnectActivity.kt", i = {}, l = {100, 100, 101}, m = "hasGotPermissions", n = {}, s = {})
    /* renamed from: com.heytap.health.dataShare.HealthConnectActivity$hasGotPermissions$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11321 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C11321(Continuation<? super C11321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HealthConnectActivity.this.hasGotPermissions(this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.HealthConnectActivity$onStart$1", f = "HealthConnectActivity.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.dataShare.HealthConnectActivity$onStart$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C11331(Continuation<? super C11331> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HealthConnectActivity.this.new C11331(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            HealthConnectActivity healthConnectActivity;
            int i;
            HealthConnectActivity healthConnectActivity2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                healthConnectActivity = HealthConnectActivity.this;
                int sdkStatus = healthConnectActivity.getSdkStatus(healthConnectActivity);
                if (sdkStatus == 1) {
                    i = -2;
                } else if (sdkStatus != 2) {
                    HealthConnectActivity healthConnectActivity3 = HealthConnectActivity.this;
                    this.L$0 = healthConnectActivity;
                    this.label = 1;
                    Object objHasGotPermissions = healthConnectActivity3.hasGotPermissions(this);
                    if (objHasGotPermissions == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    healthConnectActivity2 = healthConnectActivity;
                    obj = objHasGotPermissions;
                } else {
                    i = -1;
                }
                healthConnectActivity.btnState = i;
                HealthConnectActivity.this.initView();
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            healthConnectActivity2 = (HealthConnectActivity) this.L$0;
            ResultKt.throwOnFailure(obj);
            i = ((Boolean) obj).booleanValue() ? 1 : 0;
            healthConnectActivity = healthConnectActivity2;
            healthConnectActivity.btnState = i;
            HealthConnectActivity.this.initView();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.HealthConnectActivity$requestPermissions$1", f = "HealthConnectActivity.kt", i = {}, l = {345}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.dataShare.HealthConnectActivity$requestPermissions$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11341 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ HealthConnectClient $healthConnectClient;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11341(HealthConnectClient healthConnectClient, Continuation<? super C11341> continuation) {
            super(2, continuation);
            this.$healthConnectClient = healthConnectClient;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HealthConnectActivity.this.new C11341(this.$healthConnectClient, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HealthConnectActivity healthConnectActivity = HealthConnectActivity.this;
                HealthConnectClient healthConnectClient = this.$healthConnectClient;
                this.label = 1;
                if (healthConnectActivity.checkPermissionsAndRun(healthConnectClient, this) == coroutine_suspended) {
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
            return ((C11341) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public HealthConnectActivity() {
        HealthPermission.Companion companion = HealthPermission.INSTANCE;
        this.permissions = SetsKt.setOf((Object[]) new String[]{companion.getWritePermission(Reflection.getOrCreateKotlinClass(TotalCaloriesBurnedRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(DistanceRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(ElevationGainedRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(FloorsClimbedRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(SpeedRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(StepsRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(Vo2MaxRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(HeightRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(WeightRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(SleepSessionRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(HeartRateRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(HeartRateVariabilityRmssdRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(OxygenSaturationRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(RespiratoryRateRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(RestingHeartRateRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(ExerciseSessionRecord.class))});
        this.requestPermissions = registerForActivityResult(PermissionController.Companion.createRequestPermissionResultContract$default(PermissionController.INSTANCE, null, 1, null), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.st8
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                HealthConnectActivity.requestPermissions$lambda$4(this.a, (Set) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a7, code lost:
    
        if (((com.heytap.health.base.router.health.IHCDataShareService) r6).insertAllData(r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkPermissionsAndRun(HealthConnectClient healthConnectClient, Continuation<? super Unit> continuation) {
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
        Object grantedPermissions = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
        } catch (Exception e) {
            f2b.g(TAG, "checkPermissionsAndRun e:" + e.getMessage());
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(grantedPermissions);
            PermissionController permissionController = healthConnectClient.getPermissionController();
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(healthConnectClient);
            anonymousClass1.label = 1;
            grantedPermissions = permissionController.getGrantedPermissions(anonymousClass1);
            if (grantedPermissions == coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(grantedPermissions);
            return Unit.INSTANCE;
        }
        healthConnectClient = (HealthConnectClient) anonymousClass1.L$0;
        ResultKt.throwOnFailure(grantedPermissions);
        Set set = (Set) grantedPermissions;
        f2b.o(TAG, "granted:" + set);
        if (set.containsAll(this.permissions)) {
            Object objNavigation = u1.c().a("/health/HealthConnectDataManager").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.base.router.health.IHCDataShareService");
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(healthConnectClient);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(set);
            anonymousClass1.label = 2;
        } else {
            this.requestPermissions.launch(this.permissions);
        }
        return Unit.INSTANCE;
    }

    private final int getCancelTimes() {
        return hnh.m("hearth_connect_state").p("hearth_connect_state", 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getGrantedPermissions(Continuation<? super Set<String>> continuation) {
        C11311 c11311;
        if (continuation instanceof C11311) {
            c11311 = (C11311) continuation;
            int i = c11311.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c11311.label = i - Integer.MIN_VALUE;
            } else {
                c11311 = new C11311(continuation);
            }
        }
        Object grantedPermissions = c11311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c11311.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(grantedPermissions);
                PermissionController permissionController = HealthConnectClient.Companion.getOrCreate$default(HealthConnectClient.INSTANCE, this, null, 2, null).getPermissionController();
                c11311.label = 1;
                grantedPermissions = permissionController.getGrantedPermissions(c11311);
                if (grantedPermissions == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(grantedPermissions);
            }
            return (Set) grantedPermissions;
        } catch (Exception e) {
            f2b.g(TAG, "getGrantedPermissions e:" + e.getMessage());
            return new HashSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSdkStatus(Context context) {
        int sdkStatus$default = HealthConnectClient.Companion.getSdkStatus$default(HealthConnectClient.INSTANCE, context, null, 2, null);
        f2b.o(TAG, "sdkStatus:" + sdkStatus$default);
        return sdkStatus$default;
    }

    private final void goToHCSettings(int count) {
        saveCancelTimes(count);
        Intent intent = new Intent();
        intent.setAction(HealthConnectClient.INSTANCE.getHealthConnectSettingsAction());
        startActivity(intent);
    }

    private final void goToMarket() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setPackage("com.android.vending");
            intent.setData(Uri.parse(HEALTH_CONNECT_MARKET_URI));
            intent.putExtra("overlay", true);
            intent.putExtra("callerId", getPackageName());
            startActivity(intent);
        } catch (Exception e) {
            f2b.g(TAG, "goToMarket e:" + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goToSupportHCApps() {
        new AndroidUriHandler(this).openUri(HEALTH_CONNECT_SUPPORT_APPS_URI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object hasGotPermissions(Continuation<? super Boolean> continuation) {
        C11321 c11321;
        Set<String> set;
        if (continuation instanceof C11321) {
            c11321 = (C11321) continuation;
            int i = c11321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c11321.label = i - Integer.MIN_VALUE;
            } else {
                c11321 = new C11321(continuation);
            }
        }
        Object grantedPermissions = c11321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c11321.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(grantedPermissions);
            c11321.label = 1;
            grantedPermissions = getGrantedPermissions(c11321);
            if (grantedPermissions != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                set = (Set) c11321.L$0;
                ResultKt.throwOnFailure(grantedPermissions);
                boolean z = set.containsAll((Collection) grantedPermissions);
                return Boxing.boxBoolean(z);
            }
            ResultKt.throwOnFailure(grantedPermissions);
            if (((Set) grantedPermissions).size() > 1) {
                Set<String> set2 = this.permissions;
                c11321.L$0 = set2;
                c11321.label = 3;
                Object grantedPermissions2 = getGrantedPermissions(c11321);
                if (grantedPermissions2 != coroutine_suspended) {
                    grantedPermissions = grantedPermissions2;
                    set = set2;
                    if (set.containsAll((Collection) grantedPermissions)) {
                    }
                    return Boxing.boxBoolean(z);
                }
                return coroutine_suspended;
            }
            return Boxing.boxBoolean(z);
        }
        ResultKt.throwOnFailure(grantedPermissions);
        if (!((Collection) grantedPermissions).isEmpty()) {
            c11321.label = 2;
            grantedPermissions = getGrantedPermissions(c11321);
            if (grantedPermissions != coroutine_suspended) {
                if (((Set) grantedPermissions).size() > 1) {
                }
            }
            return coroutine_suspended;
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initView() {
        initToolbar();
        View viewFindViewById = findViewById(R$id.heart_connect_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        Button button = (Button) viewFindViewById;
        this.hearthConnectBtn = button;
        TextView textView = null;
        if (this.btnState == -2) {
            View viewFindViewById2 = findViewById(R$id.hearth_connect_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            ((TextView) viewFindViewById2).setVisibility(8);
            Button button2 = this.hearthConnectBtn;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hearthConnectBtn");
                button2 = null;
            }
            button2.setVisibility(8);
            View viewFindViewById3 = findViewById(R$id.hearth_connect_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.hearthConnectContent = (TextView) viewFindViewById3;
            String string = getString(R$string.heart_connect_content3);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R$string.heart_connect_content4);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = getString(R$string.heart_connect_learn_more);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String str = string + string2 + string3;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.heytap.health.dataShare.HealthConnectActivity$initView$clickableSpan$2
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    new AndroidUriHandler(this.this$0).openUri("https://developer.android.com/health-connect");
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(this.this$0.getColor(R$color.lib_base_color_btn));
                    ds.setUnderlineText(false);
                }
            }, string.length() + string2.length(), str.length(), 34);
            TextView textView2 = this.hearthConnectContent;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hearthConnectContent");
                textView2 = null;
            }
            textView2.setHighlightColor(0);
            TextView textView3 = this.hearthConnectContent;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hearthConnectContent");
                textView3 = null;
            }
            textView3.setText(spannableStringBuilder);
            TextView textView4 = this.hearthConnectContent;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hearthConnectContent");
            } else {
                textView = textView4;
            }
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            return;
        }
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hearthConnectBtn");
            button = null;
        }
        int i = this.btnState;
        button.setText(i != -1 ? i != 0 ? getString(R$string.health_connect_open) : getString(R$string.heart_connect_btn_open) : getString(R$string.heart_connect_btn_not_download));
        Button button3 = this.hearthConnectBtn;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hearthConnectBtn");
            button3 = null;
        }
        button3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tt8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HealthConnectActivity.initView$lambda$0(this.i, view);
            }
        });
        View viewFindViewById4 = findViewById(R$id.hearth_connect_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.hearthConnectContent = (TextView) viewFindViewById4;
        String string4 = getString(R$string.hearth_connect_content);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = getString(R$string.hearth_connect_content2);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        if (this.btnState == 1) {
            string4 = string4 + getString(R$string.hearth_connect_content1);
        }
        String str2 = string4 + string5;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str2);
        spannableStringBuilder2.setSpan(new ClickableSpan() { // from class: com.heytap.health.dataShare.HealthConnectActivity$initView$clickableSpan$1
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.this$0.goToSupportHCApps();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(this.this$0.getColor(R$color.lib_base_color_btn));
                ds.setUnderlineText(false);
            }
        }, string4.length(), str2.length(), 34);
        TextView textView5 = this.hearthConnectContent;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hearthConnectContent");
            textView5 = null;
        }
        textView5.setHighlightColor(0);
        TextView textView6 = this.hearthConnectContent;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hearthConnectContent");
            textView6 = null;
        }
        textView6.setText(spannableStringBuilder2);
        TextView textView7 = this.hearthConnectContent;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hearthConnectContent");
        } else {
            textView = textView7;
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(HealthConnectActivity healthConnectActivity, View view) {
        int i = healthConnectActivity.btnState;
        if (i == -1) {
            healthConnectActivity.goToMarket();
            return;
        }
        if (i != 0) {
            if (healthConnectActivity.needDownloadHC()) {
                healthConnectActivity.goToMarket();
                return;
            } else {
                healthConnectActivity.goToHCSettings(0);
                return;
            }
        }
        if (healthConnectActivity.needDownloadHC()) {
            healthConnectActivity.goToMarket();
        } else {
            healthConnectActivity.showOpenDialog();
        }
    }

    private final boolean needDownloadHC() {
        return 2 == getSdkStatus(this);
    }

    private final void requestPermissions(HealthConnectClient healthConnectClient) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C11341(healthConnectClient, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissions$lambda$4(HealthConnectActivity healthConnectActivity, Set granted2) {
        Intrinsics.checkNotNullParameter(granted2, "granted2");
        f2b.o(TAG, "granted2:" + granted2);
        if (granted2.containsAll(healthConnectActivity.permissions)) {
            f2b.o(TAG, "has all permissions");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new HealthConnectActivity$requestPermissions$2$1(null), 3, null);
            healthConnectActivity.saveCancelTimes(0);
        } else {
            f2b.o(TAG, "has no permissions");
            int cancelTimes = healthConnectActivity.getCancelTimes();
            if (cancelTimes < 2) {
                cancelTimes++;
            }
            healthConnectActivity.saveCancelTimes(cancelTimes);
        }
    }

    private final void saveCancelTimes(int count) {
        hnh.m("hearth_connect_state").z("hearth_connect_state", count);
    }

    private final void showOpenDialog() {
        BaseNearAlertDialog.Builder builder = new BaseNearAlertDialog.Builder(this);
        builder.setTitle(getString(R$string.heart_connect_dialog_open_title));
        builder.setMessage(getString(R$string.heart_connect_dialog_open_content));
        builder.setNegativeButton(getString(R$string.heart_connect_dialog_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.qt8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                HealthConnectActivity.showOpenDialog$lambda$1(dialogInterface, i);
            }
        });
        builder.setPositiveButton(getString(R$string.heart_connect_dialog_confirm), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.rt8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                HealthConnectActivity.showOpenDialog$lambda$2(this.i, dialogInterface, i);
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOpenDialog$lambda$1(DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOpenDialog$lambda$2(HealthConnectActivity healthConnectActivity, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        healthConnectActivity.btnState = 1;
        Button button = null;
        try {
            HealthConnectClient orCreate$default = HealthConnectClient.Companion.getOrCreate$default(HealthConnectClient.INSTANCE, healthConnectActivity, null, 2, null);
            int cancelTimes = healthConnectActivity.getCancelTimes();
            if (cancelTimes < 1) {
                healthConnectActivity.requestPermissions(orCreate$default);
            } else {
                healthConnectActivity.goToHCSettings(cancelTimes);
            }
        } catch (Exception e) {
            f2b.g(TAG, "getOrCreate hc client e:" + e.getMessage());
        }
        Button button2 = healthConnectActivity.hearthConnectBtn;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hearthConnectBtn");
        } else {
            button = button2;
        }
        button.setText(healthConnectActivity.getString(R$string.health_connect_open));
        dialog.dismiss();
    }

    private final void showPrivacyIfNeed(String action) {
        boolean zContains = CollectionsKt.contains(this.ACTIONS, action);
        f2b.o(TAG, "showPrivacyIfNeed bingo is " + zContains + ", action is " + action);
        if (zContains) {
            Intent intent = new Intent(this, (Class<?>) NetWorkOfficeWebViewActivity.class);
            intent.putExtra("website", b.d() + "statement/index.html?contentType=1");
            intent.putExtra(DBHealthReviewPlan.TITLE, jf8.a().getString(com.heytap.health.settings.R$string.settings_privacy_notice));
            startActivity(intent);
            finish();
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ boolean allowViewSizeControl() {
        return super.allowViewSizeControl();
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ MaterialContainerTransform buildTransition(View view, Boolean bool, int i) {
        return super.buildTransition(view, bool, i);
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void changeStatusBarStyle(BaseActivity baseActivity, int i) {
        super.changeStatusBarStyle(baseActivity, i);
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ void configActivityTransition(Activity activity) {
        super.configActivityTransition(activity);
    }

    @Override // com.oplus.aiunit.vision.r31
    public /* bridge */ /* synthetic */ void configDensity(BaseActivity baseActivity) {
        super.configDensity(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.u31
    public /* bridge */ /* synthetic */ void configOrientationByScreen(BaseActivity baseActivity) {
        super.configOrientationByScreen(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void configStatusBar(BaseActivity baseActivity) {
        super.configStatusBar(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ boolean enableCardTransition() {
        return super.enableCardTransition();
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void fitStatusBar(BaseActivity baseActivity) {
        super.fitStatusBar(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void fitStatusBarColor(BaseActivity baseActivity, boolean z) {
        super.fitStatusBarColor(baseActivity, z);
    }

    @Override // com.oplus.aiunit.vision.r31
    public /* bridge */ /* synthetic */ Resources getCustomResources(Resources resources, BaseActivity baseActivity) {
        return super.getCustomResources(resources, baseActivity);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.w31
    public /* bridge */ /* synthetic */ void initToolbar(BaseActivity baseActivity, COUIToolbar cOUIToolbar, boolean z) {
        super.initToolbar(baseActivity, cOUIToolbar, z);
    }

    @Override // com.oplus.aiunit.vision.r31
    public /* bridge */ /* synthetic */ boolean isDisableDisplayDpiChange() {
        return super.isDisableDisplayDpiChange();
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ boolean isFullScreen() {
        return super.isFullScreen();
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ boolean isFullScreenWithNavigationBar() {
        return super.isFullScreenWithNavigationBar();
    }

    @Override // com.oplus.aiunit.vision.u31
    public /* bridge */ /* synthetic */ boolean isNeedSetLandscape() {
        return super.isNeedSetLandscape();
    }

    @Override // com.oplus.aiunit.vision.u31
    public /* bridge */ /* synthetic */ boolean isNeedSetPortrait() {
        return super.isNeedSetPortrait();
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ boolean isStatusBarLight(BaseActivity baseActivity) {
        return super.isStatusBarLight(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.u31
    /* renamed from: observeConfigOrientation */
    public /* bridge */ /* synthetic */ void K4(BaseActivity baseActivity) {
        super.K4(baseActivity);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_activity_hearth_connect);
        showPrivacyIfNeed(getIntent().getAction());
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ void onEnterActivityTransitionEnd() {
        super.onEnterActivityTransitionEnd();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        f2b.o(TAG, "onNewIntent " + intent.getAction());
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        f2b.o(TAG, "onResume " + getIntent().getAction());
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C11331(null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.x31
    public /* bridge */ /* synthetic */ void reportAppStartDeep() {
        super.reportAppStartDeep();
    }

    @Override // com.oplus.aiunit.vision.u31
    /* renamed from: setOrientationByScreen */
    public /* bridge */ /* synthetic */ void P3(BaseActivity baseActivity, NearUIConfig.Status status) {
        super.P3(baseActivity, status);
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ void setTransitionTargetView(@NonNull Activity activity, View view) {
        super.setTransitionTargetView(activity, view);
    }

    private final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.health_toolbar);
        cOUIToolbar.setTitle(getString(R$string.hearth_connect));
        initToolbar(cOUIToolbar, true);
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void fitStatusBar(BaseActivity baseActivity, boolean z, boolean z2) {
        super.fitStatusBar(baseActivity, z, z2);
    }
}
