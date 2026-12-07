package com.google.android.gms.internal.wearable_oem;

import com.google.android.gms.internal.wearable_oem.zzcn;
import com.google.android.gms.internal.wearable_oem.zzcr;

/* loaded from: classes3.dex */
public class zzcn<MessageType extends zzcr<MessageType, BuilderType>, BuilderType extends zzcn<MessageType, BuilderType>> extends zzbg<MessageType, BuilderType> {
    protected zzcr zza;
    private final zzcr zzb;

    public zzcn(MessageType messagetype) {
        this.zzb = messagetype;
        if (messagetype.zzL()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = messagetype.zzN();
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzdy
    public final boolean zzag() {
        return zzcr.zzb(this.zza, false);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzdy
    public final /* bridge */ /* synthetic */ zzdx zzah() {
        throw null;
    }

    public final void zzq() {
        if (this.zza.zzL()) {
            return;
        }
        zzr();
    }

    public void zzr() {
        zzcr zzcrVarZzN = this.zzb.zzN();
        zzef.zza().zzb(zzcrVarZzN.getClass()).zzd(zzcrVarZzN, this.zza);
        this.zza = zzcrVarZzN;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbg
    /* renamed from: zzt, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final zzcn zzo() {
        zzcn zzcnVar = (zzcn) this.zzb.zzG(5, null, null);
        zzcnVar.zza = zzw();
        return zzcnVar;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzdw
    /* renamed from: zzu, reason: merged with bridge method [inline-methods] */
    public MessageType zzw() {
        if (!this.zza.zzL()) {
            return (MessageType) this.zza;
        }
        this.zza.zzP();
        return (MessageType) this.zza;
    }

    public final MessageType zzv() {
        MessageType messagetype = (MessageType) zzw();
        if (messagetype.zzag()) {
            return messagetype;
        }
        throw new zzes(messagetype);
    }
}
