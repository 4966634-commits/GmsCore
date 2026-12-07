package com.google.android.gms.internal.wear_companion;

import android.accounts.Account;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.google.android.gms.smartdevice.d2d.AuthenticatingUser;
import com.google.android.gms.smartdevice.d2d.BootstrapAccount;
import com.google.android.gms.smartdevice.directtransfer.DirectTransferConfigurations;
import com.google.android.libraries.wear.companion.R;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ThemeConfiguration;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zzbrz extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbse zzb;
    final /* synthetic */ ParcelFileDescriptor[] zzc;
    final /* synthetic */ ParcelFileDescriptor[] zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ Account zzf;
    final /* synthetic */ boolean zzg;
    final /* synthetic */ boolean zzh;
    final /* synthetic */ boolean zzi;
    final /* synthetic */ String zzj;
    final /* synthetic */ String zzk;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbrz(zzbse zzbseVar, ParcelFileDescriptor[] parcelFileDescriptorArr, ParcelFileDescriptor[] parcelFileDescriptorArr2, boolean z, boolean z2, Account account, boolean z3, boolean z4, boolean z5, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbseVar;
        this.zzc = parcelFileDescriptorArr;
        this.zzd = parcelFileDescriptorArr2;
        this.zze = z;
        this.zzf = account;
        this.zzg = z3;
        this.zzh = z4;
        this.zzi = z5;
        this.zzj = str;
        this.zzk = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbrz(this.zzb, this.zzc, this.zzd, this.zze, false, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbrz) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        DirectTransferConfigurations.Builder builderZzn;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzbse zzbseVar = this.zzb;
            long j = zzbse.zzs;
            zzbry zzbryVar = new zzbry(zzbseVar, null);
            this.zza = 1;
            obj = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzbryVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        StyleConfiguration defaultAppTheme = (StyleConfiguration) obj;
        if (defaultAppTheme == null) {
            defaultAppTheme = this.zzb.zzk.getDefaultAppTheme();
        }
        ParcelFileDescriptor[] parcelFileDescriptorArr = {this.zzc[0], this.zzd[1]};
        DirectTransferConfigurations.Builder builder = new DirectTransferConfigurations.Builder();
        zzbse zzbseVar2 = this.zzb;
        DirectTransferConfigurations.Builder transitionDescription = builder.setConfirmationTitle(zzbseVar2.zzd.getString(R.string.confirmation_title_account_transfer)).setConfirmationBodyText(zzbseVar2.zzd.getString(R.string.confirmation_description_account_transfer)).setTransitionTitle(zzbseVar2.zzd.getString(R.string.transition_title)).setTransitionDescription(zzbseVar2.zzd.getString(R.string.transcription_description));
        boolean z = this.zze;
        DirectTransferConfigurations.Builder deviceIcon = transitionDescription.setDeviceIcon(true != z ? DirectTransferConfigurations.DEVICE_ICON_WATCH : DirectTransferConfigurations.DEVICE_ICON_GOOGLE_G);
        ThemeConfiguration theme = defaultAppTheme.getTheme();
        if (theme != null) {
            int i2 = zzbrx.zza[theme.ordinal()];
            str = i2 != 1 ? i2 != 2 ? DirectTransferConfigurations.THEME_FOLLOW_SYSTEM : DirectTransferConfigurations.THEME_FORCE_LIGHT : DirectTransferConfigurations.THEME_FORCE_DARK;
        }
        DirectTransferConfigurations.Builder theme2 = deviceIcon.setTheme(str);
        Account account = this.zzf;
        boolean z2 = this.zzg;
        boolean z3 = this.zzh;
        boolean z4 = this.zzi;
        String str2 = this.zzj;
        String str3 = this.zzk;
        theme2.setUiCustomization(zzbse.zzm(zzbseVar2, defaultAppTheme));
        if (account == null) {
            Intrinsics.checkNotNull(theme2);
            builderZzn = zzbse.zzn(zzbseVar2, theme2, z2, z3, z4, z, str2 != null);
            if (str2 != null) {
                String str4 = zzbsf.zza;
                if (Log.isLoggable(str4, 4)) {
                    Iterator<String> it = StringsKt.chunked("Setting AuthenticatingUser with child email", 4064 - str4.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str4, it.next());
                    }
                }
                builderZzn.setAuthenticatingUser(new AuthenticatingUser.Builder().setEmail(str2).build());
            }
        } else {
            DirectTransferConfigurations.Builder bootstrapAccounts = theme2.setBootstrapAccounts(CollectionsKt.arrayListOf(new BootstrapAccount(account.name, account.type)));
            if (str3 != null) {
                String str5 = zzbsf.zza;
                if (Log.isLoggable(str5, 4)) {
                    Iterator<String> it2 = StringsKt.chunked("Setting AuthenticatingUser with child ID", 4064 - str5.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str5, it2.next());
                    }
                }
                bootstrapAccounts.setAuthenticatingUser(new AuthenticatingUser.Builder().setObfuscatedGaiaId(str3).build());
            }
            builderZzn = bootstrapAccounts;
        }
        zzbseVar2.zze.startDirectTransfer(builderZzn.setUserVerificationPreference(0).build(), parcelFileDescriptorArr, zzbseVar2.zzl);
        return Unit.INSTANCE;
    }
}
