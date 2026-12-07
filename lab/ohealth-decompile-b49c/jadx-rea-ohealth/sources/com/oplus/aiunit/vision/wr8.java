package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthArchiveFile;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001JA\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\t\u0010\nJS\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000eH'¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H'¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H'¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/wr8;", "", "", "ssoid", "docId", "fileId", "name", "", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthArchiveFile;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "filePathList", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "query", "d", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Ljava/util/List;", "list", "", "e", "(Ljava/util/List;)Ljava/util/List;", "file", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthArchiveFileDao.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthArchiveFileDao.kt\ncom/heytap/databaseengineservice/db/dao/healtharchives/HealthArchiveFileDao\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,110:1\n1#2:111\n37#3:112\n36#3,3:113\n*S KotlinDebug\n*F\n+ 1 HealthArchiveFileDao.kt\ncom/heytap/databaseengineservice/db/dao/healtharchives/HealthArchiveFileDao\n*L\n71#1:112\n71#1:113,3\n*E\n"})
/* loaded from: classes8.dex */
public interface wr8 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        @Deprecated
        @Nullable
        public static List<DBHealthArchiveFile> a(@NotNull wr8 wr8Var, @NotNull String ssoid, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<String> list) {
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            return wr8.super.g(ssoid, str, str2, str3, list);
        }
    }

    static CharSequence k(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "?";
    }

    static /* synthetic */ List l(wr8 wr8Var, String str, String str2, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryFileByCondition");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        return wr8Var.i(str, str2, str3, str4);
    }

    @RawQuery
    @Nullable
    List<DBHealthArchiveFile> d(@NotNull SupportSQLiteQuery query);

    @Insert(onConflict = 1)
    @Nullable
    List<Long> e(@NotNull List<DBHealthArchiveFile> list);

    @Nullable
    default List<DBHealthArchiveFile> g(@NotNull String ssoid, @Nullable String docId, @Nullable String fileId, @Nullable String name, @Nullable List<String> filePathList) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        SupportSQLiteQueryBuilder supportSQLiteQueryBuilderBuilder = SupportSQLiteQueryBuilder.INSTANCE.builder(DBHealthArchiveFile.TABLE_NAME);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add("ssoid = ?");
        arrayList2.add(ssoid);
        if (filePathList != null) {
            List<String> list = !filePathList.isEmpty() ? filePathList : null;
            if (list != null) {
                arrayList.add("local_path IN (" + CollectionsKt.joinToString$default(list, Consistents.CONTACT_DOS, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.vr8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return wr8.k((String) obj);
                    }
                }, 30, null) + ")");
                arrayList2.addAll(list);
            }
        }
        if (docId != null) {
            arrayList.add("doc_id = ?");
            arrayList2.add(docId);
        }
        if (fileId != null) {
            arrayList.add("client_file_id = ?");
            arrayList2.add(fileId);
        }
        if (name != null) {
            arrayList.add("file_name = ?");
            arrayList2.add(name);
        }
        if (!arrayList.isEmpty()) {
            supportSQLiteQueryBuilderBuilder.selection(CollectionsKt.joinToString$default(arrayList, " AND ", null, null, 0, null, null, 62, null), arrayList2.toArray(new Object[0]));
        }
        supportSQLiteQueryBuilderBuilder.orderBy("file_index ASC");
        return d(supportSQLiteQueryBuilderBuilder.create());
    }

    @Delete
    int h(@NotNull List<DBHealthArchiveFile> file);

    @Query("SELECT * FROM DBHealthArchiveFile WHERE ssoid = :ssoid AND ( :docId IS NULL OR doc_id= :docId) AND ( :fileId IS NULL OR client_file_id= :fileId) AND ( :name IS NULL OR file_name= :name) ORDER BY file_index ASC")
    @NotNull
    List<DBHealthArchiveFile> i(@NotNull String ssoid, @Nullable String docId, @Nullable String fileId, @Nullable String name);
}
