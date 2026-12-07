package com.heytap.health.doctor;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.R$string;
import com.heytap.health.base.R$style;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.doctor.ConnectDoctorActivity;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.oplus.aiunit.vision.yx1;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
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

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/doctor/ConnectDoctorActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "isFullScreen", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/heytap/health/doctor/OWClinicViewModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "wa", "()Lcom/heytap/health/doctor/OWClinicViewModel;", "vm", "Landroidx/appcompat/app/AlertDialog;", "j", "va", "()Landroidx/appcompat/app/AlertDialog;", "btOpenDialog", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnectDoctorActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectDoctorActivity.kt\ncom/heytap/health/doctor/ConnectDoctorActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,424:1\n70#2,11:425\n*S KotlinDebug\n*F\n+ 1 ConnectDoctorActivity.kt\ncom/heytap/health/doctor/ConnectDoctorActivity\n*L\n42#1:425,11\n*E\n"})
/* loaded from: classes10.dex */
public final class ConnectDoctorActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy vm;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy btOpenDialog = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ct3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ConnectDoctorActivity.sa(this.i);
        }
    });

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

    public ConnectDoctorActivity() {
        final Function0 function0 = null;
        this.vm = new ViewModelLazy(Reflection.getOrCreateKotlinClass(OWClinicViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.doctor.ConnectDoctorActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.doctor.ConnectDoctorActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.doctor.ConnectDoctorActivity$special$$inlined$viewModels$default$3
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

    public static final AlertDialog sa(final ConnectDoctorActivity connectDoctorActivity) {
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(connectDoctorActivity).setTitle(connectDoctorActivity.getString(R$string.oobe_permmision_bluetooth_enable_message)).setNegativeButton(R$string.lib_base_device_exist, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.et3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ConnectDoctorActivity.ta(this.i, dialogInterface, i);
            }
        }).setPositiveButton(R$string.lib_base_open, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ft3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ConnectDoctorActivity.ua(this.i, dialogInterface, i);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        return alertDialogCreate;
    }

    public static final void ta(ConnectDoctorActivity connectDoctorActivity, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        connectDoctorActivity.finish();
    }

    public static final void ua(ConnectDoctorActivity connectDoctorActivity, DialogInterface dialogInterface, int i) {
        yx1.a.r(connectDoctorActivity, null);
    }

    public static final Unit xa(ConnectDoctorActivity connectDoctorActivity, Boolean bool) {
        if (bool.booleanValue()) {
            connectDoctorActivity.va().dismiss();
        } else {
            connectDoctorActivity.va().show();
        }
        return Unit.INSTANCE;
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
        setTheme(R$style.lib_base_uikit_preference);
        super.onCreate(savedInstanceState);
        getWindow().setNavigationBarColor(zb2.a(this, R$attr.couiColorBackgroundWithCard));
        setContentView(R$layout.lib_ui_activity_preference);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.replace(R$id.fragment_container, new ConnectDoctorFragment());
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        wa().u().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.dt3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorActivity.xa(this.i, (Boolean) obj);
            }
        }));
    }

    public final AlertDialog va() {
        return (AlertDialog) this.btOpenDialog.getValue();
    }

    @NotNull
    public final OWClinicViewModel wa() {
        return (OWClinicViewModel) this.vm.getValue();
    }
}
