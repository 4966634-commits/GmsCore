package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.database.Cursor;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.callback.ICommonListener;
import com.heytap.databaseengineservice.db.AppDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/kj5;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class kj5 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/kj5$a;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "ssoid", "Lcom/heytap/databaseengine/callback/ICommonListener;", "listener", "", "b", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;Lcom/heytap/databaseengine/callback/ICommonListener;)V", "uid", "tableName", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/databaseengineservice/db/AppDatabase;)V", "", "c", "(Lcom/heytap/databaseengineservice/db/AppDatabase;)Ljava/util/List;", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDeleteUserDbData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeleteUserDbData.kt\ncom/heytap/databaseengineservice/store/business/restatuserolddata/DeleteUserDbData$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n1869#2,2:96\n*S KotlinDebug\n*F\n+ 1 DeleteUserDbData.kt\ncom/heytap/databaseengineservice/store/business/restatuserolddata/DeleteUserDbData$Companion\n*L\n45#1:96,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.kj5$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @SuppressLint({"Range"})
        public final void a(String uid, String tableName, AppDatabase mDB) {
            try {
                mDB.getOpenHelper().getWritableDatabase().delete(tableName, "ssoid = ?", new String[]{uid});
            } catch (Exception e) {
                wm4.b("DeleteUserDbData", "uid:" + uid + ", table: " + tableName + ", delete e:" + e.getMessage());
            }
        }

        @JvmStatic
        public final void b(@NotNull AppDatabase mDB, @NotNull String ssoid, @NotNull ICommonListener listener) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            Intrinsics.checkNotNullParameter(listener, "listener");
            wm4.c("DeleteUserDbData", "deleteUserDbData start");
            if (!Intrinsics.areEqual(qm.a.b(), ssoid)) {
                wm4.c("DeleteUserDbData", "deleteUserDbData, not valid user");
                xwa.d(listener, 0, Collections.singletonList("deleteUserDbData, not valid user"));
                return;
            }
            List<String> listC = c(mDB);
            wm4.c("DeleteUserDbData", "deleteUserDbData tableNames:" + listC);
            try {
                mDB.getOpenHelper().getWritableDatabase().beginTransaction();
                Iterator<T> it = listC.iterator();
                while (it.hasNext()) {
                    kj5.INSTANCE.a(ssoid, (String) it.next(), mDB);
                }
                mDB.getOpenHelper().getWritableDatabase().setTransactionSuccessful();
                mDB.getOpenHelper().getWritableDatabase().endTransaction();
                wm4.c("DeleteUserDbData", "deleteUserDbData end");
                xwa.d(listener, 0, new ArrayList());
            } catch (Throwable th) {
                mDB.getOpenHelper().getWritableDatabase().endTransaction();
                throw th;
            }
        }

        @JvmStatic
        @SuppressLint({"Range"})
        public final List<String> c(AppDatabase mDB) {
            ArrayList arrayList = new ArrayList();
            try {
                Cursor cursorQuery = mDB.getOpenHelper().getReadableDatabase().query("select tbl_name from sqlite_master where type = 'table'");
                try {
                    Cursor cursor = cursorQuery;
                    if (cursor.moveToFirst()) {
                        do {
                            String string = cursor.getString(cursor.getColumnIndex("tbl_name"));
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            arrayList.add(string);
                        } while (cursor.moveToNext());
                    }
                    cursor.close();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursorQuery, null);
                    return arrayList;
                } finally {
                }
            } catch (Exception e) {
                wm4.b("DeleteUserDbData", "getAllTableNames e:" + e.getMessage());
                return arrayList;
            }
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final void a(@NotNull AppDatabase appDatabase, @NotNull String str, @NotNull ICommonListener iCommonListener) {
        INSTANCE.b(appDatabase, str, iCommonListener);
    }
}
