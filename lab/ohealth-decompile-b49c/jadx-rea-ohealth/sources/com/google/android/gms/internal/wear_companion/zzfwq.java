package com.google.android.gms.internal.wear_companion;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzfwq {
    public static final zzfwp zza;
    public static final zzfwq zzb;
    public static final zzfwq zzc;
    public static final zzfwq zzd;
    public static final zzfwq zze;
    public static final zzfwq zzf;
    public static final zzfwq zzg;
    public static final zzfwq zzh;
    public static final zzfwq zzi;
    public static final zzfwq zzj;
    public static final zzfwq zzk;
    public static final zzfwq zzl;
    public static final zzfwq zzm;
    public static final zzfwq zzn;
    public static final zzfwq zzo;
    public static final zzfwq zzp;
    public static final zzfwq zzq;
    public static final zzfwq zzr;
    public static final zzfwq zzs;
    public static final zzfwq zzt;
    private static final Map zzv;
    private static final /* synthetic */ zzfwq[] zzw;
    private static final /* synthetic */ EnumEntries zzx;
    private final byte zzu;

    static {
        zzfwq zzfwqVar = new zzfwq("TCP_OPEN", 0, (byte) 1);
        zzb = zzfwqVar;
        zzfwq zzfwqVar2 = new zzfwq("TCP_CLOSE", 1, (byte) 2);
        zzc = zzfwqVar2;
        zzfwq zzfwqVar3 = new zzfwq("TCP_WRITE", 2, (byte) 3);
        zzd = zzfwqVar3;
        zzfwq zzfwqVar4 = new zzfwq("UDP_DATAGRAM", 3, (byte) 4);
        zze = zzfwqVar4;
        zzfwq zzfwqVar5 = new zzfwq("PING", 4, (byte) 5);
        zzf = zzfwqVar5;
        zzfwq zzfwqVar6 = new zzfwq("ACK", 5, (byte) 6);
        zzg = zzfwqVar6;
        zzfwq zzfwqVar7 = new zzfwq("UDP_DATAGRAM_FAILURE", 6, (byte) 7);
        zzh = zzfwqVar7;
        zzfwq zzfwqVar8 = new zzfwq("PULL_REQUEST", 7, (byte) 8);
        zzi = zzfwqVar8;
        zzfwq zzfwqVar9 = new zzfwq("PULL_DATA", 8, (byte) 9);
        zzj = zzfwqVar9;
        zzfwq zzfwqVar10 = new zzfwq("PACKAGE_NAME", 9, (byte) 10);
        zzk = zzfwqVar10;
        zzfwq zzfwqVar11 = new zzfwq("ACTIVE_NETWORK_STATE", 10, (byte) 11);
        zzl = zzfwqVar11;
        zzfwq zzfwqVar12 = new zzfwq("PUSH_REQUEST", 11, (byte) 12);
        zzm = zzfwqVar12;
        zzfwq zzfwqVar13 = new zzfwq("PUSH_DATA", 12, (byte) 13);
        zzn = zzfwqVar13;
        zzfwq zzfwqVar14 = new zzfwq("UDP_V2_DATAGRAM", 13, (byte) 14);
        zzo = zzfwqVar14;
        zzfwq zzfwqVar15 = new zzfwq("UDP_V2_FAILURE", 14, (byte) 15);
        zzp = zzfwqVar15;
        zzfwq zzfwqVar16 = new zzfwq("HANDSHAKE_START", 15, (byte) 16);
        zzq = zzfwqVar16;
        zzfwq zzfwqVar17 = new zzfwq("HANDSHAKE_ACK", 16, (byte) 17);
        zzr = zzfwqVar17;
        zzfwq zzfwqVar18 = new zzfwq("HANDSHAKE_DONE", 17, (byte) 18);
        zzs = zzfwqVar18;
        zzfwq zzfwqVar19 = new zzfwq("UNKNOWN", 18, (byte) 127);
        zzt = zzfwqVar19;
        zzfwq[] zzfwqVarArr = {zzfwqVar, zzfwqVar2, zzfwqVar3, zzfwqVar4, zzfwqVar5, zzfwqVar6, zzfwqVar7, zzfwqVar8, zzfwqVar9, zzfwqVar10, zzfwqVar11, zzfwqVar12, zzfwqVar13, zzfwqVar14, zzfwqVar15, zzfwqVar16, zzfwqVar17, zzfwqVar18, zzfwqVar19};
        zzw = zzfwqVarArr;
        zzx = EnumEntriesKt.enumEntries(zzfwqVarArr);
        zza = new zzfwp(null);
        zzv = MapsKt.mapOf(TuplesKt.to((byte) 1, zzfwqVar), TuplesKt.to((byte) 2, zzfwqVar2), TuplesKt.to((byte) 3, zzfwqVar3), TuplesKt.to((byte) 4, zzfwqVar4), TuplesKt.to((byte) 5, zzfwqVar5), TuplesKt.to((byte) 6, zzfwqVar6), TuplesKt.to((byte) 7, zzfwqVar7), TuplesKt.to((byte) 8, zzfwqVar8), TuplesKt.to((byte) 9, zzfwqVar9), TuplesKt.to((byte) 10, zzfwqVar10), TuplesKt.to((byte) 11, zzfwqVar11), TuplesKt.to((byte) 12, zzfwqVar12), TuplesKt.to((byte) 13, zzfwqVar13), TuplesKt.to((byte) 14, zzfwqVar14), TuplesKt.to((byte) 15, zzfwqVar15), TuplesKt.to((byte) 16, zzfwqVar16), TuplesKt.to((byte) 17, zzfwqVar17), TuplesKt.to((byte) 18, zzfwqVar18));
    }

    private zzfwq(String str, int i, byte b) {
        this.zzu = b;
    }

    public static zzfwq[] values() {
        return (zzfwq[]) zzw.clone();
    }

    public final byte zza() {
        return this.zzu;
    }
}
