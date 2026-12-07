package com.heytap.health.cardiovascular.ui;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.cardiovascular.R$id;
import com.heytap.health.cardiovascular.R$layout;
import com.heytap.health.cardiovascular.R$menu;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.adapter.CardiovascularItemAdapter;
import com.heytap.health.cardiovascular.bean.BottomUIState;
import com.heytap.health.cardiovascular.ui.CardiovascularRecordsActivity;
import com.heytap.health.cardiovascular.util.CardiovascularUtil;
import com.heytap.health.cardiovascular.viewmodel.CardiovascularRecordsViewModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.bc6;
import com.oplus.aiunit.vision.eng;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.tbf;
import com.oplus.aiunit.vision.u03;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.up9;
import com.oplus.aiunit.vision.vz2;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/cardiovascular/CardiovascularRecordsActivity")
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0005H\u0014¢\u0006\u0004\b$\u0010\u0004R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010D\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010\u0014R\"\u0010J\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010\u001b\"\u0004\bH\u0010IR\"\u0010R\u001a\u00020K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010Q¨\u0006S"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/CardiovascularRecordsActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "", "initView", "Ba", "Da", "Lcom/oplus/aiunit/vision/vz2;", "state", "Ma", "(Lcom/oplus/aiunit/vision/vz2;)V", "", "Lcom/oplus/aiunit/vision/up9;", "newList", "La", "(Ljava/util/List;)V", "Lcom/heytap/health/cardiovascular/bean/BottomUIState;", "Ka", "(Lcom/heytap/health/cardiovascular/bean/BottomUIState;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "enableCardTransition", "()Z", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", Constants.JS_ACTION_ON_RESUME, "Lcom/heytap/health/cardiovascular/viewmodel/CardiovascularRecordsViewModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "Aa", "()Lcom/heytap/health/cardiovascular/viewmodel/CardiovascularRecordsViewModel;", "viewModel", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "j", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "pageLayout", "Landroidx/recyclerview/widget/RecyclerView;", "k", "Landroidx/recyclerview/widget/RecyclerView;", "dataListView", "Lcom/coui/appcompat/button/COUIButton;", CmcdData.STREAM_TYPE_LIVE, "Lcom/coui/appcompat/button/COUIButton;", "btnPrepare", "Lcom/heytap/health/cardiovascular/adapter/CardiovascularItemAdapter;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/cardiovascular/adapter/CardiovascularItemAdapter;", "xa", "()Lcom/heytap/health/cardiovascular/adapter/CardiovascularItemAdapter;", "setAdapter", "(Lcom/heytap/health/cardiovascular/adapter/CardiovascularItemAdapter;)V", "adapter", "n", "Lcom/heytap/health/cardiovascular/bean/BottomUIState;", "getMBottomUIState", "()Lcom/heytap/health/cardiovascular/bean/BottomUIState;", "setMBottomUIState", "mBottomUIState", "o", "Z", "za", "Ja", "(Z)V", "noMoreData", "", TtmlNode.TAG_P, "I", "ya", "()I", "Ia", "(I)V", "mLastVisibleItem", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardiovascularRecordsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardiovascularRecordsActivity.kt\ncom/heytap/health/cardiovascular/ui/CardiovascularRecordsActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,384:1\n70#2,11:385\n256#3,2:396\n*S KotlinDebug\n*F\n+ 1 CardiovascularRecordsActivity.kt\ncom/heytap/health/cardiovascular/ui/CardiovascularRecordsActivity\n*L\n62#1:385,11\n310#1:396,2\n*E\n"})
/* loaded from: classes8.dex */
public final class CardiovascularRecordsActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel;

    /* renamed from: j, reason: from kotlin metadata */
    public DevicePageLayout pageLayout;

    /* renamed from: k, reason: from kotlin metadata */
    public RecyclerView dataListView;

    /* renamed from: l, reason: from kotlin metadata */
    public COUIButton btnPrepare;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public CardiovascularItemAdapter adapter;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public BottomUIState mBottomUIState = BottomUIState.None;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean noMoreData;

    /* renamed from: p, reason: from kotlin metadata */
    public int mLastVisibleItem;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.cardiovascular.ui.CardiovascularRecordsActivity$onResume$1", f = "CardiovascularRecordsActivity.kt", i = {}, l = {372, 378}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCardiovascularRecordsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardiovascularRecordsActivity.kt\ncom/heytap/health/cardiovascular/ui/CardiovascularRecordsActivity$onResume$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,384:1\n254#2:385\n*S KotlinDebug\n*F\n+ 1 CardiovascularRecordsActivity.kt\ncom/heytap/health/cardiovascular/ui/CardiovascularRecordsActivity$onResume$1\n*L\n370#1:385\n*E\n"})
    /* renamed from: com.heytap.health.cardiovascular.ui.CardiovascularRecordsActivity$onResume$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CardiovascularRecordsActivity.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
        
            if (r5 == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0076, code lost:
        
            if (r5 != r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (CardiovascularRecordsActivity.this.btnPrepare == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnPrepare");
                }
                COUIButton cOUIButton = CardiovascularRecordsActivity.this.btnPrepare;
                if (cOUIButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnPrepare");
                    cOUIButton = null;
                }
                if (cOUIButton.getVisibility() == 0) {
                    CardiovascularRecordsViewModel cardiovascularRecordsViewModelAa = CardiovascularRecordsActivity.this.Aa();
                    this.label = 1;
                    obj = cardiovascularRecordsViewModelAa.u(this);
                } else {
                    CardiovascularRecordsViewModel cardiovascularRecordsViewModelAa2 = CardiovascularRecordsActivity.this.Aa();
                    this.label = 2;
                    obj = cardiovascularRecordsViewModelAa2.t(this);
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                CardiovascularItemAdapter adapter = CardiovascularRecordsActivity.this.getAdapter();
                if (adapter != null) {
                    adapter.y(new eng(zBooleanValue));
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            BottomUIState bottomUIState = (BottomUIState) obj;
            f2b.n("CardiovascularRecordsActivity onResume() prepareState= " + bottomUIState);
            CardiovascularRecordsActivity.this.Ka(bottomUIState);
            CardiovascularRecordsViewModel cardiovascularRecordsViewModelAa22 = CardiovascularRecordsActivity.this.Aa();
            this.label = 2;
            obj = cardiovascularRecordsViewModelAa22.t(this);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public CardiovascularRecordsActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(CardiovascularRecordsViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.cardiovascular.ui.CardiovascularRecordsActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.cardiovascular.ui.CardiovascularRecordsActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.cardiovascular.ui.CardiovascularRecordsActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = function0;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    public static final Unit Ca(CardiovascularRecordsActivity cardiovascularRecordsActivity, int i, up9 up9Var, View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (up9Var instanceof tbf) {
            f2b.b("CardiovascularRecordsActivity click QuicklyCheckupItemModel=" + up9Var);
            tbf tbfVar = (tbf) up9Var;
            Integer version = tbfVar.getRecordData().getVersion();
            if (version != null && version.intValue() == 2) {
                QuicklyCheckupDetailActivity.INSTANCE.a(cardiovascularRecordsActivity, tbfVar.getRecordData());
            } else if (version != null && version.intValue() == 3) {
                QuicklyCheckupDetailV2Activity.INSTANCE.a(cardiovascularRecordsActivity, tbfVar.getRecordData());
            }
            u03.a.P(i + 1, String.valueOf(itemView.getContentDescription()));
        }
        return Unit.INSTANCE;
    }

    private final void Da() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new CardiovascularRecordsActivity$initData$1(this, null), 3, null);
    }

    public static final boolean Ea(CardiovascularRecordsActivity cardiovascularRecordsActivity, DevicePageLayout devicePageLayout) {
        DevicePageLayout devicePageLayout2 = cardiovascularRecordsActivity.pageLayout;
        if (devicePageLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageLayout");
            devicePageLayout2 = null;
        }
        devicePageLayout2.setCurrentPageType(DevicePageType.LOADING);
        cardiovascularRecordsActivity.Da();
        return false;
    }

    public static final void Fa(final CardiovascularRecordsActivity cardiovascularRecordsActivity, View view) throws Resources.NotFoundException {
        if (!cardiovascularRecordsActivity.Aa().B()) {
            HealthAlertDialogBuilder healthAlertDialogBuilder = new HealthAlertDialogBuilder(cardiovascularRecordsActivity);
            healthAlertDialogBuilder.setTitle(R$string.health_cardiovascular_watch_uninstalled_title_text);
            healthAlertDialogBuilder.setMessage(R$string.health_cardiovascular_watch_uninstalled_content_text);
            healthAlertDialogBuilder.setNegativeButton(cardiovascularRecordsActivity.getString(com.heytap.health.health_base.R$string.health_base_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.tz2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    CardiovascularRecordsActivity.Ga(dialogInterface, i);
                }
            });
            healthAlertDialogBuilder.setCancelable(false);
            healthAlertDialogBuilder.show();
            return;
        }
        BottomUIState bottomUIState = cardiovascularRecordsActivity.mBottomUIState;
        if (bottomUIState == BottomUIState.Prepare) {
            Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.uz2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CardiovascularRecordsActivity.Ha(this.i);
                }
            };
            CardiovascularUtil cardiovascularUtil = CardiovascularUtil.a;
            if (cardiovascularUtil.e()) {
                function0.invoke();
                return;
            } else if (Intrinsics.areEqual(cardiovascularUtil.c(), Boolean.TRUE)) {
                function0.invoke();
                return;
            } else {
                iin.e(cardiovascularRecordsActivity.getString(R$string.health_cardiovascular_update_tip_watch_version));
                return;
            }
        }
        if (bottomUIState == BottomUIState.Measure) {
            UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
            if (userDeviceInfoH == null || !userDeviceInfoH.isConnect()) {
                iin.e(cardiovascularRecordsActivity.getString(com.heytap.health.devicemanager.api.R$string.devicemanager_toast_disconnect));
            } else {
                CardiovascularUtil.a.m();
                iin.e(cardiovascularRecordsActivity.getString(R$string.health_cardiovascular_prepare_done_send_measure_toast));
            }
            u03.a.D();
        }
    }

    public static final void Ga(DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    public static final Unit Ha(CardiovascularRecordsActivity cardiovascularRecordsActivity) {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null || !userDeviceInfoH.isConnect()) {
            iin.e(cardiovascularRecordsActivity.getString(com.heytap.health.devicemanager.api.R$string.devicemanager_toast_disconnect));
        } else {
            u1.c().a("/cardiovascular/CardiovascularPrepareActivity").navigation(cardiovascularRecordsActivity);
        }
        u03.a.J();
        return Unit.INSTANCE;
    }

    private final void initView() {
        View viewFindViewById = findViewById(R$id.toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUIToolbar cOUIToolbar = (COUIToolbar) viewFindViewById;
        cOUIToolbar.setTitle(getString(R$string.health_cardiovascular_60s_title));
        initToolbar(this, cOUIToolbar, true);
        View viewFindViewById2 = findViewById(R$id.page_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        DevicePageLayout devicePageLayout = (DevicePageLayout) viewFindViewById2;
        this.pageLayout = devicePageLayout;
        RecyclerView recyclerView = null;
        if (devicePageLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageLayout");
            devicePageLayout = null;
        }
        devicePageLayout.setOnRetryListener(new hgd() { // from class: com.oplus.aiunit.vision.qz2
            @Override // com.oplus.aiunit.vision.hgd
            public final boolean e3(DevicePageLayout devicePageLayout2) {
                return CardiovascularRecordsActivity.Ea(this.i, devicePageLayout2);
            }
        });
        View viewFindViewById3 = findViewById(R$id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.dataListView = (RecyclerView) viewFindViewById3;
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 1, false);
        RecyclerView recyclerView2 = this.dataListView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataListView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView3 = this.dataListView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataListView");
            recyclerView3 = null;
        }
        recyclerView3.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.heytap.health.cardiovascular.ui.CardiovascularRecordsActivity.initView.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView4, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView4, "recyclerView");
                super.onScrolled(recyclerView4, dx, dy);
                int itemCount = linearLayoutManager.getItemCount();
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                f2b.o("CardiovascularRecordsActivity", "onScrolled, totalItemCount=" + itemCount + ", lastVisibleItem=" + iFindLastVisibleItemPosition + ", mLastVisibleItem=" + this.getMLastVisibleItem());
                if (iFindLastVisibleItemPosition < itemCount - 1 || iFindLastVisibleItemPosition <= this.getMLastVisibleItem()) {
                    return;
                }
                this.Ia(iFindLastVisibleItemPosition);
                f2b.o("CardiovascularRecordsActivity", "onScrolled, scroll to bottom, load more data noMoreData=" + this.getNoMoreData());
                if (this.getNoMoreData()) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new CardiovascularRecordsActivity$initView$2$onScrolled$1(this, null), 3, null);
            }
        });
        View viewFindViewById4 = findViewById(R$id.btn_prepare);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        COUIButton cOUIButton = (COUIButton) viewFindViewById4;
        this.btnPrepare = cOUIButton;
        if (cOUIButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPrepare");
            cOUIButton = null;
        }
        cOUIButton.setDrawableColor(Color.parseColor("#0066FF"));
        COUIButton cOUIButton2 = this.btnPrepare;
        if (cOUIButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPrepare");
            cOUIButton2 = null;
        }
        cOUIButton2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rz2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                CardiovascularRecordsActivity.Fa(this.i, view);
            }
        });
        CommonScrollTopLineView commonScrollTopLineView = (CommonScrollTopLineView) findViewById(R$id.top_divider_line);
        RecyclerView recyclerView4 = this.dataListView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataListView");
        } else {
            recyclerView = recyclerView4;
        }
        commonScrollTopLineView.n(this, recyclerView);
    }

    public final CardiovascularRecordsViewModel Aa() {
        return (CardiovascularRecordsViewModel) this.viewModel.getValue();
    }

    public final void Ba() {
        CardiovascularItemAdapter cardiovascularItemAdapter = new CardiovascularItemAdapter(new ArrayList());
        this.adapter = cardiovascularItemAdapter;
        Intrinsics.checkNotNull(cardiovascularItemAdapter);
        cardiovascularItemAdapter.x(new Function3() { // from class: com.oplus.aiunit.vision.sz2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CardiovascularRecordsActivity.Ca(this.i, ((Integer) obj).intValue(), (up9) obj2, (View) obj3);
            }
        });
        RecyclerView recyclerView = this.dataListView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataListView");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.adapter);
    }

    public final void Ia(int i) {
        this.mLastVisibleItem = i;
    }

    public final void Ja(boolean z) {
        this.noMoreData = z;
    }

    public final void Ka(BottomUIState state) {
        this.mBottomUIState = state;
        BottomUIState bottomUIState = BottomUIState.None;
        COUIButton cOUIButton = null;
        if (state != bottomUIState) {
            RecyclerView recyclerView = this.dataListView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataListView");
                recyclerView = null;
            }
            recyclerView.setClipToPadding(false);
            RecyclerView recyclerView2 = this.dataListView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataListView");
                recyclerView2 = null;
            }
            recyclerView2.setPaddingRelative(0, 0, 0, bc6.a(this, 130.0f));
        } else {
            RecyclerView recyclerView3 = this.dataListView;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataListView");
                recyclerView3 = null;
            }
            recyclerView3.setClipToPadding(true);
            RecyclerView recyclerView4 = this.dataListView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataListView");
                recyclerView4 = null;
            }
            recyclerView4.setPaddingRelative(0, 0, 0, 0);
        }
        if (state == BottomUIState.Prepare) {
            COUIButton cOUIButton2 = this.btnPrepare;
            if (cOUIButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnPrepare");
                cOUIButton2 = null;
            }
            cOUIButton2.setText(R$string.health_cardiovascular_prepare_go_to_prepare);
        } else if (state == BottomUIState.Measure) {
            COUIButton cOUIButton3 = this.btnPrepare;
            if (cOUIButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnPrepare");
                cOUIButton3 = null;
            }
            cOUIButton3.setText(R$string.health_cardiovascular_prepare_done_send_measure_cmd);
        }
        COUIButton cOUIButton4 = this.btnPrepare;
        if (cOUIButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPrepare");
        } else {
            cOUIButton = cOUIButton4;
        }
        cOUIButton.setVisibility(state != bottomUIState ? 0 : 8);
    }

    public final void La(List<? extends up9> newList) {
        CardiovascularItemAdapter cardiovascularItemAdapter = this.adapter;
        if (cardiovascularItemAdapter != null) {
            cardiovascularItemAdapter.v().clear();
            cardiovascularItemAdapter.v().addAll(newList);
            cardiovascularItemAdapter.notifyDataSetChanged();
        }
    }

    public final void Ma(vz2 state) {
        f2b.n("CardiovascularRecordsActivity updateUIState() state=" + state);
        DevicePageLayout devicePageLayout = this.pageLayout;
        if (devicePageLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageLayout");
            devicePageLayout = null;
        }
        devicePageLayout.setCurrentPageType(DevicePageType.NORMAL);
        invalidateOptionsMenu();
        if (state instanceof vz2.b) {
            u03.a.Z();
        } else if (!(state instanceof vz2.a)) {
            return;
        } else {
            u03.a.T();
        }
        La(state.b());
        Ka(state.getBottomUIState());
    }

    @Override // com.oplus.aiunit.vision.y31
    public boolean enableCardTransition() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_cardiovascular_activity_records);
        f2b.n("CardiovascularRecordsActivity onCreate() ");
        initView();
        Ba();
        Da();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        f2b.n("CardiovascularRecordsActivity onCreateOptionsMenu() ");
        getMenuInflater().inflate(R$menu.health_cardiovascular_menu_icon_records, menu);
        int i = R$id.health_cardiovascular_menu_list_information;
        bc6.b(menu.findItem(i), R$drawable.lib_base_menu_information_xiaomi);
        menu.findItem(i).setVisible(Aa().getShowMenu());
        f2b.n("CardiovascularRecordsActivity isShowMenu = " + Aa().getShowMenu());
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == R$id.health_cardiovascular_menu_list_information) {
            if (Aa().x() || lo4.managerApi.h() == null) {
                u1.c().a("/cardiovascular/QuicklyCheckupDescriptionV2Activity").navigation(this);
            } else {
                u1.c().a("/cardiovascular/QuicklyCheckupDescriptionActivity").navigation(this);
            }
            if (Aa().C()) {
                u03.a.N();
            } else {
                u03.a.L();
            }
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    @Nullable
    /* renamed from: xa, reason: from getter */
    public final CardiovascularItemAdapter getAdapter() {
        return this.adapter;
    }

    /* renamed from: ya, reason: from getter */
    public final int getMLastVisibleItem() {
        return this.mLastVisibleItem;
    }

    /* renamed from: za, reason: from getter */
    public final boolean getNoMoreData() {
        return this.noMoreData;
    }
}
