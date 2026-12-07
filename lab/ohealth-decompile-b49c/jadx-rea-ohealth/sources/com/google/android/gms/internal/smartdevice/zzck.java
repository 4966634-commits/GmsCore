package com.google.android.gms.internal.smartdevice;

import com.google.android.gms.internal.smartdevice.zzck;
import com.google.android.gms.internal.smartdevice.zzcp;

/* loaded from: classes3.dex */
public class zzck<MessageType extends zzcp<MessageType, BuilderType>, BuilderType extends zzck<MessageType, BuilderType>> extends zzbf<MessageType, BuilderType> {
    protected zzcp zza;
    private final zzcp zzb;

    public zzck(MessageType messagetype) {
        this.zzb = messagetype;
        if (messagetype.zzC()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = messagetype.zzk();
    }

    private static void zzj(Object obj, Object obj2) {
        zzdz.zza().zzb(obj.getClass()).zzf(obj, obj2);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbf
    /* renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzck clone() {
        zzck zzckVar = (zzck) this.zzb.dynamicMethod(zzco.NEW_BUILDER, null, null);
        zzckVar.zza = zze();
        return zzckVar;
    }

    public final zzck zzc(zzcp zzcpVar) {
        if (!this.zzb.equals(zzcpVar)) {
            if (!this.zza.zzC()) {
                zzh();
            }
            zzj(this.zza, zzcpVar);
        }
        return this;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzdq
    /* renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public MessageType zze() {
        if (!this.zza.zzC()) {
            return (MessageType) this.zza;
        }
        this.zza.zzx();
        return (MessageType) this.zza;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzds
    public final /* synthetic */ zzdr zzf() {
        throw null;
    }

    public final void zzg() {
        if (this.zza.zzC()) {
            return;
        }
        zzh();
    }

    public void zzh() {
        zzcp zzcpVarZzk = this.zzb.zzk();
        zzj(zzcpVarZzk, this.zza);
        this.zza = zzcpVarZzk;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzds
    public final boolean zzi() {
        return zzcp.zzB(this.zza, false);
    }
}
