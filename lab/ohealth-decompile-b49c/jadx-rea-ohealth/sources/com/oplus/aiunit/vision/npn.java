package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.os.SystemClock;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.baselib.database.ITapDatabase;
import com.heytap.baselib.database.TapDatabase;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashWifi;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventRealTime;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventWifi;
import com.oplus.nearx.track.internal.utils.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0001\u001eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJG\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u000e\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J?\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u000e\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u000e\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010\u001e\u001a\u00020\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u000e\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b \u0010\u000fJ\u001d\u0010\"\u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\"\u0010\u000fJ/\u0010&\u001a\u00020\r2\u0006\u0010#\u001a\u00020\r2\u000e\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u00152\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J7\u0010.\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0-0,2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b.\u0010/R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00105¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/npn;", "Lcom/oplus/aiunit/vision/mpn;", "", "appId", "Lcom/heytap/baselib/database/TapDatabase;", "database", "Ljava/io/File;", "databaseFile", "<init>", "(JLcom/heytap/baselib/database/TapDatabase;Ljava/io/File;)V", "", "Lcom/oplus/aiunit/vision/mx9;", "data", "", "e", "(Ljava/util/List;)I", "b", "startIndex", "limit", "dataType", "eventCacheStatus", "Ljava/lang/Class;", "clazz", "d", "(JIIILjava/lang/Class;)Ljava/util/List;", "c", "(JIILjava/lang/Class;)Ljava/util/List;", "f", "(ILjava/lang/Class;)I", "ids", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;IILjava/lang/Class;)I", "j", "eventList", "k", "deleteSize", "", "selection", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(ILjava/lang/Class;Ljava/lang/String;)I", "", "g", "()Z", "beanList", "", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;)Ljava/util/Map;", "Ljava/lang/Object;", "Ljava/lang/Object;", "lock", "J", "Lcom/heytap/baselib/database/TapDatabase;", "Ljava/io/File;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class npn implements mpn {

    /* renamed from: a, reason: from kotlin metadata */
    public final Object lock;

    /* renamed from: b, reason: from kotlin metadata */
    public final long appId;

    /* renamed from: c, reason: from kotlin metadata */
    public final TapDatabase database;

    /* renamed from: d, reason: from kotlin metadata */
    public final File databaseFile;

    public npn(long j, @NotNull TapDatabase database, @NotNull File databaseFile) {
        Intrinsics.checkParameterIsNotNull(database, "database");
        Intrinsics.checkParameterIsNotNull(databaseFile, "databaseFile");
        this.appId = j;
        this.database = database;
        this.databaseFile = databaseFile;
        this.lock = new Object();
    }

    @Override // com.oplus.aiunit.vision.mpn
    public int a(@NotNull List<Long> ids, int eventCacheStatus, int dataType, @NotNull Class<? extends mx9> clazz) {
        Object objM4889constructorimpl;
        int iIntValue;
        Intrinsics.checkParameterIsNotNull(ids, "ids");
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        synchronized (this.lock) {
            try {
                Result.Companion companion = Result.INSTANCE;
                StringBuilder sb = new StringBuilder();
                Iterator<T> it = ids.iterator();
                while (it.hasNext()) {
                    sb.append(((Number) it.next()).longValue());
                    sb.append(Consistents.CONTACT_DOS);
                }
                String strSubstring = sb.substring(0, sb.length() - 1);
                TapDatabase tapDatabase = this.database;
                ContentValues contentValues = new ContentValues();
                contentValues.put("event_cache_status", Integer.valueOf(eventCacheStatus));
                objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf(tapDatabase.c(contentValues, "_id in (" + strSubstring + ')', clazz)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = 0;
            }
            iIntValue = ((Number) objM4889constructorimpl).intValue();
            Unit unit = Unit.INSTANCE;
        }
        return iIntValue;
    }

    @Override // com.oplus.aiunit.vision.mpn
    public int b(@NotNull List<? extends mx9> data) {
        Object objM4889constructorimpl;
        int iIntValue;
        Intrinsics.checkParameterIsNotNull(data, "data");
        if (data.isEmpty()) {
            Logger.b(upn.b(), "TrackRecord", "appId=[" + this.appId + "], delete event data is null or empty.", null, null, 12, null);
            return 0;
        }
        synchronized (this.lock) {
            try {
                Result.Companion companion = Result.INSTANCE;
                StringBuilder sb = new StringBuilder();
                Iterator<T> it = data.iterator();
                while (it.hasNext()) {
                    sb.append(((mx9) it.next()).get_id());
                    sb.append(Consistents.CONTACT_DOS);
                }
                String strSubstring = sb.substring(0, sb.length() - 1);
                this.database.b("_id in (" + strSubstring + ')', data.get(0).getClass());
                objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf(data.size()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = 0;
            }
            iIntValue = ((Number) objM4889constructorimpl).intValue();
            Unit unit = Unit.INSTANCE;
        }
        return iIntValue;
    }

    @Override // com.oplus.aiunit.vision.mpn
    @Nullable
    public List<mx9> c(long startIndex, int limit, int eventCacheStatus, @NotNull Class<? extends mx9> clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        return d(startIndex, limit, -1, eventCacheStatus, clazz);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.List] */
    @Override // com.oplus.aiunit.vision.mpn
    @Nullable
    public List<mx9> d(long startIndex, int limit, int dataType, int eventCacheStatus, @NotNull Class<? extends mx9> clazz) {
        ?? A;
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        Logger.b(upn.b(), "Track.TrackEventDaoImpl", "appId[" + this.appId + "]  queryTrackMetaBeanList start, clazz=" + clazz.getSimpleName() + ", eventCacheStatus:" + eventCacheStatus + " , dataType:" + dataType, null, null, 12, null);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.lock) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("_id >= " + startIndex);
                sb.append(" AND ");
                sb.append("event_cache_status=" + eventCacheStatus);
                if (dataType != -1) {
                    sb.append(" AND ");
                    sb.append("data_type=" + dataType);
                }
                A = this.database.a(new s5f(false, null, sb.toString(), null, null, null, "_id ASC", String.valueOf(limit), 59, null), clazz);
                objectRef.element = A;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return (List) A;
    }

    @Override // com.oplus.aiunit.vision.mpn
    public int e(@NotNull List<? extends mx9> data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        Logger.j(upn.b(), "Track.TrackEventDaoImpl", "insert ITrackEventList:" + data.size(), null, null, 12, null);
        int iK = -1;
        if (data.isEmpty()) {
            return -1;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        synchronized (this.lock) {
            try {
                if (g()) {
                    Logger.j(upn.b(), "Track.TrackEventDaoImpl", "There is not enough space left on the device to store events, so will delete 100 oldest events", null, null, 12, null);
                    if (j(data) > 0) {
                        iK = k(data);
                    }
                } else {
                    iK = k(data);
                }
                intRef.element = iK;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iK;
    }

    @Override // com.oplus.aiunit.vision.mpn
    public int f(int dataType, @NotNull Class<? extends mx9> clazz) {
        int iK;
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        Ref.IntRef intRef = new Ref.IntRef();
        synchronized (this.lock) {
            iK = this.database.k(clazz, "data_type=" + dataType);
            intRef.element = iK;
            Unit unit = Unit.INSTANCE;
        }
        return iK;
    }

    public final boolean g() {
        if (this.databaseFile.exists()) {
            Logger.b(upn.b(), "Track.TrackEventDaoImpl", "database size is:" + (this.databaseFile.length() / 1048576.0f) + 'M', null, null, 12, null);
            if (this.databaseFile.length() >= TrackApi.INSTANCE.h(this.appId).getMaxCacheSize()) {
                return true;
            }
        }
        return false;
    }

    public final Map<Class<? extends mx9>, List<mx9>> h(List<? extends mx9> beanList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (mx9 mx9Var : beanList) {
            Class<?> cls = mx9Var.getClass();
            if (linkedHashMap.containsKey(cls)) {
                Object obj = linkedHashMap.get(cls);
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                ((List) obj).add(mx9Var);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(mx9Var);
                linkedHashMap.put(cls, arrayList);
            }
        }
        return linkedHashMap;
    }

    public final int i(int deleteSize, Class<? extends mx9> clazz, String selection) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            List<? extends mx9> listA = this.database.a(new s5f(false, null, selection, null, null, null, "event_time ASC", String.valueOf(deleteSize), 59, null), clazz);
            objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf(listA != null ? b(listA) : 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = 0;
        }
        return ((Number) objM4889constructorimpl).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int j(List<? extends mx9> data) {
        List listListOf = CollectionsKt.listOf((Object[]) new Class[]{TrackEventHashWifi.class, TrackEventHashAllNet.class, TrackEventWifi.class, TrackEventAllNet.class, TrackEventRealTime.class});
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str = "data_type = " + DataType.TECH.getDataType();
        int i = i(100, data.get(0).getClass(), str);
        for (int i2 = 0; i < 100 && i2 < listListOf.size(); i2++) {
            if (!Intrinsics.areEqual((Class) listListOf.get(i2), data.get(0).getClass())) {
                i += i(100 - i, (Class) listListOf.get(i2), str);
            }
        }
        Logger.b(upn.b(), "TrackRecord", "appId=[" + this.appId + "], deleted [" + i + "] TECH oldest events. 耗时:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms", null, null, 12, null);
        if (i >= 100) {
            return i;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        String str2 = "data_type = " + DataType.BIZ.getDataType();
        int i3 = i(100 - i, data.get(0).getClass(), str2);
        for (int i4 = 0; i3 < 100 && i4 < listListOf.size(); i4++) {
            if (!Intrinsics.areEqual((Class) listListOf.get(i4), data.get(0).getClass())) {
                i3 += i(100 - i3, (Class) listListOf.get(i4), str2);
            }
        }
        Logger.b(upn.b(), "TrackRecord", "appId=[" + this.appId + "], deleted [" + i3 + "] BIZ oldest events. 耗时:" + (SystemClock.elapsedRealtime() - jElapsedRealtime2) + " ms", null, null, 12, null);
        return i3;
    }

    public final int k(List<? extends mx9> eventList) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Iterator<T> it = h(eventList).values().iterator();
            Long[] lArrE = null;
            while (it.hasNext()) {
                lArrE = this.database.e((List) it.next(), ITapDatabase.InsertType.TYPE_INSERT_IGNORE_ON_CONFLICT);
                Logger loggerB = upn.b();
                StringBuilder sb = new StringBuilder();
                sb.append("appId[");
                sb.append(this.appId);
                sb.append("] insertTrackMetaBean array=");
                sb.append(lArrE != null ? lArrE[0] : null);
                Logger.b(loggerB, "Track.TrackEventDaoImpl", sb.toString(), null, null, 12, null);
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf((lArrE == null || lArrE[0].longValue() == -1) ? -1 : eventList.size()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = -1;
        }
        return ((Number) objM4889constructorimpl).intValue();
    }
}
