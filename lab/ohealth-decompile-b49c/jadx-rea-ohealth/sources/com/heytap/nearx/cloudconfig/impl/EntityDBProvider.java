package com.heytap.nearx.cloudconfig.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.nearx.cloudconfig.observable.Scheduler;
import com.oplus.aiunit.vision.ConfigTrace;
import com.oplus.aiunit.vision.CoreEntity;
import com.oplus.aiunit.vision.EntityQueryParams;
import com.oplus.aiunit.vision.b2b;
import com.oplus.aiunit.vision.eb3;
import com.oplus.aiunit.vision.ey6;
import com.oplus.aiunit.vision.mr3;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0019\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013*\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u0015J1\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010\u001d\u001a\u00020\t2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001eH\u0002¢\u0006\u0004\b \u0010!J/\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010\t2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010#H\u0003¢\u0006\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010/R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00101R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00102¨\u00063"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/EntityDBProvider;", "Lcom/oplus/aiunit/vision/ey6;", "Lcom/oplus/aiunit/vision/c84;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/lr3;", "configTrace", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/lr3;)V", "", "configId", "", "version", "path", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/oplus/aiunit/vision/hy6;", "queryParams", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/hy6;)Ljava/util/List;", "e", "(Ljava/lang/String;)Ljava/lang/String;", "f", "()V", "g", "d", "c", "selectorKey", "", "selectorValue", "j", "(Ljava/lang/String;Ljava/util/Map;)Ljava/util/List;", "selection", "", "selectionArgs", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/List;", "b", "Ljava/lang/String;", "TAG", "configName", "Landroid/database/sqlite/SQLiteDatabase;", "Landroid/database/sqlite/SQLiteDatabase;", "db", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "queryingCount", "Landroid/content/Context;", "Lcom/oplus/aiunit/vision/lr3;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class EntityDBProvider implements ey6<CoreEntity> {

    /* renamed from: b, reason: from kotlin metadata */
    public final String TAG;

    /* renamed from: c, reason: from kotlin metadata */
    public String configName;

    /* renamed from: d, reason: from kotlin metadata */
    public volatile SQLiteDatabase db;

    /* renamed from: e, reason: from kotlin metadata */
    public final AtomicInteger queryingCount;

    /* renamed from: f, reason: from kotlin metadata */
    public final Context context;

    /* renamed from: g, reason: from kotlin metadata */
    public final ConfigTrace configTrace;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    public static final class a implements Runnable {
        public final /* synthetic */ String j;
        public final /* synthetic */ String k;

        public a(String str, String str2) {
            this.j = str;
            this.k = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            EntityDBProvider.this.configTrace.getDirConfig().i(this.j, 1, new File(this.k));
        }
    }

    public EntityDBProvider(@NotNull Context context, @NotNull ConfigTrace configTrace) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(configTrace, "configTrace");
        this.context = context;
        this.configTrace = configTrace;
        this.TAG = "EntityDBProvider";
        this.configName = e(configTrace.getConfigPath());
        this.queryingCount = new AtomicInteger(0);
    }

    @Override // com.oplus.aiunit.vision.ey6
    public void a(@NotNull String configId, int version, @NotNull String path) {
        File databasePath;
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        Intrinsics.checkParameterIsNotNull(path, "path");
        String strE = e(path);
        if (strE.length() > 0 && !Intrinsics.areEqual(strE, this.configName) && (databasePath = this.context.getDatabasePath(strE)) != null && databasePath.exists()) {
            this.configName = strE;
        } else if (version == -1) {
            Scheduler.INSTANCE.a(new a(configId, path));
        }
        if (this.configTrace.getConfigVersion() == version && Intrinsics.areEqual(this.configTrace.getConfigPath(), path)) {
            return;
        }
        this.configTrace.q(version);
        this.configTrace.o(path);
    }

    public final List<CoreEntity> c(@NotNull EntityQueryParams entityQueryParams) {
        Map<String, String> mapI = entityQueryParams.i();
        if (mapI != null && !mapI.isEmpty()) {
            return j(zzfjs.zzaO, entityQueryParams.i());
        }
        Map<String, String> mapH = entityQueryParams.h();
        return (mapH == null || mapH.isEmpty()) ? h(null, null) : j("LIKE", entityQueryParams.h());
    }

    public final void d() {
        SQLiteDatabase sQLiteDatabase = this.db;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
        }
        this.db = null;
    }

    public final String e(String path) {
        if (path.length() == 0) {
            return "";
        }
        String name = new File(path).getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "File(it).name");
        return name;
    }

    public final void f() {
        if (this.db == null && mr3.a(this.configTrace.getState())) {
            String strE = e(this.configTrace.getConfigPath());
            this.configName = strE;
            if (strE == null || strE.length() == 0) {
                return;
            }
            File databasePath = this.context.getDatabasePath(this.configName);
            if (databasePath == null || databasePath.exists()) {
                g();
            }
        }
    }

    public final void g() {
        if (this.db == null) {
            synchronized (this) {
                try {
                    if (this.db == null) {
                        this.db = new eb3(this.context, this.configName, 1).getWritableDatabase();
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @SuppressLint({"Range"})
    public final List<CoreEntity> h(String selection, String[] selectionArgs) {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabase = this.db;
        Cursor cursorQuery = sQLiteDatabase != null ? sQLiteDatabase.query(com.oplus.nearx.cloudconfig.bean.CoreEntity.TABLE, null, selection, selectionArgs, null, null, null) : null;
        if (cursorQuery == null) {
            return arrayList;
        }
        while (cursorQuery.moveToNext()) {
            String string = cursorQuery.getString(cursorQuery.getColumnIndex("data1"));
            Intrinsics.checkExpressionValueIsNotNull(string, "cursor.getString(cursor.…nIndex(CoreEntity.DATA1))");
            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("data2"));
            Intrinsics.checkExpressionValueIsNotNull(string2, "cursor.getString(cursor.…nIndex(CoreEntity.DATA2))");
            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("data3"));
            Intrinsics.checkExpressionValueIsNotNull(string3, "cursor.getString(cursor.…nIndex(CoreEntity.DATA3))");
            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("data4"));
            Intrinsics.checkExpressionValueIsNotNull(string4, "cursor.getString(cursor.…nIndex(CoreEntity.DATA4))");
            String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("data5"));
            Intrinsics.checkExpressionValueIsNotNull(string5, "cursor.getString(cursor.…nIndex(CoreEntity.DATA5))");
            String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("data6"));
            Intrinsics.checkExpressionValueIsNotNull(string6, "cursor.getString(cursor.…nIndex(CoreEntity.DATA6))");
            String string7 = cursorQuery.getString(cursorQuery.getColumnIndex("data7"));
            Intrinsics.checkExpressionValueIsNotNull(string7, "cursor.getString(cursor.…nIndex(CoreEntity.DATA7))");
            String string8 = cursorQuery.getString(cursorQuery.getColumnIndex("data8"));
            Intrinsics.checkExpressionValueIsNotNull(string8, "cursor.getString(cursor.…nIndex(CoreEntity.DATA8))");
            String string9 = cursorQuery.getString(cursorQuery.getColumnIndex("data9"));
            Intrinsics.checkExpressionValueIsNotNull(string9, "cursor.getString(cursor.…nIndex(CoreEntity.DATA9))");
            String string10 = cursorQuery.getString(cursorQuery.getColumnIndex("data10"));
            Intrinsics.checkExpressionValueIsNotNull(string10, "cursor.getString(cursor.…Index(CoreEntity.DATA10))");
            String string11 = cursorQuery.getString(cursorQuery.getColumnIndex("data11"));
            Intrinsics.checkExpressionValueIsNotNull(string11, "cursor.getString(cursor.…Index(CoreEntity.DATA11))");
            String string12 = cursorQuery.getString(cursorQuery.getColumnIndex("data12"));
            Intrinsics.checkExpressionValueIsNotNull(string12, "cursor.getString(cursor.…Index(CoreEntity.DATA12))");
            String string13 = cursorQuery.getString(cursorQuery.getColumnIndex("data13"));
            Intrinsics.checkExpressionValueIsNotNull(string13, "cursor.getString(cursor.…Index(CoreEntity.DATA13))");
            String string14 = cursorQuery.getString(cursorQuery.getColumnIndex("data14"));
            Intrinsics.checkExpressionValueIsNotNull(string14, "cursor.getString(cursor.…Index(CoreEntity.DATA14))");
            String string15 = cursorQuery.getString(cursorQuery.getColumnIndex("data15"));
            Intrinsics.checkExpressionValueIsNotNull(string15, "cursor.getString(cursor.…Index(CoreEntity.DATA15))");
            String string16 = cursorQuery.getString(cursorQuery.getColumnIndex("data16"));
            Intrinsics.checkExpressionValueIsNotNull(string16, "cursor.getString(cursor.…Index(CoreEntity.DATA16))");
            String string17 = cursorQuery.getString(cursorQuery.getColumnIndex("data17"));
            Intrinsics.checkExpressionValueIsNotNull(string17, "cursor.getString(cursor.…Index(CoreEntity.DATA17))");
            String string18 = cursorQuery.getString(cursorQuery.getColumnIndex("data18"));
            Intrinsics.checkExpressionValueIsNotNull(string18, "cursor.getString(cursor.…Index(CoreEntity.DATA18))");
            String string19 = cursorQuery.getString(cursorQuery.getColumnIndex("data19"));
            Intrinsics.checkExpressionValueIsNotNull(string19, "cursor.getString(cursor.…Index(CoreEntity.DATA19))");
            String string20 = cursorQuery.getString(cursorQuery.getColumnIndex("data20"));
            Intrinsics.checkExpressionValueIsNotNull(string20, "cursor.getString(cursor.…Index(CoreEntity.DATA20))");
            arrayList.add(new CoreEntity(0L, string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, string16, string17, string18, string19, string20));
            cursorQuery = cursorQuery;
        }
        cursorQuery.close();
        return arrayList;
    }

    @NotNull
    public List<CoreEntity> i(@NotNull EntityQueryParams queryParams) {
        Intrinsics.checkParameterIsNotNull(queryParams, "queryParams");
        List<CoreEntity> listEmptyList = CollectionsKt.emptyList();
        try {
            if (!mr3.a(this.configTrace.getState())) {
                return CollectionsKt.emptyList();
            }
            try {
                this.queryingCount.incrementAndGet();
                f();
                List<CoreEntity> listC = c(queryParams);
                List<CoreEntity> list = listC;
                if (list == null || list.isEmpty()) {
                    listC = CollectionsKt.emptyList();
                }
                this.queryingCount.decrementAndGet();
                if (this.queryingCount.get() <= 0) {
                    d();
                }
                return listC;
            } catch (Exception e) {
                b2b.e(b2b.b, this.TAG, "queryEntities error ,message : " + e.getMessage(), null, new Object[0], 4, null);
                this.queryingCount.decrementAndGet();
                if (this.queryingCount.get() <= 0) {
                    d();
                }
                return listEmptyList;
            }
        } finally {
        }
    }

    public final List<CoreEntity> j(String selectorKey, Map<String, String> selectorValue) {
        StringBuilder sb = new StringBuilder();
        sb.append(CollectionsKt.joinToString$default(selectorValue.keySet(), ' ' + selectorKey + " ? and ", null, null, 0, null, new Function1<String, String>() { // from class: com.heytap.nearx.cloudconfig.impl.EntityDBProvider$queryParams$where$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final String invoke(@NotNull String it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                return String.valueOf(it);
            }
        }, 30, null));
        sb.append(' ');
        sb.append(selectorKey);
        sb.append(" ?");
        String string = sb.toString();
        if (!Intrinsics.areEqual(selectorKey, "LIKE")) {
            Object[] array = selectorValue.values().toArray(new String[0]);
            if (array != null) {
                return h(string, (String[]) array);
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        Collection<String> collectionValues = selectorValue.values();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add('%' + ((String) it.next()) + '%');
        }
        Object[] array2 = arrayList.toArray(new String[0]);
        if (array2 != null) {
            return h(string, (String[]) array2);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
