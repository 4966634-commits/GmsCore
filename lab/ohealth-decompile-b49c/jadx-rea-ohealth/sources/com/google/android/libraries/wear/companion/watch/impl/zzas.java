package com.google.android.libraries.wear.companion.watch.impl;

import android.bluetooth.BluetoothAdapter;
import com.google.android.gms.internal.wear_companion.zzblx;
import com.google.android.gms.internal.wear_companion.zzbrn;
import com.google.android.gms.internal.wear_companion.zzbto;
import com.google.android.gms.internal.wear_companion.zzbvt;
import com.google.android.gms.internal.wear_companion.zzbxj;
import com.google.android.gms.internal.wear_companion.zzdbb;
import com.google.android.gms.internal.wear_companion.zzdrc;
import com.google.android.gms.internal.wear_companion.zzfrd;
import com.google.android.gms.internal.wear_companion.zzfzk;
import com.google.android.gms.internal.wear_companion.zzhwf;
import com.google.android.gms.internal.wear_companion.zzhwq;
import com.google.android.gms.internal.wear_companion.zzhxz;
import com.google.android.gms.internal.wear_companion.zzhyg;
import com.google.android.gms.internal.wear_companion.zziic;
import com.google.android.gms.internal.wear_companion.zzilr;
import com.google.android.gms.internal.wear_companion.zzimv;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes4.dex */
final class zzas extends ContinuationImpl {
    zzbvt zzA;
    zzimv zzB;
    zzbto zzC;
    zzdbb zzD;
    String zzE;
    String zzF;
    zzblx zzG;
    BluetoothAdapter zzH;
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    Object zze;
    Object zzf;
    Object zzg;
    Object zzh;
    Object zzi;
    Object zzj;
    Object zzk;
    /* synthetic */ Object zzl;
    final /* synthetic */ zzbr zzm;
    int zzn;
    String zzo;
    zzdrc zzp;
    zzhxz zzq;
    zzhwq zzr;
    zziic zzs;
    zzhwf zzt;
    zzbxj zzu;
    zzfzk zzv;
    zzhyg zzw;
    zzilr zzx;
    zzbrn zzy;
    zzfrd zzz;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzas(zzbr zzbrVar, Continuation continuation) {
        super(continuation);
        this.zzm = zzbrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzl = obj;
        this.zzn |= Integer.MIN_VALUE;
        return this.zzm.zzE(null, null, this);
    }
}
