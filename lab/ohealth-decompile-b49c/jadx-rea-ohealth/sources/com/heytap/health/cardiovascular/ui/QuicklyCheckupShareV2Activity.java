package com.heytap.health.cardiovascular.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.unit.Dp;
import androidx.core.content.FileProvider;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.account.AccountUserInfo;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.cardiovascular.R$drawable;
import com.heytap.health.cardiovascular.R$id;
import com.heytap.health.cardiovascular.R$layout;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.bean.QuicklyCheckupV2CardType;
import com.heytap.health.cardiovascular.model.UserBodyInfo;
import com.heytap.health.cardiovascular.ui.QuicklyCheckupShareV2Activity;
import com.heytap.health.cardiovascular.util.QuicklyCheckupV2DateUtil;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.adi;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.ec2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.ijf;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.o3b;
import com.oplus.aiunit.vision.ojo;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pjf;
import com.oplus.aiunit.vision.px9;
import com.oplus.aiunit.vision.u03;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.y6a;
import com.oplus.aiunit.vision.zci;
import com.platform.account.webview.constant.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 M2\u00020\u00012\u00020\u0002:\u0001NB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014Jc\u0010\u001f\u001a\u00020\u0007*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162&\u0010\u001c\u001a\"\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0019j\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000b`\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\u0004J-\u0010(\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#2\u0014\u0010'\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0004\u0012\u00020\u00070%H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010*\u001a\u00020&H\u0002¢\u0006\u0004\b,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R&\u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020706058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010A\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010@R\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u000b058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u00109¨\u0006O"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/QuicklyCheckupShareV2Activity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/oplus/aiunit/vision/adi;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "", "isFullScreen", "()Z", "Ya", "initView", "Wa", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "data", "Pa", "(Lcom/heytap/databaseengine/model/AssessmentRecord;)V", "Landroidx/compose/foundation/layout/ColumnScope;", "", DBHealthReviewPlan.TITLE, "icon", "Ljava/util/LinkedHashMap;", "Lcom/heytap/health/cardiovascular/bean/QuicklyCheckupV2CardType;", "Lkotlin/collections/LinkedHashMap;", "cardMap", "Lkotlin/Function0;", "snoreEnableProvider", "Ea", "(Landroidx/compose/foundation/layout/ColumnScope;IILjava/util/LinkedHashMap;Lcom/heytap/databaseengine/model/AssessmentRecord;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Na", "La", "Landroid/view/View;", "view", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "callBack", "Ia", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "bitmap", "Ljava/io/File;", "cb", "(Landroid/graphics/Bitmap;)Ljava/io/File;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/databaseengine/model/AssessmentRecord;", "mAssessmentData", "Lcom/heytap/databaseengine/model/ECGRecord;", "j", "Lcom/heytap/databaseengine/model/ECGRecord;", "mEcgData", "Landroidx/compose/runtime/MutableState;", "Lkotlin/Pair;", "", "k", "Landroidx/compose/runtime/MutableState;", "mUserNameToAvatar", "Lcom/coui/appcompat/toolbar/COUIToolbar;", CmcdData.STREAM_TYPE_LIVE, "Lcom/coui/appcompat/toolbar/COUIToolbar;", "toolbar", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/view/View;", "mTopBgView", "n", "mCardView", "Landroidx/compose/ui/platform/ComposeView;", "o", "Landroidx/compose/ui/platform/ComposeView;", "mComposeContent", TtmlNode.TAG_P, "Ljava/lang/Integer;", "mTopBgDrawable", "q", "mSnoreEnable", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuicklyCheckupShareV2Activity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupShareV2Activity.kt\ncom/heytap/health/cardiovascular/ui/QuicklyCheckupShareV2Activity\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,387:1\n536#2:388\n521#2,6:389\n1869#3:395\n1870#3:403\n1225#4,6:396\n1225#4,6:440\n1225#4,6:446\n1225#4,6:452\n1225#4,6:458\n1225#4,6:464\n1225#4,6:470\n1225#4,6:476\n154#5:402\n154#5:404\n154#5:482\n74#6,6:405\n80#6:439\n84#6:487\n78#7,11:411\n91#7:486\n456#8,8:422\n464#8,3:436\n467#8,3:483\n3737#9,6:430\n1#10:488\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupShareV2Activity.kt\ncom/heytap/health/cardiovascular/ui/QuicklyCheckupShareV2Activity\n*L\n261#1:388\n261#1:389,6\n266#1:395\n266#1:403\n273#1:396,6\n201#1:440,6\n205#1:446,6\n208#1:452,6\n210#1:458,6\n219#1:464,6\n229#1:470,6\n239#1:476,6\n276#1:402\n199#1:404\n243#1:482\n196#1:405,6\n196#1:439\n196#1:487\n196#1:411,11\n196#1:486\n196#1:422,8\n196#1:436,3\n196#1:483,3\n196#1:430,6\n*E\n"})
/* loaded from: classes8.dex */
public final class QuicklyCheckupShareV2Activity extends BaseActivity implements adi {

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int s = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public AssessmentRecord mAssessmentData;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public ECGRecord mEcgData;

    /* renamed from: l, reason: from kotlin metadata */
    public COUIToolbar toolbar;

    /* renamed from: m, reason: from kotlin metadata */
    public View mTopBgView;

    /* renamed from: n, reason: from kotlin metadata */
    public View mCardView;

    /* renamed from: o, reason: from kotlin metadata */
    public ComposeView mComposeContent;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Integer mTopBgDrawable;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Pair<String, String>> mUserNameToAvatar = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TuplesKt.to("", ""), null, 2, null);

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> mSnoreEnable = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/QuicklyCheckupShareV2Activity$a;", "", "<init>", "()V", "Landroid/content/Context;", "mContext", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "record", "Lcom/heytap/databaseengine/model/ECGRecord;", "ecgData", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/databaseengine/model/AssessmentRecord;Lcom/heytap/databaseengine/model/ECGRecord;)V", "", "KEY_INTENT_ASSESSMENT", "Ljava/lang/String;", "KEY_INTENT_ECG_DATA", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cardiovascular.ui.QuicklyCheckupShareV2Activity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Context mContext, @NotNull AssessmentRecord record, @Nullable ECGRecord ecgData) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(record, "record");
            Intent intent = new Intent(mContext, (Class<?>) QuicklyCheckupShareV2Activity.class);
            intent.putExtra("KEY_INTENT_ASSESSMENT", record);
            intent.putExtra("KEY_INTENT_ECG_DATA", ecgData);
            mContext.startActivity(intent);
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.cardiovascular.ui.QuicklyCheckupShareV2Activity$onResume$1", f = "QuicklyCheckupShareV2Activity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.cardiovascular.ui.QuicklyCheckupShareV2Activity$onResume$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(QuicklyCheckupShareV2Activity quicklyCheckupShareV2Activity, Boolean bool) {
            f2b.c("QuicklyCheckupNoRiskDetailV2Activity", "syncSnoreSetting() mSnoreEnable = " + bool);
            MutableState mutableState = quicklyCheckupShareV2Activity.mSnoreEnable;
            Intrinsics.checkNotNull(bool);
            mutableState.setValue(bool);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QuicklyCheckupShareV2Activity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String currActiveMac = lo4.managerApi.getCurrActiveMac();
            Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
            final QuicklyCheckupShareV2Activity quicklyCheckupShareV2Activity = QuicklyCheckupShareV2Activity.this;
            ((IDeviceSettingService) objNavigation).f3(currActiveMac, new ci3() { // from class: com.heytap.health.cardiovascular.ui.d
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj2) {
                    QuicklyCheckupShareV2Activity.AnonymousClass1.invokeSuspend$lambda$0(quicklyCheckupShareV2Activity, (Boolean) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final ECGRecord Fa(QuicklyCheckupShareV2Activity quicklyCheckupShareV2Activity) {
        return quicklyCheckupShareV2Activity.mEcgData;
    }

    public static final Unit Ga(QuicklyCheckupShareV2Activity quicklyCheckupShareV2Activity, ColumnScope columnScope, int i, int i2, LinkedHashMap linkedHashMap, AssessmentRecord assessmentRecord, Function0 function0, int i3, Composer composer, int i4) {
        quicklyCheckupShareV2Activity.Ea(columnScope, i, i2, linkedHashMap, assessmentRecord, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    private final void Ia(final View view, final Function1<? super Bitmap, Unit> callBack) {
        new ojo.c(view).e(new px9() { // from class: com.oplus.aiunit.vision.pef
            @Override // com.oplus.aiunit.vision.px9
            public final Bitmap a(Bitmap bitmap) {
                return QuicklyCheckupShareV2Activity.Ja(view, this, bitmap);
            }
        }).g(new o3b()).h(new ojo.d() { // from class: com.oplus.aiunit.vision.qef
            @Override // com.oplus.aiunit.vision.ojo.d
            public final void a(Bitmap bitmap) {
                QuicklyCheckupShareV2Activity.Ka(callBack, bitmap);
            }
        }).f().e();
    }

    public static final Bitmap Ja(View view, QuicklyCheckupShareV2Activity quicklyCheckupShareV2Activity, Bitmap bitmap) {
        int color = view.getContext().getColor(R$color.lib_base_common_background_color);
        Paint paint = new Paint();
        paint.setColor(color);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        Intrinsics.checkNotNull(config);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), paint);
        if (quicklyCheckupShareV2Activity.mTopBgDrawable != null) {
            Context context = view.getContext();
            Integer num = quicklyCheckupShareV2Activity.mTopBgDrawable;
            Intrinsics.checkNotNull(num);
            Drawable drawable = context.getDrawable(num.intValue());
            int iA = ec2.a(y6a.PRIORITY_HIGH_20);
            if (drawable != null) {
                drawable.setBounds(0, 0, bitmap.getWidth(), iA);
            }
            if (drawable != null) {
                drawable.draw(canvas);
            }
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    public static final void Ka(Function1 function1, Bitmap bitmap) {
        f2b.c("CardiovascularShareV2Activity", "create bitmap for share successful, inner do share");
        function1.invoke(bitmap);
    }

    private final void La() {
        f2b.n("CardiovascularShareV2Activity start save() ");
        View view = this.mCardView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCardView");
            view = null;
        }
        Ia(view, new Function1() { // from class: com.oplus.aiunit.vision.lef
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuicklyCheckupShareV2Activity.Ma(this.i, (Bitmap) obj);
            }
        });
    }

    public static final Unit Ma(QuicklyCheckupShareV2Activity quicklyCheckupShareV2Activity, Bitmap bitmap) {
        zci.d().e(quicklyCheckupShareV2Activity, bitmap, null);
        return Unit.INSTANCE;
    }

    private final void Na() {
        f2b.n("CardiovascularShareActivity start share() ");
        View view = this.mCardView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCardView");
            view = null;
        }
        Ia(view, new Function1() { // from class: com.oplus.aiunit.vision.mef
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuicklyCheckupShareV2Activity.Oa(this.i, (Bitmap) obj);
            }
        });
    }

    public static final Unit Oa(QuicklyCheckupShareV2Activity quicklyCheckupShareV2Activity, Bitmap bitmap) {
        File fileCb;
        if (bitmap != null && (fileCb = quicklyCheckupShareV2Activity.cb(bitmap)) != null) {
            Uri uriForFile = FileProvider.getUriForFile(quicklyCheckupShareV2Activity, quicklyCheckupShareV2Activity.getPackageName() + ".provider", fileCb);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("application/pdf");
            intent.putExtra("android.intent.extra.STREAM", uriForFile);
            intent.addFlags(1);
            quicklyCheckupShareV2Activity.startActivity(Intent.createChooser(intent, ""));
        }
        return Unit.INSTANCE;
    }

    private final void Pa(final AssessmentRecord data) {
        QuicklyCheckupV2DateUtil.Companion companion = QuicklyCheckupV2DateUtil.INSTANCE;
        final LinkedHashMap<QuicklyCheckupV2CardType, String> linkedHashMapF = companion.f(this, data);
        final boolean zN = companion.n(data);
        this.mTopBgDrawable = linkedHashMapF.isEmpty() ? Integer.valueOf(R$drawable.health_cardiovascular_normal_bg) : Integer.valueOf(R$drawable.health_cardiovascular_risk_bg);
        View view = this.mTopBgView;
        ComposeView composeView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopBgView");
            view = null;
        }
        Integer num = this.mTopBgDrawable;
        Intrinsics.checkNotNull(num);
        view.setBackgroundResource(num.intValue());
        ComposeView composeView2 = this.mComposeContent;
        if (composeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mComposeContent");
        } else {
            composeView = composeView2;
        }
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(2055437991, true, new Function2() { // from class: com.oplus.aiunit.vision.uef
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return QuicklyCheckupShareV2Activity.Qa(data, zN, linkedHashMapF, this, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Qa(AssessmentRecord assessmentRecord, boolean z, LinkedHashMap linkedHashMap, QuicklyCheckupShareV2Activity quicklyCheckupShareV2Activity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2055437991, i, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupShareV2Activity.initContent.<anonymous> (QuicklyCheckupShareV2Activity.kt:195)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(16), 0.0f, 2, null);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Object objRememberedValue = composer.rememberedValue();
            Composer.Companion companion3 = Composer.INSTANCE;
            if (objRememberedValue == companion3.getEmpty()) {
                objRememberedValue = quicklyCheckupShareV2Activity.mUserNameToAvatar;
                composer.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            UserBodyInfo userBodyInfo = (UserBodyInfo) com.heytap.health.cardiovascular.util.b.INSTANCE.u(assessmentRecord.getUserBodyInfo(), UserBodyInfo.class);
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == companion3.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.vef
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return QuicklyCheckupShareV2Activity.Va(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            pjf.k(userBodyInfo, (Function0) objRememberedValue2, composer, 48);
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == companion3.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.wef
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QuicklyCheckupShareV2Activity.Ra((QuicklyCheckupV2CardType) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            pjf.g(z, linkedHashMap, assessmentRecord, (Function1) objRememberedValue3, composer, ConfigPackage.FRAME_SIZE_4);
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == companion3.getEmpty()) {
                objRememberedValue4 = quicklyCheckupShareV2Activity.mSnoreEnable;
                composer.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue4;
            QuicklyCheckupV2DateUtil.Companion companion4 = QuicklyCheckupV2DateUtil.INSTANCE;
            LinkedHashMap<QuicklyCheckupV2CardType, Boolean> linkedHashMapB = companion4.b(companion4.g(assessmentRecord), assessmentRecord);
            int i2 = R$string.health_cardiovascular_60s_cardio_title;
            int i3 = R$drawable.health_cardiovascular_cardio_icon;
            Object objRememberedValue5 = composer.rememberedValue();
            if (objRememberedValue5 == companion3.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.xef
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return QuicklyCheckupShareV2Activity.Sa(mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            quicklyCheckupShareV2Activity.Ea(columnScopeInstance, i2, i3, linkedHashMapB, assessmentRecord, (Function0) objRememberedValue5, composer, 196614);
            LinkedHashMap<QuicklyCheckupV2CardType, Boolean> linkedHashMapB2 = companion4.b(companion4.k(assessmentRecord), assessmentRecord);
            int i4 = R$string.health_cardiovascular_60s_v2_sleep_title;
            int i5 = R$drawable.health_cardiovascular_sleep_icon;
            Object objRememberedValue6 = composer.rememberedValue();
            if (objRememberedValue6 == companion3.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.oplus.aiunit.vision.yef
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return QuicklyCheckupShareV2Activity.Ta(mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue6);
            }
            quicklyCheckupShareV2Activity.Ea(columnScopeInstance, i4, i5, linkedHashMapB2, assessmentRecord, (Function0) objRememberedValue6, composer, 196614);
            LinkedHashMap<QuicklyCheckupV2CardType, Boolean> linkedHashMapB3 = companion4.b(companion4.i(), assessmentRecord);
            int i6 = R$string.health_cardiovascular_60s_v2_hrv_title;
            int i7 = R$drawable.health_cardiovascular_hrv_icon;
            Object objRememberedValue7 = composer.rememberedValue();
            if (objRememberedValue7 == companion3.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.oplus.aiunit.vision.zef
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return QuicklyCheckupShareV2Activity.Ua(mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue7);
            }
            quicklyCheckupShareV2Activity.Ea(columnScopeInstance, i6, i7, linkedHashMapB3, assessmentRecord, (Function0) objRememberedValue7, composer, 196614);
            ijf.e(composer, 0);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(100)), composer, 6);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ra(QuicklyCheckupV2CardType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final Boolean Sa(MutableState mutableState) {
        return (Boolean) mutableState.getValue();
    }

    public static final Boolean Ta(MutableState mutableState) {
        return (Boolean) mutableState.getValue();
    }

    public static final Boolean Ua(MutableState mutableState) {
        return (Boolean) mutableState.getValue();
    }

    public static final Pair Va(MutableState mutableState) {
        return (Pair) mutableState.getValue();
    }

    private final void Wa() {
        bm.a().m().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.tef
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuicklyCheckupShareV2Activity.Xa(this.i, (AccountUserInfo) obj);
            }
        }));
    }

    public static final Unit Xa(QuicklyCheckupShareV2Activity quicklyCheckupShareV2Activity, AccountUserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        f2b.c("QuicklyCheckupDetailV2Activity", "requestUserNameToAvatar() avatarUrl=" + userInfo.avatarUrl + "; userInfo=" + userInfo);
        MutableState<Pair<String, String>> mutableState = quicklyCheckupShareV2Activity.mUserNameToAvatar;
        String str = userInfo.userName;
        if (str == null) {
            str = "";
        }
        String str2 = userInfo.avatarUrl;
        mutableState.setValue(TuplesKt.to(str, str2 != null ? str2 : ""));
        return Unit.INSTANCE;
    }

    private final void Ya() {
        this.mAssessmentData = (AssessmentRecord) getIntent().getParcelableExtra("KEY_INTENT_ASSESSMENT");
        this.mEcgData = (ECGRecord) getIntent().getParcelableExtra("KEY_INTENT_ECG_DATA");
    }

    public static final void Za(QuicklyCheckupShareV2Activity quicklyCheckupShareV2Activity, View view, int i, int i2, int i3, int i4) {
        f2b.c("QuicklyCheckupShareV2Activity", "ScrollChangeListener scrollY = " + i2);
        View view2 = quicklyCheckupShareV2Activity.mTopBgView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopBgView");
            view2 = null;
        }
        view2.setTranslationY(-i2);
    }

    public static final void ab(QuicklyCheckupShareV2Activity quicklyCheckupShareV2Activity, View view) {
        quicklyCheckupShareV2Activity.Na();
        u03.a.F();
    }

    public static final void bb(QuicklyCheckupShareV2Activity quicklyCheckupShareV2Activity, View view) {
        quicklyCheckupShareV2Activity.La();
        u03.a.H();
    }

    private final File cb(Bitmap bitmap) throws IOException {
        PdfDocument pdfDocument = new PdfDocument();
        PdfDocument.PageInfo pageInfoCreate = new PdfDocument.PageInfo.Builder(bitmap.getWidth(), bitmap.getHeight(), 1).create();
        Intrinsics.checkNotNullExpressionValue(pageInfoCreate, "create(...)");
        PdfDocument.Page pageStartPage = pdfDocument.startPage(pageInfoCreate);
        Intrinsics.checkNotNullExpressionValue(pageStartPage, "startPage(...)");
        pageStartPage.getCanvas().drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        pdfDocument.finishPage(pageStartPage);
        File file = new File(getFilesDir(), "/SportHealth/LocalShare/");
        if (file.exists()) {
            f2b.v("QuicklyCheckupShareActivity", " saveBitmapToPdf cachePath is exist");
        } else if (!file.mkdirs()) {
            f2b.v("QuicklyCheckupShareActivity", " saveBitmapToPdf create dir failed!");
            return null;
        }
        File file2 = new File(file, "60sCheckup_" + i55.a(System.currentTimeMillis(), "yyyyMMdd_HHmmss") + ".pdf");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            pdfDocument.writeTo(fileOutputStream);
            pdfDocument.close();
            fileOutputStream.close();
            f2b.c("QuicklyCheckupShareActivity", " saveBitmapToPdf file path = " + file2.getPath());
            return file2;
        } catch (IOException e) {
            f2b.g("QuicklyCheckupShareActivity", " error " + e);
            return null;
        }
    }

    private final void initView() {
        View viewFindViewById = findViewById(R$id.toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUIToolbar cOUIToolbar = (COUIToolbar) viewFindViewById;
        this.toolbar = cOUIToolbar;
        COUIToolbar cOUIToolbar2 = null;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            cOUIToolbar = null;
        }
        cOUIToolbar.setTitle("");
        COUIToolbar cOUIToolbar3 = this.toolbar;
        if (cOUIToolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
        } else {
            cOUIToolbar2 = cOUIToolbar3;
        }
        initToolbar(this, cOUIToolbar2, true);
        View viewFindViewById2 = findViewById(R$id.view_compose_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mComposeContent = (ComposeView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.constraint_card_share);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.mCardView = viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.view_top_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.mTopBgView = viewFindViewById4;
        findViewById(R$id.top_space).setLayoutParams(new LinearLayout.LayoutParams(-1, oth.g()));
        NestedScrollView nestedScrollView = (NestedScrollView) findViewById(R$id.nested_scroll_view);
        if (nestedScrollView != null) {
            nestedScrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.kef
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    QuicklyCheckupShareV2Activity.Za(this.a, view, i, i2, i3, i4);
                }
            });
        }
        View viewFindViewById5 = findViewById(R$id.btn_share);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ref
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    QuicklyCheckupShareV2Activity.ab(this.i, view);
                }
            });
        }
        View viewFindViewById6 = findViewById(R$id.share_btn_save);
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sef
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    QuicklyCheckupShareV2Activity.bb(this.i, view);
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Ea(final ColumnScope columnScope, final int i, final int i2, LinkedHashMap<QuicklyCheckupV2CardType, Boolean> linkedHashMap, final AssessmentRecord assessmentRecord, final Function0<Boolean> function0, Composer composer, final int i3) {
        final LinkedHashMap<QuicklyCheckupV2CardType, Boolean> linkedHashMap2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1364641316);
        int i4 = (i3 & 48) == 0 ? (composerStartRestartGroup.changed(i) ? 32 : 16) | i3 : i3;
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 256 : 128;
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            linkedHashMap2 = linkedHashMap;
            i4 |= composerStartRestartGroup.changedInstance(linkedHashMap2) ? 2048 : 1024;
        } else {
            linkedHashMap2 = linkedHashMap;
        }
        AssessmentRecord assessmentRecord2 = assessmentRecord;
        if ((i3 & 24576) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(assessmentRecord2) ? 16384 : 8192;
        }
        Function0<Boolean> function02 = function0;
        if ((196608 & i3) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function02) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(this) ? 1048576 : 524288;
        }
        if ((599185 & i4) == 599184 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1364641316, i4, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupShareV2Activity.AddHealthModelCards (QuicklyCheckupShareV2Activity.kt:255)");
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry<QuicklyCheckupV2CardType, Boolean> entry : linkedHashMap2.entrySet()) {
                if (Intrinsics.areEqual(entry.getValue(), Boolean.TRUE)) {
                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                }
            }
            ijf.j(i, i2, TuplesKt.to(Integer.valueOf(linkedHashMap3.size()), Integer.valueOf(linkedHashMap2.size())), composerStartRestartGroup, (i4 >> 3) & 126);
            Set<QuicklyCheckupV2CardType> setKeySet = linkedHashMap2.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            for (QuicklyCheckupV2CardType quicklyCheckupV2CardType : CollectionsKt.toList(setKeySet)) {
                Intrinsics.checkNotNull(quicklyCheckupV2CardType);
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.TRUE, null, 2, null);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.nef
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return QuicklyCheckupShareV2Activity.Fa(this.i);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                c.p(assessmentRecord2, quicklyCheckupV2CardType, false, mutableStateMutableStateOf$default, (Function0) objRememberedValue, function02).invoke(composerStartRestartGroup, 0);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(12)), composerStartRestartGroup, 6);
                assessmentRecord2 = assessmentRecord;
                function02 = function0;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.oef
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupShareV2Activity.Ga(this.i, columnScope, i, i2, linkedHashMap2, assessmentRecord, function0, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        View decorView;
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(getResources().getDrawable(R$color.lib_base_common_background_color));
        }
        setContentView(R$layout.health_cardiovascular_quickly_checkup_v2_activity_share);
        Window window2 = getWindow();
        if (window2 != null && (decorView = window2.getDecorView()) != null) {
            ViewTreeLifecycleOwner.set(decorView, this);
            ViewTreeViewModelStoreOwner.set(decorView, this);
            ViewTreeSavedStateRegistryOwner.set(decorView, this);
        }
        Ya();
        initView();
        Wa();
        AssessmentRecord assessmentRecord = this.mAssessmentData;
        Intrinsics.checkNotNull(assessmentRecord);
        Pa(assessmentRecord);
        u03.a.b0();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
    }
}
