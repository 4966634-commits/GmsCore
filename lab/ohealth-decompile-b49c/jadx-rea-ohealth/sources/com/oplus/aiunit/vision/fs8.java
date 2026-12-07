package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.room.Update;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthArchiveRecord;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007Jg\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u000f\u0010\u0010J}\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH'¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000e2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH'¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\n2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH'¢\u0006\u0004\b!\u0010\"¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/fs8;", "", "", "ssoid", "docId", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthArchiveRecord;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthArchiveRecord;", "type", "name", "", "tag", "source", "owner", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "docIds", "types", "", "isBasic", "b", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/List;", "", "c", "(Ljava/lang/String;)J", "Landroidx/sqlite/db/SupportSQLiteQuery;", "query", "d", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Ljava/util/List;", "list", "f", "(Ljava/util/List;)Ljava/util/List;", "g", "(Ljava/util/List;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthArchiveRecordDao.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthArchiveRecordDao.kt\ncom/heytap/databaseengineservice/db/dao/healtharchives/HealthArchiveRecordDao\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,195:1\n1#2:196\n37#3:197\n36#3,3:198\n*S KotlinDebug\n*F\n+ 1 HealthArchiveRecordDao.kt\ncom/heytap/databaseengineservice/db/dao/healtharchives/HealthArchiveRecordDao\n*L\n140#1:197\n140#1:198,3\n*E\n"})
/* loaded from: classes8.dex */
public interface fs8 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        @Deprecated
        @Nullable
        public static List<DBHealthArchiveRecord> a(@NotNull fs8 fs8Var, @NotNull String ssoid, @Nullable List<String> list, @Nullable List<String> list2, @Nullable String str, @Nullable Integer num, @Nullable String str2, @Nullable String str3, boolean z) {
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            return fs8.super.b(ssoid, list, list2, str, num, str2, str3, z);
        }
    }

    static CharSequence k(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "?";
    }

    static CharSequence l(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "?";
    }

    static /* synthetic */ List m(fs8 fs8Var, String str, String str2, String str3, String str4, Integer num, String str5, String str6, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryRecordByCondition");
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
        if ((i & 16) != 0) {
            num = null;
        }
        if ((i & 32) != 0) {
            str5 = null;
        }
        if ((i & 64) != 0) {
            str6 = null;
        }
        return fs8Var.h(str, str2, str3, str4, num, str5, str6);
    }

    @Nullable
    default List<DBHealthArchiveRecord> b(@NotNull String ssoid, @Nullable List<String> docIds, @Nullable List<String> types, @Nullable String name, @Nullable Integer tag, @Nullable String source, @Nullable String owner, boolean isBasic) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        SupportSQLiteQueryBuilder supportSQLiteQueryBuilderBuilder = SupportSQLiteQueryBuilder.INSTANCE.builder("DBHealthArchiveRecord");
        if (isBasic) {
            supportSQLiteQueryBuilderBuilder.columns(new String[]{"ssoid", "doc_id", "type", "name", DBHealthArchiveRecord.ARCHIVE_TYPE, "file_source", "image_url", "tag", "original_title", "simplify_title", "client_file_list", "owner", "institute", "gender", "data_created_timestamp", "age", "upload_timestamp", "analysis_timestamp"});
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add("ssoid = ?");
        arrayList2.add(ssoid);
        if (docIds != null) {
            List<String> list = !docIds.isEmpty() ? docIds : null;
            if (list != null) {
                arrayList.add("doc_id IN (" + CollectionsKt.joinToString$default(list, Consistents.CONTACT_DOS, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.ds8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return fs8.l((String) obj);
                    }
                }, 30, null) + ")");
                arrayList2.addAll(list);
            }
        }
        if (types != null) {
            List<String> list2 = types.isEmpty() ? null : types;
            if (list2 != null) {
                arrayList.add("type IN (" + CollectionsKt.joinToString$default(list2, Consistents.CONTACT_DOS, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.es8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return fs8.k((String) obj);
                    }
                }, 30, null) + ")");
                arrayList2.addAll(list2);
            }
        }
        if (name != null) {
            arrayList.add("name = ?");
            arrayList2.add(name);
        }
        if (source != null) {
            arrayList.add("file_source = ?");
            arrayList2.add(source);
        }
        if (tag != null) {
            int iIntValue = tag.intValue();
            arrayList.add("tag = ?");
            arrayList2.add(Integer.valueOf(iIntValue));
        }
        if (Intrinsics.areEqual(owner, "")) {
            arrayList.add("(owner IS NULL OR owner='')");
        } else if (owner != null) {
            arrayList.add("owner = ?");
            arrayList2.add(owner);
        }
        arrayList.add("deleted = 0");
        if (!arrayList.isEmpty()) {
            supportSQLiteQueryBuilderBuilder.selection(CollectionsKt.joinToString$default(arrayList, " AND ", null, null, 0, null, null, 62, null), arrayList2.toArray(new Object[0]));
        }
        supportSQLiteQueryBuilderBuilder.orderBy("data_created_timestamp DESC,upload_timestamp DESC");
        return d(supportSQLiteQueryBuilderBuilder.create());
    }

    @Query("select MAX(modified_timestamp) from DBHealthArchiveRecord where ssoid = :ssoid ")
    long c(@NotNull String ssoid);

    @RawQuery
    @Nullable
    List<DBHealthArchiveRecord> d(@NotNull SupportSQLiteQuery query);

    @Insert(onConflict = 1)
    @Nullable
    List<Long> f(@NotNull List<DBHealthArchiveRecord> list);

    @Update
    int g(@NotNull List<DBHealthArchiveRecord> list);

    @Query("\n        SELECT * FROM DBHealthArchiveRecord \n        WHERE ssoid= :ssoid \n        AND ( :docId IS NULL OR doc_id= :docId) \n        AND ( :type IS NULL OR type= :type) \n        AND (:name IS NULL OR name= :name) \n        AND (:source IS NULL OR file_source= :source) \n        AND (:tag IS NULL OR tag= :tag) \n        AND (:owner IS NULL OR owner= :owner) \n        AND deleted=0 \n        ORDER BY data_created_timestamp DESC,upload_timestamp DESC\n        ")
    @Nullable
    List<DBHealthArchiveRecord> h(@NotNull String ssoid, @Nullable String docId, @Nullable String type, @Nullable String name, @Nullable Integer tag, @Nullable String source, @Nullable String owner);

    @Query("SELECT * FROM DBHealthArchiveRecord WHERE doc_id = :docId AND ssoid= :ssoid")
    @Nullable
    DBHealthArchiveRecord i(@NotNull String ssoid, @NotNull String docId);
}
