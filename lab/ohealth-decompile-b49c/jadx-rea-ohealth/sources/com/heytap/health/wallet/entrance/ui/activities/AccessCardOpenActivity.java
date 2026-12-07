package com.heytap.health.wallet.entrance.ui.activities;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.wallet.entrance.ui.activities.AccessCardOpenActivity;
import com.heytap.health.wallet.entrance.ui.fragment.DoorCardFailResultFragment;
import com.heytap.health.wallet.entrance.ui.fragment.DoorCardIdentiFragment;
import com.heytap.health.wallet.entrance.ui.fragment.DoorCardIssueFragment;
import com.heytap.health.wallet.entrance.vmodel.DoorIssueVm;
import com.heytap.health.wallet.model.response.PayCardInfo;
import com.heytap.health.wallet.repository.OperateCardRepositoryKt;
import com.heytap.health.wallet.ui.CardPackageActivity;
import com.oplus.aiunit.vision.CreateCardError;
import com.oplus.aiunit.vision.y1b;
import com.oppo.lib.common.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/entrance/suckCardEnc")
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"R\u001c\u0010&\u001a\n #*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u00100R\u001b\u00106\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b4\u00105R\u0016\u00109\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010)\u001a\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010D\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lcom/heytap/health/wallet/entrance/ui/activities/AccessCardOpenActivity;", "Lcom/heytap/health/wallet/entrance/ui/activities/EntranceBaseActivity;", "<init>", "()V", "", "initToolbar", "Ma", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "uid", "", "La", "(Ljava/lang/String;)Z", "ra", "", "oa", "()I", "Landroid/view/View;", "p0", "onClick", "(Landroid/view/View;)V", "sa", "onBackPressed", "Na", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "Ua", "(Lcom/heytap/health/base/base/BaseFragment;)V", "Lcom/heytap/health/wallet/model/response/PayCardInfo;", "payCardInfo", "Va", "(Lcom/heytap/health/wallet/model/response/PayCardInfo;)V", "kotlin.jvm.PlatformType", "j", "Ljava/lang/String;", "tag", "Lcom/heytap/health/wallet/entrance/ui/fragment/DoorCardIdentiFragment;", "k", "Lkotlin/Lazy;", "Ia", "()Lcom/heytap/health/wallet/entrance/ui/fragment/DoorCardIdentiFragment;", "doorCardIdentiFragment", "Lcom/heytap/health/wallet/entrance/ui/fragment/DoorCardIssueFragment;", CmcdData.STREAM_TYPE_LIVE, "Ja", "()Lcom/heytap/health/wallet/entrance/ui/fragment/DoorCardIssueFragment;", "doorCardIssueFragment", "Lcom/heytap/health/wallet/entrance/ui/fragment/DoorCardFailResultFragment;", CmcdData.OBJECT_TYPE_MANIFEST, "Ha", "()Lcom/heytap/health/wallet/entrance/ui/fragment/DoorCardFailResultFragment;", "doorCardFailResultFragment", "n", "Lcom/heytap/health/base/base/BaseFragment;", "activeFragment", "Lcom/heytap/health/wallet/entrance/vmodel/DoorIssueVm;", "o", "Ka", "()Lcom/heytap/health/wallet/entrance/vmodel/DoorIssueVm;", "doorIssueVm", TtmlNode.TAG_P, "Lcom/heytap/health/wallet/model/response/PayCardInfo;", "uidInfo", "q", "Z", "isIdentify", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccessCardOpenActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessCardOpenActivity.kt\ncom/heytap/health/wallet/entrance/ui/activities/AccessCardOpenActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n70#2,11:220\n774#3:231\n865#3,2:232\n1#4:234\n*S KotlinDebug\n*F\n+ 1 AccessCardOpenActivity.kt\ncom/heytap/health/wallet/entrance/ui/activities/AccessCardOpenActivity\n*L\n37#1:220,11\n116#1:231\n116#1:232,2\n*E\n"})
/* loaded from: classes10.dex */
public final class AccessCardOpenActivity extends EntranceBaseActivity {

    /* renamed from: j, reason: from kotlin metadata */
    public final String tag = AccessCardOpenActivity.class.getSimpleName();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy doorCardIdentiFragment = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AccessCardOpenActivity.Fa();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy doorCardIssueFragment = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.qk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AccessCardOpenActivity.Ga();
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy doorCardFailResultFragment = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AccessCardOpenActivity.Ea();
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public BaseFragment activeFragment = Ia();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy doorIssueVm;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public PayCardInfo uidInfo;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean isIdentify;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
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

    public AccessCardOpenActivity() {
        final Function0 function0 = null;
        this.doorIssueVm = new ViewModelLazy(Reflection.getOrCreateKotlinClass(DoorIssueVm.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.wallet.entrance.ui.activities.AccessCardOpenActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.wallet.entrance.ui.activities.AccessCardOpenActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.wallet.entrance.ui.activities.AccessCardOpenActivity$special$$inlined$viewModels$default$3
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

    public static final DoorCardFailResultFragment Ea() {
        return new DoorCardFailResultFragment();
    }

    public static final DoorCardIdentiFragment Fa() {
        return new DoorCardIdentiFragment();
    }

    public static final DoorCardIssueFragment Ga() {
        return new DoorCardIssueFragment();
    }

    private final void Ma() {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.id.fl_container;
        fragmentTransactionBeginTransaction.add(i, Ja(), "doorCardIssueFragment").hide(Ja());
        fragmentTransactionBeginTransaction.add(i, Ha(), "doorCardFailResultFragment").hide(Ha());
        fragmentTransactionBeginTransaction.add(i, Ia(), "doorCardIdentiFragment");
        this.isIdentify = true;
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public static final Unit Oa(AccessCardOpenActivity accessCardOpenActivity, PayCardInfo payCardInfo) {
        y1b.b(accessCardOpenActivity.tag, "initObserver: " + payCardInfo);
        accessCardOpenActivity.isIdentify = false;
        if ((payCardInfo != null ? payCardInfo.getUid() : null) != null) {
            if (accessCardOpenActivity.La(payCardInfo != null ? payCardInfo.getUid() : null)) {
                accessCardOpenActivity.Va(accessCardOpenActivity.uidInfo);
                return Unit.INSTANCE;
            }
            y1b.b(accessCardOpenActivity.tag, "openCard");
            accessCardOpenActivity.Ka().L();
            accessCardOpenActivity.Ua(accessCardOpenActivity.Ja());
        } else {
            accessCardOpenActivity.Ka().s();
            accessCardOpenActivity.Ua(accessCardOpenActivity.Ha());
        }
        return Unit.INSTANCE;
    }

    public static final Unit Pa(AccessCardOpenActivity accessCardOpenActivity, CreateCardError createCardError) {
        DoorCardFailResultFragment doorCardFailResultFragmentHa = accessCardOpenActivity.Ha();
        Intrinsics.checkNotNull(createCardError);
        doorCardFailResultFragmentHa.n0(createCardError);
        accessCardOpenActivity.Ua(accessCardOpenActivity.Ha());
        return Unit.INSTANCE;
    }

    public static final Unit Qa(AccessCardOpenActivity accessCardOpenActivity, Boolean bool) {
        y1b.b(accessCardOpenActivity.tag, "createCardResult = " + bool);
        if (bool.booleanValue()) {
            accessCardOpenActivity.mContext.startActivity(new Intent(accessCardOpenActivity.mContext, (Class<?>) CardPackageActivity.class));
            accessCardOpenActivity.finish();
        } else {
            accessCardOpenActivity.Ua(accessCardOpenActivity.Ha());
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ra(AccessCardOpenActivity accessCardOpenActivity, Boolean bool) {
        y1b.b(accessCardOpenActivity.tag, "identifyCardResult = " + bool);
        if (!bool.booleanValue()) {
            accessCardOpenActivity.Ka().s();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Sa(AccessCardOpenActivity accessCardOpenActivity, Boolean bool) {
        y1b.b(accessCardOpenActivity.tag, "cancelDetected = " + bool + ",isIdentify = " + accessCardOpenActivity.isIdentify);
        if (bool.booleanValue() && accessCardOpenActivity.isIdentify) {
            accessCardOpenActivity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final void Ta(AccessCardOpenActivity accessCardOpenActivity, View view) {
        y1b.b(accessCardOpenActivity.tag, "setNavigationOnClickListener");
        if (accessCardOpenActivity.isIdentify) {
            accessCardOpenActivity.Ka().s();
        }
        accessCardOpenActivity.finish();
    }

    public static final void Wa(PayCardInfo payCardInfo, AccessCardOpenActivity accessCardOpenActivity, DialogInterface dialogInterface, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("aid", payCardInfo != null ? payCardInfo.getUid() : null);
        bundle.putString("CARD_TYPE", payCardInfo != null ? payCardInfo.getCardStatus() : null);
        bundle.putString("cardName", payCardInfo != null ? payCardInfo.getCardName() : null);
        bundle.putString("KEY_ACTION", "key_add");
        Intent intent = new Intent(accessCardOpenActivity, (Class<?>) CardDetailActivity.class);
        intent.putExtras(bundle);
        accessCardOpenActivity.startActivity(intent);
        accessCardOpenActivity.finish();
    }

    private final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle("");
        }
        initToolbar(this, cOUIToolbar, true);
        cOUIToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AccessCardOpenActivity.Ta(this.i, view);
            }
        });
    }

    public final DoorCardFailResultFragment Ha() {
        return (DoorCardFailResultFragment) this.doorCardFailResultFragment.getValue();
    }

    public final DoorCardIdentiFragment Ia() {
        return (DoorCardIdentiFragment) this.doorCardIdentiFragment.getValue();
    }

    public final DoorCardIssueFragment Ja() {
        return (DoorCardIssueFragment) this.doorCardIssueFragment.getValue();
    }

    public final DoorIssueVm Ka() {
        return (DoorIssueVm) this.doorIssueVm.getValue();
    }

    public final boolean La(@Nullable String uid) {
        ArrayList arrayList;
        if (uid == null) {
            return false;
        }
        y1b.b(this.tag, "innerAccessCardList: " + OperateCardRepositoryKt.e());
        List<PayCardInfo> listE = OperateCardRepositoryKt.e();
        Object obj = null;
        if (listE != null) {
            arrayList = new ArrayList();
            for (Object obj2 : listE) {
                if (Intrinsics.areEqual(((PayCardInfo) obj2).getUid(), uid)) {
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = null;
        }
        boolean z = arrayList != null ? !arrayList.isEmpty() : false;
        if (z) {
            Iterator<T> it = OperateCardRepositoryKt.e().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((PayCardInfo) next).getUid(), uid)) {
                    obj = next;
                    break;
                }
            }
            this.uidInfo = (PayCardInfo) obj;
        }
        return z;
    }

    public final void Na() {
        Ka().E().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.kk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AccessCardOpenActivity.Oa(this.i, (PayCardInfo) obj);
            }
        }));
        Ka().z().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.lk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AccessCardOpenActivity.Pa(this.i, (CreateCardError) obj);
            }
        }));
        Ka().A().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.mk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AccessCardOpenActivity.Qa(this.i, (Boolean) obj);
            }
        }));
        Ka().D().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.nk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AccessCardOpenActivity.Ra(this.i, (Boolean) obj);
            }
        }));
        Ka().y().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.ok
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AccessCardOpenActivity.Sa(this.i, (Boolean) obj);
            }
        }));
    }

    public final void Ua(BaseFragment fragment) {
        if (Intrinsics.areEqual(fragment, this.activeFragment)) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (fragment.isAdded()) {
            fragmentTransactionBeginTransaction.hide(this.activeFragment).show(fragment);
        } else {
            fragmentTransactionBeginTransaction.hide(this.activeFragment).add(R.id.fl_container, fragment);
        }
        fragmentTransactionBeginTransaction.commit();
        this.activeFragment = fragment;
        this.isIdentify = Intrinsics.areEqual(Ia(), fragment);
    }

    public final void Va(final PayCardInfo payCardInfo) {
        new COUIAlertDialogBuilder(this).setTitle(getString(R.string.entrance_uid_repeat_title)).setCancelable(false).setPositiveButton(getString(R.string.wallet_check), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.tk
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AccessCardOpenActivity.Wa(payCardInfo, this, dialogInterface, i);
            }
        }).show();
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity, com.heytap.health.wallet.NfcBaseActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity
    public int oa() {
        return R.layout.activity_access_card_create;
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        y1b.b(this.tag, "onBackPressed");
        super.onBackPressed();
        Ka().s();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View p0) {
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity, com.heytap.health.wallet.NfcBaseActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Ma();
        initToolbar();
        Na();
        Ka().H();
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity
    public void ra() {
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity
    public void sa() {
    }
}
