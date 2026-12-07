package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcom implements zzckc {
    public static final zzcom zza;
    public static final zzcom zzb;
    public static final zzcom zzc;
    public static final zzcom zzd;
    public static final zzcom zze;
    public static final zzcom zzf;
    public static final zzcom zzg;
    public static final zzcom zzh;
    public static final zzcom zzi;
    public static final zzcom zzj;
    public static final zzcom zzk;
    public static final zzcom zzl;
    public static final zzcom zzm;
    public static final zzcom zzn;
    private static final /* synthetic */ zzcom[] zzq;
    private static final /* synthetic */ EnumEntries zzr;
    private final String zzo;
    private final String zzp;

    static {
        zzcom zzcomVar = new zzcom("PROXY_SERVICE_CREATED", 0, "proxy-service-created", "The number of times the proxy service executes onCreate");
        zza = zzcomVar;
        zzcom zzcomVar2 = new zzcom("PROXY_SERVICE_CREATED_WORK_PROFILE", 1, "proxy-service-created-work-profile", "The number of times the proxy service executes onCreate under a work profile");
        zzb = zzcomVar2;
        zzcom zzcomVar3 = new zzcom("PROXY_SERVICE_STARTED_BOOT_RECEIVER", 2, "proxy-service-started-boot-receiver", "The number of times the proxy service is started by the boot receiver");
        zzc = zzcomVar3;
        zzcom zzcomVar4 = new zzcom("PROXY_SERVICE_STARTED_CDM", 3, "proxy-service-started-cdm", "The number of times the proxy service is started by CDM");
        zzd = zzcomVar4;
        zzcom zzcomVar5 = new zzcom("PROXY_SERVICE_STARTED_OOBE_STATE_UPDATE", 4, "proxy-service-started-oobe-state-update", "The number of times the proxy service is started because of a status update from OOBE");
        zze = zzcomVar5;
        zzcom zzcomVar6 = new zzcom("PROXY_SERVICE_STARTED_PERMISSION_GRANTED", 5, "proxy-service-started-permission-granted", "The number of times the proxy service is started because system permissions were granted");
        zzf = zzcomVar6;
        zzcom zzcomVar7 = new zzcom("PROXY_SERVICE_STARTED_RESTART", 6, "proxy-service-started-restart", "The number of times the proxy service is started due to a service restart");
        zzg = zzcomVar7;
        zzcom zzcomVar8 = new zzcom("PROXY_SERVICE_STARTED_STARTUP_LISTENER", 7, "proxy-service-started-startup-listener", "The number of times the proxy service is started by the startup listener");
        zzh = zzcomVar8;
        zzcom zzcomVar9 = new zzcom("PROXY_SERVICE_STARTED_UNKNOWN", 8, "proxy-service-started-unknown", "The number of times the proxy service is started but we don't know why");
        zzi = zzcomVar9;
        zzcom zzcomVar10 = new zzcom("PROXY_SERVICE_STARTED_WATCHDOG", 9, "proxy-service-started-watchdog", "The number of times the proxy service is started by the watchdog");
        zzj = zzcomVar10;
        zzcom zzcomVar11 = new zzcom("PROXY_SERVICE_STOPPED_PAIRED_WATCHES", 10, "proxy-service-stopped-paired-watches", "The number of times the proxy service is started by the watchdog");
        zzk = zzcomVar11;
        zzcom zzcomVar12 = new zzcom("PROXY_SERVICE_START_FAILED_ILLEGAL_STATE_EXCEPTION", 11, "proxy-service-start-failed-illegal-state-exception", "The number of times the proxy service is started");
        zzl = zzcomVar12;
        zzcom zzcomVar13 = new zzcom("PROXY_SERVICE_START_FAILED_SECURITY_EXCEPTION", 12, "proxy-service-start-failed-security-exception", "The number of times the proxy service is started");
        zzm = zzcomVar13;
        zzcom zzcomVar14 = new zzcom("PROXY_SERVICE_TCP_CONNECTION_OPENED", 13, "proxy-service-tcp-connection-opened", "Number of times a TCP connection is opened");
        zzn = zzcomVar14;
        zzcom[] zzcomVarArr = {zzcomVar, zzcomVar2, zzcomVar3, zzcomVar4, zzcomVar5, zzcomVar6, zzcomVar7, zzcomVar8, zzcomVar9, zzcomVar10, zzcomVar11, zzcomVar12, zzcomVar13, zzcomVar14};
        zzq = zzcomVarArr;
        zzr = EnumEntriesKt.enumEntries(zzcomVarArr);
    }

    private zzcom(String str, int i, String str2, String str3) {
        this.zzo = str2;
        this.zzp = str3;
    }

    public static zzcom[] values() {
        return (zzcom[]) zzq.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zzo;
    }
}
