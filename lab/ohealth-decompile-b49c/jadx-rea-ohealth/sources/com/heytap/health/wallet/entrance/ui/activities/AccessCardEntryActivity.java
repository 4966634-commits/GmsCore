package com.heytap.health.wallet.entrance.ui.activities;

import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.wallet.entrance.ui.activities.AccessCardEntryActivity;
import com.heytap.health.wallet.entrance.vmodel.CardPackageViewModel;
import com.heytap.health.wallet.entrance.vmodel.DevInfoState;
import com.heytap.health.wallet.widget.CustomFullPageStatement;
import com.oplus.aiunit.vision.bso;
import com.oplus.aiunit.vision.dso;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.y1b;
import com.oplus.aiunit.vision.zb2;
import com.oppo.lib.common.R;
import com.support.appcompat.R$attr;
import com.support.panel.R$style;
import java.util.Arrays;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/entrance/index")
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/heytap/health/wallet/entrance/ui/activities/AccessCardEntryActivity;", "Lcom/heytap/health/wallet/entrance/ui/activities/EntranceBaseActivity;", "<init>", "()V", "", "ra", "", "allowViewSizeControl", "()Z", "", "oa", "()I", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "sa", "Aa", "wa", "ya", "Ca", "Ba", "Landroid/widget/RelativeLayout;", "j", "Landroid/widget/RelativeLayout;", "categoryLv", "Landroid/widget/TextView;", "k", "Landroid/widget/TextView;", "tvCancel", "Lcom/heytap/health/wallet/entrance/vmodel/CardPackageViewModel;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/Lazy;", "xa", "()Lcom/heytap/health/wallet/entrance/vmodel/CardPackageViewModel;", "cardPackageVM", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccessCardEntryActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessCardEntryActivity.kt\ncom/heytap/health/wallet/entrance/ui/activities/AccessCardEntryActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,183:1\n70#2,11:184\n*S KotlinDebug\n*F\n+ 1 AccessCardEntryActivity.kt\ncom/heytap/health/wallet/entrance/ui/activities/AccessCardEntryActivity\n*L\n31#1:184,11\n*E\n"})
/* loaded from: classes10.dex */
public final class AccessCardEntryActivity extends EntranceBaseActivity {

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout categoryLv;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public TextView tvCancel;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy cardPackageVM;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/wallet/entrance/ui/activities/AccessCardEntryActivity$a;", "Landroid/text/style/ClickableSpan;", "<init>", "(Lcom/heytap/health/wallet/entrance/ui/activities/AccessCardEntryActivity;)V", "Landroid/view/View;", "view", "", "onClick", "(Landroid/view/View;)V", "Landroid/text/TextPaint;", "ds", "updateDrawState", "(Landroid/text/TextPaint;)V", "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends ClickableSpan {
        public a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            UserAgreementActivity.wa("oppodoor", AccessCardEntryActivity.this);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NotNull TextPaint ds) {
            Intrinsics.checkNotNullParameter(ds, "ds");
            super.updateDrawState(ds);
            ds.setColor(Color.parseColor("#007AFF"));
            ds.setUnderlineText(false);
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

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/wallet/entrance/ui/activities/AccessCardEntryActivity$c", "Lcom/heytap/health/wallet/widget/CustomFullPageStatement$c;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "walletmain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements CustomFullPageStatement.c {
        public final /* synthetic */ COUIBottomSheetDialog b;

        public c(COUIBottomSheetDialog cOUIBottomSheetDialog) {
            this.b = cOUIBottomSheetDialog;
        }

        @Override // com.heytap.health.wallet.widget.CustomFullPageStatement.c
        public void a() {
            this.b.dismiss();
        }

        @Override // com.heytap.health.wallet.widget.CustomFullPageStatement.c
        public void b() {
            bso.e("wallet_protocol_privacy_agree", true);
            ((BaseActivity) AccessCardEntryActivity.this).mContext.startActivity(new Intent(((BaseActivity) AccessCardEntryActivity.this).mContext, (Class<?>) AccessCardOpenActivity.class));
            this.b.dismiss();
        }
    }

    public AccessCardEntryActivity() {
        final Function0 function0 = null;
        this.cardPackageVM = new ViewModelLazy(Reflection.getOrCreateKotlinClass(CardPackageViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.wallet.entrance.ui.activities.AccessCardEntryActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.wallet.entrance.ui.activities.AccessCardEntryActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.wallet.entrance.ui.activities.AccessCardEntryActivity$special$$inlined$viewModels$default$3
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

    public static final Unit za(AccessCardEntryActivity accessCardEntryActivity, DevInfoState devInfoState) {
        Intrinsics.checkNotNullParameter(devInfoState, "devInfoState");
        y1b.b("TAG", "devInfoState observed: " + devInfoState);
        accessCardEntryActivity.pa();
        if (devInfoState == DevInfoState.DISABLED) {
            dso.c(accessCardEntryActivity, false);
        } else {
            accessCardEntryActivity.mContext.startActivity(new Intent(accessCardEntryActivity.mContext, (Class<?>) AccessCardOpenActivity.class));
        }
        return Unit.INSTANCE;
    }

    public final void Aa() {
        getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() & (-8193));
    }

    public final void Ba() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = new COUIBottomSheetDialog(this, R$style.DefaultBottomSheetDialog);
        CustomFullPageStatement customFullPageStatement = new CustomFullPageStatement(this);
        customFullPageStatement.setTitleText(getString(R.string.protocol_privacy_title));
        customFullPageStatement.setButtonText(getString(R.string.lib_base_sports_permission_step_per_pb));
        customFullPageStatement.setExitButtonText(getString(R.string.lib_base_not_agree));
        customFullPageStatement.setAppStatementTextColor(getColor(R$color.lib_base_black_55alpha));
        customFullPageStatement.setExitTextColor(zb2.a(this, R$attr.couiColorPrimary));
        String string = getString(R.string.entrance_protocol_privacy_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string2 = getString(R.string.protocol_privacy_des);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, string, 0, false, 6, (Object) null);
        spannableString.setSpan(new a(), iIndexOf$default, string.length() + iIndexOf$default, 33);
        customFullPageStatement.getAppStatementView().setText(spannableString);
        customFullPageStatement.getAppStatementView().setClickable(true);
        customFullPageStatement.getAppStatementView().setMovementMethod(LinkMovementMethod.getInstance());
        customFullPageStatement.setButtonListener(new c(cOUIBottomSheetDialog));
        cOUIBottomSheetDialog.setCancelable(false);
        cOUIBottomSheetDialog.setCanceledOnTouchOutside(false);
        cOUIBottomSheetDialog.getBehavior().setDraggable(false);
        cOUIBottomSheetDialog.setContentView(customFullPageStatement);
        cOUIBottomSheetDialog.getDragableLinearLayout().getDragView().setVisibility(4);
        cOUIBottomSheetDialog.show();
    }

    public final void Ca() {
        l();
        if (dso.a()) {
            xa().y();
        } else {
            y1b.a("device not connected ");
            pa();
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity, com.heytap.health.wallet.NfcBaseActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.wallet.NfcBaseActivity
    public int oa() {
        return R.layout.activity_access_card_entry;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        if (Intrinsics.areEqual(v, this.categoryLv)) {
            wa();
        } else if (Intrinsics.areEqual(v, this.tvCancel)) {
            finish();
        }
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity
    public void ra() {
        this.categoryLv = (RelativeLayout) findViewById(R.id.categoryLv);
        this.tvCancel = (TextView) findViewById(R.id.tv_cancel);
        Aa();
        rlo.d(this, this.categoryLv);
        ya();
    }

    @Override // com.heytap.health.wallet.entrance.ui.activities.EntranceBaseActivity
    public void sa() {
        ta(this.categoryLv);
        ta(this.tvCancel);
    }

    public final void wa() {
        if (bso.b("wallet_protocol_privacy_agree", false)) {
            Ca();
        } else {
            Ba();
        }
    }

    public final CardPackageViewModel xa() {
        return (CardPackageViewModel) this.cardPackageVM.getValue();
    }

    public final void ya() {
        CardPackageViewModel cardPackageViewModelXa = xa();
        Intrinsics.checkNotNull(cardPackageViewModelXa);
        cardPackageViewModelXa.x().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.jk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AccessCardEntryActivity.za(this.i, (DevInfoState) obj);
            }
        }));
    }
}
