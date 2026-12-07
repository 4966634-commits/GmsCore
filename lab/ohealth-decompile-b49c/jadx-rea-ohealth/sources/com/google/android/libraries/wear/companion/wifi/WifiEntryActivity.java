package com.google.android.libraries.wear.companion.wifi;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import com.google.android.gms.internal.wear_companion.zzbax;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzjxg;
import com.google.android.libraries.wear.companion.R;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J \u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020#H\u0016J\b\u0010.\u001a\u00020#H\u0016J\u0010\u0010/\u001a\u00020#2\u0006\u00100\u001a\u00020,H\u0016J\b\u00101\u001a\u00020#H\u0016J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u00020*H\u0002J\u0018\u00105\u001a\u00020#2\u0006\u00106\u001a\u0002032\u0006\u00107\u001a\u00020*H\u0002R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/google/android/libraries/wear/companion/wifi/WifiEntryActivity;", "Landroid/app/Activity;", "Lcom/google/android/libraries/wear/companion/wifi/WifiEntryPresenter$ViewClient;", "<init>", "()V", "presenter", "Lcom/google/android/libraries/wear/companion/wifi/WifiEntryPresenter;", "getPresenter", "()Lcom/google/android/libraries/wear/companion/wifi/WifiEntryPresenter;", "setPresenter", "(Lcom/google/android/libraries/wear/companion/wifi/WifiEntryPresenter;)V", "securityDropDown", "Landroid/widget/AutoCompleteTextView;", "passwordEditText", "Landroid/widget/EditText;", "passwordLayout", "Landroid/view/View;", "securityTypeLayout", "ssidEditText", "inputMethodManager", "Landroid/view/inputmethod/InputMethodManager;", "securityTypeItems", "", "Lcom/google/android/libraries/wear/companion/wifi/SecurityTypeItem;", "LOG", "Lcom/google/android/libraries/wear/common/logging/TagLogger;", "Ljava/lang/String;", "incorrectPasswordDialogOnClickListener", "Landroid/content/DialogInterface$OnClickListener;", "connectDialogOnClickListener", "securityTypeSelectedListener", "Landroid/widget/AdapterView$OnItemClickListener;", "securityTypeFocusListener", "Landroid/view/View$OnFocusChangeListener;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "openWifiDialog", DBHealthReviewPlan.TITLE, "", "security", "Lcom/google/android/clockwork/api/common/wifi/SecurityType;", "showSsidInput", "", "showRetryDialog", "showSecurityType", "showPasswordField", "shouldShow", "finishActivity", "mapSecurityTypeToSecurityTypeItemList", "", "selectedSecurityType", "createSecurityTypeItemEntry", "securityTypeResourceId", "securityType", "ActivitySubcomponent", "java.com.google.android.libraries.wear.companion.wifi_wifi"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class WifiEntryActivity extends Activity implements zzn {
    public zzo zza;
    private AutoCompleteTextView zzb;
    private EditText zzc;
    private View zzd;
    private View zze;
    private EditText zzf;
    private InputMethodManager zzg;
    private List zzh;
    private final String zzi;
    private final DialogInterface.OnClickListener zzj;
    private final DialogInterface.OnClickListener zzk;
    private final AdapterView.OnItemClickListener zzl;
    private final View.OnFocusChangeListener zzm;

    public WifiEntryActivity() {
        String strZzb = zzbne.zzb("WifiEntryActivity");
        zzbni.zzb(strZzb);
        this.zzi = strZzb;
        this.zzj = new DialogInterface.OnClickListener() { // from class: com.google.android.libraries.wear.companion.wifi.zzj
            @Override // android.content.DialogInterface.OnClickListener
            public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i) {
                WifiEntryActivity wifiEntryActivity = this.zza;
                if (i == -2) {
                    wifiEntryActivity.zza().zzd();
                } else {
                    if (i != -1) {
                        return;
                    }
                    wifiEntryActivity.zza().zze();
                }
            }
        };
        this.zzk = new DialogInterface.OnClickListener() { // from class: com.google.android.libraries.wear.companion.wifi.zzf
            @Override // android.content.DialogInterface.OnClickListener
            public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i) {
                WifiEntryActivity.zzg(this.zza, dialogInterface, i);
            }
        };
        this.zzl = new AdapterView.OnItemClickListener() { // from class: com.google.android.libraries.wear.companion.wifi.zzg
            @Override // android.widget.AdapterView.OnItemClickListener
            public final /* synthetic */ void onItemClick(AdapterView adapterView, View view, int i, long j) {
                WifiEntryActivity.zzh(this.zza, adapterView, view, i, j);
            }
        };
        this.zzm = new View.OnFocusChangeListener() { // from class: com.google.android.libraries.wear.companion.wifi.zzh
            @Override // android.view.View.OnFocusChangeListener
            public final /* synthetic */ void onFocusChange(View view, boolean z) {
                WifiEntryActivity.zzi(this.zza, view, z);
            }
        };
    }

    public static /* synthetic */ void zzg(WifiEntryActivity wifiEntryActivity, DialogInterface dialogInterface, int i) {
        if (i == -2) {
            wifiEntryActivity.zza().zzd();
            return;
        }
        if (i != -1) {
            return;
        }
        zzo zzoVarZza = wifiEntryActivity.zza();
        EditText editText = wifiEntryActivity.zzf;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ssidEditText");
            editText = null;
        }
        String string = editText.getText().toString();
        EditText editText3 = wifiEntryActivity.zzc;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passwordEditText");
        } else {
            editText2 = editText3;
        }
        zzoVarZza.zzc(string, editText2.getText().toString());
    }

    public static /* synthetic */ void zzh(WifiEntryActivity wifiEntryActivity, AdapterView adapterView, View view, int i, long j) {
        zzo zzoVarZza = wifiEntryActivity.zza();
        List list = wifiEntryActivity.zzh;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("securityTypeItems");
            list = null;
        }
        zzoVarZza.zzb(((zza) list.get(i)).zzb());
    }

    public static /* synthetic */ void zzi(WifiEntryActivity wifiEntryActivity, View view, boolean z) {
        if (z) {
            InputMethodManager inputMethodManager = wifiEntryActivity.zzg;
            if (inputMethodManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputMethodManager");
                inputMethodManager = null;
            }
            inputMethodManager.hideSoftInputFromWindow(view.getApplicationWindowToken(), 0);
        }
    }

    private final int zzj(zzbax zzbaxVar) {
        int size = 0;
        for (zzbax zzbaxVar2 : zzd.zza) {
            int i = zze.zza[zzbaxVar2.ordinal()];
            if (i == 1) {
                zzk(R.string.wifi_security_wep, zzbaxVar2);
            } else if (i == 2) {
                zzk(R.string.wifi_security_psk_generic, zzbaxVar2);
            } else if (i == 3) {
                zzk(R.string.wifi_security_none, zzbaxVar2);
            } else if (i == 4) {
                zzk(R.string.wifi_security_owe, zzbaxVar2);
            } else if (i != 5) {
                String str = this.zzi;
                if (Log.isLoggable(str, 3)) {
                    Iterator<String> it = StringsKt.chunked("We do not support ".concat(String.valueOf(zzbaxVar2.name())), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(str, it.next());
                    }
                }
            } else {
                zzk(R.string.wifi_security_sae, zzbaxVar2);
            }
            if (zzbaxVar == zzbaxVar2) {
                List list = this.zzh;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("securityTypeItems");
                    list = null;
                }
                size = list.size() - 1;
            }
        }
        return size;
    }

    private final void zzk(int i, zzbax zzbaxVar) {
        List list = this.zzh;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("securityTypeItems");
            list = null;
        }
        String string = getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        list.add(new zza(string, zzbaxVar));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle savedInstanceState) {
        zzdss zzdssVar;
        super.onCreate(savedInstanceState);
        Object systemService = getSystemService((Class<Object>) InputMethodManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
        this.zzg = (InputMethodManager) systemService;
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(WifiEntryActivity.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        zzo zzoVarZza = zza();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        zzoVarZza.zza(intent, this);
    }

    public final zzo zza() {
        zzo zzoVar = this.zza;
        if (zzoVar != null) {
            return zzoVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.wifi.zzn
    public final void zzb(String title, zzbax security, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(security, "security");
        List list = null;
        View viewInflate = getLayoutInflater().inflate(R.layout.wifi_entry_dialog, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R.id.password);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.zzc = (EditText) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.password_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.zzd = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.security_type_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.zze = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.ssid);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.zzf = (EditText) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.ssid_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        if (z) {
            viewFindViewById5.setVisibility(0);
        }
        this.zzh = new ArrayList();
        int iZzj = zzj(security);
        int i = R.layout.security_list_item;
        List list2 = this.zzh;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("securityTypeItems");
        } else {
            list = list2;
        }
        List list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(((zza) it.next()).zza());
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, i, arrayList);
        View viewFindViewById6 = viewInflate.findViewById(R.id.security_type);
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) viewFindViewById6;
        autoCompleteTextView.setOnItemClickListener(this.zzl);
        autoCompleteTextView.setOnFocusChangeListener(this.zzm);
        autoCompleteTextView.setAdapter(arrayAdapter);
        autoCompleteTextView.setText((CharSequence) arrayAdapter.getItem(iZzj), false);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "apply(...)");
        this.zzb = autoCompleteTextView;
        MaterialAlertDialogBuilder title2 = new MaterialAlertDialogBuilder(this).setView(viewInflate).setIcon(R.drawable.quantum_gm_ic_watch_vd_theme_24).setTitle((CharSequence) title);
        DialogInterface.OnClickListener onClickListener = this.zzk;
        AlertDialog alertDialogCreate = title2.setPositiveButton(R.string.connect_button_text, onClickListener).setNegativeButton(R.string.cancel_button_text, onClickListener).setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.google.android.libraries.wear.companion.wifi.zzi
            @Override // android.content.DialogInterface.OnKeyListener
            public final /* synthetic */ boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                if (i2 != 4) {
                    return false;
                }
                this.zza.finish();
                return true;
            }
        }).create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
    }

    @Override // com.google.android.libraries.wear.companion.wifi.zzn
    public final void zzc() {
        MaterialAlertDialogBuilder title = new MaterialAlertDialogBuilder(this).setTitle((CharSequence) getString(R.string.password_incorrect));
        int i = R.string.retry_button_text;
        DialogInterface.OnClickListener onClickListener = this.zzj;
        AlertDialog alertDialogCreate = title.setPositiveButton(i, onClickListener).setNegativeButton(R.string.cancel_button_text, onClickListener).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.show();
    }

    @Override // com.google.android.libraries.wear.companion.wifi.zzn
    public final void zzd() {
        View view = this.zze;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("securityTypeLayout");
            view = null;
        }
        view.setVisibility(0);
    }

    @Override // com.google.android.libraries.wear.companion.wifi.zzn
    public final void zze(boolean z) {
        View view = null;
        View view2 = this.zzd;
        if (z) {
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("passwordLayout");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            return;
        }
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("passwordLayout");
        } else {
            view = view2;
        }
        view.setVisibility(8);
    }

    @Override // com.google.android.libraries.wear.companion.wifi.zzn
    public final void zzf() {
        finish();
    }
}
