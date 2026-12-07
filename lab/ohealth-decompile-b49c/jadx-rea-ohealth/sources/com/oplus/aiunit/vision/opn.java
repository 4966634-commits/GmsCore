package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.nearx.track.internal.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00172\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u000e\u0010\rJG\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u000e\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u000e\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u000e\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ=\u0010\u001c\u001a\u00020\u000b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u000e\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/opn;", "Lcom/oplus/aiunit/vision/mpn;", "", "appId", "Landroid/content/Context;", "context", "<init>", "(JLandroid/content/Context;)V", "", "Lcom/oplus/aiunit/vision/mx9;", "data", "", "e", "(Ljava/util/List;)I", "b", "startIndex", "limit", "dataType", "eventCacheStatus", "Ljava/lang/Class;", "clazz", "d", "(JIIILjava/lang/Class;)Ljava/util/List;", "c", "(JIILjava/lang/Class;)Ljava/util/List;", "f", "(ILjava/lang/Class;)I", "ids", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;IILjava/lang/Class;)I", "J", "Landroid/content/Context;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class opn implements mpn {

    /* renamed from: a, reason: from kotlin metadata */
    public final long appId;

    /* renamed from: b, reason: from kotlin metadata */
    public final Context context;

    public opn(long j, @NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.appId = j;
        this.context = context;
    }

    @Override // com.oplus.aiunit.vision.mpn
    public int a(@NotNull List<Long> ids, int eventCacheStatus, int dataType, @NotNull Class<? extends mx9> clazz) {
        Intrinsics.checkParameterIsNotNull(ids, "ids");
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = lpn.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putLongArray("_id", CollectionsKt.toLongArray(ids));
            bundle.putInt("dataType", dataType);
            bundle.putInt("eventCacheStatus", eventCacheStatus);
            ppn ppnVar = ppn.a;
            bundle.putInt("eventNetType", ppnVar.c(clazz));
            bundle.putInt("uploadType", ppnVar.e(clazz));
            Bundle bundleCall = contentResolver.call(uriA, "updateEventCacheStatus", (String) null, bundle);
            if (bundleCall != null) {
                return y32.b(bundleCall, DataCollection.COUNT, 0, 2, null);
            }
            return 0;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th)));
            if (thM4892exceptionOrNullimpl != null) {
                Logger.b(upn.b(), "TrackEventDaoProviderImpl", "updateEventCacheStatus: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
            }
            return 0;
        }
    }

    @Override // com.oplus.aiunit.vision.mpn
    public int b(@NotNull List<? extends mx9> data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        try {
            Result.Companion companion = Result.INSTANCE;
            ArrayList<String> arrayList = new ArrayList<>();
            Iterator<T> it = data.iterator();
            while (it.hasNext()) {
                arrayList.add(ppn.a.f((mx9) it.next()).toString());
            }
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = lpn.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putLong("appId", this.appId);
            bundle.putStringArrayList("eventList", arrayList);
            Bundle bundleCall = contentResolver.call(uriA, "removeEvent", (String) null, bundle);
            if (bundleCall != null) {
                return y32.b(bundleCall, DataCollection.COUNT, 0, 2, null);
            }
            return 0;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th)));
            if (thM4892exceptionOrNullimpl != null) {
                Logger.b(upn.b(), "TrackEventDaoProviderImpl", "removeEvent: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
            }
            return 0;
        }
    }

    @Override // com.oplus.aiunit.vision.mpn
    @Nullable
    public List<mx9> c(long startIndex, int limit, int eventCacheStatus, @NotNull Class<? extends mx9> clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        return d(startIndex, limit, -1, eventCacheStatus, clazz);
    }

    @Override // com.oplus.aiunit.vision.mpn
    @Nullable
    public List<mx9> d(long startIndex, int limit, int dataType, int eventCacheStatus, @NotNull Class<? extends mx9> clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = lpn.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putLong("appId", this.appId);
            bundle.putLong("startIndex", startIndex);
            bundle.putInt("limit", limit);
            bundle.putInt("dataType", dataType);
            ppn ppnVar = ppn.a;
            bundle.putInt("eventNetType", ppnVar.c(clazz));
            bundle.putInt("uploadType", ppnVar.e(clazz));
            bundle.putInt("eventCacheStatus", eventCacheStatus);
            Bundle bundleCall = contentResolver.call(uriA, "queryEvent", (String) null, bundle);
            if (bundleCall != null) {
                Intrinsics.checkExpressionValueIsNotNull(bundleCall, "context.contentResolver.…        }) ?: return null");
                ArrayList<String> arrayListF = y32.f(bundleCall, "queryData");
                if (arrayListF != null && !arrayListF.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = arrayListF.iterator();
                    while (it.hasNext()) {
                        mx9 mx9VarA = ppn.a.a((String) it.next());
                        if (mx9VarA != null) {
                            arrayList.add(mx9VarA);
                        }
                    }
                    return arrayList;
                }
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th)));
            if (thM4892exceptionOrNullimpl != null) {
                Logger.b(upn.b(), "TrackEventDaoProviderImpl", "queryEvent: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
            }
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.mpn
    public int e(@NotNull List<? extends mx9> data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        try {
            Result.Companion companion = Result.INSTANCE;
            ArrayList<String> arrayList = new ArrayList<>();
            Iterator<T> it = data.iterator();
            while (it.hasNext()) {
                arrayList.add(ppn.a.f((mx9) it.next()).toString());
            }
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = lpn.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putLong("appId", this.appId);
            bundle.putStringArrayList("eventList", arrayList);
            Bundle bundleCall = contentResolver.call(uriA, "insertEvent", (String) null, bundle);
            if (bundleCall != null) {
                return y32.b(bundleCall, DataCollection.COUNT, 0, 2, null);
            }
            return 0;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th)));
            if (thM4892exceptionOrNullimpl != null) {
                Logger.b(upn.b(), "TrackEventDaoProviderImpl", "insertEvent: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
            }
            return 0;
        }
    }

    @Override // com.oplus.aiunit.vision.mpn
    public int f(int dataType, @NotNull Class<? extends mx9> clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = this.context.getContentResolver();
            Uri uriA = lpn.INSTANCE.a();
            Bundle bundle = new Bundle();
            bundle.putLong("appId", this.appId);
            bundle.putInt("dataType", dataType);
            ppn ppnVar = ppn.a;
            bundle.putInt("eventNetType", ppnVar.c(clazz));
            bundle.putInt("uploadType", ppnVar.e(clazz));
            Bundle bundleCall = contentResolver.call(uriA, "queryEventCount", (String) null, bundle);
            if (bundleCall != null) {
                return y32.b(bundleCall, DataCollection.COUNT, 0, 2, null);
            }
            return 0;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th)));
            if (thM4892exceptionOrNullimpl != null) {
                Logger.b(upn.b(), "TrackEventDaoProviderImpl", "queryEventCount: error=" + thM4892exceptionOrNullimpl, null, null, 12, null);
            }
            return 0;
        }
    }
}
