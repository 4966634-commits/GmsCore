package com.google.android.gms.internal.wear_companion;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzcff extends SuspendLambda implements Function2 {
    final /* synthetic */ String zza;
    final /* synthetic */ ContentResolver zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcff(String str, ContentResolver contentResolver, Continuation continuation) {
        super(2, continuation);
        this.zza = str;
        this.zzb = contentResolver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcff(this.zza, this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcff) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IllegalArgumentException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            Uri uriWithAppendedPath = Uri.withAppendedPath(ContactsContract.PhoneLookup.ENTERPRISE_CONTENT_FILTER_URI, this.zza);
            Intrinsics.checkNotNullExpressionValue(uriWithAppendedPath, "withAppendedPath(...)");
            Cursor cursorQuery = this.zzb.query(uriWithAppendedPath, zzcfi.zze, null, null, null);
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                String str = zzcfj.zza;
                if (Log.isLoggable(str, 5)) {
                    Iterator<String> it = StringsKt.chunked("No contact info for current caller", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.w(str, it.next());
                    }
                }
                return zzcef.zza;
            }
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("display_name");
            int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("label");
            int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("type");
            zzceg zzcegVar = new zzceg(cursorQuery.getString(columnIndexOrThrow), cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getInt(columnIndexOrThrow3));
            String str2 = zzcfj.zza;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(zzcegVar.toString().length() + 43);
                sb.append("Contact lookup result for current caller : ");
                sb.append(zzcegVar);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            return zzcegVar;
        } catch (Exception e) {
            String str3 = zzcfj.zza;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it3 = StringsKt.chunked("Failed to query contact details for current caller", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str3, it3.next(), e);
                }
            }
            return zzcef.zza;
        }
    }
}
