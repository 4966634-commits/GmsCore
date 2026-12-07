package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.system.ErrnoException;
import android.util.Log;
import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import com.google.android.libraries.wear.companion.watch.screeninfo.ScreenDimensions;
import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes3.dex */
public final class zziif implements zziiu {
    public static final zziid zza = new zziid(null);
    private static final String zze;
    private final Context zzb;
    private final CoroutineDispatcher zzc;
    private int zzd;

    static {
        String strZzb = zzbne.zzb("WFPhotosExtractor");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zziif(Context context, CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.zzb = context;
        this.zzc = mainDispatcher;
    }

    @Override // com.google.android.gms.internal.wear_companion.zziiu
    public final Object zza(int i, List list, ScreenDimensions screenDimensions, Continuation continuation) throws IOException, ErrnoException {
        ArrayList arrayList = new ArrayList();
        int iCoerceAtLeast = RangesKt.coerceAtLeast(screenDimensions.getHeightPixels(), screenDimensions.getWidthPixels());
        this.zzd = 0;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            Context context = this.zzb;
            zzche zzcheVar = zzche.zza;
            Bitmap bitmapZzl = zzcheVar.zzl(uri, context, iCoerceAtLeast);
            if (bitmapZzl != null) {
                byte[] bArrZzd = zzcheVar.zzd(zzcheVar.zzh(bitmapZzl), 80);
                String strZzj = zzcheVar.zzj(ArraysKt.plus(bArrZzd, (byte) i), MessageDigestAlgorithms.SHA_1);
                this.zzd += bArrZzd.length;
                Boxing.boxBoolean(arrayList.add(new WatchFacesModel.PhotoInfo(strZzj, zzc(bArrZzd))));
            } else {
                String str = zze;
                if (Log.isLoggable(str, 6)) {
                    Iterator<String> it2 = StringsKt.chunked("Null image received", 4064 - str.length()).iterator();
                    while (it2.hasNext()) {
                        Log.e(str, it2.next());
                    }
                }
            }
        }
        String str2 = zze;
        if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
            int i2 = this.zzd;
            int size = arrayList.size();
            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 32 + String.valueOf(size).length() + 7);
            sb.append("getTotalSelectedPhotosSize=");
            sb.append(i2);
            sb.append(" for ");
            sb.append(size);
            sb.append(" photos");
            Iterator<String> it3 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it3.hasNext()) {
                Log.d(str2, it3.next());
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.wear_companion.zziiu
    public final int zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.wear_companion.zziiu
    public final RecyclableDrawable zzc(byte[] byteArray) {
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        Context context = this.zzb;
        zzche zzcheVar = zzche.zza;
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return new zzciu(new zziie(zzcheVar.zzg(byteArray, resources), null), this.zzc);
    }
}
