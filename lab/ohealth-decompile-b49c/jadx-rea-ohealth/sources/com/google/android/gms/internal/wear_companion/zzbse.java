package com.google.android.gms.internal.wear_companion;

import android.accounts.Account;
import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.google.android.gms.smartdevice.d2d.AccountTransferResult;
import com.google.android.gms.smartdevice.d2d.BootstrapAccount;
import com.google.android.gms.smartdevice.d2d.SupervisedAccountInfo;
import com.google.android.gms.smartdevice.directtransfer.AccountPickerOptions;
import com.google.android.gms.smartdevice.directtransfer.DirectTransferConfigurations;
import com.google.android.gms.smartdevice.directtransfer.SourceDirectTransferClient;
import com.google.android.gms.smartdevice.directtransfer.UiCustomization;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.R;
import com.google.android.libraries.wear.companion.accounts.SupervisedAccount;
import com.google.android.libraries.wear.companion.accounts.TransferredAccount;
import com.google.android.libraries.wear.companion.accounts.internal.BareAccount;
import com.google.android.libraries.wear.companion.accounts.internal.ManagedAccount;
import com.google.android.libraries.wear.companion.init.configuration.ScreenAlignment;
import com.google.android.libraries.wear.companion.init.configuration.ScreenItemsSize;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
public final class zzbse implements com.google.android.libraries.wear.companion.accounts.internal.zzk {
    public static final zzbru zza = new zzbru(null);
    private static final long zzs;
    public Channel zzb;
    public ReceiveChannel zzc;
    private final Context zzd;
    private final SourceDirectTransferClient zze;
    private final com.google.android.libraries.wear.companion.accounts.internal.zzp zzf;
    private final com.google.android.libraries.wear.companion.accounts.internal.zzt zzg;
    private final CoroutineDispatcher zzh;
    private final CoroutineDispatcher zzi;
    private final DevicePolicyManager zzj;
    private final com.google.android.libraries.wear.companion.experience.zzk zzk;
    private final zzbrw zzl;
    private boolean zzm;
    private Job zzn;
    private Job zzo;
    private ParcelFileDescriptor.AutoCloseInputStream zzp;
    private ParcelFileDescriptor.AutoCloseOutputStream zzq;
    private zzbpg zzr;
    private final zzdrl zzt;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzs = DurationKt.toDuration(10, DurationUnit.SECONDS);
    }

    public zzbse(Context appContext, SourceDirectTransferClient sourceDirectTransferClient, com.google.android.libraries.wear.companion.accounts.internal.zzp streamReader, com.google.android.libraries.wear.companion.accounts.internal.zzt streamWriter, CoroutineDispatcher mainCoroutineDispatcher, CoroutineDispatcher ioCoroutineDispatcher, DevicePolicyManager devicePolicyManager, zzdrl featureFlags, com.google.android.libraries.wear.companion.experience.zzk experienceApiInternal) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(sourceDirectTransferClient, "sourceDirectTransferClient");
        Intrinsics.checkNotNullParameter(streamReader, "streamReader");
        Intrinsics.checkNotNullParameter(streamWriter, "streamWriter");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(devicePolicyManager, "devicePolicyManager");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(experienceApiInternal, "experienceApiInternal");
        this.zzd = appContext;
        this.zze = sourceDirectTransferClient;
        this.zzf = streamReader;
        this.zzg = streamWriter;
        this.zzh = mainCoroutineDispatcher;
        this.zzi = ioCoroutineDispatcher;
        this.zzj = devicePolicyManager;
        this.zzt = featureFlags;
        this.zzk = experienceApiInternal;
        this.zzl = new zzbrw(this);
        this.zzm = true;
    }

    public static final /* synthetic */ UiCustomization zzm(zzbse zzbseVar, StyleConfiguration styleConfiguration) throws Resources.NotFoundException {
        int integer;
        int integer2;
        UiCustomization.Builder builder = new UiCustomization.Builder();
        builder.setAlignment(styleConfiguration.getAlignment() == ScreenAlignment.CENTER ? 1 : 0);
        ScreenItemsSize screenItemsSize = styleConfiguration.getScreenItemsSize();
        int[] iArr = zzbrv.zza;
        int i = iArr[screenItemsSize.ordinal()];
        if (i == 1) {
            integer = zzbseVar.zzd.getResources().getInteger(R.integer.wearable_icon_size_small);
        } else if (i == 2) {
            integer = zzbseVar.zzd.getResources().getInteger(R.integer.wearable_icon_size_medium);
        } else {
            if (i != 3 && i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            integer = zzbseVar.zzd.getResources().getInteger(R.integer.wearable_icon_size_large);
        }
        builder.setIconSize(integer);
        int i2 = iArr[styleConfiguration.getScreenItemsSize().ordinal()];
        if (i2 == 1) {
            integer2 = zzbseVar.zzd.getResources().getInteger(R.integer.wearable_header_text_size_small);
        } else if (i2 == 2) {
            integer2 = zzbseVar.zzd.getResources().getInteger(R.integer.wearable_header_text_size_medium);
        } else {
            if (i2 != 3 && i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            integer2 = zzbseVar.zzd.getResources().getInteger(R.integer.wearable_header_text_size_large);
        }
        builder.setTitleSize(integer2);
        UiCustomization uiCustomizationBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(uiCustomizationBuild, "build(...)");
        return uiCustomizationBuild;
    }

    public static final /* synthetic */ DirectTransferConfigurations.Builder zzn(zzbse zzbseVar, DirectTransferConfigurations.Builder builder, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        AccountPickerOptions.Builder builder2 = new AccountPickerOptions.Builder();
        if (z3) {
            builder2.setSkipButtonVisible(false);
        }
        Context context = zzbseVar.zzd;
        String string = context.getString((z4 || z5) ? R.string.sign_in_title_child_selected : z3 ? R.string.account_verify_title : R.string.sign_in_title_self_selected);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AccountPickerOptions.Builder title = builder2.setTitle(string);
        String string2 = context.getString((z4 || z5) ? R.string.sign_in_description_child_selected : z3 ? R.string.account_verify_description : R.string.sign_in_description_self_selected);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        DirectTransferConfigurations.Builder accountPickerEnabled = builder.setAccountPickerOptions(title.setDescription(string2).setSupervisedAccountsSupported(z || z2).setKidsOnboardingEnforced(z4).build()).setAccountPickerEnabled(true);
        Intrinsics.checkNotNullExpressionValue(accountPickerEnabled, "setAccountPickerEnabled(...)");
        return accountPickerEnabled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzw(com.google.android.libraries.wear.companion.accounts.internal.zzl zzlVar) {
        String str = zzbsf.zza;
        if (Log.isLoggable(str, 6)) {
            StringBuilder sb = new StringBuilder(String.valueOf(zzlVar).length() + 52);
            sb.append("error during reading/writing from stream: ");
            sb.append(zzlVar);
            sb.append(". Stopping");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next());
            }
        }
        zzbpg zzbpgVar = this.zzr;
        if (zzbpgVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resultValueStreamSourceImpl");
            zzbpgVar = null;
        }
        com.google.android.libraries.wear.companion.accounts.zza zzaVar = com.google.android.libraries.wear.companion.accounts.zza.zzd;
        zzbpgVar.zzb(new com.google.android.libraries.wear.companion.accounts.internal.zzh(zzaVar.zza(), zzaVar.zzb()));
    }

    public final Channel zza() {
        Channel channel = this.zzb;
        if (channel != null) {
            return channel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("writeToSmartSetupChannel");
        return null;
    }

    public final ReceiveChannel zzb() {
        ReceiveChannel receiveChannel = this.zzc;
        if (receiveChannel != null) {
            return receiveChannel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("readFromSmartSetupChannel");
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.accounts.internal.zzk
    public final ValueStream zzc(boolean z, boolean z2, boolean z3, Account account, String str, boolean z4, boolean z5, String str2) throws IOException {
        Account account2;
        String str3;
        String str4 = zzbsf.zza;
        if (Log.isLoggable(str4, 4)) {
            int length = String.valueOf(account).length();
            StringBuilder sb = new StringBuilder(length + 40 + String.valueOf(str).length() + 25 + String.valueOf(z4).length());
            sb.append("startDirectTransfer account: ");
            account2 = account;
            sb.append(account2);
            sb.append(", childId: ");
            str3 = str;
            sb.append(str3);
            sb.append(", enforceKidsOnboarding: ");
            sb.append(z4);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str4.length()).iterator();
            while (it.hasNext()) {
                Log.i(str4, it.next());
            }
        } else {
            account2 = account;
            str3 = str;
        }
        this.zzm = false;
        zzbpg zzbpgVar = null;
        this.zzr = new zzbpg(null);
        Channel channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        Intrinsics.checkNotNullParameter(channelChannel$default, "<set-?>");
        this.zzb = channelChannel$default;
        ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
        ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe2 = ParcelFileDescriptor.createPipe();
        this.zzp = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptorArrCreatePipe2[0]);
        this.zzq = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptorArrCreatePipe[1]);
        CoroutineDispatcher coroutineDispatcher = this.zzi;
        this.zzo = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(coroutineDispatcher), null, null, new zzbsb(this, null), 3, null);
        this.zzn = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(coroutineDispatcher), null, null, new zzbsd(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzh), null, null, new zzbrz(this, parcelFileDescriptorArrCreatePipe, parcelFileDescriptorArrCreatePipe2, z4, false, account2, z, z3, z2, str2, str3, null), 3, null);
        zzbpg zzbpgVar2 = this.zzr;
        if (zzbpgVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resultValueStreamSourceImpl");
        } else {
            zzbpgVar = zzbpgVar2;
        }
        return zzbpgVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.accounts.internal.zzk
    public final void zzd(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (this.zzm) {
            throw new IllegalStateException("Agent is already closed");
        }
        String str = zzbsf.zza;
        if (Log.isLoggable(str, 4)) {
            int length = bytes.length;
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 23);
            sb.append("receive bytes, length: ");
            sb.append(length);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        ChannelsKt.trySendBlocking(zza(), bytes);
    }

    @Override // com.google.android.libraries.wear.companion.accounts.internal.zzk
    public final void zze() {
        String str = zzbsf.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("abort", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        this.zze.abortDirectTransfer();
    }

    @Override // com.google.android.libraries.wear.companion.accounts.internal.zzk
    public final void zzf() throws IOException {
        if (this.zzm) {
            String str = zzbsf.zza;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("already closed", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
                return;
            }
            return;
        }
        String str2 = zzbsf.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("close", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = null;
        SendChannel.DefaultImpls.close$default(zza(), null, 1, null);
        Job job = this.zzn;
        if (job == null) {
            Intrinsics.throwUninitializedPropertyAccessException("writeToSmartSetupJob");
            job = null;
        }
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        ReceiveChannel.DefaultImpls.cancel$default(zzb(), (CancellationException) null, 1, (Object) null);
        Job job2 = this.zzo;
        if (job2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readFromSmartSetupJob");
            job2 = null;
        }
        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        try {
            ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = this.zzp;
            if (autoCloseInputStream == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputStream");
                autoCloseInputStream = null;
            }
            autoCloseInputStream.close();
            ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream2 = this.zzq;
            if (autoCloseOutputStream2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("outputStream");
            } else {
                autoCloseOutputStream = autoCloseOutputStream2;
            }
            autoCloseOutputStream.close();
        } catch (IOException e) {
            String str3 = zzbsf.zza;
            if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                Iterator<String> it3 = StringsKt.chunked("exception while closing streams", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.d(str3, it3.next(), e);
                }
            }
        }
        this.zzm = true;
    }

    public final List zzg(List results) {
        TransferredAccount managedAccount;
        Intrinsics.checkNotNullParameter(results, "results");
        DevicePolicyManager devicePolicyManager = this.zzj;
        boolean z = devicePolicyManager.isDeviceOwnerApp("com.google.android.apps.work.clouddpc") || devicePolicyManager.isProfileOwnerApp("com.google.android.apps.work.clouddpc");
        ArrayList arrayList = new ArrayList();
        for (Object obj : results) {
            if (((AccountTransferResult) obj).getResult() == 1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            AccountTransferResult accountTransferResult = (AccountTransferResult) it.next();
            BootstrapAccount account = accountTransferResult.getAccount();
            Account account2 = new Account(account.getName(), account.getType());
            SupervisedAccountInfo supervisedAccountInfo = accountTransferResult.getSupervisedAccountInfo();
            String parentAccountName = supervisedAccountInfo != null ? supervisedAccountInfo.getParentAccountName() : null;
            SupervisedAccountInfo supervisedAccountInfo2 = accountTransferResult.getSupervisedAccountInfo();
            String accountSelectionToken = supervisedAccountInfo2 != null ? supervisedAccountInfo2.getAccountSelectionToken() : null;
            String str = zzbsf.zza;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                SupervisedAccountInfo supervisedAccountInfo3 = accountTransferResult.getSupervisedAccountInfo();
                new StringBuilder(String.valueOf(supervisedAccountInfo3).length() + 24);
                Objects.toString(supervisedAccountInfo3);
                Iterator<String> it2 = StringsKt.chunked("supervised account info ".concat(String.valueOf(supervisedAccountInfo3)), 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str, it2.next());
                }
            }
            if (parentAccountName != null && accountSelectionToken != null) {
                managedAccount = new SupervisedAccount(account2, parentAccountName, accountSelectionToken);
            } else if (account.getParentId() != null) {
                String parentId = account.getParentId();
                Intrinsics.checkNotNull(parentId);
                managedAccount = new SupervisedAccount(account2, parentId);
            } else {
                managedAccount = (z && account.isManaged() && Intrinsics.areEqual(account.getType(), "com.google")) ? new ManagedAccount(account2) : new BareAccount(account2);
            }
            arrayList2.add(managedAccount);
        }
        String str2 = zzbsf.zza;
        if (Log.isLoggable(str2, 4)) {
            int size = arrayList2.size();
            int size2 = results.size() - size;
            StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 23 + String.valueOf(size2).length() + 8);
            sb.append(size);
            sb.append(" accounts transferred, ");
            sb.append(size2);
            sb.append(" failed.");
            Iterator<String> it3 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it3.hasNext()) {
                Log.i(str2, it3.next());
            }
        }
        return arrayList2;
    }
}
