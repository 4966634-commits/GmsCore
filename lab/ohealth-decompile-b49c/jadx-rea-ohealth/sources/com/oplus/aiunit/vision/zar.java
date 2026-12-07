package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.o;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgr;
import com.oplus.aiunit.vision.zar;

/* loaded from: classes3.dex */
public class zar<MessageType extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o<MessageType, BuilderType>, BuilderType extends zar<MessageType, BuilderType>> extends x1r<MessageType, BuilderType> {
    public final com.google.android.gms.internal.mlkit_vision_barcode_bundled.o i;
    public com.google.android.gms.internal.mlkit_vision_barcode_bundled.o j;

    public zar(MessageType messagetype) {
        this.i = messagetype;
        if (messagetype.y()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.j = messagetype.k();
    }

    public static void d(Object obj, Object obj2) {
        zjr.a().b(obj.getClass()).c(obj, obj2);
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final zar clone() {
        zar zarVar = (zar) this.i.B(5, null, null);
        zarVar.j = zzk();
        return zarVar;
    }

    public final zar f(com.google.android.gms.internal.mlkit_vision_barcode_bundled.o oVar) {
        if (!this.i.equals(oVar)) {
            if (!this.j.y()) {
                k();
            }
            d(this.j, oVar);
        }
        return this;
    }

    @Override // com.oplus.aiunit.vision.sir
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final MessageType zzj() {
        MessageType messagetype = (MessageType) zzk();
        if (com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.x(messagetype, true)) {
            return messagetype;
        }
        throw new zzgr(messagetype);
    }

    @Override // com.oplus.aiunit.vision.sir
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public MessageType zzk() {
        if (!this.j.y()) {
            return (MessageType) this.j;
        }
        this.j.t();
        return (MessageType) this.j;
    }

    public final void j() {
        if (this.j.y()) {
            return;
        }
        k();
    }

    public void k() {
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o oVarK = this.i.k();
        d(oVarK, this.j);
        this.j = oVarK;
    }

    @Override // com.oplus.aiunit.vision.bjr
    public final boolean zzad() {
        return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.x(this.j, false);
    }
}
