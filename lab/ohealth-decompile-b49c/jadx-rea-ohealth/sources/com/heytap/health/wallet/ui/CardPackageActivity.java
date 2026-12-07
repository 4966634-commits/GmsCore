package com.heytap.health.wallet.ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.wallet.NfcBaseActivity;
import com.heytap.health.wallet.R$layout;
import com.heytap.health.wallet.entrance.vmodel.CardPackageViewModel;
import com.heytap.health.wallet.entrance.vmodel.DevInfoState;
import com.heytap.health.wallet.ui.CardPackageActivity;
import com.heytap.health.wallet.ui.adapter.CardPackageAdapter;
import com.oplus.aiunit.vision.cmo;
import com.oplus.aiunit.vision.cpc;
import com.oplus.aiunit.vision.dso;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.sw2;
import com.oplus.aiunit.vision.tw2;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xw2;
import com.oplus.aiunit.vision.y1b;
import com.oppo.lib.common.R;
import com.platform.account.webview.constant.Constants;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/main/cardPackageList")
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0001VB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0019\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b#\u0010\"J!\u0010'\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\"\u0010@\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\t\"\u0004\b?\u0010\u0016R$\u0010H\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010L\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010=\u001a\u0004\bJ\u0010\t\"\u0004\bK\u0010\u0016R\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006W"}, d2 = {"Lcom/heytap/health/wallet/ui/CardPackageActivity;", "Lcom/heytap/health/wallet/NfcBaseActivity;", "Lcom/oplus/aiunit/vision/tw2;", "<init>", "()V", "", "za", "", "va", "()Z", "Da", "Ba", "ua", "initView", "wa", "initToolbar", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "show", "Ga", "(Z)V", "R", "onBackPressed", "onDestroy", "onStop", Constants.JS_ACTION_ON_RESUME, "", "oa", "()I", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "onPrepareOptionsMenu", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "Lcom/oplus/aiunit/vision/sw2;", "j", "Lcom/oplus/aiunit/vision/sw2;", "mPresenter", "Landroidx/recyclerview/widget/RecyclerView;", "k", "Landroidx/recyclerview/widget/RecyclerView;", "rvCardPackageList", "Landroidx/recyclerview/widget/LinearLayoutManager;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "mErrorView", "n", "Landroid/view/Menu;", "mMenu", "o", "Z", "getShowSettingMenu", "setShowSettingMenu", "showSettingMenu", "", TtmlNode.TAG_P, "Ljava/lang/String;", "getCurrentMac", "()Ljava/lang/String;", "Fa", "(Ljava/lang/String;)V", "currentMac", "q", "Aa", "Ea", "isConnected", "Lcom/heytap/health/wallet/entrance/vmodel/CardPackageViewModel;", "r", "Lcom/heytap/health/wallet/entrance/vmodel/CardPackageViewModel;", "cardPackageVM", "Lcom/heytap/health/wallet/ui/adapter/CardPackageAdapter;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/wallet/ui/adapter/CardPackageAdapter;", "mAdapter", "t", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CardPackageActivity extends NfcBaseActivity implements tw2 {

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public sw2 mPresenter;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public RecyclerView rvCardPackageList;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public LinearLayoutManager linearLayoutManager;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public DevicePageLayout mErrorView;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Menu mMenu;

    /* renamed from: p, reason: from kotlin metadata */
    @Autowired
    @Nullable
    public String currentMac;

    /* renamed from: q, reason: from kotlin metadata */
    @Autowired
    public boolean isConnected;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public CardPackageViewModel cardPackageVM;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean showSettingMenu = true;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public CardPackageAdapter mAdapter = new CardPackageAdapter(this);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DevInfoState.values().length];
            try {
                iArr[DevInfoState.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DevInfoState.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DevInfoState.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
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

    private final void Ba() {
        CardPackageViewModel cardPackageViewModel = this.cardPackageVM;
        Intrinsics.checkNotNull(cardPackageViewModel);
        cardPackageViewModel.x().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.mw2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CardPackageActivity.Ca(this.i, (DevInfoState) obj);
            }
        }));
    }

    public static final Unit Ca(CardPackageActivity cardPackageActivity, DevInfoState devInfoState) {
        Intrinsics.checkNotNullParameter(devInfoState, "devInfoState");
        y1b.b("CardPkgAct", "devInfoState observed: " + devInfoState);
        int i = b.$EnumSwitchMapping$0[devInfoState.ordinal()];
        if (i == 1) {
            cardPackageActivity.pa();
            dso.c(cardPackageActivity, true);
        } else if (i == 2) {
            cardPackageActivity.pa();
            cardPackageActivity.Ga(false);
            sw2 sw2Var = cardPackageActivity.mPresenter;
            Intrinsics.checkNotNull(sw2Var);
            CardPackageViewModel cardPackageViewModel = cardPackageActivity.cardPackageVM;
            sw2Var.b(cardPackageViewModel != null ? cardPackageViewModel.getCardPkg() : null);
        } else if (i == 3) {
            sw2 sw2Var2 = cardPackageActivity.mPresenter;
            Intrinsics.checkNotNull(sw2Var2);
            sw2Var2.e();
        }
        return Unit.INSTANCE;
    }

    private final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(R.string.wallet_device_title);
        cOUIToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.nw2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CardPackageActivity.xa(this.i, view);
            }
        });
        initToolbar(this, cOUIToolbar, true);
    }

    private final void initView() {
        initToolbar();
        DevicePageLayout devicePageLayout = (DevicePageLayout) cmo.a(this, com.heytap.health.wallet.R$id.error_view);
        this.mErrorView = devicePageLayout;
        if (devicePageLayout != null) {
            devicePageLayout.setOnRetryListener(new hgd() { // from class: com.oplus.aiunit.vision.lw2
                @Override // com.oplus.aiunit.vision.hgd
                public final boolean e3(DevicePageLayout devicePageLayout2) {
                    return CardPackageActivity.ya(this.i, devicePageLayout2);
                }
            });
        }
        wa();
    }

    private final void ua() {
        this.mPresenter = new xw2(this);
    }

    public static final void xa(CardPackageActivity cardPackageActivity, View view) {
        DevicePageLayout devicePageLayout = cardPackageActivity.mErrorView;
        Intrinsics.checkNotNull(devicePageLayout);
        if (devicePageLayout.getCurrentPageType() != DevicePageType.LOADING) {
            cardPackageActivity.R();
        }
    }

    public static final boolean ya(CardPackageActivity cardPackageActivity, DevicePageLayout devicePageLayout) {
        if (!cardPackageActivity.va()) {
            return false;
        }
        CardPackageViewModel cardPackageViewModel = cardPackageActivity.cardPackageVM;
        Intrinsics.checkNotNull(cardPackageViewModel);
        cardPackageViewModel.A();
        CardPackageViewModel cardPackageViewModel2 = cardPackageActivity.cardPackageVM;
        Intrinsics.checkNotNull(cardPackageViewModel2);
        cardPackageViewModel2.w();
        return true;
    }

    private final void za() {
        this.cardPackageVM = (CardPackageViewModel) new ViewModelProvider(this).get(CardPackageViewModel.class);
        Da();
    }

    /* renamed from: Aa, reason: from getter */
    public final boolean getIsConnected() {
        return this.isConnected;
    }

    public final void Da() {
        Ba();
    }

    public final void Ea(boolean z) {
        this.isConnected = z;
    }

    public final void Fa(@Nullable String str) {
        this.currentMac = str;
    }

    public void Ga(boolean show) {
        if (show) {
            DevicePageLayout devicePageLayout = this.mErrorView;
            Intrinsics.checkNotNull(devicePageLayout);
            devicePageLayout.setCurrentPageType(DevicePageType.LOADING);
            DevicePageLayout devicePageLayout2 = this.mErrorView;
            Intrinsics.checkNotNull(devicePageLayout2);
            devicePageLayout2.setVisibility(0);
            return;
        }
        DevicePageLayout devicePageLayout3 = this.mErrorView;
        Intrinsics.checkNotNull(devicePageLayout3);
        devicePageLayout3.setCurrentPageType(DevicePageType.NORMAL);
        DevicePageLayout devicePageLayout4 = this.mErrorView;
        Intrinsics.checkNotNull(devicePageLayout4);
        devicePageLayout4.setVisibility(8);
    }

    public void R() {
        finish();
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity
    public int oa() {
        return R$layout.activity_card_package;
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        pa();
        super.onBackPressed();
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        cpc.a().c(this);
        super.onCreate(savedInstanceState);
        u1.c().e(this);
        f2b.c("CardPkgAct", "onCreate isConnected = " + this.isConnected);
        f2b.c("CardPkgAct", "onCreate MAC = " + this.currentMac);
        ua();
        za();
        initView();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        this.mMenu = menu;
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        sw2 sw2Var = this.mPresenter;
        Intrinsics.checkNotNull(sw2Var);
        sw2Var.a();
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int keyCode, @Nullable KeyEvent event) {
        DevicePageLayout devicePageLayout = this.mErrorView;
        Intrinsics.checkNotNull(devicePageLayout);
        if (devicePageLayout.getCurrentPageType() == DevicePageType.LOADING) {
            return true;
        }
        return super.onKeyUp(keyCode, event);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(@Nullable Menu menu) {
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        sw2 sw2Var = this.mPresenter;
        Intrinsics.checkNotNull(sw2Var);
        sw2Var.d();
        if (va()) {
            l();
            CardPackageViewModel cardPackageViewModel = this.cardPackageVM;
            Intrinsics.checkNotNull(cardPackageViewModel);
            cardPackageViewModel.w();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        sw2 sw2Var = this.mPresenter;
        Intrinsics.checkNotNull(sw2Var);
        sw2Var.c();
    }

    public final boolean va() {
        if (lo4.managerApi.isCurrentConnected()) {
            return true;
        }
        this.showSettingMenu = false;
        DevicePageLayout devicePageLayout = this.mErrorView;
        Intrinsics.checkNotNull(devicePageLayout);
        devicePageLayout.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
        return false;
    }

    public final void wa() {
        this.rvCardPackageList = (RecyclerView) findViewById(com.heytap.health.wallet.R$id.rvCardPackageList);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.linearLayoutManager = linearLayoutManager;
        RecyclerView recyclerView = this.rvCardPackageList;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        sw2 sw2Var = this.mPresenter;
        Intrinsics.checkNotNull(sw2Var);
        sw2Var.f(this.mAdapter);
        RecyclerView recyclerView2 = this.rvCardPackageList;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.mAdapter);
        }
    }
}
