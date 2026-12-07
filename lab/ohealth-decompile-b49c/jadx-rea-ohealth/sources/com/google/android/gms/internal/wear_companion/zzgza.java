package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.AppInstallSetupStep;
import com.google.android.libraries.wear.companion.setup.CalendarPermissionSetupStep;
import com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerDiscoverySetupStep;
import com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerSetupStep;
import com.google.android.libraries.wear.companion.setup.ContactsPermissionSetupStep;
import com.google.android.libraries.wear.companion.setup.EsimSetupStep;
import com.google.android.libraries.wear.companion.setup.ExitSetupStep;
import com.google.android.libraries.wear.companion.setup.GoogleAccountsSetupStep;
import com.google.android.libraries.wear.companion.setup.LocationPermissionSetupStep;
import com.google.android.libraries.wear.companion.setup.LockScreenSetupStep;
import com.google.android.libraries.wear.companion.setup.NotificationAccessSetupStep;
import com.google.android.libraries.wear.companion.setup.PhonePermissionSetupStep;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.google.android.libraries.wear.companion.setup.SmsPermissionSetupStep;
import com.google.android.libraries.wear.companion.setup.WatchConnectionSetupStep;
import com.google.android.libraries.wear.companion.setup.WatchDiscoverySetupStep;
import com.google.android.libraries.wear.companion.setup.WatchPairingSetupStep;
import com.google.android.libraries.wear.companion.setup.steps.assistant.GoogleAssistantSetupStep;
import com.google.android.libraries.wear.companion.setup.steps.emulator.EmulatorConnectionSetupStep;
import com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection.FactoryResetProtectionSetupStep;
import com.google.android.libraries.wear.companion.setup.steps.gmscheckin.GmsCheckInSetupStep;
import com.google.android.libraries.wear.companion.setup.steps.ota.DayZeroOtaSetupStep;
import com.google.android.libraries.wear.companion.setup.steps.parentalcontrols.ParentalControlsSetupStep;
import com.google.android.libraries.wear.companion.setup.steps.pay.GooglePaySetupStep;
import com.google.android.libraries.wear.companion.setup.steps.phoneswitching.PhoneSwitchingSetupStep;
import com.google.android.libraries.wear.companion.setup.steps.restore.RestoreSetupStep;
import com.google.android.libraries.wear.companion.setup.steps.resumablesetup.ResumptionInitStep;
import com.google.android.libraries.wear.companion.setup.steps.watchorientation.WatchOrientationSetupStep;
import com.google.android.libraries.wear.companion.setup.steps.wificonnection.WifiConnectionSetupStep;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgza implements zzhab {
    @Override // com.google.android.gms.internal.wear_companion.zzhab
    public final /* synthetic */ zzbph zza(final SetupStep setupStep, zzbpo setupState, zzbpp zzbppVar) {
        Intrinsics.checkNotNullParameter(setupStep, "setupStep");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        if (setupStep instanceof zzhob) {
            return new zzcle(setupState, zzbppVar);
        }
        if (setupStep instanceof zzhoc) {
            return new zzclc(setupState, zzbppVar);
        }
        if (setupStep instanceof WatchDiscoverySetupStep) {
            return new zzclg(setupState, zzbppVar);
        }
        if (setupStep instanceof WatchPairingSetupStep) {
            return new zzcli(setupState, zzbppVar);
        }
        if (setupStep instanceof CompanionDeviceManagerSetupStep) {
            return new zzcki(setupState, zzbppVar);
        }
        if (setupStep instanceof CompanionDeviceManagerDiscoverySetupStep) {
            return new zzckj(setupState, zzbppVar);
        }
        if (setupStep instanceof WatchConnectionSetupStep) {
            return new zzclf(setupState, zzbppVar);
        }
        if (setupStep instanceof NotificationAccessSetupStep) {
            return new zzckw(setupState, zzbppVar);
        }
        if (setupStep instanceof CalendarPermissionSetupStep) {
            return new zzckg(setupState, zzbppVar);
        }
        if (setupStep instanceof ContactsPermissionSetupStep) {
            return new zzckk(setupState, zzbppVar);
        }
        if (setupStep instanceof LocationPermissionSetupStep) {
            return new zzcku(setupState, zzbppVar);
        }
        if (setupStep instanceof PhonePermissionSetupStep) {
            return new zzcky(setupState, zzbppVar);
        }
        if (setupStep instanceof SmsPermissionSetupStep) {
            return new zzcld(setupState, zzbppVar);
        }
        if (setupStep instanceof ExitSetupStep) {
            return new zzcko(setupState, zzbppVar);
        }
        if (setupStep instanceof EmulatorConnectionSetupStep) {
            return new zzckm(setupState, zzbppVar);
        }
        if (setupStep instanceof GoogleAccountsSetupStep) {
            return new zzckr(setupState, zzbppVar);
        }
        if (setupStep instanceof ParentalControlsSetupStep) {
            return new zzckx(setupState, zzbppVar);
        }
        if (setupStep instanceof AppInstallSetupStep) {
            return new zzckf(setupState, zzbppVar);
        }
        if (setupStep instanceof GooglePaySetupStep) {
            return new zzckt(setupState, zzbppVar);
        }
        if (setupStep instanceof GoogleAssistantSetupStep) {
            return new zzcks(setupState, zzbppVar);
        }
        if (setupStep instanceof LockScreenSetupStep) {
            return new zzckv(setupState, zzbppVar);
        }
        if (setupStep instanceof EsimSetupStep) {
            return new zzckn(setupState, zzbppVar);
        }
        if (setupStep instanceof PhoneSwitchingSetupStep) {
            return new zzckz(setupState, zzbppVar);
        }
        if (setupStep instanceof RestoreSetupStep) {
            return new zzcla(setupState, zzbppVar);
        }
        if (setupStep instanceof DayZeroOtaSetupStep) {
            return new zzckl(setupState, zzbppVar);
        }
        if (setupStep instanceof WifiConnectionSetupStep) {
            return new zzclj(setupState, zzbppVar);
        }
        if (setupStep instanceof GmsCheckInSetupStep) {
            return new zzckq(setupState, zzbppVar);
        }
        if (setupStep instanceof FactoryResetProtectionSetupStep) {
            return new zzckp(setupState, zzbppVar);
        }
        if (setupStep instanceof WatchOrientationSetupStep) {
            return new zzclh(setupState, zzbppVar);
        }
        if (setupStep instanceof ResumptionInitStep) {
            return new zzclb(setupState, zzbppVar);
        }
        zzgzb.zza.zzj(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgyz
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                SetupStep setupStep2 = setupStep;
                new StringBuilder(setupStep2.toString().length() + 40);
                setupStep2.toString();
                return "Counter requested for unsupported step: ".concat(setupStep2.toString());
            }
        });
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhab
    public final /* synthetic */ zzbph zzb(final SetupStep setupStep) {
        Intrinsics.checkNotNullParameter(setupStep, "setupStep");
        if (setupStep instanceof zzhob) {
            return new zzcnp();
        }
        if (setupStep instanceof zzhoc) {
            return new zzcnn();
        }
        if (setupStep instanceof WatchDiscoverySetupStep) {
            return new zzcnr();
        }
        if (setupStep instanceof WatchPairingSetupStep) {
            return new zzcnt();
        }
        if (setupStep instanceof CompanionDeviceManagerSetupStep) {
            return new zzcmv();
        }
        if (setupStep instanceof CompanionDeviceManagerDiscoverySetupStep) {
            return new zzcmu();
        }
        if (setupStep instanceof WatchConnectionSetupStep) {
            return new zzcnq();
        }
        if (setupStep instanceof NotificationAccessSetupStep) {
            return new zzcni();
        }
        if (setupStep instanceof CalendarPermissionSetupStep) {
            return new zzcms();
        }
        if (setupStep instanceof ContactsPermissionSetupStep) {
            return new zzcmw();
        }
        if (setupStep instanceof LocationPermissionSetupStep) {
            return new zzcng();
        }
        if (setupStep instanceof PhonePermissionSetupStep) {
            return new zzcnj();
        }
        if (setupStep instanceof SmsPermissionSetupStep) {
            return new zzcno();
        }
        if (setupStep instanceof ExitSetupStep) {
            return new zzcna();
        }
        if (setupStep instanceof EmulatorConnectionSetupStep) {
            return new zzcmy();
        }
        if (setupStep instanceof GoogleAccountsSetupStep) {
            return new zzcnd();
        }
        if (setupStep instanceof AppInstallSetupStep) {
            return new zzcmr();
        }
        if (setupStep instanceof GooglePaySetupStep) {
            return new zzcnf();
        }
        if (setupStep instanceof GoogleAssistantSetupStep) {
            return new zzcne();
        }
        if (setupStep instanceof LockScreenSetupStep) {
            return new zzcnh();
        }
        if (setupStep instanceof EsimSetupStep) {
            return new zzcmz();
        }
        if (setupStep instanceof PhoneSwitchingSetupStep) {
            return new zzcnk();
        }
        if (setupStep instanceof RestoreSetupStep) {
            return new zzcnl();
        }
        if (setupStep instanceof DayZeroOtaSetupStep) {
            return new zzcmx();
        }
        if (setupStep instanceof WifiConnectionSetupStep) {
            return new zzcnu();
        }
        if (setupStep instanceof GmsCheckInSetupStep) {
            return new zzcnc();
        }
        if (setupStep instanceof FactoryResetProtectionSetupStep) {
            return new zzcnb();
        }
        if (setupStep instanceof WatchOrientationSetupStep) {
            return new zzcns();
        }
        if (setupStep instanceof ResumptionInitStep) {
            return new zzcnm();
        }
        zzgzb.zza.zzj(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgyx
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                SetupStep setupStep2 = setupStep;
                new StringBuilder(setupStep2.toString().length() + 46);
                setupStep2.toString();
                return "Timer Counter requested for unsupported step: ".concat(setupStep2.toString());
            }
        });
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhab
    public final /* synthetic */ zzbph zzc(final SetupStep setupStep) {
        Intrinsics.checkNotNullParameter(setupStep, "setupStep");
        if (setupStep instanceof zzhob) {
            return new zzcmk();
        }
        if (setupStep instanceof zzhoc) {
            return new zzcmi();
        }
        if (setupStep instanceof WatchDiscoverySetupStep) {
            return new zzcmm();
        }
        if (setupStep instanceof WatchPairingSetupStep) {
            return new zzcmo();
        }
        if (setupStep instanceof CompanionDeviceManagerSetupStep) {
            return new zzclq();
        }
        if (setupStep instanceof CompanionDeviceManagerDiscoverySetupStep) {
            return new zzclp();
        }
        if (setupStep instanceof WatchConnectionSetupStep) {
            return new zzcml();
        }
        if (setupStep instanceof NotificationAccessSetupStep) {
            return new zzcmd();
        }
        if (setupStep instanceof CalendarPermissionSetupStep) {
            return new zzcln();
        }
        if (setupStep instanceof ContactsPermissionSetupStep) {
            return new zzclr();
        }
        if (setupStep instanceof LocationPermissionSetupStep) {
            return new zzcmb();
        }
        if (setupStep instanceof PhonePermissionSetupStep) {
            return new zzcme();
        }
        if (setupStep instanceof SmsPermissionSetupStep) {
            return new zzcmj();
        }
        if (setupStep instanceof ExitSetupStep) {
            return new zzclv();
        }
        if (setupStep instanceof EmulatorConnectionSetupStep) {
            return new zzclt();
        }
        if (setupStep instanceof GoogleAccountsSetupStep) {
            return new zzcly();
        }
        if (setupStep instanceof AppInstallSetupStep) {
            return new zzclm();
        }
        if (setupStep instanceof GooglePaySetupStep) {
            return new zzcma();
        }
        if (setupStep instanceof GoogleAssistantSetupStep) {
            return new zzclz();
        }
        if (setupStep instanceof LockScreenSetupStep) {
            return new zzcmc();
        }
        if (setupStep instanceof EsimSetupStep) {
            return new zzclu();
        }
        if (setupStep instanceof PhoneSwitchingSetupStep) {
            return new zzcmf();
        }
        if (setupStep instanceof RestoreSetupStep) {
            return new zzcmg();
        }
        if (setupStep instanceof DayZeroOtaSetupStep) {
            return new zzcls();
        }
        if (setupStep instanceof WifiConnectionSetupStep) {
            return new zzcmp();
        }
        if (setupStep instanceof GmsCheckInSetupStep) {
            return new zzclx();
        }
        if (setupStep instanceof FactoryResetProtectionSetupStep) {
            return new zzclw();
        }
        if (setupStep instanceof WatchOrientationSetupStep) {
            return new zzcmn();
        }
        if (setupStep instanceof ResumptionInitStep) {
            return new zzcmh();
        }
        zzgzb.zza.zzj(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgyy
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                SetupStep setupStep2 = setupStep;
                new StringBuilder(setupStep2.toString().length() + 46);
                setupStep2.toString();
                return "Error Counter requested for unsupported step: ".concat(setupStep2.toString());
            }
        });
        return null;
    }
}
