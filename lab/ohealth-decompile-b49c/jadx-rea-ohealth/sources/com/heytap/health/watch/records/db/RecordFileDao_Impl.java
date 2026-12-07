package com.heytap.health.watch.records.db;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.provider.FontsContractCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.accessory.file.model.Constant;
import com.heytap.health.watch.records.db.RecordFileDao_Impl;
import com.oplus.aiunit.vision.RecordFileDbBean;
import com.oplus.aiunit.vision.yig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/watch/records/db/RecordFileDao_Impl;", "Lcom/oplus/aiunit/vision/yig;", "Landroidx/room/RoomDatabase;", "__db", "<init>", "(Landroidx/room/RoomDatabase;)V", "Lcom/oplus/aiunit/vision/gjg;", "record", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/gjg;)V", "", "uniqueFlag", "", "pageSize", TypedValues.CycleType.S_WAVE_OFFSET, "", "e", "(Ljava/lang/String;II)Ljava/util/List;", "", "fileId", "c", "(Ljava/lang/String;J)Lcom/oplus/aiunit/vision/gjg;", "delete", "(Ljava/lang/String;)V", "b", "(Ljava/lang/String;J)V", "Landroidx/room/RoomDatabase;", "Landroidx/room/EntityInsertAdapter;", "Landroidx/room/EntityInsertAdapter;", "__insertAdapterOfRecordFileDbBean", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class RecordFileDao_Impl implements yig {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RoomDatabase __db;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EntityInsertAdapter<RecordFileDbBean> __insertAdapterOfRecordFileDbBean;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watch/records/db/RecordFileDao_Impl$a;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.records.db.RecordFileDao_Impl$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<KClass<?>> a() {
            return CollectionsKt.emptyList();
        }

        public Companion() {
        }
    }

    public RecordFileDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfRecordFileDbBean = new EntityInsertAdapter<RecordFileDbBean>() { // from class: com.heytap.health.watch.records.db.RecordFileDao_Impl.1
            @Override // androidx.room.EntityInsertAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, RecordFileDbBean entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo4747bindText(1, entity.getUniqueFlag());
                statement.mo4745bindLong(2, entity.getFileId());
                statement.mo4747bindText(3, entity.getFileMd5());
                statement.mo4747bindText(4, entity.getFileName());
                statement.mo4745bindLong(5, entity.getFileSize());
                statement.mo4745bindLong(6, entity.getModifyTime());
                statement.mo4747bindText(7, entity.getPath());
                statement.mo4745bindLong(8, entity.getIsDownloaded() ? 1L : 0L);
                String uri = entity.getUri();
                if (uri == null) {
                    statement.mo4746bindNull(9);
                } else {
                    statement.mo4747bindText(9, uri);
                }
            }

            @Override // androidx.room.EntityInsertAdapter
            public String createQuery() {
                return "INSERT OR REPLACE INTO `RecordFileDbBean` (`unique_flag`,`file_id`,`fileMd5`,`fileName`,`fileSize`,`modifyTime`,`path`,`isDownloaded`,`uri`) VALUES (?,?,?,?,?,?,?,?,?)";
            }
        };
    }

    public static final Unit j(String str, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            sQLiteStatementPrepare.mo4747bindText(1, str2);
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final Unit k(String str, String str2, long j, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            sQLiteStatementPrepare.mo4747bindText(1, str2);
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final Unit l(RecordFileDao_Impl recordFileDao_Impl, RecordFileDbBean recordFileDbBean, SQLiteConnection _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        recordFileDao_Impl.__insertAdapterOfRecordFileDbBean.insert(_connection, (SQLiteConnection) recordFileDbBean);
        return Unit.INSTANCE;
    }

    public static final List m(String str, String str2, int i, int i2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            sQLiteStatementPrepare.mo4747bindText(1, str2);
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "unique_flag");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, FontsContractCompat.Columns.FILE_ID);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fileMd5");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fileName");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, Constant.FILE_SIZE);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modifyTime");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "path");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isDownloaded");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "uri");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                RecordFileDbBean recordFileDbBean = new RecordFileDbBean();
                recordFileDbBean.q(sQLiteStatementPrepare.getText(columnIndexOrThrow));
                recordFileDbBean.k(sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                recordFileDbBean.l(sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                recordFileDbBean.m(sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                recordFileDbBean.n((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                recordFileDbBean.o(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                recordFileDbBean.p(sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                recordFileDbBean.j(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)) != 0);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow9)) {
                    recordFileDbBean.r(null);
                } else {
                    recordFileDbBean.r(sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                }
                arrayList.add(recordFileDbBean);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final RecordFileDbBean n(String str, String str2, long j, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        boolean z = true;
        try {
            sQLiteStatementPrepare.mo4747bindText(1, str2);
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "unique_flag");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, FontsContractCompat.Columns.FILE_ID);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fileMd5");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "fileName");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, Constant.FILE_SIZE);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modifyTime");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "path");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isDownloaded");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "uri");
            RecordFileDbBean recordFileDbBean = null;
            if (sQLiteStatementPrepare.step()) {
                RecordFileDbBean recordFileDbBean2 = new RecordFileDbBean();
                recordFileDbBean2.q(sQLiteStatementPrepare.getText(columnIndexOrThrow));
                recordFileDbBean2.k(sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                recordFileDbBean2.l(sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                recordFileDbBean2.m(sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                recordFileDbBean2.n((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                recordFileDbBean2.o(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                recordFileDbBean2.p(sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                if (((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)) == 0) {
                    z = false;
                }
                recordFileDbBean2.j(z);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow9)) {
                    recordFileDbBean2.r(null);
                } else {
                    recordFileDbBean2.r(sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                }
                recordFileDbBean = recordFileDbBean2;
            }
            sQLiteStatementPrepare.close();
            return recordFileDbBean;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.yig
    public void a(@NotNull final RecordFileDbBean record) {
        Intrinsics.checkNotNullParameter(record, "record");
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.djg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecordFileDao_Impl.l(this.i, record, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yig
    public void b(@NotNull final String uniqueFlag, final long fileId) {
        Intrinsics.checkNotNullParameter(uniqueFlag, "uniqueFlag");
        final String str = "DELETE FROM RecordFileDbBean WHERE unique_flag = ? AND file_Id =?";
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.cjg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecordFileDao_Impl.k(str, uniqueFlag, fileId, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yig
    @Nullable
    public RecordFileDbBean c(@NotNull final String uniqueFlag, final long fileId) {
        Intrinsics.checkNotNullParameter(uniqueFlag, "uniqueFlag");
        final String str = "SELECT * FROM RecordFileDbBean WHERE  unique_flag=? AND file_Id =?";
        return (RecordFileDbBean) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bjg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecordFileDao_Impl.n(str, uniqueFlag, fileId, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yig
    public void delete(@NotNull final String uniqueFlag) {
        Intrinsics.checkNotNullParameter(uniqueFlag, "uniqueFlag");
        final String str = "DELETE FROM RecordFileDbBean WHERE unique_flag = ?";
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ajg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecordFileDao_Impl.j(str, uniqueFlag, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yig
    @Nullable
    public List<RecordFileDbBean> e(@NotNull final String uniqueFlag, final int pageSize, final int offset) {
        Intrinsics.checkNotNullParameter(uniqueFlag, "uniqueFlag");
        final String str = "SELECT * FROM RecordFileDbBean WHERE  unique_flag=? ORDER BY rowid DESC LIMIT ? OFFSET ? ";
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ejg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecordFileDao_Impl.m(str, uniqueFlag, pageSize, offset, (SQLiteConnection) obj);
            }
        });
    }
}
