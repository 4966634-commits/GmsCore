package com.heytap.health.wallet.entrance.ui.activities;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.wallet.entrance.ui.activities.CardDetailActivity;
import com.heytap.health.wallet.entrance.vmodel.CardPackageViewModel;
import com.heytap.health.wallet.entrance.vmodel.DevInfoState;
import com.heytap.health.wallet.entrance.vmodel.DoorIssueVm;
import com.heytap.health.wallet.ui.CardPackageActivity;
import com.oplus.aiunit.vision.chd;
import com.oplus.aiunit.vision.dso;
import com.oplus.aiunit.vision.i96;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jin;
import com.oplus.aiunit.vision.y1b;
import com.oppo.lib.common.R;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/entrance/detail")
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0004H\u0014¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0003R\u001c\u0010+\u001a\n (*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b.\u0010*R\u0018\u00101\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b0\u0010*R\u0018\u00103\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b2\u0010*R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010C\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010:R\u001b\u0010I\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010F\u001a\u0004\bL\u0010MR\u0018\u0010Q\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010PR\u0018\u0010S\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010*R\u0016\u0010V\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006W"}, d2 = {"Lcom/heytap/health/wallet/entrance/ui/activities/CardDetailActivity;", "Lcom/heytap/health/wallet/entrance/ui/activities/EntranceBaseActivity;", "<init>", "()V", "", "Xa", "Pa", "bb", "Oa", "", "isEditSuc", "Wa", "(Z)V", "Ya", "Ja", "Ha", "", TypedValues.Custom.S_STRING, "Va", "(Ljava/lang/String;)Z", "ra", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "onPrepareOptionsMenu", "openOptionsMenu", "", "oa", "()I", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "sa", "onBackPressed", "kotlin.jvm.PlatformType", "j", "Ljava/lang/String;", "tag", "k", "cardName", CmcdData.STREAM_TYPE_LIVE, "aid", CmcdData.OBJECT_TYPE_MANIFEST, "appCode", "n", "openAction", "Landroid/widget/RelativeLayout;", "o", "Landroid/widget/RelativeLayout;", "layCardName", "Landroid/widget/TextView;", TtmlNode.TAG_P, "Landroid/widget/TextView;", "tvCardName", "q", "Landroid/view/Menu;", "Lcom/coui/appcompat/button/COUIButton;", "r", "Lcom/coui/appcompat/button/COUIButton;", "finishBtn", CmcdData.STREAMING_FORMAT_SS, "tvChangeCardName", "Lcom/heytap/health/wallet/entrance/vmodel/DoorIssueVm;", "t", "Lkotlin/Lazy;", "Na", "()Lcom/heytap/health/wallet/entrance/vmodel/DoorIssueVm;", "doorIssueVm", "Lcom/heytap/health/wallet/entrance/vmodel/CardPackageViewModel;", "u", "Ma", "()Lcom/heytap/health/wallet/entrance/vmodel/CardPackageViewModel;", "cardPackageVM", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "toolbar", "w", "editCardName", "x", "Z", "showToolbar", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardDetailActivity.kt\ncom/heytap/health/wallet/entrance/ui/activities/CardDetailActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,350:1\n70#2,11:351\n70#2,11:362\n106#3:373\n78#3,22:374\n*S KotlinDebug\n*F\n+ 1 CardDetailActivity.kt\ncom/heytap/health/wallet/entrance/ui/activities/CardDetailActivity\n*L\n58#1:351,11\n60#1:362,11\n334#1:373\n334#1:374,22\n*E\n"})
/* loaded from: classes10.dex */
public final class CardDetailActivity extends EntranceBaseActivity {

    /* renamed from: j, reason: from kotlin metadata */
    public final String tag = CardDetailActivity.class.getSimpleName();

    /* renamed from: k, reason: from kotlin metadata */
    @Autowired(name = "cardName")
    @JvmField
    @Nullable
    public String cardName;

    /* renamed from: l, reason: from kotlin metadata */
    @Autowired(name = "aid")
    @JvmField
    @Nullable
    public String aid;

    /* renamed from: m, reason: from kotlin metadata */
    @Autowired(name = "appCode")
    @JvmField
    @Nullable
    public String appCode;

    /* renamed from: n, reason: from kotlin metadata */
    @Autowired(name = "KEY_ACTION")
    @JvmField
    @Nullable
    public String openAction;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout layCardName;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public TextView tvCardName;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Menu menu;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public COUIButton finishBtn;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public TextView tvChangeCardName;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy doorIssueVm;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy cardPackageVM;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public COUIToolbar toolbar;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public String editCardName;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean showToolbar;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/wallet/entrance/ui/activities/CardDetailActivity$a", "Lcom/oplus/aiunit/vision/chd;", "", "cardName", "", "b", "(Ljava/lang/String;)V", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements chd<String> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.chd
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(String cardName) {
            if (CardDetailActivity.this.Va(cardName)) {
                jin.f(CardDetailActivity.this).n(CardDetailActivity.this, R.string.entrance_card_name_blank);
            } else {
                if (TextUtils.isEmpty(cardName) || !dso.a()) {
                    return;
                }
                CardDetailActivity.this.Na().w(CardDetailActivity.this.aid, cardName);
                CardDetailActivity.this.editCardName = cardName;
            }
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

    public CardDetailActivity() {
        final Function0 function0 = null;
        this.doorIssueVm = new ViewModelLazy(Reflection.getOrCreateKotlinClass(DoorIssueVm.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.wallet.entrance.ui.activities.CardDetailActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.wallet.entrance.ui.activities.CardDetailActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.wallet.entrance.ui.activities.CardDetailActivity$special$$inlined$viewModels$default$3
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
        this.cardPackageVM = new ViewModelLazy(Reflection.getOrCreateKotlinClass(CardPackageViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.wallet.entrance.ui.activities.CardDetailActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.wallet.entrance.ui.activities.CardDetailActivity$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.wallet.entrance.ui.activities.CardDetailActivity$special$$inlined$viewModels$default$6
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

    public static final void Ia(DialogInterface dialogInterface, int i) {
    }

    public static final void Ka(CardDetailActivity cardDetailActivity, View view) throws Resources.NotFoundException {
        cardDetailActivity.Ha();
    }

    public static final void La(CardDetailActivity cardDetailActivity, View view) {
        cardDetailActivity.bb();
    }

    private final CardPackageViewModel Ma() {
        return (CardPackageViewModel) this.cardPackageVM.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DoorIssueVm Na() {
        return (DoorIssueVm) this.doorIssueVm.getValue();
    }

    private final void Oa() {
        try {
            this.appCode = getIntent().getStringExtra("appCode");
            this.aid = getIntent().getStringExtra("aid");
            this.cardName = getIntent().getStringExtra("cardName");
            this.openAction = getIntent().getStringExtra("KEY_ACTION");
            y1b.b(this.tag, "initData aid =  " + this.aid + " , appCode = " + this.appCode + " ,cardName = " + this.cardName);
        } catch (Exception e) {
            y1b.c(this.tag, "initData, intent handle exception: " + e.getMessage());
        }
        Wa(false);
    }

    private final void Pa() {
        Na().K().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.gu2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CardDetailActivity.Qa(this.i, (Boolean) obj);
            }
        }));
        Na().I().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.hu2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CardDetailActivity.Ra(this.i, (Boolean) obj);
            }
        }));
        Na().B().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.iu2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CardDetailActivity.Sa(this.i, (Boolean) obj);
            }
        }));
        Na().C().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.ju2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CardDetailActivity.Ta(this.i, (Boolean) obj);
            }
        }));
        Ma().x().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.ku2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CardDetailActivity.Ua(this.i, (DevInfoState) obj);
            }
        }));
    }

    public static final Unit Qa(CardDetailActivity cardDetailActivity, Boolean bool) {
        if (bool.booleanValue()) {
            cardDetailActivity.qa(R.string.entering_deleting);
        } else {
            cardDetailActivity.pa();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ra(CardDetailActivity cardDetailActivity, Boolean bool) {
        if (bool.booleanValue()) {
            cardDetailActivity.qa(R.string.entering_editing);
        } else {
            cardDetailActivity.pa();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Sa(CardDetailActivity cardDetailActivity, Boolean bool) {
        y1b.b(cardDetailActivity.tag, "doorIssueVm.deleteCardResult =  " + bool);
        if (bool.booleanValue()) {
            cardDetailActivity.bb();
        } else {
            jin.f(cardDetailActivity).o(cardDetailActivity, jf8.b().getString(R.string.entrance_delete_fail));
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ta(CardDetailActivity cardDetailActivity, Boolean bool) {
        y1b.b(cardDetailActivity.tag, "doorIssueVm.editCardResult =  " + bool);
        if (bool.booleanValue()) {
            cardDetailActivity.Wa(true);
        } else {
            jin.f(cardDetailActivity).o(cardDetailActivity, jf8.b().getString(R.string.entrance_edit_fail));
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ua(CardDetailActivity cardDetailActivity, DevInfoState devInfoState) {
        Intrinsics.checkNotNullParameter(devInfoState, "devInfoState");
        y1b.b("TAG", "devInfoState observed: " + devInfoState);
        cardDetailActivity.pa();
        if (devInfoState == DevInfoState.DISABLED) {
            dso.c(cardDetailActivity, false);
        } else {
            String str = cardDetailActivity.aid;
            if (str == null || str.length() == 0) {
                jin.f(cardDetailActivity).n(cardDetailActivity, R.string.entrance_delete_fail);
                return Unit.INSTANCE;
            }
            cardDetailActivity.Na().v(cardDetailActivity.aid);
        }
        return Unit.INSTANCE;
    }

    public static final void Za(DialogInterface dialogInterface, int i) {
    }

    public static final void ab(CardDetailActivity cardDetailActivity, DialogInterface dialogInterface, int i) {
        cardDetailActivity.Ja();
    }

    public final void Ha() throws Resources.NotFoundException {
        String str = this.tag;
        TextView textView = this.tvChangeCardName;
        y1b.c(str, "clickSetCardName tvChangeCardName =  " + ((Object) (textView != null ? textView.getText() : null)));
        TextView textView2 = this.tvChangeCardName;
        if (TextUtils.isEmpty(textView2 != null ? textView2.getText() : null)) {
            return;
        }
        String string = getResources().getString(R.string.entrance_card_detail_name);
        TextView textView3 = this.tvChangeCardName;
        i96.b(this, string, String.valueOf(textView3 != null ? textView3.getText() : null), getResources().getString(R.string.cancel), getResources().getString(R.string.card_show_save), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.nu2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CardDetailActivity.Ia(dialogInterface, i);
            }
        }, new a());
    }

    public final void Ja() {
        l();
        if (dso.a()) {
            Ma().y();
        } else {
            y1b.a("device not connected ");
            pa();
        }
    }

    public final boolean Va(String string) {
        if (string == null) {
            return true;
        }
        int length = string.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare((int) string.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return string.subSequence(i, length + 1).toString().length() == 0;
    }

    public final void Wa(boolean isEditSuc) {
        if (isEditSuc) {
            this.cardName = this.editCardName;
        }
        TextView textView = this.tvCardName;
        if (textView != null) {
            textView.setText(this.cardName);
        }
        TextView textView2 = this.tvChangeCardName;
        if (textView2 != null) {
            textView2.setText(this.cardName);
        }
        COUIToolbar cOUIToolbar = this.toolbar;
        Intrinsics.checkNotNull(cOUIToolbar);
        cOUIToolbar.setTitle(this.cardName);
        if (Intrinsics.areEqual("key_edit", this.openAction)) {
            this.showToolbar = true;
            COUIButton cOUIButton = this.finishBtn;
            Intrinsics.checkNotNull(cOUIButton);
            cOUIButton.setVisibility(8);
            return;
        }
        if (Intrinsics.areEqual("key_add", this.openAction)) {
            this.showToolbar = false;
            COUIButton cOUIButton2 = this.finishBtn;
            Intrinsics.checkNotNull(cOUIButton2);
            cOUIButton2.setVisibility(0);
        }
    }

    public final void Xa() {
        COUIToolbar cOUIToolbar = this.toolbar;
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle(this.cardName);
        }
        initToolbar(this, this.toolbar, true);
        if (!this.showToolbar) {
            COUIToolbar cOUIToolbar2 = this.toolbar;
            Intrinsics.checkNotNull(cOUIToolbar2);
            cOUIToolbar2.setVisibility(8);
        } else {
            COUIToolbar cOUIToolbar3 = this.toolbar;
            Intrinsics.checkNotNull(cOUIToolbar3);
            cOUIToolbar3.setVisibility(0);
            initToolbar(this, this.toolbar, true);
        }
    }

    public final void Ya() {
        new COUIAlertDialogBuilder(this).setTitle(R.string.delete_confirm).setCancelable(false).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.lu2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CardDetailActivity.Za(dialogInterface, i);
            }
        }).setPositiveButton(R.string.delete, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.mu2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CardDetailActivity.ab(this.i, dialogInterface, i);
            }
        }).show();
    }

    public final void bb() {
        this.mContext.startActivity(new Intent(this.mContext, (Class<?>) CardPackageActivity.class));
        finish();
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity, com.heytap.health.wallet.NfcBaseActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity
    public int oa() {
        return R.layout.layout_card_detail;
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        this.mContext.startActivity(new Intent(this.mContext, (Class<?>) CardPackageActivity.class));
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        this.menu = menu;
        getMenuInflater().inflate(R.menu.entrance_menu_single_right, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == R.id.actionDelete) {
            Ya();
        }
        if (item.getItemId() == R.id.actionTunning && dso.a()) {
            y1b.b(this.tag, "actionTunning aid =  " + this.aid + " , appCode = " + this.appCode + " ,cardName = " + this.cardName);
            Bundle bundle = new Bundle();
            bundle.putString("cardName", this.cardName);
            bundle.putString("aid", this.aid);
            bundle.putString("appCode", this.appCode);
            Intent intent = new Intent(this, (Class<?>) EntranceTunningParamActivity.class);
            intent.putExtras(bundle);
            startActivity(intent);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(@Nullable Menu menu) {
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void openOptionsMenu() {
        super.openOptionsMenu();
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity
    public void ra() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.lay_card_name);
        this.layCardName = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.eu2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Resources.NotFoundException {
                    CardDetailActivity.Ka(this.i, view);
                }
            });
        }
        this.tvCardName = (TextView) findViewById(R.id.tv_card_name);
        this.tvChangeCardName = (TextView) findViewById(R.id.tv_change_card_name);
        COUIButton cOUIButton = (COUIButton) findViewById(R.id.finishBtn);
        this.finishBtn = cOUIButton;
        if (cOUIButton != null) {
            cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fu2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CardDetailActivity.La(this.i, view);
                }
            });
        }
        this.toolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        Oa();
        Pa();
        Xa();
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity
    public void sa() {
    }
}
