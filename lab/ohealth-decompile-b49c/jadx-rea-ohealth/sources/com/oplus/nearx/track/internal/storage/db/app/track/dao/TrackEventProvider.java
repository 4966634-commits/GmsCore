package com.oplus.nearx.track.internal.storage.db.app.track.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.vision.mpn;
import com.oplus.aiunit.vision.mx9;
import com.oplus.aiunit.vision.ppn;
import com.oplus.aiunit.vision.y32;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.record.TrackBean;
import com.oplus.nearx.track.internal.storage.BaseStorageProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJQ\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ=\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b&\u0010%J!\u0010'\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010%J!\u0010(\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010%J!\u0010)\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010%J!\u0010*\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010%J!\u0010+\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010%¨\u0006,"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/db/app/track/dao/TrackEventProvider;", "Lcom/oplus/nearx/track/internal/storage/BaseStorageProvider;", "<init>", "()V", "", HttpHeaders.METHOD, "arg", "Landroid/os/Bundle;", "extras", NotificationCompat.CATEGORY_CALL, "(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;", "Landroid/net/Uri;", "uri", "", "projection", "selection", "selectionArgs", "sortOrder", "Landroid/database/Cursor;", "query", "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "getType", "(Landroid/net/Uri;)Ljava/lang/String;", "Landroid/content/ContentValues;", "values", "insert", "(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;", "", "delete", "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", "update", "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "", "appId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)Landroid/os/Bundle;", "b", "(JLandroid/os/Bundle;)Landroid/os/Bundle;", "c", "d", "g", "e", "f", CmcdData.STREAMING_FORMAT_HLS, "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class TrackEventProvider extends BaseStorageProvider {
    public final Bundle a(long appId) {
        TrackApi.INSTANCE.h(appId).h();
        return null;
    }

    public final Bundle b(long appId, Bundle extras) {
        TrackApi.INSTANCE.h(appId).y().b(y32.b(extras, "num", 0, 2, null), y32.a(extras, "uploadType", UploadType.TIMING.getUploadType()), y32.a(extras, "dataType", DataType.BIZ.getDataType()));
        return null;
    }

    public final Bundle c(long appId, Bundle extras) {
        TrackBean trackBeanA;
        String strG = y32.g(extras, "trackBean");
        if (strG == null || (trackBeanA = TrackBean.INSTANCE.a(strG)) == null) {
            return null;
        }
        TrackApi.INSTANCE.h(appId).y().c(trackBeanA);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    @Override // android.content.ContentProvider
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bundle call(@NotNull String method, @Nullable String arg, @Nullable Bundle extras) {
        Object objM4889constructorimpl;
        Bundle bundleB;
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
                case -724501404:
                    if (!method.equals("flushCheck")) {
                        bundleB = null;
                        break;
                    } else {
                        bundleB = b(jE, extras);
                        break;
                    }
                case -317506442:
                    if (method.equals("removeEvent")) {
                        bundleB = g(jE, extras);
                        break;
                    }
                    break;
                case -192108878:
                    if (method.equals("queryEvent")) {
                        bundleB = e(jE, extras);
                        break;
                    }
                    break;
                case -127104159:
                    if (method.equals("insertEvent")) {
                        bundleB = d(jE, extras);
                        break;
                    }
                    break;
                case 97532676:
                    if (method.equals("flush")) {
                        bundleB = a(jE);
                        break;
                    }
                    break;
                case 492273155:
                    if (method.equals("updateEventCacheStatus")) {
                        bundleB = h(jE, extras);
                        break;
                    }
                    break;
                case 535020753:
                    if (method.equals("flushWithTrackBean")) {
                        bundleB = c(jE, extras);
                        break;
                    }
                    break;
                case 2064521597:
                    if (method.equals("queryEventCount")) {
                        bundleB = f(jE, extras);
                        break;
                    }
                    break;
                default:
                    bundleB = null;
                    break;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(bundleB);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bundle) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final Bundle d(long appId, Bundle extras) {
        ArrayList<String> arrayListF = y32.f(extras, "eventList");
        if (arrayListF == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = arrayListF.iterator();
        while (it.hasNext()) {
            mx9 mx9VarA = ppn.a.a((String) it.next());
            if (mx9VarA != null) {
                arrayList.add(mx9VarA);
            }
        }
        int iE = TrackApi.INSTANCE.h(appId).w().i().e(arrayList);
        Bundle bundle = new Bundle();
        bundle.putInt(DataCollection.COUNT, iE);
        return bundle;
    }

    @Override // android.content.ContentProvider
    public int delete(@NotNull Uri uri, @Nullable String selection, @Nullable String[] selectionArgs) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return 0;
    }

    public final Bundle e(long appId, Bundle extras) {
        mpn mpnVarI = TrackApi.INSTANCE.h(appId).w().i();
        long jE = y32.e(extras, "startIndex", 0L, 2, null);
        int iB = y32.b(extras, "limit", 0, 2, null);
        int iB2 = y32.b(extras, "eventNetType", 0, 2, null);
        int iB3 = y32.b(extras, "uploadType", 0, 2, null);
        int iB4 = y32.b(extras, "dataType", 0, 2, null);
        int iB5 = y32.b(extras, "eventCacheStatus", 0, 2, null);
        List<mx9> listC = iB4 == -1 ? mpnVarI.c(jE, iB, iB5, ppn.a.b(iB2, iB3)) : mpnVarI.d(jE, iB, iB4, iB5, ppn.a.b(iB2, iB3));
        if (listC == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(ppn.a.f((mx9) it.next()).toString());
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("queryData", arrayList);
        return bundle;
    }

    public final Bundle f(long appId, Bundle extras) {
        int iB = y32.b(extras, "eventNetType", 0, 2, null);
        int iB2 = y32.b(extras, "uploadType", 0, 2, null);
        int iF = TrackApi.INSTANCE.h(appId).w().i().f(y32.b(extras, "dataType", 0, 2, null), ppn.a.b(iB, iB2));
        Bundle bundle = new Bundle();
        bundle.putInt(DataCollection.COUNT, iF);
        return bundle;
    }

    public final Bundle g(long appId, Bundle extras) {
        ArrayList<String> arrayListF = y32.f(extras, "eventList");
        if (arrayListF == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = arrayListF.iterator();
        while (it.hasNext()) {
            mx9 mx9VarA = ppn.a.a((String) it.next());
            if (mx9VarA != null) {
                arrayList.add(mx9VarA);
            }
        }
        int iB = TrackApi.INSTANCE.h(appId).w().i().b(arrayList);
        Bundle bundle = new Bundle();
        bundle.putInt(DataCollection.COUNT, iB);
        return bundle;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NotNull Uri uri) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        return null;
    }

    public final Bundle h(long appId, Bundle extras) {
        List<Long> list;
        int iA = 0;
        int iB = y32.b(extras, "dataType", 0, 2, null);
        mpn mpnVarI = TrackApi.INSTANCE.h(appId).w().i();
        int iB2 = y32.b(extras, "eventCacheStatus", 0, 2, null);
        int iB3 = y32.b(extras, "uploadType", 0, 2, null);
        int iB4 = y32.b(extras, "eventNetType", 0, 2, null);
        long[] jArrC = y32.c(extras, "idList");
        if (jArrC != null && (list = ArraysKt.toList(jArrC)) != null) {
            iA = mpnVarI.a(list, iB2, iB, ppn.a.b(iB4, iB3));
        }
        Bundle bundle = new Bundle();
        bundle.putInt(DataCollection.COUNT, iA);
        return bundle;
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
