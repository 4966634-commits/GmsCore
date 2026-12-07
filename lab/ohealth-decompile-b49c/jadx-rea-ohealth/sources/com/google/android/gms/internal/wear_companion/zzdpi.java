package com.google.android.gms.internal.wear_companion;

import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Log;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
public final class zzdpi implements Camera.PreviewCallback {
    final /* synthetic */ Ref.LongRef zza;
    final /* synthetic */ Ref.BooleanRef zzb;
    final /* synthetic */ zzdpn zzc;
    final /* synthetic */ ProducerScope zzd;

    public zzdpi(Ref.LongRef longRef, Ref.BooleanRef booleanRef, zzdpn zzdpnVar, ProducerScope producerScope) {
        this.zza = longRef;
        this.zzb = booleanRef;
        this.zzc = zzdpnVar;
        this.zzd = producerScope;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public final void onPreviewFrame(byte[] bArr, Camera c) {
        Camera.Size previewSize;
        Rect rect;
        Camera.Parameters parameters;
        Intrinsics.checkNotNullParameter(c, "c");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Ref.LongRef longRef = this.zza;
        if (jCurrentTimeMillis - longRef.element >= 300 || !this.zzb.element) {
            longRef.element = System.currentTimeMillis();
            this.zzb.element = true;
            zzdpn zzdpnVar = this.zzc;
            synchronized (zzdpnVar.zzf) {
                Camera cameraZzf = zzdpnVar.zzf();
                previewSize = (cameraZzf == null || (parameters = cameraZzf.getParameters()) == null) ? null : parameters.getPreviewSize();
            }
            if (previewSize == null || bArr == null) {
                CoroutineScopeKt.cancel$default(this.zzd, "Camera closed", null, 2, null);
                return;
            }
            zzdpn zzdpnVar2 = this.zzc;
            synchronized (zzdpnVar2.zzg) {
                rect = zzdpnVar2.zzj;
            }
            if (rect == null) {
                return;
            }
            Object objTrySendBlocking = ChannelsKt.trySendBlocking(this.zzd, new Triple(bArr, previewSize, rect));
            if (objTrySendBlocking instanceof ChannelResult.Failed) {
                ChannelResult.m6382exceptionOrNullimpl(objTrySendBlocking);
                String[] strArr = zzdpn.zzm;
                if (Log.isLoggable(strArr[0], 6)) {
                    for (String str : StringsKt.chunked("Failed to process frame, the flow may have already been canceled", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.e(strArr[0], sb.toString());
                    }
                }
            }
            ChannelResult.m6378boximpl(objTrySendBlocking);
        }
    }
}
