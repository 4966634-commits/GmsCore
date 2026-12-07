package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.internal.wear_companion.zzjji;
import com.google.android.gms.internal.wear_companion.zzjjo;

/* loaded from: classes3.dex */
public class zzjji<MessageType extends zzjjo<MessageType, BuilderType>, BuilderType extends zzjji<MessageType, BuilderType>> extends zzjha<MessageType, BuilderType> {
    protected zzjjo zza;
    private final zzjjo zzb;

    public zzjji(MessageType messagetype) {
        this.zzb = messagetype;
        if (messagetype.zzal()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = messagetype.zzao();
    }

    private static void zza(Object obj, Object obj2) {
        zzjlr.zza().zzb(obj.getClass()).zzd(obj, obj2);
    }

    public final void zzM() {
        if (this.zza.zzal()) {
            return;
        }
        zzN();
    }

    public void zzN() {
        zzjjo zzjjoVarZzao = this.zzb.zzao();
        zza(zzjjoVarZzao, this.zza);
        this.zza = zzjjoVarZzao;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjha
    /* renamed from: zzP, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final zzjji zzK() {
        zzjji zzjjiVar = (zzjji) this.zzb.zzaP(zzjjn.zze, null, null);
        zzjjiVar.zza = zzT();
        return zzjjiVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlf
    /* renamed from: zzQ, reason: merged with bridge method [inline-methods] */
    public MessageType zzT() {
        if (!this.zza.zzal()) {
            return (MessageType) this.zza;
        }
        this.zza.zzaq();
        return (MessageType) this.zza;
    }

    public final MessageType zzR() {
        MessageType messagetype = (MessageType) zzT();
        if (messagetype.zzaN()) {
            return messagetype;
        }
        throw new zzjmr(messagetype);
    }

    public final zzjji zzS(zzjjo zzjjoVar) {
        if (!this.zzb.equals(zzjjoVar)) {
            if (!this.zza.zzal()) {
                zzN();
            }
            zza(this.zza, zzjjoVar);
        }
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlh
    public final boolean zzaN() {
        return zzjjo.zzd(this.zza, false);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlh
    public final /* synthetic */ zzjlg zzaO() {
        throw null;
    }
}
