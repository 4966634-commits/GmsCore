package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.EntityUpsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.accessory.pair.provider.ProtocolEventManager;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDao_Impl;
import com.oplus.aiunit.vision.db4;
import com.oplus.aiunit.vision.dc4;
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

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001.B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\nJ+\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u000b2\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ+\u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u000b2\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u0018J%\u0010\u001f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\"J!\u0010#\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b%\u0010$J\u0019\u0010&\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b(\u0010'J#\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b+\u0010,J#\u0010+\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b+\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0006008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u0006048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0006048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00106R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00060:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/db/CreationDao_Impl;", "Lcom/oplus/aiunit/vision/db4;", "Landroidx/room/RoomDatabase;", "__db", "<init>", "(Landroidx/room/RoomDatabase;)V", "Lcom/oplus/aiunit/vision/dc4;", "record", "", "o", "(Lcom/oplus/aiunit/vision/dc4;)V", "", "records", "", "j", "(Ljava/util/List;)I", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/dc4;)I", CmcdData.OBJECT_TYPE_MANIFEST, "r", "type", "", "macAddress", "w", "(ILjava/lang/String;)Ljava/util/List;", "uniqueFlag", CmcdData.STREAM_TYPE_LIVE, "(ILjava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/dc4;", "v", "q", "packageName", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/dc4;", "k", "()I", "x", "(ILjava/lang/String;)I", "t", "u", "(Ljava/lang/String;)I", "y", "n", "(Ljava/lang/String;)Ljava/util/List;", "delete", "(Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/room/RoomDatabase;", "Landroidx/room/EntityInsertAdapter;", "b", "Landroidx/room/EntityInsertAdapter;", "__insertAdapterOfCreationRecord", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "c", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "__deleteAdapterOfCreationRecord", "d", "__updateAdapterOfCreationRecord", "Landroidx/room/EntityUpsertAdapter;", "e", "Landroidx/room/EntityUpsertAdapter;", "__upsertAdapterOfCreationRecord", "f", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CreationDao_Impl implements db4 {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RoomDatabase __db;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EntityInsertAdapter<dc4> __insertAdapterOfCreationRecord;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EntityDeleteOrUpdateAdapter<dc4> __deleteAdapterOfCreationRecord;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EntityDeleteOrUpdateAdapter<dc4> __updateAdapterOfCreationRecord;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EntityUpsertAdapter<dc4> __upsertAdapterOfCreationRecord;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/db/CreationDao_Impl$a;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDao_Impl$a, reason: from kotlin metadata */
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

    public CreationDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfCreationRecord = new EntityInsertAdapter<dc4>() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDao_Impl.1
            @Override // androidx.room.EntityInsertAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, dc4 entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String macAddress = entity.a;
                Intrinsics.checkNotNullExpressionValue(macAddress, "macAddress");
                statement.mo4747bindText(1, macAddress);
                String uniqueFlag = entity.b;
                Intrinsics.checkNotNullExpressionValue(uniqueFlag, "uniqueFlag");
                statement.mo4747bindText(2, uniqueFlag);
                String zipFile = entity.c;
                Intrinsics.checkNotNullExpressionValue(zipFile, "zipFile");
                statement.mo4747bindText(3, zipFile);
                String str = entity.d;
                if (str == null) {
                    statement.mo4746bindNull(4);
                } else {
                    statement.mo4747bindText(4, str);
                }
                String str2 = entity.e;
                if (str2 == null) {
                    statement.mo4746bindNull(5);
                } else {
                    statement.mo4747bindText(5, str2);
                }
                statement.mo4745bindLong(6, entity.f ? 1L : 0L);
                statement.mo4745bindLong(7, entity.g);
                statement.mo4745bindLong(8, entity.h);
                String str3 = entity.i;
                if (str3 == null) {
                    statement.mo4746bindNull(9);
                } else {
                    statement.mo4747bindText(9, str3);
                }
                statement.mo4745bindLong(10, entity.j ? 1L : 0L);
                String str4 = entity.k;
                if (str4 == null) {
                    statement.mo4746bindNull(11);
                } else {
                    statement.mo4747bindText(11, str4);
                }
                statement.mo4745bindLong(12, entity.l ? 1L : 0L);
            }

            @Override // androidx.room.EntityInsertAdapter
            public String createQuery() {
                return "INSERT OR REPLACE INTO `CreationRecord` (`mac_address`,`unique_flag`,`zip_file`,`preview`,`originImg`,`isCurrent`,`position`,`type`,`remark`,`isDelete`,`packageName`,`isLinkageTemplate`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.__deleteAdapterOfCreationRecord = new EntityDeleteOrUpdateAdapter<dc4>() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDao_Impl.2
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, dc4 entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String uniqueFlag = entity.b;
                Intrinsics.checkNotNullExpressionValue(uniqueFlag, "uniqueFlag");
                statement.mo4747bindText(1, uniqueFlag);
                String macAddress = entity.a;
                Intrinsics.checkNotNullExpressionValue(macAddress, "macAddress");
                statement.mo4747bindText(2, macAddress);
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public String createQuery() {
                return "DELETE FROM `CreationRecord` WHERE `unique_flag` = ? AND `mac_address` = ?";
            }
        };
        this.__updateAdapterOfCreationRecord = new EntityDeleteOrUpdateAdapter<dc4>() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDao_Impl.3
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, dc4 entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String macAddress = entity.a;
                Intrinsics.checkNotNullExpressionValue(macAddress, "macAddress");
                statement.mo4747bindText(1, macAddress);
                String uniqueFlag = entity.b;
                Intrinsics.checkNotNullExpressionValue(uniqueFlag, "uniqueFlag");
                statement.mo4747bindText(2, uniqueFlag);
                String zipFile = entity.c;
                Intrinsics.checkNotNullExpressionValue(zipFile, "zipFile");
                statement.mo4747bindText(3, zipFile);
                String str = entity.d;
                if (str == null) {
                    statement.mo4746bindNull(4);
                } else {
                    statement.mo4747bindText(4, str);
                }
                String str2 = entity.e;
                if (str2 == null) {
                    statement.mo4746bindNull(5);
                } else {
                    statement.mo4747bindText(5, str2);
                }
                statement.mo4745bindLong(6, entity.f ? 1L : 0L);
                statement.mo4745bindLong(7, entity.g);
                statement.mo4745bindLong(8, entity.h);
                String str3 = entity.i;
                if (str3 == null) {
                    statement.mo4746bindNull(9);
                } else {
                    statement.mo4747bindText(9, str3);
                }
                statement.mo4745bindLong(10, entity.j ? 1L : 0L);
                String str4 = entity.k;
                if (str4 == null) {
                    statement.mo4746bindNull(11);
                } else {
                    statement.mo4747bindText(11, str4);
                }
                statement.mo4745bindLong(12, entity.l ? 1L : 0L);
                String uniqueFlag2 = entity.b;
                Intrinsics.checkNotNullExpressionValue(uniqueFlag2, "uniqueFlag");
                statement.mo4747bindText(13, uniqueFlag2);
                String macAddress2 = entity.a;
                Intrinsics.checkNotNullExpressionValue(macAddress2, "macAddress");
                statement.mo4747bindText(14, macAddress2);
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public String createQuery() {
                return "UPDATE OR ABORT `CreationRecord` SET `mac_address` = ?,`unique_flag` = ?,`zip_file` = ?,`preview` = ?,`originImg` = ?,`isCurrent` = ?,`position` = ?,`type` = ?,`remark` = ?,`isDelete` = ?,`packageName` = ?,`isLinkageTemplate` = ? WHERE `unique_flag` = ? AND `mac_address` = ?";
            }
        };
        this.__upsertAdapterOfCreationRecord = new EntityUpsertAdapter<>(new EntityInsertAdapter<dc4>() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDao_Impl.4
            @Override // androidx.room.EntityInsertAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, dc4 entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String macAddress = entity.a;
                Intrinsics.checkNotNullExpressionValue(macAddress, "macAddress");
                statement.mo4747bindText(1, macAddress);
                String uniqueFlag = entity.b;
                Intrinsics.checkNotNullExpressionValue(uniqueFlag, "uniqueFlag");
                statement.mo4747bindText(2, uniqueFlag);
                String zipFile = entity.c;
                Intrinsics.checkNotNullExpressionValue(zipFile, "zipFile");
                statement.mo4747bindText(3, zipFile);
                String str = entity.d;
                if (str == null) {
                    statement.mo4746bindNull(4);
                } else {
                    statement.mo4747bindText(4, str);
                }
                String str2 = entity.e;
                if (str2 == null) {
                    statement.mo4746bindNull(5);
                } else {
                    statement.mo4747bindText(5, str2);
                }
                statement.mo4745bindLong(6, entity.f ? 1L : 0L);
                statement.mo4745bindLong(7, entity.g);
                statement.mo4745bindLong(8, entity.h);
                String str3 = entity.i;
                if (str3 == null) {
                    statement.mo4746bindNull(9);
                } else {
                    statement.mo4747bindText(9, str3);
                }
                statement.mo4745bindLong(10, entity.j ? 1L : 0L);
                String str4 = entity.k;
                if (str4 == null) {
                    statement.mo4746bindNull(11);
                } else {
                    statement.mo4747bindText(11, str4);
                }
                statement.mo4745bindLong(12, entity.l ? 1L : 0L);
            }

            @Override // androidx.room.EntityInsertAdapter
            public String createQuery() {
                return "INSERT INTO `CreationRecord` (`mac_address`,`unique_flag`,`zip_file`,`preview`,`originImg`,`isCurrent`,`position`,`type`,`remark`,`isDelete`,`packageName`,`isLinkageTemplate`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        }, new EntityDeleteOrUpdateAdapter<dc4>() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDao_Impl.5
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, dc4 entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String macAddress = entity.a;
                Intrinsics.checkNotNullExpressionValue(macAddress, "macAddress");
                statement.mo4747bindText(1, macAddress);
                String uniqueFlag = entity.b;
                Intrinsics.checkNotNullExpressionValue(uniqueFlag, "uniqueFlag");
                statement.mo4747bindText(2, uniqueFlag);
                String zipFile = entity.c;
                Intrinsics.checkNotNullExpressionValue(zipFile, "zipFile");
                statement.mo4747bindText(3, zipFile);
                String str = entity.d;
                if (str == null) {
                    statement.mo4746bindNull(4);
                } else {
                    statement.mo4747bindText(4, str);
                }
                String str2 = entity.e;
                if (str2 == null) {
                    statement.mo4746bindNull(5);
                } else {
                    statement.mo4747bindText(5, str2);
                }
                statement.mo4745bindLong(6, entity.f ? 1L : 0L);
                statement.mo4745bindLong(7, entity.g);
                statement.mo4745bindLong(8, entity.h);
                String str3 = entity.i;
                if (str3 == null) {
                    statement.mo4746bindNull(9);
                } else {
                    statement.mo4747bindText(9, str3);
                }
                statement.mo4745bindLong(10, entity.j ? 1L : 0L);
                String str4 = entity.k;
                if (str4 == null) {
                    statement.mo4746bindNull(11);
                } else {
                    statement.mo4747bindText(11, str4);
                }
                statement.mo4745bindLong(12, entity.l ? 1L : 0L);
                String uniqueFlag2 = entity.b;
                Intrinsics.checkNotNullExpressionValue(uniqueFlag2, "uniqueFlag");
                statement.mo4747bindText(13, uniqueFlag2);
                String macAddress2 = entity.a;
                Intrinsics.checkNotNullExpressionValue(macAddress2, "macAddress");
                statement.mo4747bindText(14, macAddress2);
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public String createQuery() {
                return "UPDATE `CreationRecord` SET `mac_address` = ?,`unique_flag` = ?,`zip_file` = ?,`preview` = ?,`originImg` = ?,`isCurrent` = ?,`position` = ?,`type` = ?,`remark` = ?,`isDelete` = ?,`packageName` = ?,`isLinkageTemplate` = ? WHERE `unique_flag` = ? AND `mac_address` = ?";
            }
        });
    }

    public static final int I(CreationDao_Impl creationDao_Impl, List list, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        return creationDao_Impl.__deleteAdapterOfCreationRecord.handleMultiple(_connection, list);
    }

    public static final Unit J(String str, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final Unit K(String str, String str2, String str3, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str3);
            }
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final int L(CreationDao_Impl creationDao_Impl, dc4 dc4Var, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        return creationDao_Impl.__deleteAdapterOfCreationRecord.handle(_connection, dc4Var);
    }

    public static final Unit M(CreationDao_Impl creationDao_Impl, dc4 dc4Var, SQLiteConnection _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        creationDao_Impl.__insertAdapterOfCreationRecord.insert(_connection, (SQLiteConnection) dc4Var);
        return Unit.INSTANCE;
    }

    public static final List N(String str, int i, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            sQLiteStatementPrepare.mo4745bindLong(1, i);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, ProtocolEventManager.Event.MAC_ADDRESS);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "unique_flag");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "zip_file");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "preview");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "originImg");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isCurrent");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "position");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "remark");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isDelete");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "packageName");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLinkageTemplate");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                dc4 dc4Var = new dc4();
                dc4Var.a = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                dc4Var.b = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                dc4Var.c = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                int i2 = columnIndexOrThrow;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    dc4Var.d = null;
                } else {
                    dc4Var.d = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow5)) {
                    dc4Var.e = null;
                } else {
                    dc4Var.e = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                }
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dc4Var.f = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)) != 0;
                dc4Var.g = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                dc4Var.h = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow9)) {
                    dc4Var.i = null;
                } else {
                    dc4Var.i = sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                }
                dc4Var.j = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)) != 0;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow11)) {
                    dc4Var.k = null;
                } else {
                    dc4Var.k = sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                }
                dc4Var.l = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)) != 0;
                arrayList.add(dc4Var);
                columnIndexOrThrow = i2;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow3 = i4;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final dc4 O(String str, int i, String str2, String str3, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        long j = i;
        boolean z = true;
        try {
            sQLiteStatementPrepare.mo4745bindLong(1, j);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(3);
            } else {
                sQLiteStatementPrepare.mo4747bindText(3, str3);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, ProtocolEventManager.Event.MAC_ADDRESS);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "unique_flag");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "zip_file");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "preview");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "originImg");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isCurrent");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "position");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "remark");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isDelete");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "packageName");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLinkageTemplate");
            dc4 dc4Var = null;
            if (sQLiteStatementPrepare.step()) {
                dc4 dc4Var2 = new dc4();
                dc4Var2.a = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                dc4Var2.b = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                dc4Var2.c = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    dc4Var2.d = null;
                } else {
                    dc4Var2.d = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow5)) {
                    dc4Var2.e = null;
                } else {
                    dc4Var2.e = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                }
                dc4Var2.f = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)) != 0;
                dc4Var2.g = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                dc4Var2.h = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow9)) {
                    dc4Var2.i = null;
                } else {
                    dc4Var2.i = sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                }
                dc4Var2.j = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)) != 0;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow11)) {
                    dc4Var2.k = null;
                } else {
                    dc4Var2.k = sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                }
                if (((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)) == 0) {
                    z = false;
                }
                dc4Var2.l = z;
                dc4Var = dc4Var2;
            }
            sQLiteStatementPrepare.close();
            return dc4Var;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final dc4 P(String str, int i, String str2, String str3, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        long j = i;
        boolean z = true;
        try {
            sQLiteStatementPrepare.mo4745bindLong(1, j);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(3);
            } else {
                sQLiteStatementPrepare.mo4747bindText(3, str3);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, ProtocolEventManager.Event.MAC_ADDRESS);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "unique_flag");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "zip_file");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "preview");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "originImg");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isCurrent");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "position");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "remark");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isDelete");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "packageName");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLinkageTemplate");
            dc4 dc4Var = null;
            if (sQLiteStatementPrepare.step()) {
                dc4 dc4Var2 = new dc4();
                dc4Var2.a = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                dc4Var2.b = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                dc4Var2.c = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    dc4Var2.d = null;
                } else {
                    dc4Var2.d = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow5)) {
                    dc4Var2.e = null;
                } else {
                    dc4Var2.e = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                }
                dc4Var2.f = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)) != 0;
                dc4Var2.g = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                dc4Var2.h = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow9)) {
                    dc4Var2.i = null;
                } else {
                    dc4Var2.i = sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                }
                dc4Var2.j = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)) != 0;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow11)) {
                    dc4Var2.k = null;
                } else {
                    dc4Var2.k = sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                }
                if (((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)) == 0) {
                    z = false;
                }
                dc4Var2.l = z;
                dc4Var = dc4Var2;
            }
            sQLiteStatementPrepare.close();
            return dc4Var;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final List Q(String str, int i, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            sQLiteStatementPrepare.mo4745bindLong(1, i);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, ProtocolEventManager.Event.MAC_ADDRESS);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "unique_flag");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "zip_file");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "preview");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "originImg");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isCurrent");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "position");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "remark");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isDelete");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "packageName");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLinkageTemplate");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                dc4 dc4Var = new dc4();
                dc4Var.a = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                dc4Var.b = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                dc4Var.c = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                int i2 = columnIndexOrThrow;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    dc4Var.d = null;
                } else {
                    dc4Var.d = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow5)) {
                    dc4Var.e = null;
                } else {
                    dc4Var.e = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                }
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dc4Var.f = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)) != 0;
                dc4Var.g = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                dc4Var.h = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow9)) {
                    dc4Var.i = null;
                } else {
                    dc4Var.i = sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                }
                dc4Var.j = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)) != 0;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow11)) {
                    dc4Var.k = null;
                } else {
                    dc4Var.k = sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                }
                dc4Var.l = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)) != 0;
                arrayList.add(dc4Var);
                columnIndexOrThrow = i2;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow3 = i4;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final int R(String str, int i, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            sQLiteStatementPrepare.mo4745bindLong(1, i);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            int i2 = sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0;
            sQLiteStatementPrepare.close();
            return i2;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final int S(String str, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int i = sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0;
            sQLiteStatementPrepare.close();
            return i;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final dc4 T(String str, String str2, String str3, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        boolean z = true;
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str3);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, ProtocolEventManager.Event.MAC_ADDRESS);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "unique_flag");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "zip_file");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "preview");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "originImg");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isCurrent");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "position");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "remark");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isDelete");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "packageName");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLinkageTemplate");
            dc4 dc4Var = null;
            if (sQLiteStatementPrepare.step()) {
                dc4 dc4Var2 = new dc4();
                dc4Var2.a = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                dc4Var2.b = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                dc4Var2.c = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    dc4Var2.d = null;
                } else {
                    dc4Var2.d = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow5)) {
                    dc4Var2.e = null;
                } else {
                    dc4Var2.e = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                }
                dc4Var2.f = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)) != 0;
                dc4Var2.g = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                dc4Var2.h = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow9)) {
                    dc4Var2.i = null;
                } else {
                    dc4Var2.i = sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                }
                dc4Var2.j = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)) != 0;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow11)) {
                    dc4Var2.k = null;
                } else {
                    dc4Var2.k = sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                }
                if (((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)) == 0) {
                    z = false;
                }
                dc4Var2.l = z;
                dc4Var = dc4Var2;
            }
            sQLiteStatementPrepare.close();
            return dc4Var;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final int U(String str, int i, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            sQLiteStatementPrepare.mo4745bindLong(1, i);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            int i2 = sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0;
            sQLiteStatementPrepare.close();
            return i2;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final int V(String str, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int i = sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0;
            sQLiteStatementPrepare.close();
            return i;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final List W(String str, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, ProtocolEventManager.Event.MAC_ADDRESS);
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "unique_flag");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "zip_file");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "preview");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "originImg");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isCurrent");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "position");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "remark");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isDelete");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "packageName");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isLinkageTemplate");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                dc4 dc4Var = new dc4();
                dc4Var.a = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                dc4Var.b = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                dc4Var.c = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                int i = columnIndexOrThrow;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    dc4Var.d = null;
                } else {
                    dc4Var.d = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow5)) {
                    dc4Var.e = null;
                } else {
                    dc4Var.e = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                }
                int i2 = columnIndexOrThrow2;
                dc4Var.f = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)) != 0;
                int i3 = columnIndexOrThrow3;
                dc4Var.g = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                dc4Var.h = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow9)) {
                    dc4Var.i = null;
                } else {
                    dc4Var.i = sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                }
                dc4Var.j = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)) != 0;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow11)) {
                    dc4Var.k = null;
                } else {
                    dc4Var.k = sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                }
                dc4Var.l = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)) != 0;
                arrayList.add(dc4Var);
                columnIndexOrThrow = i;
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow3 = i3;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final int X(String str, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            return sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public static final int Y(CreationDao_Impl creationDao_Impl, dc4 dc4Var, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        return creationDao_Impl.__updateAdapterOfCreationRecord.handle(_connection, dc4Var);
    }

    public static final Unit Z(CreationDao_Impl creationDao_Impl, dc4 dc4Var, SQLiteConnection _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        creationDao_Impl.__upsertAdapterOfCreationRecord.upsert(_connection, (SQLiteConnection) dc4Var);
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.db4
    public void delete(@Nullable final String macAddress) {
        final String str = "DELETE FROM creationrecord WHERE mac_address = ?";
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.hb4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreationDao_Impl.J(str, macAddress, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.db4
    public int j(@Nullable final List<dc4> records) {
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.nb4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CreationDao_Impl.I(this.i, records, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.db4
    public int k() {
        final String str = "SELECT position FROM creationrecord order by position limit 1";
        return ((Number) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.xb4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CreationDao_Impl.X(str, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.db4
    @Nullable
    public dc4 l(final int type, @Nullable final String macAddress, @Nullable final String uniqueFlag) {
        final String str = "SELECT * FROM creationrecord WHERE type = ? AND mac_address=? AND unique_flag=? AND isDelete = 0 limit 1";
        return (dc4) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ob4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreationDao_Impl.O(str, type, macAddress, uniqueFlag, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.db4
    public int m(@Nullable final dc4 record) {
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.pb4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CreationDao_Impl.Y(this.i, record, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.db4
    @Nullable
    public List<dc4> n(@Nullable final String macAddress) {
        final String str = "SELECT * FROM creationrecord WHERE mac_address = ? AND isLinkageTemplate = 1 ORDER BY position DESC";
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.lb4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreationDao_Impl.W(str, macAddress, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.db4
    public void o(@Nullable final dc4 record) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.sb4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreationDao_Impl.M(this.i, record, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.db4
    public int p(@Nullable final dc4 record) {
        return ((Number) DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.qb4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CreationDao_Impl.L(this.i, record, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.db4
    @Nullable
    public List<dc4> q(final int type, @Nullable final String macAddress) {
        final String str = "SELECT * FROM creationrecord WHERE type = ? AND mac_address=? order by position";
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.jb4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreationDao_Impl.Q(str, type, macAddress, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.db4
    public void r(@Nullable final dc4 record) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.kb4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreationDao_Impl.Z(this.i, record, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.db4
    @Nullable
    public dc4 s(@Nullable final String macAddress, @Nullable final String packageName) {
        final String str = "SELECT * FROM creationrecord WHERE  mac_address=? AND packageName=? limit 1";
        return (dc4) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.tb4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreationDao_Impl.T(str, macAddress, packageName, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.db4
    public int t(final int type, @Nullable final String macAddress) {
        final String str = "SELECT COUNT(position) FROM creationrecord WHERE type = ? AND mac_address = ?";
        return ((Number) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.wb4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CreationDao_Impl.R(str, type, macAddress, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.db4
    public int u(@Nullable final String macAddress) {
        final String str = "SELECT COUNT(position) FROM creationrecord WHERE  mac_address = ?";
        return ((Number) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ib4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CreationDao_Impl.S(str, macAddress, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.db4
    @Nullable
    public dc4 v(final int type, @Nullable final String macAddress, @Nullable final String uniqueFlag) {
        final String str = "SELECT * FROM creationrecord WHERE type = ? AND mac_address=? AND unique_flag=? limit 1";
        return (dc4) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.mb4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreationDao_Impl.P(str, type, macAddress, uniqueFlag, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.db4
    @Nullable
    public List<dc4> w(final int type, @Nullable final String macAddress) {
        final String str = "SELECT * FROM creationrecord WHERE type = ? AND mac_address=? AND isDelete = 0 order by position";
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.gb4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreationDao_Impl.N(str, type, macAddress, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.db4
    public int x(final int type, @Nullable final String macAddress) {
        final String str = "SELECT COUNT(position) FROM creationrecord WHERE type = ? AND mac_address = ? AND isDelete = 0";
        return ((Number) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.rb4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CreationDao_Impl.U(str, type, macAddress, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.db4
    public int y(@Nullable final String macAddress) {
        final String str = "SELECT COUNT(*) FROM creationrecord WHERE mac_address = ? AND isLinkageTemplate = 1";
        return ((Number) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ub4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CreationDao_Impl.V(str, macAddress, (SQLiteConnection) obj));
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.db4
    public void delete(@Nullable final String macAddress, @Nullable final String packageName) {
        final String str = "DELETE FROM creationrecord WHERE mac_address = ? AND packageName = ?";
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.vb4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreationDao_Impl.K(str, macAddress, packageName, (SQLiteConnection) obj);
            }
        });
    }
}
