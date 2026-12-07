package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzgpj implements com.google.android.libraries.wear.companion.setup.model.zza {
    private static final zzgpg zza = new zzgpg(null);
    private static final String zzc;
    private final zzgoy zzb;

    static {
        String strZzb = zzbne.zzb("ConnectionTypeModel");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzgpj(zzgoy connectionTypeDao) {
        Intrinsics.checkNotNullParameter(connectionTypeDao, "connectionTypeDao");
        this.zzb = connectionTypeDao;
    }

    @Override // com.google.android.libraries.wear.companion.setup.model.zza
    public final Object zza(String str, ConnectionType connectionType, Continuation continuation) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str2 = zzc;
        if (Log.isLoggable(str2, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(connectionType).length() + 35 + String.valueOf(lowerCase).length());
            sb.append("Setting ConnectionType: ");
            sb.append(connectionType);
            sb.append(" for node: ");
            sb.append(lowerCase);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        Object objZza = this.zzb.zza(new zzgpf(lowerCase, connectionType), continuation);
        return objZza == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZza : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.libraries.wear.companion.setup.model.zza
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(String str, Continuation continuation) {
        zzgpi zzgpiVar;
        String str2;
        if (continuation instanceof zzgpi) {
            zzgpiVar = (zzgpi) continuation;
            int i = zzgpiVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgpiVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzgpiVar = new zzgpi(this, continuation);
            }
        }
        Object objZzb = zzgpiVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgpiVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzb);
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            zzgoy zzgoyVar = this.zzb;
            zzgpiVar.zzd = lowerCase;
            zzgpiVar.zzc = 1;
            objZzb = zzgoyVar.zzb(lowerCase, zzgpiVar);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = lowerCase;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = zzgpiVar.zzd;
            ResultKt.throwOnFailure(objZzb);
        }
        zzgpf zzgpfVar = (zzgpf) objZzb;
        String str3 = zzc;
        if (Log.isLoggable(str3, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(zzgpfVar).length() + 41 + String.valueOf(str2).length());
            sb.append("Fetched ConnectionTypeEntity: ");
            sb.append(zzgpfVar);
            sb.append(" for node: ");
            sb.append(str2);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
            while (it.hasNext()) {
                Log.i(str3, it.next());
            }
        }
        if (zzgpfVar != null) {
            return zzgpfVar.zzb;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.libraries.wear.companion.setup.model.zza
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(List list, Continuation continuation) {
        zzgph zzgphVar;
        if (continuation instanceof zzgph) {
            zzgphVar = (zzgph) continuation;
            int i = zzgphVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgphVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzgphVar = new zzgph(this, continuation);
            }
        }
        Object objZzc = zzgphVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgphVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzc);
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                arrayList.add(lowerCase);
            }
            zzgoy zzgoyVar = this.zzb;
            zzgphVar.zzc = 1;
            objZzc = zzgoyVar.zzc(arrayList, zzgphVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzc);
        }
        int iIntValue = ((Number) objZzc).intValue();
        String str = zzc;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(iIntValue).length() + 31);
            sb.append("Removed ");
            sb.append(iIntValue);
            sb.append(" ConnectionTypeEntities");
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str, it2.next());
            }
        }
        return Unit.INSTANCE;
    }
}
