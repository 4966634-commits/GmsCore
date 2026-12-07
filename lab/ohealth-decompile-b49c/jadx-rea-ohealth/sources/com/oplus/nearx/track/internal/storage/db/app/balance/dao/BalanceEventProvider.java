package com.oplus.nearx.track.internal.storage.db.app.balance.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.oplus.aiunit.vision.h11;
import com.oplus.aiunit.vision.y32;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.storage.BaseStorageProvider;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceHashCompleteness;
import com.oplus.nearx.track.internal.storage.db.app.balance.entity.BalanceRealtimeCompleteness;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJQ\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ=\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010#J!\u0010%\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010#J!\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b&\u0010#J!\u0010'\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010#J!\u0010(\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010#J!\u0010)\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010#¨\u0006*"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/app/balance/dao/BalanceEventProvider;", "Lcom/oplus/nearx/track/internal/storage/BaseStorageProvider;", "<init>", "()V", "", HttpHeaders.METHOD, "arg", "Landroid/os/Bundle;", "extras", NotificationCompat.CATEGORY_CALL, "(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;", "Landroid/net/Uri;", "uri", "", "projection", "selection", "selectionArgs", "sortOrder", "Landroid/database/Cursor;", "query", "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "getType", "(Landroid/net/Uri;)Ljava/lang/String;", "Landroid/content/ContentValues;", "values", "insert", "(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;", "", "delete", "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", "update", "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "", "appId", "b", "(JLandroid/os/Bundle;)Landroid/os/Bundle;", "c", "d", "f", "e", "g", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class BalanceEventProvider extends BaseStorageProvider {
    public final Bundle a(long appId, Bundle extras) {
        TrackApi.INSTANCE.h(appId).w().e().c();
        return null;
    }

    public final Bundle b(long appId, Bundle extras) {
        TrackApi.INSTANCE.h(appId).w().e().b(y32.e(extras, "eventTime", 0L, 2, null), y32.e(extras, "num", 0L, 2, null), y32.b(extras, "uploadType", 0, 2, null));
        return null;
    }

    public final Bundle c(long appId, Bundle extras) {
        TrackApi.INSTANCE.h(appId).w().e().a(y32.e(extras, "eventTime", 0L, 2, null), y32.e(extras, "num", 0L, 2, null), y32.b(extras, "uploadType", 0, 2, null));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    @Override // android.content.ContentProvider
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bundle call(@NotNull String method, @Nullable String arg, @Nullable Bundle extras) {
        Object objM4889constructorimpl;
        Bundle bundleA;
        Intrinsics.checkParameterIsNotNull(method, "method");
        if (extras == null) {
            return null;
        }
        long jE = y32.e(extras, "appId", 0L, 2, null);
        if (jE == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            switch (method.hashCode()) {
                case -745326395:
                    if (!method.equals("cleanOverdueBalance")) {
                        bundleA = null;
                        break;
                    } else {
                        bundleA = a(jE, extras);
                        break;
                    }
                case -351629298:
                    if (method.equals("queryBalanceRCompleteness")) {
                        bundleA = f(jE, extras);
                        break;
                    }
                    break;
                case 113981328:
                    if (method.equals("insertBalanceCreateCount")) {
                        bundleA = b(jE, extras);
                        break;
                    }
                    break;
                case 856306104:
                    if (method.equals("removeBalance")) {
                        bundleA = g(jE, extras);
                        break;
                    }
                    break;
                case 1359018532:
                    if (method.equals("queryBalanceCompleteness")) {
                        bundleA = d(jE, extras);
                        break;
                    }
                    break;
                case 1655586898:
                    if (method.equals("queryBalanceHashCompleteness")) {
                        bundleA = e(jE, extras);
                        break;
                    }
                    break;
                case 1672553899:
                    if (method.equals("insertBalanceUploadCount")) {
                        bundleA = c(jE, extras);
                        break;
                    }
                    break;
                default:
                    bundleA = null;
                    break;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(bundleA);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bundle) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final Bundle d(long appId, Bundle extras) {
        List<BalanceCompleteness> listG = TrackApi.INSTANCE.h(appId).w().e().g();
        if (listG == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<T> it = listG.iterator();
        while (it.hasNext()) {
            arrayList.add(h11.a.f((BalanceCompleteness) it.next()).toString());
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("queryBalanceCompletenessData", arrayList);
        return bundle;
    }

    @Override // android.content.ContentProvider
    public int delete(@NotNull Uri uri, @Nullable String selection, @Nullable String[] selectionArgs) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return 0;
    }

    public final Bundle e(long appId, Bundle extras) {
        List<BalanceHashCompleteness> listF = TrackApi.INSTANCE.h(appId).w().e().f();
        if (listF == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<T> it = listF.iterator();
        while (it.hasNext()) {
            arrayList.add(h11.a.f((BalanceHashCompleteness) it.next()).toString());
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("queryBalanceHashCompletenessData", arrayList);
        return bundle;
    }

    public final Bundle f(long appId, Bundle extras) {
        List<BalanceRealtimeCompleteness> listD = TrackApi.INSTANCE.h(appId).w().e().d();
        if (listD == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<T> it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add(h11.a.f((BalanceRealtimeCompleteness) it.next()).toString());
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("queryBalanceRCompletenessData", arrayList);
        return bundle;
    }

    public final Bundle g(long appId, Bundle extras) {
        ArrayList<String> arrayListF = y32.f(extras, "balanceList");
        if (arrayListF != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = arrayListF.iterator();
            while (it.hasNext()) {
                BalanceCompleteness balanceCompletenessB = h11.a.b((String) it.next());
                if (balanceCompletenessB != null) {
                    arrayList.add(balanceCompletenessB);
                }
            }
            TrackApi.INSTANCE.h(appId).w().e().e(arrayList);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NotNull Uri uri) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NotNull Uri uri, @Nullable ContentValues values) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NotNull Uri uri, @Nullable String[] projection, @Nullable String selection, @Nullable String[] selectionArgs, @Nullable String sortOrder) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NotNull Uri uri, @Nullable ContentValues values, @Nullable String selection, @Nullable String[] selectionArgs) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return 0;
    }
}
